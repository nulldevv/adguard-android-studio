package lowered.com.google.android.material.bottomsheet;

/** com.google.android.material.bottomsheet.BottomSheetDialog$3 */
public final class BottomSheetDialog$3 {
    /** Lcom/google/android/material/bottomsheet/BottomSheetDialog; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/bottomsheet/BottomSheetDialog;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetDialog$3) self).this$0 = arg1;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init();
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog$3) self).this$0;
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) arg1).cancelable;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0x100000;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).addAction(iA1);
                    iA1 = 1;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setDismissable(iA1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setDismissable(iA1);
                case 3:
                    return;
            }
        }
    }

    /** performAccessibilityAction(Landroid/view/View;ILandroid/os/Bundle;)Z */
    public static int performAccessibilityAction(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x100000;
                    if (arg2 != i0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog$3) self).this$0;
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetDialog) o0).cancelable;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.bottomsheet.BottomSheetDialog) o0).cancel();
                    iA1 = 1;
                    return iA1;
                case 3:
                    iA1 = ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$performAccessibilityAction(arg1, arg2, arg3);
                    return iA1;
            }
        }
    }
}
