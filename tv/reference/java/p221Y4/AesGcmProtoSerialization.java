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
import p355k5.AesGcmKey2;
import p355k5.OutputPrefixType;
import p385n5.Bytes2;
import p385n5.SecretBytes;

/* JADX INFO: renamed from: Y4.s, reason: use source file name */
/* JADX INFO: compiled from: AesGcmProtoSerialization.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesGcmProtoSerialization {

    /* JADX INFO: renamed from: a */
    public static final Bytes2 f6620a;

    /* JADX INFO: renamed from: b */
    public static final ParametersSerializer<AesGcmParameters, ProtoParametersSerialization> f6621b;

    /* JADX INFO: renamed from: c */
    public static final ParametersParser<ProtoParametersSerialization> f6622c;

    /* JADX INFO: renamed from: d */
    public static final KeySerializer<AesGcmKey, ProtoKeySerialization> f6623d;

    /* JADX INFO: renamed from: e */
    public static final KeyParser2<ProtoKeySerialization> f6624e;

    /* JADX INFO: renamed from: Y4.s$a */
    /* JADX INFO: compiled from: AesGcmProtoSerialization.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6625a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f6625a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6625a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6625a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6625a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        Bytes2 bytes2M14923e = Util3.m14923e("type.googleapis.com/google.crypto.tink.AesGcmKey");
        f6620a = bytes2M14923e;
        f6621b = ParametersSerializer.m14878a(new C1893j(), AesGcmParameters.class, ProtoParametersSerialization.class);
        f6622c = ParametersParser.m14875a(new C1894k(), bytes2M14923e, ProtoParametersSerialization.class);
        f6623d = KeySerializer.m14844a(new C1895l(), AesGcmKey.class, ProtoKeySerialization.class);
        f6624e = KeyParser2.m14840a(new KeyParser2.b() { // from class: Y4.r
            @Override // p305f5.KeyParser2.b
            /* JADX INFO: renamed from: a */
            public final Key2 mo8109a(Serialization2 serialization2, SecretKeyAccess secretKeyAccess) {
                return AesGcmProtoSerialization.m8245b((ProtoKeySerialization) serialization2, secretKeyAccess);
            }
        }, bytes2M14923e, ProtoKeySerialization.class);
    }

    /* JADX INFO: renamed from: b */
    public static AesGcmKey m8245b(ProtoKeySerialization protoKeySerialization, @Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.m14902f().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmParameters.parseParameters");
        }
        try {
            AesGcmKey2 aesGcmKey2M19680b0 = AesGcmKey2.m19680b0(protoKeySerialization.m14903g(), ExtensionRegistryLite.m13692b());
            if (aesGcmKey2M19680b0.m19684Z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return AesGcmKey.m8217a().m8222e(AesGcmParameters.m8233a().m8241c(aesGcmKey2M19680b0.m19683Y().size()).m8240b(12).m8242d(16).m8243e(m8248e(protoKeySerialization.m14901e())).m8239a()).m8221d(SecretBytes.m21873a(aesGcmKey2M19680b0.m19683Y().m13336w(), SecretKeyAccess.m7665b(secretKeyAccess))).m8220c(protoKeySerialization.m14899c()).m8218a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesGcmKey failed");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m8246c() {
        m8247d(MutableSerializationRegistry.m14867a());
    }

    /* JADX INFO: renamed from: d */
    public static void m8247d(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m14874h(f6621b);
        mutableSerializationRegistry.m14873g(f6622c);
        mutableSerializationRegistry.m14872f(f6623d);
        mutableSerializationRegistry.m14871e(f6624e);
    }

    /* JADX INFO: renamed from: e */
    public static AesGcmParameters.c m8248e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i9 = a.f6625a[outputPrefixType.ordinal()];
        if (i9 == 1) {
            return AesGcmParameters.c.f6616b;
        }
        if (i9 == 2 || i9 == 3) {
            return AesGcmParameters.c.f6617c;
        }
        if (i9 == 4) {
            return AesGcmParameters.c.f6618d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
