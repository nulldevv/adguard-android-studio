package lowered.com.squareup.wire;

/** ProtoReader.kt (com.squareup.wire.t) */
public final class ProtoReader {
    /** Lcom/squareup/wire/t$a; */
    public static Object j;
    /** Lh8/d; */
    public Object source;
    public long pos;
    public long limit;
    public int recursionDepth;
    public int state;
    public int tag;
    public long pushedLimit;
    /** Lcom/squareup/wire/d; */
    public Object nextFieldEncoding;
    /** Ljava/util/List; */
    public Object bufferStack;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.squareup.wire.ProtoReader$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.squareup.wire.ProtoReader$a) o0).$init(o1);
        api.com.squareup.wire.ProtoReader.j = o0;
        return;
    }

    /** <init>(Lh8/d;)V */
    public static void initialize(Object self, Object source) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        long l0 = 0L;
        o0 = "source";
        api.kotlin.jvm.internal.Intrinsics.f(source, o0);
        ((api.java.lang.Object) self).$init();
        ((api.com.squareup.wire.ProtoReader) self).source = source;
        l0 = 9223372036854775807L;
        ((api.com.squareup.wire.ProtoReader) self).limit = l0;
        iA1 = 2;
        ((api.com.squareup.wire.ProtoReader) self).state = iA1;
        iA1 = -1;
        ((api.com.squareup.wire.ProtoReader) self).tag = iA1;
        l0 = -1L;
        ((api.com.squareup.wire.ProtoReader) self).pushedLimit = l0;
        source = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) source).$init();
        ((api.com.squareup.wire.ProtoReader) self).bufferStack = source;
        return;
    }

    /** a(ILcom/squareup/wire/d;Ljava/lang/Object;)V */
    public static void a(Object self, int tag, Object fieldEncoding, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = "fieldEncoding";
        api.kotlin.jvm.internal.Intrinsics.f(fieldEncoding, o0);
        o0 = api.com.squareup.wire.ProtoWriter.$allocate();
        o1 = ((api.com.squareup.wire.ProtoReader) self).bufferStack;
        i2 = ((api.com.squareup.wire.ProtoReader) self).recursionDepth;
        i2 = i2 + -1;
        o1 = ((api.java.util.List) o1).get(i2);
        o1 = bridge.Runtime.cast(o1, api.h8.BufferedSink.class);
        ((api.com.squareup.wire.ProtoWriter) o0).$init(o1);
        fieldEncoding = ((api.com.squareup.wire.FieldEncoding) fieldEncoding).rawProtoAdapter();
        o1 = "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>";
        api.kotlin.jvm.internal.Intrinsics.d(fieldEncoding, o1);
        ((api.com.squareup.wire.q) fieldEncoding).encodeWithTag(o0, tag, value);
        return;
    }

    /** b(I)V */
    public static void b(Object self, int fieldEncoding) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.squareup.wire.ProtoReader) self).state;
                    i1 = 6;
                    if (i0 != fieldEncoding) { block = 2; continue; }
                case 1:
                    ((api.com.squareup.wire.ProtoReader) self).state = i1;
                    block = 6; continue;
                case 2:
                    l2 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    l4 = ((api.com.squareup.wire.ProtoReader) self).limit;
                    fieldEncoding = Long.compare(l2, l4);
                    if (fieldEncoding > 0) { block = 7; continue; }
                case 3:
                    fieldEncoding = Long.compare(l2, l4);
                    if (fieldEncoding != 0) { block = 5; continue; }
                case 4:
                    l2 = ((api.com.squareup.wire.ProtoReader) self).pushedLimit;
                    ((api.com.squareup.wire.ProtoReader) self).limit = l2;
                    l2 = -1L;
                    ((api.com.squareup.wire.ProtoReader) self).pushedLimit = l2;
                    ((api.com.squareup.wire.ProtoReader) self).state = i1;
                    block = 6; continue;
                case 5:
                    fieldEncoding = 7;
                    ((api.com.squareup.wire.ProtoReader) self).state = fieldEncoding;
                case 6:
                    return;
                case 7:
                    oA1 = api.java.io.IOException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Expected to end at ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    l1 = ((api.com.squareup.wire.ProtoReader) self).limit;
                    ((api.java.lang.StringBuilder) o0).append(l1);
                    o1 = " but was ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    l1 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    ((api.java.lang.StringBuilder) o0).append(l1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.IOException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** c()J */
    public static long c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.squareup.wire.ProtoReader) self).state;
                    i1 = 2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    l0 = ((api.com.squareup.wire.ProtoReader) self).limit;
                    l2 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    l0 = l0 - l2;
                    o2 = ((api.com.squareup.wire.ProtoReader) self).source;
                    ((api.h8.BufferedSource) o2).E0(l0);
                    i2 = 6;
                    ((api.com.squareup.wire.ProtoReader) self).state = i2;
                    l2 = ((api.com.squareup.wire.ProtoReader) self).limit;
                    ((api.com.squareup.wire.ProtoReader) self).pos = l2;
                    l2 = ((api.com.squareup.wire.ProtoReader) self).pushedLimit;
                    ((api.com.squareup.wire.ProtoReader) self).limit = l2;
                    l2 = -1L;
                    ((api.com.squareup.wire.ProtoReader) self).pushedLimit = l2;
                    return l0;
                case 2:
                    o0 = api.java.net.ProtocolException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected LENGTH_DELIMITED but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.com.squareup.wire.ProtoReader) self).state;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.net.ProtocolException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.squareup.wire.ProtoReader) self).state;
                    i1 = 1;
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    if (i0 == i1) { block = 9; continue; }
                case 2:
                    i2 = 2;
                    if (i0 == i2) { block = 6; continue; }
                case 3:
                    i2 = 5;
                    if (i0 != i2) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    o0 = api.java.net.ProtocolException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "unexpected state: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.com.squareup.wire.ProtoReader) self).state;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.net.ProtocolException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    l2 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    l4 = ((api.com.squareup.wire.ProtoReader) self).limit;
                    i0 = Long.compare(l2, l4);
                    if (i0 >= 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    l0 = ((api.com.squareup.wire.ProtoReader) self).pushedLimit;
                    ((api.com.squareup.wire.ProtoReader) self).limit = l0;
                    l0 = -1L;
                    ((api.com.squareup.wire.ProtoReader) self).pushedLimit = l0;
                    i0 = 6;
                    ((api.com.squareup.wire.ProtoReader) self).state = i0;
                    i1 = 0;
                    o1 = null;
                case 9:
                    return i1;
            }
        }
    }

    /** e()J */
    public static long e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.squareup.wire.ProtoReader) self).state;
                    i1 = 2;
                    if (i0 != i1) { block = 6; continue; }
                case 1:
                    i0 = ((api.com.squareup.wire.ProtoReader) self).recursionDepth;
                    i0 = i0 + 1;
                    ((api.com.squareup.wire.ProtoReader) self).recursionDepth = i0;
                    i1 = 65;
                    if (i0 > i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.com.squareup.wire.ProtoReader) self).bufferStack;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 <= i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.squareup.wire.ProtoReader) self).bufferStack;
                    o1 = api.h8.Buffer.$allocate();
                    ((api.h8.Buffer) o1).$init();
                    ((api.java.util.Collection) o0).add(o1);
                case 4:
                    l0 = ((api.com.squareup.wire.ProtoReader) self).pushedLimit;
                    l2 = -1L;
                    ((api.com.squareup.wire.ProtoReader) self).pushedLimit = l2;
                    i2 = 6;
                    ((api.com.squareup.wire.ProtoReader) self).state = i2;
                    return l0;
                case 5:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = "Wire recursion limit exceeded";
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Unexpected call to beginMessage()";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** f(J)Lh8/e; */
    public static Object f(Object self, long token) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.squareup.wire.ProtoReader) self).state;
                    i1 = 6;
                    if (i0 != i1) { block = 12; continue; }
                case 1:
                    i0 = ((api.com.squareup.wire.ProtoReader) self).recursionDepth;
                    i0 = i0 + -1;
                    ((api.com.squareup.wire.ProtoReader) self).recursionDepth = i0;
                    if (i0 < 0) { block = 11; continue; }
                case 2:
                    l1 = ((api.com.squareup.wire.ProtoReader) self).pushedLimit;
                    l3 = -1L;
                    i1 = Long.compare(l1, l3);
                    if (i1 != 0) { block = 11; continue; }
                case 3:
                    l1 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    l3 = ((api.com.squareup.wire.ProtoReader) self).limit;
                    i1 = Long.compare(l1, l3);
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    oA1 = api.java.io.IOException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "Expected to end at ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    l0 = ((api.com.squareup.wire.ProtoReader) self).limit;
                    ((api.java.lang.StringBuilder) oA2).append(l0);
                    o0 = " but was ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    l0 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    ((api.java.lang.StringBuilder) oA2).append(l0);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.io.IOException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 7:
                    ((api.com.squareup.wire.ProtoReader) self).limit = token;
                    oA1 = ((api.com.squareup.wire.ProtoReader) self).bufferStack;
                    oA1 = ((api.java.util.List) oA1).get(i0);
                    oA1 = bridge.Runtime.cast(oA1, api.h8.Buffer.class);
                    l0 = ((api.h8.Buffer) oA1).getSize();
                    l2 = 0L;
                    iA2 = Long.compare(l0, l2);
                    if (iA2 <= 0) { block = 9; continue; }
                case 8:
                    oA1 = ((api.h8.Buffer) oA1).D0();
                    block = 10; continue;
                case 9:
                    oA1 = api.h8.ByteString.l;
                case 10:
                    return oA1;
                case 11:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "No corresponding call to beginMessage()";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 12:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "Unexpected call to endMessage()";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** g()I */
    public static int g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.squareup.wire.FieldEncoding.LENGTH_DELIMITED;
                    ((api.com.squareup.wire.ProtoReader) self).nextFieldEncoding = o0;
                    i0 = 2;
                    ((api.com.squareup.wire.ProtoReader) self).state = i0;
                    i0 = ((api.com.squareup.wire.ProtoReader) self).h();
                    if (i0 < 0) { block = 6; continue; }
                case 1:
                    l1 = ((api.com.squareup.wire.ProtoReader) self).pushedLimit;
                    l3 = -1L;
                    i1 = Long.compare(l1, l3);
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    l1 = ((api.com.squareup.wire.ProtoReader) self).limit;
                    ((api.com.squareup.wire.ProtoReader) self).pushedLimit = l1;
                    l3 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    l5 = (long) i0;
                    l3 = l3 + l5;
                    ((api.com.squareup.wire.ProtoReader) self).limit = l3;
                    i1 = Long.compare(l3, l1);
                    if (i1 > 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    o0 = api.java.io.EOFException.$allocate();
                    ((api.java.io.EOFException) o0).$init();
                    throw (Throwable) o0;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init();
                    throw (Throwable) o0;
                case 6:
                    o1 = api.java.net.ProtocolException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Negative length: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.net.ProtocolException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** h()I */
    public static int h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        long l1 = 0L, l3 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.squareup.wire.ProtoReader) self).source;
                    l1 = 1L;
                    ((api.h8.BufferedSource) o0).E0(l1);
                    l3 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    l3 = l3 + l1;
                    ((api.com.squareup.wire.ProtoReader) self).pos = l3;
                    o0 = ((api.com.squareup.wire.ProtoReader) self).source;
                    i0 = ((api.h8.BufferedSource) o0).readByte();
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = i0 & 127;
                    o3 = ((api.com.squareup.wire.ProtoReader) self).source;
                    ((api.h8.BufferedSource) o3).E0(l1);
                    l3 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    l3 = l3 + l1;
                    ((api.com.squareup.wire.ProtoReader) self).pos = l3;
                    o3 = ((api.com.squareup.wire.ProtoReader) self).source;
                    i3 = ((api.h8.BufferedSource) o3).readByte();
                    if (i3 < 0) { block = 5; continue; }
                case 3:
                    i1 = i3 << 7;
                case 4:
                    i0 = i0 | i1;
                    block = 16; continue;
                case 5:
                    i3 = i3 & 127;
                    i3 = i3 << 7;
                    i0 = i0 | i3;
                    o3 = ((api.com.squareup.wire.ProtoReader) self).source;
                    ((api.h8.BufferedSource) o3).E0(l1);
                    l3 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    l3 = l3 + l1;
                    ((api.com.squareup.wire.ProtoReader) self).pos = l3;
                    o3 = ((api.com.squareup.wire.ProtoReader) self).source;
                    i3 = ((api.h8.BufferedSource) o3).readByte();
                    if (i3 < 0) { block = 7; continue; }
                case 6:
                    i1 = i3 << 14;
                    block = 4; continue;
                case 7:
                    i3 = i3 & 127;
                    i3 = i3 << 14;
                    i0 = i0 | i3;
                    o3 = ((api.com.squareup.wire.ProtoReader) self).source;
                    ((api.h8.BufferedSource) o3).E0(l1);
                    l3 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    l3 = l3 + l1;
                    ((api.com.squareup.wire.ProtoReader) self).pos = l3;
                    o3 = ((api.com.squareup.wire.ProtoReader) self).source;
                    i3 = ((api.h8.BufferedSource) o3).readByte();
                    if (i3 < 0) { block = 9; continue; }
                case 8:
                    i1 = i3 << 21;
                    block = 4; continue;
                case 9:
                    i3 = i3 & 127;
                    i3 = i3 << 21;
                    i0 = i0 | i3;
                    o3 = ((api.com.squareup.wire.ProtoReader) self).source;
                    ((api.h8.BufferedSource) o3).E0(l1);
                    l3 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    l3 = l3 + l1;
                    ((api.com.squareup.wire.ProtoReader) self).pos = l3;
                    o3 = ((api.com.squareup.wire.ProtoReader) self).source;
                    i3 = ((api.h8.BufferedSource) o3).readByte();
                    i4 = i3 << 28;
                    i0 = i0 | i4;
                    if (i3 >= 0) { block = 16; continue; }
                case 10:
                    i3 = 0;
                    o3 = null;
                case 11:
                    i4 = 5;
                    if (i3 >= i4) { block = 15; continue; }
                case 12:
                    o4 = ((api.com.squareup.wire.ProtoReader) self).source;
                    ((api.h8.BufferedSource) o4).E0(l1);
                    l4 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    l4 = l4 + l1;
                    ((api.com.squareup.wire.ProtoReader) self).pos = l4;
                    o4 = ((api.com.squareup.wire.ProtoReader) self).source;
                    i4 = ((api.h8.BufferedSource) o4).readByte();
                    if (i4 < 0) { block = 14; continue; }
                case 13:
                    return i0;
                case 14:
                    i3 = i3 + 1;
                    block = 11; continue;
                case 15:
                    o0 = api.java.net.ProtocolException.$allocate();
                    o1 = "Malformed VARINT";
                    ((api.java.net.ProtocolException) o0).$init(o1);
                    throw (Throwable) o0;
                case 16:
                    return i0;
            }
        }
    }

    /** i()J */
    public static long i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.squareup.wire.ProtoReader) self).nextFieldEncoding;
                    i1 = -1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    o2 = api.com.squareup.wire.ProtoReader$b.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o2)[i0];
                case 3:
                    if (i0 == i1) { block = 14; continue; }
                case 4:
                    i1 = 1;
                    if (i0 == i1) { block = 12; continue; }
                case 5:
                    i1 = 2;
                    if (i0 == i1) { block = 11; continue; }
                case 6:
                    i1 = 3;
                    if (i0 == i1) { block = 10; continue; }
                case 7:
                    i1 = 4;
                    if (i0 != i1) { block = 9; continue; }
                case 8:
                    l0 = 1L;
                    block = 13; continue;
                case 9:
                    o0 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 10:
                    l0 = 8L;
                    block = 13; continue;
                case 11:
                    l0 = 4L;
                    block = 13; continue;
                case 12:
                    l0 = ((api.com.squareup.wire.ProtoReader) self).limit;
                    l2 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    l0 = l0 - l2;
                case 13:
                    return l0;
                case 14:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "nextFieldEncoding is not set";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** j()I */
    public static int j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.squareup.wire.ProtoReader) self).state;
                    i1 = 7;
                    i2 = 2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    ((api.com.squareup.wire.ProtoReader) self).state = i2;
                    i0 = ((api.com.squareup.wire.ProtoReader) self).tag;
                    return i0;
                case 2:
                    i1 = 6;
                    if (i0 != i1) { block = 21; continue; }
                case 3:
                    l0 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    l3 = ((api.com.squareup.wire.ProtoReader) self).limit;
                    i0 = Long.compare(l0, l3);
                    if (i0 >= 0) { block = 20; continue; }
                case 4:
                    o0 = ((api.com.squareup.wire.ProtoReader) self).source;
                    i0 = ((api.h8.BufferedSource) o0).G();
                    if (i0 != 0) { block = 20; continue; }
                case 5:
                    i0 = ((api.com.squareup.wire.ProtoReader) self).h();
                    if (i0 == 0) { block = 19; continue; }
                case 6:
                    i1 = i0 >> 3;
                    ((api.com.squareup.wire.ProtoReader) self).tag = i1;
                    i0 = i0 & 7;
                    if (i0 == 0) { block = 18; continue; }
                case 7:
                    i3 = 1;
                    if (i0 == i3) { block = 17; continue; }
                case 8:
                    if (i0 == i2) { block = 16; continue; }
                case 9:
                    i3 = 3;
                    if (i0 == i3) { block = 15; continue; }
                case 10:
                    i2 = 4;
                    if (i0 == i2) { block = 14; continue; }
                case 11:
                    i2 = 5;
                    if (i0 != i2) { block = 13; continue; }
                case 12:
                    o0 = api.com.squareup.wire.FieldEncoding.FIXED32;
                    ((api.com.squareup.wire.ProtoReader) self).nextFieldEncoding = o0;
                    ((api.com.squareup.wire.ProtoReader) self).state = i2;
                    return i1;
                case 13:
                    o1 = api.java.net.ProtocolException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Unexpected field encoding: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.net.ProtocolException) o1).$init(o0);
                    throw (Throwable) o1;
                case 14:
                    o0 = api.java.net.ProtocolException.$allocate();
                    o1 = "Unexpected end group";
                    ((api.java.net.ProtocolException) o0).$init(o1);
                    throw (Throwable) o0;
                case 15:
                    ((api.com.squareup.wire.ProtoReader) self).t(i1);
                    block = 3; continue;
                case 16:
                    ((api.com.squareup.wire.ProtoReader) self).g();
                    i0 = ((api.com.squareup.wire.ProtoReader) self).tag;
                    return i0;
                case 17:
                    o0 = api.com.squareup.wire.FieldEncoding.FIXED64;
                    ((api.com.squareup.wire.ProtoReader) self).nextFieldEncoding = o0;
                    ((api.com.squareup.wire.ProtoReader) self).state = i3;
                    return i1;
                case 18:
                    o0 = api.com.squareup.wire.FieldEncoding.VARINT;
                    ((api.com.squareup.wire.ProtoReader) self).nextFieldEncoding = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.squareup.wire.ProtoReader) self).state = i0;
                    return i1;
                case 19:
                    o0 = api.java.net.ProtocolException.$allocate();
                    o1 = "Unexpected tag 0";
                    ((api.java.net.ProtocolException) o0).$init(o1);
                    throw (Throwable) o0;
                case 20:
                    i0 = -1;
                    return i0;
                case 21:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Unexpected call to nextTag()";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** k()Lcom/squareup/wire/d; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.ProtoReader) self).nextFieldEncoding;
        return o0;
    }

    /** l()Lh8/e; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        long l0 = 0L;
        l0 = ((api.com.squareup.wire.ProtoReader) self).c();
        o2 = ((api.com.squareup.wire.ProtoReader) self).source;
        ((api.h8.BufferedSource) o2).E0(l0);
        o2 = ((api.com.squareup.wire.ProtoReader) self).source;
        o0 = ((api.h8.BufferedSource) o2).s(l0);
        return o0;
    }

    /** m()I */
    public static int m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.squareup.wire.ProtoReader) self).state;
                    i1 = 5;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i2 = 2;
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.net.ProtocolException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected FIXED32 or LENGTH_DELIMITED but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.com.squareup.wire.ProtoReader) self).state;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.net.ProtocolException) o0).$init(o1);
                    throw (Throwable) o0;
                case 4:
                    o0 = ((api.com.squareup.wire.ProtoReader) self).source;
                    l2 = 4L;
                    ((api.h8.BufferedSource) o0).E0(l2);
                    l2 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    i0 = 4;
                    l4 = (long) i0;
                    l2 = l2 + l4;
                    ((api.com.squareup.wire.ProtoReader) self).pos = l2;
                    o0 = ((api.com.squareup.wire.ProtoReader) self).source;
                    i0 = ((api.h8.BufferedSource) o0).q0();
                    ((api.com.squareup.wire.ProtoReader) self).b(i1);
                    return i0;
            }
        }
    }

    /** n()J */
    public static long n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.squareup.wire.ProtoReader) self).state;
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i2 = 2;
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.net.ProtocolException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected FIXED64 or LENGTH_DELIMITED but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.com.squareup.wire.ProtoReader) self).state;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.net.ProtocolException) o0).$init(o1);
                    throw (Throwable) o0;
                case 4:
                    o0 = ((api.com.squareup.wire.ProtoReader) self).source;
                    l2 = 8L;
                    ((api.h8.BufferedSource) o0).E0(l2);
                    l2 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    i0 = 8;
                    l4 = (long) i0;
                    l2 = l2 + l4;
                    ((api.com.squareup.wire.ProtoReader) self).pos = l2;
                    o0 = ((api.com.squareup.wire.ProtoReader) self).source;
                    l2 = ((api.h8.BufferedSource) o0).z0();
                    ((api.com.squareup.wire.ProtoReader) self).b(i1);
                    return l2;
            }
        }
    }

    /** o()Ljava/lang/String; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        long l0 = 0L;
        l0 = ((api.com.squareup.wire.ProtoReader) self).c();
        o2 = ((api.com.squareup.wire.ProtoReader) self).source;
        ((api.h8.BufferedSource) o2).E0(l0);
        o2 = ((api.com.squareup.wire.ProtoReader) self).source;
        o0 = ((api.h8.BufferedSource) o2).p(l0);
        return o0;
    }

    /** p(I)V */
    public static void p(Object self, int tag) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.squareup.wire.ProtoReader) self).k();
        api.kotlin.jvm.internal.Intrinsics.c(o0);
        o1 = ((api.com.squareup.wire.FieldEncoding) o0).rawProtoAdapter();
        o1 = ((api.com.squareup.wire.q) o1).decode(self);
        ((api.com.squareup.wire.ProtoReader) self).a(tag, o0, o1);
        return;
    }

    /** q()I */
    public static int q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.squareup.wire.ProtoReader) self).state;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.net.ProtocolException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected VARINT or LENGTH_DELIMITED but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.com.squareup.wire.ProtoReader) self).state;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.net.ProtocolException) o0).$init(o1);
                    throw (Throwable) o0;
                case 4:
                    i0 = ((api.com.squareup.wire.ProtoReader) self).h();
                    i1 = 0;
                    o1 = null;
                    ((api.com.squareup.wire.ProtoReader) self).b(i1);
                    return i0;
            }
        }
    }

    /** r()J */
    public static long r(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l1 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.squareup.wire.ProtoReader) self).state;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.net.ProtocolException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected VARINT or LENGTH_DELIMITED but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.com.squareup.wire.ProtoReader) self).state;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.net.ProtocolException) o0).$init(o1);
                    throw (Throwable) o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    l1 = 0L;
                    i3 = i0;
                case 5:
                    i4 = 64;
                    if (i3 >= i4) { block = 9; continue; }
                case 6:
                    o4 = ((api.com.squareup.wire.ProtoReader) self).source;
                    l5 = 1L;
                    ((api.h8.BufferedSource) o4).E0(l5);
                    l7 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    l7 = l7 + l5;
                    ((api.com.squareup.wire.ProtoReader) self).pos = l7;
                    o4 = ((api.com.squareup.wire.ProtoReader) self).source;
                    i4 = ((api.h8.BufferedSource) o4).readByte();
                    i5 = i4 & 127;
                    l5 = (long) i5;
                    l5 = l5 << i3;
                    l1 = l1 | l5;
                    i4 = i4 & 128;
                    if (i4 != 0) { block = 8; continue; }
                case 7:
                    ((api.com.squareup.wire.ProtoReader) self).b(i0);
                    return l1;
                case 8:
                    i3 = i3 + 7;
                    block = 5; continue;
                case 9:
                    o0 = api.java.net.ProtocolException.$allocate();
                    o1 = "WireInput encountered a malformed varint";
                    ((api.java.net.ProtocolException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.squareup.wire.ProtoReader) self).state;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 2;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 5;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    ((api.com.squareup.wire.ProtoReader) self).m();
                    block = 9; continue;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Unexpected call to skip()";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    l0 = ((api.com.squareup.wire.ProtoReader) self).c();
                    o2 = ((api.com.squareup.wire.ProtoReader) self).source;
                    ((api.h8.BufferedSource) o2).skip(l0);
                    block = 9; continue;
                case 7:
                    ((api.com.squareup.wire.ProtoReader) self).n();
                    block = 9; continue;
                case 8:
                    ((api.com.squareup.wire.ProtoReader) self).r();
                case 9:
                    return;
            }
        }
    }

    /** t(I)V */
    public static void t(Object self, int expectedEndTag) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    l2 = ((api.com.squareup.wire.ProtoReader) self).limit;
                    i0 = Long.compare(l0, l2);
                    if (i0 >= 0) { block = 19; continue; }
                case 1:
                    o0 = ((api.com.squareup.wire.ProtoReader) self).source;
                    i0 = ((api.h8.BufferedSource) o0).G();
                    if (i0 != 0) { block = 19; continue; }
                case 2:
                    i0 = ((api.com.squareup.wire.ProtoReader) self).h();
                    if (i0 == 0) { block = 18; continue; }
                case 3:
                    i1 = i0 >> 3;
                    i0 = i0 & 7;
                    if (i0 == 0) { block = 17; continue; }
                case 4:
                    i2 = 1;
                    if (i0 == i2) { block = 16; continue; }
                case 5:
                    i2 = 2;
                    if (i0 == i2) { block = 15; continue; }
                case 6:
                    i2 = 3;
                    if (i0 == i2) { block = 14; continue; }
                case 7:
                    i2 = 4;
                    if (i0 == i2) { block = 11; continue; }
                case 8:
                    i1 = 5;
                    if (i0 != i1) { block = 10; continue; }
                case 9:
                    ((api.com.squareup.wire.ProtoReader) self).state = i1;
                    ((api.com.squareup.wire.ProtoReader) self).m();
                    block = 0; continue;
                case 10:
                    oA1 = api.java.net.ProtocolException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unexpected field encoding: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.net.ProtocolException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 11:
                    if (i1 != expectedEndTag) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    oA1 = api.java.net.ProtocolException.$allocate();
                    o0 = "Unexpected end group";
                    ((api.java.net.ProtocolException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 14:
                    ((api.com.squareup.wire.ProtoReader) self).t(i1);
                    block = 0; continue;
                case 15:
                    i0 = ((api.com.squareup.wire.ProtoReader) self).h();
                    l1 = ((api.com.squareup.wire.ProtoReader) self).pos;
                    l3 = (long) i0;
                    l1 = l1 + l3;
                    ((api.com.squareup.wire.ProtoReader) self).pos = l1;
                    o0 = ((api.com.squareup.wire.ProtoReader) self).source;
                    ((api.h8.BufferedSource) o0).skip(l3);
                    block = 0; continue;
                case 16:
                    ((api.com.squareup.wire.ProtoReader) self).state = i2;
                    ((api.com.squareup.wire.ProtoReader) self).n();
                    block = 0; continue;
                case 17:
                    i0 = 0;
                    o0 = null;
                    ((api.com.squareup.wire.ProtoReader) self).state = i0;
                    ((api.com.squareup.wire.ProtoReader) self).r();
                    block = 0; continue;
                case 18:
                    oA1 = api.java.net.ProtocolException.$allocate();
                    o0 = "Unexpected tag 0";
                    ((api.java.net.ProtocolException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 19:
                    oA1 = api.java.io.EOFException.$allocate();
                    ((api.java.io.EOFException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }
}
