package p293c6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p465r6.Bytes2;
import p465r6.SecretBytes;

/* JADX INFO: renamed from: c6.G, reason: use source file name */
/* JADX INFO: compiled from: XChaCha20Poly1305Key.java */
/* JADX INFO: loaded from: classes3.dex */
public final class XChaCha20Poly1305Key extends AeadKey {

    /* JADX INFO: renamed from: a */
    public final XChaCha20Poly1305Parameters f14780a;

    /* JADX INFO: renamed from: b */
    public final SecretBytes f14781b;

    /* JADX INFO: renamed from: c */
    public final Bytes2 f14782c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Integer f14783d;

    public XChaCha20Poly1305Key(XChaCha20Poly1305Parameters xChaCha20Poly1305Parameters, SecretBytes secretBytes, Bytes2 bytes2, @Nullable Integer num) {
        this.f14780a = xChaCha20Poly1305Parameters;
        this.f14781b = secretBytes;
        this.f14782c = bytes2;
        this.f14783d = num;
    }

    /* JADX INFO: renamed from: a */
    public static XChaCha20Poly1305Key m16237a(XChaCha20Poly1305Parameters.a aVar, SecretBytes secretBytes, @Nullable Integer num) throws GeneralSecurityException {
        XChaCha20Poly1305Parameters.a aVar2 = XChaCha20Poly1305Parameters.a.f14788d;
        if (aVar != aVar2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + aVar + " the value of idRequirement must be non-null");
        }
        if (aVar == aVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (secretBytes.m37777b() == 32) {
            XChaCha20Poly1305Parameters xChaCha20Poly1305ParametersM16248a = XChaCha20Poly1305Parameters.m16248a(aVar);
            return new XChaCha20Poly1305Key(xChaCha20Poly1305ParametersM16248a, secretBytes, m16238b(xChaCha20Poly1305ParametersM16248a, num), num);
        }
        throw new GeneralSecurityException("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + secretBytes.m37777b());
    }

    /* JADX INFO: renamed from: b */
    public static Bytes2 m16238b(XChaCha20Poly1305Parameters xChaCha20Poly1305Parameters, @Nullable Integer num) {
        if (xChaCha20Poly1305Parameters.m16249b() == XChaCha20Poly1305Parameters.a.f14788d) {
            return Bytes2.m37773a(new byte[0]);
        }
        if (xChaCha20Poly1305Parameters.m16249b() == XChaCha20Poly1305Parameters.a.f14787c) {
            return Bytes2.m37773a(ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
        }
        if (xChaCha20Poly1305Parameters.m16249b() == XChaCha20Poly1305Parameters.a.f14786b) {
            return Bytes2.m37773a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        }
        throw new IllegalStateException("Unknown Variant: " + xChaCha20Poly1305Parameters.m16249b());
    }
}
