package lowered.I4;

/** I4.k$d */
public final class k$d {
    /** LI4/k; */
    public Object a;
    /** Landroid/animation/Animator; */
    public Object b;
    /** Landroid/view/ViewGroup; */
    public Object c;
    /** Ly4/p; */
    public Object d;
    public int e;

    /** <init>(LI4/k;Landroid/animation/Animator;Landroid/view/ViewGroup;Ly4/p;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        ((api.I4.k$d) self).a = arg1;
        ((api.I4.k$d) self).b = arg2;
        ((api.I4.k$d) self).c = arg3;
        ((api.I4.k$d) self).d = arg4;
        ((api.I4.k$d) self).e = arg5;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onAnimationCancel(Landroid/animation/Animator;)V */
    public static void onAnimationCancel(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.I4.k$d) self).a;
                    arg1 = api.I4.k.p(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "inflaters";
                    api.kotlin.jvm.internal.p.x(arg1);
                    arg1 = o0;
                case 2:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.B4.a.class);
                    i2 = ((api.B4.a) o2).b();
                    i3 = ((api.I4.k$d) self).e;
                    if (i2 != i3) { block = 3; continue; }
                case 5:
                    o0 = o1;
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.B4.a.class);
                    if (o0 != null) { block = 9; continue; }
                case 7:
                    arg1 = ((api.I4.k$d) self).a;
                    arg1 = api.I4.k.o(arg1);
                    if (arg1 == null) { block = 10; continue; }
                case 8:
                    ((api.t7.a) arg1).invoke();
                    block = 10; continue;
                case 9:
                    arg1 = ((api.I4.k$d) self).c;
                    i1 = ((api.B4.a) o0).d();
                    o2 = ((api.I4.k$d) self).c;
                    o2 = ((api.android.view.View) o2).getContext();
                    arg1 = api.android.transition.Scene.getSceneForLayout(arg1, i1, o2);
                    o1 = api.v4.a.$allocate();
                    i2 = api.i3.f.A;
                    o3 = api.I4.k$c.e;
                    ((api.v4.a) o1).$init(i2, o3);
                    l2 = 300L;
                    ((api.v4.a) o1).d(l2);
                    api.android.transition.TransitionManager.go(arg1, o1);
                    arg1 = ((api.I4.k$d) self).c;
                    ((api.android.view.ViewGroup) arg1).removeAllViews();
                    arg1 = ((api.I4.k$d) self).a;
                    o1 = ((api.I4.k$d) self).c;
                    o2 = ((api.I4.k$d) self).d;
                    api.I4.k.s(arg1, o0, o1, o2);
                case 10:
                    return;
            }
        }
    }

    /** onAnimationRepeat(Landroid/animation/Animator;)V */
    public static void onAnimationRepeat(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        return;
    }
}
