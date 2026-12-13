package p454q6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import p344g6.TinkFipsUtil;
import p421n6.Prf;

/* JADX INFO: renamed from: q6.r, reason: use source file name */
/* JADX INFO: compiled from: PrfHmacJce.java */
/* JADX INFO: loaded from: classes3.dex */
public final class PrfHmacJce implements Prf {

    /* JADX INFO: renamed from: e */
    public static final TinkFipsUtil.b f39413e = TinkFipsUtil.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: a */
    public final ThreadLocal<Mac> f39414a;

    /* JADX INFO: renamed from: b */
    public final String f39415b;

    /* JADX INFO: renamed from: c */
    public final Key f39416c;

    /* JADX INFO: renamed from: d */
    public final int f39417d;

    /* JADX INFO: renamed from: q6.r$a */
    /* JADX INFO: compiled from: PrfHmacJce.java */
    public class a extends ThreadLocal<Mac> {
        public a() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Mac initialValue() {
            try {
                Mac macM37547a = EngineFactory.f39399c.m37547a(PrfHmacJce.this.f39415b);
                macM37547a.init(PrfHmacJce.this.f39416c);
                return macM37547a;
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public PrfHmacJce(String str, Key key) throws GeneralSecurityException {
        a aVar = new a();
        this.f39414a = aVar;
        if (!f39413e.isCompatible()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f39415b = str;
        this.f39416c = key;
        if (key.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        str.hashCode();
        switch (str) {
            case "HMACSHA1":
                this.f39417d = 20;
                break;
            case "HMACSHA224":
                this.f39417d = 28;
                break;
            case "HMACSHA256":
                this.f39417d = 32;
                break;
            case "HMACSHA384":
                this.f39417d = 48;
                break;
            case "HMACSHA512":
                this.f39417d = 64;
                break;
            default:
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: " + str);
        }
        aVar.get();
    }

    @Override // p421n6.Prf
    /* JADX INFO: renamed from: a */
    public byte[] mo35434a(byte[] bArr, int i10) throws InvalidAlgorithmParameterException {
        if (i10 > this.f39417d) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        this.f39414a.get().update(bArr);
        return Arrays.copyOf(this.f39414a.get().doFinal(), i10);
    }
}
