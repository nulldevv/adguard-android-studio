package androidx.transition;

/** ChangeBounds.java */
class ChangeBounds$4 extends android.util.Property {
    public ChangeBounds$4(Class type, String text) {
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
        int value = view.getLeft();
        int value2 = view.getTop();
        float value3 = pointF.x;
        int value4 = Math.round(value3);
        float value5 = pointF.y;
        int value6 = Math.round(value5);
        androidx.transition.ViewUtils.setLeftTopRightBottom(view, value, value2, value4, value6);
    }

    public void set(Object object, Object object2) {
        android.view.View view = (android.view.View) object;
        android.graphics.PointF pointF = (android.graphics.PointF) object2;
        this.set(view, pointF);
    }
}
