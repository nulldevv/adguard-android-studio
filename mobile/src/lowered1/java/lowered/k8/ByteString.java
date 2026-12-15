package lowered.k8;

/** ByteString.java (k8.d) */
public abstract class ByteString {
    /** Lk8/d; */
    public static Object e;

    /** A(Ljava/io/OutputStream;II)V */
    public abstract void A(Object arg1, int arg2, int arg3);

    /** j([BIII)V */
    public abstract void j(byte[] arg1, int arg2, int arg3, int arg4);

    /** k()I */
    public abstract int k();

    /** l()Z */
    public abstract boolean l();

    /** m()Z */
    public abstract boolean m();

    /** o()Lk8/d$a; */
    public abstract Object o();

    /** q()Lk8/e; */
    public abstract Object q();

    /** s(III)I */
    public abstract int s(int arg1, int arg2, int arg3);

    /** size()I */
    public abstract int size();

    /** t(III)I */
    public abstract int t(int arg1, int arg2, int arg3);

    /** u()I */
    public abstract int u();

    /** x(Ljava/lang/String;)Ljava/lang/String; */
    public abstract String x(String arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k8.LiteralByteString.$allocate();
        i1 = 0;
        o1 = null;
        o1 = new byte[i1];
        ((api.k8.LiteralByteString) o0).$init(o1);
        api.k8.ByteString.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/util/Iterator;I)Lk8/d; */
    public static Object a(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.util.Iterator) arg1).next();
                    arg1 = bridge.Runtime.cast(arg1, api.k8.ByteString.class);
                    block = 3; continue;
                case 2:
                    i0 = arg2 >>> 1;
                    o1 = api.k8.ByteString.a(arg1, i0);
                    arg2 = arg2 - i0;
                    arg1 = api.k8.ByteString.a(arg1, arg2);
                    arg1 = ((api.k8.ByteString) o1).b(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/Iterable;)Lk8/d; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.k8.ByteString.class);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 2; continue;
                case 4:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                case 5:
                    iA0 = ((api.java.util.Collection) o0).isEmpty();
                    if (iA0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.k8.ByteString.e;
                    block = 8; continue;
                case 7:
                    arg1 = ((api.java.util.Collection) o0).iterator();
                    i0 = ((api.java.util.Collection) o0).size();
                    arg1 = api.k8.ByteString.a(arg1, i0);
                case 8:
                    return arg1;
            }
        }
    }

    /** d([B)Lk8/d; */
    public static Object d(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        arg1 = api.k8.ByteString.e(arg1, i1, i0);
        return arg1;
    }

    /** e([BII)Lk8/d; */
    public static Object e(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = new byte[arg3];
        i1 = 0;
        o1 = null;
        api.java.lang.System.arraycopy(arg1, arg2, o0, i1, arg3);
        arg1 = api.k8.LiteralByteString.$allocate();
        ((api.k8.LiteralByteString) arg1).$init(o0);
        return arg1;
    }

    /** g(Ljava/lang/String;)Lk8/d; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.k8.LiteralByteString.$allocate();
                        o1 = "UTF-8";
                        arg1 = ((api.java.lang.String) arg1).getBytes$2(o1);
                        ((api.k8.LiteralByteString) o0).$init(arg1);
                    } catch (caught.api.java.io.UnsupportedEncodingException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "UTF-8 not supported?";
                    ((api.java.lang.RuntimeException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** r()Lk8/d$b; */
    public static Object r() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.k8.ByteString$b.$allocate();
        i1 = 128;
        ((api.k8.ByteString$b) o0).$init(i1);
        return o0;
    }

    /** b(Lk8/d;)Lk8/d; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k8.ByteString) self).size();
                    i1 = ((api.k8.ByteString) arg1).size();
                    l2 = (long) i0;
                    l4 = (long) i1;
                    l2 = l2 + l4;
                    l4 = 2147483647L;
                    i2 = Long.compare(l2, l4);
                    if (i2 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = api.k8.RopeByteString.F(self, arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    i3 = 53;
                    ((api.java.lang.StringBuilder) o2).$init(i3);
                    o3 = "ByteString would be too long: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o0 = "+";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** h([BIII)V */
    public static void h(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA2 = null, oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 30;
                    if (arg2 < 0) { block = 12; continue; }
                case 1:
                    if (arg3 < 0) { block = 11; continue; }
                case 2:
                    if (arg4 < 0) { block = 10; continue; }
                case 3:
                    i0 = arg2 + arg4;
                    i1 = ((api.k8.ByteString) self).size();
                    i2 = 34;
                    if (i0 > i1) { block = 9; continue; }
                case 4:
                    i0 = arg3 + arg4;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 > i1) { block = 8; continue; }
                case 5:
                    if (arg4 <= 0) { block = 7; continue; }
                case 6:
                    ((api.k8.ByteString) self).j(arg1, arg2, arg3, arg4);
                case 7:
                    return;
                case 8:
                    arg1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init(i2);
                    oA3 = "Target end offset < 0: ";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append(i0);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init(i2);
                    oA3 = "Source end offset < 0: ";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append(i0);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 10:
                    arg1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    arg3 = 23;
                    ((api.java.lang.StringBuilder) oA2).$init(arg3);
                    oA3 = "Length < 0: ";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append(arg4);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 11:
                    arg1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init(i0);
                    oA4 = "Target offset < 0: ";
                    ((api.java.lang.StringBuilder) oA2).append(oA4);
                    ((api.java.lang.StringBuilder) oA2).append(arg3);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 12:
                    arg1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init(i0);
                    oA4 = "Source offset < 0: ";
                    ((api.java.lang.StringBuilder) oA3).append(oA4);
                    ((api.java.lang.StringBuilder) oA3).append(arg2);
                    oA2 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k8.ByteString) self).size();
                    if (i0 != 0) { block = 2; continue; }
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

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k8.ByteString) self).o();
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = api.java.lang.System.identityHashCode(self);
        o0 = api.java.lang.Integer.toHexString(i0);
        i1 = ((api.k8.ByteString) self).size();
        o1 = api.java.lang.Integer.valueOf(i1);
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
        o1 = "<ByteString@%s size=%d>";
        o0 = api.java.lang.String.format(o1, o0);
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
                    i0 = ((api.k8.ByteString) self).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.k8.Internal.a;
                    return o0;
                case 2:
                    o1 = new byte[i0];
                    i2 = 0;
                    o2 = null;
                    ((api.k8.ByteString) self).j(o1, i2, i2, i0);
                    return o1;
            }
        }
    }

    /** y()Ljava/lang/String; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "UTF-8";
                        o0 = ((api.k8.ByteString) self).x(o0);
                    } catch (caught.api.java.io.UnsupportedEncodingException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = "UTF-8 not supported?";
                    ((api.java.lang.RuntimeException) o1).$init(o2, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** z(Ljava/io/OutputStream;II)V */
    public static void z(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 < 0) { block = 8; continue; }
                case 1:
                    if (arg3 < 0) { block = 7; continue; }
                case 2:
                    i0 = arg2 + arg3;
                    i1 = ((api.k8.ByteString) self).size();
                    if (i0 > i1) { block = 6; continue; }
                case 3:
                    if (arg3 <= 0) { block = 5; continue; }
                case 4:
                    ((api.k8.ByteString) self).A(arg1, arg2, arg3);
                case 5:
                    return;
                case 6:
                    arg1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    arg3 = 39;
                    ((api.java.lang.StringBuilder) oA2).$init(arg3);
                    oA3 = "Source end offset exceeded: ";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append(i0);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 7:
                    arg1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    i0 = 23;
                    ((api.java.lang.StringBuilder) oA2).$init(i0);
                    o0 = "Length < 0: ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg3);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 8:
                    arg1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    i0 = 30;
                    ((api.java.lang.StringBuilder) oA3).$init(i0);
                    o0 = "Source offset < 0: ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg2);
                    oA2 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }
}
