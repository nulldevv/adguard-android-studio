package lowered.m3;

/** ThrottleDebouncer.kt (m3.O) */
public final class ThrottleDebouncer {
    /** Lm3/P; */
    public Object executor;
    public long throttleMillis;
    public long debounceMillis;
    /** Lm3/w; */
    public Object lock;
    /** Lm3/O$b; */
    public Object window;
    /** Lm3/O$b; */
    public Object pending;
    /** Lm3/O$c; */
    public Object flight;

    /** <init>(Lm3/P;JJ)V */
    public static void initialize(Object self, Object executor, long throttleMillis, long debounceMillis) throws Throwable {
        Object o0 = null, o2 = null, oA2 = null, oA4 = null;
        int iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "executor";
                    api.kotlin.jvm.internal.Intrinsics.g(executor, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.m3.ThrottleDebouncer) self).executor = executor;
                    ((api.m3.ThrottleDebouncer) self).throttleMillis = throttleMillis;
                    ((api.m3.ThrottleDebouncer) self).debounceMillis = debounceMillis;
                    executor = api.m3.Lock.$allocate();
                    ((api.m3.Lock) executor).$init();
                    ((api.m3.ThrottleDebouncer) self).lock = executor;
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

    /** b(Lm3/O;)Lm3/O$c; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.m3.ThrottleDebouncer) arg1).flight;
        return arg1;
    }

    /** c(Lm3/O;)Lm3/w; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.m3.ThrottleDebouncer) arg1).lock;
        return arg1;
    }

    /** d(Lm3/O;)Lm3/O$b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.m3.ThrottleDebouncer) arg1).pending;
        return arg1;
    }

    /** e(Lm3/O;Lm3/O$b;Z)V */
    public static void e(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.m3.ThrottleDebouncer) arg1).n(arg2, arg3);
        return;
    }

    /** f(Lm3/O;Lm3/O$c;Lt7/a;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.m3.ThrottleDebouncer) arg1).r(arg2, arg3);
        return;
    }

    /** g(Lm3/O;Lm3/O$b;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.m3.ThrottleDebouncer) arg1).pending = arg2;
        return;
    }

    /** a(Lm3/O$c;Ljava/lang/Throwable;)V */
    public static void a(Object self, Object launch, Object failure) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) o0).b();
                case 1:
                    try {
                        o0 = ((api.m3.ThrottleDebouncer) self).flight;
                        i1 = 0;
                        o1 = null;
                        if (o0 != launch) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        i0 = ((api.m3.ThrottleDebouncer$c) launch).getStarted();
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
                        ((api.m3.ThrottleDebouncer) self).flight = o1;
                        ((api.m3.ThrottleDebouncer$c) launch).setBlock(o1);
                        o0 = ((api.m3.ThrottleDebouncer$c) launch).getInput();
                        if (o0 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.m3.ThrottleDebouncer) self).pending;
                        o2 = ((api.m3.ThrottleDebouncer$c) launch).getInput();
                        if (o0 != o2) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        ((api.m3.ThrottleDebouncer) self).m();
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
                        o0 = ((api.m3.ThrottleDebouncer) self).window;
                        launch = ((api.m3.ThrottleDebouncer$c) launch).getWindow();
                        if (o0 != launch) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        launch = ((api.m3.ThrottleDebouncer) self).window;
                        if (launch == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        launch = ((api.m3.ThrottleDebouncer$b) launch).c();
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
                        ((api.m3.ThrottleDebouncer) self).window = o1;
                        o1 = launch;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        launch = api.m3.ThrottleDebouncer$a.$allocate();
                        o4 = ((api.m3.ThrottleDebouncer) self).l();
                        i5 = 6;
                        i6 = 0;
                        o6 = null;
                        i2 = 0;
                        o2 = null;
                        i3 = 0;
                        o3 = null;
                        o0 = launch;
                        ((api.m3.ThrottleDebouncer$a) o0).$init(o1, o2, i3, o4, i5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    o1 = launch;
                case 15:
                    launch = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) launch).d();
                    if (o1 != null) { block = 17; continue; }
                case 16:
                    return;
                case 17:
                    try {
                        ((api.m3.ThrottleDebouncer) self).i(o1);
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
                    api.e7.Exceptions$a.a(failure, launch);
                case 21:
                    return;
                case 22:
                    failure = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) failure).d();
                    throw (Throwable) launch;
            }
        }
    }

    /** h(Lm3/O$c;)V */
    public static void h(Object self, Object launch) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i3 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) o0).b();
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        ((api.m3.ThrottleDebouncer) self).flight = o0;
                        o1 = ((api.m3.ThrottleDebouncer$c) launch).getInput();
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.m3.ThrottleDebouncer) self).window;
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.m3.ThrottleDebouncer$b) o1).c();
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
                        launch = ((api.m3.ThrottleDebouncer$c) launch).getInput();
                        if (launch == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o0 = ((api.m3.ThrottleDebouncer) self).o();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        o2 = o0;
                        launch = api.m3.ThrottleDebouncer$a.$allocate();
                        o4 = ((api.m3.ThrottleDebouncer) self).l();
                        i5 = 4;
                        i6 = 0;
                        o6 = null;
                        i3 = 0;
                        o3 = null;
                        o0 = launch;
                        ((api.m3.ThrottleDebouncer$a) o0).$init(o1, o2, i3, o4, i5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    o0 = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) o0).d();
                    ((api.m3.ThrottleDebouncer) self).i(launch);
                    return;
                case 10:
                    o0 = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) o0).d();
                    throw (Throwable) launch;
            }
        }
    }

    /** i(Lm3/O$a;)V */
    public static void i(Object self, Object change) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m3.ThrottleDebouncer$a) change).getCancelled();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.m3.ScheduledWork) o0).cancel();
                case 2:
                    try {
                        o0 = ((api.m3.ThrottleDebouncer$a) change).getTimer();
                        if (o0 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i1 = ((api.m3.ThrottleDebouncer$a) change).getDebounce();
                        ((api.m3.ThrottleDebouncer) self).j(o0, i1);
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
                    change = ((api.m3.ThrottleDebouncer$a) change).getLaunch();
                    if (change == null) { block = 8; continue; }
                case 7:
                    ((api.m3.ThrottleDebouncer) self).s(change);
                case 8:
                    return;
                case 9:
                    change = ((api.m3.ThrottleDebouncer$a) change).getLaunch();
                    if (change == null) { block = 11; continue; }
                case 10:
                    ((api.m3.ThrottleDebouncer) self).p(change, o0);
                case 11:
                    throw (Throwable) o0;
            }
        }
    }

    /** j(Lm3/O$b;Z)V */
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
                        o1 = ((api.m3.ThrottleDebouncer) self).executor;
                        if (debounce == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        l2 = ((api.m3.ThrottleDebouncer) self).debounceMillis;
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
                        l2 = ((api.m3.ThrottleDebouncer) self).throttleMillis;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o4 = api.m3.ThrottleDebouncer$d.$allocate();
                        ((api.m3.ThrottleDebouncer$d) o4).$init(self, deadline, debounce, o0);
                        o0 = ((api.m3.WorkExecutor$P) o1).a(l2, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    o1 = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) o1).b();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (debounce == 0) { block = 11; continue; }
                case 7:
                    try {
                        oA2 = ((api.m3.ThrottleDebouncer) self).pending;
                        if (oA2 != deadline) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        debounce = ((api.m3.ThrottleDebouncer$b) deadline).b();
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
                        oA2 = ((api.m3.ThrottleDebouncer) self).window;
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
                        ((api.m3.ThrottleDebouncer$b) deadline).f(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 15:
                    deadline = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) deadline).d();
                    if (i1 != 0) { block = 17; continue; }
                case 16:
                    ((api.m3.ScheduledWork) o0).cancel();
                case 17:
                    return;
                case 18:
                    oA2 = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) oA2).d();
                    throw (Throwable) deadline;
                case 19:
                    o2 = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) o2).b();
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
                        o0 = ((api.m3.ThrottleDebouncer) self).pending;
                        if (o0 != deadline) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 23:
                    try {
                        ((api.m3.ThrottleDebouncer) self).m();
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
                        oA2 = ((api.m3.ThrottleDebouncer) self).window;
                        if (oA2 != deadline) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 27:
                    try {
                        iA1 = 0;
                        deadline = null;
                        ((api.m3.ThrottleDebouncer) self).window = deadline;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 28:
                    try {
                        deadline = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 29:
                    deadline = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) deadline).d();
                    throw (Throwable) o1;
                case 30:
                    oA2 = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) oA2).d();
                    throw (Throwable) deadline;
            }
        }
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) o0).b();
                case 1:
                    try {
                        o0 = ((api.m3.ThrottleDebouncer) self).m();
                        ((api.m3.ThrottleDebouncer) self).q();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    o1 = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) o1).d();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.m3.ScheduledWork) o0).cancel();
                case 4:
                    return;
                case 5:
                    o0 = caughtError;
                    o1 = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) o1).d();
                    throw (Throwable) o0;
            }
        }
    }

    /** l()Lm3/O$c; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = ((api.m3.ThrottleDebouncer) self).pending;
                    i0 = 0;
                    o0 = null;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.m3.ThrottleDebouncer) self).flight;
                    if (o1 != null) { block = 6; continue; }
                case 3:
                    i1 = ((api.m3.ThrottleDebouncer$b) o2).b();
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o6 = api.m3.ThrottleDebouncer$c.$allocate();
                    i4 = 5;
                    i5 = 0;
                    o5 = null;
                    i1 = 0;
                    o1 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = o6;
                    ((api.m3.ThrottleDebouncer$c) o0).$init(o1, o2, o3, i4, o5);
                    ((api.m3.ThrottleDebouncer) self).flight = o6;
                    return o6;
                case 6:
                    return o0;
            }
        }
    }

    /** m()Lm3/H; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m3.ThrottleDebouncer) self).pending;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    ((api.m3.ThrottleDebouncer) self).pending = o1;
                    ((api.m3.ThrottleDebouncer$b) o0).d(o1);
                    o2 = ((api.m3.ThrottleDebouncer$b) o0).c();
                    ((api.m3.ThrottleDebouncer$b) o0).f(o1);
                    return o2;
            }
        }
    }

    /** n(Lm3/O$b;Z)V */
    public static void n(Object self, Object deadline, int debounce) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) o0).b();
                    i0 = 0;
                    o0 = null;
                    if (debounce == 0) { block = 5; continue; }
                case 1:
                    try {
                        oA2 = ((api.m3.ThrottleDebouncer) self).pending;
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
                        ((api.m3.ThrottleDebouncer$b) deadline).f(o0);
                        debounce = 1;
                        ((api.m3.ThrottleDebouncer$b) deadline).e(debounce);
                        o0 = ((api.m3.ThrottleDebouncer) self).l();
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
                        oA2 = ((api.m3.ThrottleDebouncer) self).window;
                        if (oA2 != deadline) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        ((api.m3.ThrottleDebouncer$b) deadline).f(o0);
                        ((api.m3.ThrottleDebouncer) self).window = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    deadline = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) deadline).d();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.m3.ThrottleDebouncer) self).s(o0);
                case 9:
                    return;
                case 10:
                    oA2 = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) oA2).d();
                    throw (Throwable) deadline;
            }
        }
    }

    /** o()Lm3/O$b; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.m3.ThrottleDebouncer) self).throttleMillis;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.m3.ThrottleDebouncer$b.$allocate();
                    i2 = 1;
                    ((api.m3.ThrottleDebouncer$b) o0).$init(o1, i2, o1);
                    o1 = o0;
                case 3:
                    ((api.m3.ThrottleDebouncer) self).window = o1;
                    return o1;
            }
        }
    }

    /** p(Lm3/O$c;Ljava/lang/Throwable;)V */
    public static void p(Object self, Object launch, Object failure) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m3.ThrottleDebouncer$c) launch).getInput();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.m3.ThrottleDebouncer) self).a(launch, failure);
                    block = 6; continue;
                case 2:
                    try {
                        ((api.m3.ThrottleDebouncer) self).s(launch);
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
                    api.e7.Exceptions$a.a(failure, launch);
                case 6:
                    return;
            }
        }
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m3.ThrottleDebouncer) self).flight;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.m3.ThrottleDebouncer$c) o0).getInput();
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    i0 = ((api.m3.ThrottleDebouncer$c) o0).getStarted();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.m3.ThrottleDebouncer) self).flight = o0;
                case 5:
                    return;
            }
        }
    }

    /** r(Lm3/O$c;Lt7/a;)V */
    public static void r(Object self, Object launch, Object arg2) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.t7.Functions$a) arg2).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    ((api.m3.ThrottleDebouncer) self).h(launch);
                    return;
                case 2:
                    arg2 = caughtError;
                case 3:
                    try {
                        ((api.m3.ThrottleDebouncer) self).h(launch);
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
                    api.e7.Exceptions$a.a(arg2, launch);
                case 7:
                    throw (Throwable) arg2;
            }
        }
    }

    /** s(Lm3/O$c;)V */
    public static void s(Object self, Object launch) throws Throwable {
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
                        o1 = ((api.m3.ThrottleDebouncer) self).executor;
                        o2 = api.m3.ThrottleDebouncer$e.$allocate();
                        ((api.m3.ThrottleDebouncer$e) o2).$init(self, launch, o0);
                        ((api.m3.WorkExecutor$P) o1).d(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    o1 = caughtError;
                    o2 = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) o2).b();
                case 4:
                    try {
                        i0 = ((api.kotlin.jvm.internal.Ref$D) o0).e;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    o2 = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) o2).d();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    throw (Throwable) o1;
                case 7:
                    ((api.m3.ThrottleDebouncer) self).a(launch, o1);
                    throw (Throwable) o1;
                case 8:
                    launch = caughtError;
                    o0 = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) o0).d();
                    throw (Throwable) launch;
            }
        }
    }

    /** t(Lt7/a;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) o0).b();
                case 1:
                    try {
                        o0 = ((api.m3.ThrottleDebouncer) self).flight;
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.m3.ThrottleDebouncer) self).window;
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.m3.ThrottleDebouncer) self).m();
                        o0 = ((api.m3.ThrottleDebouncer) self).o();
                        o9 = api.m3.ThrottleDebouncer$c.$allocate();
                        i7 = 2;
                        i8 = 0;
                        o8 = null;
                        i5 = 0;
                        o5 = null;
                        o3 = o9;
                        o4 = arg1;
                        o6 = o0;
                        ((api.m3.ThrottleDebouncer$c) o3).$init(o4, o5, o6, i7, o8);
                        ((api.m3.ThrottleDebouncer) self).flight = o9;
                        arg1 = api.m3.ThrottleDebouncer$a.$allocate();
                        i6 = 4;
                        i7 = 0;
                        o7 = null;
                        i4 = 0;
                        o4 = null;
                        o1 = arg1;
                        o3 = o0;
                        o5 = o9;
                        ((api.m3.ThrottleDebouncer$a) o1).$init(o2, o3, i4, o5, i6, o7);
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
                        o1 = ((api.m3.ThrottleDebouncer) self).m();
                        ((api.m3.ThrottleDebouncer) self).q();
                        o2 = api.m3.ThrottleDebouncer$b.$allocate();
                        ((api.m3.ThrottleDebouncer$b) o2).$init(arg1);
                        ((api.m3.ThrottleDebouncer) self).pending = o2;
                        arg1 = api.m3.ThrottleDebouncer$a.$allocate();
                        i5 = 8;
                        i6 = 0;
                        o6 = null;
                        i3 = 1;
                        i4 = 0;
                        o4 = null;
                        o0 = arg1;
                        ((api.m3.ThrottleDebouncer$a) o0).$init(o1, o2, i3, o4, i5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    o0 = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) o0).d();
                    ((api.m3.ThrottleDebouncer) self).i(arg1);
                    return;
                case 7:
                    o0 = api.m3.ThrottleDebouncer.c(self);
                    ((api.m3.Lock) o0).d();
                    throw (Throwable) arg1;
            }
        }
    }
}
