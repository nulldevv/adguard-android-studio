package androidx.constraintlayout.motion.widget;

/** DesignTool.java */
interface ProxyInterface {
    int designAccess(int value, String text, Object object, float[] array, int value2, float[] array2, int value3);

    float getKeyFramePosition(Object object, int value, float value2, float value3);

    Object getKeyframeAtLocation(Object object, float value, float value2);

    Boolean getPositionKeyframe(Object object, Object object2, float value, float value2, String[] array, float[] array2);

    long getTransitionTimeMs();

    void setAttributes(int value, String text, Object object, Object object2);

    void setKeyFrame(Object object, int value, String text, Object object2);

    boolean setKeyFramePosition(Object object, int value, int value2, float value3, float value4);

    void setToolPosition(float value);
}
