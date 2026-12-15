package lowered.com.google.android.material.behavior;

/** SwipeDismissBehavior.java (com.google.android.material.behavior.SwipeDismissBehavior$2) */
public final class SwipeDismissBehavior$2 {
    /** Lcom/google/android/material/behavior/SwipeDismissBehavior; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/behavior/SwipeDismissBehavior;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.behavior.SwipeDismissBehavior$2) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** perform(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityViewCommand$CommandArguments;)Z */
    public static int perform(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$2) self).this$0;
                    iA2 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) arg2).canSwipeDismissView(arg1);
                    i0 = 0;
                    o0 = null;
                    if (iA2 == 0) { block = 12; continue; }
                case 1:
                    iA2 = api.androidx.core.view.ViewCompat.getLayoutDirection(arg1);
                    i1 = 1;
                    if (iA2 != i1) { block = 3; continue; }
                case 2:
                    i0 = i1;
                case 3:
                    arg2 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$2) self).this$0;
                    iA2 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) arg2).swipeDirection;
                    if (iA2 != 0) { block = 5; continue; }
                case 4:
                    if (i0 != 0) { block = 7; continue; }
                case 5:
                    if (iA2 != i1) { block = 8; continue; }
                case 6:
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    iA2 = ((api.android.view.View) arg1).getWidth();
                    iA2 = -iA2;
                    block = 9; continue;
                case 8:
                    iA2 = ((api.android.view.View) arg1).getWidth();
                case 9:
                    api.androidx.core.view.ViewCompat.offsetLeftAndRight(arg1, iA2);
                    iA2 = 0;
                    arg2 = null;
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(iA2));
                    arg2 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$2) self).this$0;
                    arg2 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) arg2).listener;
                    if (arg2 == null) { block = 11; continue; }
                case 10:
                    ((api.com.google.android.material.behavior.SwipeDismissBehavior$OnDismissListener) arg2).onDismiss(arg1);
                case 11:
                    return i1;
                case 12:
                    return i0;
            }
        }
    }
}
