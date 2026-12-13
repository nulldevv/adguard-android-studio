package p375m5;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import p264c5.TinkFipsUtil;
import p345j5.Prf;

/* JADX INFO: renamed from: m5.r, reason: use source file name */
/* JADX INFO: compiled from: PrfHmacJce.java */
/* JADX INFO: loaded from: classes2.dex */
public final class PrfHmacJce implements Prf {

    /* JADX INFO: renamed from: e */
    public static final TinkFipsUtil.b f18517e = TinkFipsUtil.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: a */
    public final ThreadLocal<Mac> f18518a;

    /* JADX INFO: renamed from: b */
    public final String f18519b;

    /* JADX INFO: renamed from: c */
    public final Key f18520c;

    /* JADX INFO: renamed from: d */
    public final int f18521d;

    /* JADX INFO: renamed from: m5.r$a */
    /* JADX INFO: compiled from: PrfHmacJce.java */
    public class a extends ThreadLocal<Mac> {
        public a() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Mac initialValue() {
            try {
                Mac macM21542a = EngineFactory.f18503c.m21542a(PrfHmacJce.this.f18519b);
                macM21542a.init(PrfHmacJce.this.f18520c);
                return macM21542a;
            } catch (GeneralSecurityException e9) {
                throw new IllegalStateException(e9);
            }
        }
    }

    public PrfHmacJce(String str, Key key) throws GeneralSecurityException {
        a aVar = new a();
        this.f18518a = aVar;
        if (!f18517e.isCompatible()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f18519b = str;
        this.f18520c = key;
        if (key.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        str.hashCode();
        switch (str) {
            case "HMACSHA1":
                this.f18521d = 20;
                break;
            case "HMACSHA224":
                this.f18521d = 28;
                break;
            case "HMACSHA256":
                this.f18521d = 32;
                break;
            case "HMACSHA384":
                this.f18521d = 48;
                break;
            case "HMACSHA512":
                this.f18521d = 64;
                break;
            default:
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: " + str);
        }
        aVar.get();
    }

    @Override // p345j5.Prf
    /* JADX INFO: renamed from: a */
    public byte[] mo18846a(byte[] bArr, int i9) throws InvalidAlgorithmParameterException {
        if (i9 > this.f18521d) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        this.f18518a.get().update(bArr);
        return Arrays.copyOf(this.f18518a.get().doFinal(), i9);
    }
}
