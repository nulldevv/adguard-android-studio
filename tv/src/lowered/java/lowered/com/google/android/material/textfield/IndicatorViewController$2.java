package lowered.com.google.android.material.textfield;

/** com.google.android.material.textfield.IndicatorViewController$2 */
public final class IndicatorViewController$2 {
    /** Lcom/google/android/material/textfield/IndicatorViewController; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/textfield/IndicatorViewController;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.textfield.IndicatorViewController$2) self).this$0 = arg1;
        ((api.android.view.View$AccessibilityDelegate) self).$init();
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View$AccessibilityDelegate) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
                    arg1 = ((api.com.google.android.material.textfield.IndicatorViewController$2) self).this$0;
                    arg1 = api.com.google.android.material.textfield.IndicatorViewController.access$300(arg1);
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) arg1).getEditText();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg2).setLabeledBy(arg1);
                case 2:
                    return;
            }
        }
    }
}
