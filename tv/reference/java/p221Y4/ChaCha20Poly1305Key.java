package p221Y4;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p385n5.Bytes2;
import p385n5.SecretBytes;

/* JADX INFO: renamed from: Y4.y, reason: use source file name */
/* JADX INFO: compiled from: ChaCha20Poly1305Key.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ChaCha20Poly1305Key extends AeadKey {

    /* JADX INFO: renamed from: a */
    public final ChaCha20Poly1305Parameters f6648a;

    /* JADX INFO: renamed from: b */
    public final SecretBytes f6649b;

    /* JADX INFO: renamed from: c */
    public final Bytes2 f6650c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Integer f6651d;

    public ChaCha20Poly1305Key(ChaCha20Poly1305Parameters chaCha20Poly1305Parameters, SecretBytes secretBytes, Bytes2 bytes2, @Nullable Integer num) {
        this.f6648a = chaCha20Poly1305Parameters;
        this.f6649b = secretBytes;
        this.f6650c = bytes2;
        this.f6651d = num;
    }

    /* JADX INFO: renamed from: a */
    public static ChaCha20Poly1305Key m8278a(ChaCha20Poly1305Parameters.a aVar, SecretBytes secretBytes, @Nullable Integer num) throws GeneralSecurityException {
        ChaCha20Poly1305Parameters.a aVar2 = ChaCha20Poly1305Parameters.a.f6527d;
        if (aVar != aVar2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + aVar + " the value of idRequirement must be non-null");
        }
        if (aVar == aVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (secretBytes.m21874b() == 32) {
            ChaCha20Poly1305Parameters chaCha20Poly1305ParametersM8107a = ChaCha20Poly1305Parameters.m8107a(aVar);
            return new ChaCha20Poly1305Key(chaCha20Poly1305ParametersM8107a, secretBytes, m8279b(chaCha20Poly1305ParametersM8107a, num), num);
        }
        throw new GeneralSecurityException("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + secretBytes.m21874b());
    }

    /* JADX INFO: renamed from: b */
    public static Bytes2 m8279b(ChaCha20Poly1305Parameters chaCha20Poly1305Parameters, @Nullable Integer num) {
        if (chaCha20Poly1305Parameters.m8108b() == ChaCha20Poly1305Parameters.a.f6527d) {
            return Bytes2.m21870a(new byte[0]);
        }
        if (chaCha20Poly1305Parameters.m8108b() == ChaCha20Poly1305Parameters.a.f6526c) {
            return Bytes2.m21870a(ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
        }
        if (chaCha20Poly1305Parameters.m8108b() == ChaCha20Poly1305Parameters.a.f6525b) {
            return Bytes2.m21870a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        }
        throw new IllegalStateException("Unknown Variant: " + chaCha20Poly1305Parameters.m8108b());
    }
}
