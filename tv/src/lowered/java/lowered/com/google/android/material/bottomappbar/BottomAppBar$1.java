package lowered.com.google.android.material.bottomappbar;

/** com.google.android.material.bottomappbar.BottomAppBar$1 */
public final class BottomAppBar$1 {
    /** Lcom/google/android/material/bottomappbar/BottomAppBar; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/bottomappbar/BottomAppBar;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar$1) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$1) self).this$0;
                    iA1 = api.com.google.android.material.bottomappbar.BottomAppBar.access$000(arg1);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$1) self).this$0;
                    i0 = api.com.google.android.material.bottomappbar.BottomAppBar.access$100(arg1);
                    o1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$1) self).this$0;
                    i1 = api.com.google.android.material.bottomappbar.BottomAppBar.access$200(o1);
                    api.com.google.android.material.bottomappbar.BottomAppBar.access$300(arg1, i0, i1);
                case 2:
                    return;
            }
        }
    }
}
