#include <jni.h>

extern "C" {

JNIEXPORT jintArray JNICALL Java_ua_khpi_oop_lab16_NativeCalculator_thresholdFilter(
    JNIEnv* env,
    jobject obj,
    jdoubleArray input,
    jdouble threshold)
{
    if (input == nullptr) return nullptr;

    jsize len = env->GetArrayLength(input);

    jdouble* src = env->GetDoubleArrayElements(input, nullptr);

    jintArray result = env->NewIntArray(len);

    jint* dest = new jint[len];

    for (jsize i = 0; i < len; i++) {
        if (src[i] >= threshold) {
            dest[i] = 1;
        } else {
            dest[i] = 0;
        }
    }

    env->SetIntArrayRegion(result, 0, len, dest);

    delete[] dest;
    env->ReleaseDoubleArrayElements(input, src, JNI_ABORT);

    return result;
}

}