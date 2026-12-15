package lowered.u3;

/** BaseDataModel.kt (u3.a) */
public final class BaseDataModel {
    /** Lm3/L; */
    public Object calculationSerial;
    /** Ljava/lang/Object; */
    public Object data;
    /** Lm3/s; */
    public Object currentCalculationFuture;

    /** <init>(Ljava/lang/String;Lm3/L;)V */
    public static void initialize(Object self, Object customName, Object executor) throws Throwable {
        Object o0 = null;
        o0 = "customName";
        api.kotlin.jvm.internal.Intrinsics.g(customName, o0);
        customName = "executor";
        api.kotlin.jvm.internal.Intrinsics.g(executor, customName);
        ((api.u3.BaseDataModel) self).$init(executor);
        return;
    }

    /** <init>(Lm3/L;)V */
    public static void initialize$2(Object self, Object calculationSerial) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.u3.BaseDataModel) self).calculationSerial = calculationSerial;
        return;
    }

    /** g(Lu3/a;)Lm3/s; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.u3.BaseDataModel) arg1).currentCalculationFuture;
        return arg1;
    }

    /** h(Lu3/a;)Ljava/lang/Object; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.u3.BaseDataModel) arg1).data;
        return arg1;
    }

    /** i(Lu3/a;Lm3/s;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.u3.BaseDataModel) arg1).currentCalculationFuture = arg2;
        return;
    }

    /** j(Lu3/a;Ljava/lang/Object;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        ((api.u3.BaseDataModel) arg1).data = arg2;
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
                    api.kotlin.jvm.internal.Intrinsics.g(update, o0);
                    update = ((api.u3.BaseDataModel) self).n(update);
                    if (update == null) { block = 2; continue; }
                case 1:
                    update = ((api.m3.Future) update).c();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    update = null;
                case 3:
                    return update;
            }
        }
    }

    /** b(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lu3/f; */
    public static Object b(Object self, Object calculate, Object convert) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "calculate";
                    api.kotlin.jvm.internal.Intrinsics.g(calculate, o0);
                    o0 = "convert";
                    api.kotlin.jvm.internal.Intrinsics.g(convert, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.u3.BaseDataModel) self).data;
                        i1 = 0;
                        o1 = null;
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = (o0 instanceof api.u3.Cachable ? 1 : 0);
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = o0;
                        o2 = bridge.Runtime.cast(o2, api.u3.Cachable.class);
                        i2 = ((api.u3.Cachable) o2).a();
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
                        o1 = api.u3.RequestedData$b.$allocate();
                        ((api.u3.RequestedData$b) o1).$init(o0);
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
                        o0 = ((api.u3.BaseDataModel) self).currentCalculationFuture;
                        if (o0 != null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        o0 = ((api.u3.BaseDataModel) self).m(calculate);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        o1 = api.u3.RequestedData$a.$allocate();
                        ((api.u3.RequestedData$a) o1).$init(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(self);
                    calculate = ((api.u3.BaseDataModel) self).p(o1, convert);
                    return calculate;
                case 13:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) calculate;
            }
        }
    }

    /** c(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object c(Object self, Object calculate) throws Throwable {
        Object o0 = null;
        o0 = "calculate";
        api.kotlin.jvm.internal.Intrinsics.g(calculate, o0);
        calculate = ((api.u3.BaseDataModel) self).l(calculate);
        calculate = ((api.u3.RequestedData) calculate).a();
        return calculate;
    }

    /** d(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object d(Object self, Object calculate) throws Throwable {
        Object o0 = null;
        o0 = "calculate";
        api.kotlin.jvm.internal.Intrinsics.g(calculate, o0);
        calculate = ((api.u3.BaseDataModel) self).k(calculate);
        calculate = ((api.u3.RequestedData) calculate).a();
        return calculate;
    }

    /** e(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lm3/s; */
    public static Object e(Object self, Object update, Object convert) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "update";
                    api.kotlin.jvm.internal.Intrinsics.g(update, o0);
                    o0 = "convert";
                    api.kotlin.jvm.internal.Intrinsics.g(convert, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.u3.BaseDataModel) self).data;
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
                        o2 = api.u3.BaseDataModel$e.$allocate();
                        ((api.u3.BaseDataModel$e) o2).$init(update, o0);
                        update = ((api.u3.BaseDataModel) self).m(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    bridge.Runtime.unlock(self);
                    if (update == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.u3.BaseDataModel) self).o(update, convert);
                case 6:
                    return o1;
                case 7:
                    update = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) update;
            }
        }
    }

    /** f(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lu3/f; */
    public static Object f(Object self, Object calculate, Object convert) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "calculate";
                    api.kotlin.jvm.internal.Intrinsics.g(calculate, o0);
                    o0 = "convert";
                    api.kotlin.jvm.internal.Intrinsics.g(convert, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        calculate = ((api.u3.BaseDataModel) self).m(calculate);
                        o0 = api.u3.RequestedData$a.$allocate();
                        ((api.u3.RequestedData$a) o0).$init(calculate);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    calculate = ((api.u3.BaseDataModel) self).p(o0, convert);
                    return calculate;
                case 3:
                    calculate = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) calculate;
            }
        }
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
                        o0 = ((api.u3.BaseDataModel) self).data;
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

    /** k(Lkotlin/jvm/functions/Function1;)Lu3/f; */
    public static Object k(Object self, Object calculate) throws Throwable {
        Object o0 = null;
        o0 = "calculate";
        api.kotlin.jvm.internal.Intrinsics.g(calculate, o0);
        o0 = api.u3.BaseDataModel$a.e;
        calculate = ((api.u3.BaseDataModel) self).f(calculate, o0);
        return calculate;
    }

    /** l(Lkotlin/jvm/functions/Function1;)Lu3/f; */
    public static Object l(Object self, Object calculate) throws Throwable {
        Object o0 = null;
        o0 = "calculate";
        api.kotlin.jvm.internal.Intrinsics.g(calculate, o0);
        o0 = api.u3.BaseDataModel$b.e;
        calculate = ((api.u3.BaseDataModel) self).b(calculate, o0);
        return calculate;
    }

    /** m(Lkotlin/jvm/functions/Function1;)Lm3/s; */
    public static Object m(Object self, Object calculate) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.kotlin.jvm.internal.Ref$G.$allocate();
        ((api.kotlin.jvm.internal.Ref$G) o0).$init();
        o1 = ((api.u3.BaseDataModel) self).calculationSerial;
        o2 = api.u3.BaseDataModel$c.$allocate();
        ((api.u3.BaseDataModel$c) o2).$init(self, calculate, o0);
        calculate = api.m3.ReportedFailures$F.b(o1, o2);
        ((api.kotlin.jvm.internal.Ref$G) o0).e = calculate;
        ((api.u3.BaseDataModel) self).currentCalculationFuture = calculate;
        return calculate;
    }

    /** n(Lkotlin/jvm/functions/Function1;)Lm3/s; */
    public static Object n(Object self, Object update) throws Throwable {
        Object o0 = null;
        o0 = "update";
        api.kotlin.jvm.internal.Intrinsics.g(update, o0);
        o0 = api.u3.BaseDataModel$d.e;
        update = ((api.u3.BaseDataModel) self).e(update, o0);
        return update;
    }

    /** o(Lm3/s;Lkotlin/jvm/functions/Function1;)Lm3/s; */
    public static Object o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.m3.Future.$allocate();
        o1 = api.u3.BaseDataModel$f.$allocate();
        ((api.u3.BaseDataModel$f) o1).$init(arg1, arg2);
        ((api.m3.Future) o0).$init(o1);
        return o0;
    }

    /** p(Lu3/f;Lkotlin/jvm/functions/Function1;)Lu3/f; */
    public static Object p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.u3.RequestedData$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.u3.RequestedData$b.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.u3.RequestedData$b.class);
                    arg1 = ((api.u3.RequestedData$b) arg1).b();
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    ((api.u3.RequestedData$b) o0).$init(arg1);
                    block = 4; continue;
                case 2:
                    i0 = (arg1 instanceof api.u3.RequestedData$a ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = api.u3.RequestedData$a.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.u3.RequestedData$a.class);
                    arg1 = ((api.u3.RequestedData$a) arg1).b();
                    arg1 = ((api.u3.BaseDataModel) self).o(arg1, arg2);
                    ((api.u3.RequestedData$a) o0).$init(arg1);
                case 4:
                    return o0;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
