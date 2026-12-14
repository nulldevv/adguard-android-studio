package lowered.h5;

/** h5.a$f */
public final class a$f {
    public boolean a;
    /** Ljava/util/List; */
    public Object b;
    /** Lt7/a; */
    public Object c;

    /** <init>(ZLjava/util/List;Lt7/a;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        ((api.h5.a$f) self).a = arg1;
        ((api.h5.a$f) self).b = arg2;
        ((api.h5.a$f) self).c = arg3;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onAnimationCancel(Landroid/animation/Animator;)V */
    public static void onAnimationCancel(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onAnimationRepeat(Landroid/animation/Animator;)V */
    public static void onAnimationRepeat(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.h5.a$f) self).a;
                    if (iA1 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.h5.a$f) self).b;
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    i1 = 1;
                    ((api.android.view.View) o0).setEnabled(i1);
                    block = 2; continue;
                case 4:
                    arg1 = ((api.h5.a$f) self).c;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    ((api.t7.a) arg1).invoke();
                case 6:
                    return;
            }
        }
    }
}
