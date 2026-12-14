package androidx.dynamicanimation.animation;

/** Force.java */
interface Force {
    float getAcceleration(float value, float value2);

    boolean isAtEquilibrium(float value, float value2);
}
