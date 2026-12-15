package lowered.k6;

/** AesCmacProtoSerialization.java (k6.f) */
public final class AesCmacProtoSerialization {
    /** Lr6/a; */
    public static Object a;
    /** Lj6/k; */
    public static Object b;
    /** Lj6/j; */
    public static Object c;
    /** Lj6/c; */
    public static Object d;
    /** Lj6/b; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "type.googleapis.com/google.crypto.tink.AesCmacKey";
        o0 = api.j6.Util.e(o0);
        api.k6.AesCmacProtoSerialization.a = o0;
        o1 = api.c6.j.$allocate();
        ((api.c6.j) o1).$init();
        o2 = api.k6.AesCmacParameters.class;
        o3 = api.j6.ProtoParametersSerialization.class;
        o1 = api.j6.ParametersSerializer.a(o1, o2, o3);
        api.k6.AesCmacProtoSerialization.b = o1;
        o1 = api.c6.k.$allocate();
        ((api.c6.k) o1).$init();
        o1 = api.j6.ParametersParser.a(o1, o0, o3);
        api.k6.AesCmacProtoSerialization.c = o1;
        o1 = api.c6.l.$allocate();
        ((api.c6.l) o1).$init();
        o2 = api.k6.AesCmacKey.class;
        o3 = api.j6.ProtoKeySerialization.class;
        o1 = api.j6.KeySerializer.a(o1, o2, o3);
        api.k6.AesCmacProtoSerialization.d = o1;
        o1 = api.k6.e.$allocate();
        ((api.k6.e) o1).$init();
        o0 = api.j6.KeyParser.a(o1, o0, o3);
        api.k6.AesCmacProtoSerialization.e = o0;
        return;
    }

    /** a(Lj6/o;Lb6/y;)Lk6/a; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = api.k6.AesCmacProtoSerialization.b(arg1, arg2);
        return arg1;
    }

    /** b(Lj6/o;Lb6/y;)Lk6/a; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j6.ProtoKeySerialization) arg1).f();
                    o1 = "type.googleapis.com/google.crypto.tink.AesCmacKey";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    try {
                        o0 = ((api.j6.ProtoKeySerialization) arg1).g();
                        o1 = api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.b();
                        o0 = api.o6.AesCmacKey.d0(o0, o1);
                        i1 = ((api.o6.AesCmacKey) o0).b0();
                        if (i1 != 0) { block = 3; continue; }
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.k6.AesCmacParameters.a();
                        o2 = ((api.o6.AesCmacKey) o0).Z();
                        i2 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) o2).size();
                        o1 = ((api.k6.AesCmacParameters$b) o1).b(i2);
                        o2 = ((api.o6.AesCmacKey) o0).a0();
                        i2 = ((api.o6.AesCmacParams) o2).Y();
                        o1 = ((api.k6.AesCmacParameters$b) o1).c(i2);
                        o2 = ((api.j6.ProtoKeySerialization) arg1).e();
                        o2 = api.k6.AesCmacProtoSerialization.e(o2);
                        o1 = ((api.k6.AesCmacParameters$b) o1).d(o2);
                        o1 = ((api.k6.AesCmacParameters$b) o1).a();
                        o2 = api.k6.AesCmacKey.c();
                        o1 = ((api.k6.AesCmacKey$b) o2).e(o1);
                        o0 = ((api.o6.AesCmacKey) o0).Z();
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) o0).w();
                        arg2 = api.b6.SecretKeyAccess.b(arg2);
                        arg2 = api.r6.SecretBytes.a(o0, arg2);
                        arg2 = ((api.k6.AesCmacKey$b) o1).c(arg2);
                        arg1 = ((api.j6.ProtoKeySerialization) arg1).c();
                        arg1 = ((api.k6.AesCmacKey$b) arg2).d(arg1);
                        arg1 = ((api.k6.AesCmacKey$b) arg1).a();
                        return arg1;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        arg1 = api.java.security.GeneralSecurityException.$allocate();
                        arg2 = "Only version 0 keys are accepted";
                        ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                        throw (Throwable) arg1;
                    } catch (caught.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "Parsing AesCmacKey failed";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Wrong type URL in call to AesCmacParameters.parseParameters";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c()V */
    public static void c() throws Throwable {
        Object o0 = null;
        o0 = api.j6.MutableSerializationRegistry.a();
        api.k6.AesCmacProtoSerialization.d(o0);
        return;
    }

    /** d(Lj6/i;)V */
    public static void d(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.k6.AesCmacProtoSerialization.b;
        ((api.j6.MutableSerializationRegistry) arg1).h(o0);
        o0 = api.k6.AesCmacProtoSerialization.c;
        ((api.j6.MutableSerializationRegistry) arg1).g(o0);
        o0 = api.k6.AesCmacProtoSerialization.d;
        ((api.j6.MutableSerializationRegistry) arg1).f(o0);
        o0 = api.k6.AesCmacProtoSerialization.e;
        ((api.j6.MutableSerializationRegistry) arg1).e(o0);
        return;
    }

    /** e(Lo6/O;)Lk6/d$c; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k6.AesCmacProtoSerialization$a.a;
                    i1 = ((api.java.lang.Enum) arg1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 8; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 4;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    arg1 = api.k6.AesCmacParameters$c.e;
                    return arg1;
                case 5:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unable to parse OutputPrefixType: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    iA0 = ((api.o6.OutputPrefixType) arg1).getNumber();
                    ((api.java.lang.StringBuilder) o1).append(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.GeneralSecurityException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 6:
                    arg1 = api.k6.AesCmacParameters$c.d;
                    return arg1;
                case 7:
                    arg1 = api.k6.AesCmacParameters$c.c;
                    return arg1;
                case 8:
                    arg1 = api.k6.AesCmacParameters$c.b;
                    return arg1;
            }
        }
    }
}
