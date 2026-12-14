package androidx.transition;

/** ViewUtils.java */
class ViewUtils$2 extends android.util.Property {
    public ViewUtils$2(Class type, String text) {
        super(type, text);
    }

    public android.graphics.Rect get(android.view.View view) {
        return androidx.core.view.ViewCompat.getClipBounds(view);
    }

    public Object get(Object object) {
        android.view.View view = (android.view.View) object;
        android.graphics.Rect rect = this.get(view);
        return rect;
    }

    public void set(android.view.View view, android.graphics.Rect rect) {
        androidx.core.view.ViewCompat.setClipBounds(view, rect);
    }

    public void set(Object object, Object object2) {
        android.view.View view = (android.view.View) object;
        android.graphics.Rect rect = (android.graphics.Rect) object2;
        this.set(view, rect);
    }
}
