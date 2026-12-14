package lowered.com.google.android.material.floatingactionbutton;

/** com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1 */
public final class FloatingActionButtonImpl$1 {
    public boolean cancelled;
    /** Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl; */
    public Object this$0;
    public boolean val$fromUser;
    /** Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl$InternalVisibilityChangedListener; */
    public Object val$listener;

    /** <init>(Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl;ZLcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl$InternalVisibilityChangedListener;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1) self).this$0 = arg1;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1) self).val$fromUser = arg2;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1) self).val$listener = arg3;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationCancel(Landroid/animation/Animator;)V */
    public static void onAnimationCancel(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1) self).cancelled = iA1;
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1) self).this$0;
                    i0 = 0;
                    o0 = null;
                    api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.access$002(arg1, i0);
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1) self).this$0;
                    i0 = 0;
                    o0 = null;
                    api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.access$102(arg1, o0);
                    iA1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1) self).cancelled;
                    if (iA1 != 0) { block = 6; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1) self).this$0;
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) arg1).view;
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1) self).val$fromUser;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i1 = 8;
                    block = 4; continue;
                case 3:
                    i1 = 4;
                case 4:
                    ((api.com.google.android.material.internal.VisibilityAwareImageButton) arg1).internalSetVisibility(i1, i0);
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1) self).val$listener;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$InternalVisibilityChangedListener) arg1).onHidden();
                case 6:
                    return;
            }
        }
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1) self).this$0;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o0).view;
        i1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1) self).val$fromUser;
        i2 = 0;
        o2 = null;
        ((api.com.google.android.material.internal.VisibilityAwareImageButton) o0).internalSetVisibility(i2, i1);
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1) self).this$0;
        i1 = 1;
        api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.access$002(o0, i1);
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1) self).this$0;
        api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.access$102(o0, arg1);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1) self).cancelled = i2;
        return;
    }
}
