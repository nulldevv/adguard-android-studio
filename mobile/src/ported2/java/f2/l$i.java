package f2;

/** BrowserSearchClearableFragment.kt */
public final class l$i extends android.view.View.AccessibilityDelegate {
    public l$i() {
        super();
    }

    public void onInitializeAccessibilityNodeInfo(android.view.View host, android.view.accessibility.AccessibilityNodeInfo info) {
        kotlin.jvm.internal.p.g((Object) host, "host");
        kotlin.jvm.internal.p.g((Object) info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        Class type = android.widget.Button.class;
        String text = type.getName();
        info.setClassName((CharSequence) text);
    }
}
