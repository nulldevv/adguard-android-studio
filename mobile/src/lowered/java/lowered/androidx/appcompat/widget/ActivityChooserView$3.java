package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ActivityChooserView$3 */
public final class ActivityChooserView$3 {
    /** Landroidx/appcompat/widget/ActivityChooserView; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/ActivityChooserView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActivityChooserView$3) self).this$0 = arg1;
        ((api.android.view.View$AccessibilityDelegate) self).$init();
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        ((api.android.view.View$AccessibilityDelegate) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
        arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(arg2);
        iA2 = 1;
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setCanOpenPopup(iA2);
        return;
    }
}
