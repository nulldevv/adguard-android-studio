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
import p355k5.HashType;
import p355k5.HmacKey2;
import p355k5.OutputPrefixType;
import p385n5.Bytes2;
import p385n5.SecretBytes;

/* JADX INFO: renamed from: g5.n, reason: use source file name */
/* JADX INFO: compiled from: HmacProtoSerialization.java */
/* JADX INFO: loaded from: classes2.dex */
public final class HmacProtoSerialization {

    /* JADX INFO: renamed from: a */
    public static final Bytes2 f13481a;

    /* JADX INFO: renamed from: b */
    public static final ParametersSerializer<HmacParameters, ProtoParametersSerialization> f13482b;

    /* JADX INFO: renamed from: c */
    public static final ParametersParser<ProtoParametersSerialization> f13483c;

    /* JADX INFO: renamed from: d */
    public static final KeySerializer<HmacKey, ProtoKeySerialization> f13484d;

    /* JADX INFO: renamed from: e */
    public static final KeyParser2<ProtoKeySerialization> f13485e;

    /* JADX INFO: renamed from: g5.n$a */
    /* JADX INFO: compiled from: HmacProtoSerialization.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13486a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f13487b;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f13487b = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13487b[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13487b[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13487b[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[HashType.values().length];
            f13486a = iArr2;
            try {
                iArr2[HashType.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13486a[HashType.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13486a[HashType.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13486a[HashType.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13486a[HashType.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static {
        Bytes2 bytes2M14923e = Util3.m14923e("type.googleapis.com/google.crypto.tink.HmacKey");
        f13481a = bytes2M14923e;
        f13482b = ParametersSerializer.m14878a(new C1893j(), HmacParameters.class, ProtoParametersSerialization.class);
        f13483c = ParametersParser.m14875a(new C1894k(), bytes2M14923e, ProtoParametersSerialization.class);
        f13484d = KeySerializer.m14844a(new C1895l(), HmacKey.class, ProtoKeySerialization.class);
        f13485e = KeyParser2.m14840a(new KeyParser2.b() { // from class: g5.m
            @Override // p305f5.KeyParser2.b
            /* JADX INFO: renamed from: a */
            public final Key2 mo8109a(Serialization2 serialization2, SecretKeyAccess secretKeyAccess) {
                return HmacProtoSerialization.m15171b((ProtoKeySerialization) serialization2, secretKeyAccess);
            }
        }, bytes2M14923e, ProtoKeySerialization.class);
    }

    /* JADX INFO: renamed from: b */
    public static HmacKey m15171b(ProtoKeySerialization protoKeySerialization, @Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.m14902f().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
        }
        try {
            HmacKey2 hmacKey2M19286e0 = HmacKey2.m19286e0(protoKeySerialization.m14903g(), ExtensionRegistryLite.m13692b());
            if (hmacKey2M19286e0.m19291c0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return HmacKey.m15138c().m15144e(HmacParameters.m15157a().m15167c(hmacKey2M19286e0.m19289a0().size()).m15168d(hmacKey2M19286e0.m19290b0().m19315a0()).m15166b(m15174e(hmacKey2M19286e0.m19290b0().m19314Z())).m15169e(m15175f(protoKeySerialization.m14901e())).m15165a()).m15143d(SecretBytes.m21873a(hmacKey2M19286e0.m19289a0().m13336w(), SecretKeyAccess.m7665b(secretKeyAccess))).m15142c(protoKeySerialization.m14899c()).m15140a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing HmacKey failed");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m15172c() {
        m15173d(MutableSerializationRegistry.m14867a());
    }

    /* JADX INFO: renamed from: d */
    public static void m15173d(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m14874h(f13482b);
        mutableSerializationRegistry.m14873g(f13483c);
        mutableSerializationRegistry.m14872f(f13484d);
        mutableSerializationRegistry.m14871e(f13485e);
    }

    /* JADX INFO: renamed from: e */
    public static HmacParameters.c m15174e(HashType hashType) throws GeneralSecurityException {
        int i9 = a.f13486a[hashType.ordinal()];
        if (i9 == 1) {
            return HmacParameters.c.f13470b;
        }
        if (i9 == 2) {
            return HmacParameters.c.f13471c;
        }
        if (i9 == 3) {
            return HmacParameters.c.f13472d;
        }
        if (i9 == 4) {
            return HmacParameters.c.f13473e;
        }
        if (i9 == 5) {
            return HmacParameters.c.f13474f;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + hashType.getNumber());
    }

    /* JADX INFO: renamed from: f */
    public static HmacParameters.d m15175f(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i9 = a.f13487b[outputPrefixType.ordinal()];
        if (i9 == 1) {
            return HmacParameters.d.f13476b;
        }
        if (i9 == 2) {
            return HmacParameters.d.f13477c;
        }
        if (i9 == 3) {
            return HmacParameters.d.f13478d;
        }
        if (i9 == 4) {
            return HmacParameters.d.f13479e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
