package androidx.appcompat.widget;

/** TooltipCompat.java */
public class TooltipCompat {
    private TooltipCompat() {}

    public static void setTooltipText(android.view.View view, CharSequence charSequence) {
        androidx.appcompat.widget.TooltipCompat$Api26Impl.setTooltipText(view, charSequence);
    }
}
