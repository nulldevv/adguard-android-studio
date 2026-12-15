package lowered.c6;

/** KmsEnvelopeAead.java (c6.E) */
public final class KmsEnvelopeAead {
    /** [B */
    public static byte[] c;
    /** Lo6/G; */
    public Object a;
    /** Lb6/a; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new byte[i0];
        api.c6.KmsEnvelopeAead.c = o0;
        return;
    }

    /** <init>(Lo6/G;Lb6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.c6.KmsEnvelopeAead) self).a = arg1;
        ((api.c6.KmsEnvelopeAead) self).b = arg2;
        return;
    }

    /** a([B[B)[B */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.c6.KmsEnvelopeAead) self).a;
        o0 = api.b6.Registry.j(o0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLite) o0).h();
        o1 = ((api.c6.KmsEnvelopeAead) self).b;
        o2 = api.c6.KmsEnvelopeAead.c;
        o1 = ((api.b6.Aead) o1).a(o0, o2);
        o2 = ((api.c6.KmsEnvelopeAead) self).a;
        o2 = ((api.o6.KeyTemplate) o2).b0();
        o3 = api.b6.Aead.class;
        o0 = api.b6.Registry.f(o2, o0, o3);
        o0 = bridge.Runtime.cast(o0, api.b6.Aead.class);
        arg1 = ((api.b6.Aead) o0).a(arg1, arg2);
        arg1 = ((api.c6.KmsEnvelopeAead) self).c(o1, arg1);
        return arg1;
    }

    /** b([B[B)[B */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "invalid ciphertext";
                case 1:
                    try {
                        o1 = api.java.nio.ByteBuffer.wrap(arg1);
                        i2 = ((api.java.nio.ByteBuffer) o1).getInt();
                        if (i2 <= 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.nio.BufferUnderflowException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NegativeArraySizeException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        iA1 = java.lang.reflect.Array.getLength(arg1);
                        iA1 = iA1 + -4;
                        if (i2 > iA1) { block = 7; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.nio.BufferUnderflowException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NegativeArraySizeException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        arg1 = new byte[i2];
                        i3 = 0;
                        o3 = null;
                        ((api.java.nio.ByteBuffer) o1).get(arg1, i3, i2);
                        i2 = ((api.java.nio.Buffer) o1).remaining();
                        o2 = new byte[i2];
                        i4 = ((api.java.nio.Buffer) o1).remaining();
                        ((api.java.nio.ByteBuffer) o1).get(o2, i3, i4);
                        o1 = ((api.c6.KmsEnvelopeAead) self).b;
                        o3 = api.c6.KmsEnvelopeAead.c;
                        arg1 = ((api.b6.Aead) o1).b(arg1, o3);
                        o1 = ((api.c6.KmsEnvelopeAead) self).a;
                        o1 = ((api.o6.KeyTemplate) o1).b0();
                        o3 = api.b6.Aead.class;
                        arg1 = api.b6.Registry.f(o1, arg1, o3);
                        arg1 = bridge.Runtime.cast(arg1, api.b6.Aead.class);
                        arg1 = ((api.b6.Aead) arg1).b(o2, arg2);
                        return arg1;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.nio.BufferUnderflowException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NegativeArraySizeException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.nio.BufferUnderflowException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NegativeArraySizeException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.nio.BufferUnderflowException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NegativeArraySizeException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.nio.BufferUnderflowException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NegativeArraySizeException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        arg1 = api.java.security.GeneralSecurityException.$allocate();
                        ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.nio.BufferUnderflowException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NegativeArraySizeException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    arg2 = api.java.security.GeneralSecurityException.$allocate();
                    ((api.java.security.GeneralSecurityException) arg2).$init(o0, arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** c([B[B)[B */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i0 = i0 + 4;
        i1 = java.lang.reflect.Array.getLength(arg2);
        i0 = i0 + i1;
        o0 = api.java.nio.ByteBuffer.allocate(i0);
        i1 = java.lang.reflect.Array.getLength(arg1);
        o0 = ((api.java.nio.ByteBuffer) o0).putInt(i1);
        arg1 = ((api.java.nio.ByteBuffer) o0).put$2(arg1);
        arg1 = ((api.java.nio.ByteBuffer) arg1).put$2(arg2);
        arg1 = ((api.java.nio.ByteBuffer) arg1).array();
        return arg1;
    }
}
