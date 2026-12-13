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
import p355k5.ChaCha20Poly1305Key2;
import p355k5.OutputPrefixType;
import p385n5.Bytes2;
import p385n5.SecretBytes;

/* JADX INFO: renamed from: Y4.C, reason: use source file name */
/* JADX INFO: compiled from: ChaCha20Poly1305ProtoSerialization.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ChaCha20Poly1305ProtoSerialization {

    /* JADX INFO: renamed from: a */
    public static final Bytes2 f6529a;

    /* JADX INFO: renamed from: b */
    public static final ParametersSerializer<ChaCha20Poly1305Parameters, ProtoParametersSerialization> f6530b;

    /* JADX INFO: renamed from: c */
    public static final ParametersParser<ProtoParametersSerialization> f6531c;

    /* JADX INFO: renamed from: d */
    public static final KeySerializer<ChaCha20Poly1305Key, ProtoKeySerialization> f6532d;

    /* JADX INFO: renamed from: e */
    public static final KeyParser2<ProtoKeySerialization> f6533e;

    /* JADX INFO: renamed from: Y4.C$a */
    /* JADX INFO: compiled from: ChaCha20Poly1305ProtoSerialization.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6534a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f6534a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6534a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6534a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6534a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        Bytes2 bytes2M14923e = Util3.m14923e("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        f6529a = bytes2M14923e;
        f6530b = ParametersSerializer.m14878a(new C1893j(), ChaCha20Poly1305Parameters.class, ProtoParametersSerialization.class);
        f6531c = ParametersParser.m14875a(new C1894k(), bytes2M14923e, ProtoParametersSerialization.class);
        f6532d = KeySerializer.m14844a(new C1895l(), ChaCha20Poly1305Key.class, ProtoKeySerialization.class);
        f6533e = KeyParser2.m14840a(new KeyParser2.b() { // from class: Y4.B
            @Override // p305f5.KeyParser2.b
            /* JADX INFO: renamed from: a */
            public final Key2 mo8109a(Serialization2 serialization2, SecretKeyAccess secretKeyAccess) {
                return ChaCha20Poly1305ProtoSerialization.m8111b((ProtoKeySerialization) serialization2, secretKeyAccess);
            }
        }, bytes2M14923e, ProtoKeySerialization.class);
    }

    /* JADX INFO: renamed from: b */
    public static ChaCha20Poly1305Key m8111b(ProtoKeySerialization protoKeySerialization, @Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.m14902f().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305Parameters.parseParameters");
        }
        try {
            ChaCha20Poly1305Key2 chaCha20Poly1305Key2M19734b0 = ChaCha20Poly1305Key2.m19734b0(protoKeySerialization.m14903g(), ExtensionRegistryLite.m13692b());
            if (chaCha20Poly1305Key2M19734b0.m19738Z() == 0) {
                return ChaCha20Poly1305Key.m8278a(m8114e(protoKeySerialization.m14901e()), SecretBytes.m21873a(chaCha20Poly1305Key2M19734b0.m19737Y().m13336w(), SecretKeyAccess.m7665b(secretKeyAccess)), protoKeySerialization.m14899c());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m8112c() {
        m8113d(MutableSerializationRegistry.m14867a());
    }

    /* JADX INFO: renamed from: d */
    public static void m8113d(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m14874h(f6530b);
        mutableSerializationRegistry.m14873g(f6531c);
        mutableSerializationRegistry.m14872f(f6532d);
        mutableSerializationRegistry.m14871e(f6533e);
    }

    /* JADX INFO: renamed from: e */
    public static ChaCha20Poly1305Parameters.a m8114e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i9 = a.f6534a[outputPrefixType.ordinal()];
        if (i9 == 1) {
            return ChaCha20Poly1305Parameters.a.f6525b;
        }
        if (i9 == 2 || i9 == 3) {
            return ChaCha20Poly1305Parameters.a.f6526c;
        }
        if (i9 == 4) {
            return ChaCha20Poly1305Parameters.a.f6527d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
