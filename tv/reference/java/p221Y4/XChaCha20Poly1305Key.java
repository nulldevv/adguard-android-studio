package p221Y4;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p385n5.Bytes2;
import p385n5.SecretBytes;

/* JADX INFO: renamed from: Y4.G, reason: use source file name */
/* JADX INFO: compiled from: XChaCha20Poly1305Key.java */
/* JADX INFO: loaded from: classes2.dex */
public final class XChaCha20Poly1305Key extends AeadKey {

    /* JADX INFO: renamed from: a */
    public final XChaCha20Poly1305Parameters f6540a;

    /* JADX INFO: renamed from: b */
    public final SecretBytes f6541b;

    /* JADX INFO: renamed from: c */
    public final Bytes2 f6542c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Integer f6543d;

    public XChaCha20Poly1305Key(XChaCha20Poly1305Parameters xChaCha20Poly1305Parameters, SecretBytes secretBytes, Bytes2 bytes2, @Nullable Integer num) {
        this.f6540a = xChaCha20Poly1305Parameters;
        this.f6541b = secretBytes;
        this.f6542c = bytes2;
        this.f6543d = num;
    }

    /* JADX INFO: renamed from: a */
    public static XChaCha20Poly1305Key m8141a(XChaCha20Poly1305Parameters.a aVar, SecretBytes secretBytes, @Nullable Integer num) throws GeneralSecurityException {
        XChaCha20Poly1305Parameters.a aVar2 = XChaCha20Poly1305Parameters.a.f6548d;
        if (aVar != aVar2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + aVar + " the value of idRequirement must be non-null");
        }
        if (aVar == aVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (secretBytes.m21874b() == 32) {
            XChaCha20Poly1305Parameters xChaCha20Poly1305ParametersM8152a = XChaCha20Poly1305Parameters.m8152a(aVar);
            return new XChaCha20Poly1305Key(xChaCha20Poly1305ParametersM8152a, secretBytes, m8142b(xChaCha20Poly1305ParametersM8152a, num), num);
        }
        throw new GeneralSecurityException("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + secretBytes.m21874b());
    }

    /* JADX INFO: renamed from: b */
    public static Bytes2 m8142b(XChaCha20Poly1305Parameters xChaCha20Poly1305Parameters, @Nullable Integer num) {
        if (xChaCha20Poly1305Parameters.m8153b() == XChaCha20Poly1305Parameters.a.f6548d) {
            return Bytes2.m21870a(new byte[0]);
        }
        if (xChaCha20Poly1305Parameters.m8153b() == XChaCha20Poly1305Parameters.a.f6547c) {
            return Bytes2.m21870a(ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
        }
        if (xChaCha20Poly1305Parameters.m8153b() == XChaCha20Poly1305Parameters.a.f6546b) {
            return Bytes2.m21870a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        }
        throw new IllegalStateException("Unknown Variant: " + xChaCha20Poly1305Parameters.m8153b());
    }
}
