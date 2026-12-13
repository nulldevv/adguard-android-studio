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
import p355k5.AesGcmSivKey2;
import p355k5.OutputPrefixType;
import p385n5.Bytes2;
import p385n5.SecretBytes;

/* JADX INFO: renamed from: Y4.x, reason: use source file name */
/* JADX INFO: compiled from: AesGcmSivProtoSerialization.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesGcmSivProtoSerialization {

    /* JADX INFO: renamed from: a */
    public static final Bytes2 f6642a;

    /* JADX INFO: renamed from: b */
    public static final ParametersSerializer<AesGcmSivParameters, ProtoParametersSerialization> f6643b;

    /* JADX INFO: renamed from: c */
    public static final ParametersParser<ProtoParametersSerialization> f6644c;

    /* JADX INFO: renamed from: d */
    public static final KeySerializer<AesGcmSivKey, ProtoKeySerialization> f6645d;

    /* JADX INFO: renamed from: e */
    public static final KeyParser2<ProtoKeySerialization> f6646e;

    /* JADX INFO: renamed from: Y4.x$a */
    /* JADX INFO: compiled from: AesGcmSivProtoSerialization.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6647a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f6647a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6647a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6647a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6647a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        Bytes2 bytes2M14923e = Util3.m14923e("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        f6642a = bytes2M14923e;
        f6643b = ParametersSerializer.m14878a(new C1893j(), AesGcmSivParameters.class, ProtoParametersSerialization.class);
        f6644c = ParametersParser.m14875a(new C1894k(), bytes2M14923e, ProtoParametersSerialization.class);
        f6645d = KeySerializer.m14844a(new C1895l(), AesGcmSivKey.class, ProtoKeySerialization.class);
        f6646e = KeyParser2.m14840a(new KeyParser2.b() { // from class: Y4.w
            @Override // p305f5.KeyParser2.b
            /* JADX INFO: renamed from: a */
            public final Key2 mo8109a(Serialization2 serialization2, SecretKeyAccess secretKeyAccess) {
                return AesGcmSivProtoSerialization.m8274b((ProtoKeySerialization) serialization2, secretKeyAccess);
            }
        }, bytes2M14923e, ProtoKeySerialization.class);
    }

    /* JADX INFO: renamed from: b */
    public static AesGcmSivKey m8274b(ProtoKeySerialization protoKeySerialization, @Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.m14902f().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivParameters.parseParameters");
        }
        try {
            AesGcmSivKey2 aesGcmSivKey2M19698b0 = AesGcmSivKey2.m19698b0(protoKeySerialization.m14903g(), ExtensionRegistryLite.m13692b());
            if (aesGcmSivKey2M19698b0.m19702Z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return AesGcmSivKey.m8249a().m8254e(AesGcmSivParameters.m8266a().m8271b(aesGcmSivKey2M19698b0.m19701Y().size()).m8272c(m8277e(protoKeySerialization.m14901e())).m8270a()).m8253d(SecretBytes.m21873a(aesGcmSivKey2M19698b0.m19701Y().m13336w(), SecretKeyAccess.m7665b(secretKeyAccess))).m8252c(protoKeySerialization.m14899c()).m8250a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m8275c() {
        m8276d(MutableSerializationRegistry.m14867a());
    }

    /* JADX INFO: renamed from: d */
    public static void m8276d(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m14874h(f6643b);
        mutableSerializationRegistry.m14873g(f6644c);
        mutableSerializationRegistry.m14872f(f6645d);
        mutableSerializationRegistry.m14871e(f6646e);
    }

    /* JADX INFO: renamed from: e */
    public static AesGcmSivParameters.c m8277e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i9 = a.f6647a[outputPrefixType.ordinal()];
        if (i9 == 1) {
            return AesGcmSivParameters.c.f6638b;
        }
        if (i9 == 2 || i9 == 3) {
            return AesGcmSivParameters.c.f6639c;
        }
        if (i9 == 4) {
            return AesGcmSivParameters.c.f6640d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
