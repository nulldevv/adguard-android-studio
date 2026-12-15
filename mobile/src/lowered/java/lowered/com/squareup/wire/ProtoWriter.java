package lowered.com.squareup.wire;

/** ProtoWriter.kt (com.squareup.wire.u) */
public final class ProtoWriter {
    /** Lcom/squareup/wire/u$a; */
    public static Object b;
    /** LZ8/c; */
    public Object sink;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.squareup.wire.ProtoWriter$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.squareup.wire.ProtoWriter$a) o0).$init(o1);
        api.com.squareup.wire.ProtoWriter.b = o0;
        return;
    }

    /** <init>(LZ8/c;)V */
    public static void initialize(Object self, Object sink) throws Throwable {
        Object o0 = null;
        o0 = "sink";
        api.kotlin.jvm.internal.Intrinsics.g(sink, o0);
        ((api.java.lang.Object) self).$init();
        ((api.com.squareup.wire.ProtoWriter) self).sink = sink;
        return;
    }

    /** a(LZ8/e;)V */
    public static void a(Object self, Object value) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        o0 = ((api.com.squareup.wire.ProtoWriter) self).sink;
        ((api.Z8.BufferedSink) o0).K0(value);
        return;
    }

    /** b(I)V */
    public static void b(Object self, int value) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.ProtoWriter) self).sink;
        ((api.Z8.BufferedSink) o0).H(value);
        return;
    }

    /** c(J)V */
    public static void c(Object self, long value) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.ProtoWriter) self).sink;
        ((api.Z8.BufferedSink) o0).C(value);
        return;
    }

    /** d(I)V */
    public static void d(Object self, int value) throws Throwable {
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (value < 0) { block = 2; continue; }
                case 1:
                    ((api.com.squareup.wire.ProtoWriter) self).g(value);
                    block = 3; continue;
                case 2:
                    l0 = (long) value;
                    ((api.com.squareup.wire.ProtoWriter) self).h(l0);
                case 3:
                    return;
            }
        }
    }

    /** e(Ljava/lang/String;)V */
    public static void e(Object self, Object value) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        o0 = ((api.com.squareup.wire.ProtoWriter) self).sink;
        ((api.Z8.BufferedSink) o0).b0(value);
        return;
    }

    /** f(ILcom/squareup/wire/d;)V */
    public static void f(Object self, int fieldNumber, Object fieldEncoding) throws Throwable {
        Object o0 = null;
        o0 = "fieldEncoding";
        api.kotlin.jvm.internal.Intrinsics.g(fieldEncoding, o0);
        o0 = api.com.squareup.wire.ProtoWriter.b;
        fieldNumber = ((api.com.squareup.wire.ProtoWriter$a) o0).f(fieldNumber, fieldEncoding);
        ((api.com.squareup.wire.ProtoWriter) self).g(fieldNumber);
        return;
    }

    /** g(I)V */
    public static void g(Object self, int value) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = value & -128;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.squareup.wire.ProtoWriter) self).sink;
                    i1 = value & 127;
                    i1 = i1 | 128;
                    ((api.Z8.BufferedSink) o0).J(i1);
                    value = value >>> 7;
                    block = 0; continue;
                case 2:
                    o0 = ((api.com.squareup.wire.ProtoWriter) self).sink;
                    ((api.Z8.BufferedSink) o0).J(value);
                    return;
            }
        }
    }

    /** h(J)V */
    public static void h(Object self, long value) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = -128L;
                    l0 = l0 & value;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.squareup.wire.ProtoWriter) self).sink;
                    i1 = (int) value;
                    i1 = i1 & 127;
                    i1 = i1 | 128;
                    ((api.Z8.BufferedSink) o0).J(i1);
                    i0 = 7;
                    value = value >>> i0;
                    block = 0; continue;
                case 2:
                    o0 = ((api.com.squareup.wire.ProtoWriter) self).sink;
                    iA1 = (int) value;
                    ((api.Z8.BufferedSink) o0).J(iA1);
                    return;
            }
        }
    }
}
