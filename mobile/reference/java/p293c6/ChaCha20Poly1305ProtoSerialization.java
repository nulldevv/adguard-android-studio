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
import p432o6.ChaCha20Poly1305Key2;
import p432o6.OutputPrefixType;
import p465r6.Bytes2;
import p465r6.SecretBytes;

/* JADX INFO: renamed from: c6.C, reason: use source file name */
/* JADX INFO: compiled from: ChaCha20Poly1305ProtoSerialization.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ChaCha20Poly1305ProtoSerialization {

    /* JADX INFO: renamed from: a */
    public static final Bytes2 f14769a;

    /* JADX INFO: renamed from: b */
    public static final ParametersSerializer<ChaCha20Poly1305Parameters, ProtoParametersSerialization> f14770b;

    /* JADX INFO: renamed from: c */
    public static final ParametersParser<ProtoParametersSerialization> f14771c;

    /* JADX INFO: renamed from: d */
    public static final KeySerializer<ChaCha20Poly1305Key, ProtoKeySerialization> f14772d;

    /* JADX INFO: renamed from: e */
    public static final KeyParser2<ProtoKeySerialization> f14773e;

    /* JADX INFO: renamed from: c6.C$a */
    /* JADX INFO: compiled from: ChaCha20Poly1305ProtoSerialization.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14774a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f14774a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14774a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14774a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14774a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        Bytes2 bytes2M33153e = Util4.m33153e("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        f14769a = bytes2M33153e;
        f14770b = ParametersSerializer.m33108a(new C4313j(), ChaCha20Poly1305Parameters.class, ProtoParametersSerialization.class);
        f14771c = ParametersParser.m33105a(new C4314k(), bytes2M33153e, ProtoParametersSerialization.class);
        f14772d = KeySerializer.m33074a(new C4315l(), ChaCha20Poly1305Key.class, ProtoKeySerialization.class);
        f14773e = KeyParser2.m33070a(new KeyParser2.b() { // from class: c6.B
            @Override // p377j6.KeyParser2.b
            /* JADX INFO: renamed from: a */
            public final Key2 mo16205a(Serialization2 serialization2, SecretKeyAccess secretKeyAccess) {
                return ChaCha20Poly1305ProtoSerialization.m16207b((ProtoKeySerialization) serialization2, secretKeyAccess);
            }
        }, bytes2M33153e, ProtoKeySerialization.class);
    }

    /* JADX INFO: renamed from: b */
    public static ChaCha20Poly1305Key m16207b(ProtoKeySerialization protoKeySerialization, @Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.m33132f().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305Parameters.parseParameters");
        }
        try {
            ChaCha20Poly1305Key2 chaCha20Poly1305Key2M36768b0 = ChaCha20Poly1305Key2.m36768b0(protoKeySerialization.m33133g(), ExtensionRegistryLite.m25671b());
            if (chaCha20Poly1305Key2M36768b0.m36772Z() == 0) {
                return ChaCha20Poly1305Key.m16374a(m16210e(protoKeySerialization.m33131e()), SecretBytes.m37776a(chaCha20Poly1305Key2M36768b0.m36771Y().m25315w(), SecretKeyAccess.m15673b(secretKeyAccess)), protoKeySerialization.m33129c());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m16208c() {
        m16209d(MutableSerializationRegistry.m33097a());
    }

    /* JADX INFO: renamed from: d */
    public static void m16209d(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m33104h(f14770b);
        mutableSerializationRegistry.m33103g(f14771c);
        mutableSerializationRegistry.m33102f(f14772d);
        mutableSerializationRegistry.m33101e(f14773e);
    }

    /* JADX INFO: renamed from: e */
    public static ChaCha20Poly1305Parameters.a m16210e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f14774a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return ChaCha20Poly1305Parameters.a.f14765b;
        }
        if (i10 == 2 || i10 == 3) {
            return ChaCha20Poly1305Parameters.a.f14766c;
        }
        if (i10 == 4) {
            return ChaCha20Poly1305Parameters.a.f14767d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
