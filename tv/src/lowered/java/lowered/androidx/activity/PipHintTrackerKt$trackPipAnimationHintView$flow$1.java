package lowered.androidx.activity;

/** PipHintTracker.kt (androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1) */
public final class PipHintTrackerKt$trackPipAnimationHintView$flow$1 {
    /** Landroid/view/View; */
    public Object $view;
    /** Ljava/lang/Object; */
    public Object L$0;
    public int label;

    /** <init>(Landroid/view/View;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1) self).$view = arg1;
        iA1 = 2;
        ((api.t6.ContinuationImpl$l) self).$init(iA1, arg2);
        return;
    }

    /** d(LZ7/r;Landroid/view/View;IIIIIIII)V */
    public static void d(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10) throws Throwable {
        api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1.invokeSuspend$lambda$0(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10);
        return;
    }

    /** e(LZ7/r;Landroid/view/View;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1.invokeSuspend$lambda$1(arg1, arg2);
        return;
    }

    /** invokeSuspend$lambda$0(LZ7/r;Landroid/view/View;IIIIIIII)V */
    public static void invokeSuspend$lambda$0(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != arg7) { block = 4; continue; }
                case 1:
                    if (arg5 != arg9) { block = 4; continue; }
                case 2:
                    if (arg4 != arg8) { block = 4; continue; }
                case 3:
                    if (arg6 == arg10) { block = 5; continue; }
                case 4:
                    arg2 = api.androidx.activity.PipHintTrackerKt.access$trackPipAnimationHintView$positionInWindow(arg2);
                    ((api.Z7.Channel$u) arg1).l(arg2);
                case 5:
                    return;
            }
        }
    }

    /** invokeSuspend$lambda$1(LZ7/r;Landroid/view/View;)V */
    public static void invokeSuspend$lambda$1(Object arg1, Object arg2) throws Throwable {
        arg2 = api.androidx.activity.PipHintTrackerKt.access$trackPipAnimationHintView$positionInWindow(arg2);
        ((api.Z7.Channel$u) arg1).l(arg2);
        return;
    }

    /** create(Ljava/lang/Object;Lr6/d;)Lr6/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1.$allocate();
        o1 = ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1) self).$view;
        ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1) o0).$init(o1, arg2);
        ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1) o0).L$0 = arg1;
        return o0;
    }

    /** invoke(LZ7/r;Lr6/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1.class);
        arg2 = api.m6.Unit.a;
        arg1 = ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.Z7.Produce$r.class);
        arg2 = bridge.Runtime.cast(arg2, api.r6.Continuation$d.class);
        arg1 = ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s6.b.d();
                    i1 = ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1) self).label;
                    i2 = 1;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    api.m6.Result$p.b(arg1);
                    block = 8; continue;
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    api.m6.Result$p.b(arg1);
                    arg1 = ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1) self).L$0;
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.Produce$r.class);
                    o1 = api.androidx.activity.l.$allocate();
                    ((api.androidx.activity.l) o1).$init(arg1);
                    o3 = ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1) self).$view;
                    o4 = api.androidx.activity.m.$allocate();
                    ((api.androidx.activity.m) o4).$init(arg1, o3);
                    o3 = api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1$attachStateChangeListener$1.$allocate();
                    o5 = ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1) self).$view;
                    ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1$attachStateChangeListener$1) o3).$init(arg1, o5, o4, o1);
                    o5 = api.androidx.activity.Api19Impl.INSTANCE;
                    o6 = ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1) self).$view;
                    i5 = ((api.androidx.activity.Api19Impl) o5).isAttachedToWindow(o6);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    o5 = ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1) self).$view;
                    o5 = api.androidx.activity.PipHintTrackerKt.access$trackPipAnimationHintView$positionInWindow(o5);
                    ((api.Z7.Channel$u) arg1).l(o5);
                    o5 = ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1) self).$view;
                    o5 = ((api.android.view.View) o5).getViewTreeObserver();
                    ((api.android.view.ViewTreeObserver) o5).addOnScrollChangedListener(o4);
                    o5 = ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1) self).$view;
                    ((api.android.view.View) o5).addOnLayoutChangeListener(o1);
                case 6:
                    o5 = ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1) self).$view;
                    ((api.android.view.View) o5).addOnAttachStateChangeListener(o3);
                    o5 = api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1$1.$allocate();
                    o6 = ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1) self).$view;
                    ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1$1) o5).$init(o6, o4, o1, o3);
                    ((api.androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1) self).label = i2;
                    arg1 = api.Z7.Produce$p.a(arg1, o5, self);
                    if (arg1 != o0) { block = 8; continue; }
                case 7:
                    return o0;
                case 8:
                    arg1 = api.m6.Unit.a;
                    return arg1;
            }
        }
    }
}
