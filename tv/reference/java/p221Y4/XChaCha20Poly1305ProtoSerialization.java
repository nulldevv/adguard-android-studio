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
import p355k5.OutputPrefixType;
import p355k5.XChaCha20Poly1305Key2;
import p385n5.Bytes2;
import p385n5.SecretBytes;

/* JADX INFO: renamed from: Y4.K, reason: use source file name */
/* JADX INFO: compiled from: XChaCha20Poly1305ProtoSerialization.java */
/* JADX INFO: loaded from: classes2.dex */
public final class XChaCha20Poly1305ProtoSerialization {

    /* JADX INFO: renamed from: a */
    public static final Bytes2 f6550a;

    /* JADX INFO: renamed from: b */
    public static final ParametersSerializer<XChaCha20Poly1305Parameters, ProtoParametersSerialization> f6551b;

    /* JADX INFO: renamed from: c */
    public static final ParametersParser<ProtoParametersSerialization> f6552c;

    /* JADX INFO: renamed from: d */
    public static final KeySerializer<XChaCha20Poly1305Key, ProtoKeySerialization> f6553d;

    /* JADX INFO: renamed from: e */
    public static final KeyParser2<ProtoKeySerialization> f6554e;

    /* JADX INFO: renamed from: Y4.K$a */
    /* JADX INFO: compiled from: XChaCha20Poly1305ProtoSerialization.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6555a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f6555a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6555a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6555a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6555a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        Bytes2 bytes2M14923e = Util3.m14923e("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        f6550a = bytes2M14923e;
        f6551b = ParametersSerializer.m14878a(new C1893j(), XChaCha20Poly1305Parameters.class, ProtoParametersSerialization.class);
        f6552c = ParametersParser.m14875a(new C1894k(), bytes2M14923e, ProtoParametersSerialization.class);
        f6553d = KeySerializer.m14844a(new C1895l(), XChaCha20Poly1305Key.class, ProtoKeySerialization.class);
        f6554e = KeyParser2.m14840a(new KeyParser2.b() { // from class: Y4.J
            @Override // p305f5.KeyParser2.b
            /* JADX INFO: renamed from: a */
            public final Key2 mo8109a(Serialization2 serialization2, SecretKeyAccess secretKeyAccess) {
                return XChaCha20Poly1305ProtoSerialization.m8155b((ProtoKeySerialization) serialization2, secretKeyAccess);
            }
        }, bytes2M14923e, ProtoKeySerialization.class);
    }

    /* JADX INFO: renamed from: b */
    public static XChaCha20Poly1305Key m8155b(ProtoKeySerialization protoKeySerialization, @Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.m14902f().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305Parameters.parseParameters");
        }
        try {
            XChaCha20Poly1305Key2 xChaCha20Poly1305Key2M19453b0 = XChaCha20Poly1305Key2.m19453b0(protoKeySerialization.m14903g(), ExtensionRegistryLite.m13692b());
            if (xChaCha20Poly1305Key2M19453b0.m19457Z() == 0) {
                return XChaCha20Poly1305Key.m8141a(m8158e(protoKeySerialization.m14901e()), SecretBytes.m21873a(xChaCha20Poly1305Key2M19453b0.m19456Y().m13336w(), SecretKeyAccess.m7665b(secretKeyAccess)), protoKeySerialization.m14899c());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m8156c() {
        m8157d(MutableSerializationRegistry.m14867a());
    }

    /* JADX INFO: renamed from: d */
    public static void m8157d(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m14874h(f6551b);
        mutableSerializationRegistry.m14873g(f6552c);
        mutableSerializationRegistry.m14872f(f6553d);
        mutableSerializationRegistry.m14871e(f6554e);
    }

    /* JADX INFO: renamed from: e */
    public static XChaCha20Poly1305Parameters.a m8158e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i9 = a.f6555a[outputPrefixType.ordinal()];
        if (i9 == 1) {
            return XChaCha20Poly1305Parameters.a.f6546b;
        }
        if (i9 == 2 || i9 == 3) {
            return XChaCha20Poly1305Parameters.a.f6547c;
        }
        if (i9 == 4) {
            return XChaCha20Poly1305Parameters.a.f6548d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
