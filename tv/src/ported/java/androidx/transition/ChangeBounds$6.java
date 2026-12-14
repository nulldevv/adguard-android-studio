package androidx.transition;

/** ChangeBounds.java */
class ChangeBounds$6 extends android.util.Property {
    public ChangeBounds$6(Class type, String text) {
        super(type, text);
    }

    public android.graphics.PointF get(android.view.View view) {
        return null;
    }

    public Object get(Object object) {
        android.view.View view = (android.view.View) object;
        android.graphics.PointF pointF = this.get(view);
        return pointF;
    }

    public void set(android.view.View view, android.graphics.PointF pointF) {
        float value = pointF.x;
        int value2 = Math.round(value);
        float value3 = pointF.y;
        int value4 = Math.round(value3);
        int value5 = view.getWidth();
        int value6 = (value5 + value2);
        int value7 = view.getHeight();
        int value8 = (value7 + value4);
        androidx.transition.ViewUtils.setLeftTopRightBottom(view, value2, value4, value6, value8);
    }

    public void set(Object object, Object object2) {
        android.view.View view = (android.view.View) object;
        android.graphics.PointF pointF = (android.graphics.PointF) object2;
        this.set(view, pointF);
    }
}
