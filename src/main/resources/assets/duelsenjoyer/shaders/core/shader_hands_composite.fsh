#version 330
#extension GL_ARB_separate_shader_objects : require

// Shader Hands: draws the captured first-person hand onto the main framebuffer with
//   glow (blurred silhouette, soft halo, partly additive) -> crisp outline ring -> the hand itself (fill / saturation /
//   shimmer). Output is premultiplied (blend ONE, ONE_MINUS_SRC_ALPHA), alpha of the main target is not written.

uniform sampler2D HandSampler;
uniform sampler2D GlowSampler;

layout(std140) uniform ShaderHandsConfig {
    vec4 GlowA;      // rgb = glow colour 1, a = strength
    vec4 GlowB;      // rgb = glow colour 2, a = additive share (0 = covers, 1 = pure light)
    vec4 OutlineCol; // rgb = outline colour, a = opacity (0 = off)
    vec4 FillA;      // rgb = fill colour 1, a = amount
    vec4 FillB;      // rgb = fill colour 2, a = mode (0 none, 1 tint, 2 solid, 3 gradient)
    vec4 Params;     // x = outline width (px), y = time (s), z = saturation, w = shimmer strength
    vec4 Screen;     // xy = one pixel in uv, z = glow colour drift, w = flare (0..1)
};

layout(location = 0) in vec2 texCoord;

layout(location = 0) out vec4 fragColor;

float luma(vec3 c) {
    return dot(c, vec3(0.2126, 0.7152, 0.0722));
}

void main() {
    vec4 hand = texture(HandSampler, texCoord);
    vec4 glow = texture(GlowSampler, texCoord);
    if (hand.a <= 0.0 && glow.a <= 0.0) {
        discard;
    }

    float t = Params.y;
    float a = clamp(hand.a, 0.0, 1.0);
    vec3 col = a > 0.0 ? hand.rgb / a : vec3(0.0);

    // ---------------------------------------------------------------- fill
    float lum = luma(col);
    int mode = int(FillB.a + 0.5);
    float amt = FillA.a;
    float gpos = clamp(texCoord.x * 0.45 + (1.0 - texCoord.y) * 0.75 - 0.1 + 0.12 * sin(t * 0.9), 0.0, 1.0);
    if (mode == 1) {
        vec3 tinted = col * (FillA.rgb * 1.35 + 0.2);
        col = mix(col, tinted, amt);
    } else if (mode == 2) {
        vec3 flatc = FillA.rgb * (0.5 + 0.7 * lum);
        col = mix(col, flatc, amt);
    } else if (mode == 3) {
        vec3 g = mix(FillA.rgb, FillB.rgb, gpos);
        vec3 flatc = g * (0.5 + 0.7 * lum);
        col = mix(col, flatc, amt);
    }
    float l2 = luma(col);
    col = clamp(mix(vec3(l2), col, Params.z), 0.0, 1.0);

    // ---------------------------------------------------------------- shimmer (a light band sweeping across)
    float sweep = fract(t * 0.22) * 1.9 - 0.45;
    float s = texCoord.x * 0.55 + (1.0 - texCoord.y) * 0.45;
    float band = (1.0 - smoothstep(0.0, 0.09, abs(s - sweep))) * Params.w;
    col = clamp(col + band * 0.55, 0.0, 1.0);

    // ---------------------------------------------------------------- outline (dilated silhouette, outside only)
    float ring = 0.0;
    float w = Params.x;
    if (OutlineCol.a > 0.0 && w > 0.0) {
        float dil = a;
        for (int i = 0; i < 16; i++) {
            float ang = float(i) * 0.3926991;
            vec2 d = vec2(cos(ang), sin(ang)) * Screen.xy;
            dil = max(dil, texture(HandSampler, texCoord + d * w).a);
            dil = max(dil, texture(HandSampler, texCoord + d * (w * 0.5)).a);
        }
        ring = clamp(dil - a, 0.0, 1.0) * OutlineCol.a;
    }
    vec3 ringCol = clamp(OutlineCol.rgb + band * 0.6 + Screen.w * 0.25, 0.0, 1.0);

    // ---------------------------------------------------------------- glow (soft halo around the silhouette)
    float drift = 0.5 + 0.5 * sin((texCoord.x * 1.4 + texCoord.y) * 3.2 + t * Screen.z);
    vec3 glowCol = mix(GlowA.rgb, GlowB.rgb, drift);
    float gi = clamp(pow(clamp(glow.a, 0.0, 1.0), 0.75) * GlowA.a, 0.0, 1.0) * (1.0 - a);
    vec3 glowRgb = glowCol * gi;
    float glowA = gi * (1.0 - GlowB.a);

    // ---------------------------------------------------------------- combine (premultiplied, bottom -> top)
    vec3 rgb = ringCol * ring + glowRgb * (1.0 - ring);
    float alpha = ring + glowA * (1.0 - ring);
    rgb = col * a + rgb * (1.0 - a);
    alpha = a + alpha * (1.0 - a);
    fragColor = vec4(rgb, clamp(alpha, 0.0, 1.0));
}
