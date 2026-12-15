package lowered.androidx.window.layout;

/** WindowInfoTrackerImpl.kt (androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) */
public final class WindowInfoTrackerImpl$windowLayoutInfo$1 {
    /** Landroid/app/Activity; */
    public Object $activity;
    /** Ljava/lang/Object; */
    public Object L$0;
    /** Ljava/lang/Object; */
    public Object L$1;
    /** Ljava/lang/Object; */
    public Object L$2;
    public int label;
    /** Landroidx/window/layout/WindowInfoTrackerImpl; */
    public Object this$0;

    /** <init>(Landroidx/window/layout/WindowInfoTrackerImpl;Landroid/app/Activity;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).this$0 = arg1;
        ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).$activity = arg2;
        iA1 = 2;
        ((api.t6.ContinuationImpl$l) self).$init(iA1, arg3);
        return;
    }

    /** d(LZ7/d;Landroidx/window/layout/WindowLayoutInfo;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1.invokeSuspend$lambda$u002d0(arg1, arg2);
        return;
    }

    /** invokeSuspend$lambda-0(LZ7/d;Landroidx/window/layout/WindowLayoutInfo;)V */
    public static void invokeSuspend$lambda$u002d0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "info";
        api.kotlin.jvm.internal.Intrinsics.e(arg2, o0);
        ((api.Z7.Channel$u) arg1).l(arg2);
        return;
    }

    /** create(Ljava/lang/Object;Lr6/d;)Lr6/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1.$allocate();
        o1 = ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).this$0;
        o2 = ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).$activity;
        ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) o0).$init(o1, o2, arg2);
        ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) o0).L$0 = arg1;
        return o0;
    }

    /** invoke(La8/f;Lr6/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1.class);
        arg2 = api.m6.Unit.a;
        arg1 = ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.a8.FlowCollector.class);
        arg2 = bridge.Runtime.cast(arg2, api.r6.Continuation$d.class);
        arg1 = ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s6.b.d();
                    i1 = ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).label;
                    i2 = 2;
                    i3 = 1;
                    if (i1 == 0) { block = 11; continue; }
                case 1:
                    if (i1 == i3) { block = 8; continue; }
                case 2:
                    if (i1 != i2) { block = 7; continue; }
                case 3:
                    o1 = ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).L$2;
                    o1 = bridge.Runtime.cast(o1, api.Z7.Channel$f.class);
                    o4 = ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).L$1;
                    o4 = bridge.Runtime.cast(o4, api.androidx.core.util.Consumer.class);
                    o5 = ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).L$0;
                    o5 = bridge.Runtime.cast(o5, api.a8.FlowCollector.class);
                case 4:
                    try {
                        api.m6.Result$p.b(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    arg1 = o5;
                    block = 13; continue;
                case 6:
                    arg1 = caughtError;
                    block = 21; continue;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 8:
                    o1 = ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).L$2;
                    o1 = bridge.Runtime.cast(o1, api.Z7.Channel$f.class);
                    o4 = ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).L$1;
                    o4 = bridge.Runtime.cast(o4, api.androidx.core.util.Consumer.class);
                    o5 = ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).L$0;
                    o5 = bridge.Runtime.cast(o5, api.a8.FlowCollector.class);
                case 9:
                    try {
                        api.m6.Result$p.b(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    block = 16; continue;
                case 11:
                    api.m6.Result$p.b(arg1);
                    arg1 = ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).L$0;
                    arg1 = bridge.Runtime.cast(arg1, api.a8.FlowCollector.class);
                    o1 = api.Z7.BufferOverflow.DROP_OLDEST;
                    i4 = 4;
                    i5 = 10;
                    i6 = 0;
                    o6 = null;
                    o1 = api.Z7.Channel$g.b(i5, o1, o6, i4, o6);
                    o4 = api.androidx.window.layout.e.$allocate();
                    ((api.androidx.window.layout.e) o4).$init(o1);
                    o5 = ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).this$0;
                    o5 = api.androidx.window.layout.WindowInfoTrackerImpl.access$getWindowBackend$p(o5);
                    o6 = ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).$activity;
                    o7 = api.androidx.profileinstaller.b.$allocate();
                    ((api.androidx.profileinstaller.b) o7).$init();
                    ((api.androidx.window.layout.WindowBackend) o5).registerLayoutChangeCallback(o6, o7, o4);
                case 12:
                    try {
                        o1 = ((api.Z7.Channel$t) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).L$0 = arg1;
                        ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).L$1 = o4;
                        ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).L$2 = o1;
                        ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).label = i3;
                        o5 = ((api.Z7.Channel$f) o1).a(self);
                        if (o5 != o0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    try {
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 15:
                    try {
                        o8 = o5;
                        o5 = arg1;
                        arg1 = o8;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 16:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                        if (iA1 == 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 17:
                    try {
                        arg1 = ((api.Z7.Channel$f) o1).next();
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.window.layout.WindowLayoutInfo.class);
                        ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).L$0 = o5;
                        ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).L$1 = o4;
                        ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).L$2 = o1;
                        ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).label = i2;
                        arg1 = ((api.a8.FlowCollector) o5).emit(arg1, self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 18:
                    if (arg1 != o0) { block = 5; continue; }
                case 19:
                    return o0;
                case 20:
                    arg1 = ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).this$0;
                    arg1 = api.androidx.window.layout.WindowInfoTrackerImpl.access$getWindowBackend$p(arg1);
                    ((api.androidx.window.layout.WindowBackend) arg1).unregisterLayoutChangeCallback(o4);
                    arg1 = api.m6.Unit.a;
                    return arg1;
                case 21:
                    o0 = ((api.androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1) self).this$0;
                    o0 = api.androidx.window.layout.WindowInfoTrackerImpl.access$getWindowBackend$p(o0);
                    ((api.androidx.window.layout.WindowBackend) o0).unregisterLayoutChangeCallback(o4);
                    throw (Throwable) arg1;
            }
        }
    }
}
