package p388k6;

import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p282b6.Key2;
import p282b6.SecretKeyAccess;
import p293c6.C4313j;
import p293c6.C4314k;
import p293c6.C4315l;
import p377j6.KeyParser2;
import p377j6.KeySerializer;
import p377j6.MutableSerializationRegistry;
import p377j6.ParametersParser;
import p377j6.ParametersSerializer;
import p377j6.ProtoKeySerialization;
import p377j6.ProtoParametersSerialization;
import p377j6.Serialization2;
import p377j6.Util4;
import p432o6.HashType;
import p432o6.HmacKey2;
import p432o6.OutputPrefixType;
import p465r6.Bytes2;
import p465r6.SecretBytes;

/* JADX INFO: renamed from: k6.n, reason: use source file name */
/* JADX INFO: compiled from: HmacProtoSerialization.java */
/* JADX INFO: loaded from: classes3.dex */
public final class HmacProtoSerialization {

    /* JADX INFO: renamed from: a */
    public static final Bytes2 f36542a;

    /* JADX INFO: renamed from: b */
    public static final ParametersSerializer<HmacParameters, ProtoParametersSerialization> f36543b;

    /* JADX INFO: renamed from: c */
    public static final ParametersParser<ProtoParametersSerialization> f36544c;

    /* JADX INFO: renamed from: d */
    public static final KeySerializer<HmacKey, ProtoKeySerialization> f36545d;

    /* JADX INFO: renamed from: e */
    public static final KeyParser2<ProtoKeySerialization> f36546e;

    /* JADX INFO: renamed from: k6.n$a */
    /* JADX INFO: compiled from: HmacProtoSerialization.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f36547a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f36548b;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f36548b = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36548b[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36548b[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36548b[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[HashType.values().length];
            f36547a = iArr2;
            try {
                iArr2[HashType.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36547a[HashType.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36547a[HashType.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f36547a[HashType.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f36547a[HashType.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static {
        Bytes2 bytes2M33153e = Util4.m33153e("type.googleapis.com/google.crypto.tink.HmacKey");
        f36542a = bytes2M33153e;
        f36543b = ParametersSerializer.m33108a(new C4313j(), HmacParameters.class, ProtoParametersSerialization.class);
        f36544c = ParametersParser.m33105a(new C4314k(), bytes2M33153e, ProtoParametersSerialization.class);
        f36545d = KeySerializer.m33074a(new C4315l(), HmacKey.class, ProtoKeySerialization.class);
        f36546e = KeyParser2.m33070a(new KeyParser2.b() { // from class: k6.m
            @Override // p377j6.KeyParser2.b
            /* JADX INFO: renamed from: a */
            public final Key2 mo16205a(Serialization2 serialization2, SecretKeyAccess secretKeyAccess) {
                return HmacProtoSerialization.m33837b((ProtoKeySerialization) serialization2, secretKeyAccess);
            }
        }, bytes2M33153e, ProtoKeySerialization.class);
    }

    /* JADX INFO: renamed from: b */
    public static HmacKey m33837b(ProtoKeySerialization protoKeySerialization, @Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.m33132f().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
        }
        try {
            HmacKey2 hmacKey2M36320e0 = HmacKey2.m36320e0(protoKeySerialization.m33133g(), ExtensionRegistryLite.m25671b());
            if (hmacKey2M36320e0.m36325c0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return HmacKey.m33804c().m33810e(HmacParameters.m33823a().m33833c(hmacKey2M36320e0.m36323a0().size()).m33834d(hmacKey2M36320e0.m36324b0().m36349a0()).m33832b(m33840e(hmacKey2M36320e0.m36324b0().m36348Z())).m33835e(m33841f(protoKeySerialization.m33131e())).m33831a()).m33809d(SecretBytes.m37776a(hmacKey2M36320e0.m36323a0().m25315w(), SecretKeyAccess.m15673b(secretKeyAccess))).m33808c(protoKeySerialization.m33129c()).m33806a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing HmacKey failed");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m33838c() {
        m33839d(MutableSerializationRegistry.m33097a());
    }

    /* JADX INFO: renamed from: d */
    public static void m33839d(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m33104h(f36543b);
        mutableSerializationRegistry.m33103g(f36544c);
        mutableSerializationRegistry.m33102f(f36545d);
        mutableSerializationRegistry.m33101e(f36546e);
    }

    /* JADX INFO: renamed from: e */
    public static HmacParameters.c m33840e(HashType hashType) throws GeneralSecurityException {
        int i10 = a.f36547a[hashType.ordinal()];
        if (i10 == 1) {
            return HmacParameters.c.f36531b;
        }
        if (i10 == 2) {
            return HmacParameters.c.f36532c;
        }
        if (i10 == 3) {
            return HmacParameters.c.f36533d;
        }
        if (i10 == 4) {
            return HmacParameters.c.f36534e;
        }
        if (i10 == 5) {
            return HmacParameters.c.f36535f;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + hashType.getNumber());
    }

    /* JADX INFO: renamed from: f */
    public static HmacParameters.d m33841f(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f36548b[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return HmacParameters.d.f36537b;
        }
        if (i10 == 2) {
            return HmacParameters.d.f36538c;
        }
        if (i10 == 3) {
            return HmacParameters.d.f36539d;
        }
        if (i10 == 4) {
            return HmacParameters.d.f36540e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
