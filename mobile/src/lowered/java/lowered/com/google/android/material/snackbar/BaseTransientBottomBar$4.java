package lowered.com.google.android.material.snackbar;

/** com.google.android.material.snackbar.BaseTransientBottomBar$4 */
public final class BaseTransientBottomBar$4 {
    /** Lcom/google/android/material/snackbar/BaseTransientBottomBar; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/snackbar/BaseTransientBottomBar;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$4) self).this$0 = arg1;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init();
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
        iA1 = 0x100000;
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).addAction(iA1);
        iA1 = 1;
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setDismissable(iA1);
        return;
    }

    /** performAccessibilityAction(Landroid/view/View;ILandroid/os/Bundle;)Z */
    public static int performAccessibilityAction(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x100000;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$4) self).this$0;
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).dismiss();
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$performAccessibilityAction(arg1, arg2, arg3);
                    return iA1;
            }
        }
    }
}
