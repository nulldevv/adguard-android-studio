package androidx.appcompat.widget;

/** AppCompatTextViewAutoSizeHelper.java */
class AppCompatTextViewAutoSizeHelper$Impl23 extends androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper$Impl {
    public AppCompatTextViewAutoSizeHelper$Impl23() {
        super();
    }

    public void computeAndSetTextDirection(android.text.StaticLayout.Builder builder, android.widget.TextView textView) {
        android.text.TextDirectionHeuristic textDirectionHeuristic = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR;
        Object object = androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.invokeAndReturnWithDefault((Object) textView, "getTextDirectionHeuristic", (Object) textDirectionHeuristic);
        android.text.TextDirectionHeuristic textDirectionHeuristic2 = (android.text.TextDirectionHeuristic) object;
        builder.setTextDirection(textDirectionHeuristic2);
    }
}
