package lowered.k8;

/** LiteralByteString.java (k8.p$b) */
public final class LiteralByteString$b {
    public int e;
    public int i;
    /** Lk8/p; */
    public Object j;

    /** <init>(Lk8/p;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.k8.LiteralByteString$b) self).j = arg1;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.k8.LiteralByteString$b) self).e = i0;
        iA1 = ((api.k8.LiteralByteString) arg1).size();
        ((api.k8.LiteralByteString$b) self).i = iA1;
        return;
    }

    /** <init>(Lk8/p;Lk8/p$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.k8.LiteralByteString$b) self).$init(arg1);
        return;
    }

    /** a()Ljava/lang/Byte; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.k8.LiteralByteString$b) self).nextByte();
        o0 = api.java.lang.Byte.valueOf(i0);
        return o0;
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k8.LiteralByteString$b) self).e;
                    i1 = ((api.k8.LiteralByteString$b) self).i;
                    if (i0 >= i1) { block = 2; continue; }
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

    /** next()Ljava/lang/Object; */
    public static Object next(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k8.LiteralByteString$b) self).a();
        return o0;
    }

    /** nextByte()B */
    public static int nextByte(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.k8.LiteralByteString$b) self).j;
                        o0 = ((api.k8.LiteralByteString) o0).i;
                        i1 = ((api.k8.LiteralByteString$b) self).e;
                        i2 = i1 + 1;
                        ((api.k8.LiteralByteString$b) self).e = i2;
                        i0 = ((byte[]) o0)[i1];
                    } catch (caught.api.java.lang.ArrayIndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return i0;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.util.NoSuchElementException.$allocate();
                    o0 = ((api.java.lang.Throwable) o0).getMessage();
                    ((api.java.util.NoSuchElementException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** remove()V */
    public static void remove(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) o0).$init();
        throw (Throwable) o0;
    }
}
