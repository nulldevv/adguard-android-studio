package lowered.com.google.android.material.bottomappbar;

/** com.google.android.material.bottomappbar.BottomAppBar$9 */
public final class BottomAppBar$9 {
    /** Lcom/google/android/material/bottomappbar/BottomAppBar; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/bottomappbar/BottomAppBar;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar$9) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar$9) self).this$0;
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar) o0).fabAnimationListener;
                    ((api.android.animation.AnimatorListenerAdapter) o0).onAnimationStart(arg1);
                    arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$9) self).this$0;
                    arg1 = api.com.google.android.material.bottomappbar.BottomAppBar.access$2300(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.bottomappbar.BottomAppBar$9) self).this$0;
                    i0 = Float.floatToRawIntBits(api.com.google.android.material.bottomappbar.BottomAppBar.access$2400(o0));
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) arg1).setTranslationX(Float.intBitsToFloat(i0));
                case 2:
                    return;
            }
        }
    }
}
