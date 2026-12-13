package p221Y4;

import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p212X4.Key2;
import p212X4.SecretKeyAccess;
import p305f5.KeyParser2;
import p305f5.KeySerializer;
import p305f5.MutableSerializationRegistry;
import p305f5.ParametersParser;
import p305f5.ParametersSerializer;
import p305f5.ProtoKeySerialization;
import p305f5.ProtoParametersSerialization;
import p305f5.Serialization2;
import p305f5.Util3;
import p355k5.AesEaxKey2;
import p355k5.OutputPrefixType;
import p385n5.Bytes2;
import p385n5.SecretBytes;

/* JADX INFO: renamed from: Y4.n, reason: use source file name */
/* JADX INFO: compiled from: AesEaxProtoSerialization.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesEaxProtoSerialization {

    /* JADX INFO: renamed from: a */
    public static final Bytes2 f6594a;

    /* JADX INFO: renamed from: b */
    public static final ParametersSerializer<AesEaxParameters, ProtoParametersSerialization> f6595b;

    /* JADX INFO: renamed from: c */
    public static final ParametersParser<ProtoParametersSerialization> f6596c;

    /* JADX INFO: renamed from: d */
    public static final KeySerializer<AesEaxKey, ProtoKeySerialization> f6597d;

    /* JADX INFO: renamed from: e */
    public static final KeyParser2<ProtoKeySerialization> f6598e;

    /* JADX INFO: renamed from: Y4.n$a */
    /* JADX INFO: compiled from: AesEaxProtoSerialization.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6599a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f6599a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6599a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6599a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6599a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        Bytes2 bytes2M14923e = Util3.m14923e("type.googleapis.com/google.crypto.tink.AesEaxKey");
        f6594a = bytes2M14923e;
        f6595b = ParametersSerializer.m14878a(new C1893j(), AesEaxParameters.class, ProtoParametersSerialization.class);
        f6596c = ParametersParser.m14875a(new C1894k(), bytes2M14923e, ProtoParametersSerialization.class);
        f6597d = KeySerializer.m14844a(new C1895l(), AesEaxKey.class, ProtoKeySerialization.class);
        f6598e = KeyParser2.m14840a(new KeyParser2.b() { // from class: Y4.m
            @Override // p305f5.KeyParser2.b
            /* JADX INFO: renamed from: a */
            public final Key2 mo8109a(Serialization2 serialization2, SecretKeyAccess secretKeyAccess) {
                return AesEaxProtoSerialization.m8213b((ProtoKeySerialization) serialization2, secretKeyAccess);
            }
        }, bytes2M14923e, ProtoKeySerialization.class);
    }

    /* JADX INFO: renamed from: b */
    public static AesEaxKey m8213b(ProtoKeySerialization protoKeySerialization, @Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.m14902f().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesEaxParameters.parseParameters");
        }
        try {
            AesEaxKey2 aesEaxKey2M19607d0 = AesEaxKey2.m19607d0(protoKeySerialization.m14903g(), ExtensionRegistryLite.m13692b());
            if (aesEaxKey2M19607d0.m19612b0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return AesEaxKey.m8185a().m8190e(AesEaxParameters.m8201a().m8209c(aesEaxKey2M19607d0.m19610Z().size()).m8208b(aesEaxKey2M19607d0.m19611a0().m19633Y()).m8210d(16).m8211e(m8216e(protoKeySerialization.m14901e())).m8207a()).m8189d(SecretBytes.m21873a(aesEaxKey2M19607d0.m19610Z().m13336w(), SecretKeyAccess.m7665b(secretKeyAccess))).m8188c(protoKeySerialization.m14899c()).m8186a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesEaxcKey failed");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m8214c() {
        m8215d(MutableSerializationRegistry.m14867a());
    }

    /* JADX INFO: renamed from: d */
    public static void m8215d(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m14874h(f6595b);
        mutableSerializationRegistry.m14873g(f6596c);
        mutableSerializationRegistry.m14872f(f6597d);
        mutableSerializationRegistry.m14871e(f6598e);
    }

    /* JADX INFO: renamed from: e */
    public static AesEaxParameters.c m8216e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i9 = a.f6599a[outputPrefixType.ordinal()];
        if (i9 == 1) {
            return AesEaxParameters.c.f6590b;
        }
        if (i9 == 2 || i9 == 3) {
            return AesEaxParameters.c.f6591c;
        }
        if (i9 == 4) {
            return AesEaxParameters.c.f6592d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
