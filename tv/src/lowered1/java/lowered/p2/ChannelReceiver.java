package lowered.p2;

/** ChannelReceiver.kt (p2.h) */
public final class ChannelReceiver {
    /** Lp2/e; */
    public Object bus;
    /** Lp2/O; */
    public Object executor;
    /** Ljava/lang/Object; */
    public volatile Object c;
    /** Ljava/lang/Throwable; */
    public volatile Object d;

    /** <init>(Lp2/e;Lp2/O;)V */
    public static void initialize(Object self, Object bus, Object executor) throws Throwable {
        Object o0 = null;
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "executor";
        api.kotlin.jvm.internal.Intrinsics.f(executor, o0);
        ((api.java.lang.Object) self).$init();
        ((api.p2.ChannelReceiver) self).bus = bus;
        ((api.p2.ChannelReceiver) self).executor = executor;
        return;
    }

    /** a(Lp2/h;Ljava/lang/Object;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.p2.ChannelReceiver) arg1).result = arg2;
        return;
    }

    /** b(Lp2/h;Ljava/lang/Throwable;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.p2.ChannelReceiver) arg1).throwable = arg2;
        return;
    }

    /** c(J[Ljava/lang/Object;ZZLkotlin/jvm/functions/Function1;LB6/a;)Ljava/lang/Object; */
    public static Object c(Object self, long timeMillis, Object eventTypes, int receiveLastEvent, int useDebugLog, Object finishIf, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o13 = null, o14 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0, i12 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = eventTypes;
                    o2 = "eventTypes";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = api.p2.CountDownLatch.$allocate();
                    i4 = 1;
                    ((api.p2.CountDownLatch) o3).$init(i4);
                    o4 = api.kotlin.jvm.internal.Ref$D.$allocate();
                    ((api.kotlin.jvm.internal.Ref$D) o4).$init();
                    i5 = java.lang.reflect.Array.getLength(o1);
                    i6 = 0;
                    o6 = null;
                    i7 = i6;
                case 1:
                    if (i7 >= i5) { block = 3; continue; }
                case 2:
                    o9 = ((Object[]) o1)[i7];
                    o8 = ((api.p2.ChannelReceiver) o0).bus;
                    o13 = api.p2.ChannelReceiver$a.$allocate();
                    o14 = finishIf;
                    ((api.p2.ChannelReceiver$a) o13).$init(o3, self, o14, o4);
                    i10 = 0;
                    o10 = null;
                    i11 = receiveLastEvent;
                    i12 = useDebugLog;
                    o8 = ((api.p2.Bus) o8).c(o9, i10, i11, i12, o13);
                    ((api.java.util.List) o2).add(o8);
                    i7 = i7 + 1;
                    block = 1; continue;
                case 3:
                    o1 = ((api.p2.ChannelReceiver) o0).executor;
                    o4 = api.p2.ChannelReceiver$b.$allocate();
                    o5 = arg6;
                    ((api.p2.ChannelReceiver$b) o4).$init(o5, self);
                    ((api.p2.WorkExecutor$O) o1).a(o4);
                    o1 = ((api.p2.ChannelReceiver) o0).throwable;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    l4 = timeMillis;
                    ((api.p2.CountDownLatch) o3).b(l4);
                    o1 = ((api.p2.ChannelReceiver) o0).bus;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    api.p2.Bus$a.b(o1, o2, i6, i3, o4);
                    o1 = ((api.p2.ChannelReceiver) o0).result;
                    return o1;
                case 5:
                    ((api.p2.CountDownLatch) o3).c();
                    throw (Throwable) o1;
            }
        }
    }
}
