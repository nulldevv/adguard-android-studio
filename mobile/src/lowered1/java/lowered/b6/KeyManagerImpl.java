package lowered.b6;

/** KeyManagerImpl.java (b6.i) */
public final class KeyManagerImpl {
    /** Lj6/d; */
    public Object a;
    /** Ljava/lang/Class; */
    public Object b;

    /** <init>(Lj6/d;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = ((api.j6.KeyTypeManager) arg1).i();
                    i0 = ((api.java.util.Set) o0).contains(arg2);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = api.java.lang.Void.class;
                    i0 = ((api.java.lang.Object) o0).$equals(arg2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
                    arg2 = "Given internalKeyMananger %s does not support primitive class %s";
                    arg1 = api.java.lang.String.format(arg2, arg1);
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    ((api.b6.KeyManagerImpl) self).a = arg1;
                    ((api.b6.KeyManagerImpl) self).b = arg2;
                    return;
            }
        }
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.b6.KeyManagerImpl) self).e();
                        arg1 = ((api.b6.KeyManagerImpl$a) o0).a(arg1);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failures parsing proto of type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.b6.KeyManagerImpl) self).a;
                    o2 = ((api.j6.KeyTypeManager) o2).f();
                    o2 = ((api.j6.KeyTypeManager$a) o2).b();
                    o2 = ((api.java.lang.Class) o2).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.GeneralSecurityException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/E; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.b6.KeyManagerImpl) self).e();
                        arg1 = ((api.b6.KeyManagerImpl$a) o0).a(arg1);
                        o0 = api.o6.KeyData.d0();
                        o1 = ((api.b6.KeyManagerImpl) self).c();
                        o0 = ((api.o6.KeyData$b) o0).z(o1);
                        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLite) arg1).g();
                        arg1 = ((api.o6.KeyData$b) o0).A(arg1);
                        o0 = ((api.b6.KeyManagerImpl) self).a;
                        o0 = ((api.j6.KeyTypeManager) o0).g();
                        arg1 = ((api.o6.KeyData$b) arg1).y(o0);
                        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg1).n();
                        arg1 = bridge.Runtime.cast(arg1, api.o6.KeyData.class);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "Unexpected proto";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b6.KeyManagerImpl) self).a;
        o0 = ((api.j6.KeyTypeManager) o0).d();
        return o0;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/h;)Ljava/lang/Object; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.b6.KeyManagerImpl) self).a;
                        arg1 = ((api.j6.KeyTypeManager) o0).h(arg1);
                        arg1 = ((api.b6.KeyManagerImpl) self).f(arg1);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failures parsing proto of type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.b6.KeyManagerImpl) self).a;
                    o2 = ((api.j6.KeyTypeManager) o2).c();
                    o2 = ((api.java.lang.Class) o2).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.GeneralSecurityException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** e()Lb6/i$a; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.b6.KeyManagerImpl$a.$allocate();
        o1 = ((api.b6.KeyManagerImpl) self).a;
        o1 = ((api.j6.KeyTypeManager) o1).f();
        ((api.b6.KeyManagerImpl$a) o0).$init(o1);
        return o0;
    }

    /** f(Lcom/google/crypto/tink/shaded/protobuf/S;)Ljava/lang/Object; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Void.class;
                    o1 = ((api.b6.KeyManagerImpl) self).b;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.b6.KeyManagerImpl) self).a;
                    ((api.j6.KeyTypeManager) o0).j(arg1);
                    o0 = ((api.b6.KeyManagerImpl) self).a;
                    o1 = ((api.b6.KeyManagerImpl) self).b;
                    arg1 = ((api.j6.KeyTypeManager) o0).e(arg1, o1);
                    return arg1;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "Cannot create a primitive for Void";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
