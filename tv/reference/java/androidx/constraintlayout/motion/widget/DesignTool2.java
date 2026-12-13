package androidx.constraintlayout.motion.widget;

/* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.ProxyInterface, reason: use source file name */
/* JADX INFO: compiled from: DesignTool.java */
/* JADX INFO: loaded from: classes.dex */
interface DesignTool2 {
    int designAccess(int i9, String str, Object obj, float[] fArr, int i10, float[] fArr2, int i11);

    float getKeyFramePosition(Object obj, int i9, float f9, float f10);

    Object getKeyframeAtLocation(Object obj, float f9, float f10);

    Boolean getPositionKeyframe(Object obj, Object obj2, float f9, float f10, String[] strArr, float[] fArr);

    long getTransitionTimeMs();

    void setAttributes(int i9, String str, Object obj, Object obj2);

    void setKeyFrame(Object obj, int i9, String str, Object obj2);

    boolean setKeyFramePosition(Object obj, int i9, int i10, float f9, float f10);

    void setToolPosition(float f9);
}
