package androidx.core.view;

/** ViewCompat.java */
class ViewCompat$3 extends androidx.core.view.ViewCompat$AccessibilityViewProperty {
    public ViewCompat$3(int value, Class type, int value2, int value3) {
        super(value, type, value2, value3);
    }

    public CharSequence frameworkGetTyped(android.view.View view) {
        return androidx.core.view.ViewCompat$Api30Impl.getStateDescription(view);
    }

    public Object frameworkGet(android.view.View view) {
        CharSequence charSequence = this.frameworkGetTyped(view);
        return charSequence;
    }

    public void frameworkSet(android.view.View view, CharSequence charSequence) {
        androidx.core.view.ViewCompat$Api30Impl.setStateDescription(view, charSequence);
    }

    public void frameworkSet(android.view.View view, Object object) {
        CharSequence charSequence = (CharSequence) object;
        this.frameworkSet(view, charSequence);
    }

    public boolean shouldUpdate(CharSequence charSequence, CharSequence charSequence2) {
        boolean flag = android.text.TextUtils.equals(charSequence, charSequence2);
        return (flag ^ true);
    }

    public boolean shouldUpdate(Object object, Object object2) {
        CharSequence charSequence = (CharSequence) object;
        CharSequence charSequence2 = (CharSequence) object2;
        return this.shouldUpdate(charSequence, charSequence2);
    }
}
