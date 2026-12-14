package lowered.com.google.android.material.floatingactionbutton;

/** com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$HideStrategy */
public final class ExtendedFloatingActionButton$HideStrategy {
    public boolean isCancelled;
    /** Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Lcom/google/android/material/floatingactionbutton/AnimatorTracker;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$HideStrategy) self).this$0 = arg1;
        ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).$init(arg1, arg2);
        return;
    }

    /** getDefaultMotionSpecResource()I */
    public static int getDefaultMotionSpecResource(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$animator.mtrl_extended_fab_hide_motion_spec;
        return i0;
    }

    /** onAnimationCancel()V */
    public static void onAnimationCancel(Object self) throws Throwable {
        int i0 = 0;
        ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).$parent$onAnimationCancel();
        i0 = 1;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$HideStrategy) self).isCancelled = i0;
        return;
    }

    /** onAnimationEnd()V */
    public static void onAnimationEnd(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).$parent$onAnimationEnd();
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$HideStrategy) self).this$0;
                    i1 = 0;
                    o1 = null;
                    api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$702(o0, i1);
                    i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$HideStrategy) self).isCancelled;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$HideStrategy) self).this$0;
                    i1 = 8;
                    ((api.android.view.View) o0).setVisibility(i1);
                case 2:
                    return;
            }
        }
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).$parent$onAnimationStart(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$HideStrategy) self).isCancelled = iA1;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$HideStrategy) self).this$0;
        ((api.android.view.View) o0).setVisibility(iA1);
        arg1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$HideStrategy) self).this$0;
        i0 = 1;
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
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$HideStrategy) self).this$0;
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$OnChangedCallback) arg1).onHidden(o0);
                case 2:
                    return;
            }
        }
    }

    /** performNow()V */
    public static void performNow(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$HideStrategy) self).this$0;
        i1 = 8;
        ((api.android.view.View) o0).setVisibility(i1);
        return;
    }

    /** shouldCancel()Z */
    public static int shouldCancel(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$HideStrategy) self).this$0;
        i0 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$900(o0);
        return i0;
    }
}
