package lowered.com.google.android.material.floatingactionbutton;

/** com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$2 */
public final class FloatingActionButtonImpl$2 {
    /** Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl; */
    public Object this$0;
    public boolean val$fromUser;
    /** Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl$InternalVisibilityChangedListener; */
    public Object val$listener;

    /** <init>(Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl;ZLcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl$InternalVisibilityChangedListener;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$2) self).this$0 = arg1;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$2) self).val$fromUser = arg2;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$2) self).val$listener = arg3;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$2) self).this$0;
                    i0 = 0;
                    o0 = null;
                    api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.access$002(arg1, i0);
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$2) self).this$0;
                    i0 = 0;
                    o0 = null;
                    api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.access$102(arg1, o0);
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$2) self).val$listener;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$InternalVisibilityChangedListener) arg1).onShown();
                case 2:
                    return;
            }
        }
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$2) self).this$0;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).view;
        i1 = 0;
        o1 = null;
        i2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$2) self).val$fromUser;
        ((api.com.google.android.material.internal.VisibilityAwareImageButton) o0).internalSetVisibility(i1, i2);
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$2) self).this$0;
        i1 = 2;
        api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.access$002(o0, i1);
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$2) self).this$0;
        api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.access$102(o0, arg1);
        return;
    }
}
