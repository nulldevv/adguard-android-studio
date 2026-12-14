package lowered.com.squareup.wire;

/** com.squareup.wire.r$c */
public final class r$c {

    /** <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.protobuf.Duration";
        ((api.com.squareup.wire.q) self).$init(arg1, arg2, o0, arg3);
        return;
    }

    /** a(Lcom/squareup/wire/t;)Ljava/time/Duration; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reader";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    l0 = ((api.com.squareup.wire.t) arg1).e();
                    l2 = 0L;
                    i4 = 0;
                    o4 = null;
                case 1:
                    i5 = ((api.com.squareup.wire.t) arg1).j();
                    i6 = -1;
                    if (i5 == i6) { block = 7; continue; }
                case 2:
                    i6 = 1;
                    if (i5 == i6) { block = 6; continue; }
                case 3:
                    i6 = 2;
                    if (i5 == i6) { block = 5; continue; }
                case 4:
                    ((api.com.squareup.wire.t) arg1).p(i5);
                    block = 1; continue;
                case 5:
                    o4 = api.com.squareup.wire.q.INT32;
                    o4 = ((api.com.squareup.wire.q) o4).decode(arg1);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    i4 = ((api.java.lang.Number) o4).intValue();
                    block = 1; continue;
                case 6:
                    o2 = api.com.squareup.wire.q.INT64;
                    o2 = ((api.com.squareup.wire.q) o2).decode(arg1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    l2 = ((api.java.lang.Number) o2).longValue();
                    block = 1; continue;
                case 7:
                    ((api.com.squareup.wire.t) arg1).f(l0);
                    l0 = (long) i4;
                    arg1 = api.java.time.Duration.ofSeconds(l2, l0);
                    o0 = "ofSeconds(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    return arg1;
            }
        }
    }

    /** b(Lcom/squareup/wire/u;Ljava/time/Duration;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    l0 = ((api.com.squareup.wire.r$c) self).f(arg2);
                    l2 = 0L;
                    i2 = Long.compare(l0, l2);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = api.com.squareup.wire.q.INT64;
                    o0 = api.java.lang.Long.valueOf(l0);
                    i1 = 1;
                    ((api.com.squareup.wire.q) o2).encodeWithTag(arg1, i1, o0);
                case 2:
                    iA2 = ((api.com.squareup.wire.r$c) self).e(arg2);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.squareup.wire.q.INT32;
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    i1 = 2;
                    ((api.com.squareup.wire.q) o0).encodeWithTag(arg1, i1, arg2);
                case 4:
                    return;
            }
        }
    }

    /** c(Lcom/squareup/wire/w;Ljava/time/Duration;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = ((api.com.squareup.wire.r$c) self).e(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.com.squareup.wire.q.INT32;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i2 = 2;
                    ((api.com.squareup.wire.q) o1).encodeWithTag$2(arg1, i2, o0);
                case 2:
                    l0 = ((api.com.squareup.wire.r$c) self).f(arg2);
                    l2 = 0L;
                    iA2 = Long.compare(l0, l2);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg2 = api.com.squareup.wire.q.INT64;
                    o0 = api.java.lang.Long.valueOf(l0);
                    i1 = 1;
                    ((api.com.squareup.wire.q) arg2).encodeWithTag$2(arg1, i1, o0);
                case 4:
                    return;
            }
        }
    }

    /** d(Ljava/time/Duration;)I */
    public static int d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    l0 = ((api.com.squareup.wire.r$c) self).f(arg1);
                    l2 = 0L;
                    i2 = Long.compare(l0, l2);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = api.com.squareup.wire.q.INT64;
                    o0 = api.java.lang.Long.valueOf(l0);
                    i1 = 1;
                    i0 = ((api.com.squareup.wire.q) o2).encodedSizeWithTag(i1, o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    iA1 = ((api.com.squareup.wire.r$c) self).e(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    o1 = api.com.squareup.wire.q.INT32;
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    i2 = 2;
                    iA1 = ((api.com.squareup.wire.q) o1).encodedSizeWithTag(i2, arg1);
                    i0 = i0 + iA1;
                case 5:
                    return i0;
            }
        }
    }

    /** decode(Lcom/squareup/wire/t;)Ljava/lang/Object; */
    public static Object decode(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.squareup.wire.r$c) self).a(arg1);
        return arg1;
    }

    /** e(Ljava/time/Duration;)I */
    public static int e(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.java.time.Duration) arg1).getSeconds();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 >= 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.time.Duration) arg1).getNano();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    iA1 = ((api.java.time.Duration) arg1).getNano();
                    i0 = 0x3b9aca00;
                    iA1 = iA1 - i0;
                    block = 4; continue;
                case 3:
                    iA1 = ((api.java.time.Duration) arg1).getNano();
                case 4:
                    return iA1;
            }
        }
    }

    /** encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V */
    public static void encode(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.time.Duration.class);
        ((api.com.squareup.wire.r$c) self).b(arg1, arg2);
        return;
    }

    /** encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V */
    public static void encode$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.time.Duration.class);
        ((api.com.squareup.wire.r$c) self).c(arg1, arg2);
        return;
    }

    /** encodedSize(Ljava/lang/Object;)I */
    public static int encodedSize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.time.Duration.class);
        iA1 = ((api.com.squareup.wire.r$c) self).d(arg1);
        return iA1;
    }

    /** f(Ljava/time/Duration;)J */
    public static long f(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.java.time.Duration) arg1).getSeconds();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 >= 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.time.Duration) arg1).getNano();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    l0 = ((api.java.time.Duration) arg1).getSeconds();
                    l2 = 1L;
                    l0 = l0 + l2;
                    block = 4; continue;
                case 3:
                    l0 = ((api.java.time.Duration) arg1).getSeconds();
                case 4:
                    return l0;
            }
        }
    }

    /** g(Ljava/time/Duration;)Ljava/time/Duration; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return arg1;
    }

    /** redact(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object redact(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.time.Duration.class);
        arg1 = ((api.com.squareup.wire.r$c) self).g(arg1);
        return arg1;
    }
}
