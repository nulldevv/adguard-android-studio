package lowered.com.google.android.material.bottomappbar;

/** com.google.android.material.bottomappbar.BottomAppBar$7 */
public final class BottomAppBar$7 {
    public boolean cancelled;
    /** Lcom/google/android/material/bottomappbar/BottomAppBar; */
    public Object this$0;
    /** Landroidx/appcompat/widget/ActionMenuView; */
    public Object val$actionMenuView;
    public boolean val$targetAttached;
    public int val$targetMode;

    /** <init>(Lcom/google/android/material/bottomappbar/BottomAppBar;Landroidx/appcompat/widget/ActionMenuView;IZ)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar$7) self).this$0 = arg1;
        ((api.com.google.android.material.bottomappbar.BottomAppBar$7) self).val$actionMenuView = arg2;
        ((api.com.google.android.material.bottomappbar.BottomAppBar$7) self).val$targetMode = arg3;
        ((api.com.google.android.material.bottomappbar.BottomAppBar$7) self).val$targetAttached = arg4;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationCancel(Landroid/animation/Animator;)V */
    public static void onAnimationCancel(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        ((api.com.google.android.material.bottomappbar.BottomAppBar$7) self).cancelled = iA1;
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$7) self).cancelled;
                    if (iA1 != 0) { block = 5; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$7) self).this$0;
                    iA1 = api.com.google.android.material.bottomappbar.BottomAppBar.access$2100(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar$7) self).this$0;
                    i1 = api.com.google.android.material.bottomappbar.BottomAppBar.access$2100(o0);
                    ((api.com.google.android.material.bottomappbar.BottomAppBar) o0).replaceMenu(i1);
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar$7) self).this$0;
                    o1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$7) self).val$actionMenuView;
                    i2 = ((api.com.google.android.material.bottomappbar.BottomAppBar$7) self).val$targetMode;
                    i3 = ((api.com.google.android.material.bottomappbar.BottomAppBar$7) self).val$targetAttached;
                    api.com.google.android.material.bottomappbar.BottomAppBar.access$2200(o0, o1, i2, i3, iA1);
                case 5:
                    return;
            }
        }
    }
}
