package lowered.androidx.lifecycle;

/** RepeatOnLifecycle.kt (androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) */
public final class RepeatOnLifecycleKt$repeatOnLifecycle$3$1 {
    /** LX7/G; */
    public Object $$this$coroutineScope;
    /** Lkotlin/jvm/functions/Function2; */
    public Object $block;
    /** Landroidx/lifecycle/Lifecycle$State; */
    public Object $state;
    /** Landroidx/lifecycle/Lifecycle; */
    public Object $this_repeatOnLifecycle;
    /** Ljava/lang/Object; */
    public Object L$0;
    /** Ljava/lang/Object; */
    public Object L$1;
    /** Ljava/lang/Object; */
    public Object L$2;
    /** Ljava/lang/Object; */
    public Object L$3;
    /** Ljava/lang/Object; */
    public Object L$4;
    /** Ljava/lang/Object; */
    public Object L$5;
    public int label;

    /** <init>(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;LX7/G;Lkotlin/jvm/functions/Function2;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) self).$this_repeatOnLifecycle = arg1;
        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) self).$state = arg2;
        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) self).$$this$coroutineScope = arg3;
        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) self).$block = arg4;
        iA1 = 2;
        ((api.t6.ContinuationImpl$l) self).$init(iA1, arg5);
        return;
    }

    /** create(Ljava/lang/Object;Lr6/d;)Lr6/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        arg1 = api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1.$allocate();
        o1 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) self).$this_repeatOnLifecycle;
        o2 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) self).$state;
        o3 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) self).$$this$coroutineScope;
        o4 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) self).$block;
        o0 = arg1;
        o5 = arg2;
        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o0).$init(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** invoke(LX7/G;Lr6/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1.class);
        arg2 = api.m6.Unit.a;
        arg1 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.X7.CoroutineScope$G.class);
        arg2 = bridge.Runtime.cast(arg2, api.r6.Continuation$d.class);
        arg1 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = api.s6.b.d();
                    i2 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).label;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i2 == 0) { block = 7; continue; }
                case 1:
                    if (i2 != i4) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).L$5;
                    o0 = bridge.Runtime.cast(o0, api.kotlin.jvm.functions.Function2.class);
                    o0 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).L$4;
                    o0 = bridge.Runtime.cast(o0, api.X7.CoroutineScope$G.class);
                    o0 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).L$3;
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.Lifecycle.class);
                    o0 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).L$2;
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.Lifecycle$State.class);
                    o0 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).L$1;
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.kotlin.jvm.internal.Ref$F.class);
                    o0 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).L$0;
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.kotlin.jvm.internal.Ref$F.class);
                case 3:
                    try {
                        api.m6.Result$p.b(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 17; continue;
                case 5:
                    o0 = caughtError;
                    block = 22; continue;
                case 6:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o2 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) o0).$init(o2);
                    throw (Throwable) o0;
                case 7:
                    api.m6.Result$p.b(arg1);
                    o2 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).$this_repeatOnLifecycle;
                    o2 = ((api.androidx.lifecycle.Lifecycle) o2).getCurrentState();
                    o5 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (o2 != o5) { block = 9; continue; }
                case 8:
                    o0 = api.m6.Unit.a;
                    return o0;
                case 9:
                    o2 = api.kotlin.jvm.internal.Ref$F.$allocate();
                    ((api.kotlin.jvm.internal.Ref$F) o2).$init();
                    o13 = api.kotlin.jvm.internal.Ref$F.$allocate();
                    ((api.kotlin.jvm.internal.Ref$F) o13).$init();
                case 10:
                    try {
                        o5 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).$state;
                        o14 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).$this_repeatOnLifecycle;
                        o8 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).$$this$coroutineScope;
                        o12 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).$block;
                        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).L$0 = o2;
                        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).L$1 = o13;
                        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).L$2 = o5;
                        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).L$3 = o14;
                        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).L$4 = o8;
                        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).L$5 = o12;
                        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).label = i4;
                        o15 = api.X7.CancellableContinuationImpl$m.$allocate();
                        o6 = api.s6.b.c(self);
                        ((api.X7.CancellableContinuationImpl$m) o15).$init(o6, i4);
                        ((api.X7.CancellableContinuationImpl$m) o15).z();
                        o6 = api.androidx.lifecycle.Lifecycle$Event.Companion;
                        o7 = ((api.androidx.lifecycle.Lifecycle$Event$Companion) o6).upTo(o5);
                        o9 = ((api.androidx.lifecycle.Lifecycle$Event$Companion) o6).downFrom(o5);
                        i5 = 0;
                        o5 = null;
                        o11 = api.g8.Mutex$c.b(i5, i4, o3);
                        o10 = api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1.$allocate();
                        o5 = o10;
                        o6 = o7;
                        o7 = o2;
                        o3 = o10;
                        o10 = o15;
                        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1) o5).$init(o6, o7, o8, o9, o10, o11, o12);
                        ((api.kotlin.jvm.internal.Ref$F) o13).e = o3;
                        o5 = "null cannot be cast to non-null type androidx.lifecycle.LifecycleEventObserver";
                        api.kotlin.jvm.internal.Intrinsics.d(o3, o5);
                        o10 = o3;
                        o10 = bridge.Runtime.cast(o10, api.androidx.lifecycle.LifecycleEventObserver.class);
                        ((api.androidx.lifecycle.Lifecycle) o14).addObserver(o10);
                        o3 = ((api.X7.CancellableContinuationImpl$m) o15).w();
                        o5 = api.s6.b.d();
                        if (o3 != o5) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    try {
                        api.t6.DebugProbes.c(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    block = 14; continue;
                case 13:
                    o0 = caughtError;
                    o5 = o2;
                    o2 = o13;
                    block = 22; continue;
                case 14:
                    if (o3 != o0) { block = 16; continue; }
                case 15:
                    return o0;
                case 16:
                    o5 = o2;
                    o2 = o13;
                case 17:
                    o0 = ((api.kotlin.jvm.internal.Ref$F) o5).e;
                    o0 = bridge.Runtime.cast(o0, api.X7.Job$n0.class);
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    i3 = 0;
                    o3 = null;
                    api.X7.Job$a.a(o0, o3, i4, o3);
                case 19:
                    o0 = ((api.kotlin.jvm.internal.Ref$F) o2).e;
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.LifecycleEventObserver.class);
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    o2 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).$this_repeatOnLifecycle;
                    ((api.androidx.lifecycle.Lifecycle) o2).removeObserver(o0);
                case 21:
                    o0 = api.m6.Unit.a;
                    return o0;
                case 22:
                    o3 = ((api.kotlin.jvm.internal.Ref$F) o5).e;
                    o3 = bridge.Runtime.cast(o3, api.X7.Job$n0.class);
                    if (o3 == null) { block = 24; continue; }
                case 23:
                    i5 = 0;
                    o5 = null;
                    api.X7.Job$a.a(o3, o5, i4, o5);
                case 24:
                    o2 = ((api.kotlin.jvm.internal.Ref$F) o2).e;
                    o2 = bridge.Runtime.cast(o2, api.androidx.lifecycle.LifecycleEventObserver.class);
                    if (o2 == null) { block = 26; continue; }
                case 25:
                    o3 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1) o1).$this_repeatOnLifecycle;
                    ((api.androidx.lifecycle.Lifecycle) o3).removeObserver(o2);
                case 26:
                    throw (Throwable) o0;
            }
        }
    }
}
