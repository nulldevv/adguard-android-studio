package lowered.o3;

/** Flow.kt (o3.e) */
public final class Flow {
    /** Lo3/e$a; */
    public static Object e;
    /** LC3/n; */
    public static Object f;
    public String name;
    /** Ljava/util/List; */
    public Object operations;
    /** Lm3/b; */
    public Object cancelledHolder;
    /** Lm3/b; */
    public Object currentOperation;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.o3.Flow$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o3.Flow$a) o0).$init(o1);
        api.o3.Flow.e = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.o3.Flow.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.o3.Flow.f = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/util/List;)V */
    public static void initialize(Object self, Object name, Object operations) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "operations";
        api.kotlin.jvm.internal.Intrinsics.g(operations, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o3.Flow) self).name = name;
        ((api.o3.Flow) self).operations = operations;
        name = api.m3.AtomicHolder.$allocate();
        operations = api.java.lang.Boolean.FALSE;
        ((api.m3.AtomicHolder) name).$init(operations);
        ((api.o3.Flow) self).cancelledHolder = name;
        name = api.m3.AtomicHolder.$allocate();
        iA2 = 0;
        operations = null;
        ((api.m3.AtomicHolder) name).$init(operations);
        ((api.o3.Flow) self).currentOperation = name;
        return;
    }

    /** a(Lo3/e;)Lm3/b; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.o3.Flow) arg1).cancelledHolder;
        return arg1;
    }

    /** f(Lo3/e;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void f(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.o3.Flow$d.$allocate();
                    oA3 = api.o3.Flow.f;
                    ((api.o3.Flow$d) arg3).$init(oA3);
                case 2:
                    ((api.o3.Flow) arg1).e(arg2, arg3);
                    return;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o3.Flow) self).cancelledHolder;
                    o0 = ((api.m3.AtomicHolder) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.o3.Flow) self).name;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Flow \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = "\' already cancelled";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.o3.Flow.f(self, o0, o2, i1, o2);
                    return;
                case 2:
                    o0 = "Canceling manually";
                    api.o3.Flow.f(self, o0, o2, i1, o2);
                    o0 = ((api.o3.Flow) self).cancelledHolder;
                    o3 = api.java.lang.Boolean.TRUE;
                    ((api.m3.AtomicHolder) o0).setValue(o3);
                    o0 = ((api.o3.Flow) self).currentOperation;
                    o0 = ((api.m3.AtomicHolder) o0).getValue();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Current operation exists: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(i0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.o3.Flow.f(self, o0, o2, i1, o2);
                    o0 = ((api.o3.Flow) self).currentOperation;
                    o0 = ((api.m3.AtomicHolder) o0).getValue();
                    i3 = (o0 instanceof api.o3.FlowOperations$c ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.o3.FlowOperations$c.class);
                    block = 8; continue;
                case 7:
                    o0 = o2;
                case 8:
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    o3 = "The current operation is Cancellable, trying to cancel it";
                    api.o3.Flow.f(self, o3, o2, i1, o2);
                    o0 = ((api.o3.FlowOperations$c) o0).getOnCancel();
                    ((api.t7.Functions$a) o0).invoke();
                    return;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o3.Flow) self).operations;
                    i0 = ((api.java.util.List) o0).size();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Operations size: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ", starting to process";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    api.o3.Flow.f(self, o0, o1, i2, o1);
                    o0 = ((api.o3.Flow) self).operations;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i3 = 0;
                    o3 = null;
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 11; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    i5 = i3 + 1;
                    if (i3 >= 0) { block = 4; continue; }
                case 3:
                    api.f7.q.w();
                case 4:
                    o4 = bridge.Runtime.cast(o4, api.o3.FlowOperations$h.class);
                    o3 = ((api.o3.Flow) self).cancelledHolder;
                    o3 = ((api.m3.AtomicHolder) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o3 = ((api.o3.Flow) self).currentOperation;
                    ((api.m3.AtomicHolder) o3).setValue(o4);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o6 = "Operation #";
                    ((api.java.lang.StringBuilder) o3).append(o6);
                    ((api.java.lang.StringBuilder) o3).append(i5);
                    o7 = " is processing";
                    ((api.java.lang.StringBuilder) o3).append(o7);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.o3.Flow.f(self, o3, o1, i2, o1);
                    i3 = (o4 instanceof api.o3.FlowOperations$a ? 1 : 0);
                    if (i3 == 0) { block = 9; continue; }
                case 7:
                    o4 = bridge.Runtime.cast(o4, api.o3.FlowOperations$a.class);
                    o3 = api.o3.FlowOperationStatus.$allocate();
                    o7 = api.o3.Flow$b.$allocate();
                    ((api.o3.Flow$b) o7).$init(self);
                    ((api.o3.FlowOperationStatus) o3).$init(o7);
                    o3 = ((api.o3.FlowOperations$a) o4).b(o3);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    if (i3 != 0) { block = 10; continue; }
                case 8:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o6);
                    ((api.java.lang.StringBuilder) o0).append(i5);
                    o3 = " finished negatively, cancelling";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.o3.Flow.f(self, o0, o1, i2, o1);
                    ((api.o3.Flow) self).b();
                    return;
                case 9:
                    o3 = api.o3.FlowOperationStatus.$allocate();
                    o6 = api.o3.Flow$c.$allocate();
                    ((api.o3.Flow$c) o6).$init(self);
                    ((api.o3.FlowOperationStatus) o3).$init(o6);
                    ((api.o3.FlowOperations$h) o4).a(o3);
                case 10:
                    i3 = i5;
                    block = 1; continue;
                case 11:
                    return;
            }
        }
    }

    /** d(Ljava/lang/String;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function2;)V */
    public static void d(Object self, Object message, Object th, Object methodToLog) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.o3.Flow) self).name;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Flow \'";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = "\': ";
        ((api.java.lang.StringBuilder) o1).append(o0);
        ((api.java.lang.StringBuilder) o1).append(message);
        message = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function2) methodToLog).invoke(message, th);
        return;
    }

    /** e(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void e(Object self, Object message, Object methodToLog) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.o3.Flow) self).name;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Flow \'";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = "\': ";
        ((api.java.lang.StringBuilder) o1).append(o0);
        ((api.java.lang.StringBuilder) o1).append(message);
        message = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) methodToLog).invoke(message);
        return;
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o3.Flow) self).cancelledHolder;
                    o0 = ((api.m3.AtomicHolder) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.o3.Flow) self).name;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Flow \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = "\' cancelled, abort flow starting";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.o3.Flow.f(self, o0, o2, i1, o2);
                    return;
                case 2:
                    try {
                        o0 = "Starting";
                        api.o3.Flow.f(self, o0, o2, i1, o2);
                        ((api.o3.Flow) self).c();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    o1 = ((api.o3.Flow) self).name;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Flow operation error occurred, cancel flow \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = "\'";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = api.o3.Flow$e.$allocate();
                    o4 = api.o3.Flow.f;
                    ((api.o3.Flow$e) o3).$init(o4);
                    ((api.o3.Flow) self).d(o1, o0, o3);
                    o0 = ((api.o3.Flow) self).currentOperation;
                    ((api.m3.AtomicHolder) o0).setValue(o2);
                case 5:
                    return;
            }
        }
    }
}
