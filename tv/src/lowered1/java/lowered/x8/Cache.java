package lowered.x8;

/** Cache.java (x8.j) */
public final class Cache {
    /** Lx8/j$a; */
    public Object a;
    public int b;
    public int c;
    public int d;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.x8.Cache) self).$init(i0);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -1;
        ((api.x8.Cache) self).b = i0;
        ((api.x8.Cache) self).c = i0;
        ((api.x8.Cache) self).d = arg1;
        oA1 = api.x8.Cache$a.$allocate();
        i0 = 50000;
        ((api.x8.Cache$a) oA1).$init(i0);
        ((api.x8.Cache) self).a = oA1;
        return;
    }

    /** a(JJ)I */
    public static int a(long arg1, long arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.x8.Cache.k(arg1, arg2);
        return iA0;
    }

    /** k(JJ)I */
    public static int k(long arg1, long arg2) throws Throwable {
        int i2 = 0, iA0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i2 = Long.compare(arg2, l0);
                    if (i2 < 0) { block = 3; continue; }
                case 1:
                    i2 = Long.compare(arg2, arg1);
                    if (i2 >= 0) { block = 3; continue; }
                case 2:
                    arg1 = arg2;
                case 3:
                    arg2 = api.java.lang.System.currentTimeMillis();
                    l2 = 1000L;
                    arg2 = arg2 / l2;
                    arg2 = arg2 + arg1;
                    iA0 = Long.compare(arg2, l0);
                    if (iA0 < 0) { block = 7; continue; }
                case 4:
                    arg1 = 2147483647L;
                    iA0 = Long.compare(arg2, arg1);
                    if (iA0 <= 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    iA0 = (int) arg2;
                    return iA0;
                case 7:
                    iA0 = 0x7fffffff;
                    return iA0;
            }
        }
    }

    /** n(Lx8/s0;Ljava/util/Set;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.RRset) arg1).d();
                    o0 = ((api.x8.Record) o0).k();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.x8.RRset) arg1).j();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.x8.Record.class);
                    o0 = ((api.x8.Record) o0).k();
                    if (o0 == null) { block = 3; continue; }
                case 5:
                    ((api.java.util.Set) arg2).add(o0);
                    block = 3; continue;
                case 6:
                    return;
            }
        }
    }

    /** b(Lx8/j0;Lx8/j$c;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.x8.Cache) self).a;
                        o0 = ((api.java.util.AbstractMap) o0).get(arg1);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.x8.Cache) self).a;
                        ((api.java.util.AbstractMap) o0).put(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    arg1 = caughtError;
                    block = 17; continue;
                case 5:
                    try {
                        i1 = ((api.x8.Cache$c) arg2).getType();
                        i2 = (o0 instanceof api.java.util.List ? 1 : 0);
                        if (i2 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        iA1 = 0;
                        arg1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        i2 = ((api.java.util.List) o0).size();
                        if (iA1 >= i2) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        o2 = ((api.java.util.List) o0).get(iA1);
                        o2 = bridge.Runtime.cast(o2, api.x8.Cache$c.class);
                        i2 = ((api.x8.Cache$c) o2).getType();
                        if (i2 != i1) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        ((api.java.util.List) o0).set(iA1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(self);
                    return;
                case 11:
                    iA1 = iA1 + 1;
                    block = 7; continue;
                case 12:
                    try {
                        ((api.java.util.List) o0).add(arg2);
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    try {
                        o0 = bridge.Runtime.cast(o0, api.x8.Cache$c.class);
                        i2 = ((api.x8.Cache$c) o0).getType();
                        if (i2 != i1) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 14:
                    try {
                        o0 = ((api.x8.Cache) self).a;
                        ((api.java.util.AbstractMap) o0).put(arg1, arg2);
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 15:
                    try {
                        o1 = api.java.util.LinkedList.$allocate();
                        ((api.java.util.LinkedList) o1).$init();
                        ((api.java.util.LinkedList) o1).add(o0);
                        ((api.java.util.LinkedList) o1).add(arg2);
                        arg2 = ((api.x8.Cache) self).a;
                        ((api.java.util.AbstractMap) arg2).put(arg1, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 16:
                    bridge.Runtime.unlock(self);
                    return;
                case 17:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Lx8/X;)Lx8/K0; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i17 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = ((api.x8.Message) arg1).b();
                    i3 = 5;
                    i2 = ((api.x8.Header) o2).c(i3);
                    o4 = ((api.x8.Message) arg1).d();
                    o5 = ((api.x8.Message) arg1).b();
                    i5 = ((api.x8.Header) o5).g();
                    o6 = "verbosecache";
                    i6 = api.x8.Options.a(o6);
                    i7 = 3;
                    i8 = 0;
                    o8 = null;
                    if (i5 == 0) { block = 2; continue; }
                case 1:
                    if (i5 != i7) { block = 3; continue; }
                case 2:
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    return o8;
                case 4:
                    o9 = ((api.x8.Record) o4).o();
                    i10 = ((api.x8.Record) o4).s();
                    i4 = ((api.x8.Record) o4).l();
                    o11 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o11).$init();
                    i12 = 1;
                    o13 = ((api.x8.Message) o1).g(i12);
                    o16 = o8;
                    o8 = o9;
                    i15 = 0;
                    o15 = null;
                    i17 = 0;
                    o17 = null;
                case 5:
                    i14 = java.lang.reflect.Array.getLength(o13);
                    if (i15 >= i14) { block = 33; continue; }
                case 6:
                    o14 = ((Object[]) o13)[i15];
                    i14 = ((api.x8.RRset) o14).e();
                    if (i14 == i4) { block = 8; continue; }
                case 7:
                    i12 = i3;
                    block = 32; continue;
                case 8:
                    o14 = ((Object[]) o13)[i15];
                    i14 = ((api.x8.RRset) o14).getType();
                    o18 = ((Object[]) o13)[i15];
                    o3 = ((api.x8.RRset) o18).f();
                    i7 = ((api.x8.Cache) o0).j(i12, i2);
                    if (i14 == i10) { block = 12; continue; }
                case 9:
                    i12 = 255;
                    if (i10 != i12) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i12 = 5;
                    block = 19; continue;
                case 12:
                    i12 = ((api.x8.Name) o3).$equals(o8);
                    if (i12 == 0) { block = 11; continue; }
                case 13:
                    o3 = ((Object[]) o13)[i15];
                    ((api.x8.Cache) o0).e(o3, i7);
                    if (o8 != o9) { block = 18; continue; }
                case 14:
                    if (o16 != null) { block = 16; continue; }
                case 15:
                    o3 = api.x8.SetResponse.$allocate();
                    i7 = 6;
                    ((api.x8.SetResponse) o3).$init(i7);
                    block = 17; continue;
                case 16:
                    o3 = o16;
                case 17:
                    o7 = ((Object[]) o13)[i15];
                    ((api.x8.SetResponse) o3).a(o7);
                    o16 = o3;
                case 18:
                    o3 = ((Object[]) o13)[i15];
                    api.x8.Cache.n(o3, o11);
                    i12 = 5;
                    i17 = 1;
                    block = 32; continue;
                case 19:
                    if (i14 != i12) { block = 25; continue; }
                case 20:
                    i12 = ((api.x8.Name) o3).$equals(o8);
                    if (i12 == 0) { block = 25; continue; }
                case 21:
                    o3 = ((Object[]) o13)[i15];
                    ((api.x8.Cache) o0).e(o3, i7);
                    if (o8 != o9) { block = 23; continue; }
                case 22:
                    o3 = api.x8.SetResponse.$allocate();
                    i7 = 4;
                    o8 = ((Object[]) o13)[i15];
                    ((api.x8.SetResponse) o3).$init(i7, o8);
                    o16 = o3;
                case 23:
                    o3 = ((Object[]) o13)[i15];
                    o3 = ((api.x8.RRset) o3).d();
                    o3 = bridge.Runtime.cast(o3, api.x8.CNAMERecord.class);
                    o8 = ((api.x8.CNAMERecord) o3).J();
                case 24:
                    i12 = 5;
                    block = 32; continue;
                case 25:
                    i12 = 39;
                    if (i14 != i12) { block = 24; continue; }
                case 26:
                    i3 = ((api.x8.Name) o8).x(o3);
                    if (i3 == 0) { block = 24; continue; }
                case 27:
                    o3 = ((Object[]) o13)[i15];
                    ((api.x8.Cache) o0).e(o3, i7);
                    if (o8 != o9) { block = 29; continue; }
                case 28:
                    o3 = api.x8.SetResponse.$allocate();
                    o7 = ((Object[]) o13)[i15];
                    i12 = 5;
                    ((api.x8.SetResponse) o3).$init(i12, o7);
                    o16 = o3;
                    block = 30; continue;
                case 29:
                    i12 = 5;
                case 30:
                    o3 = ((Object[]) o13)[i15];
                    o3 = ((api.x8.RRset) o3).d();
                    o3 = bridge.Runtime.cast(o3, api.x8.DNAMERecord.class);
                case 31:
                    try {
                        o8 = ((api.x8.Name) o8).m(o3);
                    } catch (caught.x8.NameTooLongException error) {
                        caughtError = error;
                        block = 33; continue;
                    }
                case 32:
                    i15 = i15 + 1;
                    i3 = i12;
                    i7 = 3;
                    i12 = 1;
                    block = 5; continue;
                case 33:
                    i3 = 2;
                    o4 = ((api.x8.Message) o1).g(i3);
                    i7 = 0;
                    o7 = null;
                    i9 = 0;
                    o9 = null;
                    i12 = 0;
                    o12 = null;
                case 34:
                    i13 = java.lang.reflect.Array.getLength(o4);
                    if (i7 >= i13) { block = 42; continue; }
                case 35:
                    o13 = ((Object[]) o4)[i7];
                    i13 = ((api.x8.RRset) o13).getType();
                    i14 = 6;
                    if (i13 != i14) { block = 38; continue; }
                case 36:
                    o13 = ((Object[]) o4)[i7];
                    o13 = ((api.x8.RRset) o13).f();
                    i13 = ((api.x8.Name) o8).x(o13);
                    if (i13 == 0) { block = 38; continue; }
                case 37:
                    o12 = ((Object[]) o4)[i7];
                    block = 41; continue;
                case 38:
                    o13 = ((Object[]) o4)[i7];
                    i13 = ((api.x8.RRset) o13).getType();
                    if (i13 != i3) { block = 41; continue; }
                case 39:
                    o13 = ((Object[]) o4)[i7];
                    o13 = ((api.x8.RRset) o13).f();
                    i13 = ((api.x8.Name) o8).x(o13);
                    if (i13 == 0) { block = 41; continue; }
                case 40:
                    o9 = ((Object[]) o4)[i7];
                case 41:
                    i7 = i7 + 1;
                    block = 34; continue;
                case 42:
                    if (i17 != 0) { block = 59; continue; }
                case 43:
                    i4 = 3;
                    if (i5 != i4) { block = 45; continue; }
                case 44:
                    i10 = 0;
                    o10 = null;
                case 45:
                    if (i5 == i4) { block = 51; continue; }
                case 46:
                    if (o12 != null) { block = 51; continue; }
                case 47:
                    if (o9 != null) { block = 49; continue; }
                case 48:
                    block = 51; continue;
                case 49:
                    i3 = ((api.x8.Cache) o0).j(i3, i2);
                    ((api.x8.Cache) o0).e(o9, i3);
                    api.x8.Cache.n(o9, o11);
                    if (o16 != null) { block = 58; continue; }
                case 50:
                    o3 = api.x8.SetResponse.$allocate();
                    ((api.x8.SetResponse) o3).$init(i4, o9);
                    o16 = o3;
                    block = 58; continue;
                case 51:
                    i4 = ((api.x8.Cache) o0).j(i3, i2);
                    if (o12 == null) { block = 53; continue; }
                case 52:
                    o7 = ((api.x8.RRset) o12).d();
                    o7 = bridge.Runtime.cast(o7, api.x8.SOARecord.class);
                    block = 54; continue;
                case 53:
                    i7 = 0;
                    o7 = null;
                case 54:
                    ((api.x8.Cache) o0).d(o8, i10, o7, i4);
                    if (o16 != null) { block = 58; continue; }
                case 55:
                    i4 = 3;
                    if (i5 != i4) { block = 57; continue; }
                case 56:
                    i3 = 1;
                case 57:
                    o16 = api.x8.SetResponse.k(i3);
                case 58:
                    o3 = o16;
                    i4 = 3;
                    block = 62; continue;
                case 59:
                    if (i5 != 0) { block = 58; continue; }
                case 60:
                    if (o9 == null) { block = 58; continue; }
                case 61:
                    i3 = ((api.x8.Cache) o0).j(i3, i2);
                    ((api.x8.Cache) o0).e(o9, i3);
                    api.x8.Cache.n(o9, o11);
                    block = 58; continue;
                case 62:
                    o1 = ((api.x8.Message) o1).g(i4);
                    i14 = 0;
                    o14 = null;
                case 63:
                    i4 = java.lang.reflect.Array.getLength(o1);
                    if (i14 >= i4) { block = 72; continue; }
                case 64:
                    o4 = ((Object[]) o1)[i14];
                    i4 = ((api.x8.RRset) o4).getType();
                    i5 = 1;
                    if (i4 == i5) { block = 68; continue; }
                case 65:
                    i7 = 28;
                    if (i4 == i7) { block = 68; continue; }
                case 66:
                    i7 = 38;
                    if (i4 == i7) { block = 68; continue; }
                case 67:
                    i4 = 3;
                    block = 71; continue;
                case 68:
                    o4 = ((Object[]) o1)[i14];
                    o4 = ((api.x8.RRset) o4).f();
                    i4 = ((api.java.util.HashSet) o11).contains(o4);
                    if (i4 != 0) { block = 70; continue; }
                case 69:
                    block = 67; continue;
                case 70:
                    i4 = 3;
                    i7 = ((api.x8.Cache) o0).j(i4, i2);
                    o8 = ((Object[]) o1)[i14];
                    ((api.x8.Cache) o0).e(o8, i7);
                case 71:
                    i14 = i14 + 1;
                    block = 63; continue;
                case 72:
                    if (i6 == 0) { block = 74; continue; }
                case 73:
                    o1 = api.java.lang.System.out;
                    o2 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o2).$init();
                    o4 = "addMessage: ";
                    ((api.java.lang.StringBuffer) o2).append(o4);
                    ((api.java.lang.StringBuffer) o2).append$2(o3);
                    o2 = ((api.java.lang.StringBuffer) o2).$toString();
                    ((api.java.io.PrintStream) o1).println(o2);
                case 74:
                    return o3;
            }
        }
    }

    /** d(Lx8/j0;ILx8/E0;I)V */
    public static void d(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l2 = 0L, l4 = 0L, l7 = 0L, l10 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = arg1;
                    i6 = arg4;
                    bridge.Runtime.lock(self);
                    l2 = 0L;
                    if (arg3 == null) { block = 3; continue; }
                case 1:
                    try {
                        l4 = ((api.x8.Record) arg3).r();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        l4 = l2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        i7 = 0;
                        o7 = null;
                        i8 = arg2;
                        o7 = ((api.x8.Cache) self).i(arg1, arg2, i7);
                        i2 = Long.compare(l4, l2);
                        if (i2 != 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        if (o7 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    try {
                        i2 = ((api.x8.Cache$c) o7).a(i6);
                        if (i2 > 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 7:
                    try {
                        ((api.x8.Cache) self).p(arg1, arg2);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 8:
                    try {
                        if (o7 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 9:
                    try {
                        i2 = ((api.x8.Cache$c) o7).a(i6);
                        if (i2 > 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 10:
                    try {
                        i7 = 0;
                        o7 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 11:
                    try {
                        if (o7 != null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 12:
                    try {
                        o9 = api.x8.Cache$d.$allocate();
                        i2 = ((api.x8.Cache) o1).b;
                        l10 = (long) i2;
                        o2 = o9;
                        o3 = arg1;
                        i4 = arg2;
                        o5 = arg3;
                        i6 = arg4;
                        l7 = l10;
                        ((api.x8.Cache$d) o2).$init(o3, i4, o5, i6, l7);
                        ((api.x8.Cache) self).b(arg1, o9);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 13:
                    bridge.Runtime.unlock(self);
                    return;
                case 14:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** e(Lx8/s0;I)V */
    public static void e(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA1 = 0;
        long l0 = 0L, l3 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        l0 = ((api.x8.RRset) arg1).g();
                        o2 = ((api.x8.RRset) arg1).f();
                        i3 = ((api.x8.RRset) arg1).getType();
                        i4 = 0;
                        o4 = null;
                        o4 = ((api.x8.Cache) self).i(o2, i3, i4);
                        l5 = 0L;
                        i0 = Long.compare(l0, l5);
                        if (i0 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        if (o4 == null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        iA1 = ((api.x8.Cache$c) o4).a(arg2);
                        if (iA1 > 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.x8.Cache) self).p(o2, i3);
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        if (o4 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i0 = ((api.x8.Cache$c) o4).a(arg2);
                        if (i0 > 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        i4 = 0;
                        o4 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        if (o4 != null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        i0 = (arg1 instanceof api.x8.Cache$b ? 1 : 0);
                        if (i0 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.x8.Cache$b.class);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        o0 = api.x8.Cache$b.$allocate();
                        i1 = ((api.x8.Cache) self).c;
                        l3 = (long) i1;
                        ((api.x8.Cache$b) o0).$init(arg1, arg2, l3);
                        arg1 = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        ((api.x8.Cache) self).b(o2, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    bridge.Runtime.unlock(self);
                    return;
                case 15:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(Ljava/lang/Object;)[Lx8/j$c; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                        if (i0 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                        i0 = ((api.java.util.List) arg1).size();
                        o0 = new api.x8.Cache$c[i0];
                        arg1 = ((api.java.util.List) arg1).toArray(o0);
                        arg1 = bridge.Runtime.cast(arg1, api.x8.Cache$c[].class);
                        arg1 = bridge.Runtime.cast(arg1, api.x8.Cache$c[].class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    block = 7; continue;
                case 5:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.x8.Cache$c.class);
                        i0 = 1;
                        o0 = new api.x8.Cache$c[i0];
                        i1 = 0;
                        o1 = null;
                        ((Object[]) o0)[i1] = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.x8.Cache) self).a;
                        ((api.java.util.AbstractMap) o0).clear();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** h(Lx8/j0;)Ljava/lang/Object; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.x8.Cache) self).a;
                        arg1 = ((api.java.util.AbstractMap) o0).get(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** i(Lx8/j0;II)Lx8/j$c; */
    public static Object i(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.x8.Cache) self).h(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    try {
                        arg1 = ((api.x8.Cache) self).o(arg1, o0, arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** j(IZ)I */
    public static int j(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    i1 = 3;
                    i2 = 1;
                    if (arg1 != i2) { block = 4; continue; }
                case 1:
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    return i0;
                case 3:
                    return i1;
                case 4:
                    i3 = 2;
                    if (arg1 != i3) { block = 8; continue; }
                case 5:
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    return i1;
                case 8:
                    if (arg1 != i1) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "getCred: invalid section";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** l(Lx8/j0;II)Lx8/K0; */
    public static Object l(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    i0 = arg2;
                    i2 = arg3;
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i3 = ((api.x8.Name) arg1).r();
                        i4 = i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 2:
                    try {
                        i6 = 1;
                        if (i4 < i6) { block = 59; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 3:
                    try {
                        if (i4 != i6) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 4:
                    try {
                        i7 = i6;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 5:
                    try {
                        i7 = 0;
                        o7 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        if (i4 != i3) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        i8 = i6;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        i8 = 0;
                        o8 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        if (i7 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        o7 = api.x8.Name.m;
                        o10 = arg1;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o0 = caughtError;
                        block = 62; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 12:
                    try {
                        if (i8 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 13:
                    try {
                        o7 = arg1;
                        o10 = o7;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 14:
                    try {
                        o7 = api.x8.Name.$allocate();
                        i9 = i3 - i4;
                        o10 = arg1;
                        ((api.x8.Name) o7).$init(o10, i9);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 15:
                    try {
                        o9 = ((api.x8.Cache) o1).a;
                        o9 = ((api.java.util.AbstractMap) o9).get(o7);
                        if (o9 != null) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 16:
                    try {
                        block = 58; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 17:
                    try {
                        i11 = 2;
                        i12 = 6;
                        if (i8 == 0) { block = 32; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 18:
                    try {
                        i13 = 255;
                        if (i0 != i13) { block = 32; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 19:
                    try {
                        o13 = api.x8.SetResponse.$allocate();
                        ((api.x8.SetResponse) o13).$init(i12);
                        o12 = ((api.x8.Cache) o1).f(o9);
                        i14 = 0;
                        o14 = null;
                        i15 = 0;
                        o15 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 20:
                    try {
                        i6 = java.lang.reflect.Array.getLength(o12);
                        if (i14 >= i6) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 21:
                    try {
                        o6 = ((Object[]) o12)[i14];
                        i16 = ((api.x8.Cache$c) o6).b();
                        if (i16 == 0) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 22:
                    try {
                        i6 = ((api.x8.Cache$c) o6).getType();
                        ((api.x8.Cache) o1).p(o7, i6);
                        block = 29; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 23:
                    try {
                        i5 = (o6 instanceof api.x8.Cache$b ? 1 : 0);
                        if (i5 != 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 24:
                    try {
                        block = 29; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 25:
                    try {
                        i5 = ((api.x8.Cache$c) o6).a(i2);
                        if (i5 >= 0) { block = 27; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 26:
                    try {
                        block = 29; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 27:
                    try {
                        o6 = bridge.Runtime.cast(o6, api.x8.Cache$b.class);
                        ((api.x8.SetResponse) o13).a(o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 28:
                    i15 = i15 + 1;
                case 29:
                    i14 = i14 + 1;
                    block = 20; continue;
                case 30:
                    if (i15 <= 0) { block = 49; continue; }
                case 31:
                    bridge.Runtime.unlock(self);
                    return o13;
                case 32:
                    i5 = 5;
                    if (i8 == 0) { block = 44; continue; }
                case 33:
                    try {
                        o6 = ((api.x8.Cache) o1).o(o7, o9, i0, i2);
                        if (o6 == null) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 34:
                    try {
                        i13 = (o6 instanceof api.x8.Cache$b ? 1 : 0);
                        if (i13 == 0) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 35:
                    try {
                        o0 = api.x8.SetResponse.$allocate();
                        ((api.x8.SetResponse) o0).$init(i12);
                        o6 = bridge.Runtime.cast(o6, api.x8.Cache$b.class);
                        ((api.x8.SetResponse) o0).a(o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 36:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 37:
                    if (o6 == null) { block = 40; continue; }
                case 38:
                    try {
                        o0 = api.x8.SetResponse.$allocate();
                        ((api.x8.SetResponse) o0).$init(i11);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 39:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 40:
                    try {
                        o5 = ((api.x8.Cache) o1).o(o7, o9, i5, i2);
                        if (o5 == null) { block = 49; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 41:
                    try {
                        i6 = (o5 instanceof api.x8.Cache$b ? 1 : 0);
                        if (i6 == 0) { block = 49; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 42:
                    try {
                        o0 = api.x8.SetResponse.$allocate();
                        o5 = bridge.Runtime.cast(o5, api.x8.Cache$b.class);
                        i2 = 4;
                        ((api.x8.SetResponse) o0).$init(i2, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 43:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 44:
                    i6 = 39;
                case 45:
                    try {
                        o6 = ((api.x8.Cache) o1).o(o7, o9, i6, i2);
                        if (o6 == null) { block = 49; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 46:
                    try {
                        i12 = (o6 instanceof api.x8.Cache$b ? 1 : 0);
                        if (i12 == 0) { block = 49; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 47:
                    try {
                        o0 = api.x8.SetResponse.$allocate();
                        o6 = bridge.Runtime.cast(o6, api.x8.Cache$b.class);
                        ((api.x8.SetResponse) o0).$init(i5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 48:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 49:
                    try {
                        o5 = ((api.x8.Cache) o1).o(o7, o9, i11, i2);
                        if (o5 == null) { block = 53; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 50:
                    try {
                        i6 = (o5 instanceof api.x8.Cache$b ? 1 : 0);
                        if (i6 == 0) { block = 53; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 51:
                    try {
                        o0 = api.x8.SetResponse.$allocate();
                        o5 = bridge.Runtime.cast(o5, api.x8.Cache$b.class);
                        i2 = 3;
                        ((api.x8.SetResponse) o0).$init(i2, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 52:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 53:
                    if (i8 == 0) { block = 58; continue; }
                case 54:
                    i5 = 0;
                    o5 = null;
                case 55:
                    try {
                        o5 = ((api.x8.Cache) o1).o(o7, o9, i5, i2);
                        if (o5 == null) { block = 58; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 56:
                    try {
                        i5 = 1;
                        o0 = api.x8.SetResponse.k(i5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 57:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 58:
                    i4 = i4 + -1;
                    block = 2; continue;
                case 59:
                    i0 = 0;
                    o0 = null;
                case 60:
                    try {
                        o0 = api.x8.SetResponse.k(i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 61:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 62:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** m(Lx8/j0;II)Lx8/K0; */
    public static Object m(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        arg1 = ((api.x8.Cache) self).l(arg1, arg2, arg3);
        return arg1;
    }

    /** o(Lx8/j0;Ljava/lang/Object;II)Lx8/j$c; */
    public static Object o(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                    i0 = 255;
                    if (arg3 == i0) { block = 21; continue; }
                case 1:
                    try {
                        i0 = (arg2 instanceof api.java.util.List ? 1 : 0);
                        i1 = 0;
                        o1 = null;
                        if (i0 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                        i0 = 0;
                        o0 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        i2 = ((api.java.util.List) arg2).size();
                        if (i0 >= i2) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.java.util.List) arg2).get(i0);
                        o2 = bridge.Runtime.cast(o2, api.x8.Cache$c.class);
                        i3 = ((api.x8.Cache$c) o2).getType();
                        if (i3 != arg3) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        i0 = i0 + 1;
                        block = 3; continue;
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
                        o2 = arg2;
                        o2 = bridge.Runtime.cast(o2, api.x8.Cache$c.class);
                        iA2 = ((api.x8.Cache$c) o2).getType();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    if (iA2 != arg3) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o2 = o1;
                case 12:
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    bridge.Runtime.unlock(self);
                    return o1;
                case 14:
                    try {
                        iA2 = ((api.x8.Cache$c) o2).b();
                        if (iA2 == 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    try {
                        ((api.x8.Cache) self).p(arg1, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    bridge.Runtime.unlock(self);
                    return o1;
                case 17:
                    try {
                        iA1 = ((api.x8.Cache$c) o2).a(arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 18:
                    if (iA1 >= 0) { block = 20; continue; }
                case 19:
                    bridge.Runtime.unlock(self);
                    return o1;
                case 20:
                    bridge.Runtime.unlock(self);
                    return o2;
                case 21:
                    try {
                        arg1 = api.java.lang.IllegalArgumentException.$allocate();
                        arg2 = "oneElement(ANY)";
                        ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 22:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** p(Lx8/j0;I)V */
    public static void p(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.x8.Cache) self).a;
                        o0 = ((api.java.util.AbstractMap) o0).get(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 2:
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        i1 = (o0 instanceof api.java.util.List ? 1 : 0);
                        if (i1 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 5:
                    try {
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        i1 = 0;
                        o1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        i2 = ((api.java.util.List) o0).size();
                        if (i1 >= i2) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        o2 = ((api.java.util.List) o0).get(i1);
                        o2 = bridge.Runtime.cast(o2, api.x8.Cache$c.class);
                        i2 = ((api.x8.Cache$c) o2).getType();
                        if (i2 != arg2) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        ((api.java.util.List) o0).remove(i1);
                        arg2 = ((api.java.util.List) o0).size();
                        if (arg2 != 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        oA2 = ((api.x8.Cache) self).a;
                        ((api.java.util.AbstractMap) oA2).remove(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    arg1 = caughtError;
                    block = 19; continue;
                case 12:
                    bridge.Runtime.unlock(self);
                    return;
                case 13:
                    i1 = i1 + 1;
                    block = 6; continue;
                case 14:
                    try {
                        o0 = bridge.Runtime.cast(o0, api.x8.Cache$c.class);
                        i0 = ((api.x8.Cache$c) o0).getType();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 15:
                    if (i0 == arg2) { block = 17; continue; }
                case 16:
                    bridge.Runtime.unlock(self);
                    return;
                case 17:
                    try {
                        oA2 = ((api.x8.Cache) self).a;
                        ((api.java.util.AbstractMap) oA2).remove(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 18:
                    bridge.Runtime.unlock(self);
                    return;
                case 19:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o1 = ((api.x8.Cache) self).a;
                        o1 = ((api.java.util.AbstractMap) o1).values();
                        o1 = ((api.java.util.Collection) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = ((api.x8.Cache) self).f(o2);
                        i3 = 0;
                        o3 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i4 = java.lang.reflect.Array.getLength(o2);
                        if (i3 >= i4) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o4 = ((Object[]) o2)[i3];
                        ((api.java.lang.StringBuffer) o0).append$2(o4);
                        o4 = "\n";
                        ((api.java.lang.StringBuffer) o0).append(o4);
                        i3 = i3 + 1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    o0 = ((api.java.lang.StringBuffer) o0).$toString();
                    return o0;
                case 9:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    throw (Throwable) o0;
            }
        }
    }
}
