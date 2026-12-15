package lowered.s7;

/** ByteString.java (s7.d$b) */
public final class ByteString$b {
    /** [B */
    public static byte[] m;
    public int e;
    /** Ljava/util/ArrayList; */
    public Object i;
    public int j;
    /** [B */
    public byte[] k;
    public int l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new byte[i0];
        api.s7.ByteString$b.m = o0;
        return;
    }

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.io.OutputStream) self).$init();
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    ((api.s7.ByteString$b) self).e = arg1;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.s7.ByteString$b) self).i = o0;
                    oA1 = new byte[arg1];
                    ((api.s7.ByteString$b) self).k = oA1;
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Buffer size < 0";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** f([BI)[B */
    public static Object f(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = new byte[arg2];
        i1 = java.lang.reflect.Array.getLength(arg1);
        arg2 = api.java.lang.Math.min(i1, arg2);
        i1 = 0;
        o1 = null;
        api.java.lang.System.arraycopy(arg1, i1, o0, i1, arg2);
        return o0;
    }

    /** i(I)V */
    public static void i(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.s7.ByteString$b) self).i;
        o1 = api.s7.LiteralByteString.$allocate();
        o2 = ((api.s7.ByteString$b) self).k;
        ((api.s7.LiteralByteString) o1).$init(o2);
        ((api.java.util.ArrayList) o0).add(o1);
        i0 = ((api.s7.ByteString$b) self).j;
        o1 = ((api.s7.ByteString$b) self).k;
        i1 = java.lang.reflect.Array.getLength(o1);
        i0 = i0 + i1;
        ((api.s7.ByteString$b) self).j = i0;
        i1 = ((api.s7.ByteString$b) self).e;
        i0 = i0 >>> 1;
        arg1 = api.java.lang.Math.max(arg1, i0);
        arg1 = api.java.lang.Math.max(i1, arg1);
        oA1 = new byte[arg1];
        ((api.s7.ByteString$b) self).k = oA1;
        arg1 = 0;
        oA1 = null;
        ((api.s7.ByteString$b) self).l = arg1;
        return;
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.ByteString$b) self).l;
                    o1 = ((api.s7.ByteString$b) self).k;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 3; continue; }
                case 1:
                    if (i0 <= 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.s7.ByteString$b) self).f(o1, i0);
                    o1 = ((api.s7.ByteString$b) self).i;
                    o2 = api.s7.LiteralByteString.$allocate();
                    ((api.s7.LiteralByteString) o2).$init(o0);
                    ((api.java.util.ArrayList) o1).add(o2);
                    block = 4; continue;
                case 3:
                    o0 = ((api.s7.ByteString$b) self).i;
                    o1 = api.s7.LiteralByteString.$allocate();
                    o2 = ((api.s7.ByteString$b) self).k;
                    ((api.s7.LiteralByteString) o1).$init(o2);
                    ((api.java.util.ArrayList) o0).add(o1);
                    o0 = api.s7.ByteString$b.m;
                    ((api.s7.ByteString$b) self).k = o0;
                case 4:
                    i0 = ((api.s7.ByteString$b) self).j;
                    i1 = ((api.s7.ByteString$b) self).l;
                    i0 = i0 + i1;
                    ((api.s7.ByteString$b) self).j = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.s7.ByteString$b) self).l = i0;
                    return;
            }
        }
    }

    /** o()I */
    public static int o(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.s7.ByteString$b) self).j;
                        i1 = ((api.s7.ByteString$b) self).l;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    i0 = i0 + i1;
                    bridge.Runtime.unlock(self);
                    return i0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = api.java.lang.System.identityHashCode(self);
        o0 = api.java.lang.Integer.toHexString(i0);
        i1 = ((api.s7.ByteString$b) self).o();
        o1 = api.java.lang.Integer.valueOf(i1);
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
        o1 = "<ByteString.Output@%s size=%d>";
        o0 = api.java.lang.String.format(o1, o0);
        return o0;
    }

    /** u()Ls7/d; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.s7.ByteString$b) self).m();
                        o0 = ((api.s7.ByteString$b) self).i;
                        o0 = api.s7.ByteString.c(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** write(I)V */
    public static void write(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.s7.ByteString$b) self).l;
                        o1 = ((api.s7.ByteString$b) self).k;
                        i1 = java.lang.reflect.Array.getLength(o1);
                        if (i0 != i1) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i0 = 1;
                        ((api.s7.ByteString$b) self).i(i0);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.s7.ByteString$b) self).k;
                        i1 = ((api.s7.ByteString$b) self).l;
                        i2 = i1 + 1;
                        ((api.s7.ByteString$b) self).l = i2;
                        arg1 = (byte) arg1;
                        ((byte[]) o0)[i1] = (byte) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** write([BII)V */
    public static void write$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.s7.ByteString$b) self).k;
                        i1 = java.lang.reflect.Array.getLength(o0);
                        i2 = ((api.s7.ByteString$b) self).l;
                        i1 = i1 - i2;
                        if (arg3 > i1) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        api.java.lang.System.arraycopy(arg1, arg2, o0, i2, arg3);
                        iA1 = ((api.s7.ByteString$b) self).l;
                        iA1 = iA1 + arg3;
                        ((api.s7.ByteString$b) self).l = iA1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i1 = java.lang.reflect.Array.getLength(o0);
                        i1 = i1 - i2;
                        api.java.lang.System.arraycopy(arg1, arg2, o0, i2, i1);
                        arg2 = arg2 + i1;
                        arg3 = arg3 - i1;
                        ((api.s7.ByteString$b) self).i(arg3);
                        o0 = ((api.s7.ByteString$b) self).k;
                        i1 = 0;
                        o1 = null;
                        api.java.lang.System.arraycopy(arg1, arg2, o0, i1, arg3);
                        ((api.s7.ByteString$b) self).l = arg3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }
}
