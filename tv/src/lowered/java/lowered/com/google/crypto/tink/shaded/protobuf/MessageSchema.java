package lowered.com.google.crypto.tink.shaded.protobuf;

/** MessageSchema.java (com.google.crypto.tink.shaded.protobuf.V) */
public final class MessageSchema {
    /** [I */
    public static int[] r;
    /** Lsun/misc/Unsafe; */
    public static Object s;
    /** [I */
    public int[] a;
    /** [Ljava/lang/Object; */
    public Object[] b;
    public int c;
    public int d;
    /** Lcom/google/crypto/tink/shaded/protobuf/S; */
    public Object e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    /** [I */
    public int[] j;
    public int k;
    public int l;
    /** Lcom/google/crypto/tink/shaded/protobuf/X; */
    public Object m;
    /** Lcom/google/crypto/tink/shaded/protobuf/H; */
    public Object n;
    /** Lcom/google/crypto/tink/shaded/protobuf/o0; */
    public Object o;
    /** Lcom/google/crypto/tink/shaded/protobuf/q; */
    public Object p;
    /** Lcom/google/crypto/tink/shaded/protobuf/M; */
    public Object q;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new int[i0];
        api.com.google.crypto.tink.shaded.protobuf.MessageSchema.r = o0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.D();
        api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s = o0;
        return;
    }

    /** <init>([I[Ljava/lang/Object;IILcom/google/crypto/tink/shaded/protobuf/S;ZZ[IIILcom/google/crypto/tink/shaded/protobuf/X;Lcom/google/crypto/tink/shaded/protobuf/H;Lcom/google/crypto/tink/shaded/protobuf/o0;Lcom/google/crypto/tink/shaded/protobuf/q;Lcom/google/crypto/tink/shaded/protobuf/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5, int arg6, int arg7, Object arg8, int arg9, int arg10, Object arg11, Object arg12, Object arg13, Object arg14, Object arg15) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).a = arg1;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).b = arg2;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).c = arg3;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).d = arg4;
                    iA1 = (arg5 instanceof api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite ? 1 : 0);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).g = iA1;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).h = arg6;
                    if (arg14 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) arg14).e(arg5);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).f = iA1;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).i = arg7;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).j = arg8;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).k = arg9;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).l = arg10;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).m = arg11;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).n = arg12;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).o = arg13;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).p = arg14;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).e = arg5;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).q = arg15;
                    return;
            }
        }
    }

    /** A(Ljava/lang/Object;J)I */
    public static int A(Object arg1, long arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, arg2);
        return iA0;
    }

    /** B(I)Z */
    public static int B(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x20000000;
                    arg1 = arg1 & i0;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA0 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** E(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/h0;)Z */
    public static int E(Object arg1, int arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        long l0 = 0L;
        l0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(arg2);
        arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l0);
        iA0 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg3).c(arg1);
        return iA0;
    }

    /** H(Ljava/lang/Object;)Z */
    public static int H(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class);
                    iA0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) arg1).E();
                    return iA0;
                case 4:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** K(I)Z */
    public static int K(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x10000000;
                    arg1 = arg1 & i0;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA0 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** L(Ljava/lang/Object;J)Ljava/util/List; */
    public static Object L(Object arg1, long arg2) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        return arg1;
    }

    /** M(Ljava/lang/Object;J)J */
    public static long M(Object arg1, long arg2) throws Throwable {
        long lA0 = 0L;
        lA0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg1, arg2);
        return lA0;
    }

    /** U(Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/P;Lcom/google/crypto/tink/shaded/protobuf/X;Lcom/google/crypto/tink/shaded/protobuf/H;Lcom/google/crypto/tink/shaded/protobuf/o0;Lcom/google/crypto/tink/shaded/protobuf/q;Lcom/google/crypto/tink/shaded/protobuf/M;)Lcom/google/crypto/tink/shaded/protobuf/V; */
    public static Object U(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = (arg2 instanceof api.com.google.crypto.tink.shaded.protobuf.RawMessageInfo ? 1 : 0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.RawMessageInfo.class);
                    o1 = arg3;
                    o2 = arg4;
                    o3 = arg5;
                    o4 = arg6;
                    o5 = arg7;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.W(o0, o1, o2, o3, o4, o5);
                    return arg1;
                case 2:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.StructuralMessageInfo.class);
                    o1 = arg3;
                    o2 = arg4;
                    o3 = arg5;
                    o4 = arg6;
                    o5 = arg7;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.V(o0, o1, o2, o3, o4, o5);
                    return arg1;
            }
        }
    }

    /** V(Lcom/google/crypto/tink/shaded/protobuf/l0;Lcom/google/crypto/tink/shaded/protobuf/X;Lcom/google/crypto/tink/shaded/protobuf/H;Lcom/google/crypto/tink/shaded/protobuf/o0;Lcom/google/crypto/tink/shaded/protobuf/q;Lcom/google/crypto/tink/shaded/protobuf/M;)Lcom/google/crypto/tink/shaded/protobuf/V; */
    public static Object V(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o11 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.StructuralMessageInfo) arg1).c();
                    o1 = api.com.google.crypto.tink.shaded.protobuf.ProtoSyntax.PROTO3;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    i9 = i0;
                    block = 3; continue;
                case 2:
                    i9 = i2;
                case 3:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.StructuralMessageInfo) arg1).e();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                    if (i1 != 0) { block = 11; continue; }
                case 4:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i4 = i1 * 3;
                    o4 = new int[i4];
                    i1 = i1 * 2;
                    o5 = new api.java.lang.Object[i1];
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 > 0) { block = 10; continue; }
                case 5:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.StructuralMessageInfo) arg1).d();
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.r;
                case 7:
                    i6 = java.lang.reflect.Array.getLength(o0);
                    if (i6 > 0) { block = 9; continue; }
                case 8:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.r;
                    o3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.r;
                    i6 = java.lang.reflect.Array.getLength(o1);
                    i7 = java.lang.reflect.Array.getLength(o0);
                    i6 = i6 + i7;
                    i7 = java.lang.reflect.Array.getLength(o3);
                    i6 = i6 + i7;
                    o11 = new int[i6];
                    i6 = java.lang.reflect.Array.getLength(o1);
                    api.java.lang.System.arraycopy(o1, i2, o11, i2, i6);
                    i6 = java.lang.reflect.Array.getLength(o1);
                    i7 = java.lang.reflect.Array.getLength(o0);
                    api.java.lang.System.arraycopy(o0, i2, o11, i6, i7);
                    i6 = java.lang.reflect.Array.getLength(o1);
                    i7 = java.lang.reflect.Array.getLength(o0);
                    i6 = i6 + i7;
                    i7 = java.lang.reflect.Array.getLength(o3);
                    api.java.lang.System.arraycopy(o3, i2, o11, i6, i7);
                    o2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.$allocate();
                    o8 = ((api.com.google.crypto.tink.shaded.protobuf.StructuralMessageInfo) arg1).b();
                    i12 = java.lang.reflect.Array.getLength(o1);
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i13 = i1 + i0;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i10 = 1;
                    o3 = o2;
                    o14 = arg2;
                    o15 = arg3;
                    o16 = arg4;
                    o17 = arg5;
                    o18 = arg6;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o3).$init(o4, o5, i6, i7, o8, i9, i10, o11, i12, i13, o14, o15, o16, o17, o18);
                    return o2;
                case 9:
                    o0 = ((Object[]) o0)[i2];
                    throw (Throwable) o3;
                case 10:
                    o0 = ((Object[]) o0)[i2];
                    throw (Throwable) o3;
                case 11:
                    o0 = ((Object[]) o0)[i2];
                    throw (Throwable) o3;
            }
        }
    }

    /** W(Lcom/google/crypto/tink/shaded/protobuf/f0;Lcom/google/crypto/tink/shaded/protobuf/X;Lcom/google/crypto/tink/shaded/protobuf/H;Lcom/google/crypto/tink/shaded/protobuf/o0;Lcom/google/crypto/tink/shaded/protobuf/q;Lcom/google/crypto/tink/shaded/protobuf/M;)Lcom/google/crypto/tink/shaded/protobuf/V; */
    public static Object W(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o21 = null, o29 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i30 = 0, i31 = 0, i32 = 0;
        long l8 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.RawMessageInfo) arg1).c();
                    o1 = api.com.google.crypto.tink.shaded.protobuf.ProtoSyntax.PROTO3;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i10 = 1;
                    block = 3; continue;
                case 2:
                    i10 = i2;
                case 3:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.RawMessageInfo) arg1).e();
                    i1 = ((api.java.lang.String) o0).length();
                    i4 = ((api.java.lang.String) o0).charAt(i2);
                    i5 = 55296;
                    if (i4 < i5) { block = 7; continue; }
                case 4:
                    i4 = 1;
                case 5:
                    i6 = i4 + 1;
                    i4 = ((api.java.lang.String) o0).charAt(i4);
                    if (i4 < i5) { block = 8; continue; }
                case 6:
                    i4 = i6;
                    block = 5; continue;
                case 7:
                    i6 = 1;
                case 8:
                    i4 = i6 + 1;
                    i6 = ((api.java.lang.String) o0).charAt(i6);
                    if (i6 < i5) { block = 13; continue; }
                case 9:
                    i6 = i6 & 8191;
                    i8 = 13;
                case 10:
                    i9 = i4 + 1;
                    i4 = ((api.java.lang.String) o0).charAt(i4);
                    if (i4 < i5) { block = 12; continue; }
                case 11:
                    i4 = i4 & 8191;
                    i4 = i4 << i8;
                    i6 = i6 | i4;
                    i8 = i8 + 13;
                    i4 = i9;
                    block = 10; continue;
                case 12:
                    i4 = i4 << i8;
                    i6 = i6 | i4;
                    i4 = i9;
                case 13:
                    if (i6 != 0) { block = 15; continue; }
                case 14:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.r;
                    i8 = i2;
                    i9 = i8;
                    i11 = i9;
                    i12 = i11;
                    i14 = i12;
                    i16 = i14;
                    o13 = o6;
                    i6 = i16;
                    block = 56; continue;
                case 15:
                    i6 = i4 + 1;
                    i4 = ((api.java.lang.String) o0).charAt(i4);
                    if (i4 < i5) { block = 20; continue; }
                case 16:
                    i4 = i4 & 8191;
                    i8 = 13;
                case 17:
                    i9 = i6 + 1;
                    i6 = ((api.java.lang.String) o0).charAt(i6);
                    if (i6 < i5) { block = 19; continue; }
                case 18:
                    i6 = i6 & 8191;
                    i6 = i6 << i8;
                    i4 = i4 | i6;
                    i8 = i8 + 13;
                    i6 = i9;
                    block = 17; continue;
                case 19:
                    i6 = i6 << i8;
                    i4 = i4 | i6;
                    i6 = i9;
                case 20:
                    i8 = i6 + 1;
                    i6 = ((api.java.lang.String) o0).charAt(i6);
                    if (i6 < i5) { block = 25; continue; }
                case 21:
                    i6 = i6 & 8191;
                    i9 = 13;
                case 22:
                    i11 = i8 + 1;
                    i8 = ((api.java.lang.String) o0).charAt(i8);
                    if (i8 < i5) { block = 24; continue; }
                case 23:
                    i8 = i8 & 8191;
                    i8 = i8 << i9;
                    i6 = i6 | i8;
                    i9 = i9 + 13;
                    i8 = i11;
                    block = 22; continue;
                case 24:
                    i8 = i8 << i9;
                    i6 = i6 | i8;
                    i8 = i11;
                case 25:
                    i9 = i8 + 1;
                    i8 = ((api.java.lang.String) o0).charAt(i8);
                    if (i8 < i5) { block = 30; continue; }
                case 26:
                    i8 = i8 & 8191;
                    i11 = 13;
                case 27:
                    i12 = i9 + 1;
                    i9 = ((api.java.lang.String) o0).charAt(i9);
                    if (i9 < i5) { block = 29; continue; }
                case 28:
                    i9 = i9 & 8191;
                    i9 = i9 << i11;
                    i8 = i8 | i9;
                    i11 = i11 + 13;
                    i9 = i12;
                    block = 27; continue;
                case 29:
                    i9 = i9 << i11;
                    i8 = i8 | i9;
                    i9 = i12;
                case 30:
                    i11 = i9 + 1;
                    i9 = ((api.java.lang.String) o0).charAt(i9);
                    if (i9 < i5) { block = 35; continue; }
                case 31:
                    i9 = i9 & 8191;
                    i12 = 13;
                case 32:
                    i13 = i11 + 1;
                    i11 = ((api.java.lang.String) o0).charAt(i11);
                    if (i11 < i5) { block = 34; continue; }
                case 33:
                    i11 = i11 & 8191;
                    i11 = i11 << i12;
                    i9 = i9 | i11;
                    i12 = i12 + 13;
                    i11 = i13;
                    block = 32; continue;
                case 34:
                    i11 = i11 << i12;
                    i9 = i9 | i11;
                    i11 = i13;
                case 35:
                    i12 = i11 + 1;
                    i11 = ((api.java.lang.String) o0).charAt(i11);
                    if (i11 < i5) { block = 40; continue; }
                case 36:
                    i11 = i11 & 8191;
                    i13 = 13;
                case 37:
                    i14 = i12 + 1;
                    i12 = ((api.java.lang.String) o0).charAt(i12);
                    if (i12 < i5) { block = 39; continue; }
                case 38:
                    i12 = i12 & 8191;
                    i12 = i12 << i13;
                    i11 = i11 | i12;
                    i13 = i13 + 13;
                    i12 = i14;
                    block = 37; continue;
                case 39:
                    i12 = i12 << i13;
                    i11 = i11 | i12;
                    i12 = i14;
                case 40:
                    i13 = i12 + 1;
                    i12 = ((api.java.lang.String) o0).charAt(i12);
                    if (i12 < i5) { block = 45; continue; }
                case 41:
                    i12 = i12 & 8191;
                    i14 = 13;
                case 42:
                    i15 = i13 + 1;
                    i13 = ((api.java.lang.String) o0).charAt(i13);
                    if (i13 < i5) { block = 44; continue; }
                case 43:
                    i13 = i13 & 8191;
                    i13 = i13 << i14;
                    i12 = i12 | i13;
                    i14 = i14 + 13;
                    i13 = i15;
                    block = 42; continue;
                case 44:
                    i13 = i13 << i14;
                    i12 = i12 | i13;
                    i13 = i15;
                case 45:
                    i14 = i13 + 1;
                    i13 = ((api.java.lang.String) o0).charAt(i13);
                    if (i13 < i5) { block = 50; continue; }
                case 46:
                    i13 = i13 & 8191;
                    i15 = 13;
                case 47:
                    i16 = i14 + 1;
                    i14 = ((api.java.lang.String) o0).charAt(i14);
                    if (i14 < i5) { block = 49; continue; }
                case 48:
                    i14 = i14 & 8191;
                    i14 = i14 << i15;
                    i13 = i13 | i14;
                    i15 = i15 + 13;
                    i14 = i16;
                    block = 47; continue;
                case 49:
                    i14 = i14 << i15;
                    i13 = i13 | i14;
                    i14 = i16;
                case 50:
                    i15 = i14 + 1;
                    i14 = ((api.java.lang.String) o0).charAt(i14);
                    if (i14 < i5) { block = 55; continue; }
                case 51:
                    i14 = i14 & 8191;
                    i16 = 13;
                case 52:
                    i17 = i15 + 1;
                    i15 = ((api.java.lang.String) o0).charAt(i15);
                    if (i15 < i5) { block = 54; continue; }
                case 53:
                    i15 = i15 & 8191;
                    i15 = i15 << i16;
                    i14 = i14 | i15;
                    i16 = i16 + 13;
                    i15 = i17;
                    block = 52; continue;
                case 54:
                    i15 = i15 << i16;
                    i14 = i14 | i15;
                    i15 = i17;
                case 55:
                    i16 = i14 + i12;
                    i13 = i16 + i13;
                    o13 = new int[i13];
                    i16 = i4 * 2;
                    i16 = i16 + i6;
                    i6 = i4;
                    i4 = i15;
                case 56:
                    o15 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s;
                    o17 = ((api.com.google.crypto.tink.shaded.protobuf.RawMessageInfo) arg1).d();
                    o18 = ((api.com.google.crypto.tink.shaded.protobuf.RawMessageInfo) arg1).b();
                    o2 = ((api.java.lang.Object) o18).$getClass();
                    i7 = i11 * 3;
                    o7 = new int[i7];
                    i11 = i11 * 2;
                    o11 = new api.java.lang.Object[i11];
                    i20 = i14 + i12;
                    i22 = i14;
                    i23 = i20;
                    i12 = 0;
                    o12 = null;
                    i21 = 0;
                    o21 = null;
                case 57:
                    if (i4 >= i1) { block = 140; continue; }
                case 58:
                    i24 = i4 + 1;
                    i4 = ((api.java.lang.String) o0).charAt(i4);
                    if (i4 < i5) { block = 63; continue; }
                case 59:
                    i4 = i4 & 8191;
                    i3 = i24;
                    i24 = 13;
                case 60:
                    i26 = i3 + 1;
                    i3 = ((api.java.lang.String) o0).charAt(i3);
                    if (i3 < i5) { block = 62; continue; }
                case 61:
                    i3 = i3 & 8191;
                    i3 = i3 << i24;
                    i4 = i4 | i3;
                    i24 = i24 + 13;
                    i3 = i26;
                    block = 60; continue;
                case 62:
                    i3 = i3 << i24;
                    i4 = i4 | i3;
                    i3 = i26;
                    block = 64; continue;
                case 63:
                    i3 = i24;
                case 64:
                    i24 = i3 + 1;
                    i3 = ((api.java.lang.String) o0).charAt(i3);
                    if (i3 < i5) { block = 69; continue; }
                case 65:
                    i3 = i3 & 8191;
                    i5 = i24;
                    i24 = 13;
                case 66:
                    i27 = i5 + 1;
                    i5 = ((api.java.lang.String) o0).charAt(i5);
                    i28 = i1;
                    i1 = 55296;
                    if (i5 < i1) { block = 68; continue; }
                case 67:
                    i1 = i5 & 8191;
                    i1 = i1 << i24;
                    i3 = i3 | i1;
                    i24 = i24 + 13;
                    i5 = i27;
                    i1 = i28;
                    block = 66; continue;
                case 68:
                    i1 = i5 << i24;
                    i3 = i3 | i1;
                    i1 = i27;
                    block = 70; continue;
                case 69:
                    i28 = i1;
                    i1 = i24;
                case 70:
                    i5 = i3 & 255;
                    i24 = i14;
                    i14 = i3 & 1024;
                    if (i14 == 0) { block = 72; continue; }
                case 71:
                    i14 = i12 + 1;
                    ((int[]) o13)[i12] = i21;
                    i12 = i14;
                case 72:
                    i14 = 51;
                    i30 = i12;
                    if (i5 < i14) { block = 95; continue; }
                case 73:
                    i14 = i1 + 1;
                    i1 = ((api.java.lang.String) o0).charAt(i1);
                    i12 = 55296;
                    if (i1 < i12) { block = 78; continue; }
                case 74:
                    i1 = i1 & 8191;
                    i31 = 13;
                case 75:
                    i32 = i14 + 1;
                    i14 = ((api.java.lang.String) o0).charAt(i14);
                    if (i14 < i12) { block = 77; continue; }
                case 76:
                    i12 = i14 & 8191;
                    i12 = i12 << i31;
                    i1 = i1 | i12;
                    i31 = i31 + 13;
                    i14 = i32;
                    i12 = 55296;
                    block = 75; continue;
                case 77:
                    i12 = i14 << i31;
                    i1 = i1 | i12;
                    i14 = i32;
                case 78:
                    i12 = i5 + -51;
                    i31 = i14;
                    i14 = 9;
                    if (i12 == i14) { block = 85; continue; }
                case 79:
                    i14 = 17;
                    if (i12 != i14) { block = 81; continue; }
                case 80:
                    block = 85; continue;
                case 81:
                    i14 = 12;
                    if (i12 != i14) { block = 86; continue; }
                case 82:
                    if (i10 != 0) { block = 86; continue; }
                case 83:
                    i12 = i21 / 3;
                    i12 = i12 * 2;
                    i14 = 1;
                    i12 = i12 + i14;
                    i14 = i16 + 1;
                    o16 = ((Object[]) o17)[i16];
                    ((Object[]) o11)[i12] = o16;
                case 84:
                    i16 = i14;
                    block = 86; continue;
                case 85:
                    i12 = i21 / 3;
                    i12 = i12 * 2;
                    i14 = 1;
                    i12 = i12 + i14;
                    i14 = i16 + 1;
                    o16 = ((Object[]) o17)[i16];
                    ((Object[]) o11)[i12] = o16;
                    block = 84; continue;
                case 86:
                    i1 = i1 * 2;
                    o12 = ((Object[]) o17)[i1];
                    i14 = (o12 instanceof api.java.lang.reflect.Field ? 1 : 0);
                    if (i14 == 0) { block = 89; continue; }
                case 87:
                    o12 = bridge.Runtime.cast(o12, api.java.lang.reflect.Field.class);
                case 88:
                    i14 = i8;
                    i32 = i9;
                    block = 90; continue;
                case 89:
                    o12 = bridge.Runtime.cast(o12, api.java.lang.String.class);
                    o12 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.q0(o2, o12);
                    ((Object[]) o17)[i1] = o12;
                    block = 88; continue;
                case 90:
                    l8 = ((api.sun.misc.Unsafe) o15).objectFieldOffset(o12);
                    i8 = (int) l8;
                    i1 = i1 + 1;
                    o9 = ((Object[]) o17)[i1];
                    i12 = (o9 instanceof api.java.lang.reflect.Field ? 1 : 0);
                    if (i12 == 0) { block = 93; continue; }
                case 91:
                    o9 = bridge.Runtime.cast(o9, api.java.lang.reflect.Field.class);
                case 92:
                    i1 = i8;
                    block = 94; continue;
                case 93:
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    o9 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.q0(o2, o9);
                    ((Object[]) o17)[i1] = o9;
                    block = 92; continue;
                case 94:
                    l8 = ((api.sun.misc.Unsafe) o15).objectFieldOffset(o9);
                    i8 = (int) l8;
                    o29 = o0;
                    i9 = i8;
                    i0 = i10;
                    i27 = i31;
                    i25 = 1;
                    i8 = i1;
                    i1 = 0;
                    o1 = null;
                    block = 133; continue;
                case 95:
                    i14 = i8;
                    i32 = i9;
                    i8 = i16 + 1;
                    o9 = ((Object[]) o17)[i16];
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    o9 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.q0(o2, o9);
                    i12 = 9;
                    if (i5 == i12) { block = 97; continue; }
                case 96:
                    i12 = 17;
                    if (i5 != i12) { block = 98; continue; }
                case 97:
                    i25 = 1;
                    block = 115; continue;
                case 98:
                    i12 = 27;
                    if (i5 == i12) { block = 100; continue; }
                case 99:
                    i12 = 49;
                    if (i5 != i12) { block = 101; continue; }
                case 100:
                    i25 = 1;
                    block = 114; continue;
                case 101:
                    i12 = 12;
                    if (i5 == i12) { block = 111; continue; }
                case 102:
                    i12 = 30;
                    if (i5 == i12) { block = 111; continue; }
                case 103:
                    i12 = 44;
                    if (i5 != i12) { block = 105; continue; }
                case 104:
                    block = 111; continue;
                case 105:
                    i12 = 50;
                    if (i5 != i12) { block = 108; continue; }
                case 106:
                    i12 = i22 + 1;
                    ((int[]) o13)[i22] = i21;
                    i22 = i21 / 3;
                    i22 = i22 * 2;
                    i27 = i16 + 2;
                    o8 = ((Object[]) o17)[i8];
                    ((Object[]) o11)[i22] = o8;
                    i8 = i3 & 2048;
                    if (i8 == 0) { block = 110; continue; }
                case 107:
                    i22 = i22 + 1;
                    i8 = i16 + 3;
                    o16 = ((Object[]) o17)[i27];
                    ((Object[]) o11)[i22] = o16;
                    i22 = i12;
                case 108:
                    i25 = 1;
                case 109:
                    i12 = i8;
                    block = 116; continue;
                case 110:
                    i22 = i12;
                    i12 = i27;
                    i25 = 1;
                    block = 116; continue;
                case 111:
                    if (i10 != 0) { block = 108; continue; }
                case 112:
                    i12 = i21 / 3;
                    i12 = i12 * 2;
                    i25 = 1;
                    i12 = i12 + 1;
                    i16 = i16 + 2;
                    o8 = ((Object[]) o17)[i8];
                    ((Object[]) o11)[i12] = o8;
                case 113:
                    i12 = i16;
                    block = 116; continue;
                case 114:
                    i12 = i21 / 3;
                    i12 = i12 * 2;
                    i12 = i12 + 1;
                    i16 = i16 + 2;
                    o8 = ((Object[]) o17)[i8];
                    ((Object[]) o11)[i12] = o8;
                    block = 113; continue;
                case 115:
                    i12 = i21 / 3;
                    i12 = i12 * 2;
                    i12 = i12 + 1;
                    o16 = ((api.java.lang.reflect.Field) o9).getType();
                    ((Object[]) o11)[i12] = o16;
                    block = 109; continue;
                case 116:
                    l8 = ((api.sun.misc.Unsafe) o15).objectFieldOffset(o9);
                    i8 = (int) l8;
                    i9 = i3 & 4096;
                    i16 = i12;
                    i12 = 4096;
                    if (i9 != i12) { block = 129; continue; }
                case 117:
                    i9 = 17;
                    if (i5 > i9) { block = 129; continue; }
                case 118:
                    i9 = i1 + 1;
                    i1 = ((api.java.lang.String) o0).charAt(i1);
                    i12 = 55296;
                    if (i1 < i12) { block = 123; continue; }
                case 119:
                    i1 = i1 & 8191;
                    i26 = 13;
                case 120:
                    i27 = i9 + 1;
                    i9 = ((api.java.lang.String) o0).charAt(i9);
                    if (i9 < i12) { block = 122; continue; }
                case 121:
                    i9 = i9 & 8191;
                    i9 = i9 << i26;
                    i1 = i1 | i9;
                    i26 = i26 + 13;
                    i9 = i27;
                    block = 120; continue;
                case 122:
                    i9 = i9 << i26;
                    i1 = i1 | i9;
                    block = 124; continue;
                case 123:
                    i27 = i9;
                case 124:
                    i9 = i6 * 2;
                    i26 = i1 / 32;
                    i9 = i9 + i26;
                    o12 = ((Object[]) o17)[i9];
                    o29 = o0;
                    i0 = (o12 instanceof api.java.lang.reflect.Field ? 1 : 0);
                    if (i0 == 0) { block = 127; continue; }
                case 125:
                    o12 = bridge.Runtime.cast(o12, api.java.lang.reflect.Field.class);
                case 126:
                    i0 = i10;
                    block = 128; continue;
                case 127:
                    o12 = bridge.Runtime.cast(o12, api.java.lang.String.class);
                    o12 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.q0(o2, o12);
                    ((Object[]) o17)[i9] = o12;
                    block = 126; continue;
                case 128:
                    l9 = ((api.sun.misc.Unsafe) o15).objectFieldOffset(o12);
                    i9 = (int) l9;
                    i1 = i1 % 32;
                    block = 130; continue;
                case 129:
                    o29 = o0;
                    i0 = i10;
                    i9 = 0xfffff;
                    i27 = i1;
                    i1 = 0;
                    o1 = null;
                case 130:
                    i10 = 18;
                    if (i5 < i10) { block = 133; continue; }
                case 131:
                    i10 = 49;
                    if (i5 > i10) { block = 133; continue; }
                case 132:
                    i10 = i23 + 1;
                    ((int[]) o13)[i23] = i8;
                    i23 = i10;
                case 133:
                    i10 = i21 + 1;
                    ((int[]) o7)[i21] = i4;
                    i4 = i21 + 2;
                    i12 = i3 & 512;
                    if (i12 == 0) { block = 135; continue; }
                case 134:
                    i12 = 0x20000000;
                    block = 136; continue;
                case 135:
                    i12 = 0;
                    o12 = null;
                case 136:
                    i3 = i3 & 256;
                    if (i3 == 0) { block = 138; continue; }
                case 137:
                    i3 = 0x10000000;
                    block = 139; continue;
                case 138:
                    i3 = 0;
                    o3 = null;
                case 139:
                    i3 = i3 | i12;
                    i5 = i5 << 20;
                    i3 = i3 | i5;
                    i3 = i3 | i8;
                    ((int[]) o7)[i10] = i3;
                    i21 = i21 + 3;
                    i1 = i1 << 20;
                    i1 = i1 | i9;
                    ((int[]) o7)[i4] = i1;
                    i10 = i0;
                    i8 = i14;
                    i14 = i24;
                    i4 = i27;
                    i1 = i28;
                    o0 = o29;
                    i12 = i30;
                    i9 = i32;
                    i5 = 55296;
                    block = 57; continue;
                case 140:
                    i32 = i9;
                    i0 = i10;
                    i24 = i14;
                    i14 = i8;
                    o1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.$allocate();
                    o9 = ((api.com.google.crypto.tink.shaded.protobuf.RawMessageInfo) arg1).b();
                    i2 = 0;
                    o2 = null;
                    o4 = o1;
                    o5 = o7;
                    o6 = o11;
                    i7 = i14;
                    i8 = i32;
                    i11 = i2;
                    o12 = o13;
                    i13 = i24;
                    i14 = i20;
                    o15 = arg2;
                    o16 = arg3;
                    o17 = arg4;
                    o18 = arg5;
                    o19 = arg6;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o4).$init(o5, o6, i7, i8, o9, i10, i11, o12, i13, i14, o15, o16, o17, o18, o19);
                    return o1;
            }
        }
    }

    /** Y(I)J */
    public static long Y(int arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        i0 = 0xfffff;
        arg1 = arg1 & i0;
        l0 = (long) arg1;
        return l0;
    }

    /** Z(Ljava/lang/Object;J)Z */
    public static int Z(Object arg1, long arg2) throws Throwable {
        int iA0 = 0;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA0;
    }

    /** a0(Ljava/lang/Object;J)D */
    public static double a0(Object arg1, long arg2) throws Throwable {
        long lA0 = 0L;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
        lA0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
        return Double.longBitsToDouble(lA0);
    }

    /** b0(Ljava/lang/Object;J)F */
    public static float b0(Object arg1, long arg2) throws Throwable {
        int iA0 = 0;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
        iA0 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
        return Float.intBitsToFloat(iA0);
    }

    /** c0(Ljava/lang/Object;J)I */
    public static int c0(Object arg1, long arg2) throws Throwable {
        int iA0 = 0;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
        iA0 = ((api.java.lang.Integer) arg1).intValue();
        return iA0;
    }

    /** d0(Ljava/lang/Object;J)J */
    public static long d0(Object arg1, long arg2) throws Throwable {
        long lA0 = 0L;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Long.class);
        lA0 = ((api.java.lang.Long) arg1).longValue();
        return lA0;
    }

    /** l(Ljava/lang/Object;J)Z */
    public static int l(Object arg1, long arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.r(arg1, arg2);
        return iA0;
    }

    /** m(Ljava/lang/Object;)V */
    public static void m(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.H(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Mutating immutable message: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** o(Ljava/lang/Object;J)D */
    public static double o(Object arg1, long arg2) throws Throwable {
        long lA0 = 0L;
        lA0 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.x(arg1, arg2));
        return Double.longBitsToDouble(lA0);
    }

    /** q0(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field; */
    public static Object q0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredField(arg2);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.java.lang.Class) arg1).getDeclaredFields();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 7; continue; }
                case 4:
                    o3 = ((Object[]) o0)[i2];
                    o4 = ((api.java.lang.reflect.Field) o3).getName();
                    i4 = ((api.java.lang.String) arg2).$equals(o4);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    return o3;
                case 6:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 7:
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Field ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = " for ";
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = " not found. Known fields are ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = api.java.util.Arrays.$toString$2(o0);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.RuntimeException) o1).$init(arg1);
                    throw (Throwable) o1;
            }
        }
    }

    /** s(Ljava/lang/Object;J)F */
    public static float s(Object arg1, long arg2) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.y(arg1, arg2));
        return Float.intBitsToFloat(iA0);
    }

    /** w(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/p0; */
    public static Object w(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) arg1).unknownFields;
                    o1 = api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.c();
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.k();
                    ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) arg1).unknownFields = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** w0(I)I */
    public static int w0(int arg1) throws Throwable {
        int i0 = 0;
        i0 = 0xff00000;
        arg1 = arg1 & i0;
        arg1 = arg1 >>> 20;
        return arg1;
    }

    /** A0(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/v0;)V */
    public static void A0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        long l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).o;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).D0(o0, arg1, arg2);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).f;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).p;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o0).c(arg1);
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).m();
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).g();
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    block = 4; continue;
                case 3:
                    o0 = o1;
                    o2 = o0;
                case 4:
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).a;
                    i3 = java.lang.reflect.Array.getLength(o3);
                    i3 = i3 + -3;
                case 5:
                    if (i3 < 0) { block = 120; continue; }
                case 6:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).x0(i3);
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                case 7:
                    if (o2 == null) { block = 12; continue; }
                case 8:
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).p;
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o6).a(o2);
                    if (i6 <= i5) { block = 12; continue; }
                case 9:
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).p;
                    ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o6).j(arg2, o2);
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    block = 7; continue;
                case 11:
                    o2 = o1;
                    block = 7; continue;
                case 12:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.w0(i4);
                    i7 = 0;
                    o7 = null;
                    i8 = 1;
                    switch (i6) {
                        case 0: block = 117; continue;
                        case 1: block = 115; continue;
                        case 2: block = 113; continue;
                        case 3: block = 111; continue;
                        case 4: block = 109; continue;
                        case 5: block = 107; continue;
                        case 6: block = 105; continue;
                        case 7: block = 103; continue;
                        case 8: block = 101; continue;
                        case 9: block = 99; continue;
                        case 10: block = 97; continue;
                        case 11: block = 95; continue;
                        case 12: block = 93; continue;
                        case 13: block = 91; continue;
                        case 14: block = 89; continue;
                        case 15: block = 87; continue;
                        case 16: block = 85; continue;
                        case 17: block = 83; continue;
                        case 18: block = 82; continue;
                        case 19: block = 81; continue;
                        case 20: block = 80; continue;
                        case 21: block = 79; continue;
                        case 22: block = 78; continue;
                        case 23: block = 77; continue;
                        case 24: block = 76; continue;
                        case 25: block = 75; continue;
                        case 26: block = 74; continue;
                        case 27: block = 73; continue;
                        case 28: block = 72; continue;
                        case 29: block = 71; continue;
                        case 30: block = 70; continue;
                        case 31: block = 69; continue;
                        case 32: block = 68; continue;
                        case 33: block = 67; continue;
                        case 34: block = 66; continue;
                        case 35: block = 65; continue;
                        case 36: block = 64; continue;
                        case 37: block = 63; continue;
                        case 38: block = 62; continue;
                        case 39: block = 61; continue;
                        case 40: block = 60; continue;
                        case 41: block = 59; continue;
                        case 42: block = 58; continue;
                        case 43: block = 57; continue;
                        case 44: block = 56; continue;
                        case 45: block = 55; continue;
                        case 46: block = 54; continue;
                        case 47: block = 53; continue;
                        case 48: block = 52; continue;
                        case 49: block = 51; continue;
                        case 50: block = 50; continue;
                        case 51: block = 48; continue;
                        case 52: block = 46; continue;
                        case 53: block = 44; continue;
                        case 54: block = 42; continue;
                        case 55: block = 40; continue;
                        case 56: block = 38; continue;
                        case 57: block = 36; continue;
                        case 58: block = 34; continue;
                        case 59: block = 32; continue;
                        case 60: block = 30; continue;
                        case 61: block = 28; continue;
                        case 62: block = 26; continue;
                        case 63: block = 24; continue;
                        case 64: block = 22; continue;
                        case 65: block = 20; continue;
                        case 66: block = 18; continue;
                        case 67: block = 16; continue;
                        case 68: block = 14; continue;
                    }
                case 13:
                    block = 119; continue;
                case 14:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i5, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 15:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i3);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).o(i5, o4, o6);
                    block = 119; continue;
                case 16:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i5, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 17:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).F(i5, l6);
                    block = 119; continue;
                case 18:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i5, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 19:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).N(i5, i4);
                    block = 119; continue;
                case 20:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i5, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 21:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).z(i5, l6);
                    block = 119; continue;
                case 22:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i5, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 23:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).u(i5, i4);
                    block = 119; continue;
                case 24:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i5, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 25:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).J(i5, i4);
                    block = 119; continue;
                case 26:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i5, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 27:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).b(i5, i4);
                    block = 119; continue;
                case 28:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i5, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 29:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).C(i5, o4);
                    block = 119; continue;
                case 30:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i5, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 31:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i3);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).g(i5, o4, o6);
                    block = 119; continue;
                case 32:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i5, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 33:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C0(i5, o4, arg2);
                    block = 119; continue;
                case 34:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i5, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 35:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Z(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).s(i5, i4);
                    block = 119; continue;
                case 36:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i5, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 37:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).d(i5, i4);
                    block = 119; continue;
                case 38:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i5, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 39:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).j(i5, l6);
                    block = 119; continue;
                case 40:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i5, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 41:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).w(i5, i4);
                    block = 119; continue;
                case 42:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i5, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 43:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).n(i5, l6);
                    block = 119; continue;
                case 44:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i5, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 45:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).r(i5, l6);
                    block = 119; continue;
                case 46:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i5, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 47:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    i4 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.MessageSchema.b0(arg1, l6));
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).G(i5, Float.intBitsToFloat(i4));
                    block = 119; continue;
                case 48:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i5, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 49:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    l6 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.MessageSchema.a0(arg1, l6));
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).e(i5, Double.longBitsToDouble(l6));
                    block = 119; continue;
                case 50:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).B0(arg2, i5, o4, i3);
                    block = 119; continue;
                case 51:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i3);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.U(i5, o4, arg2, o6);
                    block = 119; continue;
                case 52:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.b0(i5, o4, arg2, i8);
                    block = 119; continue;
                case 53:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.a0(i5, o4, arg2, i8);
                    block = 119; continue;
                case 54:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Z(i5, o4, arg2, i8);
                    block = 119; continue;
                case 55:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Y(i5, o4, arg2, i8);
                    block = 119; continue;
                case 56:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Q(i5, o4, arg2, i8);
                    block = 119; continue;
                case 57:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.d0(i5, o4, arg2, i8);
                    block = 119; continue;
                case 58:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.N(i5, o4, arg2, i8);
                    block = 119; continue;
                case 59:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.R(i5, o4, arg2, i8);
                    block = 119; continue;
                case 60:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.S(i5, o4, arg2, i8);
                    block = 119; continue;
                case 61:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.V(i5, o4, arg2, i8);
                    block = 119; continue;
                case 62:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.e0(i5, o4, arg2, i8);
                    block = 119; continue;
                case 63:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.W(i5, o4, arg2, i8);
                    block = 119; continue;
                case 64:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.T(i5, o4, arg2, i8);
                    block = 119; continue;
                case 65:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.P(i5, o4, arg2, i8);
                    block = 119; continue;
                case 66:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.b0(i5, o4, arg2, i7);
                    block = 119; continue;
                case 67:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.a0(i5, o4, arg2, i7);
                    block = 119; continue;
                case 68:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Z(i5, o4, arg2, i7);
                    block = 119; continue;
                case 69:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Y(i5, o4, arg2, i7);
                    block = 119; continue;
                case 70:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Q(i5, o4, arg2, i7);
                    block = 119; continue;
                case 71:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.d0(i5, o4, arg2, i7);
                    block = 119; continue;
                case 72:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.O(i5, o4, arg2);
                    block = 119; continue;
                case 73:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i3);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.X(i5, o4, arg2, o6);
                    block = 119; continue;
                case 74:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.c0(i5, o4, arg2);
                    block = 119; continue;
                case 75:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.N(i5, o4, arg2, i7);
                    block = 119; continue;
                case 76:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.R(i5, o4, arg2, i7);
                    block = 119; continue;
                case 77:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.S(i5, o4, arg2, i7);
                    block = 119; continue;
                case 78:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.V(i5, o4, arg2, i7);
                    block = 119; continue;
                case 79:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.e0(i5, o4, arg2, i7);
                    block = 119; continue;
                case 80:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.W(i5, o4, arg2, i7);
                    block = 119; continue;
                case 81:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.T(i5, o4, arg2, i7);
                    block = 119; continue;
                case 82:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i3);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.P(i5, o4, arg2, i7);
                    block = 119; continue;
                case 83:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 84:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i3);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).o(i5, o4, o6);
                    block = 119; continue;
                case 85:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 86:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.M(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).F(i5, l6);
                    block = 119; continue;
                case 87:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 88:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.A(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).N(i5, i4);
                    block = 119; continue;
                case 89:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 90:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.M(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).z(i5, l6);
                    block = 119; continue;
                case 91:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 92:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.A(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).u(i5, i4);
                    block = 119; continue;
                case 93:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 94:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.A(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).J(i5, i4);
                    block = 119; continue;
                case 95:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 96:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.A(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).b(i5, i4);
                    block = 119; continue;
                case 97:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 98:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o4 = bridge.Runtime.cast(o4, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).C(i5, o4);
                    block = 119; continue;
                case 99:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 100:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i3);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).g(i5, o4, o6);
                    block = 119; continue;
                case 101:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 102:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    o4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C0(i5, o4, arg2);
                    block = 119; continue;
                case 103:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 104:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.l(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).s(i5, i4);
                    block = 119; continue;
                case 105:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 106:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.A(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).d(i5, i4);
                    block = 119; continue;
                case 107:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 108:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.M(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).j(i5, l6);
                    block = 119; continue;
                case 109:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 110:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.A(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).w(i5, i4);
                    block = 119; continue;
                case 111:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 112:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.M(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).n(i5, l6);
                    block = 119; continue;
                case 113:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 114:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.M(arg1, l6);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).r(i5, l6);
                    block = 119; continue;
                case 115:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 116:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    i4 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s(arg1, l6));
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).G(i5, Float.intBitsToFloat(i4));
                    block = 119; continue;
                case 117:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i3);
                    if (i6 == 0) { block = 119; continue; }
                case 118:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i4);
                    l6 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.MessageSchema.o(arg1, l6));
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).e(i5, Double.longBitsToDouble(l6));
                case 119:
                    i3 = i3 + -3;
                    block = 5; continue;
                case 120:
                    if (o2 == null) { block = 124; continue; }
                case 121:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).p;
                    ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) arg1).j(arg2, o2);
                    iA1 = ((api.java.util.Iterator) o0).hasNext();
                    if (iA1 == 0) { block = 123; continue; }
                case 122:
                    arg1 = ((api.java.util.Iterator) o0).next();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
                    o2 = arg1;
                    block = 120; continue;
                case 123:
                    o2 = o1;
                    block = 120; continue;
                case 124:
                    return;
            }
        }
    }

    /** B0(Lcom/google/crypto/tink/shaded/protobuf/v0;ILjava/lang/Object;I)V */
    public static void B0(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, oA4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).q;
                    oA4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).u(arg4);
                    ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) o0).c(oA4);
                    oA4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).q;
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) oA4).h(arg3);
                    arg4 = 0;
                    oA4 = null;
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg1).i(arg2, oA4, arg3);
                case 2:
                    return;
            }
        }
    }

    /** C(Ljava/lang/Object;I)Z */
    public static int C(Object self, Object arg1, int arg2) throws Throwable {
        Object o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).l0(arg2);
                    i1 = 0xfffff;
                    i1 = i1 & i0;
                    l1 = (long) i1;
                    l3 = 1048575L;
                    i3 = Long.compare(l1, l3);
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (i3 != 0) { block = 55; continue; }
                case 1:
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).x0(arg2);
                    l0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(arg2);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.w0(arg2);
                    l2 = 0L;
                    switch (arg2) {
                        case 0: block = 52; continue;
                        case 1: block = 49; continue;
                        case 2: block = 46; continue;
                        case 3: block = 43; continue;
                        case 4: block = 40; continue;
                        case 5: block = 37; continue;
                        case 6: block = 34; continue;
                        case 7: block = 33; continue;
                        case 8: block = 28; continue;
                        case 9: block = 25; continue;
                        case 10: block = 24; continue;
                        case 11: block = 21; continue;
                        case 12: block = 18; continue;
                        case 13: block = 15; continue;
                        case 14: block = 12; continue;
                        case 15: block = 9; continue;
                        case 16: block = 6; continue;
                        case 17: block = 3; continue;
                    }
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init();
                    throw (Throwable) arg1;
                case 3:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l0);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    i4 = i5;
                case 5:
                    return i4;
                case 6:
                    lA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg1, l0);
                    iA1 = Long.compare(lA1, l2);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    i4 = i5;
                case 8:
                    return i4;
                case 9:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l0);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    i4 = i5;
                case 11:
                    return i4;
                case 12:
                    lA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg1, l0);
                    iA1 = Long.compare(lA1, l2);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    i4 = i5;
                case 14:
                    return i4;
                case 15:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l0);
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    i4 = i5;
                case 17:
                    return i4;
                case 18:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l0);
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    i4 = i5;
                case 20:
                    return i4;
                case 21:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l0);
                    if (iA1 == 0) { block = 23; continue; }
                case 22:
                    i4 = i5;
                case 23:
                    return i4;
                case 24:
                    oA2 = api.com.google.crypto.tink.shaded.protobuf.ByteString.i;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l0);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) oA2).$equals(arg1);
                    iA1 = iA1 ^ i5;
                    return iA1;
                case 25:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l0);
                    if (arg1 == null) { block = 27; continue; }
                case 26:
                    i4 = i5;
                case 27:
                    return i4;
                case 28:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l0);
                    arg2 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (arg2 == 0) { block = 30; continue; }
                case 29:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    iA1 = ((api.java.lang.String) arg1).isEmpty();
                    iA1 = iA1 ^ i5;
                    return iA1;
                case 30:
                    arg2 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.ByteString ? 1 : 0);
                    if (arg2 == 0) { block = 32; continue; }
                case 31:
                    oA2 = api.com.google.crypto.tink.shaded.protobuf.ByteString.i;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) oA2).$equals(arg1);
                    iA1 = iA1 ^ i5;
                    return iA1;
                case 32:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init();
                    throw (Throwable) arg1;
                case 33:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.r(arg1, l0);
                    return iA1;
                case 34:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l0);
                    if (iA1 == 0) { block = 36; continue; }
                case 35:
                    i4 = i5;
                case 36:
                    return i4;
                case 37:
                    lA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg1, l0);
                    iA1 = Long.compare(lA1, l2);
                    if (iA1 == 0) { block = 39; continue; }
                case 38:
                    i4 = i5;
                case 39:
                    return i4;
                case 40:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l0);
                    if (iA1 == 0) { block = 42; continue; }
                case 41:
                    i4 = i5;
                case 42:
                    return i4;
                case 43:
                    lA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg1, l0);
                    iA1 = Long.compare(lA1, l2);
                    if (iA1 == 0) { block = 45; continue; }
                case 44:
                    i4 = i5;
                case 45:
                    return i4;
                case 46:
                    lA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg1, l0);
                    iA1 = Long.compare(lA1, l2);
                    if (iA1 == 0) { block = 48; continue; }
                case 47:
                    i4 = i5;
                case 48:
                    return i4;
                case 49:
                    iA1 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.y(arg1, l0));
                    iA1 = api.java.lang.Float.floatToRawIntBits(Float.intBitsToFloat(iA1));
                    if (iA1 == 0) { block = 51; continue; }
                case 50:
                    i4 = i5;
                case 51:
                    return i4;
                case 52:
                    lA1 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.x(arg1, l0));
                    lA1 = api.java.lang.Double.doubleToRawLongBits(Double.longBitsToDouble(lA1));
                    iA1 = Long.compare(lA1, l2);
                    if (iA1 == 0) { block = 54; continue; }
                case 53:
                    i4 = i5;
                case 54:
                    return i4;
                case 55:
                    arg2 = i0 >>> 20;
                    arg2 = i5 << arg2;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l1);
                    iA1 = iA1 & arg2;
                    if (iA1 == 0) { block = 57; continue; }
                case 56:
                    i4 = i5;
                case 57:
                    return i4;
            }
        }
    }

    /** C0(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/v0;)V */
    public static void C0(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).m(arg1, arg2);
                    block = 3; continue;
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).C(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** D(Ljava/lang/Object;IIII)Z */
    public static int D(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0xfffff;
                    if (arg3 != i0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, arg2);
                    return iA1;
                case 2:
                    iA1 = arg4 & arg5;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** D0(Lcom/google/crypto/tink/shaded/protobuf/o0;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/v0;)V */
    public static void D0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg2 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg1).g(arg2);
        ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg1).t(arg2, arg3);
        return;
    }

    /** F(Ljava/lang/Object;II)Z */
    public static int F(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o2 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(arg2);
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    arg2 = ((api.java.util.List) arg1).isEmpty();
                    i0 = 1;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(arg3);
                    arg3 = 0;
                    oA3 = null;
                    i1 = arg3;
                case 3:
                    i2 = ((api.java.util.List) arg1).size();
                    if (i1 >= i2) { block = 7; continue; }
                case 4:
                    o2 = ((api.java.util.List) arg1).get(i1);
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) oA2).c(o2);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    return arg3;
                case 6:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    return i0;
            }
        }
    }

    /** G(Ljava/lang/Object;II)Z */
    public static int G(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).q;
                    l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(arg2);
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) o0).h(arg1);
                    iA1 = ((api.java.util.Map) arg1).isEmpty();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).u(arg3);
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).q;
                    ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) oA2).c(arg1);
                    iA1 = 0;
                    arg1 = null;
                    throw (Throwable) arg1;
            }
        }
    }

    /** I(Ljava/lang/Object;Ljava/lang/Object;I)Z */
    public static int I(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).l0(arg3);
                    i0 = 0xfffff;
                    arg3 = arg3 & i0;
                    l0 = (long) arg3;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l0);
                    iA2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg2, l0);
                    if (iA1 != iA2) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** J(Ljava/lang/Object;II)Z */
    public static int J(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).l0(arg3);
                    i0 = 0xfffff;
                    arg3 = arg3 & i0;
                    l0 = (long) arg3;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l0);
                    if (iA1 != arg2) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** N(Lcom/google/crypto/tink/shaded/protobuf/o0;Lcom/google/crypto/tink/shaded/protobuf/q;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/g0;Lcom/google/crypto/tink/shaded/protobuf/p;)V */
    public static void N(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i11 = 0, i12 = 0, i17 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l11 = 0L, l13 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = self;
                    o7 = arg1;
                    o15 = arg3;
                    o0 = arg4;
                    o6 = arg5;
                    i17 = 0;
                    o17 = null;
                    o5 = o17;
                    o9 = o5;
                case 1:
                    try {
                        i2 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).A();
                        i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).j0(i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 171; continue;
                    }
                case 2:
                    if (i3 >= 0) { block = 41; continue; }
                case 3:
                    i1 = 0x7fffffff;
                    if (i2 != i1) { block = 10; continue; }
                case 4:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).k;
                    o4 = o5;
                case 5:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).l;
                    if (i0 >= i1) { block = 7; continue; }
                case 6:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).j;
                    i3 = ((int[]) o1)[i0];
                    o1 = self;
                    o2 = arg3;
                    o5 = arg1;
                    o6 = arg3;
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o1).q(o2, i3, o4, o5, o6);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    if (o4 == null) { block = 9; continue; }
                case 8:
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o7).o(o15, o4);
                case 9:
                    return;
                case 10:
                    try {
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).f;
                        if (i1 != 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 11:
                    try {
                        o4 = arg2;
                        o12 = o17;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 12:
                    try {
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).e;
                        o4 = arg2;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o4).b(o6, o1, i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 13:
                    o12 = o1;
                case 14:
                    if (o12 == null) { block = 26; continue; }
                case 15:
                    if (o9 != null) { block = 20; continue; }
                case 16:
                    try {
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) arg2).d(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    block = 21; continue;
                case 18:
                    o0 = caughtError;
                case 19:
                    o14 = o7;
                    o10 = o15;
                    block = 172; continue;
                case 20:
                    o1 = o9;
                case 21:
                    o9 = arg2;
                    o10 = arg3;
                    o11 = arg4;
                    o13 = arg5;
                    o14 = o1;
                    o3 = o15;
                    o15 = o5;
                    o16 = arg1;
                case 22:
                    try {
                        o5 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o9).g(o10, o11, o12, o13, o14, o15, o16);
                        o9 = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 23:
                    try {
                        o15 = o3;
                        block = 1; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 24:
                    try {
                        o0 = caughtError;
                        o10 = o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 25:
                    try {
                        o14 = o7;
                        block = 172; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 26:
                    try {
                        o3 = o15;
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o7).q(o0);
                        if (i1 == 0) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 27:
                    try {
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).G();
                        if (i1 == 0) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 28:
                    try {
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 29:
                    try {
                        if (o5 != null) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 30:
                    try {
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o7).f(o3);
                        o5 = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 31:
                    try {
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o7).m(o5, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 32:
                    if (i1 == 0) { block = 34; continue; }
                case 33:
                    block = 28; continue;
                case 34:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).k;
                    o4 = o5;
                case 35:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).l;
                    if (i0 >= i1) { block = 37; continue; }
                case 36:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).j;
                    i5 = ((int[]) o1)[i0];
                    o1 = self;
                    o2 = arg3;
                    o10 = o3;
                    i3 = i5;
                    o5 = arg1;
                    o6 = arg3;
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o1).q(o2, i3, o4, o5, o6);
                    i0 = i0 + 1;
                    o3 = o10;
                    block = 35; continue;
                case 37:
                    o10 = o3;
                    if (o4 == null) { block = 39; continue; }
                case 38:
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o7).o(o10, o4);
                case 39:
                    return;
                case 40:
                    o0 = caughtError;
                    o10 = o15;
                    block = 25; continue;
                case 41:
                    o4 = arg2;
                    o10 = o15;
                case 42:
                    try {
                        i11 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).x0(i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 90; continue;
                    }
                case 43:
                    try {
                        i1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.w0(i11);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 91; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 90; continue;
                    }
                case 44:
                    switch (i1) {
                        case 0: block = 148; continue;
                        case 1: block = 147; continue;
                        case 2: block = 146; continue;
                        case 3: block = 145; continue;
                        case 4: block = 144; continue;
                        case 5: block = 143; continue;
                        case 6: block = 142; continue;
                        case 7: block = 141; continue;
                        case 8: block = 140; continue;
                        case 9: block = 139; continue;
                        case 10: block = 138; continue;
                        case 11: block = 137; continue;
                        case 12: block = 132; continue;
                        case 13: block = 131; continue;
                        case 14: block = 130; continue;
                        case 15: block = 129; continue;
                        case 16: block = 128; continue;
                        case 17: block = 127; continue;
                        case 18: block = 126; continue;
                        case 19: block = 125; continue;
                        case 20: block = 124; continue;
                        case 21: block = 123; continue;
                        case 22: block = 122; continue;
                        case 23: block = 121; continue;
                        case 24: block = 120; continue;
                        case 25: block = 119; continue;
                        case 26: block = 118; continue;
                        case 27: block = 117; continue;
                        case 28: block = 116; continue;
                        case 29: block = 115; continue;
                        case 30: block = 114; continue;
                        case 31: block = 113; continue;
                        case 32: block = 112; continue;
                        case 33: block = 111; continue;
                        case 34: block = 110; continue;
                        case 35: block = 109; continue;
                        case 36: block = 108; continue;
                        case 37: block = 107; continue;
                        case 38: block = 106; continue;
                        case 39: block = 105; continue;
                        case 40: block = 104; continue;
                        case 41: block = 103; continue;
                        case 42: block = 102; continue;
                        case 43: block = 101; continue;
                        case 44: block = 100; continue;
                        case 45: block = 99; continue;
                        case 46: block = 98; continue;
                        case 47: block = 97; continue;
                        case 48: block = 96; continue;
                        case 49: block = 92; continue;
                        case 50: block = 83; continue;
                        case 51: block = 81; continue;
                        case 52: block = 80; continue;
                        case 53: block = 79; continue;
                        case 54: block = 78; continue;
                        case 55: block = 77; continue;
                        case 56: block = 76; continue;
                        case 57: block = 75; continue;
                        case 58: block = 74; continue;
                        case 59: block = 73; continue;
                        case 60: block = 72; continue;
                        case 61: block = 71; continue;
                        case 62: block = 70; continue;
                        case 63: block = 65; continue;
                        case 64: block = 64; continue;
                        case 65: block = 63; continue;
                        case 66: block = 62; continue;
                        case 67: block = 61; continue;
                        case 68: block = 58; continue;
                    }
                case 45:
                    if (o5 != null) { block = 49; continue; }
                case 46:
                    try {
                        o5 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o7).f(o10);
                        block = 49; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 47:
                    try {
                        o0 = caughtError;
                        block = 25; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 48:
                    try {
                        o13 = o6;
                        o14 = o7;
                        block = 150; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 49:
                    try {
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o7).m(o5, o0);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 50:
                    if (i1 != 0) { block = 57; continue; }
                case 51:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).k;
                    o4 = o5;
                case 52:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).l;
                    if (i0 >= i1) { block = 54; continue; }
                case 53:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).j;
                    i3 = ((int[]) o1)[i0];
                    o1 = self;
                    o2 = arg3;
                    o5 = arg1;
                    o6 = arg3;
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o1).q(o2, i3, o4, o5, o6);
                    i0 = i0 + 1;
                    block = 52; continue;
                case 54:
                    if (o4 == null) { block = 56; continue; }
                case 55:
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o7).o(o10, o4);
                case 56:
                    return;
                case 57:
                    o13 = o6;
                    o14 = o7;
                    block = 170; continue;
                case 58:
                    try {
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).T(o10, i2, i3);
                        o1 = bridge.Runtime.cast(o1, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                        o11 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).v(i3);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).k(o1, o11, o6);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).v0(o10, i2, i3, o1);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 59:
                    try {
                        o12 = o5;
                        o13 = o6;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 60:
                    try {
                        o14 = o7;
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 61:
                    try {
                        l11 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        l13 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).v();
                        o1 = api.java.lang.Long.valueOf(l13);
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(o10, l11, o1);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).s0(o10, i2, i3);
                        block = 59; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 62:
                    try {
                        l11 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).u();
                        o1 = api.java.lang.Integer.valueOf(i1);
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(o10, l11, o1);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).s0(o10, i2, i3);
                        block = 59; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 63:
                    try {
                        l11 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        l13 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).l();
                        o1 = api.java.lang.Long.valueOf(l13);
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(o10, l11, o1);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).s0(o10, i2, i3);
                        block = 59; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 64:
                    try {
                        l11 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).H();
                        o1 = api.java.lang.Integer.valueOf(i1);
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(o10, l11, o1);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).s0(o10, i2, i3);
                        block = 59; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 65:
                    try {
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).s();
                        o12 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).t(i3);
                        if (o12 == null) { block = 69; continue; }
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 66:
                    try {
                        i12 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$e) o12).a(i1);
                        if (i12 == 0) { block = 68; continue; }
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 67:
                    try {
                        block = 69; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 68:
                    try {
                        o5 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.L(o10, i2, i1, o5, o7);
                        block = 57; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 69:
                    try {
                        l11 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = api.java.lang.Integer.valueOf(i1);
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(o10, l11, o1);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).s0(o10, i2, i3);
                        block = 59; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 70:
                    try {
                        l11 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).n();
                        o1 = api.java.lang.Integer.valueOf(i1);
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(o10, l11, o1);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).s0(o10, i2, i3);
                        block = 59; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 71:
                    try {
                        l11 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).D();
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(o10, l11, o1);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).s0(o10, i2, i3);
                        block = 59; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 72:
                    try {
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).T(o10, i2, i3);
                        o1 = bridge.Runtime.cast(o1, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                        o11 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).v(i3);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).b(o1, o11, o6);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).v0(o10, i2, i3, o1);
                        block = 59; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 73:
                    try {
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).o0(o10, i11, o0);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).s0(o10, i2, i3);
                        block = 59; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 74:
                    try {
                        l11 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).j();
                        o1 = api.java.lang.Boolean.valueOf(i1);
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(o10, l11, o1);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).s0(o10, i2, i3);
                        block = 59; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 75:
                    try {
                        l11 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).i();
                        o1 = api.java.lang.Integer.valueOf(i1);
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(o10, l11, o1);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).s0(o10, i2, i3);
                        block = 59; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 76:
                    try {
                        l11 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        l13 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).d();
                        o1 = api.java.lang.Long.valueOf(l13);
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(o10, l11, o1);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).s0(o10, i2, i3);
                        block = 59; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 77:
                    try {
                        l11 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).F();
                        o1 = api.java.lang.Integer.valueOf(i1);
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(o10, l11, o1);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).s0(o10, i2, i3);
                        block = 59; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 78:
                    try {
                        l11 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        l13 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).c();
                        o1 = api.java.lang.Long.valueOf(l13);
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(o10, l11, o1);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).s0(o10, i2, i3);
                        block = 59; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 79:
                    try {
                        l11 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        l13 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).M();
                        o1 = api.java.lang.Long.valueOf(l13);
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(o10, l11, o1);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).s0(o10, i2, i3);
                        block = 59; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 80:
                    try {
                        l11 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        i1 = Float.floatToRawIntBits(((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).readFloat());
                        o1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(o10, l11, o1);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).s0(o10, i2, i3);
                        block = 59; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 81:
                    try {
                        l11 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        l13 = Double.doubleToRawLongBits(((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).readDouble());
                        o1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l13));
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(o10, l11, o1);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).s0(o10, i2, i3);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 82:
                    block = 59; continue;
                case 83:
                    try {
                        o11 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).u(i3);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 91; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 90; continue;
                    }
                case 84:
                    o1 = self;
                    o2 = arg3;
                    o4 = o11;
                    o12 = o5;
                    o5 = arg5;
                    o13 = o6;
                    o6 = arg4;
                case 85:
                    try {
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o1).O(o2, i3, o4, o5, o6);
                        block = 60; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 88; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 86; continue;
                    }
                case 86:
                    try {
                        o0 = caughtError;
                        o14 = o7;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 88; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 86; continue;
                    }
                case 87:
                    try {
                        o5 = o12;
                        block = 172; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 88; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 86; continue;
                    }
                case 88:
                    try {
                        o14 = o7;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 88; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 86; continue;
                    }
                case 89:
                    try {
                        o5 = o12;
                        block = 150; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 88; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 86; continue;
                    }
                case 90:
                    try {
                        o0 = caughtError;
                        o12 = o5;
                        block = 25; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 88; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 86; continue;
                    }
                case 91:
                    try {
                        o12 = o5;
                        block = 48; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 88; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 86; continue;
                    }
                case 92:
                    try {
                        o12 = o5;
                        o13 = o6;
                        l4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).v(i3);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 88; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 86; continue;
                    }
                case 93:
                    o1 = self;
                    o2 = arg3;
                    l3 = l4;
                    o5 = arg4;
                    o14 = o7;
                    o7 = arg5;
                case 94:
                    try {
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o1).m0(o2, l3, o5, o6, o7);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 95:
                    try {
                        o0 = caughtError;
                        block = 87; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 96:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).f(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 97:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).a(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 98:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).p(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 99:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).e(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 100:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o4 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l4);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).r(o4);
                        o5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).t(i3);
                        o1 = arg3;
                        o3 = o4;
                        o4 = o5;
                        o5 = o12;
                        o6 = arg1;
                        o5 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.A(o1, i2, o3, o4, o5, o6);
                        block = 170; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 101:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).g(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 102:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).x(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 103:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).t(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 104:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).O(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 105:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).q(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 106:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).m(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 107:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).o(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 108:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).E(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 109:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).K(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 110:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).f(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 111:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).a(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 112:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).p(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 113:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).e(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 114:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o4 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l4);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).r(o4);
                        o5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).t(i3);
                        o1 = arg3;
                        o3 = o4;
                        o4 = o5;
                        o5 = o12;
                        o6 = arg1;
                        o5 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.A(o1, i2, o3, o4, o5, o6);
                        block = 170; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 115:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).g(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 116:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).I(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 117:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).v(i3);
                        o1 = self;
                        o2 = arg3;
                        i3 = i11;
                        o4 = arg4;
                        o6 = arg5;
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o1).n0(o2, i3, o4, o5, o6);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 118:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).p0(o10, i11, o0);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 119:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).x(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 120:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).t(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 121:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).O(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 122:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).q(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 123:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).m(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 124:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).o(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 125:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).E(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 126:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).n;
                        l2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o1).e(o10, l2);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).K(o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 127:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).S(o10, i3);
                        o1 = bridge.Runtime.cast(o1, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                        o2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).v(i3);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).k(o1, o2, o13);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).u0(o10, i3, o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 128:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        l4 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).v();
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.Q(o10, l1, l4);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).r0(o10, i3);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 129:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        i4 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).u();
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.P(o10, l1, i4);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).r0(o10, i3);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 130:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        l4 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).l();
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.Q(o10, l1, l4);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).r0(o10, i3);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 131:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        i4 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).H();
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.P(o10, l1, i4);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).r0(o10, i3);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 132:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).s();
                        o4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).t(i3);
                        if (o4 == null) { block = 136; continue; }
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 133:
                    try {
                        i4 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$e) o4).a(i1);
                        if (i4 == 0) { block = 135; continue; }
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 134:
                    try {
                        block = 136; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 135:
                    try {
                        o5 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.L(o10, i2, i1, o12, o14);
                        block = 170; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 136:
                    try {
                        l4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.P(o10, l4, i1);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).r0(o10, i3);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 137:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        i4 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).n();
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.P(o10, l1, i4);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).r0(o10, i3);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 138:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        o4 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).D();
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(o10, l1, o4);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).r0(o10, i3);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 139:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).S(o10, i3);
                        o1 = bridge.Runtime.cast(o1, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                        o2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).v(i3);
                        ((api.com.google.crypto.tink.shaded.protobuf.Reader) o0).b(o1, o2, o13);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).u0(o10, i3, o1);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 140:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).o0(o10, i11, o0);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).r0(o10, i3);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 141:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        i4 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).j();
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.H(o10, l1, i4);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).r0(o10, i3);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 142:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        i4 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).i();
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.P(o10, l1, i4);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).r0(o10, i3);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 143:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        l4 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).d();
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.Q(o10, l1, l4);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).r0(o10, i3);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 144:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        i4 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).F();
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.P(o10, l1, i4);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).r0(o10, i3);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 145:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        l4 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).c();
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.Q(o10, l1, l4);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).r0(o10, i3);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 146:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        l4 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).M();
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.Q(o10, l1, l4);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).r0(o10, i3);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 147:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        i4 = Float.floatToRawIntBits(((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).readFloat());
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.O(o10, l1, Float.intBitsToFloat(i4));
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).r0(o10, i3);
                        block = 149; continue;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 148:
                    try {
                        o12 = o5;
                        o13 = o6;
                        o14 = o7;
                        l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i11);
                        l4 = Double.doubleToRawLongBits(((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).readDouble());
                        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.N(o10, l1, Double.longBitsToDouble(l4));
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).r0(o10, i3);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a error) {
                        caughtError = error;
                        block = 89; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 149:
                    o5 = o12;
                    block = 170; continue;
                case 150:
                    try {
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o14).q(o0);
                        if (i1 == 0) { block = 160; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 159; continue;
                    }
                case 151:
                    try {
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).G();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 159; continue;
                    }
                case 152:
                    if (i1 != 0) { block = 170; continue; }
                case 153:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).k;
                    o4 = o5;
                case 154:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).l;
                    if (i0 >= i1) { block = 156; continue; }
                case 155:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).j;
                    i3 = ((int[]) o1)[i0];
                    o1 = self;
                    o2 = arg3;
                    o5 = arg1;
                    o6 = arg3;
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o1).q(o2, i3, o4, o5, o6);
                    i0 = i0 + 1;
                    block = 154; continue;
                case 156:
                    if (o4 == null) { block = 158; continue; }
                case 157:
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o14).o(o10, o4);
                case 158:
                    return;
                case 159:
                    o0 = caughtError;
                    block = 172; continue;
                case 160:
                    if (o5 != null) { block = 162; continue; }
                case 161:
                    try {
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o14).f(o10);
                        o5 = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 159; continue;
                    }
                case 162:
                    try {
                        i1 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o14).m(o5, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 159; continue;
                    }
                case 163:
                    if (i1 != 0) { block = 170; continue; }
                case 164:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).k;
                    o4 = o5;
                case 165:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).l;
                    if (i0 >= i1) { block = 167; continue; }
                case 166:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).j;
                    i3 = ((int[]) o1)[i0];
                    o1 = self;
                    o2 = arg3;
                    o5 = arg1;
                    o6 = arg3;
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o1).q(o2, i3, o4, o5, o6);
                    i0 = i0 + 1;
                    block = 165; continue;
                case 167:
                    if (o4 == null) { block = 169; continue; }
                case 168:
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o14).o(o10, o4);
                case 169:
                    return;
                case 170:
                    o15 = o10;
                    o6 = o13;
                    o7 = o14;
                    block = 1; continue;
                case 171:
                    o0 = caughtError;
                    o12 = o5;
                    block = 19; continue;
                case 172:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).k;
                    i7 = i1;
                    o4 = o5;
                case 173:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).l;
                    if (i7 >= i1) { block = 175; continue; }
                case 174:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o8).j;
                    i3 = ((int[]) o1)[i7];
                    o1 = self;
                    o2 = arg3;
                    o5 = arg1;
                    o6 = arg3;
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o1).q(o2, i3, o4, o5, o6);
                    i7 = i7 + 1;
                    block = 173; continue;
                case 175:
                    if (o4 == null) { block = 177; continue; }
                case 176:
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o14).o(o10, o4);
                case 177:
                    throw (Throwable) o0;
            }
        }
    }

    /** O(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/g0;)V */
    public static void O(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o2 = null, o3 = null, oA2 = null;
        int i2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).x0(arg2);
                    l0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(arg2);
                    oA2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l0);
                    if (oA2 != null) { block = 2; continue; }
                case 1:
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).q;
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) oA2).e(arg3);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(arg1, l0, oA2);
                    block = 4; continue;
                case 2:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).q;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) o2).g(oA2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).q;
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) o2).e(arg3);
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).q;
                    ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) o3).a(o2, oA2);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(arg1, l0, o2);
                    oA2 = o2;
                case 4:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).q;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) arg1).d(oA2);
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).q;
                    ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) oA2).c(arg3);
                    arg2 = 0;
                    oA2 = null;
                    ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg5).J(arg1, oA2, arg4);
                    return;
            }
        }
    }

    /** P(Ljava/lang/Object;Ljava/lang/Object;I)V */
    public static void P(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA3 = null;
        int i0 = 0, i4 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg2, arg3);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).x0(arg3);
                    l0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i0);
                    o2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s;
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(arg2, l0);
                    if (o3 == null) { block = 11; continue; }
                case 3:
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(arg3);
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, arg3);
                    if (i4 != 0) { block = 8; continue; }
                case 4:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.H(o3);
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    ((api.sun.misc.Unsafe) o2).putObject(arg1, l0, o3);
                    block = 7; continue;
                case 6:
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg2).i();
                    ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg2).a(o4, o3);
                    ((api.sun.misc.Unsafe) o2).putObject(arg1, l0, o4);
                case 7:
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).r0(arg1, arg3);
                    return;
                case 8:
                    oA3 = ((api.sun.misc.Unsafe) o2).getObject(arg1, l0);
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.H(oA3);
                    if (i4 != 0) { block = 10; continue; }
                case 9:
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg2).i();
                    ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg2).a(o4, oA3);
                    ((api.sun.misc.Unsafe) o2).putObject(arg1, l0, o4);
                    oA3 = o4;
                case 10:
                    ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg2).a(oA3, o3);
                    return;
                case 11:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Source subfield ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(arg3);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    oA3 = " is present but null: ";
                    ((api.java.lang.StringBuilder) o0).append(oA3);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** Q(Ljava/lang/Object;Ljava/lang/Object;I)V */
    public static void Q(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, oA3 = null;
        int i0 = 0, i1 = 0, i5 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(arg3);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg2, i0, arg3);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).x0(arg3);
                    l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i1);
                    o3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s;
                    o4 = ((api.sun.misc.Unsafe) o3).getObject(arg2, l1);
                    if (o4 == null) { block = 11; continue; }
                case 3:
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(arg3);
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i0, arg3);
                    if (i5 != 0) { block = 8; continue; }
                case 4:
                    i5 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.H(o4);
                    if (i5 != 0) { block = 6; continue; }
                case 5:
                    ((api.sun.misc.Unsafe) o3).putObject(arg1, l1, o4);
                    block = 7; continue;
                case 6:
                    o5 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg2).i();
                    ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg2).a(o5, o4);
                    ((api.sun.misc.Unsafe) o3).putObject(arg1, l1, o5);
                case 7:
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).s0(arg1, i0, arg3);
                    return;
                case 8:
                    oA3 = ((api.sun.misc.Unsafe) o3).getObject(arg1, l1);
                    i0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.H(oA3);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg2).i();
                    ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg2).a(o0, oA3);
                    ((api.sun.misc.Unsafe) o3).putObject(arg1, l1, o0);
                    oA3 = o0;
                case 10:
                    ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg2).a(oA3, o4);
                    return;
                case 11:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Source subfield ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(arg3);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    oA3 = " is present but null: ";
                    ((api.java.lang.StringBuilder) o0).append(oA3);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** R(Ljava/lang/Object;Ljava/lang/Object;I)V */
    public static void R(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int i0 = 0, i3 = 0, iA2 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).x0(arg3);
                    l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i0);
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(arg3);
                    i0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.w0(i0);
                    switch (i0) {
                        case 0: block = 42; continue;
                        case 1: block = 40; continue;
                        case 2: block = 38; continue;
                        case 3: block = 36; continue;
                        case 4: block = 34; continue;
                        case 5: block = 32; continue;
                        case 6: block = 30; continue;
                        case 7: block = 28; continue;
                        case 8: block = 26; continue;
                        case 9: block = 25; continue;
                        case 10: block = 23; continue;
                        case 11: block = 21; continue;
                        case 12: block = 19; continue;
                        case 13: block = 17; continue;
                        case 14: block = 15; continue;
                        case 15: block = 13; continue;
                        case 16: block = 11; continue;
                        case 17: block = 10; continue;
                        case 18: block = 9; continue;
                        case 19: block = 9; continue;
                        case 20: block = 9; continue;
                        case 21: block = 9; continue;
                        case 22: block = 9; continue;
                        case 23: block = 9; continue;
                        case 24: block = 9; continue;
                        case 25: block = 9; continue;
                        case 26: block = 9; continue;
                        case 27: block = 9; continue;
                        case 28: block = 9; continue;
                        case 29: block = 9; continue;
                        case 30: block = 9; continue;
                        case 31: block = 9; continue;
                        case 32: block = 9; continue;
                        case 33: block = 9; continue;
                        case 34: block = 9; continue;
                        case 35: block = 9; continue;
                        case 36: block = 9; continue;
                        case 37: block = 9; continue;
                        case 38: block = 9; continue;
                        case 39: block = 9; continue;
                        case 40: block = 9; continue;
                        case 41: block = 9; continue;
                        case 42: block = 9; continue;
                        case 43: block = 9; continue;
                        case 44: block = 9; continue;
                        case 45: block = 9; continue;
                        case 46: block = 9; continue;
                        case 47: block = 9; continue;
                        case 48: block = 9; continue;
                        case 49: block = 9; continue;
                        case 50: block = 8; continue;
                        case 51: block = 6; continue;
                        case 52: block = 6; continue;
                        case 53: block = 6; continue;
                        case 54: block = 6; continue;
                        case 55: block = 6; continue;
                        case 56: block = 6; continue;
                        case 57: block = 6; continue;
                        case 58: block = 6; continue;
                        case 59: block = 6; continue;
                        case 60: block = 5; continue;
                        case 61: block = 3; continue;
                        case 62: block = 3; continue;
                        case 63: block = 3; continue;
                        case 64: block = 3; continue;
                        case 65: block = 3; continue;
                        case 66: block = 3; continue;
                        case 67: block = 3; continue;
                        case 68: block = 2; continue;
                    }
                case 1:
                    block = 44; continue;
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).Q(arg1, arg2, arg3);
                    block = 44; continue;
                case 3:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg2, i3, arg3);
                    if (i0 == 0) { block = 44; continue; }
                case 4:
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg2, l1);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(arg1, l1, arg2);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).s0(arg1, i3, arg3);
                    block = 44; continue;
                case 5:
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).Q(arg1, arg2, arg3);
                    block = 44; continue;
                case 6:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg2, i3, arg3);
                    if (i0 == 0) { block = 44; continue; }
                case 7:
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg2, l1);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(arg1, l1, arg2);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).s0(arg1, i3, arg3);
                    block = 44; continue;
                case 8:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).q;
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.F(oA3, arg1, arg2, l1);
                    block = 44; continue;
                case 9:
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).n;
                    ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) oA3).d(arg1, arg2, l1);
                    block = 44; continue;
                case 10:
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).P(arg1, arg2, arg3);
                    block = 44; continue;
                case 11:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg2, arg3);
                    if (i0 == 0) { block = 44; continue; }
                case 12:
                    l3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg2, l1);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.Q(arg1, l1, l3);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).r0(arg1, arg3);
                    block = 44; continue;
                case 13:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg2, arg3);
                    if (i0 == 0) { block = 44; continue; }
                case 14:
                    iA2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg2, l1);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.P(arg1, l1, iA2);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).r0(arg1, arg3);
                    block = 44; continue;
                case 15:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg2, arg3);
                    if (i0 == 0) { block = 44; continue; }
                case 16:
                    l3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg2, l1);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.Q(arg1, l1, l3);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).r0(arg1, arg3);
                    block = 44; continue;
                case 17:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg2, arg3);
                    if (i0 == 0) { block = 44; continue; }
                case 18:
                    iA2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg2, l1);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.P(arg1, l1, iA2);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).r0(arg1, arg3);
                    block = 44; continue;
                case 19:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg2, arg3);
                    if (i0 == 0) { block = 44; continue; }
                case 20:
                    iA2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg2, l1);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.P(arg1, l1, iA2);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).r0(arg1, arg3);
                    block = 44; continue;
                case 21:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg2, arg3);
                    if (i0 == 0) { block = 44; continue; }
                case 22:
                    iA2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg2, l1);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.P(arg1, l1, iA2);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).r0(arg1, arg3);
                    block = 44; continue;
                case 23:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg2, arg3);
                    if (i0 == 0) { block = 44; continue; }
                case 24:
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg2, l1);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(arg1, l1, arg2);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).r0(arg1, arg3);
                    block = 44; continue;
                case 25:
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).P(arg1, arg2, arg3);
                    block = 44; continue;
                case 26:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg2, arg3);
                    if (i0 == 0) { block = 44; continue; }
                case 27:
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg2, l1);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(arg1, l1, arg2);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).r0(arg1, arg3);
                    block = 44; continue;
                case 28:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg2, arg3);
                    if (i0 == 0) { block = 44; continue; }
                case 29:
                    iA2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.r(arg2, l1);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.H(arg1, l1, iA2);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).r0(arg1, arg3);
                    block = 44; continue;
                case 30:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg2, arg3);
                    if (i0 == 0) { block = 44; continue; }
                case 31:
                    iA2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg2, l1);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.P(arg1, l1, iA2);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).r0(arg1, arg3);
                    block = 44; continue;
                case 32:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg2, arg3);
                    if (i0 == 0) { block = 44; continue; }
                case 33:
                    l3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg2, l1);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.Q(arg1, l1, l3);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).r0(arg1, arg3);
                    block = 44; continue;
                case 34:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg2, arg3);
                    if (i0 == 0) { block = 44; continue; }
                case 35:
                    iA2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg2, l1);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.P(arg1, l1, iA2);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).r0(arg1, arg3);
                    block = 44; continue;
                case 36:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg2, arg3);
                    if (i0 == 0) { block = 44; continue; }
                case 37:
                    l3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg2, l1);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.Q(arg1, l1, l3);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).r0(arg1, arg3);
                    block = 44; continue;
                case 38:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg2, arg3);
                    if (i0 == 0) { block = 44; continue; }
                case 39:
                    l3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg2, l1);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.Q(arg1, l1, l3);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).r0(arg1, arg3);
                    block = 44; continue;
                case 40:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg2, arg3);
                    if (i0 == 0) { block = 44; continue; }
                case 41:
                    iA2 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.y(arg2, l1));
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.O(arg1, l1, Float.intBitsToFloat(iA2));
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).r0(arg1, arg3);
                    block = 44; continue;
                case 42:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg2, arg3);
                    if (i0 == 0) { block = 44; continue; }
                case 43:
                    l3 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.x(arg2, l1));
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.N(arg1, l1, Double.longBitsToDouble(l3));
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).r0(arg1, arg3);
                case 44:
                    return;
            }
        }
    }

    /** S(Ljava/lang/Object;I)Ljava/lang/Object; */
    public static Object S(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(arg2);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).x0(arg2);
                    l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i1);
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) o0).i();
                    return arg1;
                case 2:
                    oA2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s;
                    arg1 = ((api.sun.misc.Unsafe) oA2).getObject(arg1, l1);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.H(arg1);
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) o0).i();
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    ((api.com.google.crypto.tink.shaded.protobuf.Schema) o0).a(oA2, arg1);
                case 6:
                    return oA2;
            }
        }
    }

    /** T(Ljava/lang/Object;II)Ljava/lang/Object; */
    public static Object T(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(arg3);
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, arg2, arg3);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) o0).i();
                    return arg1;
                case 2:
                    oA2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s;
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).x0(arg3);
                    l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(arg3);
                    arg1 = ((api.sun.misc.Unsafe) oA2).getObject(arg1, l1);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.H(arg1);
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) o0).i();
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    ((api.com.google.crypto.tink.shaded.protobuf.Schema) o0).a(oA2, arg1);
                case 6:
                    return oA2;
            }
        }
    }

    /** X(I)I */
    public static int X(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).a;
        arg1 = ((int[]) o0)[arg1];
        return arg1;
    }

    /** a(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.com.google.crypto.tink.shaded.protobuf.MessageSchema.m(arg1);
                    ((api.java.lang.Object) arg2).$getClass();
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).a;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).R(arg1, arg2, i0);
                    i0 = i0 + 3;
                    block = 1; continue;
                case 3:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).o;
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.G(o0, arg1, arg2);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).f;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).p;
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.E(o0, arg1, arg2);
                case 5:
                    return;
            }
        }
    }

    /** b(Ljava/lang/Object;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.H(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).q();
                    ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).p();
                    ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).G();
                case 4:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).a;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (i1 >= i0) { block = 15; continue; }
                case 6:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).x0(i1);
                    l3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i2);
                    i2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.w0(i2);
                    i5 = 9;
                    if (i2 == i5) { block = 12; continue; }
                case 7:
                    switch (i2) {
                        case 17: block = 12; continue;
                        case 18: block = 11; continue;
                        case 19: block = 11; continue;
                        case 20: block = 11; continue;
                        case 21: block = 11; continue;
                        case 22: block = 11; continue;
                        case 23: block = 11; continue;
                        case 24: block = 11; continue;
                        case 25: block = 11; continue;
                        case 26: block = 11; continue;
                        case 27: block = 11; continue;
                        case 28: block = 11; continue;
                        case 29: block = 11; continue;
                        case 30: block = 11; continue;
                        case 31: block = 11; continue;
                        case 32: block = 11; continue;
                        case 33: block = 11; continue;
                        case 34: block = 11; continue;
                        case 35: block = 11; continue;
                        case 36: block = 11; continue;
                        case 37: block = 11; continue;
                        case 38: block = 11; continue;
                        case 39: block = 11; continue;
                        case 40: block = 11; continue;
                        case 41: block = 11; continue;
                        case 42: block = 11; continue;
                        case 43: block = 11; continue;
                        case 44: block = 11; continue;
                        case 45: block = 11; continue;
                        case 46: block = 11; continue;
                        case 47: block = 11; continue;
                        case 48: block = 11; continue;
                        case 49: block = 11; continue;
                        case 50: block = 9; continue;
                    }
                case 8:
                    block = 14; continue;
                case 9:
                    o2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s;
                    o5 = ((api.sun.misc.Unsafe) o2).getObject(arg1, l3);
                    if (o5 == null) { block = 14; continue; }
                case 10:
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).q;
                    o5 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) o6).b(o5);
                    ((api.sun.misc.Unsafe) o2).putObject(arg1, l3, o5);
                    block = 14; continue;
                case 11:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).n;
                    ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o2).c(arg1, l3);
                    block = 14; continue;
                case 12:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i1);
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i1);
                    o5 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s;
                    o3 = ((api.sun.misc.Unsafe) o5).getObject(arg1, l3);
                    ((api.com.google.crypto.tink.shaded.protobuf.Schema) o2).b(o3);
                case 14:
                    i1 = i1 + 3;
                    block = 5; continue;
                case 15:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).o;
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o0).j(arg1);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).f;
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).p;
                    ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o0).f(arg1);
                case 17:
                    return;
            }
        }
    }

    /** c(Ljava/lang/Object;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o7 = arg1;
                    i8 = 0xfffff;
                    i9 = 0;
                    o9 = null;
                    i0 = i8;
                    i1 = i9;
                    i10 = i1;
                case 1:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o6).k;
                    i3 = 1;
                    if (i10 >= i2) { block = 29; continue; }
                case 2:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o6).j;
                    i11 = ((int[]) o2)[i10];
                    i12 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o6).X(i11);
                    i13 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o6).x0(i11);
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o6).a;
                    i4 = i11 + 2;
                    i2 = ((int[]) o2)[i4];
                    i4 = i2 & i8;
                    i2 = i2 >>> 20;
                    i14 = i3 << i2;
                    if (i4 == i0) { block = 6; continue; }
                case 3:
                    if (i4 == i8) { block = 5; continue; }
                case 4:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s;
                    l1 = (long) i4;
                    i1 = ((api.sun.misc.Unsafe) o0).getInt(o7, l1);
                case 5:
                    i16 = i1;
                    i15 = i4;
                    block = 7; continue;
                case 6:
                    i15 = i0;
                    i16 = i1;
                case 7:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.K(i13);
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    o0 = self;
                    o1 = arg1;
                    i2 = i11;
                    i3 = i15;
                    i4 = i16;
                    i5 = i14;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).D(o1, i2, i3, i4, i5);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    return i9;
                case 10:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.w0(i13);
                    i1 = 9;
                    if (i0 == i1) { block = 25; continue; }
                case 11:
                    i1 = 17;
                    if (i0 == i1) { block = 25; continue; }
                case 12:
                    i1 = 27;
                    if (i0 == i1) { block = 23; continue; }
                case 13:
                    i1 = 60;
                    if (i0 == i1) { block = 20; continue; }
                case 14:
                    i1 = 68;
                    if (i0 == i1) { block = 20; continue; }
                case 15:
                    i1 = 49;
                    if (i0 == i1) { block = 23; continue; }
                case 16:
                    i1 = 50;
                    if (i0 == i1) { block = 18; continue; }
                case 17:
                    block = 28; continue;
                case 18:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o6).G(o7, i13, i11);
                    if (i0 != 0) { block = 28; continue; }
                case 19:
                    return i9;
                case 20:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o6).J(o7, i12, i11);
                    if (i0 == 0) { block = 28; continue; }
                case 21:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o6).v(i11);
                    i0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.E(o7, i13, o0);
                    if (i0 != 0) { block = 28; continue; }
                case 22:
                    return i9;
                case 23:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o6).F(o7, i13, i11);
                    if (i0 != 0) { block = 28; continue; }
                case 24:
                    return i9;
                case 25:
                    o0 = self;
                    o1 = arg1;
                    i2 = i11;
                    i3 = i15;
                    i4 = i16;
                    i5 = i14;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).D(o1, i2, i3, i4, i5);
                    if (i0 == 0) { block = 28; continue; }
                case 26:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o6).v(i11);
                    i0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.E(o7, i13, o0);
                    if (i0 != 0) { block = 28; continue; }
                case 27:
                    return i9;
                case 28:
                    i10 = i10 + 1;
                    i0 = i15;
                    i1 = i16;
                    block = 1; continue;
                case 29:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o6).f;
                    if (i0 == 0) { block = 32; continue; }
                case 30:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o6).p;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o0).c(o7);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).o();
                    if (i0 != 0) { block = 32; continue; }
                case 31:
                    return i9;
                case 32:
                    return i3;
            }
        }
    }

    /** d(Ljava/lang/Object;[BIILcom/google/crypto/tink/shaded/protobuf/e$b;)V */
    public static void d(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).h;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).h0(arg1, arg2, arg3, arg4, arg5);
                    block = 3; continue;
                case 2:
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    i4 = arg3;
                    i5 = arg4;
                    o7 = arg5;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o1).g0(o2, o3, i4, i5, i6, o7);
                case 3:
                    return;
            }
        }
    }

    /** e(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/v0;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).k();
                    o1 = api.com.google.crypto.tink.shaded.protobuf.Writer$a.DESCENDING;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).A0(arg1, arg2);
                    block = 5; continue;
                case 2:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).h;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).z0(arg1, arg2);
                    block = 5; continue;
                case 4:
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).y0(arg1, arg2);
                case 5:
                    return;
            }
        }
    }

    /** e0(Ljava/lang/Object;[BIIIJLcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int e0(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, long arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    o0 = arg1;
                    l1 = arg6;
                    o3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s;
                    i4 = arg5;
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).u(arg5);
                    o5 = ((api.sun.misc.Unsafe) o3).getObject(arg1, l1);
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o7).q;
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) o6).g(o5);
                    if (i6 == 0) { block = 2; continue; }
                case 1:
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o7).q;
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) o6).e(o4);
                    o8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o7).q;
                    ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) o8).a(o6, o5);
                    ((api.sun.misc.Unsafe) o3).putObject(arg1, l1, o6);
                    o5 = o6;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o7).q;
                    ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) o0).c(o4);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o7).q;
                    o5 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) o0).d(o5);
                    i4 = 0;
                    o4 = null;
                    o0 = self;
                    o1 = arg2;
                    i2 = arg3;
                    i3 = arg4;
                    o6 = arg7;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).n(o1, i2, i3, o4, o5, o6);
                    return i0;
            }
        }
    }

    /** f(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/g0;Lcom/google/crypto/tink/shaded/protobuf/p;)V */
    public static void f(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        ((api.java.lang.Object) arg3).$getClass();
        api.com.google.crypto.tink.shaded.protobuf.MessageSchema.m(arg1);
        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).o;
        o2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).p;
        o0 = self;
        o3 = arg1;
        o4 = arg2;
        o5 = arg3;
        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).N(o1, o2, o3, o4, o5);
        return;
    }

    /** f0(Ljava/lang/Object;[BIIIIIIIJILcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int f0(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, long arg10, int arg11, Object arg12) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o11 = null, o12 = null, o15 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L, l6 = 0L, l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o4 = arg2;
                    i5 = arg3;
                    i2 = arg5;
                    i9 = arg6;
                    i3 = arg7;
                    l6 = arg10;
                    i10 = arg11;
                    o8 = arg12;
                    o11 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s;
                    o12 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).a;
                    i13 = i10 + 2;
                    i12 = ((int[]) o12)[i13];
                    i13 = 0xfffff;
                    i12 = i12 & i13;
                    l12 = (long) i12;
                    i14 = 5;
                    i15 = 2;
                    switch (arg9) {
                        case 51: block = 43; continue;
                        case 52: block = 41; continue;
                        case 53: block = 39; continue;
                        case 54: block = 39; continue;
                        case 55: block = 37; continue;
                        case 56: block = 35; continue;
                        case 57: block = 33; continue;
                        case 58: block = 28; continue;
                        case 59: block = 19; continue;
                        case 60: block = 17; continue;
                        case 61: block = 15; continue;
                        case 62: block = 37; continue;
                        case 63: block = 8; continue;
                        case 64: block = 33; continue;
                        case 65: block = 35; continue;
                        case 66: block = 6; continue;
                        case 67: block = 4; continue;
                        case 68: block = 2; continue;
                    }
                case 1:
                    block = 45; continue;
                case 2:
                    i6 = 3;
                    if (i3 != i6) { block = 45; continue; }
                case 3:
                    o11 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).T(o1, i9, i10);
                    i2 = i2 & -8;
                    i7 = i2 | 4;
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).v(i10);
                    o2 = o11;
                    o4 = arg2;
                    i5 = arg3;
                    i6 = arg4;
                    o8 = arg12;
                    i2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.N(o2, o3, o4, i5, i6, i7, o8);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).v0(o1, i9, i10, o11);
                    block = 46; continue;
                case 4:
                    if (i3 != 0) { block = 45; continue; }
                case 5:
                    i2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(o4, i5, o8);
                    l3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o8).b;
                    l3 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.c(l3);
                    o3 = api.java.lang.Long.valueOf(l3);
                    ((api.sun.misc.Unsafe) o11).putObject(o1, l6, o3);
                    ((api.sun.misc.Unsafe) o11).putInt(o1, l12, i9);
                    block = 46; continue;
                case 6:
                    if (i3 != 0) { block = 45; continue; }
                case 7:
                    i2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(o4, i5, o8);
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o8).a;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.b(i3);
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.sun.misc.Unsafe) o11).putObject(o1, l6, o3);
                    ((api.sun.misc.Unsafe) o11).putInt(o1, l12, i9);
                    block = 46; continue;
                case 8:
                    if (i3 != 0) { block = 45; continue; }
                case 9:
                    i3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(o4, i5, o8);
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o8).a;
                    o5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).t(i10);
                    if (o5 == null) { block = 13; continue; }
                case 10:
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$e) o5).a(i4);
                    if (i5 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.w(arg1);
                    l4 = (long) i4;
                    o4 = api.java.lang.Long.valueOf(l4);
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite) o1).n(i2, o4);
                    block = 14; continue;
                case 13:
                    o2 = api.java.lang.Integer.valueOf(i4);
                    ((api.sun.misc.Unsafe) o11).putObject(o1, l6, o2);
                    ((api.sun.misc.Unsafe) o11).putInt(o1, l12, i9);
                case 14:
                    i2 = i3;
                    block = 46; continue;
                case 15:
                    if (i3 != i15) { block = 45; continue; }
                case 16:
                    i2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.b(o4, i5, o8);
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o8).c;
                    ((api.sun.misc.Unsafe) o11).putObject(o1, l6, o3);
                    ((api.sun.misc.Unsafe) o11).putInt(o1, l12, i9);
                    block = 46; continue;
                case 17:
                    if (i3 != i15) { block = 45; continue; }
                case 18:
                    o11 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).T(o1, i9, i10);
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).v(i10);
                    o2 = o11;
                    o4 = arg2;
                    i5 = arg3;
                    i6 = arg4;
                    o7 = arg12;
                    i2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.O(o2, o3, o4, i5, i6, o7);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).v0(o1, i9, i10, o11);
                    block = 46; continue;
                case 19:
                    if (i3 != i15) { block = 45; continue; }
                case 20:
                    i2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(o4, i5, o8);
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o8).a;
                    if (i3 != 0) { block = 22; continue; }
                case 21:
                    o3 = "";
                    ((api.sun.misc.Unsafe) o11).putObject(o1, l6, o3);
                    block = 27; continue;
                case 22:
                    i5 = 0x20000000;
                    i5 = arg8 & i5;
                    if (i5 == 0) { block = 26; continue; }
                case 23:
                    i5 = i2 + i3;
                    i5 = api.com.google.crypto.tink.shaded.protobuf.Utf8.n(o4, i2, i5);
                    if (i5 == 0) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    o1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.d();
                    throw (Throwable) o1;
                case 26:
                    o5 = api.java.lang.String.$allocate();
                    o8 = api.com.google.crypto.tink.shaded.protobuf.Internal.b;
                    ((api.java.lang.String) o5).$init(o4, i2, i3, o8);
                    ((api.sun.misc.Unsafe) o11).putObject(o1, l6, o5);
                    i2 = i2 + i3;
                case 27:
                    ((api.sun.misc.Unsafe) o11).putInt(o1, l12, i9);
                    block = 46; continue;
                case 28:
                    if (i3 != 0) { block = 45; continue; }
                case 29:
                    i2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(o4, i5, o8);
                    l3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o8).b;
                    l14 = 0L;
                    i3 = Long.compare(l3, l14);
                    if (i3 == 0) { block = 31; continue; }
                case 30:
                    i15 = 1;
                    block = 32; continue;
                case 31:
                    i15 = 0;
                    o15 = null;
                case 32:
                    o3 = api.java.lang.Boolean.valueOf(i15);
                    ((api.sun.misc.Unsafe) o11).putObject(o1, l6, o3);
                    ((api.sun.misc.Unsafe) o11).putInt(o1, l12, i9);
                    block = 46; continue;
                case 33:
                    if (i3 != i14) { block = 45; continue; }
                case 34:
                    i2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.h(arg2, arg3);
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.sun.misc.Unsafe) o11).putObject(o1, l6, o2);
                    i2 = i5 + 4;
                    ((api.sun.misc.Unsafe) o11).putInt(o1, l12, i9);
                    block = 46; continue;
                case 35:
                    i2 = 1;
                    if (i3 != i2) { block = 45; continue; }
                case 36:
                    l2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.j(arg2, arg3);
                    o2 = api.java.lang.Long.valueOf(l2);
                    ((api.sun.misc.Unsafe) o11).putObject(o1, l6, o2);
                    i2 = i5 + 8;
                    ((api.sun.misc.Unsafe) o11).putInt(o1, l12, i9);
                    block = 46; continue;
                case 37:
                    if (i3 != 0) { block = 45; continue; }
                case 38:
                    i2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(o4, i5, o8);
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o8).a;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.sun.misc.Unsafe) o11).putObject(o1, l6, o3);
                    ((api.sun.misc.Unsafe) o11).putInt(o1, l12, i9);
                    block = 46; continue;
                case 39:
                    if (i3 != 0) { block = 45; continue; }
                case 40:
                    i2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(o4, i5, o8);
                    l3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o8).b;
                    o3 = api.java.lang.Long.valueOf(l3);
                    ((api.sun.misc.Unsafe) o11).putObject(o1, l6, o3);
                    ((api.sun.misc.Unsafe) o11).putInt(o1, l12, i9);
                    block = 46; continue;
                case 41:
                    if (i3 != i14) { block = 45; continue; }
                case 42:
                    i2 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.l(arg2, arg3));
                    o2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    ((api.sun.misc.Unsafe) o11).putObject(o1, l6, o2);
                    i2 = i5 + 4;
                    ((api.sun.misc.Unsafe) o11).putInt(o1, l12, i9);
                    block = 46; continue;
                case 43:
                    i2 = 1;
                    if (i3 != i2) { block = 45; continue; }
                case 44:
                    l2 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.d(arg2, arg3));
                    o2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l2));
                    ((api.sun.misc.Unsafe) o11).putObject(o1, l6, o2);
                    i2 = i5 + 8;
                    ((api.sun.misc.Unsafe) o11).putInt(o1, l12, i9);
                    block = 46; continue;
                case 45:
                    i2 = i5;
                case 46:
                    return i2;
            }
        }
    }

    /** g(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).a;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).p(arg1, arg2, i2);
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i2 = i2 + 3;
                    block = 1; continue;
                case 5:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).o;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o0).g(arg1);
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).o;
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o2).g(arg2);
                    i0 = ((api.java.lang.Object) o0).$equals(o2);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).f;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).p;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o0).c(arg1);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).p;
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o0).c(arg2);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg1).$equals(arg2);
                    return iA1;
                case 9:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** g0(Ljava/lang/Object;[BIIILcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int g0(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o25 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l9 = 0L, l10 = 0L, l11 = 0L, l12 = 0L, l19 = 0L, l20 = 0L, l23 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o15 = self;
                    o14 = arg1;
                    o12 = arg2;
                    i13 = arg4;
                    i11 = arg5;
                    o9 = arg6;
                    api.com.google.crypto.tink.shaded.protobuf.MessageSchema.m(arg1);
                    o10 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s;
                    i16 = 0;
                    o16 = null;
                    i0 = arg3;
                    i2 = i16;
                    i3 = i2;
                    i5 = i3;
                    i1 = -1;
                    i6 = 0xfffff;
                case 1:
                    if (i0 >= i13) { block = 93; continue; }
                case 2:
                    i3 = i0 + 1;
                    i0 = ((byte[]) o12)[i0];
                    if (i0 >= 0) { block = 4; continue; }
                case 3:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.H(i0, o12, i3, o9);
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o9).a;
                    i4 = i3;
                    i3 = i0;
                    block = 5; continue;
                case 4:
                    i4 = i0;
                case 5:
                    i0 = i4 >>> 3;
                    i8 = i4 & 7;
                    i7 = 3;
                    if (i0 <= i1) { block = 8; continue; }
                case 6:
                    i2 = i2 / i7;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).k0(i0, i2);
                case 7:
                    i2 = i1;
                    i1 = -1;
                    block = 9; continue;
                case 8:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).j0(i0);
                    block = 7; continue;
                case 9:
                    if (i2 != i1) { block = 11; continue; }
                case 10:
                    i22 = i0;
                    i18 = i1;
                    i2 = i3;
                    i9 = i4;
                    i19 = i5;
                    i17 = i6;
                    o25 = o10;
                    i8 = i11;
                    i20 = i16;
                    block = 85; continue;
                case 11:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).a;
                    i19 = i2 + 1;
                    i1 = ((int[]) o1)[i19];
                    i7 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.w0(i1);
                    l11 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i1);
                    i19 = i4;
                    i4 = 17;
                    l20 = l11;
                    if (i7 > i4) { block = 64; continue; }
                case 12:
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).a;
                    i12 = i2 + 2;
                    i4 = ((int[]) o4)[i12];
                    i12 = i4 >>> 20;
                    i11 = 1;
                    i12 = i11 << i12;
                    i11 = 0xfffff;
                    i4 = i4 & i11;
                    i17 = i12;
                    if (i4 == i6) { block = 16; continue; }
                case 13:
                    if (i6 == i11) { block = 15; continue; }
                case 14:
                    l11 = (long) i6;
                    ((api.sun.misc.Unsafe) o10).putInt(o14, l11, i5);
                case 15:
                    l5 = (long) i4;
                    i5 = ((api.sun.misc.Unsafe) o10).getInt(o14, l5);
                    i12 = i4;
                    i11 = i5;
                    block = 17; continue;
                case 16:
                    i11 = i5;
                    i12 = i6;
                case 17:
                    i4 = 5;
                    switch (i7) {
                        case 0: block = 61; continue;
                        case 1: block = 59; continue;
                        case 2: block = 57; continue;
                        case 3: block = 57; continue;
                        case 4: block = 55; continue;
                        case 5: block = 53; continue;
                        case 6: block = 50; continue;
                        case 7: block = 45; continue;
                        case 8: block = 40; continue;
                        case 9: block = 38; continue;
                        case 10: block = 36; continue;
                        case 11: block = 55; continue;
                        case 12: block = 30; continue;
                        case 13: block = 50; continue;
                        case 14: block = 53; continue;
                        case 15: block = 27; continue;
                        case 16: block = 22; continue;
                        case 17: block = 19; continue;
                    }
                case 18:
                    o7 = arg2;
                    i22 = i0;
                    i6 = i2;
                    arg3 = i12;
                    i12 = i19;
                    i18 = -1;
                    block = 63; continue;
                case 19:
                    i1 = 3;
                    if (i8 != i1) { block = 21; continue; }
                case 20:
                    o7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).S(o14, i2);
                    i1 = i0 << 3;
                    i5 = i1 | 4;
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).v(i2);
                    i22 = i0;
                    o0 = o7;
                    i18 = -1;
                    i8 = i2;
                    o2 = arg2;
                    i6 = i19;
                    i4 = arg4;
                    arg3 = i12;
                    i12 = i6;
                    o6 = arg6;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.N(o0, o1, o2, i3, i4, i5, o6);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).u0(o14, i8, o7);
                    i5 = i11 | i17;
                    i6 = arg3;
                    i11 = arg5;
                    i2 = i8;
                    i3 = i12;
                    i1 = i22;
                    o12 = arg2;
                    block = 1; continue;
                case 21:
                    i22 = i0;
                    arg3 = i12;
                    i12 = i19;
                    i18 = -1;
                    o7 = arg2;
                    i6 = i2;
                    block = 63; continue;
                case 22:
                    i22 = i0;
                    i6 = i2;
                    arg3 = i12;
                    i12 = i19;
                    i18 = -1;
                    o7 = arg2;
                    if (i8 != 0) { block = 63; continue; }
                case 23:
                    l4 = l20;
                    i8 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(o7, i3, o9);
                    l0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o9).b;
                    l19 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.c(l0);
                    o0 = o10;
                    o1 = arg1;
                    l2 = l4;
                    l4 = l19;
                    ((api.sun.misc.Unsafe) o0).putLong(o1, l2, l4);
                case 24:
                    i5 = i11 | i17;
                    i11 = arg5;
                    i2 = i6;
                    i0 = i8;
                case 25:
                    i3 = i12;
                    i1 = i22;
                    i6 = arg3;
                case 26:
                    o12 = o7;
                    block = 1; continue;
                case 27:
                    o7 = arg2;
                    i22 = i0;
                    i6 = i2;
                    arg3 = i12;
                    i12 = i19;
                    l4 = l20;
                    i18 = -1;
                    if (i8 != 0) { block = 63; continue; }
                case 28:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(o7, i3, o9);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o9).a;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.b(i1);
                    ((api.sun.misc.Unsafe) o10).putInt(o14, l4, i1);
                case 29:
                    i5 = i11 | i17;
                    i11 = arg5;
                    i2 = i6;
                    block = 25; continue;
                case 30:
                    o7 = arg2;
                    i22 = i0;
                    i6 = i2;
                    arg3 = i12;
                    i12 = i19;
                    l4 = l20;
                    i18 = -1;
                    if (i8 != 0) { block = 63; continue; }
                case 31:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(o7, i3, o9);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o9).a;
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).t(i6);
                    if (o2 == null) { block = 35; continue; }
                case 32:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$e) o2).a(i1);
                    if (i2 == 0) { block = 34; continue; }
                case 33:
                    block = 35; continue;
                case 34:
                    o2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.w(arg1);
                    l3 = (long) i1;
                    o1 = api.java.lang.Long.valueOf(l3);
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite) o2).n(i12, o1);
                    i2 = i6;
                    i5 = i11;
                    i3 = i12;
                    i1 = i22;
                    i6 = arg3;
                    i11 = arg5;
                    block = 26; continue;
                case 35:
                    ((api.sun.misc.Unsafe) o10).putInt(o14, l4, i1);
                    block = 29; continue;
                case 36:
                    o7 = arg2;
                    i22 = i0;
                    i6 = i2;
                    arg3 = i12;
                    i12 = i19;
                    l4 = l20;
                    i0 = 2;
                    i18 = -1;
                    if (i8 != i0) { block = 63; continue; }
                case 37:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.b(o7, i3, o9);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o9).c;
                    ((api.sun.misc.Unsafe) o10).putObject(o14, l4, o1);
                    block = 29; continue;
                case 38:
                    o7 = arg2;
                    i22 = i0;
                    i6 = i2;
                    arg3 = i12;
                    i12 = i19;
                    i0 = 2;
                    i18 = -1;
                    if (i8 != i0) { block = 63; continue; }
                case 39:
                    o8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).S(o14, i6);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).v(i6);
                    o0 = o8;
                    o2 = arg2;
                    i4 = arg4;
                    o5 = arg6;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.O(o0, o1, o2, i3, i4, o5);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).u0(o14, i6, o8);
                    block = 29; continue;
                case 40:
                    o7 = arg2;
                    i22 = i0;
                    i6 = i2;
                    arg3 = i12;
                    i12 = i19;
                    l4 = l20;
                    i0 = 2;
                    i18 = -1;
                    if (i8 != i0) { block = 63; continue; }
                case 41:
                    i0 = 0x20000000;
                    i0 = i0 & i1;
                    if (i0 != 0) { block = 43; continue; }
                case 42:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.C(o7, i3, o9);
                    block = 44; continue;
                case 43:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.F(o7, i3, o9);
                case 44:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o9).c;
                    ((api.sun.misc.Unsafe) o10).putObject(o14, l4, o1);
                    block = 29; continue;
                case 45:
                    o7 = arg2;
                    i22 = i0;
                    i6 = i2;
                    arg3 = i12;
                    i12 = i19;
                    l4 = l20;
                    i18 = -1;
                    if (i8 != 0) { block = 63; continue; }
                case 46:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(o7, i3, o9);
                    l1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o9).b;
                    l19 = 0L;
                    i1 = Long.compare(l1, l19);
                    if (i1 == 0) { block = 48; continue; }
                case 47:
                    i1 = 1;
                    block = 49; continue;
                case 48:
                    i1 = i16;
                case 49:
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.H(o14, l4, i1);
                    block = 29; continue;
                case 50:
                    o7 = arg2;
                    i22 = i0;
                    i6 = i2;
                    arg3 = i12;
                    i12 = i19;
                    l1 = l20;
                    i18 = -1;
                    if (i8 != i4) { block = 63; continue; }
                case 51:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.h(o7, i3);
                    ((api.sun.misc.Unsafe) o10).putInt(o14, l1, i0);
                case 52:
                    i0 = i3 + 4;
                    block = 29; continue;
                case 53:
                    o7 = arg2;
                    i22 = i0;
                    i6 = i2;
                    arg3 = i12;
                    i12 = i19;
                    l1 = l20;
                    i0 = 1;
                    i18 = -1;
                    if (i8 != i0) { block = 63; continue; }
                case 54:
                    l4 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.j(o7, i3);
                    o0 = o10;
                    l20 = l1;
                    o1 = arg1;
                    i8 = i3;
                    l2 = l20;
                    ((api.sun.misc.Unsafe) o0).putLong(o1, l2, l4);
                    i0 = i8 + 8;
                    block = 29; continue;
                case 55:
                    o7 = arg2;
                    i22 = i0;
                    i6 = i2;
                    arg3 = i12;
                    i12 = i19;
                    i18 = -1;
                    if (i8 != 0) { block = 63; continue; }
                case 56:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(o7, i3, o9);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o9).a;
                    l4 = l20;
                    ((api.sun.misc.Unsafe) o10).putInt(o14, l4, i1);
                    block = 29; continue;
                case 57:
                    o7 = arg2;
                    i22 = i0;
                    i6 = i2;
                    arg3 = i12;
                    i12 = i19;
                    l4 = l20;
                    i18 = -1;
                    if (i8 != 0) { block = 63; continue; }
                case 58:
                    i8 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(o7, i3, o9);
                    l2 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o9).b;
                    o0 = o10;
                    o1 = arg1;
                    l19 = l2;
                    l2 = l4;
                    l4 = l19;
                    ((api.sun.misc.Unsafe) o0).putLong(o1, l2, l4);
                    block = 24; continue;
                case 59:
                    o7 = arg2;
                    i22 = i0;
                    i6 = i2;
                    arg3 = i12;
                    i12 = i19;
                    l0 = l20;
                    i18 = -1;
                    if (i8 != i4) { block = 63; continue; }
                case 60:
                    i2 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.l(o7, i3));
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.O(o14, l0, Float.intBitsToFloat(i2));
                    block = 52; continue;
                case 61:
                    o7 = arg2;
                    i22 = i0;
                    i6 = i2;
                    arg3 = i12;
                    i12 = i19;
                    l0 = l20;
                    i2 = 1;
                    i18 = -1;
                    if (i8 != i2) { block = 63; continue; }
                case 62:
                    l4 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.d(o7, i3));
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.N(o14, l0, Double.longBitsToDouble(l4));
                    i0 = i3 + 8;
                    block = 29; continue;
                case 63:
                    i17 = arg3;
                    i8 = arg5;
                    i2 = i3;
                    i20 = i6;
                    o25 = o10;
                    i19 = i11;
                    i9 = i12;
                    block = 85; continue;
                case 64:
                    i22 = i0;
                    i11 = i2;
                    i17 = i6;
                    i12 = i19;
                    i18 = -1;
                    i19 = i5;
                    l5 = l20;
                    i0 = 27;
                    if (i7 != i0) { block = 73; continue; }
                case 65:
                    i0 = 2;
                    if (i8 != i0) { block = 72; continue; }
                case 66:
                    o0 = ((api.sun.misc.Unsafe) o10).getObject(o14, l5);
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.Internal$i.class);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$i) o0).H0();
                    if (i1 != 0) { block = 71; continue; }
                case 67:
                    i1 = ((api.java.util.List) o0).size();
                    if (i1 != 0) { block = 69; continue; }
                case 68:
                    i1 = 10;
                    block = 70; continue;
                case 69:
                    i1 = i1 * 2;
                case 70:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$i) o0).B(i1);
                    ((api.sun.misc.Unsafe) o10).putObject(o14, l5, o0);
                case 71:
                    o5 = o0;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).v(i11);
                    i1 = i12;
                    o2 = arg2;
                    i4 = arg4;
                    o6 = arg6;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.q(o0, i1, o2, i3, i4, o5, o6);
                    i2 = i11;
                    i3 = i12;
                    i6 = i17;
                    i5 = i19;
                    i1 = i22;
                    o12 = arg2;
                    i11 = arg5;
                    block = 1; continue;
                case 72:
                    i15 = i3;
                    o25 = o10;
                    i20 = i11;
                    i21 = i12;
                    block = 82; continue;
                case 73:
                    i0 = 49;
                    if (i7 > i0) { block = 78; continue; }
                case 74:
                    l1 = (long) i1;
                    o0 = self;
                    l20 = l1;
                    o1 = arg1;
                    o2 = arg2;
                    i4 = i3;
                    i15 = i4;
                    i4 = arg4;
                    l23 = l5;
                    i5 = i12;
                    i6 = i22;
                    arg3 = i7;
                    i7 = i8;
                    i8 = i11;
                    o25 = o10;
                    l9 = l20;
                    i20 = i11;
                    i11 = arg3;
                    i21 = i12;
                    l12 = l23;
                    o14 = arg6;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i0(o1, o2, i3, i4, i5, i6, i7, i8, l9, i11, l12, o14);
                    if (i0 == i15) { block = 76; continue; }
                case 75:
                    o15 = self;
                    o14 = arg1;
                    o12 = arg2;
                    i13 = arg4;
                    i11 = arg5;
                    o9 = arg6;
                    i6 = i17;
                    i5 = i19;
                    i2 = i20;
                    i3 = i21;
                    i1 = i22;
                    o10 = o25;
                    block = 1; continue;
                case 76:
                    i8 = arg5;
                    i2 = i0;
                case 77:
                    i9 = i21;
                    block = 85; continue;
                case 78:
                    i15 = i3;
                    l23 = l5;
                    arg3 = i7;
                    o25 = o10;
                    i20 = i11;
                    i21 = i12;
                    i0 = 50;
                    i9 = arg3;
                    if (i9 != i0) { block = 83; continue; }
                case 79:
                    i0 = 2;
                    if (i8 != i0) { block = 82; continue; }
                case 80:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    i3 = i15;
                    i4 = arg4;
                    i5 = i20;
                    l6 = l23;
                    o8 = arg6;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).e0(o1, o2, i3, i4, i5, l6, o8);
                    if (i0 == i15) { block = 76; continue; }
                case 81:
                    block = 75; continue;
                case 82:
                    i8 = arg5;
                    i2 = i15;
                    block = 77; continue;
                case 83:
                    o0 = self;
                    i10 = i1;
                    o1 = arg1;
                    o2 = arg2;
                    i3 = i15;
                    i4 = arg4;
                    i5 = i21;
                    i6 = i22;
                    i7 = i8;
                    i8 = i10;
                    l10 = l23;
                    i12 = i20;
                    o13 = arg6;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).f0(o1, o2, i3, i4, i5, i6, i7, i8, i9, l10, i12, o13);
                    if (i0 == i15) { block = 76; continue; }
                case 84:
                    block = 75; continue;
                case 85:
                    if (i9 != i8) { block = 88; continue; }
                case 86:
                    if (i8 == 0) { block = 88; continue; }
                case 87:
                    i1 = 0xfffff;
                    o10 = self;
                    i6 = i2;
                    i0 = i17;
                    i5 = i19;
                    block = 94; continue;
                case 88:
                    o10 = self;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o10).f;
                    o11 = arg6;
                    if (i0 == 0) { block = 91; continue; }
                case 89:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o11).d;
                    o1 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
                    if (o0 == o1) { block = 91; continue; }
                case 90:
                    o5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o10).e;
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o10).o;
                    i0 = i9;
                    o1 = arg2;
                    i3 = arg4;
                    o4 = arg1;
                    o7 = arg6;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.g(i0, o1, i2, i3, o4, o5, o6, o7);
                    block = 92; continue;
                case 91:
                    o4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.w(arg1);
                    i0 = i9;
                    o1 = arg2;
                    i3 = arg4;
                    o5 = arg6;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.G(i0, o1, i2, i3, o4, o5);
                case 92:
                    o14 = arg1;
                    o12 = arg2;
                    i13 = arg4;
                    i3 = i9;
                    o15 = o10;
                    o9 = o11;
                    i6 = i17;
                    i5 = i19;
                    i2 = i20;
                    i1 = i22;
                    o10 = o25;
                    i11 = i8;
                    block = 1; continue;
                case 93:
                    i19 = i5;
                    i17 = i6;
                    o25 = o10;
                    i8 = i11;
                    o10 = o15;
                    i6 = i0;
                    i9 = i3;
                    i0 = i17;
                    i1 = 0xfffff;
                case 94:
                    if (i0 == i1) { block = 96; continue; }
                case 95:
                    l0 = (long) i0;
                    o7 = arg1;
                    o2 = o25;
                    ((api.sun.misc.Unsafe) o2).putInt(o7, l0, i5);
                    block = 97; continue;
                case 96:
                    o7 = arg1;
                case 97:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o10).k;
                    i1 = 0;
                    o1 = null;
                    i11 = i0;
                    o3 = o1;
                case 98:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o10).l;
                    if (i11 >= i0) { block = 100; continue; }
                case 99:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o10).j;
                    i2 = ((int[]) o0)[i11];
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o10).o;
                    o0 = self;
                    o1 = arg1;
                    o5 = arg1;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).q(o1, i2, o3, o4, o5);
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.class);
                    i11 = i11 + 1;
                    block = 98; continue;
                case 100:
                    if (o3 == null) { block = 102; continue; }
                case 101:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o10).o;
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o0).o(o7, o3);
                case 102:
                    if (i8 != 0) { block = 106; continue; }
                case 103:
                    i0 = arg4;
                    if (i6 != i0) { block = 105; continue; }
                case 104:
                    block = 108; continue;
                case 105:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.h();
                    throw (Throwable) o0;
                case 106:
                    i0 = arg4;
                    if (i6 > i0) { block = 109; continue; }
                case 107:
                    if (i9 != i8) { block = 109; continue; }
                case 108:
                    return i6;
                case 109:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.h();
                    throw (Throwable) o0;
            }
        }
    }

    /** h(Ljava/lang/Object;)I */
    public static int h(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).h;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).y(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).x(arg1);
                case 3:
                    return iA1;
            }
        }
    }

    /** h0(Ljava/lang/Object;[BIILcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int h0(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o28 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i22 = 0, i23 = 0, i26 = 0, i27 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l9 = 0L, l10 = 0L, l12 = 0L, l20 = 0L, l22 = 0L, l23 = 0L, l24 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o15 = self;
                    o14 = arg1;
                    o12 = arg2;
                    i13 = arg4;
                    o11 = arg5;
                    api.com.google.crypto.tink.shaded.protobuf.MessageSchema.m(arg1);
                    o9 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s;
                    i16 = 0;
                    o16 = null;
                    i8 = -1;
                    i0 = arg3;
                    i1 = i8;
                    i2 = i16;
                    i6 = i2;
                    i7 = 0xfffff;
                case 1:
                    if (i0 >= i13) { block = 84; continue; }
                case 2:
                    i3 = i0 + 1;
                    i0 = ((byte[]) o12)[i0];
                    if (i0 >= 0) { block = 4; continue; }
                case 3:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.H(i0, o12, i3, o11);
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o11).a;
                    i4 = i0;
                    i17 = i3;
                    block = 5; continue;
                case 4:
                    i17 = i0;
                    i4 = i3;
                case 5:
                    i5 = i17 >>> 3;
                    i3 = i17 & 7;
                    if (i5 <= i1) { block = 8; continue; }
                case 6:
                    i2 = i2 / 3;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).k0(i5, i2);
                case 7:
                    i2 = i0;
                    block = 9; continue;
                case 8:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).j0(i5);
                    block = 7; continue;
                case 9:
                    if (i2 != i8) { block = 11; continue; }
                case 10:
                    i2 = i4;
                    i18 = i5;
                    i19 = i8;
                    o28 = o9;
                    i27 = i16;
                    block = 83; continue;
                case 11:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).a;
                    i1 = i2 + 1;
                    i1 = ((int[]) o0)[i1];
                    i0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.w0(i1);
                    l10 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i1);
                    i8 = 17;
                    arg3 = i5;
                    if (i0 > i8) { block = 61; continue; }
                case 12:
                    o8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).a;
                    i20 = i2 + 2;
                    i8 = ((int[]) o8)[i20];
                    i20 = i8 >>> 20;
                    i5 = 1;
                    i20 = i5 << i20;
                    l22 = l10;
                    i10 = 0xfffff;
                    i8 = i8 & i10;
                    if (i8 == i7) { block = 18; continue; }
                case 13:
                    if (i7 == i10) { block = 15; continue; }
                case 14:
                    l10 = (long) i7;
                    ((api.sun.misc.Unsafe) o9).putInt(o14, l10, i6);
                    i10 = 0xfffff;
                case 15:
                    if (i8 == i10) { block = 17; continue; }
                case 16:
                    l6 = (long) i8;
                    i6 = ((api.sun.misc.Unsafe) o9).getInt(o14, l6);
                case 17:
                    i7 = i8;
                case 18:
                    i8 = 5;
                    switch (i0) {
                        case 0: block = 58; continue;
                        case 1: block = 56; continue;
                        case 2: block = 54; continue;
                        case 3: block = 54; continue;
                        case 4: block = 52; continue;
                        case 5: block = 49; continue;
                        case 6: block = 47; continue;
                        case 7: block = 42; continue;
                        case 8: block = 35; continue;
                        case 9: block = 33; continue;
                        case 10: block = 31; continue;
                        case 11: block = 52; continue;
                        case 12: block = 28; continue;
                        case 13: block = 47; continue;
                        case 14: block = 49; continue;
                        case 15: block = 24; continue;
                        case 16: block = 21; continue;
                    }
                case 19:
                    i18 = arg3;
                    o11 = arg5;
                    i8 = i2;
                case 20:
                    i10 = i4;
                    arg3 = i6;
                    block = 60; continue;
                case 21:
                    if (i3 != 0) { block = 19; continue; }
                case 22:
                    o11 = arg5;
                    l0 = l22;
                    i8 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(o12, i4, o11);
                    l3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o11).b;
                    l4 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.c(l3);
                    o0 = o9;
                    o1 = arg1;
                    i17 = i8;
                    i8 = i2;
                    l2 = l22;
                    i18 = arg3;
                    ((api.sun.misc.Unsafe) o0).putLong(o1, l2, l4);
                    i6 = i6 | i20;
                    i2 = i8;
                    i0 = i17;
                case 23:
                    i1 = i18;
                    i8 = -1;
                    block = 1; continue;
                case 24:
                    i18 = arg3;
                    o11 = arg5;
                    i8 = i2;
                    if (i3 != 0) { block = 20; continue; }
                case 25:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(o12, i4, o11);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o11).a;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.b(i1);
                    l2 = l22;
                    ((api.sun.misc.Unsafe) o9).putInt(o14, l2, i1);
                case 26:
                    i6 = i6 | i20;
                case 27:
                    i2 = i8;
                    block = 23; continue;
                case 28:
                    i18 = arg3;
                    o11 = arg5;
                    i8 = i2;
                    l0 = l22;
                    if (i3 != 0) { block = 20; continue; }
                case 29:
                    i2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(o12, i4, o11);
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o11).a;
                    ((api.sun.misc.Unsafe) o9).putInt(o14, l0, i3);
                case 30:
                    i6 = i6 | i20;
                    i0 = i2;
                    block = 27; continue;
                case 31:
                    i18 = arg3;
                    o11 = arg5;
                    i8 = i2;
                    l0 = l22;
                    i2 = 2;
                    if (i3 != i2) { block = 20; continue; }
                case 32:
                    i2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.b(o12, i4, o11);
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o11).c;
                    ((api.sun.misc.Unsafe) o9).putObject(o14, l0, o3);
                    block = 30; continue;
                case 33:
                    i18 = arg3;
                    o11 = arg5;
                    i8 = i2;
                    i2 = 2;
                    if (i3 != i2) { block = 20; continue; }
                case 34:
                    o5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).S(o14, i8);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).v(i8);
                    o0 = o5;
                    o2 = arg2;
                    i3 = i4;
                    i4 = arg4;
                    o10 = o5;
                    o5 = arg5;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.O(o0, o1, o2, i3, i4, o5);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).u0(o14, i8, o10);
                    block = 26; continue;
                case 35:
                    i18 = arg3;
                    o11 = arg5;
                    i8 = i2;
                    arg3 = i6;
                    l5 = l22;
                    i0 = 2;
                    if (i3 != i0) { block = 41; continue; }
                case 36:
                    i0 = 0x20000000;
                    i0 = i0 & i1;
                    if (i0 != 0) { block = 38; continue; }
                case 37:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.C(o12, i4, o11);
                    block = 39; continue;
                case 38:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.F(o12, i4, o11);
                case 39:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o11).c;
                    ((api.sun.misc.Unsafe) o9).putObject(o14, l5, o1);
                case 40:
                    i6 = arg3 | i20;
                    block = 27; continue;
                case 41:
                    i10 = i4;
                    block = 60; continue;
                case 42:
                    i18 = arg3;
                    o11 = arg5;
                    i8 = i2;
                    i0 = i5;
                    arg3 = i6;
                    l5 = l22;
                    if (i3 != 0) { block = 41; continue; }
                case 43:
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(o12, i4, o11);
                    l2 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o11).b;
                    l23 = 0L;
                    i2 = Long.compare(l2, l23);
                    if (i2 == 0) { block = 45; continue; }
                case 44:
                    block = 46; continue;
                case 45:
                    i0 = i16;
                case 46:
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.H(o14, l5, i0);
                    i6 = arg3 | i20;
                    i0 = i1;
                    block = 27; continue;
                case 47:
                    i18 = arg3;
                    o11 = arg5;
                    arg3 = i6;
                    i0 = i8;
                    l5 = l22;
                    i8 = i2;
                    if (i3 != i0) { block = 41; continue; }
                case 48:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.h(o12, i4);
                    ((api.sun.misc.Unsafe) o9).putInt(o14, l5, i0);
                    i0 = i4 + 4;
                    block = 40; continue;
                case 49:
                    i18 = arg3;
                    o11 = arg5;
                    i8 = i2;
                    i0 = i5;
                    arg3 = i6;
                    l5 = l22;
                    if (i3 != i0) { block = 41; continue; }
                case 50:
                    l23 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.j(o12, i4);
                    o0 = o9;
                    o1 = arg1;
                    l2 = l5;
                    i10 = i4;
                    l4 = l23;
                    ((api.sun.misc.Unsafe) o0).putLong(o1, l2, l4);
                case 51:
                    i0 = i10 + 8;
                    block = 40; continue;
                case 52:
                    i18 = arg3;
                    o11 = arg5;
                    i8 = i2;
                    i10 = i4;
                    arg3 = i6;
                    l5 = l22;
                    if (i3 != 0) { block = 60; continue; }
                case 53:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(o12, i10, o11);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o11).a;
                    ((api.sun.misc.Unsafe) o9).putInt(o14, l5, i1);
                    block = 40; continue;
                case 54:
                    i18 = arg3;
                    o11 = arg5;
                    i8 = i2;
                    i10 = i4;
                    arg3 = i6;
                    l5 = l22;
                    if (i3 != 0) { block = 60; continue; }
                case 55:
                    i10 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(o12, i10, o11);
                    l2 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) o11).b;
                    o0 = o9;
                    o1 = arg1;
                    l23 = l2;
                    l2 = l5;
                    l4 = l23;
                    ((api.sun.misc.Unsafe) o0).putLong(o1, l2, l4);
                    i6 = arg3 | i20;
                    i2 = i8;
                    i0 = i10;
                    block = 23; continue;
                case 56:
                    i18 = arg3;
                    o11 = arg5;
                    i10 = i4;
                    arg3 = i6;
                    i0 = i8;
                    l5 = l22;
                    i8 = i2;
                    if (i3 != i0) { block = 60; continue; }
                case 57:
                    i0 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.l(o12, i10));
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.O(o14, l5, Float.intBitsToFloat(i0));
                    i0 = i10 + 4;
                    block = 40; continue;
                case 58:
                    i18 = arg3;
                    o11 = arg5;
                    i8 = i2;
                    i10 = i4;
                    i0 = i5;
                    arg3 = i6;
                    l5 = l22;
                    if (i3 != i0) { block = 60; continue; }
                case 59:
                    l0 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.d(o12, i10));
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.N(o14, l5, Double.longBitsToDouble(l0));
                    block = 51; continue;
                case 60:
                    i6 = arg3;
                    i27 = i8;
                    o28 = o9;
                    i2 = i10;
                    i19 = -1;
                    block = 83; continue;
                case 61:
                    i18 = arg3;
                    i8 = i2;
                    i20 = i6;
                    l5 = l10;
                    o11 = arg5;
                    i10 = i4;
                    i2 = 27;
                    if (i0 != i2) { block = 70; continue; }
                case 62:
                    i2 = 2;
                    if (i3 != i2) { block = 69; continue; }
                case 63:
                    o0 = ((api.sun.misc.Unsafe) o9).getObject(o14, l5);
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.Internal$i.class);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$i) o0).H0();
                    if (i1 != 0) { block = 68; continue; }
                case 64:
                    i1 = ((api.java.util.List) o0).size();
                    if (i1 != 0) { block = 66; continue; }
                case 65:
                    i1 = 10;
                    block = 67; continue;
                case 66:
                    i1 = i1 * 2;
                case 67:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$i) o0).B(i1);
                    ((api.sun.misc.Unsafe) o9).putObject(o14, l5, o0);
                case 68:
                    o5 = o0;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o15).v(i8);
                    i1 = i17;
                    o2 = arg2;
                    i3 = i10;
                    i4 = arg4;
                    i10 = i20;
                    o6 = arg5;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.q(o0, i1, o2, i3, i4, o5, o6);
                    i2 = i8;
                    i6 = i10;
                    block = 23; continue;
                case 69:
                    i22 = i7;
                    i27 = i8;
                    o28 = o9;
                    i15 = i10;
                    i26 = i20;
                    i19 = -1;
                    block = 80; continue;
                case 70:
                    i4 = i20;
                    i2 = 49;
                    if (i0 > i2) { block = 76; continue; }
                case 71:
                    l1 = (long) i1;
                    arg3 = i0;
                    o0 = self;
                    l20 = l1;
                    o1 = arg1;
                    o2 = arg2;
                    i23 = i3;
                    i3 = i10;
                    i15 = i4;
                    i4 = arg4;
                    l24 = l5;
                    i5 = i17;
                    i6 = i18;
                    i26 = i15;
                    i15 = i7;
                    i7 = i23;
                    i27 = i8;
                    i19 = -1;
                    o28 = o9;
                    i22 = i15;
                    i15 = i10;
                    l9 = l20;
                    i11 = arg3;
                    l12 = l24;
                    o14 = arg5;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i0(o1, o2, i3, i4, i5, i6, i7, i8, l9, i11, l12, o14);
                    if (i0 == i15) { block = 74; continue; }
                case 72:
                    o15 = self;
                    o14 = arg1;
                    o12 = arg2;
                    i13 = arg4;
                    o11 = arg5;
                    i1 = i18;
                    i8 = i19;
                    i7 = i22;
                    i6 = i26;
                case 73:
                    i2 = i27;
                    o9 = o28;
                    block = 1; continue;
                case 74:
                    i2 = i0;
                case 75:
                    i7 = i22;
                    i6 = i26;
                    block = 83; continue;
                case 76:
                    arg3 = i0;
                    i23 = i3;
                    i26 = i4;
                    l24 = l5;
                    i22 = i7;
                    i27 = i8;
                    o28 = o9;
                    i15 = i10;
                    i19 = -1;
                    i0 = 50;
                    i9 = arg3;
                    if (i9 != i0) { block = 81; continue; }
                case 77:
                    i7 = i23;
                    i0 = 2;
                    if (i7 != i0) { block = 80; continue; }
                case 78:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    i3 = i15;
                    i4 = arg4;
                    i5 = i27;
                    l6 = l24;
                    o8 = arg5;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).e0(o1, o2, i3, i4, i5, l6, o8);
                    if (i0 == i15) { block = 74; continue; }
                case 79:
                    block = 72; continue;
                case 80:
                    i2 = i15;
                    block = 75; continue;
                case 81:
                    i7 = i23;
                    o0 = self;
                    i8 = i1;
                    o1 = arg1;
                    o2 = arg2;
                    i3 = i15;
                    i4 = arg4;
                    i5 = i17;
                    i6 = i18;
                    l10 = l24;
                    i12 = i27;
                    o13 = arg5;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).f0(o1, o2, i3, i4, i5, i6, i7, i8, i9, l10, i12, o13);
                    if (i0 == i15) { block = 74; continue; }
                case 82:
                    block = 72; continue;
                case 83:
                    o4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.w(arg1);
                    i0 = i17;
                    o1 = arg2;
                    i3 = arg4;
                    o5 = arg5;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.G(i0, o1, i2, i3, o4, o5);
                    o15 = self;
                    o14 = arg1;
                    o12 = arg2;
                    i13 = arg4;
                    o11 = arg5;
                    i1 = i18;
                    i8 = i19;
                    block = 73; continue;
                case 84:
                    i26 = i6;
                    o28 = o9;
                    i1 = 0xfffff;
                    if (i7 == i1) { block = 86; continue; }
                case 85:
                    l1 = (long) i7;
                    o3 = arg1;
                    i6 = i26;
                    o4 = o28;
                    ((api.sun.misc.Unsafe) o4).putInt(o3, l1, i6);
                case 86:
                    i1 = arg4;
                    if (i0 != i1) { block = 88; continue; }
                case 87:
                    return i0;
                case 88:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.h();
                    throw (Throwable) o0;
            }
        }
    }

    /** i()Ljava/lang/Object; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).m;
        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).e;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.NewInstanceSchema) o0).a(o1);
        return o0;
    }

    /** i0(Ljava/lang/Object;[BIIIIIIJIJLcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int i0(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9, int arg10, long arg11, Object arg12) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, oA6 = null, oA7 = null, oA8 = null, oA9 = null, oA10 = null, oA11 = null, oA12 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i11 = 0, i12 = 0, iA9 = 0, iA10 = 0;
        long l1 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o3 = arg2;
                    i4 = arg3;
                    i2 = arg7;
                    i8 = arg8;
                    l5 = arg11;
                    o7 = arg12;
                    o9 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s;
                    o10 = ((api.sun.misc.Unsafe) o9).getObject(arg1, l5);
                    o10 = bridge.Runtime.cast(o10, api.com.google.crypto.tink.shaded.protobuf.Internal$i.class);
                    i11 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$i) o10).H0();
                    i12 = 2;
                    if (i11 != 0) { block = 5; continue; }
                case 1:
                    i11 = ((api.java.util.List) o10).size();
                    if (i11 != 0) { block = 3; continue; }
                case 2:
                    i11 = 10;
                    block = 4; continue;
                case 3:
                    i11 = i11 * i12;
                case 4:
                    o10 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$i) o10).B(i11);
                    ((api.sun.misc.Unsafe) o9).putObject(arg1, l5, o10);
                case 5:
                    i5 = 1;
                    i6 = 5;
                    switch (arg10) {
                        case 18: block = 54; continue;
                        case 19: block = 50; continue;
                        case 20: block = 46; continue;
                        case 21: block = 46; continue;
                        case 22: block = 42; continue;
                        case 23: block = 38; continue;
                        case 24: block = 34; continue;
                        case 25: block = 30; continue;
                        case 26: block = 26; continue;
                        case 27: block = 24; continue;
                        case 28: block = 22; continue;
                        case 29: block = 42; continue;
                        case 30: block = 17; continue;
                        case 31: block = 34; continue;
                        case 32: block = 38; continue;
                        case 33: block = 13; continue;
                        case 34: block = 9; continue;
                        case 35: block = 54; continue;
                        case 36: block = 50; continue;
                        case 37: block = 46; continue;
                        case 38: block = 46; continue;
                        case 39: block = 42; continue;
                        case 40: block = 38; continue;
                        case 41: block = 34; continue;
                        case 42: block = 30; continue;
                        case 43: block = 42; continue;
                        case 44: block = 17; continue;
                        case 45: block = 34; continue;
                        case 46: block = 38; continue;
                        case 47: block = 13; continue;
                        case 48: block = 9; continue;
                        case 49: block = 7; continue;
                    }
                case 6:
                    block = 58; continue;
                case 7:
                    i1 = 3;
                    if (i2 != i1) { block = 58; continue; }
                case 8:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i8);
                    oA6 = o1;
                    arg7 = arg5;
                    oA8 = arg2;
                    iA9 = arg3;
                    iA10 = arg4;
                    oA11 = o10;
                    oA12 = arg12;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.o(oA6, arg7, oA8, iA9, iA10, oA11, oA12);
                    block = 59; continue;
                case 9:
                    if (i2 != i12) { block = 11; continue; }
                case 10:
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.x(arg2, i4, o10, o7);
                    block = 59; continue;
                case 11:
                    if (i2 != 0) { block = 58; continue; }
                case 12:
                    oA6 = arg2;
                    arg7 = arg3;
                    arg8 = arg4;
                    oA9 = o10;
                    oA10 = arg12;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.B(arg5, oA6, arg7, arg8, oA9, oA10);
                    block = 59; continue;
                case 13:
                    if (i2 != i12) { block = 15; continue; }
                case 14:
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.w(arg2, i4, o10, o7);
                    block = 59; continue;
                case 15:
                    if (i2 != 0) { block = 58; continue; }
                case 16:
                    oA6 = arg2;
                    arg7 = arg3;
                    arg8 = arg4;
                    oA9 = o10;
                    oA10 = arg12;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.A(arg5, oA6, arg7, arg8, oA9, oA10);
                    block = 59; continue;
                case 17:
                    if (i2 != i12) { block = 19; continue; }
                case 18:
                    i2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.y(arg2, i4, o10, o7);
                    block = 21; continue;
                case 19:
                    if (i2 != 0) { block = 58; continue; }
                case 20:
                    i2 = arg5;
                    o3 = arg2;
                    i4 = arg3;
                    i5 = arg4;
                    o6 = o10;
                    o7 = arg12;
                    i2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.J(i2, o3, i4, i5, o6, o7);
                case 21:
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).t(i8);
                    i4 = 0;
                    o4 = null;
                    o5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).o;
                    oA7 = arg1;
                    arg8 = arg6;
                    oA9 = o10;
                    oA10 = o3;
                    oA11 = o4;
                    oA12 = o5;
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.A(oA7, arg8, oA9, oA10, oA11, oA12);
                    i1 = i2;
                    block = 59; continue;
                case 22:
                    if (i2 != i12) { block = 58; continue; }
                case 23:
                    oA6 = arg2;
                    arg7 = arg3;
                    arg8 = arg4;
                    oA9 = o10;
                    oA10 = arg12;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.c(arg5, oA6, arg7, arg8, oA9, oA10);
                    block = 59; continue;
                case 24:
                    if (i2 != i12) { block = 58; continue; }
                case 25:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i8);
                    oA6 = o1;
                    arg7 = arg5;
                    oA8 = arg2;
                    iA9 = arg3;
                    iA10 = arg4;
                    oA11 = o10;
                    oA12 = arg12;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.q(oA6, arg7, oA8, iA9, iA10, oA11, oA12);
                    block = 59; continue;
                case 26:
                    if (i2 != i12) { block = 58; continue; }
                case 27:
                    l1 = 536870912L;
                    l1 = arg9 & l1;
                    l5 = 0L;
                    i1 = Long.compare(l1, l5);
                    if (i1 != 0) { block = 29; continue; }
                case 28:
                    oA6 = arg2;
                    arg7 = arg3;
                    arg8 = arg4;
                    oA9 = o10;
                    oA10 = arg12;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.D(arg5, oA6, arg7, arg8, oA9, oA10);
                    block = 59; continue;
                case 29:
                    oA6 = arg2;
                    arg7 = arg3;
                    arg8 = arg4;
                    oA9 = o10;
                    oA10 = arg12;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.E(arg5, oA6, arg7, arg8, oA9, oA10);
                    block = 59; continue;
                case 30:
                    if (i2 != i12) { block = 32; continue; }
                case 31:
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.r(arg2, i4, o10, o7);
                    block = 59; continue;
                case 32:
                    if (i2 != 0) { block = 58; continue; }
                case 33:
                    oA6 = arg2;
                    arg7 = arg3;
                    arg8 = arg4;
                    oA9 = o10;
                    oA10 = arg12;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.a(arg5, oA6, arg7, arg8, oA9, oA10);
                    block = 59; continue;
                case 34:
                    if (i2 != i12) { block = 36; continue; }
                case 35:
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.t(arg2, i4, o10, o7);
                    block = 59; continue;
                case 36:
                    if (i2 != i6) { block = 58; continue; }
                case 37:
                    oA6 = arg2;
                    arg7 = arg3;
                    arg8 = arg4;
                    oA9 = o10;
                    oA10 = arg12;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.i(arg5, oA6, arg7, arg8, oA9, oA10);
                    block = 59; continue;
                case 38:
                    if (i2 != i12) { block = 40; continue; }
                case 39:
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.u(arg2, i4, o10, o7);
                    block = 59; continue;
                case 40:
                    if (i2 != i5) { block = 58; continue; }
                case 41:
                    oA6 = arg2;
                    arg7 = arg3;
                    arg8 = arg4;
                    oA9 = o10;
                    oA10 = arg12;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.k(arg5, oA6, arg7, arg8, oA9, oA10);
                    block = 59; continue;
                case 42:
                    if (i2 != i12) { block = 44; continue; }
                case 43:
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.y(arg2, i4, o10, o7);
                    block = 59; continue;
                case 44:
                    if (i2 != 0) { block = 58; continue; }
                case 45:
                    oA6 = arg2;
                    arg7 = arg3;
                    arg8 = arg4;
                    oA9 = o10;
                    oA10 = arg12;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.J(arg5, oA6, arg7, arg8, oA9, oA10);
                    block = 59; continue;
                case 46:
                    if (i2 != i12) { block = 48; continue; }
                case 47:
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.z(arg2, i4, o10, o7);
                    block = 59; continue;
                case 48:
                    if (i2 != 0) { block = 58; continue; }
                case 49:
                    oA6 = arg2;
                    arg7 = arg3;
                    arg8 = arg4;
                    oA9 = o10;
                    oA10 = arg12;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.M(arg5, oA6, arg7, arg8, oA9, oA10);
                    block = 59; continue;
                case 50:
                    if (i2 != i12) { block = 52; continue; }
                case 51:
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.v(arg2, i4, o10, o7);
                    block = 59; continue;
                case 52:
                    if (i2 != i6) { block = 58; continue; }
                case 53:
                    oA6 = arg2;
                    arg7 = arg3;
                    arg8 = arg4;
                    oA9 = o10;
                    oA10 = arg12;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.m(arg5, oA6, arg7, arg8, oA9, oA10);
                    block = 59; continue;
                case 54:
                    if (i2 != i12) { block = 56; continue; }
                case 55:
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.s(arg2, i4, o10, o7);
                    block = 59; continue;
                case 56:
                    if (i2 != i5) { block = 58; continue; }
                case 57:
                    oA6 = arg2;
                    arg7 = arg3;
                    arg8 = arg4;
                    oA9 = o10;
                    oA10 = arg12;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.e(arg5, oA6, arg7, arg8, oA9, oA10);
                    block = 59; continue;
                case 58:
                    i1 = i4;
                case 59:
                    return i1;
            }
        }
    }

    /** j(Ljava/lang/Object;)I */
    public static int j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).a;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i1 >= i0) { block = 65; continue; }
                case 2:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).x0(i1);
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i1);
                    l5 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i3);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.w0(i3);
                    i7 = 37;
                    switch (i3) {
                        case 0: block = 63; continue;
                        case 1: block = 62; continue;
                        case 2: block = 61; continue;
                        case 3: block = 60; continue;
                        case 4: block = 59; continue;
                        case 5: block = 58; continue;
                        case 6: block = 57; continue;
                        case 7: block = 56; continue;
                        case 8: block = 55; continue;
                        case 9: block = 53; continue;
                        case 10: block = 52; continue;
                        case 11: block = 51; continue;
                        case 12: block = 50; continue;
                        case 13: block = 49; continue;
                        case 14: block = 48; continue;
                        case 15: block = 47; continue;
                        case 16: block = 46; continue;
                        case 17: block = 43; continue;
                        case 18: block = 42; continue;
                        case 19: block = 42; continue;
                        case 20: block = 42; continue;
                        case 21: block = 42; continue;
                        case 22: block = 42; continue;
                        case 23: block = 42; continue;
                        case 24: block = 42; continue;
                        case 25: block = 42; continue;
                        case 26: block = 42; continue;
                        case 27: block = 42; continue;
                        case 28: block = 42; continue;
                        case 29: block = 42; continue;
                        case 30: block = 42; continue;
                        case 31: block = 42; continue;
                        case 32: block = 42; continue;
                        case 33: block = 42; continue;
                        case 34: block = 42; continue;
                        case 35: block = 42; continue;
                        case 36: block = 42; continue;
                        case 37: block = 42; continue;
                        case 38: block = 42; continue;
                        case 39: block = 42; continue;
                        case 40: block = 42; continue;
                        case 41: block = 42; continue;
                        case 42: block = 42; continue;
                        case 43: block = 42; continue;
                        case 44: block = 42; continue;
                        case 45: block = 42; continue;
                        case 46: block = 42; continue;
                        case 47: block = 42; continue;
                        case 48: block = 42; continue;
                        case 49: block = 42; continue;
                        case 50: block = 41; continue;
                        case 51: block = 39; continue;
                        case 52: block = 37; continue;
                        case 53: block = 35; continue;
                        case 54: block = 33; continue;
                        case 55: block = 31; continue;
                        case 56: block = 29; continue;
                        case 57: block = 27; continue;
                        case 58: block = 25; continue;
                        case 59: block = 23; continue;
                        case 60: block = 21; continue;
                        case 61: block = 19; continue;
                        case 62: block = 17; continue;
                        case 63: block = 15; continue;
                        case 64: block = 13; continue;
                        case 65: block = 11; continue;
                        case 66: block = 9; continue;
                        case 67: block = 7; continue;
                        case 68: block = 4; continue;
                    }
                case 3:
                    block = 64; continue;
                case 4:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i4, i1);
                    if (i3 == 0) { block = 64; continue; }
                case 5:
                    o3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l5);
                    i2 = i2 * 53;
                    i3 = ((api.java.lang.Object) o3).$hashCode();
                case 6:
                    i2 = i2 + i3;
                    block = 64; continue;
                case 7:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i4, i1);
                    if (i3 == 0) { block = 64; continue; }
                case 8:
                    i2 = i2 * 53;
                    l3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(arg1, l5);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Internal.f(l3);
                    block = 6; continue;
                case 9:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i4, i1);
                    if (i3 == 0) { block = 64; continue; }
                case 10:
                    i2 = i2 * 53;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(arg1, l5);
                    block = 6; continue;
                case 11:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i4, i1);
                    if (i3 == 0) { block = 64; continue; }
                case 12:
                    i2 = i2 * 53;
                    l3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(arg1, l5);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Internal.f(l3);
                    block = 6; continue;
                case 13:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i4, i1);
                    if (i3 == 0) { block = 64; continue; }
                case 14:
                    i2 = i2 * 53;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(arg1, l5);
                    block = 6; continue;
                case 15:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i4, i1);
                    if (i3 == 0) { block = 64; continue; }
                case 16:
                    i2 = i2 * 53;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(arg1, l5);
                    block = 6; continue;
                case 17:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i4, i1);
                    if (i3 == 0) { block = 64; continue; }
                case 18:
                    i2 = i2 * 53;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(arg1, l5);
                    block = 6; continue;
                case 19:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i4, i1);
                    if (i3 == 0) { block = 64; continue; }
                case 20:
                    i2 = i2 * 53;
                    o3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l5);
                    i3 = ((api.java.lang.Object) o3).$hashCode();
                    block = 6; continue;
                case 21:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i4, i1);
                    if (i3 == 0) { block = 64; continue; }
                case 22:
                    o3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l5);
                    i2 = i2 * 53;
                    i3 = ((api.java.lang.Object) o3).$hashCode();
                    block = 6; continue;
                case 23:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i4, i1);
                    if (i3 == 0) { block = 64; continue; }
                case 24:
                    i2 = i2 * 53;
                    o3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l5);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i3 = ((api.java.lang.String) o3).$hashCode();
                    block = 6; continue;
                case 25:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i4, i1);
                    if (i3 == 0) { block = 64; continue; }
                case 26:
                    i2 = i2 * 53;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Z(arg1, l5);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Internal.c(i3);
                    block = 6; continue;
                case 27:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i4, i1);
                    if (i3 == 0) { block = 64; continue; }
                case 28:
                    i2 = i2 * 53;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(arg1, l5);
                    block = 6; continue;
                case 29:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i4, i1);
                    if (i3 == 0) { block = 64; continue; }
                case 30:
                    i2 = i2 * 53;
                    l3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(arg1, l5);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Internal.f(l3);
                    block = 6; continue;
                case 31:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i4, i1);
                    if (i3 == 0) { block = 64; continue; }
                case 32:
                    i2 = i2 * 53;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(arg1, l5);
                    block = 6; continue;
                case 33:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i4, i1);
                    if (i3 == 0) { block = 64; continue; }
                case 34:
                    i2 = i2 * 53;
                    l3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(arg1, l5);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Internal.f(l3);
                    block = 6; continue;
                case 35:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i4, i1);
                    if (i3 == 0) { block = 64; continue; }
                case 36:
                    i2 = i2 * 53;
                    l3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(arg1, l5);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Internal.f(l3);
                    block = 6; continue;
                case 37:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i4, i1);
                    if (i3 == 0) { block = 64; continue; }
                case 38:
                    i2 = i2 * 53;
                    i3 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.MessageSchema.b0(arg1, l5));
                    i3 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i3));
                    block = 6; continue;
                case 39:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i4, i1);
                    if (i3 == 0) { block = 64; continue; }
                case 40:
                    i2 = i2 * 53;
                    l3 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.MessageSchema.a0(arg1, l5));
                    l3 = api.java.lang.Double.doubleToLongBits(Double.longBitsToDouble(l3));
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Internal.f(l3);
                    block = 6; continue;
                case 41:
                    i2 = i2 * 53;
                    o3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l5);
                    i3 = ((api.java.lang.Object) o3).$hashCode();
                    block = 6; continue;
                case 42:
                    i2 = i2 * 53;
                    o3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l5);
                    i3 = ((api.java.lang.Object) o3).$hashCode();
                    block = 6; continue;
                case 43:
                    o3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l5);
                    if (o3 == null) { block = 45; continue; }
                case 44:
                    i7 = ((api.java.lang.Object) o3).$hashCode();
                case 45:
                    i2 = i2 * 53;
                    i2 = i2 + i7;
                    block = 64; continue;
                case 46:
                    i2 = i2 * 53;
                    l3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg1, l5);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Internal.f(l3);
                    block = 6; continue;
                case 47:
                    i2 = i2 * 53;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l5);
                    block = 6; continue;
                case 48:
                    i2 = i2 * 53;
                    l3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg1, l5);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Internal.f(l3);
                    block = 6; continue;
                case 49:
                    i2 = i2 * 53;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l5);
                    block = 6; continue;
                case 50:
                    i2 = i2 * 53;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l5);
                    block = 6; continue;
                case 51:
                    i2 = i2 * 53;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l5);
                    block = 6; continue;
                case 52:
                    i2 = i2 * 53;
                    o3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l5);
                    i3 = ((api.java.lang.Object) o3).$hashCode();
                    block = 6; continue;
                case 53:
                    o3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l5);
                    if (o3 == null) { block = 45; continue; }
                case 54:
                    i7 = ((api.java.lang.Object) o3).$hashCode();
                    block = 45; continue;
                case 55:
                    i2 = i2 * 53;
                    o3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l5);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i3 = ((api.java.lang.String) o3).$hashCode();
                    block = 6; continue;
                case 56:
                    i2 = i2 * 53;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.r(arg1, l5);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Internal.c(i3);
                    block = 6; continue;
                case 57:
                    i2 = i2 * 53;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l5);
                    block = 6; continue;
                case 58:
                    i2 = i2 * 53;
                    l3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg1, l5);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Internal.f(l3);
                    block = 6; continue;
                case 59:
                    i2 = i2 * 53;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l5);
                    block = 6; continue;
                case 60:
                    i2 = i2 * 53;
                    l3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg1, l5);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Internal.f(l3);
                    block = 6; continue;
                case 61:
                    i2 = i2 * 53;
                    l3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg1, l5);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Internal.f(l3);
                    block = 6; continue;
                case 62:
                    i2 = i2 * 53;
                    i3 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.y(arg1, l5));
                    i3 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i3));
                    block = 6; continue;
                case 63:
                    i2 = i2 * 53;
                    l3 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.x(arg1, l5));
                    l3 = api.java.lang.Double.doubleToLongBits(Double.longBitsToDouble(l3));
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Internal.f(l3);
                    block = 6; continue;
                case 64:
                    i1 = i1 + 3;
                    block = 1; continue;
                case 65:
                    i2 = i2 * 53;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).o;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o0).g(arg1);
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i2 = i2 + i0;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).f;
                    if (i0 == 0) { block = 67; continue; }
                case 66:
                    i2 = i2 * 53;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).p;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o0).c(arg1);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg1).$hashCode();
                    i2 = i2 + iA1;
                case 67:
                    return i2;
            }
        }
    }

    /** j0(I)I */
    public static int j0(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).c;
                    if (arg1 < i0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).d;
                    if (arg1 > i0) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).t0(arg1, i0);
                    return arg1;
                case 3:
                    arg1 = -1;
                    return arg1;
            }
        }
    }

    /** k(Ljava/lang/Object;Ljava/lang/Object;I)Z */
    public static int k(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, arg3);
                    iA2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg2, arg3);
                    if (iA1 != iA2) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** k0(II)I */
    public static int k0(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).c;
                    if (arg1 < i0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).d;
                    if (arg1 > i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).t0(arg1, arg2);
                    return arg1;
                case 3:
                    arg1 = -1;
                    return arg1;
            }
        }
    }

    /** l0(I)I */
    public static int l0(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).a;
        arg1 = arg1 + 2;
        arg1 = ((int[]) o0)[arg1];
        return arg1;
    }

    /** m0(Ljava/lang/Object;JLcom/google/crypto/tink/shaded/protobuf/g0;Lcom/google/crypto/tink/shaded/protobuf/h0;Lcom/google/crypto/tink/shaded/protobuf/p;)V */
    public static void m0(Object self, Object arg1, long arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).n;
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o0).e(arg1, arg2);
        ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg3).L(arg1, arg4, arg5);
        return;
    }

    /** n([BIILcom/google/crypto/tink/shaded/protobuf/K$a;Ljava/util/Map;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int n(Object self, Object arg1, int arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg1, arg2, arg6);
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (arg2 < 0) { block = 4; continue; }
                case 1:
                    arg3 = arg3 - iA1;
                    if (arg2 <= arg3) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) arg1;
            }
        }
    }

    /** n0(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/g0;Lcom/google/crypto/tink/shaded/protobuf/h0;Lcom/google/crypto/tink/shaded/protobuf/p;)V */
    public static void n0(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        long l0 = 0L;
        l0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(arg2);
        oA2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).n;
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) oA2).e(arg1, l0);
        ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg3).h(arg1, arg4, arg5);
        return;
    }

    /** o0(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/g0;)V */
    public static void o0(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.B(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(arg2);
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg3).N();
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(arg1, l0, oA2);
                    block = 5; continue;
                case 2:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).g;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    l0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(arg2);
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg3).y();
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(arg1, l0, oA2);
                    block = 5; continue;
                case 4:
                    l0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(arg2);
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg3).D();
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(arg1, l0, oA2);
                case 5:
                    return;
            }
        }
    }

    /** p(Ljava/lang/Object;Ljava/lang/Object;I)Z */
    public static int p(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o3 = null;
        int i0 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        long l1 = 0L, l5 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).x0(arg3);
                    l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i0);
                    i0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.w0(i0);
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    switch (i0) {
                        case 0: block = 76; continue;
                        case 1: block = 72; continue;
                        case 2: block = 68; continue;
                        case 3: block = 64; continue;
                        case 4: block = 60; continue;
                        case 5: block = 56; continue;
                        case 6: block = 52; continue;
                        case 7: block = 48; continue;
                        case 8: block = 44; continue;
                        case 9: block = 40; continue;
                        case 10: block = 36; continue;
                        case 11: block = 32; continue;
                        case 12: block = 28; continue;
                        case 13: block = 24; continue;
                        case 14: block = 20; continue;
                        case 15: block = 16; continue;
                        case 16: block = 12; continue;
                        case 17: block = 8; continue;
                        case 18: block = 7; continue;
                        case 19: block = 7; continue;
                        case 20: block = 7; continue;
                        case 21: block = 7; continue;
                        case 22: block = 7; continue;
                        case 23: block = 7; continue;
                        case 24: block = 7; continue;
                        case 25: block = 7; continue;
                        case 26: block = 7; continue;
                        case 27: block = 7; continue;
                        case 28: block = 7; continue;
                        case 29: block = 7; continue;
                        case 30: block = 7; continue;
                        case 31: block = 7; continue;
                        case 32: block = 7; continue;
                        case 33: block = 7; continue;
                        case 34: block = 7; continue;
                        case 35: block = 7; continue;
                        case 36: block = 7; continue;
                        case 37: block = 7; continue;
                        case 38: block = 7; continue;
                        case 39: block = 7; continue;
                        case 40: block = 7; continue;
                        case 41: block = 7; continue;
                        case 42: block = 7; continue;
                        case 43: block = 7; continue;
                        case 44: block = 7; continue;
                        case 45: block = 7; continue;
                        case 46: block = 7; continue;
                        case 47: block = 7; continue;
                        case 48: block = 7; continue;
                        case 49: block = 7; continue;
                        case 50: block = 6; continue;
                        case 51: block = 2; continue;
                        case 52: block = 2; continue;
                        case 53: block = 2; continue;
                        case 54: block = 2; continue;
                        case 55: block = 2; continue;
                        case 56: block = 2; continue;
                        case 57: block = 2; continue;
                        case 58: block = 2; continue;
                        case 59: block = 2; continue;
                        case 60: block = 2; continue;
                        case 61: block = 2; continue;
                        case 62: block = 2; continue;
                        case 63: block = 2; continue;
                        case 64: block = 2; continue;
                        case 65: block = 2; continue;
                        case 66: block = 2; continue;
                        case 67: block = 2; continue;
                        case 68: block = 2; continue;
                    }
                case 1:
                    return i4;
                case 2:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).I(arg1, arg2, arg3);
                    if (arg3 == 0) { block = 5; continue; }
                case 3:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l1);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg2, l1);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.K(arg1, arg2);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    i3 = i4;
                case 5:
                    return i3;
                case 6:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l1);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg2, l1);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.K(arg1, arg2);
                    return iA1;
                case 7:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l1);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg2, l1);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.K(arg1, arg2);
                    return iA1;
                case 8:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).k(arg1, arg2, arg3);
                    if (arg3 == 0) { block = 11; continue; }
                case 9:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l1);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg2, l1);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.K(arg1, arg2);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    i3 = i4;
                case 11:
                    return i3;
                case 12:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).k(arg1, arg2, arg3);
                    if (arg3 == 0) { block = 15; continue; }
                case 13:
                    l5 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg1, l1);
                    lA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg2, l1);
                    iA1 = Long.compare(l5, lA1);
                    if (iA1 != 0) { block = 15; continue; }
                case 14:
                    i3 = i4;
                case 15:
                    return i3;
                case 16:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).k(arg1, arg2, arg3);
                    if (arg3 == 0) { block = 19; continue; }
                case 17:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l1);
                    iA2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg2, l1);
                    if (iA1 != iA2) { block = 19; continue; }
                case 18:
                    i3 = i4;
                case 19:
                    return i3;
                case 20:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).k(arg1, arg2, arg3);
                    if (arg3 == 0) { block = 23; continue; }
                case 21:
                    l5 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg1, l1);
                    lA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg2, l1);
                    iA1 = Long.compare(l5, lA1);
                    if (iA1 != 0) { block = 23; continue; }
                case 22:
                    i3 = i4;
                case 23:
                    return i3;
                case 24:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).k(arg1, arg2, arg3);
                    if (arg3 == 0) { block = 27; continue; }
                case 25:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l1);
                    iA2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg2, l1);
                    if (iA1 != iA2) { block = 27; continue; }
                case 26:
                    i3 = i4;
                case 27:
                    return i3;
                case 28:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).k(arg1, arg2, arg3);
                    if (arg3 == 0) { block = 31; continue; }
                case 29:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l1);
                    iA2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg2, l1);
                    if (iA1 != iA2) { block = 31; continue; }
                case 30:
                    i3 = i4;
                case 31:
                    return i3;
                case 32:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).k(arg1, arg2, arg3);
                    if (arg3 == 0) { block = 35; continue; }
                case 33:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l1);
                    iA2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg2, l1);
                    if (iA1 != iA2) { block = 35; continue; }
                case 34:
                    i3 = i4;
                case 35:
                    return i3;
                case 36:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).k(arg1, arg2, arg3);
                    if (arg3 == 0) { block = 39; continue; }
                case 37:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l1);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg2, l1);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.K(arg1, arg2);
                    if (iA1 == 0) { block = 39; continue; }
                case 38:
                    i3 = i4;
                case 39:
                    return i3;
                case 40:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).k(arg1, arg2, arg3);
                    if (arg3 == 0) { block = 43; continue; }
                case 41:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l1);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg2, l1);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.K(arg1, arg2);
                    if (iA1 == 0) { block = 43; continue; }
                case 42:
                    i3 = i4;
                case 43:
                    return i3;
                case 44:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).k(arg1, arg2, arg3);
                    if (arg3 == 0) { block = 47; continue; }
                case 45:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l1);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg2, l1);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.K(arg1, arg2);
                    if (iA1 == 0) { block = 47; continue; }
                case 46:
                    i3 = i4;
                case 47:
                    return i3;
                case 48:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).k(arg1, arg2, arg3);
                    if (arg3 == 0) { block = 51; continue; }
                case 49:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.r(arg1, l1);
                    iA2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.r(arg2, l1);
                    if (iA1 != iA2) { block = 51; continue; }
                case 50:
                    i3 = i4;
                case 51:
                    return i3;
                case 52:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).k(arg1, arg2, arg3);
                    if (arg3 == 0) { block = 55; continue; }
                case 53:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l1);
                    iA2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg2, l1);
                    if (iA1 != iA2) { block = 55; continue; }
                case 54:
                    i3 = i4;
                case 55:
                    return i3;
                case 56:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).k(arg1, arg2, arg3);
                    if (arg3 == 0) { block = 59; continue; }
                case 57:
                    l5 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg1, l1);
                    lA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg2, l1);
                    iA1 = Long.compare(l5, lA1);
                    if (iA1 != 0) { block = 59; continue; }
                case 58:
                    i3 = i4;
                case 59:
                    return i3;
                case 60:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).k(arg1, arg2, arg3);
                    if (arg3 == 0) { block = 63; continue; }
                case 61:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l1);
                    iA2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg2, l1);
                    if (iA1 != iA2) { block = 63; continue; }
                case 62:
                    i3 = i4;
                case 63:
                    return i3;
                case 64:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).k(arg1, arg2, arg3);
                    if (arg3 == 0) { block = 67; continue; }
                case 65:
                    l5 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg1, l1);
                    lA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg2, l1);
                    iA1 = Long.compare(l5, lA1);
                    if (iA1 != 0) { block = 67; continue; }
                case 66:
                    i3 = i4;
                case 67:
                    return i3;
                case 68:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).k(arg1, arg2, arg3);
                    if (arg3 == 0) { block = 71; continue; }
                case 69:
                    l5 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg1, l1);
                    lA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg2, l1);
                    iA1 = Long.compare(l5, lA1);
                    if (iA1 != 0) { block = 71; continue; }
                case 70:
                    i3 = i4;
                case 71:
                    return i3;
                case 72:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).k(arg1, arg2, arg3);
                    if (arg3 == 0) { block = 75; continue; }
                case 73:
                    iA1 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.y(arg1, l1));
                    iA1 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(iA1));
                    iA2 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.y(arg2, l1));
                    iA2 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(iA2));
                    if (iA1 != iA2) { block = 75; continue; }
                case 74:
                    i3 = i4;
                case 75:
                    return i3;
                case 76:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).k(arg1, arg2, arg3);
                    if (arg3 == 0) { block = 79; continue; }
                case 77:
                    l5 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.x(arg1, l1));
                    l5 = api.java.lang.Double.doubleToLongBits(Double.longBitsToDouble(l5));
                    lA1 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.x(arg2, l1));
                    lA1 = api.java.lang.Double.doubleToLongBits(Double.longBitsToDouble(lA1));
                    iA1 = Long.compare(l5, lA1);
                    if (iA1 != 0) { block = 79; continue; }
                case 78:
                    i3 = i4;
                case 79:
                    return i3;
            }
        }
    }

    /** p0(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/g0;)V */
    public static void p0(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.B(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).n;
                    l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(arg2);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o0).e(arg1, l1);
                    ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg3).C(arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).n;
                    l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(arg2);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) o0).e(arg1, l1);
                    ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg3).B(arg1);
                case 3:
                    return;
            }
        }
    }

    /** q(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o0;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object q(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(arg2);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).x0(arg2);
                    l0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i0);
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg3;
                case 2:
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).t(arg2);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    return arg3;
                case 4:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).q;
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) o0).d(arg1);
                    o0 = self;
                    i1 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).r(i1, i2, o3, o4, o5, o6, o7);
                    return arg1;
            }
        }
    }

    /** r(IILjava/util/Map;Lcom/google/crypto/tink/shaded/protobuf/A$e;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o0;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object r(Object self, int arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i0 = 0, i2 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).q;
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).u(arg1);
                    ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) o0).c(oA1);
                    oA1 = ((api.java.util.Map) arg3).entrySet();
                    oA1 = ((api.java.util.Set) oA1).iterator();
                case 1:
                    iA3 = ((api.java.util.Iterator) oA1).hasNext();
                    if (iA3 == 0) { block = 9; continue; }
                case 2:
                    arg3 = ((api.java.util.Iterator) oA1).next();
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) arg3).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$e) arg4).a(i0);
                    if (i0 != 0) { block = 1; continue; }
                case 3:
                    if (arg5 != null) { block = 5; continue; }
                case 4:
                    arg5 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg6).f(arg7);
                case 5:
                    o0 = ((api.java.util.Map$Entry) arg3).getKey();
                    o1 = ((api.java.util.Map$Entry) arg3).getValue();
                    i2 = 0;
                    o2 = null;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.MapEntryLite.b(o2, o0, o1);
                    o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString.q(i0);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$h) o0).b();
                case 6:
                    try {
                        o3 = ((api.java.util.Map$Entry) arg3).getKey();
                        arg3 = ((api.java.util.Map$Entry) arg3).getValue();
                        api.com.google.crypto.tink.shaded.protobuf.MapEntryLite.d(o1, o2, o3, arg3);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$h) o0).a();
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg6).d(arg5, arg2, arg3);
                    ((api.java.util.Iterator) oA1).remove();
                    block = 1; continue;
                case 8:
                    oA1 = caughtError;
                    oA2 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) oA2).$init$2(oA1);
                    throw (Throwable) oA2;
                case 9:
                    return arg5;
            }
        }
    }

    /** r0(Ljava/lang/Object;I)V */
    public static void r0(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).l0(arg2);
                    i0 = 0xfffff;
                    i0 = i0 & arg2;
                    l0 = (long) i0;
                    l2 = 1048575L;
                    i2 = Long.compare(l0, l2);
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = arg2 >>> 20;
                    i2 = 1;
                    arg2 = i2 << arg2;
                    i2 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(arg1, l0);
                    arg2 = arg2 | i2;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.P(arg1, l0, arg2);
                    return;
            }
        }
    }

    /** s0(Ljava/lang/Object;II)V */
    public static void s0(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).l0(arg3);
        i0 = 0xfffff;
        arg3 = arg3 & i0;
        l0 = (long) arg3;
        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.P(arg1, l0, arg2);
        return;
    }

    /** t(I)Lcom/google/crypto/tink/shaded/protobuf/A$e; */
    public static Object t(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).b;
        arg1 = arg1 / 3;
        arg1 = arg1 * 2;
        arg1 = arg1 + 1;
        oA1 = ((Object[]) o0)[arg1];
        oA1 = bridge.Runtime.cast(oA1, api.com.google.crypto.tink.shaded.protobuf.Internal$e.class);
        return oA1;
    }

    /** t0(II)I */
    public static int t0(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).a;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i0 = i0 / 3;
                    i0 = i0 + -1;
                case 1:
                    if (arg2 > i0) { block = 7; continue; }
                case 2:
                    i1 = i0 + arg2;
                    i1 = i1 >>> 1;
                    i2 = i1 * 3;
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i2);
                    if (arg1 != i3) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    if (arg1 >= i3) { block = 6; continue; }
                case 5:
                    i1 = i1 + -1;
                    i0 = i1;
                    block = 1; continue;
                case 6:
                    i1 = i1 + 1;
                    arg2 = i1;
                    block = 1; continue;
                case 7:
                    arg1 = -1;
                    return arg1;
            }
        }
    }

    /** u(I)Ljava/lang/Object; */
    public static Object u(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).b;
        arg1 = arg1 / 3;
        arg1 = arg1 * 2;
        oA1 = ((Object[]) o0)[arg1];
        return oA1;
    }

    /** u0(Ljava/lang/Object;ILjava/lang/Object;)V */
    public static void u0(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s;
        i1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).x0(arg2);
        l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i1);
        ((api.sun.misc.Unsafe) o0).putObject(arg1, l1, arg3);
        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).r0(arg1, arg2);
        return;
    }

    /** v(I)Lcom/google/crypto/tink/shaded/protobuf/h0; */
    public static Object v(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 / 3;
                    arg1 = arg1 * 2;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).b;
                    o0 = ((Object[]) o0)[arg1];
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.Schema.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).b;
                    i2 = arg1 + 1;
                    o1 = ((Object[]) o1)[i2];
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Class.class);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) o0).c(o1);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).b;
                    ((Object[]) o1)[arg1] = o0;
                    return o0;
            }
        }
    }

    /** v0(Ljava/lang/Object;IILjava/lang/Object;)V */
    public static void v0(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s;
        i1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).x0(arg3);
        l1 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i1);
        ((api.sun.misc.Unsafe) o0).putObject(arg1, l1, arg4);
        ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).s0(arg1, arg2, arg3);
        return;
    }

    /** x(Ljava/lang/Object;)I */
    public static int x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o11 = null, o12 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        long l3 = 0L, l7 = 0L, l12 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s;
                    i4 = 0xfffff;
                    i7 = i4;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i8 = 0;
                    o8 = null;
                case 1:
                    o9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).a;
                    i9 = java.lang.reflect.Array.getLength(o9);
                    if (i5 >= i9) { block = 171; continue; }
                case 2:
                    i9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).x0(i5);
                    i10 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i5);
                    i11 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.w0(i9);
                    i12 = 17;
                    i13 = 1;
                    if (i11 > i12) { block = 5; continue; }
                case 3:
                    o12 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).a;
                    i14 = i5 + 2;
                    i12 = ((int[]) o12)[i14];
                    i14 = i12 & i4;
                    i15 = i12 >>> 20;
                    i15 = i13 << i15;
                    if (i14 == i7) { block = 11; continue; }
                case 4:
                    l7 = (long) i14;
                    i8 = ((api.sun.misc.Unsafe) o2).getInt(o1, l7);
                    i7 = i14;
                    block = 11; continue;
                case 5:
                    i12 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i12 == 0) { block = 10; continue; }
                case 6:
                    o12 = api.com.google.crypto.tink.shaded.protobuf.FieldType.DOUBLE_LIST_PACKED;
                    i12 = ((api.com.google.crypto.tink.shaded.protobuf.FieldType) o12).id();
                    if (i11 < i12) { block = 10; continue; }
                case 7:
                    o12 = api.com.google.crypto.tink.shaded.protobuf.FieldType.SINT64_LIST_PACKED;
                    i12 = ((api.com.google.crypto.tink.shaded.protobuf.FieldType) o12).id();
                    if (i11 > i12) { block = 10; continue; }
                case 8:
                    o12 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).a;
                    i14 = i5 + 2;
                    i12 = ((int[]) o12)[i14];
                    i12 = i12 & i4;
                case 9:
                    i15 = 0;
                    o15 = null;
                    block = 11; continue;
                case 10:
                    i12 = 0;
                    o12 = null;
                    block = 9; continue;
                case 11:
                    l13 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i9);
                    i9 = 0;
                    o9 = null;
                    l3 = 0L;
                    switch (i11) {
                        case 0: block = 168; continue;
                        case 1: block = 166; continue;
                        case 2: block = 164; continue;
                        case 3: block = 162; continue;
                        case 4: block = 160; continue;
                        case 5: block = 158; continue;
                        case 6: block = 155; continue;
                        case 7: block = 153; continue;
                        case 8: block = 149; continue;
                        case 9: block = 147; continue;
                        case 10: block = 145; continue;
                        case 11: block = 143; continue;
                        case 12: block = 141; continue;
                        case 13: block = 139; continue;
                        case 14: block = 137; continue;
                        case 15: block = 135; continue;
                        case 16: block = 133; continue;
                        case 17: block = 131; continue;
                        case 18: block = 130; continue;
                        case 19: block = 129; continue;
                        case 20: block = 128; continue;
                        case 21: block = 127; continue;
                        case 22: block = 126; continue;
                        case 23: block = 125; continue;
                        case 24: block = 124; continue;
                        case 25: block = 123; continue;
                        case 26: block = 122; continue;
                        case 27: block = 121; continue;
                        case 28: block = 120; continue;
                        case 29: block = 119; continue;
                        case 30: block = 118; continue;
                        case 31: block = 117; continue;
                        case 32: block = 116; continue;
                        case 33: block = 115; continue;
                        case 34: block = 113; continue;
                        case 35: block = 109; continue;
                        case 36: block = 105; continue;
                        case 37: block = 101; continue;
                        case 38: block = 97; continue;
                        case 39: block = 93; continue;
                        case 40: block = 89; continue;
                        case 41: block = 85; continue;
                        case 42: block = 81; continue;
                        case 43: block = 77; continue;
                        case 44: block = 73; continue;
                        case 45: block = 69; continue;
                        case 46: block = 65; continue;
                        case 47: block = 61; continue;
                        case 48: block = 56; continue;
                        case 49: block = 55; continue;
                        case 50: block = 54; continue;
                        case 51: block = 52; continue;
                        case 52: block = 50; continue;
                        case 53: block = 48; continue;
                        case 54: block = 46; continue;
                        case 55: block = 44; continue;
                        case 56: block = 42; continue;
                        case 57: block = 40; continue;
                        case 58: block = 38; continue;
                        case 59: block = 34; continue;
                        case 60: block = 32; continue;
                        case 61: block = 30; continue;
                        case 62: block = 28; continue;
                        case 63: block = 26; continue;
                        case 64: block = 23; continue;
                        case 65: block = 21; continue;
                        case 66: block = 19; continue;
                        case 67: block = 17; continue;
                        case 68: block = 13; continue;
                    }
                case 12:
                    block = 16; continue;
                case 13:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i10, i5);
                    if (i3 == 0) { block = 16; continue; }
                case 14:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).v(i5);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.s(i10, o3, o4);
                case 15:
                    i6 = i6 + i3;
                case 16:
                    i11 = 0;
                    o11 = null;
                    block = 170; continue;
                case 17:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i10, i5);
                    if (i3 == 0) { block = 16; continue; }
                case 18:
                    l3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(o1, l13);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.P(i10, l3);
                    block = 15; continue;
                case 19:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i10, i5);
                    if (i3 == 0) { block = 16; continue; }
                case 20:
                    i3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(o1, l13);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.N(i10, i3);
                    block = 15; continue;
                case 21:
                    i9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i10, i5);
                    if (i9 == 0) { block = 16; continue; }
                case 22:
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.L(i10, l3);
                    block = 15; continue;
                case 23:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i10, i5);
                    if (i3 == 0) { block = 16; continue; }
                case 24:
                    i3 = 0;
                    o3 = null;
                    i4 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.J(i10, i3);
                case 25:
                    i6 = i6 + i4;
                    block = 16; continue;
                case 26:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i10, i5);
                    if (i3 == 0) { block = 16; continue; }
                case 27:
                    i3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(o1, l13);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.k(i10, i3);
                    block = 15; continue;
                case 28:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i10, i5);
                    if (i3 == 0) { block = 16; continue; }
                case 29:
                    i3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(o1, l13);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.U(i10, i3);
                    block = 15; continue;
                case 30:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i10, i5);
                    if (i3 == 0) { block = 16; continue; }
                case 31:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.g(i10, o3);
                    block = 15; continue;
                case 32:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i10, i5);
                    if (i3 == 0) { block = 16; continue; }
                case 33:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).v(i5);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.o(i10, o3, o4);
                    block = 15; continue;
                case 34:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i10, i5);
                    if (i3 == 0) { block = 16; continue; }
                case 35:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    i4 = (o3 instanceof api.com.google.crypto.tink.shaded.protobuf.ByteString ? 1 : 0);
                    if (i4 == 0) { block = 37; continue; }
                case 36:
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.g(i10, o3);
                    block = 15; continue;
                case 37:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.R(i10, o3);
                    block = 15; continue;
                case 38:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i10, i5);
                    if (i3 == 0) { block = 16; continue; }
                case 39:
                    i3 = 1;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.d(i10, i3);
                    block = 15; continue;
                case 40:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i10, i5);
                    if (i3 == 0) { block = 16; continue; }
                case 41:
                    i3 = 0;
                    o3 = null;
                    i4 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.m(i10, i3);
                    block = 25; continue;
                case 42:
                    i9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i10, i5);
                    if (i9 == 0) { block = 16; continue; }
                case 43:
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.o(i10, l3);
                    block = 15; continue;
                case 44:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i10, i5);
                    if (i3 == 0) { block = 16; continue; }
                case 45:
                    i3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(o1, l13);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.v(i10, i3);
                    block = 15; continue;
                case 46:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i10, i5);
                    if (i3 == 0) { block = 16; continue; }
                case 47:
                    l3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(o1, l13);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.W(i10, l3);
                    block = 15; continue;
                case 48:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i10, i5);
                    if (i3 == 0) { block = 16; continue; }
                case 49:
                    l3 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(o1, l13);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.x(i10, l3);
                    block = 15; continue;
                case 50:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i10, i5);
                    if (i3 == 0) { block = 16; continue; }
                case 51:
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.q(i10, Float.intBitsToFloat(i9));
                    block = 15; continue;
                case 52:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i10, i5);
                    if (i3 == 0) { block = 16; continue; }
                case 53:
                    l3 = 0L;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.i(i10, Double.longBitsToDouble(l3));
                    block = 15; continue;
                case 54:
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).q;
                    o4 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).u(i5);
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) o3).f(i10, o4, o9);
                    block = 15; continue;
                case 55:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).v(i5);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.j(i10, o3, o4);
                    block = 15; continue;
                case 56:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.t(o3);
                    if (i3 <= 0) { block = 16; continue; }
                case 57:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i4 == 0) { block = 59; continue; }
                case 58:
                    l12 = (long) i12;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l12, i3);
                case 59:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i10);
                    i9 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i3);
                case 60:
                    i4 = i4 + i9;
                    i4 = i4 + i3;
                    block = 25; continue;
                case 61:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.r(o3);
                    if (i3 <= 0) { block = 16; continue; }
                case 62:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i4 == 0) { block = 64; continue; }
                case 63:
                    l12 = (long) i12;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l12, i3);
                case 64:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i10);
                    i9 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i3);
                    block = 60; continue;
                case 65:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.i(o3);
                    if (i3 <= 0) { block = 16; continue; }
                case 66:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i4 == 0) { block = 68; continue; }
                case 67:
                    l12 = (long) i12;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l12, i3);
                case 68:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i10);
                    i9 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i3);
                    block = 60; continue;
                case 69:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.g(o3);
                    if (i3 <= 0) { block = 16; continue; }
                case 70:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i4 == 0) { block = 72; continue; }
                case 71:
                    l12 = (long) i12;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l12, i3);
                case 72:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i10);
                    i9 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i3);
                    block = 60; continue;
                case 73:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.e(o3);
                    if (i3 <= 0) { block = 16; continue; }
                case 74:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i4 == 0) { block = 76; continue; }
                case 75:
                    l12 = (long) i12;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l12, i3);
                case 76:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i10);
                    i9 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i3);
                    block = 60; continue;
                case 77:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.w(o3);
                    if (i3 <= 0) { block = 16; continue; }
                case 78:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i4 == 0) { block = 80; continue; }
                case 79:
                    l12 = (long) i12;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l12, i3);
                case 80:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i10);
                    i9 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i3);
                    block = 60; continue;
                case 81:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.b(o3);
                    if (i3 <= 0) { block = 16; continue; }
                case 82:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i4 == 0) { block = 84; continue; }
                case 83:
                    l12 = (long) i12;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l12, i3);
                case 84:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i10);
                    i9 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i3);
                    block = 60; continue;
                case 85:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.g(o3);
                    if (i3 <= 0) { block = 16; continue; }
                case 86:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i4 == 0) { block = 88; continue; }
                case 87:
                    l12 = (long) i12;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l12, i3);
                case 88:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i10);
                    i9 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i3);
                    block = 60; continue;
                case 89:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.i(o3);
                    if (i3 <= 0) { block = 16; continue; }
                case 90:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i4 == 0) { block = 92; continue; }
                case 91:
                    l12 = (long) i12;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l12, i3);
                case 92:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i10);
                    i9 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i3);
                    block = 60; continue;
                case 93:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.l(o3);
                    if (i3 <= 0) { block = 16; continue; }
                case 94:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i4 == 0) { block = 96; continue; }
                case 95:
                    l12 = (long) i12;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l12, i3);
                case 96:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i10);
                    i9 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i3);
                    block = 60; continue;
                case 97:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.y(o3);
                    if (i3 <= 0) { block = 16; continue; }
                case 98:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i4 == 0) { block = 100; continue; }
                case 99:
                    l12 = (long) i12;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l12, i3);
                case 100:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i10);
                    i9 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i3);
                    block = 60; continue;
                case 101:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.n(o3);
                    if (i3 <= 0) { block = 16; continue; }
                case 102:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i4 == 0) { block = 104; continue; }
                case 103:
                    l12 = (long) i12;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l12, i3);
                case 104:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i10);
                    i9 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i3);
                    block = 60; continue;
                case 105:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.g(o3);
                    if (i3 <= 0) { block = 16; continue; }
                case 106:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i4 == 0) { block = 108; continue; }
                case 107:
                    l12 = (long) i12;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l12, i3);
                case 108:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i10);
                    i9 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i3);
                    block = 60; continue;
                case 109:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.i(o3);
                    if (i3 <= 0) { block = 16; continue; }
                case 110:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i4 == 0) { block = 112; continue; }
                case 111:
                    l12 = (long) i12;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l12, i3);
                case 112:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i10);
                    i9 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i3);
                    block = 60; continue;
                case 113:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i4 = 0;
                    o4 = null;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.s(i10, o3, i4);
                case 114:
                    i6 = i6 + i3;
                    i11 = i4;
                    block = 170; continue;
                case 115:
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.q(i10, o3, i4);
                    block = 114; continue;
                case 116:
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.h(i10, o3, i4);
                    block = 114; continue;
                case 117:
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.f(i10, o3, i4);
                    block = 114; continue;
                case 118:
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.d(i10, o3, i4);
                    block = 114; continue;
                case 119:
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.v(i10, o3, i4);
                    block = 15; continue;
                case 120:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.c(i10, o3);
                    block = 15; continue;
                case 121:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).v(i5);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.p(i10, o3, o4);
                    block = 15; continue;
                case 122:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.u(i10, o3);
                    block = 15; continue;
                case 123:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i4 = 0;
                    o4 = null;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.a(i10, o3, i4);
                    block = 114; continue;
                case 124:
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.f(i10, o3, i4);
                    block = 114; continue;
                case 125:
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.h(i10, o3, i4);
                    block = 114; continue;
                case 126:
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.k(i10, o3, i4);
                    block = 114; continue;
                case 127:
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.x(i10, o3, i4);
                    block = 114; continue;
                case 128:
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.m(i10, o3, i4);
                    block = 114; continue;
                case 129:
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.f(i10, o3, i4);
                    block = 114; continue;
                case 130:
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.h(i10, o3, i4);
                    block = 15; continue;
                case 131:
                    i3 = i8 & i15;
                    if (i3 == 0) { block = 16; continue; }
                case 132:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).v(i5);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.s(i10, o3, o4);
                    block = 15; continue;
                case 133:
                    i3 = i8 & i15;
                    if (i3 == 0) { block = 16; continue; }
                case 134:
                    l3 = ((api.sun.misc.Unsafe) o2).getLong(o1, l13);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.P(i10, l3);
                    block = 15; continue;
                case 135:
                    i3 = i8 & i15;
                    if (i3 == 0) { block = 16; continue; }
                case 136:
                    i3 = ((api.sun.misc.Unsafe) o2).getInt(o1, l13);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.N(i10, i3);
                    block = 15; continue;
                case 137:
                    i11 = i8 & i15;
                    if (i11 == 0) { block = 16; continue; }
                case 138:
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.L(i10, l3);
                    block = 15; continue;
                case 139:
                    i3 = i8 & i15;
                    if (i3 == 0) { block = 16; continue; }
                case 140:
                    i3 = 0;
                    o3 = null;
                    i4 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.J(i10, i3);
                    block = 25; continue;
                case 141:
                    i3 = i8 & i15;
                    if (i3 == 0) { block = 16; continue; }
                case 142:
                    i3 = ((api.sun.misc.Unsafe) o2).getInt(o1, l13);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.k(i10, i3);
                    block = 15; continue;
                case 143:
                    i3 = i8 & i15;
                    if (i3 == 0) { block = 16; continue; }
                case 144:
                    i3 = ((api.sun.misc.Unsafe) o2).getInt(o1, l13);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.U(i10, i3);
                    block = 15; continue;
                case 145:
                    i3 = i8 & i15;
                    if (i3 == 0) { block = 16; continue; }
                case 146:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.g(i10, o3);
                    block = 15; continue;
                case 147:
                    i3 = i8 & i15;
                    if (i3 == 0) { block = 16; continue; }
                case 148:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).v(i5);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.o(i10, o3, o4);
                    block = 15; continue;
                case 149:
                    i3 = i8 & i15;
                    if (i3 == 0) { block = 16; continue; }
                case 150:
                    o3 = ((api.sun.misc.Unsafe) o2).getObject(o1, l13);
                    i4 = (o3 instanceof api.com.google.crypto.tink.shaded.protobuf.ByteString ? 1 : 0);
                    if (i4 == 0) { block = 152; continue; }
                case 151:
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.g(i10, o3);
                    block = 15; continue;
                case 152:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.R(i10, o3);
                    block = 15; continue;
                case 153:
                    i3 = i8 & i15;
                    if (i3 == 0) { block = 16; continue; }
                case 154:
                    i3 = 1;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.d(i10, i3);
                    block = 15; continue;
                case 155:
                    i3 = i8 & i15;
                    if (i3 == 0) { block = 16; continue; }
                case 156:
                    i11 = 0;
                    o11 = null;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.m(i10, i11);
                case 157:
                    i6 = i6 + i3;
                    block = 170; continue;
                case 158:
                    i11 = 0;
                    o11 = null;
                    i9 = i8 & i15;
                    if (i9 == 0) { block = 170; continue; }
                case 159:
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.o(i10, l3);
                    block = 157; continue;
                case 160:
                    i11 = 0;
                    o11 = null;
                    i3 = i8 & i15;
                    if (i3 == 0) { block = 170; continue; }
                case 161:
                    i3 = ((api.sun.misc.Unsafe) o2).getInt(o1, l13);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.v(i10, i3);
                    block = 157; continue;
                case 162:
                    i11 = 0;
                    o11 = null;
                    i3 = i8 & i15;
                    if (i3 == 0) { block = 170; continue; }
                case 163:
                    l3 = ((api.sun.misc.Unsafe) o2).getLong(o1, l13);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.W(i10, l3);
                    block = 157; continue;
                case 164:
                    i11 = 0;
                    o11 = null;
                    i3 = i8 & i15;
                    if (i3 == 0) { block = 170; continue; }
                case 165:
                    l3 = ((api.sun.misc.Unsafe) o2).getLong(o1, l13);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.x(i10, l3);
                    block = 157; continue;
                case 166:
                    i11 = 0;
                    o11 = null;
                    i3 = i8 & i15;
                    if (i3 == 0) { block = 170; continue; }
                case 167:
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.q(i10, Float.intBitsToFloat(i9));
                    block = 157; continue;
                case 168:
                    i11 = 0;
                    o11 = null;
                    i3 = i8 & i15;
                    if (i3 == 0) { block = 170; continue; }
                case 169:
                    l3 = 0L;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.i(i10, Double.longBitsToDouble(l3));
                    block = 157; continue;
                case 170:
                    i5 = i5 + 3;
                    i4 = 0xfffff;
                    block = 1; continue;
                case 171:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).o;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).z(o2, o1);
                    i6 = i6 + i2;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).f;
                    if (i2 == 0) { block = 173; continue; }
                case 172:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).p;
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o2).c(o1);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o1).l();
                    i6 = i6 + i1;
                case 173:
                    return i6;
            }
        }
    }

    /** x0(I)I */
    public static int x0(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).a;
        arg1 = arg1 + 1;
        arg1 = ((int[]) o0)[arg1];
        return arg1;
    }

    /** y(Ljava/lang/Object;)I */
    public static int y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o9 = null, o13 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i13 = 0, i14 = 0;
        long l6 = 0L, l9 = 0L, l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s;
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                    i5 = i4;
                case 1:
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).a;
                    i6 = java.lang.reflect.Array.getLength(o6);
                    if (i4 >= i6) { block = 162; continue; }
                case 2:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).x0(i4);
                    i7 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.w0(i6);
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i4);
                    l9 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.FieldType.DOUBLE_LIST_PACKED;
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.FieldType) o6).id();
                    if (i7 < i6) { block = 5; continue; }
                case 3:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.FieldType.SINT64_LIST_PACKED;
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.FieldType) o6).id();
                    if (i7 > i6) { block = 5; continue; }
                case 4:
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).a;
                    i11 = i4 + 2;
                    i6 = ((int[]) o6)[i11];
                    i11 = 0xfffff;
                    i6 = i6 & i11;
                    block = 6; continue;
                case 5:
                    i6 = i3;
                case 6:
                    i13 = 0;
                    o13 = null;
                    i14 = 1;
                    l11 = 0L;
                    switch (i7) {
                        case 0: block = 159; continue;
                        case 1: block = 157; continue;
                        case 2: block = 155; continue;
                        case 3: block = 153; continue;
                        case 4: block = 151; continue;
                        case 5: block = 149; continue;
                        case 6: block = 147; continue;
                        case 7: block = 145; continue;
                        case 8: block = 141; continue;
                        case 9: block = 139; continue;
                        case 10: block = 137; continue;
                        case 11: block = 135; continue;
                        case 12: block = 133; continue;
                        case 13: block = 131; continue;
                        case 14: block = 129; continue;
                        case 15: block = 127; continue;
                        case 16: block = 125; continue;
                        case 17: block = 123; continue;
                        case 18: block = 122; continue;
                        case 19: block = 121; continue;
                        case 20: block = 120; continue;
                        case 21: block = 119; continue;
                        case 22: block = 118; continue;
                        case 23: block = 117; continue;
                        case 24: block = 116; continue;
                        case 25: block = 115; continue;
                        case 26: block = 114; continue;
                        case 27: block = 113; continue;
                        case 28: block = 112; continue;
                        case 29: block = 111; continue;
                        case 30: block = 110; continue;
                        case 31: block = 109; continue;
                        case 32: block = 108; continue;
                        case 33: block = 107; continue;
                        case 34: block = 106; continue;
                        case 35: block = 102; continue;
                        case 36: block = 98; continue;
                        case 37: block = 94; continue;
                        case 38: block = 90; continue;
                        case 39: block = 86; continue;
                        case 40: block = 82; continue;
                        case 41: block = 78; continue;
                        case 42: block = 74; continue;
                        case 43: block = 70; continue;
                        case 44: block = 66; continue;
                        case 45: block = 62; continue;
                        case 46: block = 58; continue;
                        case 47: block = 54; continue;
                        case 48: block = 49; continue;
                        case 49: block = 48; continue;
                        case 50: block = 47; continue;
                        case 51: block = 45; continue;
                        case 52: block = 43; continue;
                        case 53: block = 41; continue;
                        case 54: block = 39; continue;
                        case 55: block = 37; continue;
                        case 56: block = 35; continue;
                        case 57: block = 33; continue;
                        case 58: block = 31; continue;
                        case 59: block = 27; continue;
                        case 60: block = 25; continue;
                        case 61: block = 23; continue;
                        case 62: block = 21; continue;
                        case 63: block = 19; continue;
                        case 64: block = 17; continue;
                        case 65: block = 15; continue;
                        case 66: block = 13; continue;
                        case 67: block = 11; continue;
                        case 68: block = 8; continue;
                    }
                case 7:
                    block = 161; continue;
                case 8:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(o1, i8, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 9:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(o1, l9);
                    o6 = bridge.Runtime.cast(o6, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                    o7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i4);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.s(i8, o6, o7);
                case 10:
                    i5 = i5 + i6;
                    block = 161; continue;
                case 11:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(o1, i8, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 12:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.P(i8, l6);
                    block = 10; continue;
                case 13:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(o1, i8, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 14:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.N(i8, i6);
                    block = 10; continue;
                case 15:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(o1, i8, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 16:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.L(i8, l11);
                    block = 10; continue;
                case 17:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(o1, i8, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 18:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.J(i8, i3);
                    block = 10; continue;
                case 19:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(o1, i8, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 20:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.k(i8, i6);
                    block = 10; continue;
                case 21:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(o1, i8, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 22:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.U(i8, i6);
                    block = 10; continue;
                case 23:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(o1, i8, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 24:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(o1, l9);
                    o6 = bridge.Runtime.cast(o6, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.g(i8, o6);
                    block = 10; continue;
                case 25:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(o1, i8, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 26:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(o1, l9);
                    o7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i4);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.o(i8, o6, o7);
                    block = 10; continue;
                case 27:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(o1, i8, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 28:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(o1, l9);
                    i7 = (o6 instanceof api.com.google.crypto.tink.shaded.protobuf.ByteString ? 1 : 0);
                    if (i7 == 0) { block = 30; continue; }
                case 29:
                    o6 = bridge.Runtime.cast(o6, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.g(i8, o6);
                    block = 10; continue;
                case 30:
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.R(i8, o6);
                    block = 10; continue;
                case 31:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(o1, i8, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 32:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.d(i8, i14);
                    block = 10; continue;
                case 33:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(o1, i8, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 34:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.m(i8, i3);
                    block = 10; continue;
                case 35:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(o1, i8, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 36:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.o(i8, l11);
                    block = 10; continue;
                case 37:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(o1, i8, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 38:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.v(i8, i6);
                    block = 10; continue;
                case 39:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(o1, i8, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 40:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.W(i8, l6);
                    block = 10; continue;
                case 41:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(o1, i8, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 42:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.x(i8, l6);
                    block = 10; continue;
                case 43:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(o1, i8, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 44:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.q(i8, Float.intBitsToFloat(i13));
                    block = 10; continue;
                case 45:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(o1, i8, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 46:
                    l6 = 0L;
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.i(i8, Double.longBitsToDouble(l6));
                    block = 10; continue;
                case 47:
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).q;
                    o7 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(o1, l9);
                    o9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).u(i4);
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) o6).f(i8, o7, o9);
                    block = 10; continue;
                case 48:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.L(o1, l9);
                    o7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i4);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.j(i8, o6, o7);
                    block = 10; continue;
                case 49:
                    o7 = ((api.sun.misc.Unsafe) o2).getObject(o1, l9);
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    i7 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.t(o7);
                    if (i7 <= 0) { block = 161; continue; }
                case 50:
                    i9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i9 == 0) { block = 52; continue; }
                case 51:
                    l9 = (long) i6;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l9, i7);
                case 52:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i8);
                    i8 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i7);
                case 53:
                    i6 = i6 + i8;
                    i6 = i6 + i7;
                    block = 10; continue;
                case 54:
                    o7 = ((api.sun.misc.Unsafe) o2).getObject(o1, l9);
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    i7 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.r(o7);
                    if (i7 <= 0) { block = 161; continue; }
                case 55:
                    i9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i9 == 0) { block = 57; continue; }
                case 56:
                    l9 = (long) i6;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l9, i7);
                case 57:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i8);
                    i8 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i7);
                    block = 53; continue;
                case 58:
                    o7 = ((api.sun.misc.Unsafe) o2).getObject(o1, l9);
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    i7 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.i(o7);
                    if (i7 <= 0) { block = 161; continue; }
                case 59:
                    i9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i9 == 0) { block = 61; continue; }
                case 60:
                    l9 = (long) i6;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l9, i7);
                case 61:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i8);
                    i8 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i7);
                    block = 53; continue;
                case 62:
                    o7 = ((api.sun.misc.Unsafe) o2).getObject(o1, l9);
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    i7 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.g(o7);
                    if (i7 <= 0) { block = 161; continue; }
                case 63:
                    i9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i9 == 0) { block = 65; continue; }
                case 64:
                    l9 = (long) i6;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l9, i7);
                case 65:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i8);
                    i8 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i7);
                    block = 53; continue;
                case 66:
                    o7 = ((api.sun.misc.Unsafe) o2).getObject(o1, l9);
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    i7 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.e(o7);
                    if (i7 <= 0) { block = 161; continue; }
                case 67:
                    i9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i9 == 0) { block = 69; continue; }
                case 68:
                    l9 = (long) i6;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l9, i7);
                case 69:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i8);
                    i8 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i7);
                    block = 53; continue;
                case 70:
                    o7 = ((api.sun.misc.Unsafe) o2).getObject(o1, l9);
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    i7 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.w(o7);
                    if (i7 <= 0) { block = 161; continue; }
                case 71:
                    i9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i9 == 0) { block = 73; continue; }
                case 72:
                    l9 = (long) i6;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l9, i7);
                case 73:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i8);
                    i8 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i7);
                    block = 53; continue;
                case 74:
                    o7 = ((api.sun.misc.Unsafe) o2).getObject(o1, l9);
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    i7 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.b(o7);
                    if (i7 <= 0) { block = 161; continue; }
                case 75:
                    i9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i9 == 0) { block = 77; continue; }
                case 76:
                    l9 = (long) i6;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l9, i7);
                case 77:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i8);
                    i8 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i7);
                    block = 53; continue;
                case 78:
                    o7 = ((api.sun.misc.Unsafe) o2).getObject(o1, l9);
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    i7 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.g(o7);
                    if (i7 <= 0) { block = 161; continue; }
                case 79:
                    i9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i9 == 0) { block = 81; continue; }
                case 80:
                    l9 = (long) i6;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l9, i7);
                case 81:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i8);
                    i8 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i7);
                    block = 53; continue;
                case 82:
                    o7 = ((api.sun.misc.Unsafe) o2).getObject(o1, l9);
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    i7 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.i(o7);
                    if (i7 <= 0) { block = 161; continue; }
                case 83:
                    i9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i9 == 0) { block = 85; continue; }
                case 84:
                    l9 = (long) i6;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l9, i7);
                case 85:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i8);
                    i8 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i7);
                    block = 53; continue;
                case 86:
                    o7 = ((api.sun.misc.Unsafe) o2).getObject(o1, l9);
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    i7 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.l(o7);
                    if (i7 <= 0) { block = 161; continue; }
                case 87:
                    i9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i9 == 0) { block = 89; continue; }
                case 88:
                    l9 = (long) i6;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l9, i7);
                case 89:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i8);
                    i8 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i7);
                    block = 53; continue;
                case 90:
                    o7 = ((api.sun.misc.Unsafe) o2).getObject(o1, l9);
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    i7 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.y(o7);
                    if (i7 <= 0) { block = 161; continue; }
                case 91:
                    i9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i9 == 0) { block = 93; continue; }
                case 92:
                    l9 = (long) i6;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l9, i7);
                case 93:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i8);
                    i8 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i7);
                    block = 53; continue;
                case 94:
                    o7 = ((api.sun.misc.Unsafe) o2).getObject(o1, l9);
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    i7 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.n(o7);
                    if (i7 <= 0) { block = 161; continue; }
                case 95:
                    i9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i9 == 0) { block = 97; continue; }
                case 96:
                    l9 = (long) i6;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l9, i7);
                case 97:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i8);
                    i8 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i7);
                    block = 53; continue;
                case 98:
                    o7 = ((api.sun.misc.Unsafe) o2).getObject(o1, l9);
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    i7 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.g(o7);
                    if (i7 <= 0) { block = 161; continue; }
                case 99:
                    i9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i9 == 0) { block = 101; continue; }
                case 100:
                    l9 = (long) i6;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l9, i7);
                case 101:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i8);
                    i8 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i7);
                    block = 53; continue;
                case 102:
                    o7 = ((api.sun.misc.Unsafe) o2).getObject(o1, l9);
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    i7 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.i(o7);
                    if (i7 <= 0) { block = 161; continue; }
                case 103:
                    i9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).i;
                    if (i9 == 0) { block = 105; continue; }
                case 104:
                    l9 = (long) i6;
                    ((api.sun.misc.Unsafe) o2).putInt(o1, l9, i7);
                case 105:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(i8);
                    i8 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i7);
                    block = 53; continue;
                case 106:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.L(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.s(i8, o6, i3);
                    block = 10; continue;
                case 107:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.L(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.q(i8, o6, i3);
                    block = 10; continue;
                case 108:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.L(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.h(i8, o6, i3);
                    block = 10; continue;
                case 109:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.L(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.f(i8, o6, i3);
                    block = 10; continue;
                case 110:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.L(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.d(i8, o6, i3);
                    block = 10; continue;
                case 111:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.L(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.v(i8, o6, i3);
                    block = 10; continue;
                case 112:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.L(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.c(i8, o6);
                    block = 10; continue;
                case 113:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.L(o1, l9);
                    o7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i4);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.p(i8, o6, o7);
                    block = 10; continue;
                case 114:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.L(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.u(i8, o6);
                    block = 10; continue;
                case 115:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.L(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.a(i8, o6, i3);
                    block = 10; continue;
                case 116:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.L(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.f(i8, o6, i3);
                    block = 10; continue;
                case 117:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.L(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.h(i8, o6, i3);
                    block = 10; continue;
                case 118:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.L(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.k(i8, o6, i3);
                    block = 10; continue;
                case 119:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.L(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.x(i8, o6, i3);
                    block = 10; continue;
                case 120:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.L(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.m(i8, o6, i3);
                    block = 10; continue;
                case 121:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.L(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.f(i8, o6, i3);
                    block = 10; continue;
                case 122:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.L(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.h(i8, o6, i3);
                    block = 10; continue;
                case 123:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(o1, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 124:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(o1, l9);
                    o6 = bridge.Runtime.cast(o6, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                    o7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i4);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.s(i8, o6, o7);
                    block = 10; continue;
                case 125:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(o1, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 126:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.P(i8, l6);
                    block = 10; continue;
                case 127:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(o1, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 128:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.N(i8, i6);
                    block = 10; continue;
                case 129:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(o1, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 130:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.L(i8, l11);
                    block = 10; continue;
                case 131:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(o1, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 132:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.J(i8, i3);
                    block = 10; continue;
                case 133:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(o1, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 134:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.k(i8, i6);
                    block = 10; continue;
                case 135:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(o1, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 136:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.U(i8, i6);
                    block = 10; continue;
                case 137:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(o1, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 138:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(o1, l9);
                    o6 = bridge.Runtime.cast(o6, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.g(i8, o6);
                    block = 10; continue;
                case 139:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(o1, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 140:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(o1, l9);
                    o7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i4);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.o(i8, o6, o7);
                    block = 10; continue;
                case 141:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(o1, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 142:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(o1, l9);
                    i7 = (o6 instanceof api.com.google.crypto.tink.shaded.protobuf.ByteString ? 1 : 0);
                    if (i7 == 0) { block = 144; continue; }
                case 143:
                    o6 = bridge.Runtime.cast(o6, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.g(i8, o6);
                    block = 10; continue;
                case 144:
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.R(i8, o6);
                    block = 10; continue;
                case 145:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(o1, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 146:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.d(i8, i14);
                    block = 10; continue;
                case 147:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(o1, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 148:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.m(i8, i3);
                    block = 10; continue;
                case 149:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(o1, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 150:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.o(i8, l11);
                    block = 10; continue;
                case 151:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(o1, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 152:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.z(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.v(i8, i6);
                    block = 10; continue;
                case 153:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(o1, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 154:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.W(i8, l6);
                    block = 10; continue;
                case 155:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(o1, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 156:
                    l6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(o1, l9);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.x(i8, l6);
                    block = 10; continue;
                case 157:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(o1, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 158:
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.q(i8, Float.intBitsToFloat(i13));
                    block = 10; continue;
                case 159:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(o1, i4);
                    if (i6 == 0) { block = 161; continue; }
                case 160:
                    l6 = 0L;
                    i6 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.i(i8, Double.longBitsToDouble(l6));
                    block = 10; continue;
                case 161:
                    i4 = i4 + 3;
                    block = 1; continue;
                case 162:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).o;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).z(o2, o1);
                    i5 = i5 + i1;
                    return i5;
            }
        }
    }

    /** y0(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/v0;)V */
    public static void y0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l8 = 0L, l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).f;
                    if (i3 == 0) { block = 3; continue; }
                case 1:
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).p;
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o3).c(o1);
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o3).m();
                    if (i5 != 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o3).s();
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    block = 4; continue;
                case 3:
                    i3 = 0;
                    o3 = null;
                    i5 = 0;
                    o5 = null;
                case 4:
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).a;
                    i6 = java.lang.reflect.Array.getLength(o6);
                    o7 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s;
                    i8 = 0xfffff;
                    i11 = i8;
                    i10 = 0;
                    o10 = null;
                    i12 = 0;
                    o12 = null;
                case 5:
                    if (i10 >= i6) { block = 124; continue; }
                case 6:
                    i13 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).x0(i10);
                    i14 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    i15 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.w0(i13);
                    i4 = 17;
                    if (i15 > i4) { block = 10; continue; }
                case 7:
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).a;
                    i16 = i10 + 2;
                    i4 = ((int[]) o4)[i16];
                    i9 = i4 & i8;
                    if (i9 == i11) { block = 9; continue; }
                case 8:
                    l11 = (long) i9;
                    i12 = ((api.sun.misc.Unsafe) o7).getInt(o1, l11);
                    i11 = i9;
                case 9:
                    i4 = i4 >>> 20;
                    i9 = 1;
                    i4 = i9 << i4;
                    block = 11; continue;
                case 10:
                    i4 = 0;
                    o4 = null;
                case 11:
                    if (o5 == null) { block = 16; continue; }
                case 12:
                    o9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).p;
                    i9 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o9).a(o5);
                    if (i9 > i14) { block = 16; continue; }
                case 13:
                    o9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).p;
                    ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o9).j(o2, o5);
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 15; continue; }
                case 14:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    block = 11; continue;
                case 15:
                    i5 = 0;
                    o5 = null;
                    block = 11; continue;
                case 16:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i13);
                    switch (i15) {
                        case 0: block = 121; continue;
                        case 1: block = 119; continue;
                        case 2: block = 117; continue;
                        case 3: block = 115; continue;
                        case 4: block = 113; continue;
                        case 5: block = 111; continue;
                        case 6: block = 109; continue;
                        case 7: block = 107; continue;
                        case 8: block = 105; continue;
                        case 9: block = 103; continue;
                        case 10: block = 101; continue;
                        case 11: block = 99; continue;
                        case 12: block = 97; continue;
                        case 13: block = 95; continue;
                        case 14: block = 93; continue;
                        case 15: block = 91; continue;
                        case 16: block = 89; continue;
                        case 17: block = 87; continue;
                        case 18: block = 86; continue;
                        case 19: block = 85; continue;
                        case 20: block = 84; continue;
                        case 21: block = 83; continue;
                        case 22: block = 82; continue;
                        case 23: block = 81; continue;
                        case 24: block = 80; continue;
                        case 25: block = 79; continue;
                        case 26: block = 78; continue;
                        case 27: block = 77; continue;
                        case 28: block = 76; continue;
                        case 29: block = 75; continue;
                        case 30: block = 74; continue;
                        case 31: block = 73; continue;
                        case 32: block = 72; continue;
                        case 33: block = 71; continue;
                        case 34: block = 70; continue;
                        case 35: block = 69; continue;
                        case 36: block = 68; continue;
                        case 37: block = 67; continue;
                        case 38: block = 66; continue;
                        case 39: block = 65; continue;
                        case 40: block = 64; continue;
                        case 41: block = 63; continue;
                        case 42: block = 62; continue;
                        case 43: block = 61; continue;
                        case 44: block = 60; continue;
                        case 45: block = 59; continue;
                        case 46: block = 58; continue;
                        case 47: block = 57; continue;
                        case 48: block = 56; continue;
                        case 49: block = 55; continue;
                        case 50: block = 54; continue;
                        case 51: block = 52; continue;
                        case 52: block = 50; continue;
                        case 53: block = 48; continue;
                        case 54: block = 46; continue;
                        case 55: block = 44; continue;
                        case 56: block = 42; continue;
                        case 57: block = 40; continue;
                        case 58: block = 38; continue;
                        case 59: block = 36; continue;
                        case 60: block = 34; continue;
                        case 61: block = 32; continue;
                        case 62: block = 30; continue;
                        case 63: block = 28; continue;
                        case 64: block = 26; continue;
                        case 65: block = 24; continue;
                        case 66: block = 22; continue;
                        case 67: block = 20; continue;
                        case 68: block = 18; continue;
                    }
                case 17:
                    i13 = 0;
                    o13 = null;
                    block = 123; continue;
                case 18:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i14, i10);
                    if (i4 == 0) { block = 17; continue; }
                case 19:
                    o4 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).v(i10);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).o(i14, o4, o8);
                    block = 17; continue;
                case 20:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i14, i10);
                    if (i4 == 0) { block = 17; continue; }
                case 21:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).F(i14, l8);
                    block = 17; continue;
                case 22:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i14, i10);
                    if (i4 == 0) { block = 17; continue; }
                case 23:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).N(i14, i4);
                    block = 17; continue;
                case 24:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i14, i10);
                    if (i4 == 0) { block = 17; continue; }
                case 25:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).z(i14, l8);
                    block = 17; continue;
                case 26:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i14, i10);
                    if (i4 == 0) { block = 17; continue; }
                case 27:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).u(i14, i4);
                    block = 17; continue;
                case 28:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i14, i10);
                    if (i4 == 0) { block = 17; continue; }
                case 29:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).J(i14, i4);
                    block = 17; continue;
                case 30:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i14, i10);
                    if (i4 == 0) { block = 17; continue; }
                case 31:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).b(i14, i4);
                    block = 17; continue;
                case 32:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i14, i10);
                    if (i4 == 0) { block = 17; continue; }
                case 33:
                    o4 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o4 = bridge.Runtime.cast(o4, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).C(i14, o4);
                    block = 17; continue;
                case 34:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i14, i10);
                    if (i4 == 0) { block = 17; continue; }
                case 35:
                    o4 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).v(i10);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).g(i14, o4, o8);
                    block = 17; continue;
                case 36:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i14, i10);
                    if (i4 == 0) { block = 17; continue; }
                case 37:
                    o4 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).C0(i14, o4, o2);
                    block = 17; continue;
                case 38:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i14, i10);
                    if (i4 == 0) { block = 17; continue; }
                case 39:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Z(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).s(i14, i4);
                    block = 17; continue;
                case 40:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i14, i10);
                    if (i4 == 0) { block = 17; continue; }
                case 41:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).d(i14, i4);
                    block = 17; continue;
                case 42:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i14, i10);
                    if (i4 == 0) { block = 17; continue; }
                case 43:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).j(i14, l8);
                    block = 17; continue;
                case 44:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i14, i10);
                    if (i4 == 0) { block = 17; continue; }
                case 45:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).w(i14, i4);
                    block = 17; continue;
                case 46:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i14, i10);
                    if (i4 == 0) { block = 17; continue; }
                case 47:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).n(i14, l8);
                    block = 17; continue;
                case 48:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i14, i10);
                    if (i4 == 0) { block = 17; continue; }
                case 49:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).r(i14, l8);
                    block = 17; continue;
                case 50:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i14, i10);
                    if (i4 == 0) { block = 17; continue; }
                case 51:
                    i4 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.MessageSchema.b0(o1, l8));
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).G(i14, Float.intBitsToFloat(i4));
                    block = 17; continue;
                case 52:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).J(o1, i14, i10);
                    if (i4 == 0) { block = 17; continue; }
                case 53:
                    l8 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.MessageSchema.a0(o1, l8));
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).e(i14, Double.longBitsToDouble(l8));
                    block = 17; continue;
                case 54:
                    o4 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).B0(o2, i14, o4, i10);
                    block = 17; continue;
                case 55:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    o9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).v(i10);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.U(i4, o8, o2, o9);
                    block = 17; continue;
                case 56:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    i13 = 1;
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.b0(i4, o8, o2, i13);
                    block = 17; continue;
                case 57:
                    i13 = 1;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.a0(i4, o8, o2, i13);
                    block = 17; continue;
                case 58:
                    i13 = 1;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Z(i4, o8, o2, i13);
                    block = 17; continue;
                case 59:
                    i13 = 1;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Y(i4, o8, o2, i13);
                    block = 17; continue;
                case 60:
                    i13 = 1;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Q(i4, o8, o2, i13);
                    block = 17; continue;
                case 61:
                    i13 = 1;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.d0(i4, o8, o2, i13);
                    block = 17; continue;
                case 62:
                    i13 = 1;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.N(i4, o8, o2, i13);
                    block = 17; continue;
                case 63:
                    i13 = 1;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.R(i4, o8, o2, i13);
                    block = 17; continue;
                case 64:
                    i13 = 1;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.S(i4, o8, o2, i13);
                    block = 17; continue;
                case 65:
                    i13 = 1;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.V(i4, o8, o2, i13);
                    block = 17; continue;
                case 66:
                    i13 = 1;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.e0(i4, o8, o2, i13);
                    block = 17; continue;
                case 67:
                    i13 = 1;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.W(i4, o8, o2, i13);
                    block = 17; continue;
                case 68:
                    i13 = 1;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.T(i4, o8, o2, i13);
                    block = 17; continue;
                case 69:
                    i13 = 1;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.P(i4, o8, o2, i13);
                    block = 17; continue;
                case 70:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    i13 = 0;
                    o13 = null;
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.b0(i4, o8, o2, i13);
                    block = 123; continue;
                case 71:
                    i13 = 0;
                    o13 = null;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.a0(i4, o8, o2, i13);
                    block = 123; continue;
                case 72:
                    i13 = 0;
                    o13 = null;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Z(i4, o8, o2, i13);
                    block = 123; continue;
                case 73:
                    i13 = 0;
                    o13 = null;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Y(i4, o8, o2, i13);
                    block = 123; continue;
                case 74:
                    i13 = 0;
                    o13 = null;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Q(i4, o8, o2, i13);
                    block = 123; continue;
                case 75:
                    i13 = 0;
                    o13 = null;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.d0(i4, o8, o2, i13);
                    block = 123; continue;
                case 76:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.O(i4, o8, o2);
                    block = 17; continue;
                case 77:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    o9 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).v(i10);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.X(i4, o8, o2, o9);
                    block = 17; continue;
                case 78:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.c0(i4, o8, o2);
                    block = 17; continue;
                case 79:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    i13 = 0;
                    o13 = null;
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.N(i4, o8, o2, i13);
                    block = 123; continue;
                case 80:
                    i13 = 0;
                    o13 = null;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.R(i4, o8, o2, i13);
                    block = 123; continue;
                case 81:
                    i13 = 0;
                    o13 = null;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.S(i4, o8, o2, i13);
                    block = 123; continue;
                case 82:
                    i13 = 0;
                    o13 = null;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.V(i4, o8, o2, i13);
                    block = 123; continue;
                case 83:
                    i13 = 0;
                    o13 = null;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.e0(i4, o8, o2, i13);
                    block = 123; continue;
                case 84:
                    i13 = 0;
                    o13 = null;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.W(i4, o8, o2, i13);
                    block = 123; continue;
                case 85:
                    i13 = 0;
                    o13 = null;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.T(i4, o8, o2, i13);
                    block = 123; continue;
                case 86:
                    i13 = 0;
                    o13 = null;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).X(i10);
                    o8 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.P(i4, o8, o2, i13);
                    block = 123; continue;
                case 87:
                    i13 = 0;
                    o13 = null;
                    i4 = i4 & i12;
                    if (i4 == 0) { block = 123; continue; }
                case 88:
                    o4 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).v(i10);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).o(i14, o4, o8);
                    block = 123; continue;
                case 89:
                    i13 = 0;
                    o13 = null;
                    i4 = i4 & i12;
                    if (i4 == 0) { block = 123; continue; }
                case 90:
                    l8 = ((api.sun.misc.Unsafe) o7).getLong(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).F(i14, l8);
                    block = 123; continue;
                case 91:
                    i13 = 0;
                    o13 = null;
                    i4 = i4 & i12;
                    if (i4 == 0) { block = 123; continue; }
                case 92:
                    i4 = ((api.sun.misc.Unsafe) o7).getInt(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).N(i14, i4);
                    block = 123; continue;
                case 93:
                    i13 = 0;
                    o13 = null;
                    i4 = i4 & i12;
                    if (i4 == 0) { block = 123; continue; }
                case 94:
                    l8 = ((api.sun.misc.Unsafe) o7).getLong(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).z(i14, l8);
                    block = 123; continue;
                case 95:
                    i13 = 0;
                    o13 = null;
                    i4 = i4 & i12;
                    if (i4 == 0) { block = 123; continue; }
                case 96:
                    i4 = ((api.sun.misc.Unsafe) o7).getInt(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).u(i14, i4);
                    block = 123; continue;
                case 97:
                    i13 = 0;
                    o13 = null;
                    i4 = i4 & i12;
                    if (i4 == 0) { block = 123; continue; }
                case 98:
                    i4 = ((api.sun.misc.Unsafe) o7).getInt(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).J(i14, i4);
                    block = 123; continue;
                case 99:
                    i13 = 0;
                    o13 = null;
                    i4 = i4 & i12;
                    if (i4 == 0) { block = 123; continue; }
                case 100:
                    i4 = ((api.sun.misc.Unsafe) o7).getInt(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).b(i14, i4);
                    block = 123; continue;
                case 101:
                    i13 = 0;
                    o13 = null;
                    i4 = i4 & i12;
                    if (i4 == 0) { block = 123; continue; }
                case 102:
                    o4 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o4 = bridge.Runtime.cast(o4, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).C(i14, o4);
                    block = 123; continue;
                case 103:
                    i13 = 0;
                    o13 = null;
                    i4 = i4 & i12;
                    if (i4 == 0) { block = 123; continue; }
                case 104:
                    o4 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    o8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).v(i10);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).g(i14, o4, o8);
                    block = 123; continue;
                case 105:
                    i13 = 0;
                    o13 = null;
                    i4 = i4 & i12;
                    if (i4 == 0) { block = 123; continue; }
                case 106:
                    o4 = ((api.sun.misc.Unsafe) o7).getObject(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).C0(i14, o4, o2);
                    block = 123; continue;
                case 107:
                    i13 = 0;
                    o13 = null;
                    i4 = i4 & i12;
                    if (i4 == 0) { block = 123; continue; }
                case 108:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.l(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).s(i14, i4);
                    block = 123; continue;
                case 109:
                    i13 = 0;
                    o13 = null;
                    i4 = i4 & i12;
                    if (i4 == 0) { block = 123; continue; }
                case 110:
                    i4 = ((api.sun.misc.Unsafe) o7).getInt(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).d(i14, i4);
                    block = 123; continue;
                case 111:
                    i13 = 0;
                    o13 = null;
                    i4 = i4 & i12;
                    if (i4 == 0) { block = 123; continue; }
                case 112:
                    l8 = ((api.sun.misc.Unsafe) o7).getLong(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).j(i14, l8);
                    block = 123; continue;
                case 113:
                    i13 = 0;
                    o13 = null;
                    i4 = i4 & i12;
                    if (i4 == 0) { block = 123; continue; }
                case 114:
                    i4 = ((api.sun.misc.Unsafe) o7).getInt(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).w(i14, i4);
                    block = 123; continue;
                case 115:
                    i13 = 0;
                    o13 = null;
                    i4 = i4 & i12;
                    if (i4 == 0) { block = 123; continue; }
                case 116:
                    l8 = ((api.sun.misc.Unsafe) o7).getLong(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).n(i14, l8);
                    block = 123; continue;
                case 117:
                    i13 = 0;
                    o13 = null;
                    i4 = i4 & i12;
                    if (i4 == 0) { block = 123; continue; }
                case 118:
                    l8 = ((api.sun.misc.Unsafe) o7).getLong(o1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).r(i14, l8);
                    block = 123; continue;
                case 119:
                    i13 = 0;
                    o13 = null;
                    i4 = i4 & i12;
                    if (i4 == 0) { block = 123; continue; }
                case 120:
                    i4 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s(o1, l8));
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).G(i14, Float.intBitsToFloat(i4));
                    block = 123; continue;
                case 121:
                    i13 = 0;
                    o13 = null;
                    i4 = i4 & i12;
                    if (i4 == 0) { block = 123; continue; }
                case 122:
                    l8 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.MessageSchema.o(o1, l8));
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) o2).e(i14, Double.longBitsToDouble(l8));
                case 123:
                    i10 = i10 + 3;
                    i8 = 0xfffff;
                    block = 5; continue;
                case 124:
                    if (o5 == null) { block = 128; continue; }
                case 125:
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).p;
                    ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o4).j(o2, o5);
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 127; continue; }
                case 126:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o5 = o4;
                    block = 124; continue;
                case 127:
                    i5 = 0;
                    o5 = null;
                    block = 124; continue;
                case 128:
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).o;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).D0(o3, o1, o2);
                    return;
            }
        }
    }

    /** z(Lcom/google/crypto/tink/shaded/protobuf/o0;Ljava/lang/Object;)I */
    public static int z(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg2 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg1).g(arg2);
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg1).h(arg2);
        return iA1;
    }

    /** z0(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/v0;)V */
    public static void z0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l8 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).f;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).p;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o0).c(arg1);
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).m();
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).s();
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    block = 4; continue;
                case 3:
                    o0 = o1;
                    o2 = o0;
                case 4:
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).a;
                    i3 = java.lang.reflect.Array.getLength(o3);
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                case 5:
                    if (i5 >= i3) { block = 120; continue; }
                case 6:
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).x0(i5);
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                case 7:
                    if (o2 == null) { block = 12; continue; }
                case 8:
                    o8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).p;
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o8).a(o2);
                    if (i8 > i7) { block = 12; continue; }
                case 9:
                    o8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).p;
                    ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o8).j(arg2, o2);
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    block = 7; continue;
                case 11:
                    o2 = o1;
                    block = 7; continue;
                case 12:
                    i8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.w0(i6);
                    i9 = 1;
                    switch (i8) {
                        case 0: block = 117; continue;
                        case 1: block = 115; continue;
                        case 2: block = 113; continue;
                        case 3: block = 111; continue;
                        case 4: block = 109; continue;
                        case 5: block = 107; continue;
                        case 6: block = 105; continue;
                        case 7: block = 103; continue;
                        case 8: block = 101; continue;
                        case 9: block = 99; continue;
                        case 10: block = 97; continue;
                        case 11: block = 95; continue;
                        case 12: block = 93; continue;
                        case 13: block = 91; continue;
                        case 14: block = 89; continue;
                        case 15: block = 87; continue;
                        case 16: block = 85; continue;
                        case 17: block = 83; continue;
                        case 18: block = 82; continue;
                        case 19: block = 81; continue;
                        case 20: block = 80; continue;
                        case 21: block = 79; continue;
                        case 22: block = 78; continue;
                        case 23: block = 77; continue;
                        case 24: block = 76; continue;
                        case 25: block = 75; continue;
                        case 26: block = 74; continue;
                        case 27: block = 73; continue;
                        case 28: block = 72; continue;
                        case 29: block = 71; continue;
                        case 30: block = 70; continue;
                        case 31: block = 69; continue;
                        case 32: block = 68; continue;
                        case 33: block = 67; continue;
                        case 34: block = 66; continue;
                        case 35: block = 65; continue;
                        case 36: block = 64; continue;
                        case 37: block = 63; continue;
                        case 38: block = 62; continue;
                        case 39: block = 61; continue;
                        case 40: block = 60; continue;
                        case 41: block = 59; continue;
                        case 42: block = 58; continue;
                        case 43: block = 57; continue;
                        case 44: block = 56; continue;
                        case 45: block = 55; continue;
                        case 46: block = 54; continue;
                        case 47: block = 53; continue;
                        case 48: block = 52; continue;
                        case 49: block = 51; continue;
                        case 50: block = 50; continue;
                        case 51: block = 48; continue;
                        case 52: block = 46; continue;
                        case 53: block = 44; continue;
                        case 54: block = 42; continue;
                        case 55: block = 40; continue;
                        case 56: block = 38; continue;
                        case 57: block = 36; continue;
                        case 58: block = 34; continue;
                        case 59: block = 32; continue;
                        case 60: block = 30; continue;
                        case 61: block = 28; continue;
                        case 62: block = 26; continue;
                        case 63: block = 24; continue;
                        case 64: block = 22; continue;
                        case 65: block = 20; continue;
                        case 66: block = 18; continue;
                        case 67: block = 16; continue;
                        case 68: block = 14; continue;
                    }
                case 13:
                    block = 119; continue;
                case 14:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i7, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 15:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i5);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).o(i7, o6, o8);
                    block = 119; continue;
                case 16:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i7, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 17:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).F(i7, l8);
                    block = 119; continue;
                case 18:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i7, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 19:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).N(i7, i6);
                    block = 119; continue;
                case 20:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i7, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 21:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).z(i7, l8);
                    block = 119; continue;
                case 22:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i7, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 23:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).u(i7, i6);
                    block = 119; continue;
                case 24:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i7, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 25:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).J(i7, i6);
                    block = 119; continue;
                case 26:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i7, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 27:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).b(i7, i6);
                    block = 119; continue;
                case 28:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i7, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 29:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).C(i7, o6);
                    block = 119; continue;
                case 30:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i7, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 31:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i5);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).g(i7, o6, o8);
                    block = 119; continue;
                case 32:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i7, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 33:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C0(i7, o6, arg2);
                    block = 119; continue;
                case 34:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i7, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 35:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Z(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).s(i7, i6);
                    block = 119; continue;
                case 36:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i7, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 37:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).d(i7, i6);
                    block = 119; continue;
                case 38:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i7, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 39:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).j(i7, l8);
                    block = 119; continue;
                case 40:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i7, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 41:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.c0(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).w(i7, i6);
                    block = 119; continue;
                case 42:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i7, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 43:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).n(i7, l8);
                    block = 119; continue;
                case 44:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i7, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 45:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.d0(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).r(i7, l8);
                    block = 119; continue;
                case 46:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i7, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 47:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    i6 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.MessageSchema.b0(arg1, l8));
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).G(i7, Float.intBitsToFloat(i6));
                    block = 119; continue;
                case 48:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).J(arg1, i7, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 49:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    l8 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.MessageSchema.a0(arg1, l8));
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).e(i7, Double.longBitsToDouble(l8));
                    block = 119; continue;
                case 50:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).B0(arg2, i7, o6, i5);
                    block = 119; continue;
                case 51:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    o8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i5);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.U(i7, o6, arg2, o8);
                    block = 119; continue;
                case 52:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l10 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l10);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.b0(i7, o6, arg2, i9);
                    block = 119; continue;
                case 53:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l10 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l10);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.a0(i7, o6, arg2, i9);
                    block = 119; continue;
                case 54:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l10 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l10);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Z(i7, o6, arg2, i9);
                    block = 119; continue;
                case 55:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l10 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l10);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Y(i7, o6, arg2, i9);
                    block = 119; continue;
                case 56:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l10 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l10);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Q(i7, o6, arg2, i9);
                    block = 119; continue;
                case 57:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l10 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l10);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.d0(i7, o6, arg2, i9);
                    block = 119; continue;
                case 58:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l10 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l10);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.N(i7, o6, arg2, i9);
                    block = 119; continue;
                case 59:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l10 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l10);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.R(i7, o6, arg2, i9);
                    block = 119; continue;
                case 60:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l10 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l10);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.S(i7, o6, arg2, i9);
                    block = 119; continue;
                case 61:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l10 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l10);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.V(i7, o6, arg2, i9);
                    block = 119; continue;
                case 62:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l10 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l10);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.e0(i7, o6, arg2, i9);
                    block = 119; continue;
                case 63:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l10 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l10);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.W(i7, o6, arg2, i9);
                    block = 119; continue;
                case 64:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l10 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l10);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.T(i7, o6, arg2, i9);
                    block = 119; continue;
                case 65:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l10 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l10);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.P(i7, o6, arg2, i9);
                    block = 119; continue;
                case 66:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.b0(i7, o6, arg2, i4);
                    block = 119; continue;
                case 67:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.a0(i7, o6, arg2, i4);
                    block = 119; continue;
                case 68:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Z(i7, o6, arg2, i4);
                    block = 119; continue;
                case 69:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Y(i7, o6, arg2, i4);
                    block = 119; continue;
                case 70:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Q(i7, o6, arg2, i4);
                    block = 119; continue;
                case 71:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.d0(i7, o6, arg2, i4);
                    block = 119; continue;
                case 72:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.O(i7, o6, arg2);
                    block = 119; continue;
                case 73:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    o8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i5);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.X(i7, o6, arg2, o8);
                    block = 119; continue;
                case 74:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.c0(i7, o6, arg2);
                    block = 119; continue;
                case 75:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.N(i7, o6, arg2, i4);
                    block = 119; continue;
                case 76:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.R(i7, o6, arg2, i4);
                    block = 119; continue;
                case 77:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.S(i7, o6, arg2, i4);
                    block = 119; continue;
                case 78:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.V(i7, o6, arg2, i4);
                    block = 119; continue;
                case 79:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.e0(i7, o6, arg2, i4);
                    block = 119; continue;
                case 80:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.W(i7, o6, arg2, i4);
                    block = 119; continue;
                case 81:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.T(i7, o6, arg2, i4);
                    block = 119; continue;
                case 82:
                    i7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).X(i5);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.P(i7, o6, arg2, i4);
                    block = 119; continue;
                case 83:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 84:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i5);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).o(i7, o6, o8);
                    block = 119; continue;
                case 85:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 86:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.M(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).F(i7, l8);
                    block = 119; continue;
                case 87:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 88:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.A(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).N(i7, i6);
                    block = 119; continue;
                case 89:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 90:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.M(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).z(i7, l8);
                    block = 119; continue;
                case 91:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 92:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.A(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).u(i7, i6);
                    block = 119; continue;
                case 93:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 94:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.A(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).J(i7, i6);
                    block = 119; continue;
                case 95:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 96:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.A(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).b(i7, i6);
                    block = 119; continue;
                case 97:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 98:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o6 = bridge.Runtime.cast(o6, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).C(i7, o6);
                    block = 119; continue;
                case 99:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 100:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    o8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).v(i5);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).g(i7, o6, o8);
                    block = 119; continue;
                case 101:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 102:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C0(i7, o6, arg2);
                    block = 119; continue;
                case 103:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 104:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.l(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).s(i7, i6);
                    block = 119; continue;
                case 105:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 106:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.A(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).d(i7, i6);
                    block = 119; continue;
                case 107:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 108:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.M(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).j(i7, l8);
                    block = 119; continue;
                case 109:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 110:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    i6 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.A(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).w(i7, i6);
                    block = 119; continue;
                case 111:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 112:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.M(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).n(i7, l8);
                    block = 119; continue;
                case 113:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 114:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.M(arg1, l8);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).r(i7, l8);
                    block = 119; continue;
                case 115:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 116:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    i6 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.MessageSchema.s(arg1, l8));
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).G(i7, Float.intBitsToFloat(i6));
                    block = 119; continue;
                case 117:
                    i8 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).C(arg1, i5);
                    if (i8 == 0) { block = 119; continue; }
                case 118:
                    l8 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.Y(i6);
                    l8 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.MessageSchema.o(arg1, l8));
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).e(i7, Double.longBitsToDouble(l8));
                case 119:
                    i5 = i5 + 3;
                    block = 5; continue;
                case 120:
                    if (o2 == null) { block = 124; continue; }
                case 121:
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).p;
                    ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o3).j(arg2, o2);
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 123; continue; }
                case 122:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    block = 120; continue;
                case 123:
                    o2 = o1;
                    block = 120; continue;
                case 124:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).o;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) self).D0(o0, arg1, arg2);
                    return;
            }
        }
    }
}
