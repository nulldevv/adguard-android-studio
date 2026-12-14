package lowered.com.squareup.wire;

/** com.squareup.wire.h */
public final class h {
    /** Ljava/lang/Class; */
    public Object d;
    /** Ljava/util/Map; */
    public Object e;
    /** Ljava/util/Map; */
    public Object f;
    /** Ljava/util/Map; */
    public Object g;

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "messageType";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.com.squareup.wire.m$a) self).$init();
        ((api.com.squareup.wire.h) self).d = arg1;
        arg1 = ((api.java.lang.Class) arg1).getDeclaredFields();
        iA1 = java.lang.reflect.Array.getLength(arg1);
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init(iA1);
        ((api.com.squareup.wire.h) self).e = o0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init(iA1);
        ((api.com.squareup.wire.h) self).f = o0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init(iA1);
        ((api.com.squareup.wire.h) self).g = o0;
        return;
    }

    /** b()Lcom/squareup/wire/m; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.squareup.wire.h) self).d;
                    o0 = ((api.com.squareup.wire.h) self).g(o0);
                    o1 = api.n6.h.$allocate();
                    ((api.n6.h) o1).$init();
                    o2 = ((api.java.util.List) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.com.squareup.wire.h$a.class);
                    ((api.n6.h) o1).add(o3);
                    block = 1; continue;
                case 3:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i4 = api.n6.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    o4 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.com.squareup.wire.h$a.class);
                    o5 = ((api.com.squareup.wire.h$a) o5).a();
                    ((api.java.util.Collection) o2).add(o5);
                    block = 4; continue;
                case 6:
                    i4 = 0;
                    o4 = null;
                    o5 = new api.java.lang.Class[i4];
                    o2 = ((api.java.util.Collection) o2).toArray(o5);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Class[].class);
                    o5 = ((api.com.squareup.wire.h) self).d;
                    o6 = api.kotlin.jvm.internal.J.$allocate();
                    i7 = 2;
                    ((api.kotlin.jvm.internal.J) o6).$init(i7);
                    ((api.kotlin.jvm.internal.J) o6).b(o2);
                    o7 = api.h8.e.class;
                    ((api.kotlin.jvm.internal.J) o6).a(o7);
                    i7 = ((api.kotlin.jvm.internal.J) o6).c();
                    o7 = new api.java.lang.Class[i7];
                    o6 = ((api.kotlin.jvm.internal.J) o6).d(o7);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Class[].class);
                    o5 = ((api.java.lang.Class) o5).getDeclaredConstructor(o6);
                    o6 = api.H6.h.$allocate();
                    i2 = java.lang.reflect.Array.getLength(o2);
                    ((api.H6.h) o6).$init(i4, i2);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = api.n6.q.x(o6, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o3 = ((api.java.lang.Iterable) o6).iterator();
                case 7:
                    i6 = ((api.java.util.Iterator) o3).hasNext();
                    if (i6 == 0) { block = 12; continue; }
                case 8:
                    o6 = o3;
                    o6 = bridge.Runtime.cast(o6, api.n6.I.class);
                    i6 = ((api.n6.I) o6).nextInt();
                    i7 = ((api.java.util.List) o0).size();
                    if (i6 != i7) { block = 10; continue; }
                case 9:
                    o6 = ((api.com.squareup.wire.m$a) self).c();
                    block = 11; continue;
                case 10:
                    o6 = ((api.n6.h) o1).removeFirst();
                    o6 = bridge.Runtime.cast(o6, api.com.squareup.wire.h$a.class);
                    o6 = ((api.com.squareup.wire.h$a) o6).b();
                    o6 = ((api.com.squareup.wire.h) self).h(o6);
                case 11:
                    ((api.java.util.Collection) o2).add(o6);
                    block = 7; continue;
                case 12:
                    o0 = new api.java.lang.Object[i4];
                    o0 = ((api.java.util.Collection) o2).toArray(o0);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.java.util.Arrays.copyOf$2(o0, i1);
                    o0 = ((api.java.lang.reflect.Constructor) o5).newInstance(o0);
                    o1 = "null cannot be cast to non-null type M of com.squareup.wire.KotlinConstructorBuilder";
                    api.kotlin.jvm.internal.p.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.com.squareup.wire.m.class);
                    return o0;
            }
        }
    }

    /** f(Lcom/squareup/wire/A;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.squareup.wire.h) self).e;
                    o0 = ((api.java.util.Map) o0).values();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.m6.n.class);
                    o2 = ((api.m6.n) o2).c();
                    o2 = bridge.Runtime.cast(o2, api.com.squareup.wire.A.class);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.com.squareup.wire.A.class);
                    o4 = ((api.com.squareup.wire.A) o3).oneofName();
                    o5 = ((api.com.squareup.wire.A) arg1).oneofName();
                    i4 = api.kotlin.jvm.internal.p.a(o4, o5);
                    if (i4 == 0) { block = 4; continue; }
                case 6:
                    i3 = ((api.com.squareup.wire.A) o3).tag();
                    i4 = ((api.com.squareup.wire.A) arg1).tag();
                    if (i3 == i4) { block = 4; continue; }
                case 7:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 4; continue;
                case 8:
                    arg1 = ((api.java.lang.Iterable) o0).iterator();
                case 9:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.com.squareup.wire.A.class);
                    o1 = ((api.com.squareup.wire.h) self).e;
                    i0 = ((api.com.squareup.wire.A) o0).tag();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.Map) o1).remove(o0);
                    block = 9; continue;
                case 11:
                    return;
            }
        }
    }

    /** g(Ljava/lang/Class;)Ljava/util/List; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Class) arg1).getDeclaredFields();
                    o0 = "getDeclaredFields(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 13; continue; }
                case 2:
                    o4 = ((Object[]) arg1)[i3];
                    o5 = ((api.java.lang.reflect.Field) o4).getDeclaredAnnotations();
                    o6 = "getDeclaredAnnotations(...)";
                    api.kotlin.jvm.internal.p.e(o5, o6);
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    i7 = java.lang.reflect.Array.getLength(o5);
                    i8 = i2;
                case 3:
                    if (i8 >= i7) { block = 7; continue; }
                case 4:
                    o9 = ((Object[]) o5)[i8];
                    i10 = (o9 instanceof api.com.squareup.wire.A ? 1 : 0);
                    if (i10 == 0) { block = 6; continue; }
                case 5:
                    ((api.java.util.Collection) o6).add(o9);
                case 6:
                    i8 = i8 + 1;
                    block = 3; continue;
                case 7:
                    o5 = api.n6.q.o0(o6);
                    o5 = bridge.Runtime.cast(o5, api.com.squareup.wire.A.class);
                    if (o5 == null) { block = 9; continue; }
                case 8:
                    o6 = api.com.squareup.wire.h$a.$allocate();
                    o4 = ((api.java.lang.reflect.Field) o4).getType();
                    o7 = "getType(...)";
                    api.kotlin.jvm.internal.p.e(o4, o7);
                    ((api.com.squareup.wire.h$a) o6).$init(o4, o5);
                    block = 10; continue;
                case 9:
                    i6 = 0;
                    o6 = null;
                case 10:
                    if (o6 == null) { block = 12; continue; }
                case 11:
                    ((api.java.util.Collection) o0).add(o6);
                case 12:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 13:
                    arg1 = api.com.squareup.wire.h$b.$allocate();
                    ((api.com.squareup.wire.h$b) arg1).$init();
                    arg1 = api.n6.q.S0(o0, arg1);
                    return arg1;
            }
        }
    }

    /** h(Lcom/squareup/wire/A;)Ljava/lang/Object; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "field";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = api.com.squareup.wire.i.a(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.squareup.wire.h) self).g;
                    iA1 = ((api.com.squareup.wire.A) arg1).tag();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.m6.n.class);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.m6.n) arg1).d();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    if (arg1 != null) { block = 15; continue; }
                case 3:
                    arg1 = api.n6.L.h();
                    block = 15; continue;
                case 4:
                    o0 = ((api.com.squareup.wire.A) arg1).label();
                    i0 = ((api.com.squareup.wire.A$a) o0).isRepeated();
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    o0 = ((api.com.squareup.wire.h) self).f;
                    iA1 = ((api.com.squareup.wire.A) arg1).tag();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.m6.n.class);
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.m6.n) arg1).d();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    if (arg1 != null) { block = 15; continue; }
                case 7:
                    arg1 = api.n6.q.m();
                    block = 15; continue;
                case 8:
                    o0 = ((api.com.squareup.wire.h) self).e;
                    i1 = ((api.com.squareup.wire.A) arg1).tag();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.m6.n.class);
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = ((api.m6.n) o0).d();
                    block = 11; continue;
                case 10:
                    i0 = 0;
                    o0 = null;
                case 11:
                    if (o0 != null) { block = 14; continue; }
                case 12:
                    o1 = ((api.com.squareup.wire.A) arg1).label();
                    o2 = api.com.squareup.wire.A$a.OMIT_IDENTITY;
                    if (o1 != o2) { block = 14; continue; }
                case 13:
                    o0 = api.com.squareup.wire.q.Companion;
                    arg1 = ((api.com.squareup.wire.A) arg1).adapter();
                    arg1 = ((api.com.squareup.wire.q$a) o0).c(arg1);
                    arg1 = ((api.com.squareup.wire.q) arg1).getIdentity();
                    block = 15; continue;
                case 14:
                    arg1 = o0;
                case 15:
                    return arg1;
            }
        }
    }

    /** i(Lcom/squareup/wire/A;Ljava/lang/Object;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "field";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = api.com.squareup.wire.i.a(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.squareup.wire.h) self).g;
                    i1 = ((api.com.squareup.wire.A) arg1).tag();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o2 = "null cannot be cast to non-null type kotlin.collections.MutableMap<*, *>";
                    api.kotlin.jvm.internal.p.d(arg2, o2);
                    arg2 = api.kotlin.jvm.internal.L.d(arg2);
                    arg1 = api.m6.t.a(arg1, arg2);
                    ((api.java.util.Map) o0).put(o1, arg1);
                    block = 7; continue;
                case 2:
                    o0 = ((api.com.squareup.wire.A) arg1).label();
                    i0 = ((api.com.squareup.wire.A$a) o0).isRepeated();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.squareup.wire.h) self).f;
                    i1 = ((api.com.squareup.wire.A) arg1).tag();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o2 = "null cannot be cast to non-null type kotlin.collections.MutableList<*>";
                    api.kotlin.jvm.internal.p.d(arg2, o2);
                    arg2 = api.kotlin.jvm.internal.L.c(arg2);
                    arg1 = api.m6.t.a(arg1, arg2);
                    ((api.java.util.Map) o0).put(o1, arg1);
                    block = 7; continue;
                case 4:
                    o0 = ((api.com.squareup.wire.h) self).e;
                    i1 = ((api.com.squareup.wire.A) arg1).tag();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o2 = api.m6.t.a(arg1, arg2);
                    ((api.java.util.Map) o0).put(o1, o2);
                    if (arg2 == null) { block = 7; continue; }
                case 5:
                    arg2 = ((api.com.squareup.wire.A) arg1).label();
                    iA2 = ((api.com.squareup.wire.A$a) arg2).isOneOf();
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    ((api.com.squareup.wire.h) self).f(arg1);
                case 7:
                    return;
            }
        }
    }
}
