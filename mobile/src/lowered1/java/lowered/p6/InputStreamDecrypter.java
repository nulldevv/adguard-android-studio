package lowered.p6;

/** InputStreamDecrypter.java (p6.c) */
public final class InputStreamDecrypter {
    public boolean e;
    /** Ljava/io/InputStream; */
    public Object i;
    /** Ljava/io/InputStream; */
    public Object j;
    /** Lb6/v; */
    public Object k;
    /** [B */
    public byte[] l;

    /** <init>(Lb6/v;Ljava/io/InputStream;[B)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.io.InputStream) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.p6.InputStreamDecrypter) self).e = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.p6.InputStreamDecrypter) self).i = o0;
                    ((api.p6.InputStreamDecrypter) self).k = arg1;
                    iA1 = ((api.java.io.InputStream) arg2).markSupported();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.p6.InputStreamDecrypter) self).j = arg2;
                    block = 3; continue;
                case 2:
                    arg1 = api.java.io.BufferedInputStream.$allocate();
                    ((api.java.io.BufferedInputStream) arg1).$init(arg2);
                    ((api.p6.InputStreamDecrypter) self).j = arg1;
                case 3:
                    arg1 = ((api.p6.InputStreamDecrypter) self).j;
                    iA2 = 0x7fffffff;
                    ((api.java.io.InputStream) arg1).mark(iA2);
                    arg1 = ((api.arrays.byte$1) arg3).$clone();
                    arg1 = bridge.Runtime.cast(arg1, byte[].class);
                    ((api.p6.InputStreamDecrypter) self).l = arg1;
                    return;
            }
        }
    }

    /** available()I */
    public static int available(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.p6.InputStreamDecrypter) self).i;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    try {
                        i0 = ((api.java.io.InputStream) o0).available();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 6:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.p6.InputStreamDecrypter) self).j;
                        ((api.java.io.InputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.p6.InputStreamDecrypter) self).j;
        i1 = 0;
        o1 = null;
        ((api.java.io.InputStream) o0).mark(i1);
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p6.InputStreamDecrypter) self).j;
        ((api.java.io.InputStream) o0).reset();
        return;
    }

    /** markSupported()Z */
    public static int markSupported(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** read()I */
    public static int read(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                    i0 = 1;
                case 1:
                    try {
                        o1 = new byte[i0];
                        i2 = ((api.p6.InputStreamDecrypter) self).read(o1);
                        if (i2 != i0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i0 = 0;
                        o0 = null;
                        i0 = ((byte[]) o1)[i0];
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 4:
                    o0 = caughtError;
                    block = 6; continue;
                case 5:
                    bridge.Runtime.unlock(self);
                    i0 = -1;
                    return i0;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** read([B)I */
    public static int read$2(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = java.lang.reflect.Array.getLength(arg1);
                        i1 = 0;
                        o1 = null;
                        iA1 = ((api.p6.InputStreamDecrypter) self).read(arg1, i1, i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return iA1;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** read([BII)I */
    public static int read$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                    if (arg3 != 0) { block = 2; continue; }
                case 1:
                    bridge.Runtime.unlock(self);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    try {
                        o0 = ((api.p6.InputStreamDecrypter) self).i;
                        if (o0 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        iA1 = ((api.java.io.InputStream) o0).read(arg1, arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    bridge.Runtime.unlock(self);
                    return iA1;
                case 5:
                    arg1 = caughtError;
                    block = 18; continue;
                case 6:
                    try {
                        i0 = ((api.p6.InputStreamDecrypter) self).e;
                        if (i0 != 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i0 = 1;
                        ((api.p6.InputStreamDecrypter) self).e = i0;
                        o0 = ((api.p6.InputStreamDecrypter) self).k;
                        o0 = ((api.b6.PrimitiveSet) o0).h();
                        o0 = ((api.java.util.List) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.b6.PrimitiveSet$c.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        o1 = ((api.b6.PrimitiveSet$c) o1).g();
                        o1 = bridge.Runtime.cast(o1, api.b6.StreamingAead.class);
                        o2 = ((api.p6.InputStreamDecrypter) self).j;
                        o3 = ((api.p6.InputStreamDecrypter) self).l;
                        o1 = ((api.b6.StreamingAead) o1).b(o2, o3);
                        i2 = ((api.java.io.InputStream) o1).read(arg1, arg2, arg3);
                        if (i2 == 0) { block = 13; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        ((api.p6.InputStreamDecrypter) self).i = o1;
                        ((api.p6.InputStreamDecrypter) self).f();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(self);
                    return i2;
                case 13:
                    try {
                        o1 = api.java.io.IOException.$allocate();
                        o2 = "Could not read bytes from the ciphertext stream";
                        ((api.java.io.IOException) o1).$init(o2);
                        throw (Throwable) o1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        ((api.p6.InputStreamDecrypter) self).i();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 15:
                    try {
                        ((api.p6.InputStreamDecrypter) self).i();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 16:
                    try {
                        arg1 = api.java.io.IOException.$allocate();
                        oA2 = "No matching key found for the ciphertext in the stream.";
                        ((api.java.io.IOException) arg1).$init(oA2);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 17:
                    try {
                        arg1 = api.java.io.IOException.$allocate();
                        oA2 = "No matching key found for the ciphertext in the stream.";
                        ((api.java.io.IOException) arg1).$init(oA2);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }
}
