package androidx.constraintlayout.core.motion.utils;

/** ViewState.java */
public class ViewState {
    public int bottom;
    public int left;
    public int right;
    public float rotation;
    public int top;

    public ViewState() {}

    public void getState(androidx.constraintlayout.core.motion.MotionWidget motionWidget) {
        int value = motionWidget.getLeft();
        this.left = value;
        int value2 = motionWidget.getTop();
        this.top = value2;
        int value3 = motionWidget.getRight();
        this.right = value3;
        int value4 = motionWidget.getBottom();
        this.bottom = value4;
        float value5 = motionWidget.getRotationZ();
        int value6 = (int) value5;
        float value7 = (float) value6;
        this.rotation = value7;
    }

    public int height() {
        int value = this.bottom;
        int value2 = this.top;
        return (value - value2);
    }

    public int width() {
        int value = this.right;
        int value2 = this.left;
        return (value - value2);
    }
}
