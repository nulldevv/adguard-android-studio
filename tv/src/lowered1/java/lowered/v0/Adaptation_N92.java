package lowered.v0;

/** Adaptation_N92.kt (v0.a) */
public final class Adaptation_N92 {
    /** Lv0/a$a; */
    public static Object e;
    /** LF2/n; */
    public static Object f;
    /** La3/c; */
    public Object jsonSerializer;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.v0.Adaptation_N92$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.v0.Adaptation_N92$a) o0).$init(o1);
        api.v0.Adaptation_N92.e = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.v0.Adaptation_N92.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.v0.Adaptation_N92.f = o0;
        return;
    }

    /** <init>(Lq3/g;La3/c;)V */
    public static void initialize(Object self, Object adapterFactory, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        o0 = "adapterFactory";
        api.kotlin.jvm.internal.Intrinsics.f(adapterFactory, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.f(jsonSerializer, o0);
        ((api.q3.Adaptation) self).$init(adapterFactory);
        ((api.v0.Adaptation_N92) self).jsonSerializer = jsonSerializer;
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
                    o0 = api.v0.Adaptation_N92.f;
                    o3 = "Applying adaptation N92: reducing filtering_log table size to 10000 rows";
                    ((api.F2.Logger) o0).info(o3);
                    o3 = api.k3.DatabaseInfo.$allocate();
                    o4 = ((api.q3.Adaptation) self).getAdapterFactory();
                    o4 = ((api.q3.AdapterFactory) o4).d();
                    o4 = ((api.o3.FileSystemAdapter) o4).q();
                    o5 = "databases";
                    o4 = ((api.o3.Url) o4).b(o5);
                    o5 = "base.db";
                    o4 = ((api.o3.Url) o4).b(o5);
                    ((api.k3.DatabaseInfo) o3).$init(o4);
                    o4 = ((api.q3.Adaptation) self).getAdapterFactory();
                    o3 = ((api.q3.AdapterFactory) o4).c(o3);
                    o4 = api.z1.FilteringLogTableInfo_N92_fabac9d7.c;
                    o5 = "SELECT COUNT(*) FROM filtering_log";
                    o5 = ((api.k3.DatabaseAdapter) o3).R(o4, o5);
                    o5 = ((api.h3.StorageValue) o5).a();
                    o5 = bridge.Runtime.cast(o5, api.k3.RowIterator.class);
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    if (o5 == null) { block = 7; continue; }
                case 1:
                    try {
                        o8 = ((api.java.util.Iterator) o5).next();
                        o8 = bridge.Runtime.cast(o8, api.k3.Row.class);
                        o8 = ((api.k3.Row) o8).getLong(i7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    api.z6.AutoCloseableJVM.a(o5, o6);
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
                    api.z6.AutoCloseableJVM.a(o5, o2);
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
                    ((api.F2.Logger) o0).info(o5);
                    l10 = 10000L;
                    i5 = Long.compare(l8, l10);
                    if (i5 > 0) { block = 10; continue; }
                case 9:
                    o2 = "No cleanup needed, records count is within limit";
                    ((api.F2.Logger) o0).info(o2);
                    o0 = api.q3.AdaptationResult$a.a;
                    return o0;
                case 10:
                    o0 = "SELECT id, event FROM filtering_log";
                    o0 = ((api.k3.DatabaseAdapter) o3).R(o4, o0);
                    o0 = ((api.h3.StorageValue) o0).a();
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.k3.RowIterator.class);
                    if (o4 != null) { block = 12; continue; }
                case 11:
                    o0 = api.q3.AdaptationResult$c.$allocate();
                    o2 = "Failed to select records from filtering log table";
                    ((api.q3.AdaptationResult$c) o0).$init(o2);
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
                        o0 = bridge.Runtime.cast(o0, api.k3.Row.class);
                        o8 = ((api.k3.Row) o0).getLong(i7);
                        if (o8 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 15:
                    try {
                        l8 = ((api.java.lang.Long) o8).longValue();
                        i10 = 1;
                        o0 = ((api.k3.Row) o0).c(i10);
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
                        o10 = ((api.v0.Adaptation_N92) o1).jsonSerializer;
                        o11 = api.v0.Adaptation_N92$d.e;
                        o0 = ((api.a3.JsonSerializer) o10).b(o0, o11);
                        o0 = bridge.Runtime.cast(o0, api.z1.FilteringLogEvent_N92_fabac9d7.class);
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
                        l10 = ((api.v0.Adaptation_N92) o1).d(o0);
                        o0 = api.v0.Adaptation_N92$b.$allocate();
                        ((api.v0.Adaptation_N92$b) o0).$init(l8, l10);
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
                        o0 = api.v0.Adaptation_N92.f;
                        o10 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o10).$init();
                        o11 = "Failed to deserialize event for id=";
                        ((api.java.lang.StringBuilder) o10).append(o11);
                        ((api.java.lang.StringBuilder) o10).append(l8);
                        ((api.java.lang.StringBuilder) o10).append(o2);
                        o10 = ((api.java.lang.StringBuilder) o10).$toString();
                        ((api.F2.Logger) o0).warn(o10);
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
                        o10 = api.v0.Adaptation_N92.f;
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
                        ((api.F2.Logger) o10).warn(o0);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 25:
                    try {
                        o0 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 26:
                    api.z6.AutoCloseableJVM.a(o4, o6);
                    o0 = api.v0.Comparisons$c.$allocate();
                    ((api.v0.Comparisons$c) o0).$init();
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
                    o4 = bridge.Runtime.cast(o4, api.v0.Adaptation_N92$b.class);
                    l4 = ((api.v0.Adaptation_N92$b) o4).a();
                    o4 = api.java.lang.Long.valueOf(l4);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 27; continue;
                case 29:
                    i0 = ((api.java.util.List) o2).isEmpty();
                    if (i0 == 0) { block = 31; continue; }
                case 30:
                    o0 = api.v0.Adaptation_N92.f;
                    o2 = "No records to delete after parsing";
                    ((api.F2.Logger) o0).info(o2);
                    o0 = api.q3.AdaptationResult$a.a;
                    return o0;
                case 31:
                    o0 = api.v0.Adaptation_N92.f;
                    i4 = ((api.java.util.List) o2).size();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Deleting ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(i4);
                    o4 = " old records";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.F2.Logger) o0).info(o4);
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
                    o5 = api.z1.FilteringLogTableInfo_N92_fabac9d7.c;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o8 = "DELETE FROM filtering_log WHERE id IN (";
                    ((api.java.lang.StringBuilder) o6).append(o8);
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o4 = ")";
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o6).$toString();
                    i4 = ((api.k3.DatabaseAdapter) o3).K0(o5, o4);
                    if (i4 == 0) { block = 35; continue; }
                case 34:
                    i2 = ((api.java.util.List) o2).size();
                    i7 = i7 + i2;
                    block = 32; continue;
                case 35:
                    o4 = api.v0.Adaptation_N92.f;
                    i2 = ((api.java.util.List) o2).size();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Failed to delete batch of ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(i2);
                    o2 = " records";
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.F2.Logger) o4).warn(o2);
                    block = 32; continue;
                case 36:
                    o0 = api.v0.Adaptation_N92.f;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Successfully deleted ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i7);
                    o3 = " old records from filtering_log";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o0).info(o2);
                    if (i7 <= 0) { block = 38; continue; }
                case 37:
                    o0 = api.q3.AdaptationResult$a.a;
                    block = 39; continue;
                case 38:
                    o0 = api.q3.AdaptationResult$c.$allocate();
                    o2 = "Failed to delete any records";
                    ((api.q3.AdaptationResult$c) o0).$init(o2);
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
                    api.z6.AutoCloseableJVM.a(o4, o2);
                    throw (Throwable) o3;
            }
        }
    }

    /** d(Lz1/a;)J */
    public static long d(Object self, Object event) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (event instanceof api.z1.FilteringLogEvent_N92_fabac9d7$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    event = bridge.Runtime.cast(event, api.z1.FilteringLogEvent_N92_fabac9d7$a.class);
                    l0 = ((api.z1.FilteringLogEvent_N92_fabac9d7$a) event).a();
                    block = 20; continue;
                case 2:
                    i0 = (event instanceof api.z1.FilteringLogEvent_N92_fabac9d7$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    event = bridge.Runtime.cast(event, api.z1.FilteringLogEvent_N92_fabac9d7$b.class);
                    l0 = ((api.z1.FilteringLogEvent_N92_fabac9d7$b) event).a();
                    block = 20; continue;
                case 4:
                    i0 = (event instanceof api.z1.FilteringLogEvent_N92_fabac9d7$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    event = bridge.Runtime.cast(event, api.z1.FilteringLogEvent_N92_fabac9d7$c.class);
                    l0 = ((api.z1.FilteringLogEvent_N92_fabac9d7$c) event).a();
                    block = 20; continue;
                case 6:
                    i0 = (event instanceof api.z1.FilteringLogEvent_N92_fabac9d7$d ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    event = bridge.Runtime.cast(event, api.z1.FilteringLogEvent_N92_fabac9d7$d.class);
                    l0 = ((api.z1.FilteringLogEvent_N92_fabac9d7$d) event).a();
                    block = 20; continue;
                case 8:
                    i0 = (event instanceof api.z1.FilteringLogEvent_N92_fabac9d7$e ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    event = bridge.Runtime.cast(event, api.z1.FilteringLogEvent_N92_fabac9d7$e.class);
                    l0 = ((api.z1.FilteringLogEvent_N92_fabac9d7$e) event).a();
                    block = 20; continue;
                case 10:
                    i0 = (event instanceof api.z1.FilteringLogEvent_N92_fabac9d7$k ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    event = bridge.Runtime.cast(event, api.z1.FilteringLogEvent_N92_fabac9d7$k.class);
                    l0 = ((api.z1.FilteringLogEvent_N92_fabac9d7$k) event).a();
                    block = 20; continue;
                case 12:
                    i0 = (event instanceof api.z1.FilteringLogEvent_N92_fabac9d7$i ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    event = bridge.Runtime.cast(event, api.z1.FilteringLogEvent_N92_fabac9d7$i.class);
                    l0 = ((api.z1.FilteringLogEvent_N92_fabac9d7$i) event).a();
                    block = 20; continue;
                case 14:
                    i0 = (event instanceof api.z1.FilteringLogEvent_N92_fabac9d7$j ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    event = bridge.Runtime.cast(event, api.z1.FilteringLogEvent_N92_fabac9d7$j.class);
                    l0 = ((api.z1.FilteringLogEvent_N92_fabac9d7$j) event).a();
                    block = 20; continue;
                case 16:
                    i0 = (event instanceof api.z1.FilteringLogEvent_N92_fabac9d7$h ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    event = bridge.Runtime.cast(event, api.z1.FilteringLogEvent_N92_fabac9d7$h.class);
                    l0 = ((api.z1.FilteringLogEvent_N92_fabac9d7$h) event).a();
                    block = 20; continue;
                case 18:
                    i0 = (event instanceof api.z1.FilteringLogEvent_N92_fabac9d7$g ? 1 : 0);
                    if (i0 == 0) { block = 21; continue; }
                case 19:
                    event = bridge.Runtime.cast(event, api.z1.FilteringLogEvent_N92_fabac9d7$g.class);
                    l0 = ((api.z1.FilteringLogEvent_N92_fabac9d7$g) event).a();
                case 20:
                    return l0;
                case 21:
                    event = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) event).$init();
                    throw (Throwable) event;
            }
        }
    }
}
