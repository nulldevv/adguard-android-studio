package lowered.p2;

/** ThrottleDebouncer.kt (p2.N) */
public final class ThrottleDebouncer {
    /** Lp2/O; */
    public Object executor;
    public long throttleMillis;
    public long debounceMillis;
    /** Lp2/v; */
    public Object lock;
    /** Lp2/N$b; */
    public Object window;
    /** Lp2/N$b; */
    public Object pending;
    /** Lp2/N$c; */
    public Object flight;

    /** <init>(Lp2/O;JJ)V */
    public static void initialize(Object self, Object executor, long throttleMillis, long debounceMillis) throws Throwable {
        Object o0 = null, o2 = null, oA2 = null, oA4 = null;
        int iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "executor";
                    api.kotlin.jvm.internal.Intrinsics.f(executor, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.p2.ThrottleDebouncer) self).executor = executor;
                    ((api.p2.ThrottleDebouncer) self).throttleMillis = throttleMillis;
                    ((api.p2.ThrottleDebouncer) self).debounceMillis = debounceMillis;
                    executor = api.p2.Lock.$allocate();
                    ((api.p2.Lock) executor).$init();
                    ((api.p2.ThrottleDebouncer) self).lock = executor;
                    l0 = 0L;
                    iA1 = Long.compare(throttleMillis, l0);
                    o2 = " ms";
                    if (iA1 < 0) { block = 4; continue; }
                case 1:
                    iA1 = Long.compare(debounceMillis, l0);
                    if (iA1 < 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    executor = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) executor).$init();
                    oA2 = "The debounce cannot be negative: ";
                    ((api.java.lang.StringBuilder) executor).append(oA2);
                    ((api.java.lang.StringBuilder) executor).append(debounceMillis);
                    ((api.java.lang.StringBuilder) executor).append(o2);
                    executor = ((api.java.lang.StringBuilder) executor).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    executor = ((api.java.lang.Object) executor).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(executor);
                    throw (Throwable) oA2;
                case 4:
                    executor = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) executor).$init();
                    oA4 = "The throttle cannot be negative: ";
                    ((api.java.lang.StringBuilder) executor).append(oA4);
                    ((api.java.lang.StringBuilder) executor).append(throttleMillis);
                    ((api.java.lang.StringBuilder) executor).append(o2);
                    executor = ((api.java.lang.StringBuilder) executor).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    executor = ((api.java.lang.Object) executor).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(executor);
                    throw (Throwable) oA2;
            }
        }
    }

    /** b(Lp2/N;)Lp2/N$c; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.p2.ThrottleDebouncer) arg1).flight;
        return arg1;
    }

    /** c(Lp2/N;)Lp2/v; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.p2.ThrottleDebouncer) arg1).lock;
        return arg1;
    }

    /** d(Lp2/N;)Lp2/N$b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.p2.ThrottleDebouncer) arg1).pending;
        return arg1;
    }

    /** e(Lp2/N;Lp2/N$b;Z)V */
    public static void e(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.p2.ThrottleDebouncer) arg1).m(arg2, arg3);
        return;
    }

    /** f(Lp2/N;Lp2/N$c;LB6/a;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.p2.ThrottleDebouncer) arg1).q(arg2, arg3);
        return;
    }

    /** g(Lp2/N;Lp2/N$b;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.p2.ThrottleDebouncer) arg1).pending = arg2;
        return;
    }

    /** a(Lp2/N$c;Ljava/lang/Throwable;)V */
    public static void a(Object self, Object launch, Object failure) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) o0).b();
                case 1:
                    try {
                        o0 = ((api.p2.ThrottleDebouncer) self).flight;
                        i1 = 0;
                        o1 = null;
                        if (o0 != launch) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        i0 = ((api.p2.ThrottleDebouncer$c) launch).getStarted();
                        if (i0 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        ((api.p2.ThrottleDebouncer) self).flight = o1;
                        ((api.p2.ThrottleDebouncer$c) launch).setBlock(o1);
                        o0 = ((api.p2.ThrottleDebouncer$c) launch).getInput();
                        if (o0 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.p2.ThrottleDebouncer) self).pending;
                        o2 = ((api.p2.ThrottleDebouncer$c) launch).getInput();
                        if (o0 != o2) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        ((api.p2.ThrottleDebouncer) self).l();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        launch = caughtError;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o0 = ((api.p2.ThrottleDebouncer) self).window;
                        launch = ((api.p2.ThrottleDebouncer$c) launch).getWindow();
                        if (o0 != launch) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        launch = ((api.p2.ThrottleDebouncer) self).window;
                        if (launch == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        launch = ((api.p2.ThrottleDebouncer$b) launch).c();
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        launch = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        ((api.p2.ThrottleDebouncer) self).window = o1;
                        o1 = launch;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        launch = api.p2.ThrottleDebouncer$a.$allocate();
                        o4 = ((api.p2.ThrottleDebouncer) self).k();
                        i5 = 6;
                        i6 = 0;
                        o6 = null;
                        i2 = 0;
                        o2 = null;
                        i3 = 0;
                        o3 = null;
                        o0 = launch;
                        ((api.p2.ThrottleDebouncer$a) o0).$init(o1, o2, i3, o4, i5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    o1 = launch;
                case 15:
                    launch = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) launch).d();
                    if (o1 != null) { block = 17; continue; }
                case 16:
                    return;
                case 17:
                    try {
                        ((api.p2.ThrottleDebouncer) self).i(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    block = 21; continue;
                case 19:
                    launch = caughtError;
                    if (launch == failure) { block = 21; continue; }
                case 20:
                    api.m6.Exceptions$a.a(failure, launch);
                case 21:
                    return;
                case 22:
                    failure = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) failure).d();
                    throw (Throwable) launch;
            }
        }
    }

    /** h(Lp2/N$c;)V */
    public static void h(Object self, Object launch) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i3 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) o0).b();
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        ((api.p2.ThrottleDebouncer) self).flight = o0;
                        o1 = ((api.p2.ThrottleDebouncer$c) launch).getInput();
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.p2.ThrottleDebouncer) self).window;
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.p2.ThrottleDebouncer$b) o1).c();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        launch = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        launch = ((api.p2.ThrottleDebouncer$c) launch).getInput();
                        if (launch == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o0 = ((api.p2.ThrottleDebouncer) self).n();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        o2 = o0;
                        launch = api.p2.ThrottleDebouncer$a.$allocate();
                        o4 = ((api.p2.ThrottleDebouncer) self).k();
                        i5 = 4;
                        i6 = 0;
                        o6 = null;
                        i3 = 0;
                        o3 = null;
                        o0 = launch;
                        ((api.p2.ThrottleDebouncer$a) o0).$init(o1, o2, i3, o4, i5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    o0 = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) o0).d();
                    ((api.p2.ThrottleDebouncer) self).i(launch);
                    return;
                case 10:
                    o0 = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) o0).d();
                    throw (Throwable) launch;
            }
        }
    }

    /** i(Lp2/N$a;)V */
    public static void i(Object self, Object change) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.ThrottleDebouncer$a) change).getCancelled();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p2.ScheduledWork) o0).cancel();
                case 2:
                    try {
                        o0 = ((api.p2.ThrottleDebouncer$a) change).getTimer();
                        if (o0 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i1 = ((api.p2.ThrottleDebouncer$a) change).getDebounce();
                        ((api.p2.ThrottleDebouncer) self).j(o0, i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = caughtError;
                    block = 9; continue;
                case 6:
                    change = ((api.p2.ThrottleDebouncer$a) change).getLaunch();
                    if (change == null) { block = 8; continue; }
                case 7:
                    ((api.p2.ThrottleDebouncer) self).r(change);
                case 8:
                    return;
                case 9:
                    change = ((api.p2.ThrottleDebouncer$a) change).getLaunch();
                    if (change == null) { block = 11; continue; }
                case 10:
                    ((api.p2.ThrottleDebouncer) self).o(change, o0);
                case 11:
                    throw (Throwable) o0;
            }
        }
    }

    /** j(Lp2/N$b;Z)V */
    public static void j(Object self, Object deadline, int debounce) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.kotlin.jvm.internal.Ref$D.$allocate();
                    ((api.kotlin.jvm.internal.Ref$D) o0).$init();
                case 1:
                    try {
                        o1 = ((api.p2.ThrottleDebouncer) self).executor;
                        if (debounce == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        l2 = ((api.p2.ThrottleDebouncer) self).debounceMillis;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        l2 = ((api.p2.ThrottleDebouncer) self).throttleMillis;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o4 = api.p2.ThrottleDebouncer$d.$allocate();
                        ((api.p2.ThrottleDebouncer$d) o4).$init(self, deadline, debounce, o0);
                        o0 = ((api.p2.WorkExecutor$O) o1).d(l2, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    o1 = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) o1).b();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (debounce == 0) { block = 11; continue; }
                case 7:
                    try {
                        oA2 = ((api.p2.ThrottleDebouncer) self).pending;
                        if (oA2 != deadline) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        debounce = ((api.p2.ThrottleDebouncer$b) deadline).b();
                        if (debounce != 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        i1 = i2;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        deadline = caughtError;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        oA2 = ((api.p2.ThrottleDebouncer) self).window;
                        if (oA2 != deadline) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    try {
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    try {
                        if (i1 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 14:
                    try {
                        ((api.p2.ThrottleDebouncer$b) deadline).f(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 15:
                    deadline = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) deadline).d();
                    if (i1 != 0) { block = 17; continue; }
                case 16:
                    ((api.p2.ScheduledWork) o0).cancel();
                case 17:
                    return;
                case 18:
                    oA2 = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) oA2).d();
                    throw (Throwable) deadline;
                case 19:
                    o2 = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) o2).b();
                case 20:
                    try {
                        i0 = ((api.kotlin.jvm.internal.Ref$D) o0).e;
                        if (i0 != 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 21:
                    try {
                        if (debounce == 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 22:
                    try {
                        o0 = ((api.p2.ThrottleDebouncer) self).pending;
                        if (o0 != deadline) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 23:
                    try {
                        ((api.p2.ThrottleDebouncer) self).l();
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 24:
                    try {
                        deadline = caughtError;
                        block = 30; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 25:
                    try {
                        if (debounce != 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 26:
                    try {
                        oA2 = ((api.p2.ThrottleDebouncer) self).window;
                        if (oA2 != deadline) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 27:
                    try {
                        iA1 = 0;
                        deadline = null;
                        ((api.p2.ThrottleDebouncer) self).window = deadline;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 28:
                    try {
                        deadline = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 29:
                    deadline = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) deadline).d();
                    throw (Throwable) o1;
                case 30:
                    oA2 = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) oA2).d();
                    throw (Throwable) deadline;
            }
        }
    }

    /** k()Lp2/N$c; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = ((api.p2.ThrottleDebouncer) self).pending;
                    i0 = 0;
                    o0 = null;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.p2.ThrottleDebouncer) self).flight;
                    if (o1 != null) { block = 6; continue; }
                case 3:
                    i1 = ((api.p2.ThrottleDebouncer$b) o2).b();
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o6 = api.p2.ThrottleDebouncer$c.$allocate();
                    i4 = 5;
                    i5 = 0;
                    o5 = null;
                    i1 = 0;
                    o1 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = o6;
                    ((api.p2.ThrottleDebouncer$c) o0).$init(o1, o2, o3, i4, o5);
                    ((api.p2.ThrottleDebouncer) self).flight = o6;
                    return o6;
                case 6:
                    return o0;
            }
        }
    }

    /** l()Lp2/G; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.ThrottleDebouncer) self).pending;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    ((api.p2.ThrottleDebouncer) self).pending = o1;
                    ((api.p2.ThrottleDebouncer$b) o0).d(o1);
                    o2 = ((api.p2.ThrottleDebouncer$b) o0).c();
                    ((api.p2.ThrottleDebouncer$b) o0).f(o1);
                    return o2;
            }
        }
    }

    /** m(Lp2/N$b;Z)V */
    public static void m(Object self, Object deadline, int debounce) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) o0).b();
                    i0 = 0;
                    o0 = null;
                    if (debounce == 0) { block = 5; continue; }
                case 1:
                    try {
                        oA2 = ((api.p2.ThrottleDebouncer) self).pending;
                        if (oA2 == deadline) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        ((api.p2.ThrottleDebouncer$b) deadline).f(o0);
                        debounce = 1;
                        ((api.p2.ThrottleDebouncer$b) deadline).e(debounce);
                        o0 = ((api.p2.ThrottleDebouncer) self).k();
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        deadline = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        oA2 = ((api.p2.ThrottleDebouncer) self).window;
                        if (oA2 != deadline) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        ((api.p2.ThrottleDebouncer$b) deadline).f(o0);
                        ((api.p2.ThrottleDebouncer) self).window = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    deadline = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) deadline).d();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.p2.ThrottleDebouncer) self).r(o0);
                case 9:
                    return;
                case 10:
                    oA2 = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) oA2).d();
                    throw (Throwable) deadline;
            }
        }
    }

    /** n()Lp2/N$b; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.p2.ThrottleDebouncer) self).throttleMillis;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.p2.ThrottleDebouncer$b.$allocate();
                    i2 = 1;
                    ((api.p2.ThrottleDebouncer$b) o0).$init(o1, i2, o1);
                    o1 = o0;
                case 3:
                    ((api.p2.ThrottleDebouncer) self).window = o1;
                    return o1;
            }
        }
    }

    /** o(Lp2/N$c;Ljava/lang/Throwable;)V */
    public static void o(Object self, Object launch, Object failure) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.ThrottleDebouncer$c) launch).getInput();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.p2.ThrottleDebouncer) self).a(launch, failure);
                    block = 6; continue;
                case 2:
                    try {
                        ((api.p2.ThrottleDebouncer) self).r(launch);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    launch = caughtError;
                    if (launch == failure) { block = 6; continue; }
                case 5:
                    api.m6.Exceptions$a.a(failure, launch);
                case 6:
                    return;
            }
        }
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.ThrottleDebouncer) self).flight;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.p2.ThrottleDebouncer$c) o0).getInput();
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    i0 = ((api.p2.ThrottleDebouncer$c) o0).getStarted();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.p2.ThrottleDebouncer) self).flight = o0;
                case 5:
                    return;
            }
        }
    }

    /** q(Lp2/N$c;LB6/a;)V */
    public static void q(Object self, Object launch, Object arg2) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.B6.Functions$a) arg2).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    ((api.p2.ThrottleDebouncer) self).h(launch);
                    return;
                case 2:
                    arg2 = caughtError;
                case 3:
                    try {
                        ((api.p2.ThrottleDebouncer) self).h(launch);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 7; continue;
                case 5:
                    launch = caughtError;
                    if (launch == arg2) { block = 7; continue; }
                case 6:
                    api.m6.Exceptions$a.a(arg2, launch);
                case 7:
                    throw (Throwable) arg2;
            }
        }
    }

    /** r(Lp2/N$c;)V */
    public static void r(Object self, Object launch) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.kotlin.jvm.internal.Ref$D.$allocate();
                    ((api.kotlin.jvm.internal.Ref$D) o0).$init();
                case 1:
                    try {
                        o1 = ((api.p2.ThrottleDebouncer) self).executor;
                        o2 = api.p2.ThrottleDebouncer$e.$allocate();
                        ((api.p2.ThrottleDebouncer$e) o2).$init(self, launch, o0);
                        ((api.p2.WorkExecutor$O) o1).a(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    o1 = caughtError;
                    o2 = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) o2).b();
                case 4:
                    try {
                        i0 = ((api.kotlin.jvm.internal.Ref$D) o0).e;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    o2 = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) o2).d();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    throw (Throwable) o1;
                case 7:
                    ((api.p2.ThrottleDebouncer) self).a(launch, o1);
                    throw (Throwable) o1;
                case 8:
                    launch = caughtError;
                    o0 = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) o0).d();
                    throw (Throwable) launch;
            }
        }
    }

    /** s(LB6/a;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) o0).b();
                case 1:
                    try {
                        o0 = ((api.p2.ThrottleDebouncer) self).flight;
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.p2.ThrottleDebouncer) self).window;
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.p2.ThrottleDebouncer) self).l();
                        o0 = ((api.p2.ThrottleDebouncer) self).n();
                        o9 = api.p2.ThrottleDebouncer$c.$allocate();
                        i7 = 2;
                        i8 = 0;
                        o8 = null;
                        i5 = 0;
                        o5 = null;
                        o3 = o9;
                        o4 = arg1;
                        o6 = o0;
                        ((api.p2.ThrottleDebouncer$c) o3).$init(o4, o5, o6, i7, o8);
                        ((api.p2.ThrottleDebouncer) self).flight = o9;
                        arg1 = api.p2.ThrottleDebouncer$a.$allocate();
                        i6 = 4;
                        i7 = 0;
                        o7 = null;
                        i4 = 0;
                        o4 = null;
                        o1 = arg1;
                        o3 = o0;
                        o5 = o9;
                        ((api.p2.ThrottleDebouncer$a) o1).$init(o2, o3, i4, o5, i6, o7);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.p2.ThrottleDebouncer) self).l();
                        ((api.p2.ThrottleDebouncer) self).p();
                        o2 = api.p2.ThrottleDebouncer$b.$allocate();
                        ((api.p2.ThrottleDebouncer$b) o2).$init(arg1);
                        ((api.p2.ThrottleDebouncer) self).pending = o2;
                        arg1 = api.p2.ThrottleDebouncer$a.$allocate();
                        i5 = 8;
                        i6 = 0;
                        o6 = null;
                        i3 = 1;
                        i4 = 0;
                        o4 = null;
                        o0 = arg1;
                        ((api.p2.ThrottleDebouncer$a) o0).$init(o1, o2, i3, o4, i5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    o0 = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) o0).d();
                    ((api.p2.ThrottleDebouncer) self).i(arg1);
                    return;
                case 7:
                    o0 = api.p2.ThrottleDebouncer.c(self);
                    ((api.p2.Lock) o0).d();
                    throw (Throwable) arg1;
            }
        }
    }
}
