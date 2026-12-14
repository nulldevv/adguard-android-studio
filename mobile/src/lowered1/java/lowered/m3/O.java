package lowered.m3;

/** m3.O */
public final class O {
    /** Lm3/P; */
    public Object a;
    public long b;
    public long c;
    /** Lm3/w; */
    public Object d;
    /** Lm3/O$b; */
    public Object e;
    /** Lm3/O$b; */
    public Object f;
    /** Lm3/O$c; */
    public Object g;

    /** <init>(Lm3/P;JJ)V */
    public static void initialize(Object self, Object arg1, long arg2, long arg3) throws Throwable {
        Object o0 = null, o2 = null, oA2 = null, oA4 = null;
        int iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "executor";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.m3.O) self).a = arg1;
                    ((api.m3.O) self).b = arg2;
                    ((api.m3.O) self).c = arg3;
                    arg1 = api.m3.w.$allocate();
                    ((api.m3.w) arg1).$init();
                    ((api.m3.O) self).d = arg1;
                    l0 = 0L;
                    iA1 = Long.compare(arg2, l0);
                    o2 = " ms";
                    if (iA1 < 0) { block = 4; continue; }
                case 1:
                    iA1 = Long.compare(arg3, l0);
                    if (iA1 < 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    oA2 = "The debounce cannot be negative: ";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 4:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    oA4 = "The throttle cannot be negative: ";
                    ((api.java.lang.StringBuilder) arg1).append(oA4);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** b(Lm3/O;)Lm3/O$c; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.m3.O) arg1).g;
        return arg1;
    }

    /** c(Lm3/O;)Lm3/w; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.m3.O) arg1).d;
        return arg1;
    }

    /** d(Lm3/O;)Lm3/O$b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.m3.O) arg1).f;
        return arg1;
    }

    /** e(Lm3/O;Lm3/O$b;Z)V */
    public static void e(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.m3.O) arg1).n(arg2, arg3);
        return;
    }

    /** f(Lm3/O;Lm3/O$c;Lt7/a;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.m3.O) arg1).r(arg2, arg3);
        return;
    }

    /** g(Lm3/O;Lm3/O$b;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.m3.O) arg1).f = arg2;
        return;
    }

    /** a(Lm3/O$c;Ljava/lang/Throwable;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m3.O.c(self);
                    ((api.m3.w) o0).b();
                case 1:
                    try {
                        o0 = ((api.m3.O) self).g;
                        i1 = 0;
                        o1 = null;
                        if (o0 != arg1) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        i0 = ((api.m3.O$c) arg1).c();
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
                        ((api.m3.O) self).g = o1;
                        ((api.m3.O$c) arg1).e(o1);
                        o0 = ((api.m3.O$c) arg1).b();
                        if (o0 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.m3.O) self).f;
                        o2 = ((api.m3.O$c) arg1).b();
                        if (o0 != o2) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        ((api.m3.O) self).m();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o0 = ((api.m3.O) self).e;
                        arg1 = ((api.m3.O$c) arg1).d();
                        if (o0 != arg1) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        arg1 = ((api.m3.O) self).e;
                        if (arg1 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        arg1 = ((api.m3.O$b) arg1).c();
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        arg1 = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        ((api.m3.O) self).e = o1;
                        o1 = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        arg1 = api.m3.O$a.$allocate();
                        o4 = ((api.m3.O) self).l();
                        i5 = 6;
                        i6 = 0;
                        o6 = null;
                        i2 = 0;
                        o2 = null;
                        i3 = 0;
                        o3 = null;
                        o0 = arg1;
                        ((api.m3.O$a) o0).$init(o1, o2, i3, o4, i5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    o1 = arg1;
                case 15:
                    arg1 = api.m3.O.c(self);
                    ((api.m3.w) arg1).d();
                    if (o1 != null) { block = 17; continue; }
                case 16:
                    return;
                case 17:
                    try {
                        ((api.m3.O) self).i(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    block = 21; continue;
                case 19:
                    arg1 = caughtError;
                    if (arg1 == arg2) { block = 21; continue; }
                case 20:
                    api.e7.a.a(arg2, arg1);
                case 21:
                    return;
                case 22:
                    arg2 = api.m3.O.c(self);
                    ((api.m3.w) arg2).d();
                    throw (Throwable) arg1;
            }
        }
    }

    /** h(Lm3/O$c;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i3 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m3.O.c(self);
                    ((api.m3.w) o0).b();
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        ((api.m3.O) self).g = o0;
                        o1 = ((api.m3.O$c) arg1).b();
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.m3.O) self).e;
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.m3.O$b) o1).c();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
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
                        arg1 = ((api.m3.O$c) arg1).b();
                        if (arg1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o0 = ((api.m3.O) self).o();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        o2 = o0;
                        arg1 = api.m3.O$a.$allocate();
                        o4 = ((api.m3.O) self).l();
                        i5 = 4;
                        i6 = 0;
                        o6 = null;
                        i3 = 0;
                        o3 = null;
                        o0 = arg1;
                        ((api.m3.O$a) o0).$init(o1, o2, i3, o4, i5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    o0 = api.m3.O.c(self);
                    ((api.m3.w) o0).d();
                    ((api.m3.O) self).i(arg1);
                    return;
                case 10:
                    o0 = api.m3.O.c(self);
                    ((api.m3.w) o0).d();
                    throw (Throwable) arg1;
            }
        }
    }

    /** i(Lm3/O$a;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m3.O$a) arg1).a();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.m3.H) o0).cancel();
                case 2:
                    try {
                        o0 = ((api.m3.O$a) arg1).d();
                        if (o0 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i1 = ((api.m3.O$a) arg1).b();
                        ((api.m3.O) self).j(o0, i1);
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
                    arg1 = ((api.m3.O$a) arg1).c();
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    ((api.m3.O) self).s(arg1);
                case 8:
                    return;
                case 9:
                    arg1 = ((api.m3.O$a) arg1).c();
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    ((api.m3.O) self).p(arg1, o0);
                case 11:
                    throw (Throwable) o0;
            }
        }
    }

    /** j(Lm3/O$b;Z)V */
    public static void j(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.kotlin.jvm.internal.D.$allocate();
                    ((api.kotlin.jvm.internal.D) o0).$init();
                case 1:
                    try {
                        o1 = ((api.m3.O) self).a;
                        if (arg2 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        l2 = ((api.m3.O) self).c;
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
                        l2 = ((api.m3.O) self).b;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o4 = api.m3.O$d.$allocate();
                        ((api.m3.O$d) o4).$init(self, arg1, arg2, o0);
                        o0 = ((api.m3.P) o1).a(l2, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    o1 = api.m3.O.c(self);
                    ((api.m3.w) o1).b();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg2 == 0) { block = 11; continue; }
                case 7:
                    try {
                        oA2 = ((api.m3.O) self).f;
                        if (oA2 != arg1) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        arg2 = ((api.m3.O$b) arg1).b();
                        if (arg2 != 0) { block = 13; continue; }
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
                        arg1 = caughtError;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        oA2 = ((api.m3.O) self).e;
                        if (oA2 != arg1) { block = 13; continue; }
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
                        ((api.m3.O$b) arg1).f(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 15:
                    arg1 = api.m3.O.c(self);
                    ((api.m3.w) arg1).d();
                    if (i1 != 0) { block = 17; continue; }
                case 16:
                    ((api.m3.H) o0).cancel();
                case 17:
                    return;
                case 18:
                    oA2 = api.m3.O.c(self);
                    ((api.m3.w) oA2).d();
                    throw (Throwable) arg1;
                case 19:
                    o2 = api.m3.O.c(self);
                    ((api.m3.w) o2).b();
                case 20:
                    try {
                        i0 = ((api.kotlin.jvm.internal.D) o0).e;
                        if (i0 != 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 21:
                    try {
                        if (arg2 == 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 22:
                    try {
                        o0 = ((api.m3.O) self).f;
                        if (o0 != arg1) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 23:
                    try {
                        ((api.m3.O) self).m();
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 24:
                    try {
                        arg1 = caughtError;
                        block = 30; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 25:
                    try {
                        if (arg2 != 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 26:
                    try {
                        oA2 = ((api.m3.O) self).e;
                        if (oA2 != arg1) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 27:
                    try {
                        iA1 = 0;
                        arg1 = null;
                        ((api.m3.O) self).e = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 28:
                    try {
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 29:
                    arg1 = api.m3.O.c(self);
                    ((api.m3.w) arg1).d();
                    throw (Throwable) o1;
                case 30:
                    oA2 = api.m3.O.c(self);
                    ((api.m3.w) oA2).d();
                    throw (Throwable) arg1;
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
                    o0 = api.m3.O.c(self);
                    ((api.m3.w) o0).b();
                case 1:
                    try {
                        o0 = ((api.m3.O) self).m();
                        ((api.m3.O) self).q();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    o1 = api.m3.O.c(self);
                    ((api.m3.w) o1).d();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.m3.H) o0).cancel();
                case 4:
                    return;
                case 5:
                    o0 = caughtError;
                    o1 = api.m3.O.c(self);
                    ((api.m3.w) o1).d();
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
                    o2 = ((api.m3.O) self).f;
                    i0 = 0;
                    o0 = null;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.m3.O) self).g;
                    if (o1 != null) { block = 6; continue; }
                case 3:
                    i1 = ((api.m3.O$b) o2).b();
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o6 = api.m3.O$c.$allocate();
                    i4 = 5;
                    i5 = 0;
                    o5 = null;
                    i1 = 0;
                    o1 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = o6;
                    ((api.m3.O$c) o0).$init(o1, o2, o3, i4, o5);
                    ((api.m3.O) self).g = o6;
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
                    o0 = ((api.m3.O) self).f;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    ((api.m3.O) self).f = o1;
                    ((api.m3.O$b) o0).d(o1);
                    o2 = ((api.m3.O$b) o0).c();
                    ((api.m3.O$b) o0).f(o1);
                    return o2;
            }
        }
    }

    /** n(Lm3/O$b;Z)V */
    public static void n(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m3.O.c(self);
                    ((api.m3.w) o0).b();
                    i0 = 0;
                    o0 = null;
                    if (arg2 == 0) { block = 5; continue; }
                case 1:
                    try {
                        oA2 = ((api.m3.O) self).f;
                        if (oA2 == arg1) { block = 3; continue; }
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
                        ((api.m3.O$b) arg1).f(o0);
                        arg2 = 1;
                        ((api.m3.O$b) arg1).e(arg2);
                        o0 = ((api.m3.O) self).l();
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        oA2 = ((api.m3.O) self).e;
                        if (oA2 != arg1) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        ((api.m3.O$b) arg1).f(o0);
                        ((api.m3.O) self).e = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    arg1 = api.m3.O.c(self);
                    ((api.m3.w) arg1).d();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.m3.O) self).s(o0);
                case 9:
                    return;
                case 10:
                    oA2 = api.m3.O.c(self);
                    ((api.m3.w) oA2).d();
                    throw (Throwable) arg1;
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
                    l0 = ((api.m3.O) self).b;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.m3.O$b.$allocate();
                    i2 = 1;
                    ((api.m3.O$b) o0).$init(o1, i2, o1);
                    o1 = o0;
                case 3:
                    ((api.m3.O) self).e = o1;
                    return o1;
            }
        }
    }

    /** p(Lm3/O$c;Ljava/lang/Throwable;)V */
    public static void p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m3.O$c) arg1).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.m3.O) self).a(arg1, arg2);
                    block = 6; continue;
                case 2:
                    try {
                        ((api.m3.O) self).s(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    arg1 = caughtError;
                    if (arg1 == arg2) { block = 6; continue; }
                case 5:
                    api.e7.a.a(arg2, arg1);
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
                    o0 = ((api.m3.O) self).g;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.m3.O$c) o0).b();
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    i0 = ((api.m3.O$c) o0).c();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.m3.O) self).g = o0;
                case 5:
                    return;
            }
        }
    }

    /** r(Lm3/O$c;Lt7/a;)V */
    public static void r(Object self, Object arg1, Object arg2) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.t7.a) arg2).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    ((api.m3.O) self).h(arg1);
                    return;
                case 2:
                    arg2 = caughtError;
                case 3:
                    try {
                        ((api.m3.O) self).h(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 7; continue;
                case 5:
                    arg1 = caughtError;
                    if (arg1 == arg2) { block = 7; continue; }
                case 6:
                    api.e7.a.a(arg2, arg1);
                case 7:
                    throw (Throwable) arg2;
            }
        }
    }

    /** s(Lm3/O$c;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.kotlin.jvm.internal.D.$allocate();
                    ((api.kotlin.jvm.internal.D) o0).$init();
                case 1:
                    try {
                        o1 = ((api.m3.O) self).a;
                        o2 = api.m3.O$e.$allocate();
                        ((api.m3.O$e) o2).$init(self, arg1, o0);
                        ((api.m3.P) o1).d(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    o1 = caughtError;
                    o2 = api.m3.O.c(self);
                    ((api.m3.w) o2).b();
                case 4:
                    try {
                        i0 = ((api.kotlin.jvm.internal.D) o0).e;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    o2 = api.m3.O.c(self);
                    ((api.m3.w) o2).d();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    throw (Throwable) o1;
                case 7:
                    ((api.m3.O) self).a(arg1, o1);
                    throw (Throwable) o1;
                case 8:
                    arg1 = caughtError;
                    o0 = api.m3.O.c(self);
                    ((api.m3.w) o0).d();
                    throw (Throwable) arg1;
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
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.m3.O.c(self);
                    ((api.m3.w) o0).b();
                case 1:
                    try {
                        o0 = ((api.m3.O) self).g;
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.m3.O) self).e;
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.m3.O) self).m();
                        o0 = ((api.m3.O) self).o();
                        o9 = api.m3.O$c.$allocate();
                        i7 = 2;
                        i8 = 0;
                        o8 = null;
                        i5 = 0;
                        o5 = null;
                        o3 = o9;
                        o4 = arg1;
                        o6 = o0;
                        ((api.m3.O$c) o3).$init(o4, o5, o6, i7, o8);
                        ((api.m3.O) self).g = o9;
                        arg1 = api.m3.O$a.$allocate();
                        i6 = 4;
                        i7 = 0;
                        o7 = null;
                        i4 = 0;
                        o4 = null;
                        o1 = arg1;
                        o3 = o0;
                        o5 = o9;
                        ((api.m3.O$a) o1).$init(o2, o3, i4, o5, i6, o7);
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
                        o1 = ((api.m3.O) self).m();
                        ((api.m3.O) self).q();
                        o2 = api.m3.O$b.$allocate();
                        ((api.m3.O$b) o2).$init(arg1);
                        ((api.m3.O) self).f = o2;
                        arg1 = api.m3.O$a.$allocate();
                        i5 = 8;
                        i6 = 0;
                        o6 = null;
                        i3 = 1;
                        i4 = 0;
                        o4 = null;
                        o0 = arg1;
                        ((api.m3.O$a) o0).$init(o1, o2, i3, o4, i5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    o0 = api.m3.O.c(self);
                    ((api.m3.w) o0).d();
                    ((api.m3.O) self).i(arg1);
                    return;
                case 7:
                    o0 = api.m3.O.c(self);
                    ((api.m3.w) o0).d();
                    throw (Throwable) arg1;
            }
        }
    }
}
