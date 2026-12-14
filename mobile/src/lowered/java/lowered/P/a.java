package lowered.P;

/** P.a */
public final class a {
    /** Ljava/util/HashMap; */
    public Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.P.a) self).a = o0;
        o0 = api.P.a$a.e;
        ((api.P.a) self).b = o0;
        return;
    }

    /** a(Le4/c;Ljava/util/Set;)Ljava/util/Set; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.e4.c) arg1).getValue();
                    o0 = ((api.P.a) self).a;
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 54; continue;
                case 2:
                    api.kotlin.jvm.internal.p.d(arg1);
                    i1 = (arg1 instanceof api.java.util.Set ? 1 : 0);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o2 = o0;
                    block = 5; continue;
                case 4:
                    o2 = arg1;
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.java.util.Set.class);
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    o0 = o2;
                    block = 54; continue;
                case 7:
                    o2 = api.java.util.Set.class;
                    o3 = api.kotlin.jvm.internal.H.b(o2);
                    o4 = api.java.lang.String.class;
                    o4 = api.kotlin.jvm.internal.H.b(o4);
                    i4 = api.kotlin.jvm.internal.p.b(o3, o4);
                    if (i4 == 0) { block = 11; continue; }
                case 8:
                    i1 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                case 10:
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 11:
                    o4 = api.java.lang.Integer.TYPE;
                    o4 = api.kotlin.jvm.internal.H.b(o4);
                    i4 = api.kotlin.jvm.internal.p.b(o3, o4);
                    if (i4 == 0) { block = 16; continue; }
                case 12:
                    i1 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 14:
                    i1 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 54; continue; }
                case 15:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = api.N8.o.m(arg1);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 16:
                    o4 = api.java.lang.Long.TYPE;
                    o4 = api.kotlin.jvm.internal.H.b(o4);
                    i4 = api.kotlin.jvm.internal.p.b(o3, o4);
                    if (i4 == 0) { block = 21; continue; }
                case 17:
                    i1 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    l0 = ((api.java.lang.Number) arg1).longValue();
                    arg1 = api.java.lang.Long.valueOf(l0);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 19:
                    i1 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 54; continue; }
                case 20:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = api.N8.o.o(arg1);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 21:
                    o4 = api.java.lang.Float.TYPE;
                    o4 = api.kotlin.jvm.internal.H.b(o4);
                    i4 = api.kotlin.jvm.internal.p.b(o3, o4);
                    if (i4 == 0) { block = 26; continue; }
                case 22:
                    i1 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 24:
                    i1 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 54; continue; }
                case 25:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = api.N8.o.k(arg1);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 26:
                    o4 = api.java.lang.Double.TYPE;
                    o4 = api.kotlin.jvm.internal.H.b(o4);
                    i4 = api.kotlin.jvm.internal.p.b(o3, o4);
                    if (i4 == 0) { block = 31; continue; }
                case 27:
                    i1 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 29; continue; }
                case 28:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) arg1).doubleValue());
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 29:
                    i1 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 54; continue; }
                case 30:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = api.N8.o.j(arg1);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 31:
                    o4 = api.java.lang.Boolean.TYPE;
                    o4 = api.kotlin.jvm.internal.H.b(o4);
                    i4 = api.kotlin.jvm.internal.p.b(o3, o4);
                    if (i4 == 0) { block = 39; continue; }
                case 32:
                    i1 = (arg1 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i1 == 0) { block = 34; continue; }
                case 33:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 34:
                    i1 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 54; continue; }
                case 35:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    o1 = api.java.util.Locale.ROOT;
                    arg1 = ((api.java.lang.String) arg1).toLowerCase(o1);
                    o1 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                    o1 = "true";
                    i1 = api.kotlin.jvm.internal.p.b(arg1, o1);
                    if (i1 == 0) { block = 37; continue; }
                case 36:
                    arg1 = api.java.lang.Boolean.TRUE;
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 37:
                    o1 = "false";
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o1);
                    if (iA1 == 0) { block = 54; continue; }
                case 38:
                    arg1 = api.java.lang.Boolean.FALSE;
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 39:
                    o2 = api.kotlin.jvm.internal.H.b(o2);
                    i2 = api.kotlin.jvm.internal.p.b(o3, o2);
                    if (i2 == 0) { block = 54; continue; }
                case 40:
                    if (i1 == 0) { block = 42; continue; }
                case 41:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Set.class);
                    block = 45; continue;
                case 42:
                    i1 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 44; continue; }
                case 43:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
                    arg1 = api.f7.q.d1(arg1);
                    block = 45; continue;
                case 44:
                    arg1 = o0;
                case 45:
                    if (arg1 == null) { block = 54; continue; }
                case 46:
                    i1 = ((api.java.util.Collection) arg1).isEmpty();
                    i2 = 1;
                    if (i1 == 0) { block = 48; continue; }
                case 47:
                    block = 52; continue;
                case 48:
                    o1 = ((api.java.lang.Iterable) arg1).iterator();
                case 49:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 52; continue; }
                case 50:
                    o3 = ((api.java.util.Iterator) o1).next();
                    i3 = (o3 instanceof api.java.lang.String ? 1 : 0);
                    if (i3 != 0) { block = 49; continue; }
                case 51:
                    i2 = 0;
                    o2 = null;
                case 52:
                    if (i2 == 0) { block = 54; continue; }
                case 53:
                    o0 = arg1;
                case 54:
                    if (o0 != null) { block = 56; continue; }
                case 55:
                    block = 57; continue;
                case 56:
                    arg2 = o0;
                case 57:
                    return arg2;
            }
        }
    }

    /** b(Le4/c;Ljava/lang/Long;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.P.a) self).a;
                    arg1 = ((api.e4.c) arg1).getValue();
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    block = 3; continue;
                case 2:
                    arg2 = ((api.P.a) self).a;
                    arg1 = ((api.e4.c) arg1).getValue();
                    ((api.java.util.HashMap) arg2).remove(arg1);
                case 3:
                    return;
            }
        }
    }

    /** c(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "deserializer";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.P.a) self).n(arg1, o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = arg1;
                case 5:
                    return arg2;
            }
        }
    }

    /** d(Le4/c;Lx5/e;)V */
    public static void d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.P.a) self).a;
                    arg1 = ((api.e4.c) arg1).getValue();
                    iA2 = ((api.x5.e) arg2).getCode();
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    block = 3; continue;
                case 2:
                    arg2 = ((api.P.a) self).a;
                    arg1 = ((api.e4.c) arg1).getValue();
                    ((api.java.util.HashMap) arg2).remove(arg1);
                case 3:
                    return;
            }
        }
    }

    /** e()Lkotlin/jvm/functions/Function1; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.a) self).b;
        return o0;
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P.a) self).a;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o1 = "<get-keys>(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.e4.d.$allocate();
                    api.kotlin.jvm.internal.p.d(o2);
                    ((api.e4.d) o3).$init(o2);
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** g(Le4/c;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.P.a) self).a;
                    o1 = ((api.e4.c) arg1).getValue();
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    i1 = (o0 instanceof api.java.lang.Long ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Long.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 61; continue; }
                case 4:
                    arg1 = ((api.e4.c) arg1).getValue();
                    o0 = ((api.P.a) self).a;
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    block = 58; continue;
                case 6:
                    api.kotlin.jvm.internal.p.d(arg1);
                    i0 = (arg1 instanceof api.java.lang.Long ? 1 : 0);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = o2;
                    block = 9; continue;
                case 8:
                    o0 = arg1;
                case 9:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Long.class);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o2 = o0;
                    block = 58; continue;
                case 11:
                    o0 = api.java.lang.Long.class;
                    o0 = api.kotlin.jvm.internal.H.b(o0);
                    o1 = api.java.lang.String.class;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 15; continue; }
                case 12:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                case 14:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 15:
                    o1 = api.java.lang.Integer.TYPE;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 20; continue; }
                case 16:
                    i0 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 18:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 19:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = api.N8.o.m(arg1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 20:
                    o1 = api.java.lang.Long.TYPE;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 25; continue; }
                case 21:
                    i0 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    l0 = ((api.java.lang.Number) arg1).longValue();
                    o2 = api.java.lang.Long.valueOf(l0);
                    block = 58; continue;
                case 23:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 24:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    o2 = api.N8.o.o(arg1);
                    block = 58; continue;
                case 25:
                    o1 = api.java.lang.Float.TYPE;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 30; continue; }
                case 26:
                    i0 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 28:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 29:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = api.N8.o.k(arg1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 30:
                    o1 = api.java.lang.Double.TYPE;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 35; continue; }
                case 31:
                    i0 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 33; continue; }
                case 32:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) arg1).doubleValue());
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 33:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 34:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = api.N8.o.j(arg1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 35:
                    o1 = api.java.lang.Boolean.TYPE;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 43; continue; }
                case 36:
                    i0 = (arg1 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 38:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 39:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    o0 = api.java.util.Locale.ROOT;
                    arg1 = ((api.java.lang.String) arg1).toLowerCase(o0);
                    o0 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "true";
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 41; continue; }
                case 40:
                    arg1 = api.java.lang.Boolean.TRUE;
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 41:
                    o0 = "false";
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 58; continue; }
                case 42:
                    arg1 = api.java.lang.Boolean.FALSE;
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 43:
                    o1 = api.java.util.Set.class;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 58; continue; }
                case 44:
                    i0 = (arg1 instanceof api.java.util.Set ? 1 : 0);
                    if (i0 == 0) { block = 46; continue; }
                case 45:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Set.class);
                    block = 49; continue;
                case 46:
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 48; continue; }
                case 47:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
                    arg1 = api.f7.q.d1(arg1);
                    block = 49; continue;
                case 48:
                    arg1 = o2;
                case 49:
                    if (arg1 == null) { block = 58; continue; }
                case 50:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    i1 = 1;
                    if (i0 == 0) { block = 52; continue; }
                case 51:
                    block = 56; continue;
                case 52:
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                case 53:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 56; continue; }
                case 54:
                    o3 = ((api.java.util.Iterator) o0).next();
                    i3 = (o3 instanceof api.java.lang.String ? 1 : 0);
                    if (i3 != 0) { block = 53; continue; }
                case 55:
                    i1 = 0;
                    o1 = null;
                case 56:
                    if (i1 == 0) { block = 58; continue; }
                case 57:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                case 58:
                    if (o2 != null) { block = 60; continue; }
                case 59:
                    block = 62; continue;
                case 60:
                    arg2 = o2;
                    block = 62; continue;
                case 61:
                    arg2 = o0;
                case 62:
                    return arg2;
            }
        }
    }

    /** h(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.P.a) self).a;
                    o1 = ((api.e4.c) arg1).getValue();
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    i1 = (o0 instanceof api.java.lang.Integer ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 61; continue; }
                case 4:
                    arg1 = ((api.e4.c) arg1).getValue();
                    o0 = ((api.P.a) self).a;
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    block = 58; continue;
                case 6:
                    api.kotlin.jvm.internal.p.d(arg1);
                    i0 = (arg1 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = o2;
                    block = 9; continue;
                case 8:
                    o0 = arg1;
                case 9:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o2 = o0;
                    block = 58; continue;
                case 11:
                    o0 = api.java.lang.Integer.class;
                    o0 = api.kotlin.jvm.internal.H.b(o0);
                    o1 = api.java.lang.String.class;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 15; continue; }
                case 12:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                case 14:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 15:
                    o1 = api.java.lang.Integer.TYPE;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 20; continue; }
                case 16:
                    i0 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    o2 = api.java.lang.Integer.valueOf(iA1);
                    block = 58; continue;
                case 18:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 19:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    o2 = api.N8.o.m(arg1);
                    block = 58; continue;
                case 20:
                    o1 = api.java.lang.Long.TYPE;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 25; continue; }
                case 21:
                    i0 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    l0 = ((api.java.lang.Number) arg1).longValue();
                    arg1 = api.java.lang.Long.valueOf(l0);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 23:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 24:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = api.N8.o.o(arg1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 25:
                    o1 = api.java.lang.Float.TYPE;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 30; continue; }
                case 26:
                    i0 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 28:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 29:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = api.N8.o.k(arg1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 30:
                    o1 = api.java.lang.Double.TYPE;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 35; continue; }
                case 31:
                    i0 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 33; continue; }
                case 32:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) arg1).doubleValue());
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 33:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 34:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = api.N8.o.j(arg1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 35:
                    o1 = api.java.lang.Boolean.TYPE;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 43; continue; }
                case 36:
                    i0 = (arg1 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 38:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 39:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    o0 = api.java.util.Locale.ROOT;
                    arg1 = ((api.java.lang.String) arg1).toLowerCase(o0);
                    o0 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "true";
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 41; continue; }
                case 40:
                    arg1 = api.java.lang.Boolean.TRUE;
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 41:
                    o0 = "false";
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 58; continue; }
                case 42:
                    arg1 = api.java.lang.Boolean.FALSE;
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 43:
                    o1 = api.java.util.Set.class;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 58; continue; }
                case 44:
                    i0 = (arg1 instanceof api.java.util.Set ? 1 : 0);
                    if (i0 == 0) { block = 46; continue; }
                case 45:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Set.class);
                    block = 49; continue;
                case 46:
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 48; continue; }
                case 47:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
                    arg1 = api.f7.q.d1(arg1);
                    block = 49; continue;
                case 48:
                    arg1 = o2;
                case 49:
                    if (arg1 == null) { block = 58; continue; }
                case 50:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    i1 = 1;
                    if (i0 == 0) { block = 52; continue; }
                case 51:
                    block = 56; continue;
                case 52:
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                case 53:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 56; continue; }
                case 54:
                    o3 = ((api.java.util.Iterator) o0).next();
                    i3 = (o3 instanceof api.java.lang.String ? 1 : 0);
                    if (i3 != 0) { block = 53; continue; }
                case 55:
                    i1 = 0;
                    o1 = null;
                case 56:
                    if (i1 == 0) { block = 58; continue; }
                case 57:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                case 58:
                    if (o2 != null) { block = 60; continue; }
                case 59:
                    block = 62; continue;
                case 60:
                    arg2 = o2;
                    block = 62; continue;
                case 61:
                    arg2 = o0;
                case 62:
                    return arg2;
            }
        }
    }

    /** i(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "serializer";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    arg2 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    arg3 = ((api.P.a) self).a;
                    arg1 = ((api.e4.c) arg1).getValue();
                    ((api.java.util.Map) arg3).put(arg1, arg2);
                    return;
                case 3:
                    arg2 = ((api.P.a) self).a;
                    arg1 = ((api.e4.c) arg1).getValue();
                    ((api.java.util.HashMap) arg2).remove(arg1);
                    return;
            }
        }
    }

    /** j(Le4/c;Ljava/lang/String;)V */
    public static void j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.P.a) self).a;
                    arg1 = ((api.e4.c) arg1).getValue();
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    block = 3; continue;
                case 2:
                    arg2 = ((api.P.a) self).a;
                    arg1 = ((api.e4.c) arg1).getValue();
                    ((api.java.util.HashMap) arg2).remove(arg1);
                case 3:
                    return;
            }
        }
    }

    /** k(Le4/c;Lkotlin/jvm/functions/Function1;)Le4/a; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.o4.b$a.b(self, arg1, arg2);
        return arg1;
    }

    /** l(Le4/c;)Z */
    public static int l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.P.a) self).a;
        arg1 = ((api.e4.c) arg1).getValue();
        iA1 = ((api.java.util.HashMap) o0).containsKey(arg1);
        return iA1;
    }

    /** m(Le4/c;Ljava/lang/Boolean;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.P.a) self).a;
                    arg1 = ((api.e4.c) arg1).getValue();
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    block = 3; continue;
                case 2:
                    arg2 = ((api.P.a) self).a;
                    arg1 = ((api.e4.c) arg1).getValue();
                    ((api.java.util.HashMap) arg2).remove(arg1);
                case 3:
                    return;
            }
        }
    }

    /** n(Le4/c;Ljava/lang/String;)Ljava/lang/String; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.P.a) self).a;
                    o1 = ((api.e4.c) arg1).getValue();
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    i1 = (o0 instanceof api.java.lang.String ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 60; continue; }
                case 4:
                    arg1 = ((api.e4.c) arg1).getValue();
                    o0 = ((api.P.a) self).a;
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    block = 57; continue;
                case 6:
                    api.kotlin.jvm.internal.p.d(arg1);
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o1 = o2;
                    block = 9; continue;
                case 8:
                    o1 = arg1;
                case 9:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    o2 = o1;
                    block = 57; continue;
                case 11:
                    o1 = api.java.lang.String.class;
                    o3 = api.kotlin.jvm.internal.H.b(o1);
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i1 = api.kotlin.jvm.internal.p.b(o3, o1);
                    if (i1 == 0) { block = 14; continue; }
                case 12:
                    if (i0 == 0) { block = 57; continue; }
                case 13:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 14:
                    o1 = api.java.lang.Integer.TYPE;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i1 = api.kotlin.jvm.internal.p.b(o3, o1);
                    if (i1 == 0) { block = 19; continue; }
                case 15:
                    i1 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 17:
                    if (i0 == 0) { block = 57; continue; }
                case 18:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = api.N8.o.m(arg1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 19:
                    o1 = api.java.lang.Long.TYPE;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i1 = api.kotlin.jvm.internal.p.b(o3, o1);
                    if (i1 == 0) { block = 24; continue; }
                case 20:
                    i1 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    l0 = ((api.java.lang.Number) arg1).longValue();
                    arg1 = api.java.lang.Long.valueOf(l0);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 22:
                    if (i0 == 0) { block = 57; continue; }
                case 23:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = api.N8.o.o(arg1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 24:
                    o1 = api.java.lang.Float.TYPE;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i1 = api.kotlin.jvm.internal.p.b(o3, o1);
                    if (i1 == 0) { block = 29; continue; }
                case 25:
                    i1 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 27:
                    if (i0 == 0) { block = 57; continue; }
                case 28:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = api.N8.o.k(arg1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 29:
                    o1 = api.java.lang.Double.TYPE;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i1 = api.kotlin.jvm.internal.p.b(o3, o1);
                    if (i1 == 0) { block = 34; continue; }
                case 30:
                    i1 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 32; continue; }
                case 31:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) arg1).doubleValue());
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 32:
                    if (i0 == 0) { block = 57; continue; }
                case 33:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = api.N8.o.j(arg1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 34:
                    o1 = api.java.lang.Boolean.TYPE;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    i1 = api.kotlin.jvm.internal.p.b(o3, o1);
                    if (i1 == 0) { block = 42; continue; }
                case 35:
                    i1 = (arg1 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i1 == 0) { block = 37; continue; }
                case 36:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 37:
                    if (i0 == 0) { block = 57; continue; }
                case 38:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    o0 = api.java.util.Locale.ROOT;
                    arg1 = ((api.java.lang.String) arg1).toLowerCase(o0);
                    o0 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "true";
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 40; continue; }
                case 39:
                    arg1 = api.java.lang.Boolean.TRUE;
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 40:
                    o0 = "false";
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 57; continue; }
                case 41:
                    arg1 = api.java.lang.Boolean.FALSE;
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 42:
                    o0 = api.java.util.Set.class;
                    o0 = api.kotlin.jvm.internal.H.b(o0);
                    i0 = api.kotlin.jvm.internal.p.b(o3, o0);
                    if (i0 == 0) { block = 57; continue; }
                case 43:
                    i0 = (arg1 instanceof api.java.util.Set ? 1 : 0);
                    if (i0 == 0) { block = 45; continue; }
                case 44:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Set.class);
                    block = 48; continue;
                case 45:
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 47; continue; }
                case 46:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
                    arg1 = api.f7.q.d1(arg1);
                    block = 48; continue;
                case 47:
                    arg1 = o2;
                case 48:
                    if (arg1 == null) { block = 57; continue; }
                case 49:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    i1 = 1;
                    if (i0 == 0) { block = 51; continue; }
                case 50:
                    block = 55; continue;
                case 51:
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                case 52:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 55; continue; }
                case 53:
                    o3 = ((api.java.util.Iterator) o0).next();
                    i3 = (o3 instanceof api.java.lang.String ? 1 : 0);
                    if (i3 != 0) { block = 52; continue; }
                case 54:
                    i1 = 0;
                    o1 = null;
                case 55:
                    if (i1 == 0) { block = 57; continue; }
                case 56:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                case 57:
                    if (o2 != null) { block = 59; continue; }
                case 58:
                    block = 61; continue;
                case 59:
                    arg2 = o2;
                    block = 61; continue;
                case 60:
                    arg2 = o0;
                case 61:
                    return arg2;
            }
        }
    }

    /** o(Le4/c;Ljava/util/Set;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.P.a) self).a;
                    arg1 = ((api.e4.c) arg1).getValue();
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    block = 3; continue;
                case 2:
                    arg2 = ((api.P.a) self).a;
                    arg1 = ((api.e4.c) arg1).getValue();
                    ((api.java.util.HashMap) arg2).remove(arg1);
                case 3:
                    return;
            }
        }
    }

    /** p(Le4/c;Lx5/e$a;)Lx5/e; */
    public static Object p(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.o4.b$a.a(self, arg1, arg2);
        return arg1;
    }

    /** q(Le4/c;Lx5/e$a;)Le4/a; */
    public static Object q(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.o4.b$a.c(self, arg1, arg2);
        return arg1;
    }

    /** r(Le4/c;Lx5/e;Lkotlin/jvm/functions/Function1;)Lx5/e; */
    public static Object r(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "converter";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.P.a) self).h(arg1, o0);
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.x5.e.class);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = arg1;
                case 4:
                    return arg2;
            }
        }
    }

    /** s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object s(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.P.a) self).a;
                    o1 = ((api.e4.c) arg1).getValue();
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    i1 = (o0 instanceof api.java.lang.Boolean ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 61; continue; }
                case 4:
                    arg1 = ((api.e4.c) arg1).getValue();
                    o0 = ((api.P.a) self).a;
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    block = 58; continue;
                case 6:
                    api.kotlin.jvm.internal.p.d(arg1);
                    i0 = (arg1 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o1 = o2;
                    block = 9; continue;
                case 8:
                    o1 = arg1;
                case 9:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    o2 = o1;
                    block = 58; continue;
                case 11:
                    o1 = api.java.lang.Boolean.class;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    o3 = api.java.lang.String.class;
                    o3 = api.kotlin.jvm.internal.H.b(o3);
                    i3 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i3 == 0) { block = 15; continue; }
                case 12:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                case 14:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 15:
                    o3 = api.java.lang.Integer.TYPE;
                    o3 = api.kotlin.jvm.internal.H.b(o3);
                    i3 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i3 == 0) { block = 20; continue; }
                case 16:
                    i0 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 18:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 19:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = api.N8.o.m(arg1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 20:
                    o3 = api.java.lang.Long.TYPE;
                    o3 = api.kotlin.jvm.internal.H.b(o3);
                    i3 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i3 == 0) { block = 25; continue; }
                case 21:
                    i0 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    l0 = ((api.java.lang.Number) arg1).longValue();
                    arg1 = api.java.lang.Long.valueOf(l0);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 23:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 24:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = api.N8.o.o(arg1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 25:
                    o3 = api.java.lang.Float.TYPE;
                    o3 = api.kotlin.jvm.internal.H.b(o3);
                    i3 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i3 == 0) { block = 30; continue; }
                case 26:
                    i0 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 28:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 29:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = api.N8.o.k(arg1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 30:
                    o3 = api.java.lang.Double.TYPE;
                    o3 = api.kotlin.jvm.internal.H.b(o3);
                    i3 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i3 == 0) { block = 35; continue; }
                case 31:
                    i0 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 33; continue; }
                case 32:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) arg1).doubleValue());
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 33:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 34:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = api.N8.o.j(arg1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 35:
                    o3 = api.java.lang.Boolean.TYPE;
                    o3 = api.kotlin.jvm.internal.H.b(o3);
                    i3 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i3 == 0) { block = 43; continue; }
                case 36:
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 38:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 39:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    o0 = api.java.util.Locale.ROOT;
                    arg1 = ((api.java.lang.String) arg1).toLowerCase(o0);
                    o0 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "true";
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 41; continue; }
                case 40:
                    o2 = api.java.lang.Boolean.TRUE;
                    block = 58; continue;
                case 41:
                    o0 = "false";
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 58; continue; }
                case 42:
                    o2 = api.java.lang.Boolean.FALSE;
                    block = 58; continue;
                case 43:
                    o0 = api.java.util.Set.class;
                    o0 = api.kotlin.jvm.internal.H.b(o0);
                    i0 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i0 == 0) { block = 58; continue; }
                case 44:
                    i0 = (arg1 instanceof api.java.util.Set ? 1 : 0);
                    if (i0 == 0) { block = 46; continue; }
                case 45:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Set.class);
                    block = 49; continue;
                case 46:
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 48; continue; }
                case 47:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
                    arg1 = api.f7.q.d1(arg1);
                    block = 49; continue;
                case 48:
                    arg1 = o2;
                case 49:
                    if (arg1 == null) { block = 58; continue; }
                case 50:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    i1 = 1;
                    if (i0 == 0) { block = 52; continue; }
                case 51:
                    block = 56; continue;
                case 52:
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                case 53:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 56; continue; }
                case 54:
                    o3 = ((api.java.util.Iterator) o0).next();
                    i3 = (o3 instanceof api.java.lang.String ? 1 : 0);
                    if (i3 != 0) { block = 53; continue; }
                case 55:
                    i1 = 0;
                    o1 = null;
                case 56:
                    if (i1 == 0) { block = 58; continue; }
                case 57:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                case 58:
                    if (o2 != null) { block = 60; continue; }
                case 59:
                    block = 62; continue;
                case 60:
                    arg2 = o2;
                    block = 62; continue;
                case 61:
                    arg2 = o0;
                case 62:
                    return arg2;
            }
        }
    }

    /** t(Le4/c;Ljava/lang/Integer;)V */
    public static void t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.P.a) self).a;
                    arg1 = ((api.e4.c) arg1).getValue();
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    block = 3; continue;
                case 2:
                    arg2 = ((api.P.a) self).a;
                    arg1 = ((api.e4.c) arg1).getValue();
                    ((api.java.util.HashMap) arg2).remove(arg1);
                case 3:
                    return;
            }
        }
    }
}
