#version 330
#extension GL_ARB_separate_shader_objects : require

// Shader Hands: one direction of a separable gaussian blur of the captured first-person hand (premultiplied colour).
// Used twice: horizontal (full-res hand -> half-res target, bilinear taps average 2x2 pixels) and vertical.

uniform sampler2D InSampler;

layout(std140) uniform ShaderHandsBlur {
    vec4 BlurParams; // xy = one tap in uv (direction included), z = tap count, w = sigma in taps
};

layout(location = 0) in vec2 texCoord;

layout(location = 0) out vec4 fragColor;

void main() {
    vec2 stepUv = BlurParams.xy;
    float taps = BlurParams.z;
    float sigma = max(BlurParams.w, 0.5);
    float k = 1.0 / (2.0 * sigma * sigma);
    vec4 sum = texture(InSampler, texCoord);
    float wsum = 1.0;
    for (float i = 1.0; i <= 40.0; i += 1.0) {
        if (i > taps) {
            break;
        }
        float w = exp(-i * i * k);
        sum += (texture(InSampler, texCoord + stepUv * i) + texture(InSampler, texCoord - stepUv * i)) * w;
        wsum += 2.0 * w;
    }
    fragColor = sum / wsum;
}
