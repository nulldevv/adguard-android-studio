package p293c6;

import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p282b6.Key2;
import p282b6.SecretKeyAccess;
import p377j6.KeyParser2;
import p377j6.KeySerializer;
import p377j6.MutableSerializationRegistry;
import p377j6.ParametersParser;
import p377j6.ParametersSerializer;
import p377j6.ProtoKeySerialization;
import p377j6.ProtoParametersSerialization;
import p377j6.Serialization2;
import p377j6.Util4;
import p432o6.AesGcmSivKey2;
import p432o6.OutputPrefixType;
import p465r6.Bytes2;
import p465r6.SecretBytes;

/* JADX INFO: renamed from: c6.x, reason: use source file name */
/* JADX INFO: compiled from: AesGcmSivProtoSerialization.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesGcmSivProtoSerialization {

    /* JADX INFO: renamed from: a */
    public static final Bytes2 f14882a;

    /* JADX INFO: renamed from: b */
    public static final ParametersSerializer<AesGcmSivParameters, ProtoParametersSerialization> f14883b;

    /* JADX INFO: renamed from: c */
    public static final ParametersParser<ProtoParametersSerialization> f14884c;

    /* JADX INFO: renamed from: d */
    public static final KeySerializer<AesGcmSivKey, ProtoKeySerialization> f14885d;

    /* JADX INFO: renamed from: e */
    public static final KeyParser2<ProtoKeySerialization> f14886e;

    /* JADX INFO: renamed from: c6.x$a */
    /* JADX INFO: compiled from: AesGcmSivProtoSerialization.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14887a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f14887a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14887a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14887a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14887a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        Bytes2 bytes2M33153e = Util4.m33153e("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        f14882a = bytes2M33153e;
        f14883b = ParametersSerializer.m33108a(new C4313j(), AesGcmSivParameters.class, ProtoParametersSerialization.class);
        f14884c = ParametersParser.m33105a(new C4314k(), bytes2M33153e, ProtoParametersSerialization.class);
        f14885d = KeySerializer.m33074a(new C4315l(), AesGcmSivKey.class, ProtoKeySerialization.class);
        f14886e = KeyParser2.m33070a(new KeyParser2.b() { // from class: c6.w
            @Override // p377j6.KeyParser2.b
            /* JADX INFO: renamed from: a */
            public final Key2 mo16205a(Serialization2 serialization2, SecretKeyAccess secretKeyAccess) {
                return AesGcmSivProtoSerialization.m16370b((ProtoKeySerialization) serialization2, secretKeyAccess);
            }
        }, bytes2M33153e, ProtoKeySerialization.class);
    }

    /* JADX INFO: renamed from: b */
    public static AesGcmSivKey m16370b(ProtoKeySerialization protoKeySerialization, @Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.m33132f().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivParameters.parseParameters");
        }
        try {
            AesGcmSivKey2 aesGcmSivKey2M36732b0 = AesGcmSivKey2.m36732b0(protoKeySerialization.m33133g(), ExtensionRegistryLite.m25671b());
            if (aesGcmSivKey2M36732b0.m36736Z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return AesGcmSivKey.m16345a().m16350e(AesGcmSivParameters.m16362a().m16367b(aesGcmSivKey2M36732b0.m36735Y().size()).m16368c(m16373e(protoKeySerialization.m33131e())).m16366a()).m16349d(SecretBytes.m37776a(aesGcmSivKey2M36732b0.m36735Y().m25315w(), SecretKeyAccess.m15673b(secretKeyAccess))).m16348c(protoKeySerialization.m33129c()).m16346a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m16371c() {
        m16372d(MutableSerializationRegistry.m33097a());
    }

    /* JADX INFO: renamed from: d */
    public static void m16372d(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m33104h(f14883b);
        mutableSerializationRegistry.m33103g(f14884c);
        mutableSerializationRegistry.m33102f(f14885d);
        mutableSerializationRegistry.m33101e(f14886e);
    }

    /* JADX INFO: renamed from: e */
    public static AesGcmSivParameters.c m16373e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f14887a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return AesGcmSivParameters.c.f14878b;
        }
        if (i10 == 2 || i10 == 3) {
            return AesGcmSivParameters.c.f14879c;
        }
        if (i10 == 4) {
            return AesGcmSivParameters.c.f14880d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
