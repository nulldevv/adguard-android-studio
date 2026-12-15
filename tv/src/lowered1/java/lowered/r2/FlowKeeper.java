package lowered.r2;

/** FlowKeeper.kt (r2.f) */
public final class FlowKeeper {
    /** Lr2/f$c; */
    public static Object e;
    /** LF2/n; */
    public static Object f;
    /** Lkotlin/jvm/functions/Function1; */
    public Object runMessage;
    /** Lkotlin/jvm/functions/Function1; */
    public Object runFlow;
    /** Ljava/lang/Object; */
    public Object flowsSync;
    /** Ljava/util/List; */
    public Object flows;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.r2.FlowKeeper$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.r2.FlowKeeper$c) o0).$init(o1);
        api.r2.FlowKeeper.e = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.r2.FlowKeeper.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.r2.FlowKeeper.f = o0;
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object runMessage, Object runFlow) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.r2.FlowKeeper) self).runMessage = runMessage;
        ((api.r2.FlowKeeper) self).runFlow = runFlow;
        runMessage = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) runMessage).$init();
        ((api.r2.FlowKeeper) self).flowsSync = runMessage;
        runMessage = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) runMessage).$init();
        ((api.r2.FlowKeeper) self).flows = runMessage;
        return;
    }

    /** <init>(Lp2/M;)V */
    public static void initialize$2(Object self, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = api.r2.FlowKeeper$a.$allocate();
        o1 = "flow-keeper-flow-messages";
        o1 = ((api.p2.Threading) threading).b(o1);
        ((api.r2.FlowKeeper$a) o0).$init(o1);
        o1 = api.r2.FlowKeeper$b.$allocate();
        o2 = "flow-keeper";
        threading = ((api.p2.Threading) threading).b(o2);
        ((api.r2.FlowKeeper$b) o1).$init(threading);
        ((api.r2.FlowKeeper) self).$init(o0, o1);
        return;
    }

    /** a(Lr2/f;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.r2.FlowKeeper) arg1).n();
        return;
    }

    /** b(Lr2/f;Lr2/g;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.r2.FlowKeeper) arg1).o(arg2);
        return;
    }

    /** h(Lr2/f;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void h(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.r2.FlowKeeper$d.$allocate();
                    oA3 = api.r2.FlowKeeper.f;
                    ((api.r2.FlowKeeper$d) arg3).$init(oA3);
                case 2:
                    ((api.r2.FlowKeeper) arg1).g(arg2, arg3);
                    return;
            }
        }
    }

    /** j(Lr2/f;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void j(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.r2.FlowKeeper$e.$allocate();
                    oA3 = api.r2.FlowKeeper.f;
                    ((api.r2.FlowKeeper$e) arg3).$init(oA3);
                case 2:
                    ((api.r2.FlowKeeper) arg1).i(arg2, arg3);
                    return;
            }
        }
    }

    /** c(Ljava/lang/String;Ljava/util/List;)V */
    public static void c(Object self, Object flowName, Object operations) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = "flowName";
        api.kotlin.jvm.internal.Intrinsics.f(flowName, o0);
        o0 = "operations";
        api.kotlin.jvm.internal.Intrinsics.f(operations, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Cancelling of current flows and enqueueing of the \'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(flowName);
        o1 = "\' flow";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        i1 = 0;
        o1 = null;
        i2 = 2;
        api.r2.FlowKeeper.h(self, o0, o1, i2, o1);
        o0 = api.r2.Flow.$allocate();
        ((api.r2.Flow) o0).$init(flowName, operations);
        flowName = api.r2.FlowMessages$b.$allocate();
        ((api.r2.FlowMessages$b) flowName).$init(o0);
        ((api.r2.FlowKeeper) self).k(flowName);
        return;
    }

    /** d(Ljava/lang/String;[Lr2/h;)V */
    public static void d(Object self, Object flowName, Object operations) throws Throwable {
        Object o0 = null;
        o0 = "flowName";
        api.kotlin.jvm.internal.Intrinsics.f(flowName, o0);
        o0 = "operations";
        api.kotlin.jvm.internal.Intrinsics.f(operations, o0);
        operations = api.n6.i.f(operations);
        ((api.r2.FlowKeeper) self).c(flowName, operations);
        return;
    }

    /** e(Ljava/lang/String;Ljava/util/List;)V */
    public static void e(Object self, Object flowName, Object operations) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = "flowName";
        api.kotlin.jvm.internal.Intrinsics.f(flowName, o0);
        o0 = "operations";
        api.kotlin.jvm.internal.Intrinsics.f(operations, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Enqueueing of the \'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(flowName);
        o1 = "\' flow";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        i1 = 0;
        o1 = null;
        i2 = 2;
        api.r2.FlowKeeper.h(self, o0, o1, i2, o1);
        o0 = api.r2.Flow.$allocate();
        ((api.r2.Flow) o0).$init(flowName, operations);
        flowName = api.r2.FlowMessages$d.$allocate();
        ((api.r2.FlowMessages$d) flowName).$init(o0);
        ((api.r2.FlowKeeper) self).k(flowName);
        return;
    }

    /** f(Ljava/lang/String;[Lr2/h;)V */
    public static void f(Object self, Object flowName, Object operations) throws Throwable {
        Object o0 = null;
        o0 = "flowName";
        api.kotlin.jvm.internal.Intrinsics.f(flowName, o0);
        o0 = "operations";
        api.kotlin.jvm.internal.Intrinsics.f(operations, o0);
        operations = api.n6.i.f(operations);
        ((api.r2.FlowKeeper) self).e(flowName, operations);
        return;
    }

    /** g(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void g(Object self, Object message, Object methodToLog) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Flow keeper: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(message);
        message = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.kotlin.jvm.functions.Function1) methodToLog).invoke(message);
        return;
    }

    /** i(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object message, Object methodToLog) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Actor: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(message);
        message = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.kotlin.jvm.functions.Function1) methodToLog).invoke(message);
        return;
    }

    /** k(Lr2/g;)V */
    public static void k(Object self, Object message) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.r2.FlowKeeper) self).runMessage;
        o1 = api.r2.FlowKeeper$f.$allocate();
        ((api.r2.FlowKeeper$f) o1).$init(self, message);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }

    /** l(Lr2/b;)V */
    public static void l(Object self, Object message) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r2.FlowKeeper) self).flowsSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.r2.FlowKeeper) self).flows;
                        i1 = ((api.java.util.List) o1).size();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Flows size on cancelling and enqueueing: ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(i1);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        i3 = 2;
                        i4 = 0;
                        o4 = null;
                        api.r2.FlowKeeper.j(self, o2, o4, i3, o4);
                        i2 = 1;
                        if (i1 < i2) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.r2.FlowKeeper) self).flows;
                        message = ((api.r2.FlowMessages$b) message).b();
                        ((api.java.util.List) o1).add(i2, message);
                        message = ((api.r2.FlowKeeper) self).flows;
                        message = api.n6.q.U0(message, i3);
                        message = api.n6.q.b1(message);
                        ((api.r2.FlowKeeper) self).flows = message;
                        if (i2 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        message = api.n6.q.o0(message);
                        message = bridge.Runtime.cast(message, api.r2.Flow.class);
                        if (message == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        ((api.r2.Flow) message).b();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        message = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        message = api.r2.FlowMessages$k.b;
                        ((api.r2.FlowKeeper) self).k(message);
                        message = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(o0);
                    return;
                case 10:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) message;
            }
        }
    }

    /** m(Lr2/d;)I */
    public static int m(Object self, Object message) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r2.FlowKeeper) self).flowsSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.r2.FlowKeeper) self).flows;
                        message = ((api.r2.FlowMessages$d) message).b();
                        ((api.java.util.List) o1).add(message);
                        message = ((api.r2.FlowKeeper) self).flows;
                        iA1 = ((api.java.util.List) message).size();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "Flows size on enqueueing: ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(iA1);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        i2 = 2;
                        i3 = 0;
                        o3 = null;
                        api.r2.FlowKeeper.j(self, o1, o3, i2, o3);
                        i1 = 1;
                        if (iA1 < i1) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.r2.FlowMessages$k.b;
                        ((api.r2.FlowKeeper) self).k(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    message = caughtError;
                    block = 6; continue;
                case 5:
                    bridge.Runtime.unlock(o0);
                    return iA1;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) message;
            }
        }
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Starting to process some flows";
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    api.r2.FlowKeeper.h(self, o0, o1, i2, o1);
                case 1:
                    o0 = ((api.r2.FlowKeeper) self).flowsSync;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o3 = ((api.r2.FlowKeeper) self).flows;
                        o3 = api.n6.q.o0(o3);
                        o3 = bridge.Runtime.cast(o3, api.r2.Flow.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    if (o3 == null) { block = 11; continue; }
                case 4:
                    ((api.r2.Flow) o3).g();
                    o0 = ((api.r2.FlowKeeper) self).flowsSync;
                    bridge.Runtime.lock(o0);
                case 5:
                    try {
                        o4 = ((api.r2.FlowKeeper) self).flows;
                        o4 = api.n6.q.o0(o4);
                        i3 = api.kotlin.jvm.internal.Intrinsics.a(o4, o3);
                        if (i3 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o3 = ((api.r2.FlowKeeper) self).flows;
                        i4 = 0;
                        o4 = null;
                        ((api.java.util.List) o3).remove(i4);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o3 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(o0);
                    block = 1; continue;
                case 10:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
                case 11:
                    o0 = "No more flows, finishing";
                    api.r2.FlowKeeper.h(self, o0, o1, i2, o1);
                    return;
                case 12:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** o(Lr2/g;)V */
    public static void o(Object self, Object message) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r2.FlowMessages$g) message).a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Message \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "\' received";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    api.r2.FlowKeeper.j(self, o0, o1, i2, o1);
                    i0 = (message instanceof api.r2.FlowMessages$d ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    message = bridge.Runtime.cast(message, api.r2.FlowMessages$d.class);
                    ((api.r2.FlowKeeper) self).m(message);
                    block = 6; continue;
                case 2:
                    i0 = (message instanceof api.r2.FlowMessages$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    message = bridge.Runtime.cast(message, api.r2.FlowMessages$b.class);
                    ((api.r2.FlowKeeper) self).l(message);
                    block = 6; continue;
                case 4:
                    iA1 = (message instanceof api.r2.FlowMessages$k ? 1 : 0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    message = ((api.r2.FlowKeeper) self).runFlow;
                    o0 = api.r2.FlowKeeper$g.$allocate();
                    ((api.r2.FlowKeeper$g) o0).$init(self);
                    ((api.kotlin.jvm.functions.Function1) message).invoke(o0);
                case 6:
                    return;
            }
        }
    }
}
