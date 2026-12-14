package lowered.l7;

/** l7.b */
public final class b {
    /** Ll7/b; */
    public static Object o;
    /** Ls7/s; */
    public static Object p;
    /** Ls7/d; */
    public Object i;
    public int j;
    public int k;
    /** Ljava/util/List; */
    public Object l;
    public byte m;
    public int n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.l7.b$a.$allocate();
        ((api.l7.b$a) o0).$init();
        api.l7.b.p = o0;
        o0 = api.l7.b.$allocate();
        i1 = 1;
        ((api.l7.b) o0).$init(i1);
        api.l7.b.o = o0;
        ((api.l7.b) o0).C();
        return;
    }

    /** <init>(Ls7/e;Ls7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.s7.i) self).$init();
                    i0 = -1;
                    ((api.l7.b) self).m = i0;
                    ((api.l7.b) self).n = i0;
                    ((api.l7.b) self).C();
                    o0 = api.s7.d.r();
                    i1 = 1;
                    o2 = api.s7.f.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = 2;
                    if (i3 != 0) { block = 23; continue; }
                case 2:
                    try {
                        i6 = ((api.s7.e) arg1).K();
                        if (i6 == 0) { block = 6; continue; }
                    } catch (caught.api.s7.k error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        i7 = 8;
                        if (i6 == i7) { block = 13; continue; }
                    } catch (caught.api.s7.k error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        i7 = 18;
                        if (i6 == i7) { block = 10; continue; }
                    } catch (caught.api.s7.k error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        i5 = ((api.s7.i) self).p(arg1, o2, arg2, i6);
                        if (i5 != 0) { block = 1; continue; }
                    } catch (caught.api.s7.k error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        i3 = i1;
                        block = 1; continue;
                    } catch (caught.api.s7.k error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 17; continue;
                    } catch (caught.api.s7.k error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 15; continue;
                    } catch (caught.api.s7.k error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 16; continue;
                    } catch (caught.api.s7.k error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        i6 = i4 & 2;
                        if (i6 == i5) { block = 12; continue; }
                    } catch (caught.api.s7.k error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        o6 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o6).$init();
                        ((api.l7.b) self).l = o6;
                        i4 = i5;
                    } catch (caught.api.s7.k error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        o6 = ((api.l7.b) self).l;
                        o7 = api.l7.b$b.p;
                        o7 = ((api.s7.e) arg1).u(o7, arg2);
                        ((api.java.util.List) o6).add(o7);
                        block = 1; continue;
                    } catch (caught.api.s7.k error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        i6 = ((api.l7.b) self).j;
                        i6 = i6 | i1;
                        ((api.l7.b) self).j = i6;
                        i6 = ((api.s7.e) arg1).s();
                        ((api.l7.b) self).k = i6;
                    } catch (caught.api.s7.k error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    block = 1; continue;
                case 15:
                    try {
                        arg2 = api.s7.k.$allocate();
                        arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                        ((api.s7.k) arg2).$init(arg1);
                        arg1 = ((api.s7.k) arg2).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    try {
                        arg1 = ((api.s7.k) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 17:
                    iA2 = i4 & 2;
                    if (iA2 != i5) { block = 19; continue; }
                case 18:
                    arg2 = ((api.l7.b) self).l;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.l7.b) self).l = arg2;
                case 19:
                    try {
                        ((api.s7.f) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    arg2 = ((api.s7.d$b) o0).u();
                    ((api.l7.b) self).i = arg2;
                    block = 22; continue;
                case 21:
                    arg1 = caughtError;
                    arg2 = ((api.s7.d$b) o0).u();
                    ((api.l7.b) self).i = arg2;
                    throw (Throwable) arg1;
                case 22:
                    ((api.s7.i) self).l();
                    throw (Throwable) arg1;
                case 23:
                    iA1 = i4 & 2;
                    if (iA1 != i5) { block = 25; continue; }
                case 24:
                    arg1 = ((api.l7.b) self).l;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.l7.b) self).l = arg1;
                case 25:
                    try {
                        ((api.s7.f) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 26:
                    arg1 = ((api.s7.d$b) o0).u();
                    ((api.l7.b) self).i = arg1;
                    block = 28; continue;
                case 27:
                    arg1 = caughtError;
                    arg2 = ((api.s7.d$b) o0).u();
                    ((api.l7.b) self).i = arg2;
                    throw (Throwable) arg1;
                case 28:
                    ((api.s7.i) self).l();
                    return;
            }
        }
    }

    /** <init>(Ls7/e;Ls7/g;Ll7/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.l7.b) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ls7/i$b;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.s7.i) self).$init(arg1);
        i0 = -1;
        ((api.l7.b) self).m = i0;
        ((api.l7.b) self).n = i0;
        arg1 = ((api.s7.i$b) arg1).k();
        ((api.l7.b) self).i = arg1;
        return;
    }

    /** <init>(Ls7/i$b;Ll7/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.l7.b) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.s7.i) self).$init();
        arg1 = -1;
        ((api.l7.b) self).m = arg1;
        ((api.l7.b) self).n = arg1;
        oA1 = api.s7.d.e;
        ((api.l7.b) self).i = oA1;
        return;
    }

    /** C()V */
    public static void C(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.l7.b) self).k = i0;
        o0 = api.java.util.Collections.emptyList();
        ((api.l7.b) self).l = o0;
        return;
    }

    /** D()Ll7/b$c; */
    public static Object D() throws Throwable {
        Object o0 = null;
        o0 = api.l7.b$c.n();
        return o0;
    }

    /** E(Ll7/b;)Ll7/b$c; */
    public static Object E(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l7.b.D();
        arg1 = ((api.l7.b$c) o0).u(arg1);
        return arg1;
    }

    /** r(Ll7/b;I)I */
    public static int r(Object arg1, int arg2) throws Throwable {
        ((api.l7.b) arg1).k = arg2;
        return arg2;
    }

    /** s(Ll7/b;)Ljava/util/List; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.l7.b) arg1).l;
        return arg1;
    }

    /** t(Ll7/b;Ljava/util/List;)Ljava/util/List; */
    public static Object t(Object arg1, Object arg2) throws Throwable {
        ((api.l7.b) arg1).l = arg2;
        return arg2;
    }

    /** u(Ll7/b;I)I */
    public static int u(Object arg1, int arg2) throws Throwable {
        ((api.l7.b) arg1).j = arg2;
        return arg2;
    }

    /** v(Ll7/b;)Ls7/d; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.l7.b) arg1).i;
        return arg1;
    }

    /** z()Ll7/b; */
    public static Object z() throws Throwable {
        Object o0 = null;
        o0 = api.l7.b.o;
        return o0;
    }

    /** A()I */
    public static int A(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.b) self).k;
        return i0;
    }

    /** B()Z */
    public static int B(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.b) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** F()Ll7/b$c; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.b.D();
        return o0;
    }

    /** G()Ll7/b$c; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.b.E(self);
        return o0;
    }

    /** b()Ls7/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.b) self).G();
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.b) self).n;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.l7.b) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.l7.b) self).k;
                    i0 = api.s7.f.o(i1, i0);
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    o1 = ((api.l7.b) self).l;
                    i1 = ((api.java.util.List) o1).size();
                    if (i2 >= i1) { block = 7; continue; }
                case 6:
                    o1 = ((api.l7.b) self).l;
                    o1 = ((api.java.util.List) o1).get(i2);
                    o1 = bridge.Runtime.cast(o1, api.s7.q.class);
                    i3 = 2;
                    i1 = api.s7.f.s(i3, o1);
                    i0 = i0 + i1;
                    i2 = i2 + 1;
                    block = 5; continue;
                case 7:
                    o1 = ((api.l7.b) self).i;
                    i1 = ((api.s7.d) o1).size();
                    i0 = i0 + i1;
                    ((api.l7.b) self).n = i0;
                    return i0;
            }
        }
    }

    /** d()Ls7/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.b) self).F();
        return o0;
    }

    /** e()Ls7/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.b.p;
        return o0;
    }

    /** f(Ls7/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.l7.b) self).c();
                    i0 = ((api.l7.b) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.l7.b) self).k;
                    ((api.s7.f) arg1).a0(i1, i0);
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.l7.b) self).l;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 5; continue; }
                case 4:
                    o1 = ((api.l7.b) self).l;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.s7.q.class);
                    i2 = 2;
                    ((api.s7.f) arg1).d0(i2, o1);
                    i0 = i0 + 1;
                    block = 3; continue;
                case 5:
                    o0 = ((api.l7.b) self).i;
                    ((api.s7.f) arg1).i0(o0);
                    return;
            }
        }
    }

    /** isInitialized()Z */
    public static int isInitialized(Object self) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.b) self).m;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i0 = ((api.l7.b) self).B();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    ((api.l7.b) self).m = i2;
                    return i2;
                case 6:
                    i0 = i2;
                case 7:
                    i3 = ((api.l7.b) self).x();
                    if (i0 >= i3) { block = 11; continue; }
                case 8:
                    o3 = ((api.l7.b) self).w(i0);
                    i3 = ((api.l7.b$b) o3).isInitialized();
                    if (i3 != 0) { block = 10; continue; }
                case 9:
                    ((api.l7.b) self).m = i2;
                    return i2;
                case 10:
                    i0 = i0 + 1;
                    block = 7; continue;
                case 11:
                    ((api.l7.b) self).m = i1;
                    return i1;
            }
        }
    }

    /** w(I)Ll7/b$b; */
    public static Object w(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.b) self).l;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.b$b.class);
        return oA1;
    }

    /** x()I */
    public static int x(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.b) self).l;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** y()Ljava/util/List; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.b) self).l;
        return o0;
    }
}
