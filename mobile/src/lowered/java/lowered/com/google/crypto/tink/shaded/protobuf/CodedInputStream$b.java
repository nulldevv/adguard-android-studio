package lowered.com.google.crypto.tink.shaded.protobuf;

/** CodedInputStream.java (com.google.crypto.tink.shaded.protobuf.i$b) */
public final class CodedInputStream$b {
    /** [B */
    public byte[] g;
    public boolean h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public boolean n;
    public int o;

    /** <init>([BIIZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) self).$init(o0);
        i0 = 0x7fffffff;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).o = i0;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).g = arg1;
        arg3 = arg3 + arg2;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).i = arg3;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k = arg2;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).l = arg2;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).h = arg4;
        return;
    }

    /** <init>([BIIZLcom/google/crypto/tink/shaded/protobuf/i$a;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** A()Ljava/lang/String; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).J();
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).i;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k;
                    i1 = i1 - i2;
                    if (i0 > i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).g;
                    o1 = api.com.google.crypto.tink.shaded.protobuf.Utf8.e(o1, i2, i0);
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k;
                    i2 = i2 + i0;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k = i2;
                    return o1;
                case 3:
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = "";
                    return o0;
                case 5:
                    if (i0 > 0) { block = 7; continue; }
                case 6:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.g();
                    throw (Throwable) o0;
                case 7:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) o0;
            }
        }
    }

    /** B()I */
    public static int B(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).e();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).m = i0;
                    return i0;
                case 2:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).J();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).m = i0;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.a(i0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).m;
                    return i0;
                case 4:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.c();
                    throw (Throwable) o0;
            }
        }
    }

    /** C()I */
    public static int C(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).J();
        return i0;
    }

    /** D()J */
    public static long D(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).K();
        return l0;
    }

    /** E(I)Z */
    public static int E(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(arg1);
                    i1 = 1;
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    if (i0 == i1) { block = 11; continue; }
                case 2:
                    i2 = 2;
                    if (i0 == i2) { block = 10; continue; }
                case 3:
                    i2 = 3;
                    i3 = 4;
                    if (i0 == i2) { block = 9; continue; }
                case 4:
                    if (i0 == i3) { block = 8; continue; }
                case 5:
                    arg1 = 5;
                    if (i0 != arg1) { block = 7; continue; }
                case 6:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).O(i3);
                    return i1;
                case 7:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) oA1;
                case 8:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 9:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).N();
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.a(arg1);
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.c(arg1, i3);
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).a(arg1);
                    return i1;
                case 10:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).J();
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).O(arg1);
                    return i1;
                case 11:
                    arg1 = 8;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).O(arg1);
                    return i1;
                case 12:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).P();
                    return i1;
            }
        }
    }

    /** F()B */
    public static int F(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).i;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).g;
                    i2 = i0 + 1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k = i2;
                    i0 = ((byte[]) o1)[i0];
                    return i0;
                case 2:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) o0;
            }
        }
    }

    /** G(I)[B */
    public static Object G(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 <= 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).i;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k;
                    i0 = i0 - i1;
                    if (arg1 > i0) { block = 3; continue; }
                case 2:
                    arg1 = arg1 + i1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k = arg1;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).g;
                    oA1 = api.java.util.Arrays.copyOfRange(o0, i1, arg1);
                    return oA1;
                case 3:
                    if (arg1 > 0) { block = 7; continue; }
                case 4:
                    if (arg1 != 0) { block = 6; continue; }
                case 5:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.Internal.d;
                    return oA1;
                case 6:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.g();
                    throw (Throwable) oA1;
                case 7:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) oA1;
            }
        }
    }

    /** H()I */
    public static int H(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).i;
                    i1 = i1 - i0;
                    i2 = 4;
                    if (i1 < i2) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).g;
                    i2 = i0 + 4;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k = i2;
                    i2 = ((byte[]) o1)[i0];
                    i2 = i2 & 255;
                    i3 = i0 + 1;
                    i3 = ((byte[]) o1)[i3];
                    i3 = i3 & 255;
                    i3 = i3 << 8;
                    i2 = i2 | i3;
                    i3 = i0 + 2;
                    i3 = ((byte[]) o1)[i3];
                    i3 = i3 & 255;
                    i3 = i3 << 16;
                    i2 = i2 | i3;
                    i0 = i0 + 3;
                    i0 = ((byte[]) o1)[i0];
                    i0 = i0 & 255;
                    i0 = i0 << 24;
                    i0 = i0 | i2;
                    return i0;
                case 2:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) o0;
            }
        }
    }

    /** I()J */
    public static long I(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).i;
                    i1 = i1 - i0;
                    i2 = 8;
                    if (i1 < i2) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).g;
                    i3 = i0 + 8;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k = i3;
                    i3 = ((byte[]) o1)[i0];
                    l3 = (long) i3;
                    l5 = 255L;
                    l3 = l3 & l5;
                    i7 = i0 + 1;
                    i7 = ((byte[]) o1)[i7];
                    l7 = (long) i7;
                    l7 = l7 & l5;
                    l7 = l7 << i2;
                    l2 = l3 | l7;
                    i4 = i0 + 2;
                    i4 = ((byte[]) o1)[i4];
                    l7 = (long) i4;
                    l7 = l7 & l5;
                    i4 = 16;
                    l7 = l7 << i4;
                    l2 = l2 | l7;
                    i4 = i0 + 3;
                    i4 = ((byte[]) o1)[i4];
                    l7 = (long) i4;
                    l7 = l7 & l5;
                    i4 = 24;
                    l7 = l7 << i4;
                    l2 = l2 | l7;
                    i4 = i0 + 4;
                    i4 = ((byte[]) o1)[i4];
                    l7 = (long) i4;
                    l7 = l7 & l5;
                    i4 = 32;
                    l7 = l7 << i4;
                    l2 = l2 | l7;
                    i4 = i0 + 5;
                    i4 = ((byte[]) o1)[i4];
                    l7 = (long) i4;
                    l7 = l7 & l5;
                    i4 = 40;
                    l7 = l7 << i4;
                    l2 = l2 | l7;
                    i4 = i0 + 6;
                    i4 = ((byte[]) o1)[i4];
                    l7 = (long) i4;
                    l7 = l7 & l5;
                    i4 = 48;
                    l7 = l7 << i4;
                    l2 = l2 | l7;
                    i0 = i0 + 7;
                    i0 = ((byte[]) o1)[i0];
                    l0 = (long) i0;
                    l0 = l0 & l5;
                    i4 = 56;
                    l0 = l0 << i4;
                    l0 = l0 | l2;
                    return l0;
                case 2:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) o0;
            }
        }
    }

    /** J()I */
    public static int J(Object self) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).i;
                    if (i1 != i0) { block = 2; continue; }
                case 1:
                    block = 20; continue;
                case 2:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).g;
                    i3 = i0 + 1;
                    i4 = ((byte[]) o2)[i0];
                    if (i4 < 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k = i3;
                    return i4;
                case 4:
                    i1 = i1 - i3;
                    i5 = 9;
                    if (i1 >= i5) { block = 6; continue; }
                case 5:
                    block = 20; continue;
                case 6:
                    i1 = i0 + 2;
                    i3 = ((byte[]) o2)[i3];
                    i3 = i3 << 7;
                    i3 = i3 ^ i4;
                    if (i3 >= 0) { block = 8; continue; }
                case 7:
                    i0 = i3 ^ -128;
                    block = 24; continue;
                case 8:
                    i4 = i0 + 3;
                    i1 = ((byte[]) o2)[i1];
                    i1 = i1 << 14;
                    i1 = i1 ^ i3;
                    if (i1 < 0) { block = 11; continue; }
                case 9:
                    i0 = i1 ^ 16256;
                case 10:
                    i1 = i4;
                    block = 24; continue;
                case 11:
                    i3 = i0 + 4;
                    i4 = ((byte[]) o2)[i4];
                    i4 = i4 << 21;
                    i1 = i1 ^ i4;
                    if (i1 >= 0) { block = 14; continue; }
                case 12:
                    i0 = -2080896;
                    i0 = i0 ^ i1;
                case 13:
                    i1 = i3;
                    block = 24; continue;
                case 14:
                    i4 = i0 + 5;
                    i3 = ((byte[]) o2)[i3];
                    i5 = i3 << 28;
                    i1 = i1 ^ i5;
                    i5 = 0xfe03f80;
                    i1 = i1 ^ i5;
                    if (i3 >= 0) { block = 22; continue; }
                case 15:
                    i3 = i0 + 6;
                    i4 = ((byte[]) o2)[i4];
                    if (i4 >= 0) { block = 23; continue; }
                case 16:
                    i4 = i0 + 7;
                    i3 = ((byte[]) o2)[i3];
                    if (i3 >= 0) { block = 22; continue; }
                case 17:
                    i3 = i0 + 8;
                    i4 = ((byte[]) o2)[i4];
                    if (i4 >= 0) { block = 23; continue; }
                case 18:
                    i4 = i0 + 9;
                    i3 = ((byte[]) o2)[i3];
                    if (i3 >= 0) { block = 22; continue; }
                case 19:
                    i0 = i0 + 10;
                    i2 = ((byte[]) o2)[i4];
                    if (i2 >= 0) { block = 21; continue; }
                case 20:
                    l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).L();
                    i0 = (int) l0;
                    return i0;
                case 21:
                    i6 = i1;
                    i1 = i0;
                    i0 = i6;
                    block = 24; continue;
                case 22:
                    i0 = i1;
                    block = 10; continue;
                case 23:
                    i0 = i1;
                    block = 13; continue;
                case 24:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k = i1;
                    return i0;
            }
        }
    }

    /** K()J */
    public static long K(Object self) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i9 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).i;
                    if (i1 != i0) { block = 2; continue; }
                case 1:
                    block = 24; continue;
                case 2:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).g;
                    i3 = i0 + 1;
                    i4 = ((byte[]) o2)[i0];
                    if (i4 < 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k = i3;
                    l0 = (long) i4;
                    return l0;
                case 4:
                    i1 = i1 - i3;
                    i5 = 9;
                    if (i1 >= i5) { block = 6; continue; }
                case 5:
                    block = 24; continue;
                case 6:
                    i1 = i0 + 2;
                    i3 = ((byte[]) o2)[i3];
                    i3 = i3 << 7;
                    i3 = i3 ^ i4;
                    if (i3 >= 0) { block = 8; continue; }
                case 7:
                    i0 = i3 ^ -128;
                    l2 = (long) i0;
                    block = 27; continue;
                case 8:
                    i4 = i0 + 3;
                    i1 = ((byte[]) o2)[i1];
                    i1 = i1 << 14;
                    i1 = i1 ^ i3;
                    if (i1 < 0) { block = 10; continue; }
                case 9:
                    i0 = i1 ^ 16256;
                    l2 = (long) i0;
                    i1 = i4;
                    block = 27; continue;
                case 10:
                    i3 = i0 + 4;
                    i4 = ((byte[]) o2)[i4];
                    i4 = i4 << 21;
                    i1 = i1 ^ i4;
                    if (i1 >= 0) { block = 12; continue; }
                case 11:
                    i0 = -2080896;
                    i0 = i0 ^ i1;
                    l0 = (long) i0;
                    l10 = l0;
                    i1 = i3;
                    l2 = l10;
                    block = 27; continue;
                case 12:
                    l4 = (long) i1;
                    i1 = i0 + 5;
                    i3 = ((byte[]) o2)[i3];
                    l6 = (long) i3;
                    i3 = 28;
                    l6 = l6 << i3;
                    l3 = l4 ^ l6;
                    l5 = 0L;
                    i7 = Long.compare(l3, l5);
                    if (i7 < 0) { block = 15; continue; }
                case 13:
                    l5 = 266354560L;
                case 14:
                    l2 = l3 ^ l5;
                    block = 27; continue;
                case 15:
                    i7 = i0 + 6;
                    i1 = ((byte[]) o2)[i1];
                    l8 = (long) i1;
                    i1 = 35;
                    l8 = l8 << i1;
                    l3 = l3 ^ l8;
                    i1 = Long.compare(l3, l5);
                    if (i1 >= 0) { block = 18; continue; }
                case 16:
                    l0 = -34093383808L;
                case 17:
                    l2 = l3 ^ l0;
                    i1 = i7;
                    block = 27; continue;
                case 18:
                    i1 = i0 + 7;
                    i7 = ((byte[]) o2)[i7];
                    l7 = (long) i7;
                    i9 = 42;
                    l7 = l7 << i9;
                    l3 = l3 ^ l7;
                    i7 = Long.compare(l3, l5);
                    if (i7 < 0) { block = 20; continue; }
                case 19:
                    l5 = 4363953127296L;
                    block = 14; continue;
                case 20:
                    i7 = i0 + 8;
                    i1 = ((byte[]) o2)[i1];
                    l8 = (long) i1;
                    i1 = 49;
                    l8 = l8 << i1;
                    l3 = l3 ^ l8;
                    i1 = Long.compare(l3, l5);
                    if (i1 >= 0) { block = 22; continue; }
                case 21:
                    l0 = -558586000294016L;
                    block = 17; continue;
                case 22:
                    i1 = i0 + 9;
                    i7 = ((byte[]) o2)[i7];
                    l7 = (long) i7;
                    i9 = 56;
                    l7 = l7 << i9;
                    l3 = l3 ^ l7;
                    l7 = 71499008037633920L;
                    l3 = l3 ^ l7;
                    i7 = Long.compare(l3, l5);
                    if (i7 >= 0) { block = 26; continue; }
                case 23:
                    i0 = i0 + 10;
                    i1 = ((byte[]) o2)[i1];
                    l1 = (long) i1;
                    i1 = Long.compare(l1, l5);
                    if (i1 >= 0) { block = 25; continue; }
                case 24:
                    l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).L();
                    return l0;
                case 25:
                    i1 = i0;
                case 26:
                    l2 = l3;
                case 27:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k = i1;
                    return l2;
            }
        }
    }

    /** L()J */
    public static long L(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = 64;
                    if (i2 >= i3) { block = 5; continue; }
                case 2:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).F();
                    i4 = i3 & 127;
                    l4 = (long) i4;
                    l4 = l4 << i2;
                    l0 = l0 | l4;
                    i3 = i3 & 128;
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    return l0;
                case 4:
                    i2 = i2 + 7;
                    block = 1; continue;
                case 5:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.f();
                    throw (Throwable) o0;
            }
        }
    }

    /** M()V */
    public static void M(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).i;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).j;
                    i0 = i0 + i1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).i = i0;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).l;
                    i1 = i0 - i1;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).o;
                    if (i1 <= i2) { block = 2; continue; }
                case 1:
                    i1 = i1 - i2;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).j = i1;
                    i0 = i0 - i1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).i = i0;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).j = i0;
                case 3:
                    return;
            }
        }
    }

    /** N()V */
    public static void N(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).B();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).E(i0);
                    if (i0 != 0) { block = 0; continue; }
                case 2:
                    return;
            }
        }
    }

    /** O(I)V */
    public static void O(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).i;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k;
                    i0 = i0 - i1;
                    if (arg1 > i0) { block = 3; continue; }
                case 2:
                    i1 = i1 + arg1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k = i1;
                    return;
                case 3:
                    if (arg1 >= 0) { block = 5; continue; }
                case 4:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.g();
                    throw (Throwable) oA1;
                case 5:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) oA1;
            }
        }
    }

    /** P()V */
    public static void P(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).i;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k;
                    i0 = i0 - i1;
                    i1 = 10;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).Q();
                    block = 3; continue;
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).R();
                case 3:
                    return;
            }
        }
    }

    /** Q()V */
    public static void Q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = 10;
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).g;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k;
                    i3 = i2 + 1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k = i3;
                    i1 = ((byte[]) o1)[i2];
                    if (i1 < 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.f();
                    throw (Throwable) o0;
            }
        }
    }

    /** R()V */
    public static void R(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = 10;
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).F();
                    if (i1 < 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.f();
                    throw (Throwable) o0;
            }
        }
    }

    /** a(I)V */
    public static void a(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).m;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.b();
                    throw (Throwable) oA1;
            }
        }
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k;
        i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).l;
        i0 = i0 - i1;
        return i0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).i;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** k(I)V */
    public static void k(Object self, int arg1) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).o = arg1;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).M();
        return;
    }

    /** l(I)I */
    public static int l(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).d();
                    arg1 = arg1 + i0;
                    if (arg1 < 0) { block = 5; continue; }
                case 2:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).o;
                    if (arg1 > i0) { block = 4; continue; }
                case 3:
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).o = arg1;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).M();
                    return i0;
                case 4:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) oA1;
                case 5:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.h();
                    throw (Throwable) oA1;
                case 6:
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.g();
                    throw (Throwable) oA1;
            }
        }
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).K();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** n()Lcom/google/crypto/tink/shaded/protobuf/h; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).J();
                    if (i0 <= 0) { block = 7; continue; }
                case 1:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).i;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k;
                    i1 = i1 - i2;
                    if (i0 > i1) { block = 7; continue; }
                case 2:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).h;
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).n;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).g;
                    o1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.E(o1, i2, i0);
                    block = 6; continue;
                case 5:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).g;
                    o1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.g(o1, i2, i0);
                case 6:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k;
                    i2 = i2 + i0;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k = i2;
                    return o1;
                case 7:
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString.i;
                    return o0;
                case 9:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).G(i0);
                    o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString.C(o0);
                    return o0;
            }
        }
    }

    /** o()D */
    public static double o(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).I();
        l0 = Double.doubleToRawLongBits(api.java.lang.Double.longBitsToDouble(l0));
        return Double.longBitsToDouble(l0);
    }

    /** p()I */
    public static int p(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).J();
        return i0;
    }

    /** q()I */
    public static int q(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).H();
        return i0;
    }

    /** r()J */
    public static long r(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).I();
        return l0;
    }

    /** s()F */
    public static float s(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).H();
        i0 = Float.floatToRawIntBits(api.java.lang.Float.intBitsToFloat(i0));
        return Float.intBitsToFloat(i0);
    }

    /** t()I */
    public static int t(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).J();
        return i0;
    }

    /** u()J */
    public static long u(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).K();
        return l0;
    }

    /** v()I */
    public static int v(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).H();
        return i0;
    }

    /** w()J */
    public static long w(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).I();
        return l0;
    }

    /** x()I */
    public static int x(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).J();
        i0 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.b(i0);
        return i0;
    }

    /** y()J */
    public static long y(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).K();
        l0 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.c(l0);
        return l0;
    }

    /** z()Ljava/lang/String; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).J();
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).i;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k;
                    i1 = i1 - i2;
                    if (i0 > i1) { block = 3; continue; }
                case 2:
                    o1 = api.java.lang.String.$allocate();
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).g;
                    o4 = api.com.google.crypto.tink.shaded.protobuf.Internal.b;
                    ((api.java.lang.String) o1).$init(o3, i2, i0, o4);
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k;
                    i2 = i2 + i0;
                    ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream$b) self).k = i2;
                    return o1;
                case 3:
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = "";
                    return o0;
                case 5:
                    if (i0 >= 0) { block = 7; continue; }
                case 6:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.g();
                    throw (Throwable) o0;
                case 7:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) o0;
            }
        }
    }
}
