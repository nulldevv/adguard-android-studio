package lowered.p2;

/** ChannelExtensions.kt (p2.g) */
public final class ChannelExtensions {
    /** LF2/n; */
    public static Object LOG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.F2.LoggerFactory.a;
        o1 = "ChannelExtensions";
        o0 = ((api.F2.LoggerFactory) o0).a(o1);
        api.p2.ChannelExtensions.LOG = o0;
        return;
    }

    /** a(Lp2/e;Lp2/O;J[Lkotlin/reflect/KClass;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;LB6/a;)Ljava/lang/Object; */
    public static Object a(Object bus, Object executor, long timeMillis, Object eventTypes, Object message, int receiveLastEvent, int useDebugLog, Object finishIf, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i7 = 0, i8 = 0;
        long l3 = 0L;
        o0 = eventTypes;
        o1 = "bus";
        o2 = bus;
        api.kotlin.jvm.internal.Intrinsics.f(bus, o1);
        o1 = "executor";
        o11 = executor;
        api.kotlin.jvm.internal.Intrinsics.f(executor, o1);
        o1 = "eventTypes";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        i1 = java.lang.reflect.Array.getLength(o0);
        o5 = api.java.util.Arrays.copyOf$2(o0, i1);
        l3 = timeMillis;
        o6 = message;
        i7 = receiveLastEvent;
        i8 = useDebugLog;
        o9 = finishIf;
        o10 = arg9;
        o0 = api.p2.ChannelExtensions.c(o2, l3, o5, o6, i7, i8, o9, o10, o11);
        return o0;
    }

    /** b(Lp2/e;Lp2/O;J[Lkotlin/reflect/KClass;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;LB6/a;ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object b(Object arg1, Object arg2, long arg3, Object arg4, Object arg5, int arg6, int arg7, Object arg8, Object arg9, int arg10, Object arg11) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i9 = 0, i10 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg10;
                    i1 = i0 & 16;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o8 = o2;
                    block = 3; continue;
                case 2:
                    o8 = arg5;
                case 3:
                    i1 = i0 & 32;
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i9 = i3;
                    block = 6; continue;
                case 5:
                    i9 = arg6;
                case 6:
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i10 = i3;
                    block = 9; continue;
                case 8:
                    i10 = arg7;
                case 9:
                    i1 = i0 & 128;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o11 = o2;
                    block = 12; continue;
                case 11:
                    o11 = arg8;
                case 12:
                    i0 = i0 & 256;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o12 = o2;
                    block = 15; continue;
                case 14:
                    o12 = arg9;
                case 15:
                    o3 = arg1;
                    o4 = arg2;
                    l5 = arg3;
                    o7 = arg4;
                    o0 = api.p2.ChannelExtensions.a(o3, o4, l5, o7, o8, i9, i10, o11, o12);
                    return o0;
            }
        }
    }

    /** c(Lp2/e;J[Ljava/lang/Object;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;LB6/a;Lp2/O;)Ljava/lang/Object; */
    public static Object c(Object bus, long timeMillis, Object eventTypes, Object message, int receiveLastEvent, int useDebugLog, Object finishIf, Object arg8, Object executor) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o10 = null, o11 = null, o12 = null;
        int i3 = 0, i8 = 0, i9 = 0, i12 = 0;
        long l3 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = bus;
                    o1 = message;
                    o2 = executor;
                    o3 = "bus";
                    api.kotlin.jvm.internal.Intrinsics.f(bus, o3);
                    o3 = "eventTypes";
                    o7 = eventTypes;
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o3);
                    o3 = "executor";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    l3 = 1L;
                    i3 = Long.compare(timeMillis, l3);
                    i12 = 0;
                    o12 = null;
                    if (i3 >= 0) { block = 2; continue; }
                case 1:
                    return o12;
                case 2:
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = ": ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    o1 = "";
                case 5:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "The \'receive\' channel related function is starting";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = api.p2.ChannelExtensions.LOG;
                    if (useDebugLog == 0) { block = 7; continue; }
                case 6:
                    ((api.F2.Logger) o3).debug(o1);
                    block = 8; continue;
                case 7:
                    ((api.F2.Logger) o3).info(o1);
                case 8:
                    try {
                        o4 = api.p2.ChannelReceiver.$allocate();
                        ((api.p2.ChannelReceiver) o4).$init(bus, o2);
                        l5 = timeMillis;
                        o7 = eventTypes;
                        i8 = receiveLastEvent;
                        i9 = useDebugLog;
                        o10 = finishIf;
                        o11 = arg8;
                        o0 = ((api.p2.ChannelReceiver) o4).c(l5, o7, i8, i9, o10, o11);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    return o0;
                case 10:
                    o0 = caughtError;
                    o1 = api.p2.ChannelExtensions.LOG;
                    o2 = "The error occurred while receiving events through ChannelReceiver";
                    ((api.F2.Logger) o1).error(o2, o0);
                    return o12;
            }
        }
    }

    /** d(Lp2/e;J[Ljava/lang/Object;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;LB6/a;Lp2/O;ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object d(Object arg1, long arg2, Object arg3, Object arg4, int arg5, int arg6, Object arg7, Object arg8, Object arg9, int arg10, Object arg11) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o6 = null, o7 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i8 = 0, i9 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg10;
                    i1 = i0 & 8;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o7 = o2;
                    block = 3; continue;
                case 2:
                    o7 = arg4;
                case 3:
                    i1 = i0 & 16;
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i8 = i3;
                    block = 6; continue;
                case 5:
                    i8 = arg5;
                case 6:
                    i1 = i0 & 32;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i9 = i3;
                    block = 9; continue;
                case 8:
                    i9 = arg6;
                case 9:
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o10 = o2;
                    block = 12; continue;
                case 11:
                    o10 = arg7;
                case 12:
                    i0 = i0 & 128;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o11 = o2;
                    block = 15; continue;
                case 14:
                    o11 = arg8;
                case 15:
                    o3 = arg1;
                    l4 = arg2;
                    o6 = arg3;
                    o12 = arg9;
                    o0 = api.p2.ChannelExtensions.c(o3, l4, o6, o7, i8, i9, o10, o11, o12);
                    return o0;
            }
        }
    }
}
