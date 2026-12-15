package lowered.h5;

/** Animation.kt (h5.a) */
public final class Animation {
    /** Lh5/a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.h5.Animation.$allocate();
        ((api.h5.Animation) o0).$init();
        api.h5.Animation.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(Lh5/a;Ljava/util/List;JILjava/lang/Object;)Landroid/animation/Animator; */
    public static Object b(Object arg1, Object arg2, long arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 250L;
                case 2:
                    arg1 = ((api.h5.Animation) arg1).a(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** d(Lh5/a;Ljava/util/List;JILjava/lang/Object;)Landroid/animation/Animator; */
    public static Object d(Object arg1, Object arg2, long arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 250L;
                case 2:
                    arg1 = ((api.h5.Animation) arg1).c(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** e(Landroid/view/View;ZJJLt7/a;)Landroid/animation/Animator; */
    public static Object e(Object view, int enableView, long duration, long startDelay, Object doOnStart) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    if (enableView == 0) { block = 2; continue; }
                case 1:
                    enableView = 1;
                    ((api.android.view.View) view).setEnabled(enableView);
                case 2:
                    o0 = api.h5.Animation.a;
                    o1 = view;
                    l2 = duration;
                    l4 = startDelay;
                    view = ((api.h5.Animation) o0).t(o1, l2, l4);
                    oA1 = api.h5.Animator$a.$allocate();
                    ((api.h5.Animator$a) oA1).$init(doOnStart);
                    ((api.android.animation.Animator) view).addListener(oA1);
                    ((api.android.animation.Animator) view).start();
                    return view;
            }
        }
    }

    /** g(Landroid/view/View;ZJJLt7/a;ILjava/lang/Object;)Landroid/animation/Animator; */
    public static Object g(Object arg1, int arg2, long arg3, long arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object oA1 = null, oA2 = null;
        int iA2 = 0, iA3 = 0, iA6 = 0, iA8 = 0;
        long l0 = 0L, l2 = 0L, lA6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg6 & 2;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA1 = null;
                case 2:
                    iA8 = arg6 & 4;
                    if (iA8 == 0) { block = 4; continue; }
                case 3:
                    arg3 = 250L;
                case 4:
                    l0 = arg3;
                    iA2 = arg6 & 8;
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg4 = 0L;
                case 6:
                    l2 = arg4;
                    iA2 = arg6 & 16;
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    iA6 = 0;
                    arg5 = null;
                case 8:
                    arg7 = arg5;
                    oA2 = arg1;
                    iA3 = arg2;
                    arg4 = l0;
                    lA6 = l2;
                    arg1 = api.h5.Animation.e(oA2, iA3, arg4, lA6, arg7);
                    return arg1;
            }
        }
    }

    /** h(Lh5/a;[Landroid/view/View;ZJILjava/lang/Object;)Landroid/animation/Animator; */
    public static Object h(Object arg1, Object arg2, int arg3, long arg4, int arg5, Object arg6) throws Throwable {
        Object oA2 = null;
        int iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 2;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = 250L;
                case 4:
                    arg1 = ((api.h5.Animation) arg1).f(arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** i(Landroid/view/View;ZJJLt7/a;)Landroid/animation/Animator; */
    public static Object i(Object view, int disableView, long duration, long startDelay, Object doOnEnd) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    if (disableView == 0) { block = 2; continue; }
                case 1:
                    disableView = 0;
                    oA1 = null;
                    ((api.android.view.View) view).setEnabled(disableView);
                case 2:
                    o0 = api.h5.Animation.a;
                    o1 = view;
                    l2 = duration;
                    l4 = startDelay;
                    view = ((api.h5.Animation) o0).v(o1, l2, l4);
                    oA1 = api.h5.Animator$b.$allocate();
                    ((api.h5.Animator$b) oA1).$init(doOnEnd);
                    ((api.android.animation.Animator) view).addListener(oA1);
                    ((api.android.animation.Animator) view).start();
                    return view;
            }
        }
    }

    /** k(Landroid/view/View;ZJJLt7/a;ILjava/lang/Object;)Landroid/animation/Animator; */
    public static Object k(Object arg1, int arg2, long arg3, long arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object oA1 = null, oA2 = null;
        int iA2 = 0, iA3 = 0, iA6 = 0, iA8 = 0;
        long l0 = 0L, l2 = 0L, lA6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg6 & 2;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA1 = null;
                case 2:
                    iA8 = arg6 & 4;
                    if (iA8 == 0) { block = 4; continue; }
                case 3:
                    arg3 = 250L;
                case 4:
                    l0 = arg3;
                    iA2 = arg6 & 8;
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg4 = 0L;
                case 6:
                    l2 = arg4;
                    iA2 = arg6 & 16;
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    iA6 = 0;
                    arg5 = null;
                case 8:
                    arg7 = arg5;
                    oA2 = arg1;
                    iA3 = arg2;
                    arg4 = l0;
                    lA6 = l2;
                    arg1 = api.h5.Animation.i(oA2, iA3, arg4, lA6, arg7);
                    return arg1;
            }
        }
    }

    /** l(Lh5/a;[Landroid/view/View;ZJLt7/a;ILjava/lang/Object;)Landroid/animation/Animator; */
    public static Object l(Object arg1, Object arg2, int arg3, long arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, oA2 = null;
        int i2 = 0, iA5 = 0, iA7 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg6 & 2;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    i2 = arg3;
                    arg3 = arg6 & 4;
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg4 = 250L;
                case 4:
                    l3 = arg4;
                    arg3 = arg6 & 8;
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    iA5 = 0;
                    arg5 = null;
                case 6:
                    o5 = arg5;
                    o0 = arg1;
                    o1 = arg2;
                    arg1 = ((api.h5.Animation) o0).j(o1, i2, l3, o5);
                    return arg1;
            }
        }
    }

    /** p(Lh5/a;Landroid/view/View;Landroid/view/View;Lt7/a;ILjava/lang/Object;)Landroid/animation/Animator; */
    public static Object p(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    iA3 = 0;
                    arg4 = null;
                case 2:
                    arg1 = ((api.h5.Animation) arg1).m(arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** q(Lh5/a;Landroid/view/View;[Landroid/view/View;Lt7/a;ILjava/lang/Object;)Landroid/animation/Animator; */
    public static Object q(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    iA3 = 0;
                    arg4 = null;
                case 2:
                    arg1 = ((api.h5.Animation) arg1).n(arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** r(Lh5/a;[Landroid/view/View;Z[Landroid/view/View;ZLt7/a;ILjava/lang/Object;)Landroid/animation/Animator; */
    public static Object r(Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i0 = 0, i3 = 0, i5 = 0, iA5 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg7 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    i3 = i0;
                    block = 3; continue;
                case 2:
                    i3 = arg3;
                case 3:
                    arg3 = arg7 & 8;
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    i5 = i0;
                    block = 6; continue;
                case 5:
                    i5 = arg5;
                case 6:
                    arg3 = arg7 & 16;
                    if (arg3 == 0) { block = 8; continue; }
                case 7:
                    iA5 = 0;
                    arg6 = null;
                case 8:
                    o6 = arg6;
                    o1 = arg1;
                    o2 = arg2;
                    o4 = arg4;
                    arg1 = ((api.h5.Animation) o1).o(o2, i3, o4, i5, o6);
                    return arg1;
            }
        }
    }

    /** u(Lh5/a;Landroid/view/View;JJILjava/lang/Object;)Landroid/animation/Animator; */
    public static Object u(Object arg1, Object arg2, long arg3, long arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0, iA7 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg5 & 2;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 250L;
                case 2:
                    l2 = arg3;
                    iA2 = arg5 & 4;
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg4 = 0L;
                case 4:
                    l4 = arg4;
                    o0 = arg1;
                    o1 = arg2;
                    arg1 = ((api.h5.Animation) o0).t(o1, l2, l4);
                    return arg1;
            }
        }
    }

    /** w(Lh5/a;Landroid/view/View;JJILjava/lang/Object;)Landroid/animation/Animator; */
    public static Object w(Object arg1, Object arg2, long arg3, long arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0, iA7 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg5 & 2;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 250L;
                case 2:
                    l2 = arg3;
                    iA2 = arg5 & 4;
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg4 = 0L;
                case 4:
                    l4 = arg4;
                    o0 = arg1;
                    o1 = arg2;
                    arg1 = ((api.h5.Animation) o0).v(o1, l2, l4);
                    return arg1;
            }
        }
    }

    /** a(Ljava/util/List;J)Landroid/animation/Animator; */
    public static Object a(Object self, Object views, long duration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o10 = null;
        int i2 = 0, i9 = 0, i10 = 0;
        long l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) o0).$init();
                    views = api.f7.q.i0(views);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(views, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    views = ((api.java.lang.Iterable) views).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) views).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) views).next();
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.android.view.View.class);
                    o3 = api.h5.Animation.a;
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    l7 = 0L;
                    l5 = duration;
                    o2 = api.h5.Animation.u(o3, o4, l5, l7, i9, o10);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    ((api.android.animation.AnimatorSet) o0).playTogether$2(o1);
                    return o0;
            }
        }
    }

    /** c(Ljava/util/List;J)Landroid/animation/Animator; */
    public static Object c(Object self, Object views, long duration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o10 = null;
        int i2 = 0, i9 = 0, i10 = 0;
        long l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) o0).$init();
                    views = api.f7.q.i0(views);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(views, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    views = ((api.java.lang.Iterable) views).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) views).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) views).next();
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.android.view.View.class);
                    o3 = api.h5.Animation.a;
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    l7 = 0L;
                    l5 = duration;
                    o2 = api.h5.Animation.w(o3, o4, l5, l7, i9, o10);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    ((api.android.animation.AnimatorSet) o0).playTogether$2(o1);
                    return o0;
            }
        }
    }

    /** f([Landroid/view/View;ZJ)Landroid/animation/Animator; */
    public static Object f(Object self, Object views, int enableViews, long duration) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "views";
                    api.kotlin.jvm.internal.Intrinsics.g(views, o0);
                    views = api.f7.i.G(views);
                    if (enableViews == 0) { block = 4; continue; }
                case 1:
                    oA2 = ((api.java.lang.Iterable) views).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) oA2).next();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    i1 = 1;
                    ((api.android.view.View) o0).setEnabled(i1);
                    block = 2; continue;
                case 4:
                    views = ((api.h5.Animation) self).a(views, duration);
                    ((api.android.animation.Animator) views).start();
                    return views;
            }
        }
    }

    /** j([Landroid/view/View;ZJLt7/a;)Landroid/animation/Animator; */
    public static Object j(Object self, Object views, int disableViews, long duration, Object doOnEnd) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "views";
                    api.kotlin.jvm.internal.Intrinsics.g(views, o0);
                    views = api.f7.i.G(views);
                    if (disableViews == 0) { block = 4; continue; }
                case 1:
                    oA2 = ((api.java.lang.Iterable) views).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) oA2).next();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setEnabled(i1);
                    block = 2; continue;
                case 4:
                    views = ((api.h5.Animation) self).c(views, duration);
                    oA2 = api.h5.Animator$c.$allocate();
                    ((api.h5.Animator$c) oA2).$init(doOnEnd);
                    ((api.android.animation.Animator) views).addListener(oA2);
                    ((api.android.animation.Animator) views).start();
                    return views;
            }
        }
    }

    /** m(Landroid/view/View;Landroid/view/View;Lt7/a;)Landroid/animation/Animator; */
    public static Object m(Object self, Object viewToFadeOut, Object viewToFadeIn, Object doAfterFadeOutAndBeforeFadeIn) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null, o8 = null;
        int i6 = 0, i7 = 0, i8 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L;
        o0 = "viewToFadeOut";
        api.kotlin.jvm.internal.Intrinsics.g(viewToFadeOut, o0);
        o0 = "viewToFadeIn";
        api.kotlin.jvm.internal.Intrinsics.g(viewToFadeIn, o0);
        i7 = 6;
        i8 = 0;
        o8 = null;
        l3 = 0L;
        l5 = 0L;
        o1 = self;
        o2 = viewToFadeOut;
        viewToFadeOut = api.h5.Animation.w(o1, o2, l3, l5, i7, o8);
        i6 = 6;
        i7 = 0;
        o7 = null;
        l2 = 0L;
        l4 = 0L;
        o0 = self;
        o1 = viewToFadeIn;
        viewToFadeIn = api.h5.Animation.u(o0, o1, l2, l4, i6, o7);
        o0 = api.h5.Animator$d.$allocate();
        ((api.h5.Animator$d) o0).$init(doAfterFadeOutAndBeforeFadeIn);
        ((api.android.animation.Animator) viewToFadeIn).addListener(o0);
        doAfterFadeOutAndBeforeFadeIn = api.android.animation.AnimatorSet.$allocate();
        ((api.android.animation.AnimatorSet) doAfterFadeOutAndBeforeFadeIn).$init();
        viewToFadeOut = new api.android.animation.Animator[] {(api.android.animation.Animator) viewToFadeOut, (api.android.animation.Animator) viewToFadeIn};
        ((api.android.animation.AnimatorSet) doAfterFadeOutAndBeforeFadeIn).playSequentially(viewToFadeOut);
        ((api.android.animation.AnimatorSet) doAfterFadeOutAndBeforeFadeIn).start();
        return doAfterFadeOutAndBeforeFadeIn;
    }

    /** n(Landroid/view/View;[Landroid/view/View;Lt7/a;)Landroid/animation/Animator; */
    public static Object n(Object self, Object viewToFadeOut, Object viewsToFadeIn, Object doAfterFadeOutAndBeforeFadeIn) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o8 = null;
        int i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        long l2 = 0L, l3 = 0L, l5 = 0L;
        o0 = "viewToFadeOut";
        api.kotlin.jvm.internal.Intrinsics.g(viewToFadeOut, o0);
        o0 = "viewsToFadeIn";
        api.kotlin.jvm.internal.Intrinsics.g(viewsToFadeIn, o0);
        i7 = 6;
        i8 = 0;
        o8 = null;
        l3 = 0L;
        l5 = 0L;
        o1 = self;
        o2 = viewToFadeOut;
        viewToFadeOut = api.h5.Animation.w(o1, o2, l3, l5, i7, o8);
        o1 = api.f7.i.y0(viewsToFadeIn);
        i4 = 2;
        i5 = 0;
        o5 = null;
        l2 = 0L;
        o0 = self;
        viewsToFadeIn = api.h5.Animation.b(o0, o1, l2, i4, o5);
        o0 = api.h5.Animator$e.$allocate();
        ((api.h5.Animator$e) o0).$init(doAfterFadeOutAndBeforeFadeIn);
        ((api.android.animation.Animator) viewsToFadeIn).addListener(o0);
        doAfterFadeOutAndBeforeFadeIn = api.android.animation.AnimatorSet.$allocate();
        ((api.android.animation.AnimatorSet) doAfterFadeOutAndBeforeFadeIn).$init();
        viewToFadeOut = new api.android.animation.Animator[] {(api.android.animation.Animator) viewToFadeOut, (api.android.animation.Animator) viewsToFadeIn};
        ((api.android.animation.AnimatorSet) doAfterFadeOutAndBeforeFadeIn).playSequentially(viewToFadeOut);
        ((api.android.animation.AnimatorSet) doAfterFadeOutAndBeforeFadeIn).start();
        return doAfterFadeOutAndBeforeFadeIn;
    }

    /** o([Landroid/view/View;Z[Landroid/view/View;ZLt7/a;)Landroid/animation/Animator; */
    public static Object o(Object self, Object viewsToFadeOut, int disableViews, Object viewsToFadeIn, int enableViews, Object doAfterFadeOutAndBeforeFadeIn) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null, oA2 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA3 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "viewsToFadeOut";
                    api.kotlin.jvm.internal.Intrinsics.g(viewsToFadeOut, o0);
                    o0 = "viewsToFadeIn";
                    api.kotlin.jvm.internal.Intrinsics.g(viewsToFadeIn, o0);
                    o2 = api.f7.i.G(viewsToFadeOut);
                    viewsToFadeOut = api.f7.i.G(viewsToFadeIn);
                    if (disableViews == 0) { block = 4; continue; }
                case 1:
                    oA2 = ((api.java.lang.Iterable) o2).iterator();
                case 2:
                    iA3 = ((api.java.util.Iterator) oA2).hasNext();
                    if (iA3 == 0) { block = 4; continue; }
                case 3:
                    viewsToFadeIn = ((api.java.util.Iterator) oA2).next();
                    viewsToFadeIn = bridge.Runtime.cast(viewsToFadeIn, api.android.view.View.class);
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) viewsToFadeIn).setEnabled(i0);
                    block = 2; continue;
                case 4:
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    l3 = 0L;
                    o1 = self;
                    oA2 = api.h5.Animation.d(o1, o2, l3, i5, o6);
                    i7 = 2;
                    i8 = 0;
                    o8 = null;
                    l5 = 0L;
                    o3 = self;
                    o4 = viewsToFadeOut;
                    viewsToFadeIn = api.h5.Animation.b(o3, o4, l5, i7, o8);
                    o0 = api.h5.Animator$f.$allocate();
                    ((api.h5.Animator$f) o0).$init(enableViews, viewsToFadeOut, doAfterFadeOutAndBeforeFadeIn);
                    ((api.android.animation.Animator) viewsToFadeIn).addListener(o0);
                    viewsToFadeOut = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) viewsToFadeOut).$init();
                    oA2 = new api.android.animation.Animator[] {(api.android.animation.Animator) oA2, (api.android.animation.Animator) viewsToFadeIn};
                    ((api.android.animation.AnimatorSet) viewsToFadeOut).playSequentially(oA2);
                    ((api.android.animation.AnimatorSet) viewsToFadeOut).start();
                    return viewsToFadeOut;
            }
        }
    }

    /** s(Landroid/view/ViewGroup;J)Landroid/animation/Animator; */
    public static Object s(Object self, Object viewGroup, long duration) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "viewGroup";
                    api.kotlin.jvm.internal.Intrinsics.g(viewGroup, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = ((api.android.view.ViewGroup) viewGroup).getChildCount();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((api.android.view.ViewGroup) viewGroup).getChildAt(i2);
                    i4 = 2;
                    o4 = new float[i4];
                    ((float[]) o4)[0] = Float.intBitsToFloat(1065353216);
                    ((float[]) o4)[1] = Float.intBitsToFloat(0);
                    o5 = "alpha";
                    o3 = api.android.animation.ObjectAnimator.ofFloat$2(o3, o5, o4);
                    o3 = ((api.android.animation.ObjectAnimator) o3).setDuration(duration);
                    ((api.java.util.ArrayList) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    viewGroup = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) viewGroup).$init();
                    ((api.android.animation.AnimatorSet) viewGroup).playTogether$2(o0);
                    return viewGroup;
            }
        }
    }

    /** t(Landroid/view/View;JJ)Landroid/animation/Animator; */
    public static Object t(Object self, Object view, long duration, long startDelay) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        i0 = Float.floatToRawIntBits(((api.android.view.View) view).getAlpha());
        i1 = 2;
        o1 = new float[i1];
        i2 = 0;
        o2 = null;
        ((float[]) o1)[i2] = Float.intBitsToFloat(i0);
        i0 = 0x3f800000;
        i2 = 1;
        ((float[]) o1)[i2] = Float.intBitsToFloat(i0);
        o0 = "alpha";
        view = api.android.animation.ObjectAnimator.ofFloat$2(view, o0, o1);
        view = ((api.android.animation.ObjectAnimator) view).setDuration(duration);
        ((api.android.animation.Animator) view).setStartDelay(startDelay);
        oA2 = "apply(...)";
        api.kotlin.jvm.internal.Intrinsics.f(view, oA2);
        return view;
    }

    /** v(Landroid/view/View;JJ)Landroid/animation/Animator; */
    public static Object v(Object self, Object view, long duration, long startDelay) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        i0 = Float.floatToRawIntBits(((api.android.view.View) view).getAlpha());
        i1 = 2;
        o1 = new float[i1];
        i2 = 0;
        o2 = null;
        ((float[]) o1)[i2] = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        i2 = 1;
        ((float[]) o1)[i2] = Float.intBitsToFloat(i0);
        o0 = "alpha";
        view = api.android.animation.ObjectAnimator.ofFloat$2(view, o0, o1);
        view = ((api.android.animation.ObjectAnimator) view).setDuration(duration);
        ((api.android.animation.Animator) view).setStartDelay(startDelay);
        oA2 = "apply(...)";
        api.kotlin.jvm.internal.Intrinsics.f(view, oA2);
        return view;
    }
}
