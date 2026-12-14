package lowered.com.squareup.wire;

/** com.squareup.wire.l */
public final class l {
    /** Lcom/squareup/wire/k; */
    public Object a;

    /** <init>(Lcom/squareup/wire/q;Lcom/squareup/wire/q;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0;
        o0 = "keyAdapter";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "valueAdapter";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o2 = api.com.squareup.wire.d.LENGTH_DELIMITED;
        o0 = api.java.util.Map.class;
        o3 = api.kotlin.jvm.internal.G.b(o0);
        o5 = ((api.com.squareup.wire.q) arg2).getSyntax();
        o6 = api.n6.L.h();
        i4 = 0;
        o4 = null;
        o1 = self;
        ((api.com.squareup.wire.q) o1).$init(o2, o3, o4, o5, o6);
        o0 = api.com.squareup.wire.k.$allocate();
        ((api.com.squareup.wire.k) o0).$init(arg1, arg2);
        ((api.com.squareup.wire.l) self).a = o0;
        return;
    }

    /** a(Lcom/squareup/wire/t;)Ljava/util/Map; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i4 = 0, i5 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reader";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.com.squareup.wire.l) self).a;
                    o0 = ((api.com.squareup.wire.k) o0).e();
                    o0 = ((api.com.squareup.wire.q) o0).getIdentity();
                    o1 = ((api.com.squareup.wire.l) self).a;
                    o1 = ((api.com.squareup.wire.k) o1).f();
                    o1 = ((api.com.squareup.wire.q) o1).getIdentity();
                    l2 = ((api.com.squareup.wire.t) arg1).e();
                case 1:
                    i4 = ((api.com.squareup.wire.t) arg1).j();
                    i5 = -1;
                    if (i4 == i5) { block = 7; continue; }
                case 2:
                    i5 = 1;
                    if (i4 == i5) { block = 6; continue; }
                case 3:
                    i5 = 2;
                    if (i4 == i5) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    o1 = ((api.com.squareup.wire.l) self).a;
                    o1 = ((api.com.squareup.wire.k) o1).f();
                    o1 = ((api.com.squareup.wire.q) o1).decode(arg1);
                    block = 1; continue;
                case 6:
                    o0 = ((api.com.squareup.wire.l) self).a;
                    o0 = ((api.com.squareup.wire.k) o0).e();
                    o0 = ((api.com.squareup.wire.q) o0).decode(arg1);
                    block = 1; continue;
                case 7:
                    ((api.com.squareup.wire.t) arg1).f(l2);
                    if (o0 == null) { block = 11; continue; }
                case 8:
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    arg1 = api.m6.t.a(o0, o1);
                    arg1 = api.n6.L.e(arg1);
                    return arg1;
                case 10:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Map entry with null value";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 11:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Map entry with null key";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Lcom/squareup/wire/u;Ljava/util/Map;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "writer";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "value";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        arg2 = "Repeated values can only be encoded with a tag.";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
        throw (Throwable) arg1;
    }

    /** c(Lcom/squareup/wire/w;Ljava/util/Map;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "writer";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "value";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        arg2 = "Repeated values can only be encoded with a tag.";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
        throw (Throwable) arg1;
    }

    /** d(Lcom/squareup/wire/u;ILjava/util/Map;)V */
    public static void d(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg3 = ((api.java.util.Map) arg3).entrySet();
                    arg3 = ((api.java.util.Set) arg3).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.com.squareup.wire.l) self).a;
                    ((api.com.squareup.wire.q) o1).encodeWithTag(arg1, arg2, o0);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** decode(Lcom/squareup/wire/t;)Ljava/lang/Object; */
    public static Object decode(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.squareup.wire.l) self).a(arg1);
        return arg1;
    }

    /** e(Lcom/squareup/wire/w;ILjava/util/Map;)V */
    public static void e(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg3 = ((api.java.util.Map) arg3).entrySet();
                    i0 = 0;
                    o0 = null;
                    o1 = new api.java.util.Map$Entry[i0];
                    arg3 = ((api.java.util.Collection) arg3).toArray(o1);
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.Map$Entry[].class);
                    api.n6.i.f0(arg3);
                    i1 = java.lang.reflect.Array.getLength(arg3);
                case 3:
                    if (i0 >= i1) { block = 5; continue; }
                case 4:
                    o2 = ((Object[]) arg3)[i0];
                    o3 = ((api.com.squareup.wire.l) self).a;
                    ((api.com.squareup.wire.q) o3).encodeWithTag$2(arg1, arg2, o2);
                    i0 = i0 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V */
    public static void encode(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.util.Map.class);
        ((api.com.squareup.wire.l) self).b(arg1, arg2);
        return;
    }

    /** encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V */
    public static void encode$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.util.Map.class);
        ((api.com.squareup.wire.l) self).c(arg1, arg2);
        return;
    }

    /** encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V */
    public static void encodeWithTag(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        arg3 = bridge.Runtime.cast(arg3, api.java.util.Map.class);
        ((api.com.squareup.wire.l) self).d(arg1, arg2, arg3);
        return;
    }

    /** encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V */
    public static void encodeWithTag$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        arg3 = bridge.Runtime.cast(arg3, api.java.util.Map.class);
        ((api.com.squareup.wire.l) self).e(arg1, arg2, arg3);
        return;
    }

    /** encodedSize(Ljava/lang/Object;)I */
    public static int encodedSize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
        iA1 = ((api.com.squareup.wire.l) self).f(arg1);
        return iA1;
    }

    /** encodedSizeWithTag(ILjava/lang/Object;)I */
    public static int encodedSizeWithTag(Object self, int arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.util.Map.class);
        arg1 = ((api.com.squareup.wire.l) self).g(arg1, arg2);
        return arg1;
    }

    /** f(Ljava/util/Map;)I */
    public static int f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Repeated values can only be sized with a tag.";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** g(ILjava/util/Map;)I */
    public static int g(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg2 = ((api.java.util.Map) arg2).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.com.squareup.wire.l) self).a;
                    i1 = ((api.com.squareup.wire.q) o2).encodedSizeWithTag(arg1, o1);
                    i0 = i0 + i1;
                    block = 3; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** h(Ljava/util/Map;)Ljava/util/Map; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = api.n6.L.h();
        return arg1;
    }

    /** redact(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object redact(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
        arg1 = ((api.com.squareup.wire.l) self).h(arg1);
        return arg1;
    }
}
