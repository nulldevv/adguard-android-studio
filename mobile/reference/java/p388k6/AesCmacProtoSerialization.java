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
import p432o6.AesCmacKey2;
import p432o6.OutputPrefixType;
import p465r6.Bytes2;
import p465r6.SecretBytes;

/* JADX INFO: renamed from: k6.f, reason: use source file name */
/* JADX INFO: compiled from: AesCmacProtoSerialization.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesCmacProtoSerialization {

    /* JADX INFO: renamed from: a */
    public static final Bytes2 f36505a;

    /* JADX INFO: renamed from: b */
    public static final ParametersSerializer<AesCmacParameters, ProtoParametersSerialization> f36506b;

    /* JADX INFO: renamed from: c */
    public static final ParametersParser<ProtoParametersSerialization> f36507c;

    /* JADX INFO: renamed from: d */
    public static final KeySerializer<AesCmacKey, ProtoKeySerialization> f36508d;

    /* JADX INFO: renamed from: e */
    public static final KeyParser2<ProtoKeySerialization> f36509e;

    /* JADX INFO: renamed from: k6.f$a */
    /* JADX INFO: compiled from: AesCmacProtoSerialization.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f36510a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f36510a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36510a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36510a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36510a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        Bytes2 bytes2M33153e = Util4.m33153e("type.googleapis.com/google.crypto.tink.AesCmacKey");
        f36505a = bytes2M33153e;
        f36506b = ParametersSerializer.m33108a(new C4313j(), AesCmacParameters.class, ProtoParametersSerialization.class);
        f36507c = ParametersParser.m33105a(new C4314k(), bytes2M33153e, ProtoParametersSerialization.class);
        f36508d = KeySerializer.m33074a(new C4315l(), AesCmacKey.class, ProtoKeySerialization.class);
        f36509e = KeyParser2.m33070a(new KeyParser2.b() { // from class: k6.e
            @Override // p377j6.KeyParser2.b
            /* JADX INFO: renamed from: a */
            public final Key2 mo16205a(Serialization2 serialization2, SecretKeyAccess secretKeyAccess) {
                return AesCmacProtoSerialization.m33798b((ProtoKeySerialization) serialization2, secretKeyAccess);
            }
        }, bytes2M33153e, ProtoKeySerialization.class);
    }

    /* JADX INFO: renamed from: b */
    public static AesCmacKey m33798b(ProtoKeySerialization protoKeySerialization, @Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.m33132f().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacParameters.parseParameters");
        }
        try {
            AesCmacKey2 aesCmacKey2M36502d0 = AesCmacKey2.m36502d0(protoKeySerialization.m33133g(), ExtensionRegistryLite.m25671b());
            if (aesCmacKey2M36502d0.m36505b0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return AesCmacKey.m33766c().m33774e(AesCmacParameters.m33787a().m33794b(aesCmacKey2M36502d0.m36503Z().size()).m33795c(aesCmacKey2M36502d0.m36504a0().m36527Y()).m33796d(m33801e(protoKeySerialization.m33131e())).m33793a()).m33772c(SecretBytes.m37776a(aesCmacKey2M36502d0.m36503Z().m25315w(), SecretKeyAccess.m15673b(secretKeyAccess))).m33773d(protoKeySerialization.m33129c()).m33770a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing AesCmacKey failed");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m33799c() {
        m33800d(MutableSerializationRegistry.m33097a());
    }

    /* JADX INFO: renamed from: d */
    public static void m33800d(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m33104h(f36506b);
        mutableSerializationRegistry.m33103g(f36507c);
        mutableSerializationRegistry.m33102f(f36508d);
        mutableSerializationRegistry.m33101e(f36509e);
    }

    /* JADX INFO: renamed from: e */
    public static AesCmacParameters.c m33801e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f36510a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return AesCmacParameters.c.f36500b;
        }
        if (i10 == 2) {
            return AesCmacParameters.c.f36501c;
        }
        if (i10 == 3) {
            return AesCmacParameters.c.f36502d;
        }
        if (i10 == 4) {
            return AesCmacParameters.c.f36503e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
