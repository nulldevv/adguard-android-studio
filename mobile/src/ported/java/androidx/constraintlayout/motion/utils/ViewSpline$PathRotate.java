package androidx.constraintlayout.motion.utils;

/** ViewSpline.java */
public class ViewSpline$PathRotate extends androidx.constraintlayout.motion.utils.ViewSpline {
    public ViewSpline$PathRotate() {
        super();
    }

    public void setPathRotate(android.view.View view, float value, double value2, double value3) {
        float value4 = this.get(value);
        double value5 = Math.atan2(value3, value2);
        double value6 = Math.toDegrees(value5);
        float value7 = (float) value6;
        float value8 = (value4 + value7);
        view.setRotation(value8);
    }

    public void setProperty(android.view.View view, float value) {

    }
}
