#include <jni.h>

extern "C"
JNIEXPORT jdouble JNICALL
Java_com_example_smartcalculator_MainActivity_calculateNative(
        JNIEnv* env, jobject /* this */, jdouble a, jdouble b, jint operation) {
    switch (operation) {
        case 0: return a + b;
        case 1: return a - b;
        case 2: return a * b;
        case 3: return b != 0 ? a / b : 0;
        default: return 0;
    }
}
