package androidx.transition;

/** ChangeBounds.java */
class ChangeBounds$3 extends android.util.Property {
    public ChangeBounds$3(Class type, String text) {
        super(type, text);
    }

    public android.graphics.PointF get(androidx.transition.ChangeBounds$ViewBounds viewBounds) {
        return null;
    }

    public Object get(Object object) {
        androidx.transition.ChangeBounds$ViewBounds viewBounds = (androidx.transition.ChangeBounds$ViewBounds) object;
        android.graphics.PointF pointF = this.get(viewBounds);
        return pointF;
    }

    public void set(androidx.transition.ChangeBounds$ViewBounds viewBounds, android.graphics.PointF pointF) {
        viewBounds.setBottomRight(pointF);
    }

    public void set(Object object, Object object2) {
        androidx.transition.ChangeBounds$ViewBounds viewBounds = (androidx.transition.ChangeBounds$ViewBounds) object;
        android.graphics.PointF pointF = (android.graphics.PointF) object2;
        this.set(viewBounds, pointF);
    }
}
