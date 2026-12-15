package lowered.com.google.crypto.tink.shaded.protobuf;

/** CodedOutputStreamWriter.java (com.google.crypto.tink.shaded.protobuf.l) */
public final class CodedOutputStreamWriter {
    /** Lcom/google/crypto/tink/shaded/protobuf/k; */
    public Object a;

    /** <init>(Lcom/google/crypto/tink/shaded/protobuf/k;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = "output";
        arg1 = api.com.google.crypto.tink.shaded.protobuf.Internal.b(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.class);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a = arg1;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) arg1).a = self;
        return;
    }

    /** P(Lcom/google/crypto/tink/shaded/protobuf/k;)Lcom/google/crypto/tink/shaded/protobuf/l; */
    public static Object P(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) arg1).a;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** A(ILjava/util/List;Z)V */
    public static void A(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == 0) { block = 7; continue; }
                case 1:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    i1 = 2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).L0(arg1, i1);
                    arg1 = i0;
                    arg3 = arg1;
                case 2:
                    i1 = ((api.java.util.List) arg2).size();
                    if (arg1 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.List) arg2).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    i1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.n(i1);
                    arg3 = arg3 + i1;
                    arg1 = arg1 + 1;
                    block = 2; continue;
                case 4:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).N0(arg3);
                case 5:
                    arg1 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg1) { block = 9; continue; }
                case 6:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    oA3 = ((api.java.util.List) arg2).get(i0);
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Integer.class);
                    arg3 = ((api.java.lang.Integer) oA3).intValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).o0(arg3);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    arg3 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg3) { block = 9; continue; }
                case 8:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    o1 = ((api.java.util.List) arg2).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).n0(arg1, i1);
                    i0 = i0 + 1;
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** B(ILjava/util/List;Z)V */
    public static void B(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == 0) { block = 7; continue; }
                case 1:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    i1 = 2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).L0(arg1, i1);
                    arg1 = i0;
                    arg3 = arg1;
                case 2:
                    i1 = ((api.java.util.List) arg2).size();
                    if (arg1 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.List) arg2).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    i1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.e(i1);
                    arg3 = arg3 + i1;
                    arg1 = arg1 + 1;
                    block = 2; continue;
                case 4:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).N0(arg3);
                case 5:
                    arg1 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg1) { block = 9; continue; }
                case 6:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    oA3 = ((api.java.util.List) arg2).get(i0);
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Boolean.class);
                    arg3 = ((api.java.lang.Boolean) oA3).booleanValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).h0(arg3);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    arg3 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg3) { block = 9; continue; }
                case 8:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    o1 = ((api.java.util.List) arg2).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).g0(arg1, i1);
                    i0 = i0 + 1;
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** C(ILcom/google/crypto/tink/shaded/protobuf/h;)V */
    public static void C(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).i0(arg1, arg2);
        return;
    }

    /** D(ILjava/util/List;Z)V */
    public static void D(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == 0) { block = 7; continue; }
                case 1:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    i1 = 2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).L0(arg1, i1);
                    arg1 = i0;
                    arg3 = arg1;
                case 2:
                    i1 = ((api.java.util.List) arg2).size();
                    if (arg1 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.List) arg2).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    i1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i1);
                    arg3 = arg3 + i1;
                    arg1 = arg1 + 1;
                    block = 2; continue;
                case 4:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).N0(arg3);
                case 5:
                    arg1 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg1) { block = 9; continue; }
                case 6:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    oA3 = ((api.java.util.List) arg2).get(i0);
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Integer.class);
                    arg3 = ((api.java.lang.Integer) oA3).intValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).N0(arg3);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    arg3 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg3) { block = 9; continue; }
                case 8:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    o1 = ((api.java.util.List) arg2).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).M0(arg1, i1);
                    i0 = i0 + 1;
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** E(ILjava/util/List;Z)V */
    public static void E(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == 0) { block = 7; continue; }
                case 1:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    i1 = 2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).L0(arg1, i1);
                    arg1 = i0;
                    arg3 = arg1;
                case 2:
                    i1 = ((api.java.util.List) arg2).size();
                    if (arg1 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.List) arg2).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) o1).longValue();
                    i1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.Q(l1);
                    arg3 = arg3 + i1;
                    arg1 = arg1 + 1;
                    block = 2; continue;
                case 4:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).N0(arg3);
                case 5:
                    arg1 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg1) { block = 9; continue; }
                case 6:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    oA3 = ((api.java.util.List) arg2).get(i0);
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) oA3).longValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).J0(l1);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    arg3 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg3) { block = 9; continue; }
                case 8:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    o1 = ((api.java.util.List) arg2).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) o1).longValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).I0(arg1, l1);
                    i0 = i0 + 1;
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** F(IJ)V */
    public static void F(Object self, int arg1, long arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).I0(arg1, arg2);
        return;
    }

    /** G(IF)V */
    public static void G(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).r0(arg1, Float.intBitsToFloat(bits2));
        return;
    }

    /** H(I)V */
    public static void H(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        i1 = 4;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).L0(arg1, i1);
        return;
    }

    /** I(ILjava/util/List;Z)V */
    public static void I(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == 0) { block = 7; continue; }
                case 1:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    i1 = 2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).L0(arg1, i1);
                    arg1 = i0;
                    arg3 = arg1;
                case 2:
                    i1 = ((api.java.util.List) arg2).size();
                    if (arg1 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.List) arg2).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    i1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.O(i1);
                    arg3 = arg3 + i1;
                    arg1 = arg1 + 1;
                    block = 2; continue;
                case 4:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).N0(arg3);
                case 5:
                    arg1 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg1) { block = 9; continue; }
                case 6:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    oA3 = ((api.java.util.List) arg2).get(i0);
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Integer.class);
                    arg3 = ((api.java.lang.Integer) oA3).intValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).H0(arg3);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    arg3 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg3) { block = 9; continue; }
                case 8:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    o1 = ((api.java.util.List) arg2).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).G0(arg1, i1);
                    i0 = i0 + 1;
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** J(II)V */
    public static void J(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).l0(arg1, arg2);
        return;
    }

    /** K(ILjava/util/List;Z)V */
    public static void K(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == 0) { block = 7; continue; }
                case 1:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    i1 = 2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).L0(arg1, i1);
                    arg1 = i0;
                    arg3 = arg1;
                case 2:
                    i1 = ((api.java.util.List) arg2).size();
                    if (arg1 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.List) arg2).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) o1).longValue();
                    i1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.y(l1);
                    arg3 = arg3 + i1;
                    arg1 = arg1 + 1;
                    block = 2; continue;
                case 4:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).N0(arg3);
                case 5:
                    arg1 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg1) { block = 9; continue; }
                case 6:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    oA3 = ((api.java.util.List) arg2).get(i0);
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) oA3).longValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).y0(l1);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    arg3 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg3) { block = 9; continue; }
                case 8:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    o1 = ((api.java.util.List) arg2).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) o1).longValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).x0(arg1, l1);
                    i0 = i0 + 1;
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** L(ILjava/util/List;Z)V */
    public static void L(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == 0) { block = 7; continue; }
                case 1:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    i1 = 2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).L0(arg1, i1);
                    arg1 = i0;
                    arg3 = arg1;
                case 2:
                    i1 = ((api.java.util.List) arg2).size();
                    if (arg1 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.List) arg2).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    i1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.l(i1);
                    arg3 = arg3 + i1;
                    arg1 = arg1 + 1;
                    block = 2; continue;
                case 4:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).N0(arg3);
                case 5:
                    arg1 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg1) { block = 9; continue; }
                case 6:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    oA3 = ((api.java.util.List) arg2).get(i0);
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Integer.class);
                    arg3 = ((api.java.lang.Integer) oA3).intValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).m0(arg3);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    arg3 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg3) { block = 9; continue; }
                case 8:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    o1 = ((api.java.util.List) arg2).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).l0(arg1, i1);
                    i0 = i0 + 1;
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** M(ILjava/util/List;Z)V */
    public static void M(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == 0) { block = 7; continue; }
                case 1:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    i1 = 2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).L0(arg1, i1);
                    arg1 = i0;
                    arg3 = arg1;
                case 2:
                    i1 = ((api.java.util.List) arg2).size();
                    if (arg1 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.List) arg2).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Double.class);
                    l1 = Double.doubleToRawLongBits(((api.java.lang.Double) o1).doubleValue());
                    i1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.j(Double.longBitsToDouble(l1));
                    arg3 = arg3 + i1;
                    arg1 = arg1 + 1;
                    block = 2; continue;
                case 4:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).N0(arg3);
                case 5:
                    arg1 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg1) { block = 9; continue; }
                case 6:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    oA3 = ((api.java.util.List) arg2).get(i0);
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Double.class);
                    l1 = Double.doubleToRawLongBits(((api.java.lang.Double) oA3).doubleValue());
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).k0(Double.longBitsToDouble(l1));
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    arg3 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg3) { block = 9; continue; }
                case 8:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    o1 = ((api.java.util.List) arg2).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Double.class);
                    l1 = Double.doubleToRawLongBits(((api.java.lang.Double) o1).doubleValue());
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).j0(arg1, Double.longBitsToDouble(l1));
                    i0 = i0 + 1;
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** N(II)V */
    public static void N(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).G0(arg1, arg2);
        return;
    }

    /** O(ILjava/util/List;)V */
    public static void O(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.List) arg2).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    o2 = ((api.java.util.List) arg2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o1).i0(arg1, o2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** Q(ILcom/google/crypto/tink/shaded/protobuf/K$a;Ljava/util/Map;)V */
    public static void Q(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        oA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter$a.a;
        arg1 = 0;
        oA1 = null;
        throw (Throwable) oA1;
    }

    /** R(ILjava/lang/Object;)V */
    public static void R(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).K0(arg1, arg2);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).i0(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** a(ILjava/util/List;Z)V */
    public static void a(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == 0) { block = 7; continue; }
                case 1:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    i1 = 2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).L0(arg1, i1);
                    arg1 = i0;
                    arg3 = arg1;
                case 2:
                    i1 = ((api.java.util.List) arg2).size();
                    if (arg1 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.List) arg2).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    i1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.r(Float.intBitsToFloat(i1));
                    arg3 = arg3 + i1;
                    arg1 = arg1 + 1;
                    block = 2; continue;
                case 4:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).N0(arg3);
                case 5:
                    arg1 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg1) { block = 9; continue; }
                case 6:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    oA3 = ((api.java.util.List) arg2).get(i0);
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Float.class);
                    arg3 = Float.floatToRawIntBits(((api.java.lang.Float) oA3).floatValue());
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).s0(Float.intBitsToFloat(arg3));
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    arg3 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg3) { block = 9; continue; }
                case 8:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    o1 = ((api.java.util.List) arg2).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).r0(arg1, Float.intBitsToFloat(i1));
                    i0 = i0 + 1;
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** b(II)V */
    public static void b(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).M0(arg1, arg2);
        return;
    }

    /** c(ILjava/lang/Object;)V */
    public static void c(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.com.google.crypto.tink.shaded.protobuf.ByteString ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).B0(arg1, arg2);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).A0(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** d(II)V */
    public static void d(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).n0(arg1, arg2);
        return;
    }

    /** e(ID)V */
    public static void e(Object self, int arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).j0(arg1, Double.longBitsToDouble(bits2));
        return;
    }

    /** f(ILjava/util/List;Z)V */
    public static void f(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == 0) { block = 7; continue; }
                case 1:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    i1 = 2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).L0(arg1, i1);
                    arg1 = i0;
                    arg3 = arg1;
                case 2:
                    i1 = ((api.java.util.List) arg2).size();
                    if (arg1 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.List) arg2).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) o1).longValue();
                    i1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.M(l1);
                    arg3 = arg3 + i1;
                    arg1 = arg1 + 1;
                    block = 2; continue;
                case 4:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).N0(arg3);
                case 5:
                    arg1 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg1) { block = 9; continue; }
                case 6:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    oA3 = ((api.java.util.List) arg2).get(i0);
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) oA3).longValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).F0(l1);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    arg3 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg3) { block = 9; continue; }
                case 8:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    o1 = ((api.java.util.List) arg2).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) o1).longValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).E0(arg1, l1);
                    i0 = i0 + 1;
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** g(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/h0;)V */
    public static void g(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).z0(arg1, arg2, arg3);
        return;
    }

    /** h(ILjava/util/List;Z)V */
    public static void h(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == 0) { block = 7; continue; }
                case 1:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    i1 = 2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).L0(arg1, i1);
                    arg1 = i0;
                    arg3 = arg1;
                case 2:
                    i1 = ((api.java.util.List) arg2).size();
                    if (arg1 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.List) arg2).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) o1).longValue();
                    i1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.X(l1);
                    arg3 = arg3 + i1;
                    arg1 = arg1 + 1;
                    block = 2; continue;
                case 4:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).N0(arg3);
                case 5:
                    arg1 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg1) { block = 9; continue; }
                case 6:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    oA3 = ((api.java.util.List) arg2).get(i0);
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) oA3).longValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).P0(l1);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    arg3 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg3) { block = 9; continue; }
                case 8:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    o1 = ((api.java.util.List) arg2).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) o1).longValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).O0(arg1, l1);
                    i0 = i0 + 1;
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** i(ILcom/google/crypto/tink/shaded/protobuf/K$a;Ljava/util/Map;)V */
    public static void i(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).b0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).Q(arg1, arg2, arg3);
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
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    i2 = 2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o1).L0(arg1, i2);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    o2 = ((api.java.util.Map$Entry) o0).getKey();
                    o3 = ((api.java.util.Map$Entry) o0).getValue();
                    i2 = api.com.google.crypto.tink.shaded.protobuf.MapEntryLite.b(arg2, o2, o3);
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o1).N0(i2);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    o2 = ((api.java.util.Map$Entry) o0).getKey();
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    api.com.google.crypto.tink.shaded.protobuf.MapEntryLite.d(o1, arg2, o2, o0);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** j(IJ)V */
    public static void j(Object self, int arg1, long arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).p0(arg1, arg2);
        return;
    }

    /** k()Lcom/google/crypto/tink/shaded/protobuf/v0$a; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.Writer$a.ASCENDING;
        return o0;
    }

    /** l(ILjava/util/List;)V */
    public static void l(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.com.google.crypto.tink.shaded.protobuf.LazyStringList ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.LazyStringList.class);
                case 2:
                    i2 = ((api.java.util.List) arg2).size();
                    if (i1 >= i2) { block = 6; continue; }
                case 3:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringList) o0).D0(i1);
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).R(arg1, o2);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    i0 = ((api.java.util.List) arg2).size();
                    if (i1 >= i0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    o2 = ((api.java.util.List) arg2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).K0(arg1, o2);
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }

    /** m(ILjava/lang/String;)V */
    public static void m(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).K0(arg1, arg2);
        return;
    }

    /** n(IJ)V */
    public static void n(Object self, int arg1, long arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).O0(arg1, arg2);
        return;
    }

    /** o(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/h0;)V */
    public static void o(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).t0(arg1, arg2, arg3);
        return;
    }

    /** p(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/h0;)V */
    public static void p(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.List) arg2).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.List) arg2).get(i0);
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).o(arg1, o1, arg3);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** q(ILjava/util/List;Z)V */
    public static void q(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == 0) { block = 7; continue; }
                case 1:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    i1 = 2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).L0(arg1, i1);
                    arg1 = i0;
                    arg3 = arg1;
                case 2:
                    i1 = ((api.java.util.List) arg2).size();
                    if (arg1 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.List) arg2).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    i1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.w(i1);
                    arg3 = arg3 + i1;
                    arg1 = arg1 + 1;
                    block = 2; continue;
                case 4:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).N0(arg3);
                case 5:
                    arg1 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg1) { block = 9; continue; }
                case 6:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    oA3 = ((api.java.util.List) arg2).get(i0);
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Integer.class);
                    arg3 = ((api.java.lang.Integer) oA3).intValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).w0(arg3);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    arg3 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg3) { block = 9; continue; }
                case 8:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    o1 = ((api.java.util.List) arg2).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).v0(arg1, i1);
                    i0 = i0 + 1;
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** r(IJ)V */
    public static void r(Object self, int arg1, long arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).x0(arg1, arg2);
        return;
    }

    /** s(IZ)V */
    public static void s(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).g0(arg1, arg2);
        return;
    }

    /** t(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/h0;)V */
    public static void t(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.List) arg2).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.List) arg2).get(i0);
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).g(arg1, o1, arg3);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** u(II)V */
    public static void u(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).C0(arg1, arg2);
        return;
    }

    /** v(I)V */
    public static void v(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        i1 = 3;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).L0(arg1, i1);
        return;
    }

    /** w(II)V */
    public static void w(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).v0(arg1, arg2);
        return;
    }

    /** x(ILjava/util/List;Z)V */
    public static void x(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == 0) { block = 7; continue; }
                case 1:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    i1 = 2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).L0(arg1, i1);
                    arg1 = i0;
                    arg3 = arg1;
                case 2:
                    i1 = ((api.java.util.List) arg2).size();
                    if (arg1 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.List) arg2).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) o1).longValue();
                    i1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.p(l1);
                    arg3 = arg3 + i1;
                    arg1 = arg1 + 1;
                    block = 2; continue;
                case 4:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).N0(arg3);
                case 5:
                    arg1 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg1) { block = 9; continue; }
                case 6:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    oA3 = ((api.java.util.List) arg2).get(i0);
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) oA3).longValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).q0(l1);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    arg3 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg3) { block = 9; continue; }
                case 8:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    o1 = ((api.java.util.List) arg2).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) o1).longValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).p0(arg1, l1);
                    i0 = i0 + 1;
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** y(ILjava/util/List;Z)V */
    public static void y(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == 0) { block = 7; continue; }
                case 1:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    i1 = 2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).L0(arg1, i1);
                    arg1 = i0;
                    arg3 = arg1;
                case 2:
                    i1 = ((api.java.util.List) arg2).size();
                    if (arg1 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.List) arg2).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    i1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.K(i1);
                    arg3 = arg3 + i1;
                    arg1 = arg1 + 1;
                    block = 2; continue;
                case 4:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).N0(arg3);
                case 5:
                    arg1 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg1) { block = 9; continue; }
                case 6:
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    oA3 = ((api.java.util.List) arg2).get(i0);
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Integer.class);
                    arg3 = ((api.java.lang.Integer) oA3).intValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA1).D0(arg3);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    arg3 = ((api.java.util.List) arg2).size();
                    if (i0 >= arg3) { block = 9; continue; }
                case 8:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
                    o1 = ((api.java.util.List) arg2).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) oA3).C0(arg1, i1);
                    i0 = i0 + 1;
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** z(IJ)V */
    public static void z(Object self, int arg1, long arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter) self).a;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o0).E0(arg1, arg2);
        return;
    }
}
