package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.CheckableImageButton$1 */
public final class CheckableImageButton$1 {
    /** Lcom/google/android/material/internal/CheckableImageButton; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/internal/CheckableImageButton;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.internal.CheckableImageButton$1) self).this$0 = arg1;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init();
        return;
    }

    /** onInitializeAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityEvent(arg1, arg2);
        arg1 = ((api.com.google.android.material.internal.CheckableImageButton$1) self).this$0;
        iA1 = ((api.com.google.android.material.internal.CheckableImageButton) arg1).isChecked();
        ((api.android.view.accessibility.AccessibilityRecord) arg2).setChecked(iA1);
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
        arg1 = ((api.com.google.android.material.internal.CheckableImageButton$1) self).this$0;
        iA1 = ((api.com.google.android.material.internal.CheckableImageButton) arg1).isCheckable();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setCheckable(iA1);
        arg1 = ((api.com.google.android.material.internal.CheckableImageButton$1) self).this$0;
        iA1 = ((api.com.google.android.material.internal.CheckableImageButton) arg1).isChecked();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setChecked(iA1);
        return;
    }
}
