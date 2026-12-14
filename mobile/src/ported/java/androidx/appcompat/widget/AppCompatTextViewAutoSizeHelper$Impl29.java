package androidx.appcompat.widget;

/** AppCompatTextViewAutoSizeHelper.java */
class AppCompatTextViewAutoSizeHelper$Impl29 extends androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper$Impl23 {
    public AppCompatTextViewAutoSizeHelper$Impl29() {
        super();
    }

    public void computeAndSetTextDirection(android.text.StaticLayout.Builder builder, android.widget.TextView textView) {
        android.text.TextDirectionHeuristic textDirectionHeuristic = androidx.appcompat.widget.h.a(textView);
        builder.setTextDirection(textDirectionHeuristic);
    }

    public boolean isHorizontallyScrollable(android.widget.TextView textView) {
        return androidx.appcompat.widget.i.a(textView);
    }
}
