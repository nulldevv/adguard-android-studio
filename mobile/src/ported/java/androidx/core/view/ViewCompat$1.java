package androidx.core.view;

/** ViewCompat.java */
class ViewCompat$1 extends androidx.core.view.ViewCompat$AccessibilityViewProperty {
    public ViewCompat$1(int value, Class type, int value2) {
        super(value, type, value2);
    }

    public Boolean frameworkGetTyped(android.view.View view) {
        boolean flag = androidx.core.view.ViewCompat$Api28Impl.isScreenReaderFocusable(view);
        return Boolean.valueOf(flag);
    }

    public Object frameworkGet(android.view.View view) {
        Boolean item = this.frameworkGetTyped(view);
        return item;
    }

    public void frameworkSet(android.view.View view, Boolean item) {
        boolean flag = item.booleanValue();
        androidx.core.view.ViewCompat$Api28Impl.setScreenReaderFocusable(view, flag);
    }

    public void frameworkSet(android.view.View view, Object object) {
        Boolean item = (Boolean) object;
        this.frameworkSet(view, item);
    }

    public boolean shouldUpdate(Boolean item, Boolean item2) {
        boolean flag = this.booleanNullToFalseEquals(item, item2);
        return (flag ^ true);
    }

    public boolean shouldUpdate(Object object, Object object2) {
        Boolean item = (Boolean) object;
        Boolean item2 = (Boolean) object2;
        return this.shouldUpdate(item, item2);
    }
}
