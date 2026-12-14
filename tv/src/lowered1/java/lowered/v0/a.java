package lowered.v0;

/** v0.a */
public final class a {
    /** Lv0/a$a; */
    public static Object e;
    /** LF2/n; */
    public static Object f;
    /** La3/c; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.v0.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.v0.a$a) o0).$init(o1);
        api.v0.a.e = o0;
        o0 = api.F2.q.a;
        o1 = api.v0.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.v0.a.f = o0;
        return;
    }

    /** <init>(Lq3/g;La3/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "adapterFactory";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.q3.a) self).$init(arg1);
        ((api.v0.a) self).d = arg2;
        return;
    }

    /** a()Lq3/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l4 = 0L, l8 = 0L, l10 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o2 = ", will keep it";
                    o0 = api.v0.a.f;
                    o3 = "Applying adaptation N92: reducing filtering_log table size to 10000 rows";
                    ((api.F2.n) o0).info(o3);
                    o3 = api.k3.c.$allocate();
                    o4 = ((api.q3.a) self).c();
                    o4 = ((api.q3.g) o4).d();
                    o4 = ((api.o3.a) o4).q();
                    o5 = "databases";
                    o4 = ((api.o3.c) o4).b(o5);
                    o5 = "base.db";
                    o4 = ((api.o3.c) o4).b(o5);
                    ((api.k3.c) o3).$init(o4);
                    o4 = ((api.q3.a) self).c();
                    o3 = ((api.q3.g) o4).c(o3);
                    o4 = api.z1.b.c;
                    o5 = "SELECT COUNT(*) FROM filtering_log";
                    o5 = ((api.k3.a) o3).R(o4, o5);
                    o5 = ((api.h3.e) o5).a();
                    o5 = bridge.Runtime.cast(o5, api.k3.g.class);
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    if (o5 == null) { block = 7; continue; }
                case 1:
                    try {
                        o8 = ((api.java.util.Iterator) o5).next();
                        o8 = bridge.Runtime.cast(o8, api.k3.e.class);
                        o8 = ((api.k3.e) o8).getLong(i7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    api.z6.a.a(o5, o6);
                    if (o8 == null) { block = 7; continue; }
                case 3:
                    l8 = ((api.java.lang.Long) o8).longValue();
                    block = 8; continue;
                case 4:
                    o0 = caughtError;
                    o2 = o0;
                case 5:
                    try {
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    o0 = caughtError;
                    o3 = o0;
                    api.z6.a.a(o5, o2);
                    throw (Throwable) o3;
                case 7:
                    l8 = 0L;
                case 8:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o10 = "Current records count: ";
                    ((api.java.lang.StringBuilder) o5).append(o10);
                    ((api.java.lang.StringBuilder) o5).append(l8);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.F2.n) o0).info(o5);
                    l10 = 10000L;
                    i5 = Long.compare(l8, l10);
                    if (i5 > 0) { block = 10; continue; }
                case 9:
                    o2 = "No cleanup needed, records count is within limit";
                    ((api.F2.n) o0).info(o2);
                    o0 = api.q3.b$a.a;
                    return o0;
                case 10:
                    o0 = "SELECT id, event FROM filtering_log";
                    o0 = ((api.k3.a) o3).R(o4, o0);
                    o0 = ((api.h3.e) o0).a();
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.k3.g.class);
                    if (o4 != null) { block = 12; continue; }
                case 11:
                    o0 = api.q3.b$c.$allocate();
                    o2 = "Failed to select records from filtering log table";
                    ((api.q3.b$c) o0).$init(o2);
                    return o0;
                case 12:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                case 13:
                    try {
                        i0 = ((api.java.util.Iterator) o4).hasNext();
                        if (i0 == 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 14:
                    try {
                        o0 = ((api.java.util.Iterator) o4).next();
                        o0 = bridge.Runtime.cast(o0, api.k3.e.class);
                        o8 = ((api.k3.e) o0).getLong(i7);
                        if (o8 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 15:
                    try {
                        l8 = ((api.java.lang.Long) o8).longValue();
                        i10 = 1;
                        o0 = ((api.k3.e) o0).c(i10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 16:
                    if (o0 != null) { block = 18; continue; }
                case 17:
                    block = 13; continue;
                case 18:
                    try {
                        o10 = ((api.v0.a) o1).d;
                        o11 = api.v0.a$d.e;
                        o0 = ((api.a3.c) o10).b(o0, o11);
                        o0 = bridge.Runtime.cast(o0, api.z1.a.class);
                        if (o0 == null) { block = 22; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 19:
                    try {
                        l10 = ((api.v0.a) o1).d(o0);
                        o0 = api.v0.a$b.$allocate();
                        ((api.v0.a$b) o0).$init(l8, l10);
                        ((api.java.util.List) o5).add(o0);
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    try {
                        o0 = caughtError;
                        o2 = o0;
                        block = 40; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 21:
                    try {
                        o0 = caughtError;
                        block = 24; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 22:
                    try {
                        o0 = api.v0.a.f;
                        o10 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o10).$init();
                        o11 = "Failed to deserialize event for id=";
                        ((api.java.lang.StringBuilder) o10).append(o11);
                        ((api.java.lang.StringBuilder) o10).append(l8);
                        ((api.java.lang.StringBuilder) o10).append(o2);
                        o10 = ((api.java.lang.StringBuilder) o10).$toString();
                        ((api.F2.n) o0).warn(o10);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 23:
                    block = 13; continue;
                case 24:
                    try {
                        o10 = api.v0.a.f;
                        o0 = ((api.java.lang.Throwable) o0).getMessage();
                        o11 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o11).$init();
                        o12 = "Exception while deserializing event for id=";
                        ((api.java.lang.StringBuilder) o11).append(o12);
                        ((api.java.lang.StringBuilder) o11).append(l8);
                        o8 = ": ";
                        ((api.java.lang.StringBuilder) o11).append(o8);
                        ((api.java.lang.StringBuilder) o11).append(o0);
                        ((api.java.lang.StringBuilder) o11).append(o2);
                        o0 = ((api.java.lang.StringBuilder) o11).$toString();
                        ((api.F2.n) o10).warn(o0);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 25:
                    try {
                        o0 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 26:
                    api.z6.a.a(o4, o6);
                    o0 = api.v0.a$c.$allocate();
                    ((api.v0.a$c) o0).$init();
                    o0 = api.n6.q.S0(o5, o0);
                    i2 = ((api.java.util.List) o5).size();
                    i2 = i2 + -10000;
                    i2 = api.H6.l.c(i2, i7);
                    o0 = api.n6.q.U0(o0, i2);
                    o2 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.n6.q.x(o0, i4);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 27:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 29; continue; }
                case 28:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.v0.a$b.class);
                    l4 = ((api.v0.a$b) o4).a();
                    o4 = api.java.lang.Long.valueOf(l4);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 27; continue;
                case 29:
                    i0 = ((api.java.util.List) o2).isEmpty();
                    if (i0 == 0) { block = 31; continue; }
                case 30:
                    o0 = api.v0.a.f;
                    o2 = "No records to delete after parsing";
                    ((api.F2.n) o0).info(o2);
                    o0 = api.q3.b$a.a;
                    return o0;
                case 31:
                    o0 = api.v0.a.f;
                    i4 = ((api.java.util.List) o2).size();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Deleting ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(i4);
                    o4 = " old records";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.F2.n) o0).info(o4);
                    i0 = 500;
                    o0 = api.n6.q.a0(o2, i0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 32:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 36; continue; }
                case 33:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    i15 = 62;
                    i16 = 0;
                    o16 = null;
                    o9 = ",";
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    o8 = o2;
                    o4 = api.n6.q.v0(o8, o9, o10, o11, i12, o13, o14, i15, o16);
                    o5 = api.z1.b.c;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o8 = "DELETE FROM filtering_log WHERE id IN (";
                    ((api.java.lang.StringBuilder) o6).append(o8);
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o4 = ")";
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o6).$toString();
                    i4 = ((api.k3.a) o3).K0(o5, o4);
                    if (i4 == 0) { block = 35; continue; }
                case 34:
                    i2 = ((api.java.util.List) o2).size();
                    i7 = i7 + i2;
                    block = 32; continue;
                case 35:
                    o4 = api.v0.a.f;
                    i2 = ((api.java.util.List) o2).size();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Failed to delete batch of ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(i2);
                    o2 = " records";
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.F2.n) o4).warn(o2);
                    block = 32; continue;
                case 36:
                    o0 = api.v0.a.f;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Successfully deleted ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i7);
                    o3 = " old records from filtering_log";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o0).info(o2);
                    if (i7 <= 0) { block = 38; continue; }
                case 37:
                    o0 = api.q3.b$a.a;
                    block = 39; continue;
                case 38:
                    o0 = api.q3.b$c.$allocate();
                    o2 = "Failed to delete any records";
                    ((api.q3.b$c) o0).$init(o2);
                case 39:
                    return o0;
                case 40:
                    try {
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 41:
                    o0 = caughtError;
                    o3 = o0;
                    api.z6.a.a(o4, o2);
                    throw (Throwable) o3;
            }
        }
    }

    /** d(Lz1/a;)J */
    public static long d(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.z1.a$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.z1.a$a.class);
                    l0 = ((api.z1.a$a) arg1).a();
                    block = 20; continue;
                case 2:
                    i0 = (arg1 instanceof api.z1.a$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.z1.a$b.class);
                    l0 = ((api.z1.a$b) arg1).a();
                    block = 20; continue;
                case 4:
                    i0 = (arg1 instanceof api.z1.a$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.z1.a$c.class);
                    l0 = ((api.z1.a$c) arg1).a();
                    block = 20; continue;
                case 6:
                    i0 = (arg1 instanceof api.z1.a$d ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.z1.a$d.class);
                    l0 = ((api.z1.a$d) arg1).a();
                    block = 20; continue;
                case 8:
                    i0 = (arg1 instanceof api.z1.a$e ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = bridge.Runtime.cast(arg1, api.z1.a$e.class);
                    l0 = ((api.z1.a$e) arg1).a();
                    block = 20; continue;
                case 10:
                    i0 = (arg1 instanceof api.z1.a$k ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = bridge.Runtime.cast(arg1, api.z1.a$k.class);
                    l0 = ((api.z1.a$k) arg1).a();
                    block = 20; continue;
                case 12:
                    i0 = (arg1 instanceof api.z1.a$i ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg1 = bridge.Runtime.cast(arg1, api.z1.a$i.class);
                    l0 = ((api.z1.a$i) arg1).a();
                    block = 20; continue;
                case 14:
                    i0 = (arg1 instanceof api.z1.a$j ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    arg1 = bridge.Runtime.cast(arg1, api.z1.a$j.class);
                    l0 = ((api.z1.a$j) arg1).a();
                    block = 20; continue;
                case 16:
                    i0 = (arg1 instanceof api.z1.a$h ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    arg1 = bridge.Runtime.cast(arg1, api.z1.a$h.class);
                    l0 = ((api.z1.a$h) arg1).a();
                    block = 20; continue;
                case 18:
                    i0 = (arg1 instanceof api.z1.a$g ? 1 : 0);
                    if (i0 == 0) { block = 21; continue; }
                case 19:
                    arg1 = bridge.Runtime.cast(arg1, api.z1.a$g.class);
                    l0 = ((api.z1.a$g) arg1).a();
                case 20:
                    return l0;
                case 21:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
