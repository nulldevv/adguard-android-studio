package androidx.appcompat.widget;

/** AppCompatTextViewAutoSizeHelper.java */
class AppCompatTextViewAutoSizeHelper$Impl {
    public AppCompatTextViewAutoSizeHelper$Impl() {}

    public void computeAndSetTextDirection(android.text.StaticLayout.Builder builder, android.widget.TextView textView) {

    }

    public boolean isHorizontallyScrollable(android.widget.TextView textView) {
        Boolean item = Boolean.FALSE;
        Object object = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.invokeAndReturnWithDefault((Object) textView, "getHorizontallyScrolling", (Object) item);
        Boolean item2 = (Boolean) object;
        return item2.booleanValue();
    }
}
