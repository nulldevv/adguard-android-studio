package lowered.x2;

/** BaseDataModel.kt (x2.a) */
public final class BaseDataModel {
    /** Lp2/K; */
    public Object calculationSerial;
    /** Ljava/lang/Object; */
    public Object data;
    /** Lp2/r; */
    public Object currentCalculationFuture;

    /** <init>(Ljava/lang/String;Lp2/K;)V */
    public static void initialize(Object self, Object customName, Object executor) throws Throwable {
        Object o0 = null;
        o0 = "customName";
        api.kotlin.jvm.internal.Intrinsics.f(customName, o0);
        customName = "executor";
        api.kotlin.jvm.internal.Intrinsics.f(executor, customName);
        ((api.x2.BaseDataModel) self).$init(executor);
        return;
    }

    /** <init>(Lp2/K;)V */
    public static void initialize$2(Object self, Object calculationSerial) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.x2.BaseDataModel) self).calculationSerial = calculationSerial;
        return;
    }

    /** c(Lx2/a;)Lp2/r; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.x2.BaseDataModel) arg1).currentCalculationFuture;
        return arg1;
    }

    /** d(Lx2/a;)Ljava/lang/Object; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.x2.BaseDataModel) arg1).data;
        return arg1;
    }

    /** e(Lx2/a;Lp2/r;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.x2.BaseDataModel) arg1).currentCalculationFuture = arg2;
        return;
    }

    /** f(Lx2/a;Ljava/lang/Object;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.x2.BaseDataModel) arg1).data = arg2;
        return;
    }

    /** a(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object a(Object self, Object update) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "update";
                    api.kotlin.jvm.internal.Intrinsics.f(update, o0);
                    update = ((api.x2.BaseDataModel) self).l(update);
                    if (update == null) { block = 2; continue; }
                case 1:
                    update = ((api.p2.Future) update).c();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    update = null;
                case 3:
                    return update;
            }
        }
    }

    /** b(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object b(Object self, Object calculate) throws Throwable {
        Object o0 = null;
        o0 = "calculate";
        api.kotlin.jvm.internal.Intrinsics.f(calculate, o0);
        calculate = ((api.x2.BaseDataModel) self).i(calculate);
        calculate = ((api.x2.RequestedData) calculate).a();
        return calculate;
    }

    /** g(Lkotlin/jvm/functions/Function1;)Lx2/f; */
    public static Object g(Object self, Object calculate) throws Throwable {
        Object o0 = null;
        o0 = "calculate";
        api.kotlin.jvm.internal.Intrinsics.f(calculate, o0);
        o0 = api.x2.BaseDataModel$a.e;
        calculate = ((api.x2.BaseDataModel) self).h(calculate, o0);
        return calculate;
    }

    /** get()Ljava/lang/Object; */
    public static Object get(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.x2.BaseDataModel) self).data;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** h(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lx2/f; */
    public static Object h(Object self, Object calculate, Object convert) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "calculate";
                    api.kotlin.jvm.internal.Intrinsics.f(calculate, o0);
                    o0 = "convert";
                    api.kotlin.jvm.internal.Intrinsics.f(convert, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        calculate = ((api.x2.BaseDataModel) self).k(calculate);
                        o0 = api.x2.RequestedData$a.$allocate();
                        ((api.x2.RequestedData$a) o0).$init(calculate);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    calculate = ((api.x2.BaseDataModel) self).o(o0, convert);
                    return calculate;
                case 3:
                    calculate = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) calculate;
            }
        }
    }

    /** i(Lkotlin/jvm/functions/Function1;)Lx2/f; */
    public static Object i(Object self, Object calculate) throws Throwable {
        Object o0 = null;
        o0 = "calculate";
        api.kotlin.jvm.internal.Intrinsics.f(calculate, o0);
        o0 = api.x2.BaseDataModel$b.e;
        calculate = ((api.x2.BaseDataModel) self).j(calculate, o0);
        return calculate;
    }

    /** j(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lx2/f; */
    public static Object j(Object self, Object calculate, Object convert) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "calculate";
                    api.kotlin.jvm.internal.Intrinsics.f(calculate, o0);
                    o0 = "convert";
                    api.kotlin.jvm.internal.Intrinsics.f(convert, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.x2.BaseDataModel) self).data;
                        i1 = 0;
                        o1 = null;
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = (o0 instanceof api.x2.Cachable ? 1 : 0);
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = o0;
                        o2 = bridge.Runtime.cast(o2, api.x2.Cachable.class);
                        i2 = ((api.x2.Cachable) o2).a();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        calculate = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o1 = api.x2.RequestedData$b.$allocate();
                        ((api.x2.RequestedData$b) o1).$init(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        if (o1 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        o0 = ((api.x2.BaseDataModel) self).currentCalculationFuture;
                        if (o0 != null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        o0 = ((api.x2.BaseDataModel) self).k(calculate);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        o1 = api.x2.RequestedData$a.$allocate();
                        ((api.x2.RequestedData$a) o1).$init(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(self);
                    calculate = ((api.x2.BaseDataModel) self).o(o1, convert);
                    return calculate;
                case 13:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) calculate;
            }
        }
    }

    /** k(Lkotlin/jvm/functions/Function1;)Lp2/r; */
    public static Object k(Object self, Object calculate) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.kotlin.jvm.internal.Ref$F.$allocate();
        ((api.kotlin.jvm.internal.Ref$F) o0).$init();
        o1 = ((api.x2.BaseDataModel) self).calculationSerial;
        o2 = api.x2.BaseDataModel$c.$allocate();
        ((api.x2.BaseDataModel$c) o2).$init(self, calculate, o0);
        calculate = api.p2.ReportedFailures$E.b(o1, o2);
        ((api.kotlin.jvm.internal.Ref$F) o0).e = calculate;
        ((api.x2.BaseDataModel) self).currentCalculationFuture = calculate;
        return calculate;
    }

    /** l(Lkotlin/jvm/functions/Function1;)Lp2/r; */
    public static Object l(Object self, Object update) throws Throwable {
        Object o0 = null;
        o0 = "update";
        api.kotlin.jvm.internal.Intrinsics.f(update, o0);
        o0 = api.x2.BaseDataModel$d.e;
        update = ((api.x2.BaseDataModel) self).m(update, o0);
        return update;
    }

    /** m(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lp2/r; */
    public static Object m(Object self, Object update, Object convert) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "update";
                    api.kotlin.jvm.internal.Intrinsics.f(update, o0);
                    o0 = "convert";
                    api.kotlin.jvm.internal.Intrinsics.f(convert, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.x2.BaseDataModel) self).data;
                        i1 = 0;
                        o1 = null;
                        if (o0 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        update = o1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o2 = api.x2.BaseDataModel$e.$allocate();
                        ((api.x2.BaseDataModel$e) o2).$init(update, o0);
                        update = ((api.x2.BaseDataModel) self).k(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    bridge.Runtime.unlock(self);
                    if (update == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.x2.BaseDataModel) self).n(update, convert);
                case 6:
                    return o1;
                case 7:
                    update = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) update;
            }
        }
    }

    /** n(Lp2/r;Lkotlin/jvm/functions/Function1;)Lp2/r; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.p2.Future.$allocate();
        o1 = api.x2.BaseDataModel$f.$allocate();
        ((api.x2.BaseDataModel$f) o1).$init(arg1, arg2);
        ((api.p2.Future) o0).$init(o1);
        return o0;
    }

    /** o(Lx2/f;Lkotlin/jvm/functions/Function1;)Lx2/f; */
    public static Object o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.x2.RequestedData$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.x2.RequestedData$b.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.x2.RequestedData$b.class);
                    arg1 = ((api.x2.RequestedData$b) arg1).b();
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    ((api.x2.RequestedData$b) o0).$init(arg1);
                    block = 4; continue;
                case 2:
                    i0 = (arg1 instanceof api.x2.RequestedData$a ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = api.x2.RequestedData$a.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.x2.RequestedData$a.class);
                    arg1 = ((api.x2.RequestedData$a) arg1).b();
                    arg1 = ((api.x2.BaseDataModel) self).n(arg1, arg2);
                    ((api.x2.RequestedData$a) o0).$init(arg1);
                case 4:
                    return o0;
                case 5:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
