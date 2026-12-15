package lowered.androidx.lifecycle;

/** RepeatOnLifecycle.kt (androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) */
public final class RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1 {
    /** Lkotlin/jvm/functions/Function2; */
    public Object $block;
    /** LY8/a; */
    public Object $mutex;
    /** Ljava/lang/Object; */
    public Object L$0;
    /** Ljava/lang/Object; */
    public Object L$1;
    public int label;

    /** <init>(LY8/a;Lkotlin/jvm/functions/Function2;Lj7/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) self).$mutex = arg1;
        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) self).$block = arg2;
        iA1 = 2;
        ((api.l7.ContinuationImpl$l) self).$init(iA1, arg3);
        return;
    }

    /** create(Ljava/lang/Object;Lj7/d;)Lj7/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1.$allocate();
        o0 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) self).$mutex;
        o1 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) self).$block;
        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) arg1).$init(o0, o1, arg2);
        return arg1;
    }

    /** invoke(LP8/G;Lj7/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1.class);
        arg2 = api.e7.Unit.a;
        arg1 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.P8.CoroutineScope$G.class);
        arg2 = bridge.Runtime.cast(arg2, api.j7.Continuation$d.class);
        arg1 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k7.b.d();
                    i1 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) self).label;
                    i2 = 2;
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    if (i1 == 0) { block = 9; continue; }
                case 1:
                    if (i1 == i3) { block = 8; continue; }
                case 2:
                    if (i1 != i2) { block = 7; continue; }
                case 3:
                    o0 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) self).L$0;
                    o0 = bridge.Runtime.cast(o0, api.Y8.a.class);
                case 4:
                    try {
                        api.e7.Result$p.b(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 15; continue;
                case 6:
                    arg1 = caughtError;
                    block = 18; continue;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 8:
                    o1 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) self).L$1;
                    o1 = bridge.Runtime.cast(o1, api.kotlin.jvm.functions.Function2.class);
                    o3 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) self).L$0;
                    o3 = bridge.Runtime.cast(o3, api.Y8.a.class);
                    api.e7.Result$p.b(arg1);
                    arg1 = o3;
                    block = 11; continue;
                case 9:
                    api.e7.Result$p.b(arg1);
                    arg1 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) self).$mutex;
                    o1 = ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) self).$block;
                    ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) self).L$0 = arg1;
                    ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) self).L$1 = o1;
                    ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) self).label = i3;
                    o3 = ((api.Y8.a) arg1).a(o4, self);
                    if (o3 != o0) { block = 11; continue; }
                case 10:
                    return o0;
                case 11:
                    try {
                        o3 = api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1.$allocate();
                        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1) o3).$init(o1, o4);
                        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) self).L$0 = arg1;
                        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) self).L$1 = o4;
                        ((api.androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1) self).label = i2;
                        o1 = api.P8.CoroutineScope$H.b(o3, self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 12:
                    if (o1 != o0) { block = 14; continue; }
                case 13:
                    return o0;
                case 14:
                    o0 = arg1;
                case 15:
                    try {
                        arg1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 16:
                    ((api.Y8.a) o0).b(o4);
                    arg1 = api.e7.Unit.a;
                    return arg1;
                case 17:
                    o0 = caughtError;
                    o5 = o0;
                    o0 = arg1;
                    arg1 = o5;
                case 18:
                    ((api.Y8.a) o0).b(o4);
                    throw (Throwable) arg1;
            }
        }
    }
}
