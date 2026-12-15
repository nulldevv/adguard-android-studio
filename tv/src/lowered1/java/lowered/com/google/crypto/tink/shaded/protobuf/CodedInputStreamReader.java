package lowered.com.google.crypto.tink.shaded.protobuf;

/** CodedInputStreamReader.java (com.google.crypto.tink.shaded.protobuf.j) */
public final class CodedInputStreamReader {
    /** Lcom/google/crypto/tink/shaded/protobuf/i; */
    public Object a;
    public int b;
    public int c;
    public int d;

    /** <init>(Lcom/google/crypto/tink/shaded/protobuf/i;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i0;
        o0 = "input";
        arg1 = api.com.google.crypto.tink.shaded.protobuf.Internal.b(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.class);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a = arg1;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).d = self;
        return;
    }

    /** P(Lcom/google/crypto/tink/shaded/protobuf/i;)Lcom/google/crypto/tink/shaded/protobuf/j; */
    public static Object P(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).d;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** A()I */
    public static int A(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i0;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).B();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b = i0;
                case 3:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).c;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.a(i0);
                    return i0;
                case 7:
                    i0 = 0x7fffffff;
                    return i0;
            }
        }
    }

    /** B(Ljava/util/List;)V */
    public static void B(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).U(arg1, i0);
        return;
    }

    /** C(Ljava/util/List;)V */
    public static void C(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).U(arg1, i0);
        return;
    }

    /** D()Lcom/google/crypto/tink/shaded/protobuf/h; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 2;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).n();
        return o0;
    }

    /** E(Ljava/util/List;)V */
    public static void E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.FloatArrayList ? 1 : 0);
                    i1 = 5;
                    i2 = 2;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.FloatArrayList.class);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(iA1);
                    if (iA1 == i2) { block = 8; continue; }
                case 2:
                    if (iA1 != i1) { block = 7; continue; }
                case 3:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = Float.floatToRawIntBits(((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).s());
                    ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) o0).d(Float.intBitsToFloat(iA1));
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).e();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (iA1 == i1) { block = 3; continue; }
                case 6:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = iA1;
                    return;
                case 7:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 8:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).C();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).X(iA1);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i3 = i1 + iA1;
                case 9:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = Float.floatToRawIntBits(((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).s());
                    ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) o0).d(Float.intBitsToFloat(iA1));
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).d();
                    if (iA1 < i3) { block = 9; continue; }
                case 10:
                    block = 20; continue;
                case 11:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    if (i0 == i2) { block = 18; continue; }
                case 12:
                    if (i0 != i1) { block = 17; continue; }
                case 13:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = Float.floatToRawIntBits(((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).s());
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).e();
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    return;
                case 15:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (i0 == i1) { block = 13; continue; }
                case 16:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i0;
                    return;
                case 17:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 18:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).C();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).X(i0);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + i0;
                case 19:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = Float.floatToRawIntBits(((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).s());
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).d();
                    if (i0 < i1) { block = 19; continue; }
                case 20:
                    return;
            }
        }
    }

    /** F()I */
    public static int F(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).t();
        return i0;
    }

    /** G()Z */
    public static int G(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).e();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).c;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).E(i0);
                    return i0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** H()I */
    public static int H(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 5;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).v();
        return i0;
    }

    /** I(Ljava/util/List;)V */
    public static void I(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    i1 = 2;
                    if (i0 != i1) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).D();
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).e();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (i0 == i1) { block = 1; continue; }
                case 4:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i0;
                    return;
                case 5:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
            }
        }
    }

    /** J(Ljava/util/Map;Lcom/google/crypto/tink/shaded/protobuf/K$a;Lcom/google/crypto/tink/shaded/protobuf/p;)V */
    public static void J(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        iA1 = 2;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(iA1);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).C();
        arg2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg2).l(iA1);
        iA1 = 0;
        arg1 = null;
        throw (Throwable) arg1;
    }

    /** K(Ljava/util/List;)V */
    public static void K(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList ? 1 : 0);
                    i1 = 2;
                    i2 = 1;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList.class);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(iA1);
                    if (iA1 == i2) { block = 7; continue; }
                case 2:
                    if (iA1 != i1) { block = 6; continue; }
                case 3:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).C();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).Y(iA1);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + iA1;
                case 4:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l2 = Double.doubleToRawLongBits(((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).o());
                    ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) o0).d(Double.longBitsToDouble(l2));
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).d();
                    if (iA1 < i1) { block = 4; continue; }
                case 5:
                    block = 15; continue;
                case 6:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 7:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l1 = Double.doubleToRawLongBits(((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).o());
                    ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) o0).d(Double.longBitsToDouble(l1));
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).e();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (iA1 == i1) { block = 7; continue; }
                case 10:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = iA1;
                    return;
                case 11:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    if (i0 == i2) { block = 17; continue; }
                case 12:
                    if (i0 != i1) { block = 16; continue; }
                case 13:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).C();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).Y(i0);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + i0;
                case 14:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l2 = Double.doubleToRawLongBits(((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).o());
                    o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l2));
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).d();
                    if (i0 < i1) { block = 14; continue; }
                case 15:
                    return;
                case 16:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 17:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l0 = Double.doubleToRawLongBits(((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).o());
                    o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).e();
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    return;
                case 19:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (i0 == i1) { block = 17; continue; }
                case 20:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i0;
                    return;
            }
        }
    }

    /** L(Ljava/util/List;Lcom/google/crypto/tink/shaded/protobuf/h0;Lcom/google/crypto/tink/shaded/protobuf/p;)V */
    public static void L(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    i1 = 3;
                    if (i0 != i1) { block = 8; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                case 2:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).S(arg2, arg3);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).e();
                    if (i1 != 0) { block = 7; continue; }
                case 3:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).B();
                    if (i1 == i0) { block = 2; continue; }
                case 6:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i1;
                case 7:
                    return;
                case 8:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
            }
        }
    }

    /** M()J */
    public static long M(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
        l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).u();
        return l0;
    }

    /** N()Ljava/lang/String; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 2;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).A();
        return o0;
    }

    /** O(Ljava/util/List;)V */
    public static void O(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.LongArrayList ? 1 : 0);
                    i1 = 2;
                    i2 = 1;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.LongArrayList.class);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(iA1);
                    if (iA1 == i2) { block = 7; continue; }
                case 2:
                    if (iA1 != i1) { block = 6; continue; }
                case 3:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).C();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).Y(iA1);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + iA1;
                case 4:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).r();
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) o0).e(l2);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).d();
                    if (iA1 < i1) { block = 4; continue; }
                case 5:
                    block = 15; continue;
                case 6:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 7:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).r();
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) o0).e(l1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).e();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (iA1 == i1) { block = 7; continue; }
                case 10:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = iA1;
                    return;
                case 11:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    if (i0 == i2) { block = 17; continue; }
                case 12:
                    if (i0 != i1) { block = 16; continue; }
                case 13:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).C();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).Y(i0);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + i0;
                case 14:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).r();
                    o0 = api.java.lang.Long.valueOf(l2);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).d();
                    if (i0 < i1) { block = 14; continue; }
                case 15:
                    return;
                case 16:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 17:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).r();
                    o0 = api.java.lang.Long.valueOf(l0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).e();
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    return;
                case 19:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (i0 == i1) { block = 17; continue; }
                case 20:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i0;
                    return;
            }
        }
    }

    /** Q(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/h0;Lcom/google/crypto/tink/shaded/protobuf/p;)V */
    public static void Q(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).c;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.a(i1);
                    i2 = 4;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.c(i1, i2);
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).c = i1;
                case 1:
                    try {
                        ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg2).f(arg1, self, arg3);
                        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                        iA2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).c;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (iA1 != iA2) { block = 4; continue; }
                case 3:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).c = i0;
                    return;
                case 4:
                    try {
                        arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.h();
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    arg1 = caughtError;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).c = i0;
                    throw (Throwable) arg1;
            }
        }
    }

    /** R(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/h0;Lcom/google/crypto/tink/shaded/protobuf/p;)V */
    public static void R(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).C();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).a;
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).b;
                    if (i2 >= i3) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).l(i0);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).a;
                    i2 = i2 + 1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).a = i2;
                    ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg2).f(arg1, self, arg3);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA2 = 0;
                    arg2 = null;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).a(iA2);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).a;
                    iA2 = iA2 + -1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).a = iA2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).k(i0);
                    return;
                case 2:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.i();
                    throw (Throwable) arg1;
            }
        }
    }

    /** S(Lcom/google/crypto/tink/shaded/protobuf/h0;Lcom/google/crypto/tink/shaded/protobuf/p;)Ljava/lang/Object; */
    public static Object S(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg1).i();
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).Q(o0, arg1, arg2);
        ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg1).b(o0);
        return o0;
    }

    /** T(Lcom/google/crypto/tink/shaded/protobuf/h0;Lcom/google/crypto/tink/shaded/protobuf/p;)Ljava/lang/Object; */
    public static Object T(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg1).i();
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).R(o0, arg1, arg2);
        ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg1).b(o0);
        return o0;
    }

    /** U(Ljava/util/List;Z)V */
    public static void U(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    i1 = 2;
                    if (i0 != i1) { block = 15; continue; }
                case 1:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.LazyStringList ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 2:
                    if (arg2 != 0) { block = 8; continue; }
                case 3:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.LazyStringList.class);
                case 4:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).D();
                    ((api.com.google.crypto.tink.shaded.protobuf.LazyStringList) o0).v0(arg1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).e();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).B();
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (iA1 == arg2) { block = 4; continue; }
                case 7:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = iA1;
                    return;
                case 8:
                    if (arg2 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).N();
                    block = 11; continue;
                case 10:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).y();
                case 11:
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).e();
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (i0 == i1) { block = 8; continue; }
                case 14:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i0;
                    return;
                case 15:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
            }
        }
    }

    /** V(I)V */
    public static void V(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).d();
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) oA1;
            }
        }
    }

    /** W(I)V */
    public static void W(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) oA1;
            }
        }
    }

    /** X(I)V */
    public static void X(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 & 3;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.h();
                    throw (Throwable) oA1;
            }
        }
    }

    /** Y(I)V */
    public static void Y(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 & 7;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.h();
                    throw (Throwable) oA1;
            }
        }
    }

    /** a(Ljava/util/List;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.IntArrayList ? 1 : 0);
                    i1 = 2;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.IntArrayList.class);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(iA1);
                    if (iA1 == 0) { block = 7; continue; }
                case 2:
                    if (iA1 != i1) { block = 6; continue; }
                case 3:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).C();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + iA1;
                case 4:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).x();
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) o0).d(iA1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).d();
                    if (iA1 < i1) { block = 4; continue; }
                case 5:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).V(i1);
                    block = 16; continue;
                case 6:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 7:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).x();
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) o0).d(iA1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).e();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (iA1 == i1) { block = 7; continue; }
                case 10:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = iA1;
                    return;
                case 11:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    if (i0 == 0) { block = 18; continue; }
                case 12:
                    if (i0 != i1) { block = 17; continue; }
                case 13:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).C();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + i0;
                case 14:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).x();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).d();
                    if (i0 < i1) { block = 14; continue; }
                case 15:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).V(i1);
                case 16:
                    return;
                case 17:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 18:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).x();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).e();
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    return;
                case 20:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (i0 == i1) { block = 18; continue; }
                case 21:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i0;
                    return;
            }
        }
    }

    /** b(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/h0;Lcom/google/crypto/tink/shaded/protobuf/p;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).R(arg1, arg2, arg3);
        return;
    }

    /** c()J */
    public static long c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
        l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).D();
        return l0;
    }

    /** d()J */
    public static long d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        i0 = 1;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
        l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).r();
        return l0;
    }

    /** e(Ljava/util/List;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.IntArrayList ? 1 : 0);
                    i1 = 5;
                    i2 = 2;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.IntArrayList.class);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(iA1);
                    if (iA1 == i2) { block = 8; continue; }
                case 2:
                    if (iA1 != i1) { block = 7; continue; }
                case 3:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).v();
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) o0).d(iA1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).e();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (iA1 == i1) { block = 3; continue; }
                case 6:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = iA1;
                    return;
                case 7:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 8:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).C();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).X(iA1);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i3 = i1 + iA1;
                case 9:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).v();
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) o0).d(iA1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).d();
                    if (iA1 < i3) { block = 9; continue; }
                case 10:
                    block = 20; continue;
                case 11:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    if (i0 == i2) { block = 18; continue; }
                case 12:
                    if (i0 != i1) { block = 17; continue; }
                case 13:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).v();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).e();
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    return;
                case 15:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (i0 == i1) { block = 13; continue; }
                case 16:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i0;
                    return;
                case 17:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 18:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).C();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).X(i0);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + i0;
                case 19:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).v();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).d();
                    if (i0 < i1) { block = 19; continue; }
                case 20:
                    return;
            }
        }
    }

    /** f(Ljava/util/List;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.LongArrayList ? 1 : 0);
                    i1 = 2;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.LongArrayList.class);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(iA1);
                    if (iA1 == 0) { block = 7; continue; }
                case 2:
                    if (iA1 != i1) { block = 6; continue; }
                case 3:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).C();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + iA1;
                case 4:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).y();
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) o0).e(l2);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).d();
                    if (iA1 < i1) { block = 4; continue; }
                case 5:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).V(i1);
                    block = 16; continue;
                case 6:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 7:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).y();
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) o0).e(l1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).e();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (iA1 == i1) { block = 7; continue; }
                case 10:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = iA1;
                    return;
                case 11:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    if (i0 == 0) { block = 18; continue; }
                case 12:
                    if (i0 != i1) { block = 17; continue; }
                case 13:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).C();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + i0;
                case 14:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).y();
                    o0 = api.java.lang.Long.valueOf(l2);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).d();
                    if (i0 < i1) { block = 14; continue; }
                case 15:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).V(i1);
                case 16:
                    return;
                case 17:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 18:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).y();
                    o0 = api.java.lang.Long.valueOf(l0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).e();
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    return;
                case 20:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (i0 == i1) { block = 18; continue; }
                case 21:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i0;
                    return;
            }
        }
    }

    /** g(Ljava/util/List;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.IntArrayList ? 1 : 0);
                    i1 = 2;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.IntArrayList.class);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(iA1);
                    if (iA1 == 0) { block = 7; continue; }
                case 2:
                    if (iA1 != i1) { block = 6; continue; }
                case 3:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).C();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + iA1;
                case 4:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).C();
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) o0).d(iA1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).d();
                    if (iA1 < i1) { block = 4; continue; }
                case 5:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).V(i1);
                    block = 16; continue;
                case 6:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 7:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).C();
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) o0).d(iA1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).e();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (iA1 == i1) { block = 7; continue; }
                case 10:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = iA1;
                    return;
                case 11:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    if (i0 == 0) { block = 18; continue; }
                case 12:
                    if (i0 != i1) { block = 17; continue; }
                case 13:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).C();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + i0;
                case 14:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).C();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).d();
                    if (i0 < i1) { block = 14; continue; }
                case 15:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).V(i1);
                case 16:
                    return;
                case 17:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 18:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).C();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).e();
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    return;
                case 20:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (i0 == i1) { block = 18; continue; }
                case 21:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i0;
                    return;
            }
        }
    }

    /** getTag()I */
    public static int getTag(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
        return i0;
    }

    /** h(Ljava/util/List;Lcom/google/crypto/tink/shaded/protobuf/h0;Lcom/google/crypto/tink/shaded/protobuf/p;)V */
    public static void h(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    i1 = 2;
                    if (i0 != i1) { block = 8; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                case 2:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).T(arg2, arg3);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).e();
                    if (i1 != 0) { block = 7; continue; }
                case 3:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).B();
                    if (i1 == i0) { block = 2; continue; }
                case 6:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i1;
                case 7:
                    return;
                case 8:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
            }
        }
    }

    /** i()I */
    public static int i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 5;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).q();
        return i0;
    }

    /** j()Z */
    public static int j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).m();
        return i0;
    }

    /** k(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/h0;Lcom/google/crypto/tink/shaded/protobuf/p;)V */
    public static void k(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        i0 = 3;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).Q(arg1, arg2, arg3);
        return;
    }

    /** l()J */
    public static long l(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        i0 = 1;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
        l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).w();
        return l0;
    }

    /** m(Ljava/util/List;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.LongArrayList ? 1 : 0);
                    i1 = 2;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.LongArrayList.class);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(iA1);
                    if (iA1 == 0) { block = 7; continue; }
                case 2:
                    if (iA1 != i1) { block = 6; continue; }
                case 3:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).C();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + iA1;
                case 4:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).D();
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) o0).e(l2);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).d();
                    if (iA1 < i1) { block = 4; continue; }
                case 5:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).V(i1);
                    block = 16; continue;
                case 6:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 7:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).D();
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) o0).e(l1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).e();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (iA1 == i1) { block = 7; continue; }
                case 10:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = iA1;
                    return;
                case 11:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    if (i0 == 0) { block = 18; continue; }
                case 12:
                    if (i0 != i1) { block = 17; continue; }
                case 13:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).C();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + i0;
                case 14:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).D();
                    o0 = api.java.lang.Long.valueOf(l2);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).d();
                    if (i0 < i1) { block = 14; continue; }
                case 15:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).V(i1);
                case 16:
                    return;
                case 17:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 18:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).D();
                    o0 = api.java.lang.Long.valueOf(l0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).e();
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    return;
                case 20:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (i0 == i1) { block = 18; continue; }
                case 21:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i0;
                    return;
            }
        }
    }

    /** n()I */
    public static int n(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).C();
        return i0;
    }

    /** o(Ljava/util/List;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.LongArrayList ? 1 : 0);
                    i1 = 2;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.LongArrayList.class);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(iA1);
                    if (iA1 == 0) { block = 7; continue; }
                case 2:
                    if (iA1 != i1) { block = 6; continue; }
                case 3:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).C();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + iA1;
                case 4:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).u();
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) o0).e(l2);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).d();
                    if (iA1 < i1) { block = 4; continue; }
                case 5:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).V(i1);
                    block = 16; continue;
                case 6:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 7:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).u();
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) o0).e(l1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).e();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (iA1 == i1) { block = 7; continue; }
                case 10:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = iA1;
                    return;
                case 11:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    if (i0 == 0) { block = 18; continue; }
                case 12:
                    if (i0 != i1) { block = 17; continue; }
                case 13:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).C();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + i0;
                case 14:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).u();
                    o0 = api.java.lang.Long.valueOf(l2);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).d();
                    if (i0 < i1) { block = 14; continue; }
                case 15:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).V(i1);
                case 16:
                    return;
                case 17:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 18:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).u();
                    o0 = api.java.lang.Long.valueOf(l0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).e();
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    return;
                case 20:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (i0 == i1) { block = 18; continue; }
                case 21:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i0;
                    return;
            }
        }
    }

    /** p(Ljava/util/List;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.LongArrayList ? 1 : 0);
                    i1 = 2;
                    i2 = 1;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.LongArrayList.class);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(iA1);
                    if (iA1 == i2) { block = 7; continue; }
                case 2:
                    if (iA1 != i1) { block = 6; continue; }
                case 3:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).C();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).Y(iA1);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + iA1;
                case 4:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).w();
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) o0).e(l2);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).d();
                    if (iA1 < i1) { block = 4; continue; }
                case 5:
                    block = 15; continue;
                case 6:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 7:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).w();
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) o0).e(l1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).e();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (iA1 == i1) { block = 7; continue; }
                case 10:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = iA1;
                    return;
                case 11:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    if (i0 == i2) { block = 17; continue; }
                case 12:
                    if (i0 != i1) { block = 16; continue; }
                case 13:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).C();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).Y(i0);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + i0;
                case 14:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).w();
                    o0 = api.java.lang.Long.valueOf(l2);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).d();
                    if (i0 < i1) { block = 14; continue; }
                case 15:
                    return;
                case 16:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 17:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).w();
                    o0 = api.java.lang.Long.valueOf(l0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).e();
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    return;
                case 19:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (i0 == i1) { block = 17; continue; }
                case 20:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i0;
                    return;
            }
        }
    }

    /** q(Ljava/util/List;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.IntArrayList ? 1 : 0);
                    i1 = 2;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.IntArrayList.class);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(iA1);
                    if (iA1 == 0) { block = 7; continue; }
                case 2:
                    if (iA1 != i1) { block = 6; continue; }
                case 3:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).C();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + iA1;
                case 4:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).t();
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) o0).d(iA1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).d();
                    if (iA1 < i1) { block = 4; continue; }
                case 5:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).V(i1);
                    block = 16; continue;
                case 6:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 7:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).t();
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) o0).d(iA1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).e();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (iA1 == i1) { block = 7; continue; }
                case 10:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = iA1;
                    return;
                case 11:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    if (i0 == 0) { block = 18; continue; }
                case 12:
                    if (i0 != i1) { block = 17; continue; }
                case 13:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).C();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + i0;
                case 14:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).t();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).d();
                    if (i0 < i1) { block = 14; continue; }
                case 15:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).V(i1);
                case 16:
                    return;
                case 17:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 18:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).t();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).e();
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    return;
                case 20:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (i0 == i1) { block = 18; continue; }
                case 21:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i0;
                    return;
            }
        }
    }

    /** r(Ljava/util/List;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.IntArrayList ? 1 : 0);
                    i1 = 2;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.IntArrayList.class);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(iA1);
                    if (iA1 == 0) { block = 7; continue; }
                case 2:
                    if (iA1 != i1) { block = 6; continue; }
                case 3:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).C();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + iA1;
                case 4:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).p();
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) o0).d(iA1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).d();
                    if (iA1 < i1) { block = 4; continue; }
                case 5:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).V(i1);
                    block = 16; continue;
                case 6:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 7:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).p();
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) o0).d(iA1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).e();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (iA1 == i1) { block = 7; continue; }
                case 10:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = iA1;
                    return;
                case 11:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    if (i0 == 0) { block = 18; continue; }
                case 12:
                    if (i0 != i1) { block = 17; continue; }
                case 13:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).C();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + i0;
                case 14:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).p();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).d();
                    if (i0 < i1) { block = 14; continue; }
                case 15:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).V(i1);
                case 16:
                    return;
                case 17:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 18:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).p();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).e();
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    return;
                case 20:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (i0 == i1) { block = 18; continue; }
                case 21:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i0;
                    return;
            }
        }
    }

    /** readDouble()D */
    public static double readDouble(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        i0 = 1;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
        l0 = Double.doubleToRawLongBits(((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).o());
        return Double.longBitsToDouble(l0);
    }

    /** readFloat()F */
    public static float readFloat(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 5;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
        i0 = Float.floatToRawIntBits(((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).s());
        return Float.intBitsToFloat(i0);
    }

    /** s()I */
    public static int s(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).p();
        return i0;
    }

    /** t(Ljava/util/List;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.IntArrayList ? 1 : 0);
                    i1 = 5;
                    i2 = 2;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.IntArrayList.class);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(iA1);
                    if (iA1 == i2) { block = 8; continue; }
                case 2:
                    if (iA1 != i1) { block = 7; continue; }
                case 3:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).q();
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) o0).d(iA1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).e();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (iA1 == i1) { block = 3; continue; }
                case 6:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = iA1;
                    return;
                case 7:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 8:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).C();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).X(iA1);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i3 = i1 + iA1;
                case 9:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).q();
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) o0).d(iA1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).d();
                    if (iA1 < i3) { block = 9; continue; }
                case 10:
                    block = 20; continue;
                case 11:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    if (i0 == i2) { block = 18; continue; }
                case 12:
                    if (i0 != i1) { block = 17; continue; }
                case 13:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).q();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).e();
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    return;
                case 15:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (i0 == i1) { block = 13; continue; }
                case 16:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i0;
                    return;
                case 17:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 18:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).C();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).X(i0);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + i0;
                case 19:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).q();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).d();
                    if (i0 < i1) { block = 19; continue; }
                case 20:
                    return;
            }
        }
    }

    /** u()I */
    public static int u(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).x();
        return i0;
    }

    /** v()J */
    public static long v(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
        l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).y();
        return l0;
    }

    /** w(Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/p;)Ljava/lang/Object; */
    public static Object w(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 3;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        o0 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) o0).c(arg1);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).S(arg1, arg2);
        return arg1;
    }

    /** x(Ljava/util/List;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList ? 1 : 0);
                    i1 = 2;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList.class);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(iA1);
                    if (iA1 == 0) { block = 7; continue; }
                case 2:
                    if (iA1 != i1) { block = 6; continue; }
                case 3:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).C();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + iA1;
                case 4:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).m();
                    ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) o0).e(iA1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).d();
                    if (iA1 < i1) { block = 4; continue; }
                case 5:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).V(i1);
                    block = 16; continue;
                case 6:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 7:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).m();
                    ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) o0).e(iA1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).e();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (iA1 == i1) { block = 7; continue; }
                case 10:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = iA1;
                    return;
                case 11:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    if (i0 == 0) { block = 18; continue; }
                case 12:
                    if (i0 != i1) { block = 17; continue; }
                case 13:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).C();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o1).d();
                    i1 = i1 + i0;
                case 14:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).m();
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).d();
                    if (i0 < i1) { block = 14; continue; }
                case 15:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).V(i1);
                case 16:
                    return;
                case 17:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 18:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).m();
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).e();
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    return;
                case 20:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).B();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).b;
                    if (i0 == i1) { block = 18; continue; }
                case 21:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).d = i0;
                    return;
            }
        }
    }

    /** y()Ljava/lang/String; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 2;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).a;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) o0).z();
        return o0;
    }

    /** z(Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/p;)Ljava/lang/Object; */
    public static Object z(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 2;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).W(i0);
        o0 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) o0).c(arg1);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader) self).T(arg1, arg2);
        return arg1;
    }
}
