package lowered.S8;

/** StateFlow.kt (S8.x) */
public final class StateFlow$x {
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object m;
    /** Ljava/lang/Object; */
    public volatile Object _state;
    public int sequence;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.Object.class;
        o1 = "_state";
        o2 = api.S8.StateFlow$x.class;
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o2, o0, o1);
        api.S8.StateFlow$x.m = o0;
        return;
    }

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize(Object self, Object initialState) throws Throwable {
        ((api.T8.AbstractSharedFlow$a) self).$init();
        ((api.S8.StateFlow$x) self)._state = initialState;
        return;
    }

    /** a(Ljava/lang/Object;)Z */
    public static int a(Object self, Object value) throws Throwable {
        int iA1 = 0;
        ((api.S8.StateFlow$x) self).setValue(value);
        iA1 = 1;
        return iA1;
    }

    /** b(Lj7/g;ILR8/a;)LS8/e; */
    public static Object b(Object self, Object context, int capacity, Object onBufferOverflow) throws Throwable {
        context = api.S8.StateFlow$y.d(self, context, capacity, onBufferOverflow);
        return context;
    }

    /** collect(LS8/f;Lj7/d;)Ljava/lang/Object; */
    public static Object collect(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.S8.StateFlow$a ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.S8.StateFlow$a.class);
                    i1 = ((api.S8.StateFlow$a) o0).o;
                    i2 = -2147483648;
                    i3 = i1 & i2;
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i1 = i1 - i2;
                    ((api.S8.StateFlow$a) o0).o = i1;
                    block = 4; continue;
                case 3:
                    o0 = api.S8.StateFlow$a.$allocate();
                    ((api.S8.StateFlow$a) o0).$init(self, arg2);
                case 4:
                    arg2 = ((api.S8.StateFlow$a) o0).m;
                    o1 = api.k7.b.d();
                    i2 = ((api.S8.StateFlow$a) o0).o;
                    i3 = 0;
                    o3 = null;
                    i4 = 3;
                    i5 = 2;
                    i6 = 1;
                    if (i2 == 0) { block = 19; continue; }
                case 5:
                    if (i2 == i6) { block = 16; continue; }
                case 6:
                    if (i2 == i5) { block = 13; continue; }
                case 7:
                    if (i2 != i4) { block = 12; continue; }
                case 8:
                    arg1 = ((api.S8.StateFlow$a) o0).l;
                    o2 = ((api.S8.StateFlow$a) o0).k;
                    o2 = bridge.Runtime.cast(o2, api.P8.Job$n0.class);
                    o6 = ((api.S8.StateFlow$a) o0).j;
                    o6 = bridge.Runtime.cast(o6, api.S8.StateFlow$z.class);
                    o7 = ((api.S8.StateFlow$a) o0).i;
                    o7 = bridge.Runtime.cast(o7, api.S8.FlowCollector.class);
                    o8 = ((api.S8.StateFlow$a) o0).e;
                    o8 = bridge.Runtime.cast(o8, api.S8.StateFlow$x.class);
                case 9:
                    try {
                        api.e7.Result$p.b(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 27; continue;
                case 11:
                    arg1 = caughtError;
                    block = 41; continue;
                case 12:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 13:
                    arg1 = ((api.S8.StateFlow$a) o0).l;
                    o2 = ((api.S8.StateFlow$a) o0).k;
                    o2 = bridge.Runtime.cast(o2, api.P8.Job$n0.class);
                    o6 = ((api.S8.StateFlow$a) o0).j;
                    o6 = bridge.Runtime.cast(o6, api.S8.StateFlow$z.class);
                    o7 = ((api.S8.StateFlow$a) o0).i;
                    o7 = bridge.Runtime.cast(o7, api.S8.FlowCollector.class);
                    o8 = ((api.S8.StateFlow$a) o0).e;
                    o8 = bridge.Runtime.cast(o8, api.S8.StateFlow$x.class);
                case 14:
                    try {
                        api.e7.Result$p.b(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 15:
                    block = 37; continue;
                case 16:
                    arg1 = ((api.S8.StateFlow$a) o0).j;
                    o6 = arg1;
                    o6 = bridge.Runtime.cast(o6, api.S8.StateFlow$z.class);
                    arg1 = ((api.S8.StateFlow$a) o0).i;
                    arg1 = bridge.Runtime.cast(arg1, api.S8.FlowCollector.class);
                    o2 = ((api.S8.StateFlow$a) o0).e;
                    o8 = o2;
                    o8 = bridge.Runtime.cast(o8, api.S8.StateFlow$x.class);
                case 17:
                    try {
                        api.e7.Result$p.b(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 18:
                    block = 26; continue;
                case 19:
                    api.e7.Result$p.b(arg2);
                    arg2 = ((api.T8.AbstractSharedFlow$a) self).e();
                    arg2 = bridge.Runtime.cast(arg2, api.S8.StateFlow$z.class);
                case 20:
                    try {
                        i2 = (arg1 instanceof api.S8.Share$A ? 1 : 0);
                        if (i2 == 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 21:
                    try {
                        o2 = arg1;
                        o2 = bridge.Runtime.cast(o2, api.S8.Share$A.class);
                        ((api.S8.StateFlow$a) o0).e = self;
                        ((api.S8.StateFlow$a) o0).i = arg1;
                        ((api.S8.StateFlow$a) o0).j = arg2;
                        ((api.S8.StateFlow$a) o0).o = i6;
                        o2 = ((api.S8.Share$A) o2).b(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 22:
                    if (o2 != o1) { block = 25; continue; }
                case 23:
                    return o1;
                case 24:
                    arg1 = caughtError;
                    o8 = self;
                    o6 = arg2;
                    block = 41; continue;
                case 25:
                    o8 = self;
                    o6 = arg2;
                case 26:
                    try {
                        arg2 = ((api.j7.Continuation$d) o0).getContext();
                        o2 = api.P8.Job$n0.d;
                        arg2 = ((api.j7.CoroutineContext) arg2).get(o2);
                        arg2 = bridge.Runtime.cast(arg2, api.P8.Job$n0.class);
                        o7 = arg1;
                        o2 = arg2;
                        arg1 = o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 27:
                    try {
                        arg2 = api.S8.StateFlow$x.m;
                        arg2 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) arg2).get(o8);
                        if (o2 == null) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 28:
                    try {
                        api.P8.r0.e(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 29:
                    try {
                        if (arg1 == null) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 30:
                    try {
                        i9 = api.kotlin.jvm.internal.Intrinsics.b(arg1, arg2);
                        if (i9 != 0) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 31:
                    try {
                        arg1 = api.T8.NullSurrogate.a;
                        if (arg2 != arg1) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 32:
                    try {
                        arg1 = o3;
                        block = 34; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 33:
                    try {
                        arg1 = arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 34:
                    try {
                        ((api.S8.StateFlow$a) o0).e = o8;
                        ((api.S8.StateFlow$a) o0).i = o7;
                        ((api.S8.StateFlow$a) o0).j = o6;
                        ((api.S8.StateFlow$a) o0).k = o2;
                        ((api.S8.StateFlow$a) o0).l = arg2;
                        ((api.S8.StateFlow$a) o0).o = i5;
                        arg1 = ((api.S8.FlowCollector) o7).emit(arg1, o0);
                        if (arg1 != o1) { block = 36; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 35:
                    try {
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 36:
                    try {
                        arg1 = arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 37:
                    try {
                        iA2 = ((api.S8.StateFlow$z) o6).h();
                        if (iA2 != 0) { block = 27; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 38:
                    try {
                        ((api.S8.StateFlow$a) o0).e = o8;
                        ((api.S8.StateFlow$a) o0).i = o7;
                        ((api.S8.StateFlow$a) o0).j = o6;
                        ((api.S8.StateFlow$a) o0).k = o2;
                        ((api.S8.StateFlow$a) o0).l = arg1;
                        ((api.S8.StateFlow$a) o0).o = i4;
                        arg2 = ((api.S8.StateFlow$z) o6).e(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 39:
                    if (arg2 != o1) { block = 27; continue; }
                case 40:
                    return o1;
                case 41:
                    ((api.T8.AbstractSharedFlow$a) o8).h(o6);
                    throw (Throwable) arg1;
            }
        }
    }

    /** emit(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object; */
    public static Object emit(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.S8.StateFlow$x) self).setValue(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** f()LT8/c; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S8.StateFlow$x) self).k();
        return o0;
    }

    /** g(I)[LT8/c; */
    public static Object g(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.S8.StateFlow$x) self).l(arg1);
        return oA1;
    }

    /** getValue()Ljava/lang/Object; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T8.NullSurrogate.a;
                    o1 = api.S8.StateFlow$x.m;
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o1).get(self);
                    if (o1 != o0) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                case 2:
                    return o1;
            }
        }
    }

    /** k()LS8/z; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.S8.StateFlow$z.$allocate();
        ((api.S8.StateFlow$z) o0).$init();
        return o0;
    }

    /** l(I)[LS8/z; */
    public static Object l(Object self, int size) throws Throwable {
        Object oA1 = null;
        oA1 = new api.S8.StateFlow$z[size];
        return oA1;
    }

    /** m(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int m(Object self, Object expectedState, Object newState) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o1 = api.S8.StateFlow$x.m;
                        o2 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o1).get(self);
                        i3 = 0;
                        o3 = null;
                        if (expectedState == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        iA1 = api.kotlin.jvm.internal.Intrinsics.b(o2, expectedState);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    if (iA1 != 0) { block = 6; continue; }
                case 4:
                    bridge.Runtime.unlock(self);
                    return i3;
                case 5:
                    expectedState = caughtError;
                    block = 29; continue;
                case 6:
                    try {
                        iA1 = api.kotlin.jvm.internal.Intrinsics.b(o2, newState);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 9:
                    try {
                        ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o1).set(self, newState);
                        iA1 = ((api.S8.StateFlow$x) self).sequence;
                        iA2 = iA1 & 1;
                        if (iA2 != 0) { block = 26; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        iA1 = iA1 + i0;
                        ((api.S8.StateFlow$x) self).sequence = iA1;
                        newState = ((api.T8.AbstractSharedFlow$a) self).getSlots();
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(self);
                case 12:
                    newState = bridge.Runtime.cast(newState, api.S8.StateFlow$z[].class);
                    if (newState == null) { block = 18; continue; }
                case 13:
                    i1 = java.lang.reflect.Array.getLength(newState);
                    i2 = i3;
                case 14:
                    if (i2 >= i1) { block = 18; continue; }
                case 15:
                    o4 = ((Object[]) newState)[i2];
                    if (o4 == null) { block = 17; continue; }
                case 16:
                    ((api.S8.StateFlow$z) o4).g();
                case 17:
                    i2 = i2 + i0;
                    block = 14; continue;
                case 18:
                    bridge.Runtime.lock(self);
                case 19:
                    try {
                        iA2 = ((api.S8.StateFlow$x) self).sequence;
                        if (iA2 != iA1) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 20:
                    try {
                        iA1 = iA1 + i0;
                        ((api.S8.StateFlow$x) self).sequence = iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 21:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 22:
                    expectedState = caughtError;
                    block = 25; continue;
                case 23:
                    try {
                        expectedState = ((api.T8.AbstractSharedFlow$a) self).getSlots();
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 24:
                    bridge.Runtime.unlock(self);
                    i5 = iA2;
                    newState = expectedState;
                    iA1 = i5;
                    block = 12; continue;
                case 25:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) expectedState;
                case 26:
                    iA1 = iA1 + 2;
                case 27:
                    try {
                        ((api.S8.StateFlow$x) self).sequence = iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 28:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 29:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) expectedState;
            }
        }
    }

    /** setValue(Ljava/lang/Object;)V */
    public static void setValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.T8.NullSurrogate.a;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.S8.StateFlow$x) self).m(o0, arg1);
                    return;
            }
        }
    }
}
