package lowered.c6;

/** XChaCha20Poly1305Key.java (c6.G) */
public final class XChaCha20Poly1305Key {
    /** Lc6/I; */
    public Object a;
    /** Lr6/b; */
    public Object b;
    /** Lr6/a; */
    public Object c;
    /** Ljava/lang/Integer; */
    public Object d;

    /** <init>(Lc6/I;Lr6/b;Lr6/a;Ljava/lang/Integer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.c6.AeadKey) self).$init();
        ((api.c6.XChaCha20Poly1305Key) self).a = arg1;
        ((api.c6.XChaCha20Poly1305Key) self).b = arg2;
        ((api.c6.XChaCha20Poly1305Key) self).c = arg3;
        ((api.c6.XChaCha20Poly1305Key) self).d = arg4;
        return;
    }

    /** a(Lc6/I$a;Lr6/b;Ljava/lang/Integer;)Lc6/G; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c6.XChaCha20Poly1305Parameters$a.d;
                    if (arg1 == o0) { block = 4; continue; }
                case 1:
                    if (arg3 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = api.java.security.GeneralSecurityException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "For given Variant ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg1);
                    arg1 = " the value of idRequirement must be non-null";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.security.GeneralSecurityException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 4:
                    if (arg1 != o0) { block = 8; continue; }
                case 5:
                    if (arg3 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "For given Variant NO_PREFIX the value of idRequirement must be null";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 8:
                    i0 = ((api.r6.SecretBytes) arg2).b();
                    i1 = 32;
                    if (i0 != i1) { block = 10; continue; }
                case 9:
                    arg1 = api.c6.XChaCha20Poly1305Parameters.a(arg1);
                    o0 = api.c6.XChaCha20Poly1305Key.$allocate();
                    o1 = api.c6.XChaCha20Poly1305Key.b(arg1, arg3);
                    ((api.c6.XChaCha20Poly1305Key) o0).$init(arg1, arg2, o1, arg3);
                    return o0;
                case 10:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    iA1 = ((api.r6.SecretBytes) arg2).b();
                    ((api.java.lang.StringBuilder) arg3).append(iA1);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Lc6/I;Ljava/lang/Integer;)Lr6/a; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c6.XChaCha20Poly1305Parameters) arg1).b();
                    o1 = api.c6.XChaCha20Poly1305Parameters$a.d;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = new byte[i2];
                    arg1 = api.r6.Bytes.a(arg1);
                    return arg1;
                case 2:
                    o0 = ((api.c6.XChaCha20Poly1305Parameters) arg1).b();
                    o1 = api.c6.XChaCha20Poly1305Parameters$a.c;
                    i3 = 5;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    arg1 = api.java.nio.ByteBuffer.allocate(i3);
                    arg1 = ((api.java.nio.ByteBuffer) arg1).put(i2);
                    iA1 = ((api.java.lang.Integer) arg2).intValue();
                    arg1 = ((api.java.nio.ByteBuffer) arg1).putInt(iA1);
                    arg1 = ((api.java.nio.ByteBuffer) arg1).array();
                    arg1 = api.r6.Bytes.a(arg1);
                    return arg1;
                case 4:
                    o0 = ((api.c6.XChaCha20Poly1305Parameters) arg1).b();
                    o1 = api.c6.XChaCha20Poly1305Parameters$a.b;
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    arg1 = api.java.nio.ByteBuffer.allocate(i3);
                    i0 = 1;
                    arg1 = ((api.java.nio.ByteBuffer) arg1).put(i0);
                    iA1 = ((api.java.lang.Integer) arg2).intValue();
                    arg1 = ((api.java.nio.ByteBuffer) arg1).putInt(iA1);
                    arg1 = ((api.java.nio.ByteBuffer) arg1).array();
                    arg1 = api.r6.Bytes.a(arg1);
                    return arg1;
                case 6:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unknown Variant: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.c6.XChaCha20Poly1305Parameters) arg1).b();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }
}
