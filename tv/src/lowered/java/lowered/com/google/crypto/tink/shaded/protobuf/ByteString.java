package lowered.com.google.crypto.tink.shaded.protobuf;

/** ByteString.java (com.google.crypto.tink.shaded.protobuf.h) */
public abstract class ByteString {
    /** Lcom/google/crypto/tink/shaded/protobuf/h; */
    public static Object i;
    /** Lcom/google/crypto/tink/shaded/protobuf/h$f; */
    public static Object j;
    /** Ljava/util/Comparator; */
    public static Object k;
    public int e;

    /** F(Lcom/google/crypto/tink/shaded/protobuf/g;)V */
    public abstract void F(Object arg1);

    /** b(I)B */
    public abstract byte b(int arg1);

    /** equals(Ljava/lang/Object;)Z */
    public abstract boolean $equals(Object arg1);

    /** j([BIII)V */
    public abstract void j(byte[] arg1, int arg2, int arg3, int arg4);

    /** k(I)B */
    public abstract byte k(int arg1);

    /** l()Z */
    public abstract boolean l();

    /** r()Lcom/google/crypto/tink/shaded/protobuf/i; */
    public abstract Object r();

    /** s(III)I */
    public abstract int s(int arg1, int arg2, int arg3);

    /** size()I */
    public abstract int size();

    /** v(II)Lcom/google/crypto/tink/shaded/protobuf/h; */
    public abstract Object v(int arg1, int arg2);

    /** z(Ljava/nio/charset/Charset;)Ljava/lang/String; */
    public abstract String z(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString$j.$allocate();
                    o1 = api.com.google.crypto.tink.shaded.protobuf.Internal.d;
                    ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) o0).$init(o1);
                    api.com.google.crypto.tink.shaded.protobuf.ByteString.i = o0;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.Android.c();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString$k.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.ByteString$k) o0).$init(o1);
                    block = 3; continue;
                case 2:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString$d.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.ByteString$d) o0).$init(o1);
                case 3:
                    api.com.google.crypto.tink.shaded.protobuf.ByteString.j = o0;
                    o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString$b.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.ByteString$b) o0).$init();
                    api.com.google.crypto.tink.shaded.protobuf.ByteString.k = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.ByteString) self).e = i0;
        return;
    }

    /** D([B)Lcom/google/crypto/tink/shaded/protobuf/h; */
    public static Object D(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString$j.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) o0).$init(arg1);
        return o0;
    }

    /** E([BII)Lcom/google/crypto/tink/shaded/protobuf/h; */
    public static Object E(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString$e.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.ByteString$e) o0).$init(arg1, arg2, arg3);
        return o0;
    }

    /** a(B)I */
    public static int a(int arg1) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.x(arg1);
        return arg1;
    }

    /** c(II)V */
    public static void c(int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 + 1;
                    i0 = arg2 - i0;
                    i0 = i0 | arg1;
                    if (i0 >= 0) { block = 4; continue; }
                case 1:
                    if (arg1 >= 0) { block = 3; continue; }
                case 2:
                    oA1 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Index < 0: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.ArrayIndexOutOfBoundsException) oA1).$init(oA0);
                    throw (Throwable) oA1;
                case 3:
                    o0 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Index > length: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA0 = ", ";
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.ArrayIndexOutOfBoundsException) o0).$init(oA0);
                    throw (Throwable) o0;
                case 4:
                    return;
            }
        }
    }

    /** d(III)I */
    public static int d(int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 - arg1;
                    i1 = arg1 | arg2;
                    i1 = i1 | i0;
                    i2 = arg3 - arg2;
                    i1 = i1 | i2;
                    if (i1 >= 0) { block = 6; continue; }
                case 1:
                    if (arg1 < 0) { block = 5; continue; }
                case 2:
                    if (arg2 >= arg1) { block = 4; continue; }
                case 3:
                    oA2 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Beginning index larger than ending index: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA0 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(oA0);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) oA2).$init(oA0);
                    throw (Throwable) oA2;
                case 4:
                    oA0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "End index: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA1 = " >= ";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) oA0).$init(oA1);
                    throw (Throwable) oA0;
                case 5:
                    oA1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "Beginning index: ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    oA0 = " < 0";
                    ((api.java.lang.StringBuilder) oA2).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) oA1).$init(oA0);
                    throw (Throwable) oA1;
                case 6:
                    return i0;
            }
        }
    }

    /** e([B)Lcom/google/crypto/tink/shaded/protobuf/h; */
    public static Object e(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.g(arg1, i1, i0);
        return arg1;
    }

    /** g([BII)Lcom/google/crypto/tink/shaded/protobuf/h; */
    public static Object g(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = arg2 + arg3;
        i1 = java.lang.reflect.Array.getLength(arg1);
        api.com.google.crypto.tink.shaded.protobuf.ByteString.d(arg2, i0, i1);
        o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString$j.$allocate();
        o1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.j;
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$f) o1).a(arg1, arg2, arg3);
        ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) o0).$init(arg1);
        return o0;
    }

    /** h(Ljava/lang/String;)Lcom/google/crypto/tink/shaded/protobuf/h; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString$j.$allocate();
        o1 = api.com.google.crypto.tink.shaded.protobuf.Internal.b;
        arg1 = ((api.java.lang.String) arg1).getBytes(o1);
        ((api.com.google.crypto.tink.shaded.protobuf.ByteString$j) o0).$init(arg1);
        return o0;
    }

    /** q(I)Lcom/google/crypto/tink/shaded/protobuf/h$h; */
    public static Object q(int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString$h.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.ByteString$h) o0).$init(arg1, o1);
        return o0;
    }

    /** x(B)I */
    public static int x(int arg1) throws Throwable {
        arg1 = arg1 & 255;
        return arg1;
    }

    /** A()Ljava/lang/String; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.Internal.b;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) self).y(o0);
        return o0;
    }

    /** C()Ljava/lang/String; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) self).size();
                    i1 = 50;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.a(self);
                    block = 3; continue;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 0;
                    o1 = null;
                    i2 = 47;
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) self).v(i1, i2);
                    o1 = api.com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.a(o1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "...";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 3:
                    return o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) self).e;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) self).size();
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) self).s(i0, i1, i0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                case 3:
                    ((api.com.google.crypto.tink.shaded.protobuf.ByteString) self).e = i0;
                case 4:
                    return i0;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) self).p();
        return o0;
    }

    /** p()Lcom/google/crypto/tink/shaded/protobuf/h$g; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString$a.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.ByteString$a) o0).$init(self);
        return o0;
    }

    /** t()I */
    public static int t(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) self).e;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.util.Locale.ROOT;
        i1 = api.java.lang.System.identityHashCode(self);
        o1 = api.java.lang.Integer.toHexString(i1);
        i2 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) self).size();
        o2 = api.java.lang.Integer.valueOf(i2);
        o3 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) self).C();
        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3};
        o2 = "<ByteString@%s size=%d contents=\"%s\">";
        o0 = api.java.lang.String.format(o0, o2, o1);
        return o0;
    }

    /** w()[B */
    public static Object w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) self).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.Internal.d;
                    return o0;
                case 2:
                    o1 = new byte[i0];
                    i2 = 0;
                    o2 = null;
                    ((api.com.google.crypto.tink.shaded.protobuf.ByteString) self).j(o1, i2, i2, i0);
                    return o1;
            }
        }
    }

    /** y(Ljava/nio/charset/Charset;)Ljava/lang/String; */
    public static Object y(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) self).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = "";
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) self).z(arg1);
                case 3:
                    return arg1;
            }
        }
    }
}
