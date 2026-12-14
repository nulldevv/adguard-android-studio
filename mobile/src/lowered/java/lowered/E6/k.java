package lowered.E6;

/** E6.k */
public final class k {
    /** LE6/k$a; */
    public static Object g;
    /** LE6/g; */
    public Object a;
    /** Lkotlin/reflect/KClass; */
    public Object b;
    /** Ljava/util/Map; */
    public Object c;
    /** [LE6/b; */
    public Object[] d;
    /** Ljava/util/List; */
    public Object e;
    /** Ljava/util/List; */
    public Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.E6.k$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E6.k$a) o0).$init(o1);
        api.E6.k.g = o0;
        return;
    }

    /** <init>(LE6/g;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "binding";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.com.squareup.wire.d.LENGTH_DELIMITED;
                    o1 = ((api.E6.g) arg1).g();
                    o2 = ((api.E6.g) arg1).i();
                    o3 = ((api.E6.g) arg1).c();
                    ((api.com.squareup.wire.q) self).$init(o0, o1, o2, o3);
                    ((api.E6.k) self).a = arg1;
                    o0 = ((api.E6.g) arg1).g();
                    ((api.E6.k) self).b = o0;
                    arg1 = ((api.E6.g) arg1).b();
                    ((api.E6.k) self).c = arg1;
                    arg1 = ((api.java.util.Map) arg1).values();
                    i0 = 0;
                    o0 = null;
                    o1 = new api.E6.b[i0];
                    arg1 = ((api.java.util.Collection) arg1).toArray(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.E6.b[].class);
                    ((api.E6.k) self).d = arg1;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = i0;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) arg1)[i3];
                    o4 = ((api.E6.k) self).a(o4);
                    ((api.java.util.Collection) o1).add(o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    ((api.E6.k) self).e = o1;
                    arg1 = ((api.E6.k) self).d;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = i0;
                case 4:
                    if (i3 >= i2) { block = 6; continue; }
                case 5:
                    o4 = ((Object[]) arg1)[i3];
                    o4 = ((api.E6.k) self).a(o4);
                    ((api.java.util.Collection) o1).add(o4);
                    i3 = i3 + 1;
                    block = 4; continue;
                case 6:
                    arg1 = ((api.E6.k) self).d;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    i4 = i0;
                case 7:
                    if (i4 >= i3) { block = 17; continue; }
                case 8:
                    o5 = ((Object[]) arg1)[i4];
                    o6 = ((api.E6.k) self).a(o5);
                    o7 = ((api.E6.b) o5).c();
                    i6 = api.kotlin.jvm.internal.p.b(o6, o7);
                    if (i6 != 0) { block = 10; continue; }
                case 9:
                    o5 = ((api.E6.b) o5).c();
                    block = 16; continue;
                case 10:
                    o6 = ((api.E6.k) self).a(o5);
                    o7 = ((api.E6.b) o5).g();
                    i6 = api.kotlin.jvm.internal.p.b(o6, o7);
                    if (i6 != 0) { block = 12; continue; }
                case 11:
                    o5 = ((api.E6.b) o5).g();
                    block = 16; continue;
                case 12:
                    o6 = ((api.E6.b) o5).c();
                    i7 = 2;
                    i8 = 0;
                    o8 = null;
                    o6 = api.E6.m.b(o6, i0, i7, o8);
                    o5 = ((api.E6.k) self).a(o5);
                    i5 = api.kotlin.jvm.internal.p.b(o5, o6);
                    if (i5 != 0) { block = 15; continue; }
                case 13:
                    i5 = ((api.java.util.List) o1).contains(o6);
                    if (i5 != 0) { block = 15; continue; }
                case 14:
                    o5 = o6;
                    block = 16; continue;
                case 15:
                    o5 = o8;
                case 16:
                    ((api.java.util.Collection) o2).add(o5);
                    i4 = i4 + 1;
                    block = 7; continue;
                case 17:
                    ((api.E6.k) self).f = o2;
                    return;
            }
        }
    }

    /** a(LE6/b;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.E6.b) arg1).k();
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.E6.b) arg1).c();
                    block = 3; continue;
                case 2:
                    arg1 = ((api.E6.b) arg1).k();
                case 3:
                    return arg1;
            }
        }
    }

    /** b()Ljava/lang/Object; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E6.k) self).a;
        o0 = ((api.E6.g) o0).f();
        return o0;
    }

    /** decode(Lcom/squareup/wire/t;)Ljava/lang/Object; */
    public static Object decode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        long l1 = 0L, l7 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reader";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.E6.k) self).b();
                    l1 = ((api.com.squareup.wire.t) arg1).e();
                case 1:
                    i3 = ((api.com.squareup.wire.t) arg1).j();
                    i4 = -1;
                    if (i3 == i4) { block = 11; continue; }
                case 2:
                    o4 = ((api.E6.k) self).c;
                    o5 = api.java.lang.Integer.valueOf(i3);
                    o4 = ((api.java.util.Map) o4).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.E6.b.class);
                    if (o4 == null) { block = 8; continue; }
                case 3:
                    try {
                        i5 = ((api.E6.b) o4).l();
                        if (i5 == 0) { block = 6; continue; }
                    } catch (caught.api.com.squareup.wire.q$b error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o5 = ((api.E6.b) o4).b();
                        block = 7; continue;
                    } catch (caught.api.com.squareup.wire.q$b error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o4 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.com.squareup.wire.q$b error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o5 = ((api.E6.b) o4).i();
                    } catch (caught.api.com.squareup.wire.q$b error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o5 = ((api.com.squareup.wire.q) o5).decode(arg1);
                        api.kotlin.jvm.internal.p.d(o5);
                        ((api.E6.b) o4).o(o0, o5);
                        block = 1; continue;
                    } catch (caught.api.com.squareup.wire.q$b error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o4 = ((api.com.squareup.wire.t) arg1).k();
                        api.kotlin.jvm.internal.p.d(o4);
                        o5 = ((api.com.squareup.wire.d) o4).rawProtoAdapter();
                        o5 = ((api.com.squareup.wire.q) o5).decode(arg1);
                        o6 = ((api.E6.k) self).a;
                        ((api.E6.g) o6).k(o0, i3, o4, o5);
                    } catch (caught.api.com.squareup.wire.q$b error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    block = 1; continue;
                case 10:
                    o5 = ((api.E6.k) self).a;
                    o6 = api.com.squareup.wire.d.VARINT;
                    i4 = ((api.com.squareup.wire.q$b) o4).e;
                    l7 = (long) i4;
                    o4 = api.java.lang.Long.valueOf(l7);
                    ((api.E6.g) o5).k(o0, i3, o6, o4);
                    block = 1; continue;
                case 11:
                    ((api.com.squareup.wire.t) arg1).f(l1);
                    arg1 = ((api.E6.k) self).a;
                    arg1 = ((api.E6.g) arg1).l(o0);
                    return arg1;
            }
        }
    }

    /** encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V */
    public static void encode(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.E6.k) self).c;
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E6.b.class);
                    o2 = ((api.E6.b) o1).a(arg2);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o3 = ((api.E6.b) o1).b();
                    i1 = ((api.E6.b) o1).j();
                    ((api.com.squareup.wire.q) o3).encodeWithTag(arg1, i1, o2);
                    block = 1; continue;
                case 5:
                    o0 = ((api.E6.k) self).a;
                    arg2 = ((api.E6.g) o0).h(arg2);
                    ((api.com.squareup.wire.u) arg1).a(arg2);
                    return;
            }
        }
    }

    /** encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V */
    public static void encode$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.E6.k) self).a;
                    o0 = ((api.E6.g) o0).h(arg2);
                    ((api.com.squareup.wire.w) arg1).g(o0);
                    o0 = ((api.E6.k) self).d;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i0 = i0 + -1;
                case 1:
                    i1 = -1;
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o1 = ((api.E6.k) self).d;
                    o1 = ((Object[]) o1)[i0];
                    o2 = ((api.E6.b) o1).a(arg2);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o3 = ((api.E6.b) o1).b();
                    i1 = ((api.E6.b) o1).j();
                    ((api.com.squareup.wire.q) o3).encodeWithTag$2(arg1, i1, o2);
                case 5:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** encodedSize(Ljava/lang/Object;)I */
    public static int encodedSize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.E6.k) self).a;
                    i0 = ((api.E6.g) o0).e(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o0 = ((api.E6.k) self).c;
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.E6.b.class);
                    o3 = ((api.E6.b) o2).a(arg1);
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    o4 = ((api.E6.b) o2).b();
                    i2 = ((api.E6.b) o2).j();
                    i2 = ((api.com.squareup.wire.q) o4).encodedSizeWithTag(i2, o3);
                    i1 = i1 + i2;
                    block = 3; continue;
                case 7:
                    o0 = ((api.E6.k) self).a;
                    o0 = ((api.E6.g) o0).h(arg1);
                    i0 = ((api.Z8.e) o0).u();
                    i1 = i1 + i0;
                    o0 = ((api.E6.k) self).a;
                    ((api.E6.g) o0).d(arg1, i1);
                    return i1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.E6.k ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.E6.k.class);
                    arg1 = ((api.E6.k) arg1).b;
                    o0 = ((api.E6.k) self).b;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.E6.k) self).b;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** redact(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object redact(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.E6.k) self).a;
                    arg1 = ((api.E6.g) arg1).f();
                    o0 = ((api.E6.k) self).c;
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 15; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E6.b.class);
                    i2 = ((api.E6.b) o1).h();
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    o2 = ((api.E6.b) o1).f();
                    o3 = api.com.squareup.wire.A$a.REQUIRED;
                    if (o2 == o3) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Field \'";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o1 = ((api.E6.b) o1).g();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "\' in ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.squareup.wire.q) self).getType();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = " is required and cannot be redacted.";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 6:
                    i2 = ((api.E6.b) o1).m();
                    i3 = ((api.E6.b) o1).h();
                    if (i3 != 0) { block = 13; continue; }
                case 7:
                    if (i2 == 0) { block = 10; continue; }
                case 8:
                    o3 = ((api.E6.b) o1).f();
                    i3 = ((api.com.squareup.wire.A$a) o3).isRepeated();
                    if (i3 != 0) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    if (i2 == 0) { block = 1; continue; }
                case 11:
                    o2 = ((api.E6.b) o1).f();
                    i2 = ((api.com.squareup.wire.A$a) o2).isRepeated();
                    if (i2 == 0) { block = 1; continue; }
                case 12:
                    o2 = ((api.E6.b) o1).d(arg1);
                    o3 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>";
                    api.kotlin.jvm.internal.p.e(o2, o3);
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o3 = ((api.E6.b) o1).i();
                    o4 = "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>";
                    api.kotlin.jvm.internal.p.e(o3, o4);
                    o2 = api.E6.d.a(o2, o3);
                    ((api.E6.b) o1).n(arg1, o2);
                    block = 1; continue;
                case 13:
                    o2 = ((api.E6.b) o1).d(arg1);
                    if (o2 == null) { block = 1; continue; }
                case 14:
                    o3 = ((api.E6.b) o1).b();
                    o2 = ((api.com.squareup.wire.q) o3).redact(o2);
                    ((api.E6.b) o1).n(arg1, o2);
                    block = 1; continue;
                case 15:
                    o0 = ((api.E6.k) self).a;
                    ((api.E6.g) o0).j(arg1);
                    o0 = ((api.E6.k) self).a;
                    arg1 = ((api.E6.g) o0).l(arg1);
                    return arg1;
            }
        }
    }

    /** toString(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object $toString(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.E6.k) self).b;
                    o1 = ((api.kotlin.reflect.KClass) o1).o();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 123;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o1 = ((api.E6.k) self).c;
                    o1 = ((api.java.util.Map) o1).values();
                    o1 = ((api.java.util.Collection) o1).iterator();
                    i2 = 1;
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.E6.b.class);
                    o4 = ((api.E6.b) o3).a(arg1);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 6:
                    o2 = ((api.E6.b) o3).g();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = 61;
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                    i2 = ((api.E6.b) o3).h();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o4 = "\u2588\u2588";
                case 8:
                    ((api.java.lang.StringBuilder) o0).append$2(o4);
                    i2 = 0;
                    o2 = null;
                    block = 1; continue;
                case 9:
                    iA1 = 125;
                    ((api.java.lang.StringBuilder) o0).append$3(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    return arg1;
            }
        }
    }
}
