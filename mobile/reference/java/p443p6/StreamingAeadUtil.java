package p443p6;

import java.security.NoSuchAlgorithmException;
import p432o6.HashType;

/* JADX INFO: renamed from: p6.f, reason: use source file name */
/* JADX INFO: compiled from: StreamingAeadUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class StreamingAeadUtil {

    /* JADX INFO: renamed from: p6.f$a */
    /* JADX INFO: compiled from: StreamingAeadUtil.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39146a;

        static {
            int[] iArr = new int[HashType.values().length];
            f39146a = iArr;
            try {
                iArr[HashType.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39146a[HashType.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39146a[HashType.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f39146a[HashType.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f39146a[HashType.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m37292a(HashType hashType) throws NoSuchAlgorithmException {
        int i10 = a.f39146a[hashType.ordinal()];
        if (i10 == 1) {
            return "HmacSha1";
        }
        if (i10 == 2) {
            return "HmacSha224";
        }
        if (i10 == 3) {
            return "HmacSha256";
        }
        if (i10 == 4) {
            return "HmacSha384";
        }
        if (i10 == 5) {
            return "HmacSha512";
        }
        throw new NoSuchAlgorithmException("hash unsupported for HMAC: " + hashType);
    }
}
