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
import p432o6.AesGcmKey2;
import p432o6.OutputPrefixType;
import p465r6.Bytes2;
import p465r6.SecretBytes;

/* JADX INFO: renamed from: c6.s, reason: use source file name */
/* JADX INFO: compiled from: AesGcmProtoSerialization.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesGcmProtoSerialization {

    /* JADX INFO: renamed from: a */
    public static final Bytes2 f14860a;

    /* JADX INFO: renamed from: b */
    public static final ParametersSerializer<AesGcmParameters, ProtoParametersSerialization> f14861b;

    /* JADX INFO: renamed from: c */
    public static final ParametersParser<ProtoParametersSerialization> f14862c;

    /* JADX INFO: renamed from: d */
    public static final KeySerializer<AesGcmKey, ProtoKeySerialization> f14863d;

    /* JADX INFO: renamed from: e */
    public static final KeyParser2<ProtoKeySerialization> f14864e;

    /* JADX INFO: renamed from: c6.s$a */
    /* JADX INFO: compiled from: AesGcmProtoSerialization.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14865a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f14865a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14865a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14865a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14865a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        Bytes2 bytes2M33153e = Util4.m33153e("type.googleapis.com/google.crypto.tink.AesGcmKey");
        f14860a = bytes2M33153e;
        f14861b = ParametersSerializer.m33108a(new C4313j(), AesGcmParameters.class, ProtoParametersSerialization.class);
        f14862c = ParametersParser.m33105a(new C4314k(), bytes2M33153e, ProtoParametersSerialization.class);
        f14863d = KeySerializer.m33074a(new C4315l(), AesGcmKey.class, ProtoKeySerialization.class);
        f14864e = KeyParser2.m33070a(new KeyParser2.b() { // from class: c6.r
            @Override // p377j6.KeyParser2.b
            /* JADX INFO: renamed from: a */
            public final Key2 mo16205a(Serialization2 serialization2, SecretKeyAccess secretKeyAccess) {
                return AesGcmProtoSerialization.m16341b((ProtoKeySerialization) serialization2, secretKeyAccess);
            }
        }, bytes2M33153e, ProtoKeySerialization.class);
    }

    /* JADX INFO: renamed from: b */
    public static AesGcmKey m16341b(ProtoKeySerialization protoKeySerialization, @Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.m33132f().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmParameters.parseParameters");
        }
        try {
            AesGcmKey2 aesGcmKey2M36714b0 = AesGcmKey2.m36714b0(protoKeySerialization.m33133g(), ExtensionRegistryLite.m25671b());
            if (aesGcmKey2M36714b0.m36718Z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return AesGcmKey.m16313a().m16318e(AesGcmParameters.m16329a().m16337c(aesGcmKey2M36714b0.m36717Y().size()).m16336b(12).m16338d(16).m16339e(m16344e(protoKeySerialization.m33131e())).m16335a()).m16317d(SecretBytes.m37776a(aesGcmKey2M36714b0.m36717Y().m25315w(), SecretKeyAccess.m15673b(secretKeyAccess))).m16316c(protoKeySerialization.m33129c()).m16314a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesGcmKey failed");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m16342c() {
        m16343d(MutableSerializationRegistry.m33097a());
    }

    /* JADX INFO: renamed from: d */
    public static void m16343d(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m33104h(f14861b);
        mutableSerializationRegistry.m33103g(f14862c);
        mutableSerializationRegistry.m33102f(f14863d);
        mutableSerializationRegistry.m33101e(f14864e);
    }

    /* JADX INFO: renamed from: e */
    public static AesGcmParameters.c m16344e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f14865a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return AesGcmParameters.c.f14856b;
        }
        if (i10 == 2 || i10 == 3) {
            return AesGcmParameters.c.f14857c;
        }
        if (i10 == 4) {
            return AesGcmParameters.c.f14858d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
