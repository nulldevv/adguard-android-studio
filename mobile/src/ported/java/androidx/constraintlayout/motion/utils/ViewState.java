package androidx.constraintlayout.motion.utils;

/** ViewState.java */
public class ViewState {
    public int bottom;
    public int left;
    public int right;
    public float rotation;
    public int top;

    public ViewState() {}

    public void getState(android.view.View view) {
        int value = view.getLeft();
        this.left = value;
        int value2 = view.getTop();
        this.top = value2;
        int value3 = view.getRight();
        this.right = value3;
        int value4 = view.getBottom();
        this.bottom = value4;
        float value5 = view.getRotation();
        this.rotation = value5;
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
