package androidx.transition;

/** ViewUtils.java */
class ViewUtils$1 extends android.util.Property {
    public ViewUtils$1(Class type, String text) {
        super(type, text);
    }

    public Float get(android.view.View view) {
        float value = androidx.transition.ViewUtils.getTransitionAlpha(view);
        return Float.valueOf(value);
    }

    public Object get(Object object) {
        android.view.View view = (android.view.View) object;
        Float item = this.get(view);
        return item;
    }

    public void set(android.view.View view, Float item) {
        float value = item.floatValue();
        androidx.transition.ViewUtils.setTransitionAlpha(view, value);
    }

    public void set(Object object, Object object2) {
        android.view.View view = (android.view.View) object;
        Float item = (Float) object2;
        this.set(view, item);
    }
}
