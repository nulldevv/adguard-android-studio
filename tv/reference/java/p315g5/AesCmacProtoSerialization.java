package p315g5;

import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p212X4.Key2;
import p212X4.SecretKeyAccess;
import p221Y4.C1893j;
import p221Y4.C1894k;
import p221Y4.C1895l;
import p305f5.KeyParser2;
import p305f5.KeySerializer;
import p305f5.MutableSerializationRegistry;
import p305f5.ParametersParser;
import p305f5.ParametersSerializer;
import p305f5.ProtoKeySerialization;
import p305f5.ProtoParametersSerialization;
import p305f5.Serialization2;
import p305f5.Util3;
import p355k5.AesCmacKey2;
import p355k5.OutputPrefixType;
import p385n5.Bytes2;
import p385n5.SecretBytes;

/* JADX INFO: renamed from: g5.f, reason: use source file name */
/* JADX INFO: compiled from: AesCmacProtoSerialization.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesCmacProtoSerialization {

    /* JADX INFO: renamed from: a */
    public static final Bytes2 f13444a;

    /* JADX INFO: renamed from: b */
    public static final ParametersSerializer<AesCmacParameters, ProtoParametersSerialization> f13445b;

    /* JADX INFO: renamed from: c */
    public static final ParametersParser<ProtoParametersSerialization> f13446c;

    /* JADX INFO: renamed from: d */
    public static final KeySerializer<AesCmacKey, ProtoKeySerialization> f13447d;

    /* JADX INFO: renamed from: e */
    public static final KeyParser2<ProtoKeySerialization> f13448e;

    /* JADX INFO: renamed from: g5.f$a */
    /* JADX INFO: compiled from: AesCmacProtoSerialization.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13449a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f13449a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13449a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13449a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13449a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        Bytes2 bytes2M14923e = Util3.m14923e("type.googleapis.com/google.crypto.tink.AesCmacKey");
        f13444a = bytes2M14923e;
        f13445b = ParametersSerializer.m14878a(new C1893j(), AesCmacParameters.class, ProtoParametersSerialization.class);
        f13446c = ParametersParser.m14875a(new C1894k(), bytes2M14923e, ProtoParametersSerialization.class);
        f13447d = KeySerializer.m14844a(new C1895l(), AesCmacKey.class, ProtoKeySerialization.class);
        f13448e = KeyParser2.m14840a(new KeyParser2.b() { // from class: g5.e
            @Override // p305f5.KeyParser2.b
            /* JADX INFO: renamed from: a */
            public final Key2 mo8109a(Serialization2 serialization2, SecretKeyAccess secretKeyAccess) {
                return AesCmacProtoSerialization.m15132b((ProtoKeySerialization) serialization2, secretKeyAccess);
            }
        }, bytes2M14923e, ProtoKeySerialization.class);
    }

    /* JADX INFO: renamed from: b */
    public static AesCmacKey m15132b(ProtoKeySerialization protoKeySerialization, @Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.m14902f().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacParameters.parseParameters");
        }
        try {
            AesCmacKey2 aesCmacKey2M19468d0 = AesCmacKey2.m19468d0(protoKeySerialization.m14903g(), ExtensionRegistryLite.m13692b());
            if (aesCmacKey2M19468d0.m19471b0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return AesCmacKey.m15100c().m15108e(AesCmacParameters.m15121a().m15128b(aesCmacKey2M19468d0.m19469Z().size()).m15129c(aesCmacKey2M19468d0.m19470a0().m19493Y()).m15130d(m15135e(protoKeySerialization.m14901e())).m15127a()).m15106c(SecretBytes.m21873a(aesCmacKey2M19468d0.m19469Z().m13336w(), SecretKeyAccess.m7665b(secretKeyAccess))).m15107d(protoKeySerialization.m14899c()).m15104a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing AesCmacKey failed");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m15133c() {
        m15134d(MutableSerializationRegistry.m14867a());
    }

    /* JADX INFO: renamed from: d */
    public static void m15134d(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m14874h(f13445b);
        mutableSerializationRegistry.m14873g(f13446c);
        mutableSerializationRegistry.m14872f(f13447d);
        mutableSerializationRegistry.m14871e(f13448e);
    }

    /* JADX INFO: renamed from: e */
    public static AesCmacParameters.c m15135e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i9 = a.f13449a[outputPrefixType.ordinal()];
        if (i9 == 1) {
            return AesCmacParameters.c.f13439b;
        }
        if (i9 == 2) {
            return AesCmacParameters.c.f13440c;
        }
        if (i9 == 3) {
            return AesCmacParameters.c.f13441d;
        }
        if (i9 == 4) {
            return AesCmacParameters.c.f13442e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
