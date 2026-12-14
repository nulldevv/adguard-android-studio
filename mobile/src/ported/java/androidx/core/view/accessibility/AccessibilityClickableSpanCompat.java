package androidx.core.view.accessibility;

/** AccessibilityClickableSpanCompat.java */
public final class AccessibilityClickableSpanCompat extends android.text.style.ClickableSpan {
    public static final String SPAN_ID = "ACCESSIBILITY_CLICKABLE_SPAN_ID";
    private final int mClickableSpanActionId;
    private final androidx.core.view.accessibility.AccessibilityNodeInfoCompat mNodeInfoCompat;
    private final int mOriginalClickableSpanId;

    public AccessibilityClickableSpanCompat(int value, androidx.core.view.accessibility.AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int value2) {
        super();
        this.mOriginalClickableSpanId = value;
        this.mNodeInfoCompat = accessibilityNodeInfoCompat;
        this.mClickableSpanActionId = value2;
    }

    public void onClick(android.view.View view) {
        android.os.Bundle bundle = new android.os.Bundle();
        int value = this.mOriginalClickableSpanId;
        ((android.os.BaseBundle) bundle).putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", value);
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = this.mNodeInfoCompat;
        int value2 = this.mClickableSpanActionId;
        accessibilityNodeInfoCompat.performAction(value2, bundle);
    }
}
