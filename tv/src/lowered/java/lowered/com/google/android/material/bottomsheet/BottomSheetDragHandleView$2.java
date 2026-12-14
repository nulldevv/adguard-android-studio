package lowered.com.google.android.material.bottomsheet;

/** com.google.android.material.bottomsheet.BottomSheetDragHandleView$2 */
public final class BottomSheetDragHandleView$2 {
    /** Lcom/google/android/material/bottomsheet/BottomSheetDragHandleView; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/bottomsheet/BottomSheetDragHandleView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView$2) self).this$0 = arg1;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init();
        return;
    }

    /** onPopulateAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onPopulateAccessibilityEvent(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onPopulateAccessibilityEvent(arg1, arg2);
                    iA1 = ((api.android.view.accessibility.AccessibilityEvent) arg2).getEventType();
                    iA2 = 1;
                    if (iA1 != iA2) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetDragHandleView$2) self).this$0;
                    api.com.google.android.material.bottomsheet.BottomSheetDragHandleView.access$100(arg1);
                case 2:
                    return;
            }
        }
    }
}
