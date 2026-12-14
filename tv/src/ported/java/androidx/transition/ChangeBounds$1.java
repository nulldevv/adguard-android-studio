package androidx.transition;

/** ChangeBounds.java */
class ChangeBounds$1 extends android.util.Property {
    private android.graphics.Rect mBounds;

    public ChangeBounds$1(Class type, String text) {
        super(type, text);
        android.graphics.Rect rect = new android.graphics.Rect();
        this.mBounds = rect;
    }

    public android.graphics.PointF get(android.graphics.drawable.Drawable drawable) {
        android.graphics.Rect rect = this.mBounds;
        drawable.copyBounds(rect);
        android.graphics.Rect rect2 = this.mBounds;
        int value = rect2.left;
        float value2 = (float) value;
        int value3 = rect2.top;
        float value4 = (float) value3;
        return new android.graphics.PointF(value2, value4);
    }

    public Object get(Object object) {
        android.graphics.drawable.Drawable drawable = (android.graphics.drawable.Drawable) object;
        android.graphics.PointF pointF = this.get(drawable);
        return pointF;
    }

    public void set(android.graphics.drawable.Drawable drawable, android.graphics.PointF pointF) {
        android.graphics.Rect rect = this.mBounds;
        drawable.copyBounds(rect);
        android.graphics.Rect rect2 = this.mBounds;
        float value = pointF.x;
        int value2 = Math.round(value);
        float value3 = pointF.y;
        int value4 = Math.round(value3);
        rect2.offsetTo(value2, value4);
        android.graphics.Rect rect3 = this.mBounds;
        drawable.setBounds(rect3);
    }

    public void set(Object object, Object object2) {
        android.graphics.drawable.Drawable drawable = (android.graphics.drawable.Drawable) object;
        android.graphics.PointF pointF = (android.graphics.PointF) object2;
        this.set(drawable, pointF);
    }
}
