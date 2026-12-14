package lowered.com.google.crypto.tink.shaded.protobuf;

/** com.google.crypto.tink.shaded.protobuf.f0 */
public final class f0 {
    /** Lcom/google/crypto/tink/shaded/protobuf/S; */
    public Object a;
    public String b;
    /** [Ljava/lang/Object; */
    public Object[] c;
    public int d;

    /** <init>(Lcom/google/crypto/tink/shaded/protobuf/S;Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.com.google.crypto.tink.shaded.protobuf.f0) self).a = arg1;
                    ((api.com.google.crypto.tink.shaded.protobuf.f0) self).b = arg2;
                    ((api.com.google.crypto.tink.shaded.protobuf.f0) self).c = arg3;
                    iA1 = 0;
                    arg1 = null;
                    iA1 = ((api.java.lang.String) arg2).charAt(iA1);
                    iA3 = 55296;
                    if (iA1 >= iA3) { block = 2; continue; }
                case 1:
                    ((api.com.google.crypto.tink.shaded.protobuf.f0) self).d = iA1;
                    block = 6; continue;
                case 2:
                    iA1 = iA1 & 8191;
                    i0 = 13;
                    i1 = 1;
                case 3:
                    i2 = i1 + 1;
                    i1 = ((api.java.lang.String) arg2).charAt(i1);
                    if (i1 < iA3) { block = 5; continue; }
                case 4:
                    i1 = i1 & 8191;
                    i1 = i1 << i0;
                    iA1 = iA1 | i1;
                    i0 = i0 + 13;
                    i1 = i2;
                    block = 3; continue;
                case 5:
                    iA2 = i1 << i0;
                    iA1 = iA1 | iA2;
                    ((api.com.google.crypto.tink.shaded.protobuf.f0) self).d = iA1;
                case 6:
                    return;
            }
        }
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.f0) self).d;
                    i1 = 2;
                    i0 = i0 & i1;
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

    /** b()Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.f0) self).a;
        return o0;
    }

    /** c()Lcom/google/crypto/tink/shaded/protobuf/c0; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.f0) self).d;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.c0.PROTO2;
                    block = 3; continue;
                case 2:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.c0.PROTO3;
                case 3:
                    return o0;
            }
        }
    }

    /** d()[Ljava/lang/Object; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.f0) self).c;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.f0) self).b;
        return o0;
    }
}
