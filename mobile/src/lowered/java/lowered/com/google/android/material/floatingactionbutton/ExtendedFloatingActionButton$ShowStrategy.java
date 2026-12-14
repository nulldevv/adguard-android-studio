package lowered.com.google.android.material.floatingactionbutton;

/** com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ShowStrategy */
public final class ExtendedFloatingActionButton$ShowStrategy {
    /** Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Lcom/google/android/material/floatingactionbutton/AnimatorTracker;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ShowStrategy) self).this$0 = arg1;
        ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).$init(arg1, arg2);
        return;
    }

    /** getDefaultMotionSpecResource()I */
    public static int getDefaultMotionSpecResource(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$animator.mtrl_extended_fab_show_motion_spec;
        return i0;
    }

    /** onAnimationEnd()V */
    public static void onAnimationEnd(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).$parent$onAnimationEnd();
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ShowStrategy) self).this$0;
        i1 = 0;
        o1 = null;
        api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$702(o0, i1);
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).$parent$onAnimationStart(arg1);
        arg1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ShowStrategy) self).this$0;
        i0 = 0;
        o0 = null;
        ((api.android.view.View) arg1).setVisibility(i0);
        arg1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ShowStrategy) self).this$0;
        i0 = 2;
        api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$702(arg1, i0);
        return;
    }

    /** onChange(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OnChangedCallback;)V */
    public static void onChange(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ShowStrategy) self).this$0;
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$OnChangedCallback) arg1).onShown(o0);
                case 2:
                    return;
            }
        }
    }

    /** performNow()V */
    public static void performNow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ShowStrategy) self).this$0;
        i1 = 0;
        o1 = null;
        ((api.android.view.View) o0).setVisibility(i1);
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ShowStrategy) self).this$0;
        i1 = 0x3f800000;
        ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i1));
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ShowStrategy) self).this$0;
        ((api.android.view.View) o0).setScaleY(Float.intBitsToFloat(i1));
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ShowStrategy) self).this$0;
        ((api.android.view.View) o0).setScaleX(Float.intBitsToFloat(i1));
        return;
    }

    /** shouldCancel()Z */
    public static int shouldCancel(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ShowStrategy) self).this$0;
        i0 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$800(o0);
        return i0;
    }
}
