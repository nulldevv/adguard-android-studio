package lowered.k3;

/** DatabaseAdapterImpl.kt (k3.b$r) */
public final class DatabaseAdapterImpl$r {
    /** Ln3/a; */
    public Object e;
    /** Lk3/b; */
    public Object i;

    /** <init>(Ln3/a;Lk3/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.k3.DatabaseAdapterImpl$r) self).e = arg1;
        ((api.k3.DatabaseAdapterImpl$r) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Boolean; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.k3.DatabaseAdapterImpl.B();
                    o2 = api.k3.DatabaseAdapterImpl$r$a.$allocate();
                    o3 = ((api.k3.DatabaseAdapterImpl$r) o0).e;
                    ((api.k3.DatabaseAdapterImpl$r$a) o2).$init(o3);
                    ((api.F2.Logger) o1).e(o2);
                    o1 = ((api.k3.DatabaseAdapterImpl$r) o0).e;
                    o1 = ((api.n3.UpsertQuery) o1).a();
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.k3.DatabaseAdapterImpl.B();
                    o2 = api.k3.DatabaseAdapterImpl$r$b.e;
                    ((api.F2.Logger) o1).b(o2);
                    o1 = api.java.lang.Boolean.FALSE;
                    return o1;
                case 2:
                    o1 = ((api.k3.DatabaseAdapterImpl$r) o0).e;
                    o1 = ((api.n3.UpsertQuery) o1).a();
                    o1 = api.n6.q.o0(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                    if (o1 == null) { block = 31; continue; }
                case 3:
                    o1 = ((api.java.util.Map) o1).keySet();
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    block = 31; continue;
                case 5:
                    o2 = ((api.k3.DatabaseAdapterImpl$r) o0).e;
                    o11 = ((api.n3.UpsertQuery) o2).b();
                    o2 = ((api.k3.DatabaseAdapterImpl$r) o0).i;
                    api.k3.DatabaseAdapterImpl.f(o2, o11);
                    o2 = ((api.k3.DatabaseTableInfo) o11).a();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 6:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 14; continue; }
                case 7:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.l3.ColumnInfo.class);
                    o5 = ((api.l3.ColumnInfo) o5).getConstraints();
                    i6 = (o5 instanceof api.java.util.Collection ? 1 : 0);
                    if (i6 == 0) { block = 10; continue; }
                case 8:
                    i6 = ((api.java.util.Collection) o5).isEmpty();
                    if (i6 == 0) { block = 10; continue; }
                case 9:
                    block = 6; continue;
                case 10:
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 11:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 6; continue; }
                case 12:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.l3.ColumnConstraint.class);
                    i6 = (o6 instanceof api.l3.ColumnConstraint$d ? 1 : 0);
                    if (i6 == 0) { block = 11; continue; }
                case 13:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 6; continue;
                case 14:
                    o12 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o3, i2);
                    ((api.java.util.ArrayList) o12).$init(i2);
                    o2 = ((api.java.lang.Iterable) o3).iterator();
                case 15:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.l3.ColumnInfo.class);
                    o3 = ((api.l3.ColumnInfo) o3).getName();
                    ((api.java.util.Collection) o12).add(o3);
                    block = 15; continue;
                case 17:
                    o13 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o13).$init();
                    o2 = ((api.java.lang.Iterable) o1).iterator();
                case 18:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 21; continue; }
                case 19:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    i4 = ((api.java.util.List) o12).contains(o4);
                    i4 = i4 ^ 1;
                    if (i4 == 0) { block = 18; continue; }
                case 20:
                    ((api.java.util.Collection) o13).add(o3);
                    block = 18; continue;
                case 21:
                    o19 = api.k3.DatabaseAdapterImpl$r$e.e;
                    i20 = 30;
                    i21 = 0;
                    o21 = null;
                    o14 = ", ";
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    o15 = api.n6.q.v0(o13, o14, o15, o16, i17, o18, o19, i20, o21);
                    o14 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o14).$init();
                    o13 = ((api.k3.DatabaseTableInfo) o11).b();
                    i9 = 62;
                    i10 = 0;
                    o10 = null;
                    o3 = ", ";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o2 = o1;
                    o10 = api.n6.q.v0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
                    o8 = api.k3.DatabaseAdapterImpl$r$f.e;
                    i9 = 30;
                    o3 = ", ";
                    o17 = o15;
                    o15 = o10;
                    o10 = o16;
                    o2 = api.n6.q.v0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "INSERT INTO ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o13);
                    o4 = " (";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o15);
                    o4 = ") VALUES (";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ")";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.lang.StringBuilder) o14).append(o2);
                    i2 = ((api.java.util.Collection) o12).isEmpty();
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 23; continue; }
                case 22:
                    i19 = 62;
                    i20 = 0;
                    o20 = null;
                    o13 = ", ";
                    i2 = 0;
                    o2 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i3 = 0;
                    o3 = null;
                    i18 = 0;
                    o18 = null;
                    o4 = o14;
                    o14 = o2;
                    o2 = o17;
                    o17 = o3;
                    o3 = api.n6.q.v0(o12, o13, o14, o15, i16, o17, o18, i19, o20);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = " ON CONFLICT(";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ") DO UPDATE SET ";
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    block = 24; continue;
                case 23:
                    o4 = o14;
                case 24:
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    o3 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    o3 = ((api.k3.DatabaseAdapterImpl$r) o0).i;
                    o3 = api.k3.DatabaseAdapterImpl.o(o3);
                    if (o3 != null) { block = 26; continue; }
                case 25:
                    o1 = api.java.lang.Boolean.FALSE;
                    return o1;
                case 26:
                    o4 = ((api.k3.DatabaseAdapterImpl$r) o0).e;
                    o4 = ((api.n3.UpsertQuery) o4).a();
                    i4 = ((api.java.util.List) o4).isEmpty();
                    if (i4 == 0) { block = 28; continue; }
                case 27:
                    o1 = api.java.lang.Boolean.FALSE;
                    return o1;
                case 28:
                    o4 = ((api.k3.DatabaseAdapterImpl$r) o0).e;
                    o4 = ((api.n3.UpsertQuery) o4).a();
                    o1 = api.n6.q.Z0(o1);
                    i1 = ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) o3).a(o2, o4, o1);
                    if (i1 != 0) { block = 30; continue; }
                case 29:
                    o2 = api.k3.DatabaseAdapterImpl.B();
                    o3 = api.k3.DatabaseAdapterImpl$r$c.$allocate();
                    ((api.k3.DatabaseAdapterImpl$r$c) o3).$init(o11);
                    ((api.F2.Logger) o2).b(o3);
                case 30:
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    return o1;
                case 31:
                    o1 = api.k3.DatabaseAdapterImpl.B();
                    o2 = api.k3.DatabaseAdapterImpl$r$d.e;
                    ((api.F2.Logger) o1).b(o2);
                    o1 = api.java.lang.Boolean.FALSE;
                    return o1;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k3.DatabaseAdapterImpl$r) self).invoke();
        return o0;
    }
}
