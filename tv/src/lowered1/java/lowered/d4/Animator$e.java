package lowered.d4;

/** Animator.kt (d4.a$e) */
public final class Animator$e {
    public boolean a;
    /** Ljava/util/List; */
    public Object b;
    /** LB6/a; */
    public Object c;

    /** <init>(ZLjava/util/List;LB6/a;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        ((api.d4.Animator$e) self).a = arg1;
        ((api.d4.Animator$e) self).b = arg2;
        ((api.d4.Animator$e) self).c = arg3;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onAnimationCancel(Landroid/animation/Animator;)V */
    public static void onAnimationCancel(Object self, Object animator) throws Throwable {
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object animator) throws Throwable {
        return;
    }

    /** onAnimationRepeat(Landroid/animation/Animator;)V */
    public static void onAnimationRepeat(Object self, Object animator) throws Throwable {
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object animator) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.d4.Animator$e) self).a;
                    if (iA1 == 0) { block = 4; continue; }
                case 1:
                    animator = ((api.d4.Animator$e) self).b;
                    animator = ((api.java.lang.Iterable) animator).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) animator).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) animator).next();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    i1 = 1;
                    ((api.android.view.View) o0).setEnabled(i1);
                    block = 2; continue;
                case 4:
                    animator = ((api.d4.Animator$e) self).c;
                    if (animator == null) { block = 6; continue; }
                case 5:
                    ((api.B6.Functions$a) animator).invoke();
                case 6:
                    return;
            }
        }
    }
}
