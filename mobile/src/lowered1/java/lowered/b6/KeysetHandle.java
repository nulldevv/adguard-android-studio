package lowered.b6;

/** KeysetHandle.java (b6.n) */
public final class KeysetHandle {
    /** Lo6/I; */
    public Object a;
    /** Ljava/util/List; */
    public Object b;
    /** Lm6/a; */
    public Object c;

    /** <init>(Lo6/I;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.b6.KeysetHandle) self).a = arg1;
        ((api.b6.KeysetHandle) self).b = arg2;
        arg1 = api.m6.MonitoringAnnotations.b;
        ((api.b6.KeysetHandle) self).c = arg1;
        return;
    }

    /** a(Lo6/z;)V */
    public static void a(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.o6.EncryptedKeyset) arg1).Y();
                    iA0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).size();
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "empty keyset";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Lo6/I;)V */
    public static void b(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA0 = ((api.o6.Keyset) arg1).b0();
                    if (iA0 <= 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "empty keyset";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Lo6/z;Lb6/a;[B)Lo6/I; */
    public static Object c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.o6.EncryptedKeyset) arg1).Y();
                        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).w();
                        arg1 = ((api.b6.Aead) arg2).b(arg1, arg3);
                        arg2 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
                        arg1 = api.o6.Keyset.h0(arg1, arg2);
                        api.b6.KeysetHandle.b(arg1);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "invalid keyset, corrupted key material";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(Lo6/I;Lb6/a;[B)Lo6/z; */
    public static Object d(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) arg1).h();
                    o0 = ((api.b6.Aead) arg2).a(o0, arg3);
                case 1:
                    try {
                        arg2 = ((api.b6.Aead) arg2).b(o0, arg3);
                        arg3 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
                        arg2 = api.o6.Keyset.h0(arg2, arg3);
                        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) arg2).$equals(arg1);
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg2 = api.o6.EncryptedKeyset.Z();
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ByteString.e(o0);
                    arg2 = ((api.o6.EncryptedKeyset$b) arg2).y(arg3);
                    arg1 = api.b6.Util.b(arg1);
                    arg1 = ((api.o6.EncryptedKeyset$b) arg2).z(arg1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg1).n();
                    arg1 = bridge.Runtime.cast(arg1, api.o6.EncryptedKeyset.class);
                    return arg1;
                case 4:
                    try {
                        arg1 = api.java.security.GeneralSecurityException.$allocate();
                        arg2 = "cannot encrypt keyset";
                        ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                        throw (Throwable) arg1;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "invalid keyset, corrupted key material";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** e(Lo6/I;)Lb6/n; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        api.b6.KeysetHandle.b(arg1);
        o0 = api.b6.KeysetHandle.f(arg1);
        o1 = api.b6.KeysetHandle.$allocate();
        ((api.b6.KeysetHandle) o1).$init(arg1, o0);
        return o1;
    }

    /** f(Lo6/I;)Ljava/util/List; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.o6.Keyset) arg1).b0();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = ((api.o6.Keyset) arg1).c0();
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.o6.Keyset$c.class);
                    i6 = ((api.o6.Keyset$c) o2).b0();
                    o3 = api.b6.KeysetHandle.q(o2);
                case 3:
                    try {
                        o4 = api.j6.MutableSerializationRegistry.a();
                        o5 = api.b6.InsecureSecretKeyAccess.a();
                        o4 = ((api.j6.MutableSerializationRegistry) o4).d(o3, o5);
                        o9 = api.b6.KeysetHandle$b.$allocate();
                        o2 = ((api.o6.Keyset$c) o2).d0();
                        o5 = api.b6.KeysetHandle.m(o2);
                        i2 = ((api.o6.Keyset) arg1).d0();
                        if (i6 != i2) { block = 6; continue; }
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        i2 = 1;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        i7 = i2;
                        block = 7; continue;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        i2 = 0;
                        o2 = null;
                        block = 5; continue;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        i8 = 0;
                        o8 = null;
                        o3 = o9;
                        ((api.b6.KeysetHandle$b) o3).$init(o4, o5, i6, i7, o8);
                        ((api.java.util.List) o0).add(o9);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 1; continue;
                case 9:
                    i2 = 0;
                    o2 = null;
                    ((api.java.util.List) o0).add(o2);
                    block = 1; continue;
                case 10:
                    arg1 = api.java.util.Collections.unmodifiableList(o0);
                    return arg1;
            }
        }
    }

    /** j(Lo6/I$c;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.o6.Keyset$c) arg1).a0();
                        arg1 = api.b6.Registry.g(arg1, arg2);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    arg2 = ((api.java.lang.Throwable) arg1).getMessage();
                    o0 = "No key manager found for key type ";
                    iA1 = ((api.java.lang.String) arg2).contains(o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 3:
                    arg2 = ((api.java.lang.Throwable) arg1).getMessage();
                    o0 = " not supported by key manager of type ";
                    iA1 = ((api.java.lang.String) arg2).contains(o0);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    throw (Throwable) arg1;
                case 6:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** m(Lo6/F;)Lb6/k; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b6.KeysetHandle$a.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    if (iA0 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA0 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA0 != i0) { block = 4; continue; }
                case 3:
                    arg1 = api.b6.KeyStatus.d;
                    return arg1;
                case 4:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "Unknown key status";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.b6.KeyStatus.c;
                    return arg1;
                case 6:
                    arg1 = api.b6.KeyStatus.b;
                    return arg1;
            }
        }
    }

    /** n(Lb6/p;Lb6/a;)Lb6/n; */
    public static Object n(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new byte[i0];
        arg1 = api.b6.KeysetHandle.o(arg1, arg2, o0);
        return arg1;
    }

    /** o(Lb6/p;Lb6/a;[B)Lb6/n; */
    public static Object o(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.b6.KeysetReader) arg1).a();
        api.b6.KeysetHandle.a(arg1);
        arg1 = api.b6.KeysetHandle.c(arg1, arg2, arg3);
        arg1 = api.b6.KeysetHandle.e(arg1);
        return arg1;
    }

    /** q(Lo6/I$c;)Lj6/o; */
    public static Object q(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o6.Keyset$c) arg1).b0();
                    o1 = ((api.o6.Keyset$c) arg1).c0();
                    o2 = api.o6.OutputPrefixType.RAW;
                    if (o1 != o2) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.java.lang.Integer.valueOf(i0);
                case 3:
                    try {
                        o1 = ((api.o6.Keyset$c) arg1).a0();
                        o1 = ((api.o6.KeyData) o1).b0();
                        o2 = ((api.o6.Keyset$c) arg1).a0();
                        o2 = ((api.o6.KeyData) o2).c0();
                        o3 = ((api.o6.Keyset$c) arg1).a0();
                        o3 = ((api.o6.KeyData) o3).a0();
                        arg1 = ((api.o6.Keyset$c) arg1).c0();
                        arg1 = api.j6.ProtoKeySerialization.b(o1, o2, o3, arg1, o0);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    arg1 = caughtError;
                    o0 = api.j6.TinkBugException.$allocate();
                    o1 = "Creating a protokey serialization failed";
                    ((api.j6.TinkBugException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** g(Lb6/g;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.b6.Registry.c(arg1, arg2);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** h()Lo6/I; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b6.KeysetHandle) self).a;
        return o0;
    }

    /** i()Lo6/J; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b6.KeysetHandle) self).a;
        o0 = api.b6.Util.b(o0);
        return o0;
    }

    /** k(Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b6.Registry.d(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.b6.KeysetHandle) self).l(arg1, o0);
                    return arg1;
                case 2:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No wrapper found for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.GeneralSecurityException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** l(Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b6.KeysetHandle) self).a;
                    api.b6.Util.d(o0);
                    o0 = api.b6.PrimitiveSet.j(arg2);
                    o1 = ((api.b6.KeysetHandle) self).c;
                    ((api.b6.PrimitiveSet$b) o0).e(o1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.b6.KeysetHandle) self).p();
                    if (i1 >= i2) { block = 10; continue; }
                case 2:
                    o2 = ((api.b6.KeysetHandle) self).a;
                    o2 = ((api.o6.Keyset) o2).a0(i1);
                    o3 = ((api.o6.Keyset$c) o2).d0();
                    o4 = api.o6.KeyStatusType.ENABLED;
                    i3 = ((api.java.lang.Object) o3).$equals(o4);
                    if (i3 == 0) { block = 9; continue; }
                case 3:
                    o3 = api.b6.KeysetHandle.j(o2, arg2);
                    o4 = ((api.b6.KeysetHandle) self).b;
                    o4 = ((api.java.util.List) o4).get(i1);
                    if (o4 == null) { block = 5; continue; }
                case 4:
                    o4 = ((api.b6.KeysetHandle) self).b;
                    o4 = ((api.java.util.List) o4).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.b6.KeysetHandle$b.class);
                    o4 = ((api.b6.KeysetHandle$b) o4).a();
                    o4 = ((api.b6.KeysetHandle) self).g(o4, arg2);
                    block = 6; continue;
                case 5:
                    i4 = 0;
                    o4 = null;
                case 6:
                    i5 = ((api.o6.Keyset$c) o2).b0();
                    o6 = ((api.b6.KeysetHandle) self).a;
                    i6 = ((api.o6.Keyset) o6).d0();
                    if (i5 != i6) { block = 8; continue; }
                case 7:
                    ((api.b6.PrimitiveSet$b) o0).b(o4, o3, o2);
                    block = 9; continue;
                case 8:
                    ((api.b6.PrimitiveSet$b) o0).a(o4, o3, o2);
                case 9:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 10:
                    arg2 = ((api.b6.PrimitiveSet$b) o0).d();
                    arg1 = api.b6.Registry.o(arg2, arg1);
                    return arg1;
            }
        }
    }

    /** p()I */
    public static int p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.b6.KeysetHandle) self).a;
        i0 = ((api.o6.Keyset) o0).b0();
        return i0;
    }

    /** r(Lb6/q;Lb6/a;)V */
    public static void r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new byte[i0];
        ((api.b6.KeysetHandle) self).s(arg1, arg2, o0);
        return;
    }

    /** s(Lb6/q;Lb6/a;[B)V */
    public static void s(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.b6.KeysetHandle) self).a;
        arg2 = api.b6.KeysetHandle.d(o0, arg2, arg3);
        ((api.b6.KeysetWriter) arg1).a(arg2);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b6.KeysetHandle) self).i();
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).$toString();
        return o0;
    }
}
