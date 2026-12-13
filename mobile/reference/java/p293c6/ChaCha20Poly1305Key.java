package p293c6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p465r6.Bytes2;
import p465r6.SecretBytes;

/* JADX INFO: renamed from: c6.y, reason: use source file name */
/* JADX INFO: compiled from: ChaCha20Poly1305Key.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ChaCha20Poly1305Key extends AeadKey {

    /* JADX INFO: renamed from: a */
    public final ChaCha20Poly1305Parameters f14888a;

    /* JADX INFO: renamed from: b */
    public final SecretBytes f14889b;

    /* JADX INFO: renamed from: c */
    public final Bytes2 f14890c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Integer f14891d;

    public ChaCha20Poly1305Key(ChaCha20Poly1305Parameters chaCha20Poly1305Parameters, SecretBytes secretBytes, Bytes2 bytes2, @Nullable Integer num) {
        this.f14888a = chaCha20Poly1305Parameters;
        this.f14889b = secretBytes;
        this.f14890c = bytes2;
        this.f14891d = num;
    }

    /* JADX INFO: renamed from: a */
    public static ChaCha20Poly1305Key m16374a(ChaCha20Poly1305Parameters.a aVar, SecretBytes secretBytes, @Nullable Integer num) throws GeneralSecurityException {
        ChaCha20Poly1305Parameters.a aVar2 = ChaCha20Poly1305Parameters.a.f14767d;
        if (aVar != aVar2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + aVar + " the value of idRequirement must be non-null");
        }
        if (aVar == aVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (secretBytes.m37777b() == 32) {
            ChaCha20Poly1305Parameters chaCha20Poly1305ParametersM16203a = ChaCha20Poly1305Parameters.m16203a(aVar);
            return new ChaCha20Poly1305Key(chaCha20Poly1305ParametersM16203a, secretBytes, m16375b(chaCha20Poly1305ParametersM16203a, num), num);
        }
        throw new GeneralSecurityException("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + secretBytes.m37777b());
    }

    /* JADX INFO: renamed from: b */
    public static Bytes2 m16375b(ChaCha20Poly1305Parameters chaCha20Poly1305Parameters, @Nullable Integer num) {
        if (chaCha20Poly1305Parameters.m16204b() == ChaCha20Poly1305Parameters.a.f14767d) {
            return Bytes2.m37773a(new byte[0]);
        }
        if (chaCha20Poly1305Parameters.m16204b() == ChaCha20Poly1305Parameters.a.f14766c) {
            return Bytes2.m37773a(ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
        }
        if (chaCha20Poly1305Parameters.m16204b() == ChaCha20Poly1305Parameters.a.f14765b) {
            return Bytes2.m37773a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        }
        throw new IllegalStateException("Unknown Variant: " + chaCha20Poly1305Parameters.m16204b());
    }
}
