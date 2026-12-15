package lowered.X4;

/** BinaryKeysetReader.java (X4.b) */
public final class BinaryKeysetReader {
    /** Ljava/io/InputStream; */
    public Object a;

    /** <init>(Ljava/io/InputStream;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.X4.BinaryKeysetReader) self).a = arg1;
        return;
    }

    /** b([B)LX4/p; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.X4.BinaryKeysetReader.$allocate();
        o1 = api.java.io.ByteArrayInputStream.$allocate();
        ((api.java.io.ByteArrayInputStream) o1).$init(arg1);
        ((api.X4.BinaryKeysetReader) o0).$init(o1);
        return o0;
    }

    /** a()Lk5/z; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.X4.BinaryKeysetReader) self).a;
                        o1 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
                        o0 = api.k5.EncryptedKeyset.a0(o0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    o1 = ((api.X4.BinaryKeysetReader) self).a;
                    ((api.java.io.InputStream) o1).close();
                    return o0;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.X4.BinaryKeysetReader) self).a;
                    ((api.java.io.InputStream) o1).close();
                    throw (Throwable) o0;
            }
        }
    }

    /** read()Lk5/I; */
    public static Object read(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.X4.BinaryKeysetReader) self).a;
                        o1 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
                        o0 = api.k5.Keyset.f0(o0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    o1 = ((api.X4.BinaryKeysetReader) self).a;
                    ((api.java.io.InputStream) o1).close();
                    return o0;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.X4.BinaryKeysetReader) self).a;
                    ((api.java.io.InputStream) o1).close();
                    throw (Throwable) o0;
            }
        }
    }
}
