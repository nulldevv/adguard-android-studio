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
import p432o6.AesEaxKey2;
import p432o6.OutputPrefixType;
import p465r6.Bytes2;
import p465r6.SecretBytes;

/* JADX INFO: renamed from: c6.n, reason: use source file name */
/* JADX INFO: compiled from: AesEaxProtoSerialization.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesEaxProtoSerialization {

    /* JADX INFO: renamed from: a */
    public static final Bytes2 f14834a;

    /* JADX INFO: renamed from: b */
    public static final ParametersSerializer<AesEaxParameters, ProtoParametersSerialization> f14835b;

    /* JADX INFO: renamed from: c */
    public static final ParametersParser<ProtoParametersSerialization> f14836c;

    /* JADX INFO: renamed from: d */
    public static final KeySerializer<AesEaxKey, ProtoKeySerialization> f14837d;

    /* JADX INFO: renamed from: e */
    public static final KeyParser2<ProtoKeySerialization> f14838e;

    /* JADX INFO: renamed from: c6.n$a */
    /* JADX INFO: compiled from: AesEaxProtoSerialization.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14839a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f14839a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14839a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14839a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14839a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        Bytes2 bytes2M33153e = Util4.m33153e("type.googleapis.com/google.crypto.tink.AesEaxKey");
        f14834a = bytes2M33153e;
        f14835b = ParametersSerializer.m33108a(new C4313j(), AesEaxParameters.class, ProtoParametersSerialization.class);
        f14836c = ParametersParser.m33105a(new C4314k(), bytes2M33153e, ProtoParametersSerialization.class);
        f14837d = KeySerializer.m33074a(new C4315l(), AesEaxKey.class, ProtoKeySerialization.class);
        f14838e = KeyParser2.m33070a(new KeyParser2.b() { // from class: c6.m
            @Override // p377j6.KeyParser2.b
            /* JADX INFO: renamed from: a */
            public final Key2 mo16205a(Serialization2 serialization2, SecretKeyAccess secretKeyAccess) {
                return AesEaxProtoSerialization.m16309b((ProtoKeySerialization) serialization2, secretKeyAccess);
            }
        }, bytes2M33153e, ProtoKeySerialization.class);
    }

    /* JADX INFO: renamed from: b */
    public static AesEaxKey m16309b(ProtoKeySerialization protoKeySerialization, @Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.m33132f().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesEaxParameters.parseParameters");
        }
        try {
            AesEaxKey2 aesEaxKey2M36641d0 = AesEaxKey2.m36641d0(protoKeySerialization.m33133g(), ExtensionRegistryLite.m25671b());
            if (aesEaxKey2M36641d0.m36646b0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return AesEaxKey.m16281a().m16286e(AesEaxParameters.m16297a().m16305c(aesEaxKey2M36641d0.m36644Z().size()).m16304b(aesEaxKey2M36641d0.m36645a0().m36667Y()).m16306d(16).m16307e(m16312e(protoKeySerialization.m33131e())).m16303a()).m16285d(SecretBytes.m37776a(aesEaxKey2M36641d0.m36644Z().m25315w(), SecretKeyAccess.m15673b(secretKeyAccess))).m16284c(protoKeySerialization.m33129c()).m16282a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesEaxcKey failed");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m16310c() {
        m16311d(MutableSerializationRegistry.m33097a());
    }

    /* JADX INFO: renamed from: d */
    public static void m16311d(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m33104h(f14835b);
        mutableSerializationRegistry.m33103g(f14836c);
        mutableSerializationRegistry.m33102f(f14837d);
        mutableSerializationRegistry.m33101e(f14838e);
    }

    /* JADX INFO: renamed from: e */
    public static AesEaxParameters.c m16312e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f14839a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return AesEaxParameters.c.f14830b;
        }
        if (i10 == 2 || i10 == 3) {
            return AesEaxParameters.c.f14831c;
        }
        if (i10 == 4) {
            return AesEaxParameters.c.f14832d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
