package lowered.com.google.crypto.tink.shaded.protobuf;

/** ArrayDecoders.java (com.google.crypto.tink.shaded.protobuf.e) */
public final class ArrayDecoders {

    /** A(I[BIILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int A(int arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = bridge.Runtime.cast(arg5, api.com.google.crypto.tink.shaded.protobuf.IntArrayList.class);
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg6);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.b(i0);
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) arg5).d(i0);
                case 1:
                    if (arg3 >= arg4) { block = 5; continue; }
                case 2:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg6);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (arg1 == i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, i0, arg6);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.b(i0);
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) arg5).d(i0);
                    block = 1; continue;
                case 5:
                    return arg3;
            }
        }
    }

    /** B(I[BIILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int B(int arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = bridge.Runtime.cast(arg5, api.com.google.crypto.tink.shaded.protobuf.LongArrayList.class);
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(arg2, arg3, arg6);
                    l0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).b;
                    l0 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.c(l0);
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) arg5).e(l0);
                case 1:
                    if (arg3 >= arg4) { block = 5; continue; }
                case 2:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg6);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (arg1 == i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(arg2, i0, arg6);
                    l0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).b;
                    l0 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.c(l0);
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) arg5).e(l0);
                    block = 1; continue;
                case 5:
                    return arg3;
            }
        }
    }

    /** C([BILcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int C(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg1, arg2, arg3);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg3).a;
                    if (i0 < 0) { block = 4; continue; }
                case 1:
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg1 = "";
                    ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg3).c = arg1;
                    return arg2;
                case 3:
                    o1 = api.java.lang.String.$allocate();
                    o2 = api.com.google.crypto.tink.shaded.protobuf.Internal.b;
                    ((api.java.lang.String) o1).$init(arg1, arg2, i0, o2);
                    ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg3).c = o1;
                    arg2 = arg2 + i0;
                    return arg2;
                case 4:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.g();
                    throw (Throwable) arg1;
            }
        }
    }

    /** D(I[BIILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int D(int arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, oA0 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg6);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (i0 < 0) { block = 14; continue; }
                case 1:
                    o1 = "";
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.java.util.List) arg5).add(o1);
                    block = 5; continue;
                case 3:
                    o2 = api.java.lang.String.$allocate();
                    o3 = api.com.google.crypto.tink.shaded.protobuf.Internal.b;
                    ((api.java.lang.String) o2).$init(arg2, arg3, i0, o3);
                    ((api.java.util.List) arg5).add(o2);
                case 4:
                    arg3 = arg3 + i0;
                case 5:
                    if (arg3 >= arg4) { block = 13; continue; }
                case 6:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg6);
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (arg1 == i2) { block = 8; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, i0, arg6);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (i0 < 0) { block = 12; continue; }
                case 9:
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    ((api.java.util.List) arg5).add(o1);
                    block = 5; continue;
                case 11:
                    o2 = api.java.lang.String.$allocate();
                    o3 = api.com.google.crypto.tink.shaded.protobuf.Internal.b;
                    ((api.java.lang.String) o2).$init(arg2, arg3, i0, o3);
                    ((api.java.util.List) arg5).add(o2);
                    block = 4; continue;
                case 12:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.g();
                    throw (Throwable) oA0;
                case 13:
                    return arg3;
                case 14:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.g();
                    throw (Throwable) oA0;
            }
        }
    }

    /** E(I[BIILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int E(int arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, oA0 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg6);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (i0 < 0) { block = 18; continue; }
                case 1:
                    o1 = "";
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.java.util.List) arg5).add(o1);
                    block = 6; continue;
                case 3:
                    i2 = arg3 + i0;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Utf8.n(arg2, arg3, i2);
                    if (i3 == 0) { block = 17; continue; }
                case 4:
                    o3 = api.java.lang.String.$allocate();
                    o4 = api.com.google.crypto.tink.shaded.protobuf.Internal.b;
                    ((api.java.lang.String) o3).$init(arg2, arg3, i0, o4);
                    ((api.java.util.List) arg5).add(o3);
                case 5:
                    arg3 = i2;
                case 6:
                    if (arg3 >= arg4) { block = 16; continue; }
                case 7:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg6);
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (arg1 == i2) { block = 9; continue; }
                case 8:
                    block = 16; continue;
                case 9:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, i0, arg6);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (i0 < 0) { block = 15; continue; }
                case 10:
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    ((api.java.util.List) arg5).add(o1);
                    block = 6; continue;
                case 12:
                    i2 = arg3 + i0;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Utf8.n(arg2, arg3, i2);
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o3 = api.java.lang.String.$allocate();
                    o4 = api.com.google.crypto.tink.shaded.protobuf.Internal.b;
                    ((api.java.lang.String) o3).$init(arg2, arg3, i0, o4);
                    ((api.java.util.List) arg5).add(o3);
                    block = 5; continue;
                case 14:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.d();
                    throw (Throwable) oA0;
                case 15:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.g();
                    throw (Throwable) oA0;
                case 16:
                    return arg3;
                case 17:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.d();
                    throw (Throwable) oA0;
                case 18:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.g();
                    throw (Throwable) oA0;
            }
        }
    }

    /** F([BILcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int F(Object arg1, int arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg1, arg2, arg3);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg3).a;
                    if (i0 < 0) { block = 4; continue; }
                case 1:
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg1 = "";
                    ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg3).c = arg1;
                    return arg2;
                case 3:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.Utf8.e(arg1, arg2, i0);
                    ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg3).c = arg1;
                    arg2 = arg2 + i0;
                    return arg2;
                case 4:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.g();
                    throw (Throwable) arg1;
            }
        }
    }

    /** G(I[BIILcom/google/crypto/tink/shaded/protobuf/p0;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int G(int arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, oA0 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i7 = 0, i8 = 0, iA1 = 0, iA5 = 0;
        long l0 = 0L, lA2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.a(arg1);
                    if (i0 == 0) { block = 27; continue; }
                case 1:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(arg1);
                    if (i0 == 0) { block = 26; continue; }
                case 2:
                    i1 = 1;
                    if (i0 == i1) { block = 25; continue; }
                case 3:
                    i1 = 2;
                    if (i0 == i1) { block = 17; continue; }
                case 4:
                    i1 = 3;
                    if (i0 == i1) { block = 8; continue; }
                case 5:
                    arg4 = 5;
                    if (i0 != arg4) { block = 7; continue; }
                case 6:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.h(arg2, arg3);
                    arg2 = api.java.lang.Integer.valueOf(iA1);
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite) arg5).n(arg1, arg2);
                    arg3 = arg3 + 4;
                    return arg3;
                case 7:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.c();
                    throw (Throwable) oA0;
                case 8:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.k();
                    i0 = arg1 & -8;
                    i7 = i0 | 4;
                    i0 = 0;
                    o0 = null;
                case 9:
                    if (arg3 >= arg4) { block = 13; continue; }
                case 10:
                    i2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg6);
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (arg3 != i7) { block = 12; continue; }
                case 11:
                    i0 = arg3;
                    arg3 = i2;
                    block = 13; continue;
                case 12:
                    i0 = arg3;
                    o1 = arg2;
                    i3 = arg4;
                    o4 = o6;
                    o5 = arg6;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.G(i0, o1, i2, i3, o4, o5);
                    i8 = i0;
                    i0 = arg3;
                    arg3 = i8;
                    block = 9; continue;
                case 13:
                    if (arg3 > arg4) { block = 16; continue; }
                case 14:
                    if (i0 != i7) { block = 16; continue; }
                case 15:
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite) arg5).n(arg1, o6);
                    return arg3;
                case 16:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.h();
                    throw (Throwable) oA0;
                case 17:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg6);
                    arg4 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (arg4 < 0) { block = 24; continue; }
                case 18:
                    iA5 = java.lang.reflect.Array.getLength(arg2);
                    iA5 = iA5 - arg3;
                    if (arg4 > iA5) { block = 23; continue; }
                case 19:
                    if (arg4 != 0) { block = 21; continue; }
                case 20:
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ByteString.i;
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite) arg5).n(arg1, arg2);
                    block = 22; continue;
                case 21:
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ByteString.g(arg2, arg3, arg4);
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite) arg5).n(arg1, arg2);
                case 22:
                    arg3 = arg3 + arg4;
                    return arg3;
                case 23:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) oA0;
                case 24:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.g();
                    throw (Throwable) oA0;
                case 25:
                    l0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.j(arg2, arg3);
                    arg2 = api.java.lang.Long.valueOf(l0);
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite) arg5).n(arg1, arg2);
                    arg3 = arg3 + 8;
                    return arg3;
                case 26:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(arg2, arg3, arg6);
                    lA2 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).b;
                    oA2 = api.java.lang.Long.valueOf(lA2);
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite) arg5).n(arg1, oA2);
                    return iA1;
                case 27:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.c();
                    throw (Throwable) oA0;
            }
        }
    }

    /** H(I[BILcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int H(int arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 & 127;
                    i0 = arg3 + 1;
                    i1 = ((byte[]) arg2)[arg3];
                    if (i1 < 0) { block = 2; continue; }
                case 1:
                    iA1 = i1 << 7;
                    arg1 = arg1 | iA1;
                    ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).a = arg1;
                    return i0;
                case 2:
                    i1 = i1 & 127;
                    i1 = i1 << 7;
                    arg1 = arg1 | i1;
                    i1 = arg3 + 2;
                    i0 = ((byte[]) arg2)[i0];
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    iA1 = i0 << 14;
                    arg1 = arg1 | iA1;
                    ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).a = arg1;
                    return i1;
                case 4:
                    i0 = i0 & 127;
                    i0 = i0 << 14;
                    arg1 = arg1 | i0;
                    i0 = arg3 + 3;
                    i1 = ((byte[]) arg2)[i1];
                    if (i1 < 0) { block = 6; continue; }
                case 5:
                    iA1 = i1 << 21;
                    arg1 = arg1 | iA1;
                    ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).a = arg1;
                    return i0;
                case 6:
                    i1 = i1 & 127;
                    i1 = i1 << 21;
                    arg1 = arg1 | i1;
                    arg3 = arg3 + 4;
                    i0 = ((byte[]) arg2)[i0];
                    if (i0 < 0) { block = 8; continue; }
                case 7:
                    iA1 = i0 << 28;
                    arg1 = arg1 | iA1;
                    ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).a = arg1;
                    return arg3;
                case 8:
                    i0 = i0 & 127;
                    i0 = i0 << 28;
                    arg1 = arg1 | i0;
                case 9:
                    i0 = arg3 + 1;
                    arg3 = ((byte[]) arg2)[arg3];
                    if (arg3 >= 0) { block = 11; continue; }
                case 10:
                    arg3 = i0;
                    block = 9; continue;
                case 11:
                    ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).a = arg1;
                    return i0;
            }
        }
    }

    /** I([BILcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int I(Object arg1, int arg2, Object arg3) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 + 1;
                    arg2 = ((byte[]) arg1)[arg2];
                    if (arg2 < 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg3).a = arg2;
                    return i0;
                case 2:
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.H(arg2, arg1, i0, arg3);
                    return iA0;
            }
        }
    }

    /** J(I[BIILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int J(int arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = bridge.Runtime.cast(arg5, api.com.google.crypto.tink.shaded.protobuf.IntArrayList.class);
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg6);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) arg5).d(i0);
                case 1:
                    if (arg3 >= arg4) { block = 5; continue; }
                case 2:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg6);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (arg1 == i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, i0, arg6);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) arg5).d(i0);
                    block = 1; continue;
                case 5:
                    return arg3;
            }
        }
    }

    /** K(J[BILcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int K(long arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0;
        long l0 = 0L, l1 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 127L;
                    arg1 = arg1 & l0;
                    i0 = arg3 + 1;
                    arg3 = ((byte[]) arg2)[arg3];
                    i1 = arg3 & 127;
                    l1 = (long) i1;
                    i3 = 7;
                    l1 = l1 << i3;
                    arg1 = arg1 | l1;
                    i1 = i3;
                case 1:
                    if (arg3 >= 0) { block = 3; continue; }
                case 2:
                    arg3 = i0 + 1;
                    i0 = ((byte[]) arg2)[i0];
                    i1 = i1 + i3;
                    i2 = i0 & 127;
                    l4 = (long) i2;
                    l4 = l4 << i1;
                    arg1 = arg1 | l4;
                    i6 = i0;
                    i0 = arg3;
                    arg3 = i6;
                    block = 1; continue;
                case 3:
                    ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).b = arg1;
                    return i0;
            }
        }
    }

    /** L([BILcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int L(Object arg1, int arg2, Object arg3) throws Throwable {
        int i0 = 0, iA0 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 + 1;
                    arg2 = ((byte[]) arg1)[arg2];
                    l1 = (long) arg2;
                    l3 = 0L;
                    arg2 = Long.compare(l1, l3);
                    if (arg2 < 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg3).b = l1;
                    return i0;
                case 2:
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.K(l1, arg1, i0, arg3);
                    return iA0;
            }
        }
    }

    /** M(I[BIILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int M(int arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = bridge.Runtime.cast(arg5, api.com.google.crypto.tink.shaded.protobuf.LongArrayList.class);
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(arg2, arg3, arg6);
                    l0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) arg5).e(l0);
                case 1:
                    if (arg3 >= arg4) { block = 5; continue; }
                case 2:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg6);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (arg1 == i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(arg2, i0, arg6);
                    l0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) arg5).e(l0);
                    block = 1; continue;
                case 5:
                    return arg3;
            }
        }
    }

    /** N(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/h0;[BIIILcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int N(Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        o0 = arg2;
        o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.MessageSchema.class);
        o1 = arg1;
        o2 = arg3;
        i3 = arg4;
        i4 = arg5;
        i5 = arg6;
        o6 = arg7;
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSchema) o0).g0(o1, o2, i3, i4, i5, o6);
        ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg7).c = arg1;
        return iA1;
    }

    /** O(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/h0;[BIILcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int O(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg4 + 1;
                    arg4 = ((byte[]) arg3)[arg4];
                    if (arg4 >= 0) { block = 2; continue; }
                case 1:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.H(arg4, arg3, i0, arg6);
                    arg4 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                case 2:
                    i3 = i0;
                    if (arg4 < 0) { block = 5; continue; }
                case 3:
                    arg5 = arg5 - i3;
                    if (arg4 > arg5) { block = 5; continue; }
                case 4:
                    arg4 = arg4 + i3;
                    o0 = arg2;
                    o1 = arg1;
                    o2 = arg3;
                    i4 = arg4;
                    o5 = arg6;
                    ((api.com.google.crypto.tink.shaded.protobuf.Schema) o0).d(o1, o2, i3, i4, o5);
                    ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).c = arg1;
                    return arg4;
                case 5:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) arg1;
            }
        }
    }

    /** P(I[BIILcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int P(int arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.a(arg1);
                    if (i0 == 0) { block = 20; continue; }
                case 1:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(arg1);
                    if (i0 == 0) { block = 19; continue; }
                case 2:
                    i1 = 1;
                    if (i0 == i1) { block = 18; continue; }
                case 3:
                    i1 = 2;
                    if (i0 == i1) { block = 17; continue; }
                case 4:
                    i1 = 3;
                    if (i0 == i1) { block = 8; continue; }
                case 5:
                    arg1 = 5;
                    if (i0 != arg1) { block = 7; continue; }
                case 6:
                    arg3 = arg3 + 4;
                    return arg3;
                case 7:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.c();
                    throw (Throwable) oA0;
                case 8:
                    arg1 = arg1 & -8;
                    arg1 = arg1 | 4;
                    i0 = 0;
                    o0 = null;
                case 9:
                    if (arg3 >= arg4) { block = 13; continue; }
                case 10:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg5);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg5).a;
                    if (i0 != arg1) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.P(i0, arg2, arg3, arg4, arg5);
                    block = 9; continue;
                case 13:
                    if (arg3 > arg4) { block = 16; continue; }
                case 14:
                    if (i0 != arg1) { block = 16; continue; }
                case 15:
                    return arg3;
                case 16:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.h();
                    throw (Throwable) oA0;
                case 17:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg5);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg5).a;
                    arg1 = arg1 + iA1;
                    return arg1;
                case 18:
                    arg3 = arg3 + 8;
                    return arg3;
                case 19:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(arg2, arg3, arg5);
                    return arg1;
                case 20:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.c();
                    throw (Throwable) oA0;
            }
        }
    }

    /** a(I[BIILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int a(int arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0;
        long l0 = 0L, l2 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = bridge.Runtime.cast(arg5, api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList.class);
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(arg2, arg3, arg6);
                    l0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).b;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    i1 = 0;
                    o1 = null;
                    i4 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = i4;
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) arg5).e(i0);
                case 4:
                    if (arg3 >= arg4) { block = 11; continue; }
                case 5:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg6);
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (arg1 == i5) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(arg2, i0, arg6);
                    l5 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).b;
                    i0 = Long.compare(l5, l2);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    i0 = i4;
                    block = 10; continue;
                case 9:
                    i0 = i1;
                case 10:
                    ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) arg5).e(i0);
                    block = 4; continue;
                case 11:
                    return arg3;
            }
        }
    }

    /** b([BILcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int b(Object arg1, int arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg1, arg2, arg3);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg3).a;
                    if (i0 < 0) { block = 6; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i1 = i1 - arg2;
                    if (i0 > i1) { block = 5; continue; }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.i;
                    ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg3).c = arg1;
                    return arg2;
                case 4:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.g(arg1, arg2, i0);
                    ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg3).c = arg1;
                    arg2 = arg2 + i0;
                    return arg2;
                case 5:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) arg1;
                case 6:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.g();
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(I[BIILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int c(int arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg6);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (i0 < 0) { block = 18; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    i1 = i1 - arg3;
                    if (i0 > i1) { block = 17; continue; }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString.i;
                    ((api.java.util.List) arg5).add(o0);
                    block = 6; continue;
                case 4:
                    o1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.g(arg2, arg3, i0);
                    ((api.java.util.List) arg5).add(o1);
                case 5:
                    arg3 = arg3 + i0;
                case 6:
                    if (arg3 >= arg4) { block = 16; continue; }
                case 7:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg6);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (arg1 == i1) { block = 9; continue; }
                case 8:
                    block = 16; continue;
                case 9:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, i0, arg6);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (i0 < 0) { block = 15; continue; }
                case 10:
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    i1 = i1 - arg3;
                    if (i0 > i1) { block = 14; continue; }
                case 11:
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString.i;
                    ((api.java.util.List) arg5).add(o0);
                    block = 6; continue;
                case 13:
                    o1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.g(arg2, arg3, i0);
                    ((api.java.util.List) arg5).add(o1);
                    block = 5; continue;
                case 14:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) oA0;
                case 15:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.g();
                    throw (Throwable) oA0;
                case 16:
                    return arg3;
                case 17:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) oA0;
                case 18:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.g();
                    throw (Throwable) oA0;
            }
        }
    }

    /** d([BI)D */
    public static double d(Object arg1, int arg2) throws Throwable {
        long lA0 = 0L;
        lA0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.j(arg1, arg2);
        lA0 = Double.doubleToRawLongBits(api.java.lang.Double.longBitsToDouble(lA0));
        return Double.longBitsToDouble(lA0);
    }

    /** e(I[BIILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int e(int arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        int i0 = 0, i1 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = bridge.Runtime.cast(arg5, api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList.class);
                    l0 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.d(arg2, arg3));
                    ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) arg5).d(Double.longBitsToDouble(l0));
                    arg3 = arg3 + 8;
                case 1:
                    if (arg3 >= arg4) { block = 5; continue; }
                case 2:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg6);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (arg1 == i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    l1 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.d(arg2, i0));
                    ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) arg5).d(Double.longBitsToDouble(l1));
                    arg3 = i0 + 8;
                    block = 1; continue;
                case 5:
                    return arg3;
            }
        }
    }

    /** f(I[BIILcom/google/crypto/tink/shaded/protobuf/y$c;Lcom/google/crypto/tink/shaded/protobuf/y$e;Lcom/google/crypto/tink/shaded/protobuf/o0;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int f(int arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA0 = null, oA2 = null, oA3 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA4 = 0;
        long lA0 = 0L, lA3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$c) arg5).extensions;
                    i2 = arg1 >>> 3;
                    oA0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) oA0).isRepeated();
                    if (arg1 == 0) { block = 14; continue; }
                case 1:
                    oA0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) oA0).isPacked();
                    if (arg1 == 0) { block = 14; continue; }
                case 2:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$a.a;
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).a();
                    arg4 = ((api.java.lang.Enum) oA3).ordinal();
                    arg1 = ((int[]) oA0)[arg4];
                    switch (arg1) {
                        case 1: block = 13; continue;
                        case 2: block = 12; continue;
                        case 3: block = 11; continue;
                        case 4: block = 11; continue;
                        case 5: block = 10; continue;
                        case 6: block = 10; continue;
                        case 7: block = 9; continue;
                        case 8: block = 9; continue;
                        case 9: block = 8; continue;
                        case 10: block = 8; continue;
                        case 11: block = 7; continue;
                        case 12: block = 6; continue;
                        case 13: block = 5; continue;
                        case 14: block = 4; continue;
                    }
                case 3:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    oA2 = "Type cannot be packed: ";
                    ((api.java.lang.StringBuilder) arg2).append(oA2);
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) oA2).a();
                    ((api.java.lang.StringBuilder) arg2).append$2(oA2);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) oA0).$init(arg2);
                    throw (Throwable) oA0;
                case 4:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.IntArrayList.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) oA0).$init();
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.y(arg2, arg3, oA0, arg8);
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) oA2).e();
                    i5 = 0;
                    o5 = null;
                    o1 = arg5;
                    o3 = oA0;
                    o6 = arg7;
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.z(o1, i2, o3, o4, o5, o6);
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).x(oA2, oA0);
                    block = 53; continue;
                case 5:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.LongArrayList.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) oA0).$init();
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.x(arg2, arg3, oA0, arg8);
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).x(oA2, oA0);
                    block = 53; continue;
                case 6:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.IntArrayList.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) oA0).$init();
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.w(arg2, arg3, oA0, arg8);
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).x(oA2, oA0);
                    block = 53; continue;
                case 7:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) oA0).$init();
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.r(arg2, arg3, oA0, arg8);
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).x(oA2, oA0);
                    block = 53; continue;
                case 8:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.IntArrayList.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) oA0).$init();
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.t(arg2, arg3, oA0, arg8);
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).x(oA2, oA0);
                    block = 53; continue;
                case 9:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.LongArrayList.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) oA0).$init();
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.u(arg2, arg3, oA0, arg8);
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).x(oA2, oA0);
                    block = 53; continue;
                case 10:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.IntArrayList.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) oA0).$init();
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.y(arg2, arg3, oA0, arg8);
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).x(oA2, oA0);
                    block = 53; continue;
                case 11:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.LongArrayList.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) oA0).$init();
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.z(arg2, arg3, oA0, arg8);
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).x(oA2, oA0);
                    block = 53; continue;
                case 12:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.FloatArrayList.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) oA0).$init();
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.v(arg2, arg3, oA0, arg8);
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).x(oA2, oA0);
                    block = 53; continue;
                case 13:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) oA0).$init();
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.s(arg2, arg3, oA0, arg8);
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).x(oA2, oA0);
                    block = 53; continue;
                case 14:
                    oA0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).a();
                    o1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.ENUM;
                    i3 = 0;
                    o3 = null;
                    if (oA0 != o1) { block = 18; continue; }
                case 15:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg8);
                    oA0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    oA0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) oA0).e();
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg8).a;
                    oA0 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$d) oA0).a(iA1);
                    if (oA0 != null) { block = 17; continue; }
                case 16:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg8).a;
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.L(arg5, i2, arg1, o3, arg7);
                    return arg3;
                case 17:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg8).a;
                    o3 = api.java.lang.Integer.valueOf(arg1);
                    block = 49; continue;
                case 18:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$a.a;
                    arg5 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).a();
                    iA4 = ((api.java.lang.Enum) arg5).ordinal();
                    arg1 = ((int[]) oA0)[iA4];
                    switch (arg1) {
                        case 1: block = 48; continue;
                        case 2: block = 47; continue;
                        case 3: block = 46; continue;
                        case 4: block = 46; continue;
                        case 5: block = 45; continue;
                        case 6: block = 45; continue;
                        case 7: block = 43; continue;
                        case 8: block = 43; continue;
                        case 9: block = 41; continue;
                        case 10: block = 41; continue;
                        case 11: block = 37; continue;
                        case 12: block = 36; continue;
                        case 13: block = 35; continue;
                        case 14: block = 34; continue;
                        case 15: block = 33; continue;
                        case 16: block = 32; continue;
                        case 17: block = 26; continue;
                        case 18: block = 20; continue;
                    }
                case 19:
                    block = 49; continue;
                case 20:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
                    arg5 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b();
                    arg5 = ((api.java.lang.Object) arg5).$getClass();
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) oA0).c(arg5);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).d();
                    if (arg1 == 0) { block = 22; continue; }
                case 21:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.p(o2, arg2, arg3, arg4, arg8);
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg8).c;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).a(arg2, oA2);
                    block = 25; continue;
                case 22:
                    oA0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    oA0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).i(oA0);
                    if (oA0 != null) { block = 24; continue; }
                case 23:
                    oA0 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) o2).i();
                    arg5 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).x(arg5, oA0);
                case 24:
                    o1 = oA0;
                    o3 = arg2;
                    i4 = arg3;
                    i5 = arg4;
                    o6 = arg8;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.O(o1, o2, o3, i4, i5, o6);
                case 25:
                    return arg1;
                case 26:
                    arg1 = i2 << 3;
                    i6 = arg1 | 4;
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
                    arg5 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b();
                    arg5 = ((api.java.lang.Object) arg5).$getClass();
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) oA0).c(arg5);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).d();
                    if (arg1 == 0) { block = 28; continue; }
                case 27:
                    o1 = o2;
                    o2 = arg2;
                    i3 = arg3;
                    i4 = arg4;
                    i5 = i6;
                    o6 = arg8;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.n(o1, o2, i3, i4, i5, o6);
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    oA2 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg8).c;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).a(arg2, oA2);
                    block = 31; continue;
                case 28:
                    oA0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    oA0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).i(oA0);
                    if (oA0 != null) { block = 30; continue; }
                case 29:
                    oA0 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) o2).i();
                    arg5 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).x(arg5, oA0);
                case 30:
                    o1 = oA0;
                    o3 = arg2;
                    i4 = arg3;
                    i5 = arg4;
                    o7 = arg8;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.N(o1, o2, o3, i4, i5, i6, o7);
                case 31:
                    return arg1;
                case 32:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.C(arg2, arg3, arg8);
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg8).c;
                    block = 49; continue;
                case 33:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.b(arg2, arg3, arg8);
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg8).c;
                    block = 49; continue;
                case 34:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Shouldn\'t reach here.";
                    ((api.java.lang.IllegalStateException) oA0).$init(arg2);
                    throw (Throwable) oA0;
                case 35:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(arg2, arg3, arg8);
                    lA0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg8).b;
                    lA0 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.c(lA0);
                    o3 = api.java.lang.Long.valueOf(lA0);
                    block = 49; continue;
                case 36:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg8);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg8).a;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.b(arg1);
                    o3 = api.java.lang.Integer.valueOf(arg1);
                    block = 49; continue;
                case 37:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(arg2, arg3, arg8);
                    lA0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg8).b;
                    lA3 = 0L;
                    arg1 = Long.compare(lA0, lA3);
                    if (arg1 == 0) { block = 39; continue; }
                case 38:
                    arg1 = 1;
                    block = 40; continue;
                case 39:
                    arg1 = 0;
                    oA0 = null;
                case 40:
                    o3 = api.java.lang.Boolean.valueOf(arg1);
                    block = 49; continue;
                case 41:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.h(arg2, arg3);
                    o3 = api.java.lang.Integer.valueOf(arg1);
                case 42:
                    arg3 = arg3 + 4;
                    block = 49; continue;
                case 43:
                    lA0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.j(arg2, arg3);
                    o3 = api.java.lang.Long.valueOf(lA0);
                case 44:
                    arg3 = arg3 + 8;
                    block = 49; continue;
                case 45:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg8);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg8).a;
                    o3 = api.java.lang.Integer.valueOf(arg1);
                    block = 49; continue;
                case 46:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(arg2, arg3, arg8);
                    lA0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg8).b;
                    o3 = api.java.lang.Long.valueOf(lA0);
                    block = 49; continue;
                case 47:
                    arg1 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.l(arg2, arg3));
                    o3 = api.java.lang.Float.valueOf(Float.intBitsToFloat(arg1));
                    block = 42; continue;
                case 48:
                    lA0 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.d(arg2, arg3));
                    o3 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA0));
                    block = 44; continue;
                case 49:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).d();
                    if (arg1 == 0) { block = 51; continue; }
                case 50:
                    oA0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).a(oA0, o3);
                    block = 52; continue;
                case 51:
                    oA0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg6).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).x(oA0, o3);
                case 52:
                    iA1 = arg3;
                case 53:
                    return iA1;
            }
        }
    }

    /** g(I[BIILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/S;Lcom/google/crypto/tink/shaded/protobuf/o0;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int g(int arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o1 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 >>> 3;
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg8).d;
                    o5 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite) o1).a(arg6, i0);
                    if (o5 != null) { block = 2; continue; }
                case 1:
                    o4 = api.com.google.crypto.tink.shaded.protobuf.MessageSchema.w(arg5);
                    i0 = arg1;
                    o1 = arg2;
                    i2 = arg3;
                    i3 = arg4;
                    o5 = arg8;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.G(i0, o1, i2, i3, o4, o5);
                    return i0;
                case 2:
                    o4 = arg5;
                    o4 = bridge.Runtime.cast(o4, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$c.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$c) o4).V();
                    i0 = arg1;
                    o1 = arg2;
                    i2 = arg3;
                    i3 = arg4;
                    o6 = arg7;
                    o7 = arg8;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.f(i0, o1, i2, i3, o4, o5, o6, o7);
                    return i0;
            }
        }
    }

    /** h([BI)I */
    public static int h(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        i0 = ((byte[]) arg1)[arg2];
        i0 = i0 & 255;
        i1 = arg2 + 1;
        i1 = ((byte[]) arg1)[i1];
        i1 = i1 & 255;
        i1 = i1 << 8;
        i0 = i0 | i1;
        i1 = arg2 + 2;
        i1 = ((byte[]) arg1)[i1];
        i1 = i1 & 255;
        i1 = i1 << 16;
        i0 = i0 | i1;
        arg2 = arg2 + 3;
        iA0 = ((byte[]) arg1)[arg2];
        iA0 = iA0 & 255;
        iA0 = iA0 << 24;
        iA0 = iA0 | i0;
        return iA0;
    }

    /** i(I[BIILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int i(int arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = bridge.Runtime.cast(arg5, api.com.google.crypto.tink.shaded.protobuf.IntArrayList.class);
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.h(arg2, arg3);
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) arg5).d(i0);
                    arg3 = arg3 + 4;
                case 1:
                    if (arg3 >= arg4) { block = 5; continue; }
                case 2:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg6);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (arg1 == i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.h(arg2, i0);
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) arg5).d(arg3);
                    arg3 = i0 + 4;
                    block = 1; continue;
                case 5:
                    return arg3;
            }
        }
    }

    /** j([BI)J */
    public static long j(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i2 = 0, i4 = 0, i6 = 0, iA0 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, lA0 = 0L;
        i0 = ((byte[]) arg1)[arg2];
        l0 = (long) i0;
        l2 = 255L;
        l0 = l0 & l2;
        i4 = arg2 + 1;
        i4 = ((byte[]) arg1)[i4];
        l4 = (long) i4;
        l4 = l4 & l2;
        i6 = 8;
        l4 = l4 << i6;
        l0 = l0 | l4;
        i4 = arg2 + 2;
        i4 = ((byte[]) arg1)[i4];
        l4 = (long) i4;
        l4 = l4 & l2;
        i6 = 16;
        l4 = l4 << i6;
        l0 = l0 | l4;
        i4 = arg2 + 3;
        i4 = ((byte[]) arg1)[i4];
        l4 = (long) i4;
        l4 = l4 & l2;
        i6 = 24;
        l4 = l4 << i6;
        l0 = l0 | l4;
        i4 = arg2 + 4;
        i4 = ((byte[]) arg1)[i4];
        l4 = (long) i4;
        l4 = l4 & l2;
        i6 = 32;
        l4 = l4 << i6;
        l0 = l0 | l4;
        i4 = arg2 + 5;
        i4 = ((byte[]) arg1)[i4];
        l4 = (long) i4;
        l4 = l4 & l2;
        i6 = 40;
        l4 = l4 << i6;
        l0 = l0 | l4;
        i4 = arg2 + 6;
        i4 = ((byte[]) arg1)[i4];
        l4 = (long) i4;
        l4 = l4 & l2;
        i6 = 48;
        l4 = l4 << i6;
        l0 = l0 | l4;
        arg2 = arg2 + 7;
        iA0 = ((byte[]) arg1)[arg2];
        lA0 = (long) iA0;
        lA0 = lA0 & l2;
        i2 = 56;
        lA0 = lA0 << i2;
        lA0 = lA0 | l0;
        return lA0;
    }

    /** k(I[BIILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int k(int arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        int i0 = 0, i1 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = bridge.Runtime.cast(arg5, api.com.google.crypto.tink.shaded.protobuf.LongArrayList.class);
                    l0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.j(arg2, arg3);
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) arg5).e(l0);
                    arg3 = arg3 + 8;
                case 1:
                    if (arg3 >= arg4) { block = 5; continue; }
                case 2:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg6);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (arg1 == i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    l1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.j(arg2, i0);
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) arg5).e(l1);
                    arg3 = i0 + 8;
                    block = 1; continue;
                case 5:
                    return arg3;
            }
        }
    }

    /** l([BI)F */
    public static float l(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.h(arg1, arg2);
        iA0 = Float.floatToRawIntBits(api.java.lang.Float.intBitsToFloat(iA0));
        return Float.intBitsToFloat(iA0);
    }

    /** m(I[BIILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int m(int arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = bridge.Runtime.cast(arg5, api.com.google.crypto.tink.shaded.protobuf.FloatArrayList.class);
                    i0 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.l(arg2, arg3));
                    ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) arg5).d(Float.intBitsToFloat(i0));
                    arg3 = arg3 + 4;
                case 1:
                    if (arg3 >= arg4) { block = 5; continue; }
                case 2:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg6);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).a;
                    if (arg1 == i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg3 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.l(arg2, i0));
                    ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) arg5).d(Float.intBitsToFloat(arg3));
                    arg3 = i0 + 4;
                    block = 1; continue;
                case 5:
                    return arg3;
            }
        }
    }

    /** n(Lcom/google/crypto/tink/shaded/protobuf/h0;[BIIILcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int n(Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        o7 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg1).i();
        o0 = o7;
        o1 = arg1;
        o2 = arg2;
        i3 = arg3;
        i4 = arg4;
        i5 = arg5;
        o6 = arg6;
        iA1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.N(o0, o1, o2, i3, i4, i5, o6);
        ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg1).b(o7);
        ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg6).c = o7;
        return iA1;
    }

    /** o(Lcom/google/crypto/tink/shaded/protobuf/h0;I[BIILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int o(Object arg1, int arg2, Object arg3, int arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        Object o1 = null, o2 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 & -8;
                    i0 = i0 | 4;
                    o1 = arg1;
                    o2 = arg3;
                    i3 = arg4;
                    i4 = arg5;
                    i5 = i0;
                    o6 = arg7;
                    arg4 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.n(o1, o2, i3, i4, i5, o6);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg7).c;
                    ((api.java.util.List) arg6).add(o1);
                case 1:
                    if (arg4 >= arg5) { block = 5; continue; }
                case 2:
                    i3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg3, arg4, arg7);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg7).a;
                    if (arg2 == i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = arg1;
                    o2 = arg3;
                    i4 = arg5;
                    i5 = i0;
                    o6 = arg7;
                    arg4 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.n(o1, o2, i3, i4, i5, o6);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg7).c;
                    ((api.java.util.List) arg6).add(o1);
                    block = 1; continue;
                case 5:
                    return arg4;
            }
        }
    }

    /** p(Lcom/google/crypto/tink/shaded/protobuf/h0;[BIILcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int p(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0, iA1 = 0;
        o6 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg1).i();
        o0 = o6;
        o1 = arg1;
        o2 = arg2;
        i3 = arg3;
        i4 = arg4;
        o5 = arg5;
        iA1 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.O(o0, o1, o2, i3, i4, o5);
        ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg1).b(o6);
        ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg5).c = o6;
        return iA1;
    }

    /** q(Lcom/google/crypto/tink/shaded/protobuf/h0;I[BIILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int q(Object arg1, int arg2, Object arg3, int arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.p(arg1, arg3, arg4, arg5, arg7);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg7).c;
                    ((api.java.util.List) arg6).add(o0);
                case 1:
                    if (arg4 >= arg5) { block = 5; continue; }
                case 2:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg3, arg4, arg7);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg7).a;
                    if (arg2 == i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg4 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.p(arg1, arg3, i0, arg5, arg7);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg7).c;
                    ((api.java.util.List) arg6).add(o0);
                    block = 1; continue;
                case 5:
                    return arg4;
            }
        }
    }

    /** r([BILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int r(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = bridge.Runtime.cast(arg3, api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList.class);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg1, arg2, arg4);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).a;
                    i0 = i0 + arg2;
                case 1:
                    if (arg2 >= i0) { block = 6; continue; }
                case 2:
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(arg1, arg2, arg4);
                    l1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).b;
                    l3 = 0L;
                    i1 = Long.compare(l1, l3);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    ((api.com.google.crypto.tink.shaded.protobuf.BooleanArrayList) arg3).e(i1);
                    block = 1; continue;
                case 6:
                    if (arg2 != i0) { block = 8; continue; }
                case 7:
                    return arg2;
                case 8:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) arg1;
            }
        }
    }

    /** s([BILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int s(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int iA3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = bridge.Runtime.cast(arg3, api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList.class);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg1, arg2, arg4);
                    iA3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).a;
                    iA3 = iA3 + arg2;
                case 1:
                    if (arg2 >= iA3) { block = 3; continue; }
                case 2:
                    l0 = Double.doubleToRawLongBits(api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.d(arg1, arg2));
                    ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) arg3).d(Double.longBitsToDouble(l0));
                    arg2 = arg2 + 8;
                    block = 1; continue;
                case 3:
                    if (arg2 != iA3) { block = 5; continue; }
                case 4:
                    return arg2;
                case 5:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) arg1;
            }
        }
    }

    /** t([BILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int t(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = bridge.Runtime.cast(arg3, api.com.google.crypto.tink.shaded.protobuf.IntArrayList.class);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg1, arg2, arg4);
                    iA3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).a;
                    iA3 = iA3 + arg2;
                case 1:
                    if (arg2 >= iA3) { block = 3; continue; }
                case 2:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.h(arg1, arg2);
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) arg3).d(i0);
                    arg2 = arg2 + 4;
                    block = 1; continue;
                case 3:
                    if (arg2 != iA3) { block = 5; continue; }
                case 4:
                    return arg2;
                case 5:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) arg1;
            }
        }
    }

    /** u([BILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int u(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int iA3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = bridge.Runtime.cast(arg3, api.com.google.crypto.tink.shaded.protobuf.LongArrayList.class);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg1, arg2, arg4);
                    iA3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).a;
                    iA3 = iA3 + arg2;
                case 1:
                    if (arg2 >= iA3) { block = 3; continue; }
                case 2:
                    l0 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.j(arg1, arg2);
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) arg3).e(l0);
                    arg2 = arg2 + 8;
                    block = 1; continue;
                case 3:
                    if (arg2 != iA3) { block = 5; continue; }
                case 4:
                    return arg2;
                case 5:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) arg1;
            }
        }
    }

    /** v([BILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int v(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = bridge.Runtime.cast(arg3, api.com.google.crypto.tink.shaded.protobuf.FloatArrayList.class);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg1, arg2, arg4);
                    iA3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).a;
                    iA3 = iA3 + arg2;
                case 1:
                    if (arg2 >= iA3) { block = 3; continue; }
                case 2:
                    i0 = Float.floatToRawIntBits(api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.l(arg1, arg2));
                    ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) arg3).d(Float.intBitsToFloat(i0));
                    arg2 = arg2 + 4;
                    block = 1; continue;
                case 3:
                    if (arg2 != iA3) { block = 5; continue; }
                case 4:
                    return arg2;
                case 5:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) arg1;
            }
        }
    }

    /** w([BILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int w(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = bridge.Runtime.cast(arg3, api.com.google.crypto.tink.shaded.protobuf.IntArrayList.class);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg1, arg2, arg4);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).a;
                    i0 = i0 + arg2;
                case 1:
                    if (arg2 >= i0) { block = 3; continue; }
                case 2:
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg1, arg2, arg4);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).a;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.b(i1);
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) arg3).d(i1);
                    block = 1; continue;
                case 3:
                    if (arg2 != i0) { block = 5; continue; }
                case 4:
                    return arg2;
                case 5:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) arg1;
            }
        }
    }

    /** x([BILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int x(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = bridge.Runtime.cast(arg3, api.com.google.crypto.tink.shaded.protobuf.LongArrayList.class);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg1, arg2, arg4);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).a;
                    i0 = i0 + arg2;
                case 1:
                    if (arg2 >= i0) { block = 3; continue; }
                case 2:
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(arg1, arg2, arg4);
                    l1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).b;
                    l1 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStream.c(l1);
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) arg3).e(l1);
                    block = 1; continue;
                case 3:
                    if (arg2 != i0) { block = 5; continue; }
                case 4:
                    return arg2;
                case 5:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) arg1;
            }
        }
    }

    /** y([BILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int y(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = bridge.Runtime.cast(arg3, api.com.google.crypto.tink.shaded.protobuf.IntArrayList.class);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg1, arg2, arg4);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).a;
                    i0 = i0 + arg2;
                case 1:
                    if (arg2 >= i0) { block = 3; continue; }
                case 2:
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg1, arg2, arg4);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).a;
                    ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) arg3).d(i1);
                    block = 1; continue;
                case 3:
                    if (arg2 != i0) { block = 5; continue; }
                case 4:
                    return arg2;
                case 5:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) arg1;
            }
        }
    }

    /** z([BILcom/google/crypto/tink/shaded/protobuf/A$i;Lcom/google/crypto/tink/shaded/protobuf/e$b;)I */
    public static int z(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = bridge.Runtime.cast(arg3, api.com.google.crypto.tink.shaded.protobuf.LongArrayList.class);
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg1, arg2, arg4);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).a;
                    i0 = i0 + arg2;
                case 1:
                    if (arg2 >= i0) { block = 3; continue; }
                case 2:
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.L(arg1, arg2, arg4);
                    l1 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg4).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) arg3).e(l1);
                    block = 1; continue;
                case 3:
                    if (arg2 != i0) { block = 5; continue; }
                case 4:
                    return arg2;
                case 5:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.m();
                    throw (Throwable) arg1;
            }
        }
    }
}
