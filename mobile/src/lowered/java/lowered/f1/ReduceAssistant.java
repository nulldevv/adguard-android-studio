package lowered.f1;

/** ReduceAssistant.kt (f1.a) */
public final class ReduceAssistant {
    /** Ljava/util/Map; */
    public Object reduceStrategies;
    /** Lm3/L; */
    public Object singleThread;

    /** <init>(Ljava/util/Map;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object reduceStrategies, Object bus, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = "reduceStrategies";
        api.kotlin.jvm.internal.Intrinsics.g(reduceStrategies, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.f1.ReduceAssistant) self).reduceStrategies = reduceStrategies;
        reduceStrategies = "reduce-assistant";
        reduceStrategies = ((api.m3.Threading) threading).b(reduceStrategies);
        ((api.f1.ReduceAssistant) self).singleThread = reduceStrategies;
        o5 = api.f1.ReduceAssistant$a.$allocate();
        ((api.f1.ReduceAssistant$a) o5).$init(self);
        reduceStrategies = api.T0.StateInfo.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(reduceStrategies);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        return;
    }

    /** a(Lf1/a;)Ljava/util/Map; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.f1.ReduceAssistant) arg1).reduceStrategies;
        return arg1;
    }

    /** b(Lf1/a;LT0/i;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.f1.ReduceAssistant) arg1).c(arg2);
        return;
    }

    /** h(Lf1/a;Lc1/k;JJJJJJJILjava/lang/Object;)V */
    public static void h(Object arg1, Object arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8, long arg9, int arg10, Object arg11) throws Throwable {
        Object oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, lA16 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg10;
                    i1 = i0 & 2;
                    l2 = 0L;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    l4 = l2;
                    block = 3; continue;
                case 2:
                    l4 = arg3;
                case 3:
                    i1 = i0 & 4;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    l6 = l2;
                    block = 6; continue;
                case 5:
                    l6 = arg4;
                case 6:
                    i1 = i0 & 8;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    l8 = l2;
                    block = 9; continue;
                case 8:
                    l8 = arg5;
                case 9:
                    i1 = i0 & 16;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    l10 = l2;
                    block = 12; continue;
                case 11:
                    l10 = arg6;
                case 12:
                    i1 = i0 & 32;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    l12 = l2;
                    block = 15; continue;
                case 14:
                    l12 = arg7;
                case 15:
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    l14 = l2;
                    block = 18; continue;
                case 17:
                    l14 = arg8;
                case 18:
                    i0 = i0 & 128;
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    l2 = arg9;
                case 21:
                    oA2 = arg1;
                    oA3 = arg2;
                    arg4 = l4;
                    arg5 = l6;
                    arg6 = l8;
                    arg7 = l10;
                    arg8 = l12;
                    arg9 = l14;
                    lA16 = l2;
                    ((api.f1.ReduceAssistant) oA2).g(oA3, arg4, arg5, arg6, arg7, arg8, arg9, lA16);
                    return;
            }
        }
    }

    /** c(LT0/i;)V */
    public static void c(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.f1.ReduceAssistant) self).singleThread;
        o1 = api.f1.ReduceAssistant$b.$allocate();
        ((api.f1.ReduceAssistant$b) o1).$init(event, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.f1.ReduceAssistant) self).singleThread;
        o1 = api.f1.ReduceAssistant$c.$allocate();
        ((api.f1.ReduceAssistant$c) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.f1.ReduceAssistant) self).singleThread;
        o1 = api.f1.ReduceAssistant$d.$allocate();
        ((api.f1.ReduceAssistant$d) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** f(Lc1/k;)V */
    public static void f(Object self, Object data) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "data";
        api.kotlin.jvm.internal.Intrinsics.g(data, o0);
        o0 = ((api.f1.ReduceAssistant) self).singleThread;
        o1 = api.f1.ReduceAssistant$e.$allocate();
        ((api.f1.ReduceAssistant$e) o1).$init(self, data);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** g(Lc1/k;JJJJJJJ)V */
    public static void g(Object self, Object data, long blockedAds, long blockedTrackers, long blockedThreats, long totalRequests, long bytesSent, long bytesReceived, long bytesSaved) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o17 = null, o18 = null, o19 = null;
        long l3 = 0L, l5 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L;
        o1 = self;
        o2 = data;
        l3 = blockedAds;
        l5 = blockedTrackers;
        l7 = blockedThreats;
        l9 = totalRequests;
        l11 = bytesSent;
        l13 = bytesReceived;
        l15 = bytesSaved;
        o0 = "data";
        o17 = o1;
        o1 = data;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o1 = self;
        o0 = ((api.f1.ReduceAssistant) o1).singleThread;
        o1 = api.f1.ReduceAssistant$f.$allocate();
        o18 = o0;
        o0 = o1;
        o19 = o1;
        o1 = o17;
        ((api.f1.ReduceAssistant$f) o0).$init(o1, o2, l3, l5, l7, l9, l11, l13, l15);
        o0 = o18;
        o1 = o19;
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
