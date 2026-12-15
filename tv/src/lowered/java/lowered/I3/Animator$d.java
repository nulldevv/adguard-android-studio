package lowered.I3;

/** Animator.kt (I3.k$d) */
public final class Animator$d {
    /** LI3/k; */
    public Object a;
    /** Landroid/animation/Animator; */
    public Object b;
    /** Landroid/view/ViewGroup; */
    public Object c;
    /** Lz3/n; */
    public Object d;
    public int e;

    /** <init>(LI3/k;Landroid/animation/Animator;Landroid/view/ViewGroup;Lz3/n;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        ((api.I3.Animator$d) self).a = arg1;
        ((api.I3.Animator$d) self).b = arg2;
        ((api.I3.Animator$d) self).c = arg3;
        ((api.I3.Animator$d) self).d = arg4;
        ((api.I3.Animator$d) self).e = arg5;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onAnimationCancel(Landroid/animation/Animator;)V */
    public static void onAnimationCancel(Object self, Object animator) throws Throwable {
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object animator) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    animator = ((api.I3.Animator$d) self).a;
                    animator = api.I3.SceneDialogViewModel$k.p(animator);
                    i0 = 0;
                    o0 = null;
                    if (animator != null) { block = 2; continue; }
                case 1:
                    animator = "inflaters";
                    api.kotlin.jvm.internal.Intrinsics.w(animator);
                    animator = o0;
                case 2:
                    animator = ((api.java.lang.Iterable) animator).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) animator).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) animator).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.C3.ActInflater.class);
                    i2 = ((api.C3.ActInflater) o2).b();
                    i3 = ((api.I3.Animator$d) self).e;
                    if (i2 != i3) { block = 3; continue; }
                case 5:
                    o0 = o1;
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.C3.ActInflater.class);
                    if (o0 != null) { block = 9; continue; }
                case 7:
                    animator = ((api.I3.Animator$d) self).a;
                    animator = api.I3.SceneDialogViewModel$k.o(animator);
                    if (animator == null) { block = 10; continue; }
                case 8:
                    ((api.B6.Functions$a) animator).invoke();
                    block = 10; continue;
                case 9:
                    animator = ((api.I3.Animator$d) self).c;
                    i1 = ((api.C3.ActInflater) o0).d();
                    o2 = ((api.I3.Animator$d) self).c;
                    o2 = ((api.android.view.View) o2).getContext();
                    animator = api.android.transition.Scene.getSceneForLayout(animator, i1, o2);
                    o1 = api.y3.ResizeFadeInTranslation.$allocate();
                    i2 = api.l2.e.z;
                    o3 = api.I3.SceneDialogViewModel$c.e;
                    ((api.y3.ResizeFadeInTranslation) o1).$init(i2, o3);
                    l2 = 300L;
                    ((api.y3.ResizeFadeInTranslation) o1).d(l2);
                    api.android.transition.TransitionManager.go(animator, o1);
                    animator = ((api.I3.Animator$d) self).c;
                    ((api.android.view.ViewGroup) animator).removeAllViews();
                    animator = ((api.I3.Animator$d) self).a;
                    o1 = ((api.I3.Animator$d) self).c;
                    o2 = ((api.I3.Animator$d) self).d;
                    api.I3.SceneDialogViewModel$k.s(animator, o0, o1, o2);
                case 10:
                    return;
            }
        }
    }

    /** onAnimationRepeat(Landroid/animation/Animator;)V */
    public static void onAnimationRepeat(Object self, Object animator) throws Throwable {
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object animator) throws Throwable {
        return;
    }
}
