package p365l5;

import java.security.NoSuchAlgorithmException;
import p355k5.HashType;

/* JADX INFO: renamed from: l5.f, reason: use source file name */
/* JADX INFO: compiled from: StreamingAeadUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class StreamingAeadUtil {

    /* JADX INFO: renamed from: l5.f$a */
    /* JADX INFO: compiled from: StreamingAeadUtil.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17554a;

        static {
            int[] iArr = new int[HashType.values().length];
            f17554a = iArr;
            try {
                iArr[HashType.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17554a[HashType.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17554a[HashType.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17554a[HashType.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17554a[HashType.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m20030a(HashType hashType) throws NoSuchAlgorithmException {
        int i9 = a.f17554a[hashType.ordinal()];
        if (i9 == 1) {
            return "HmacSha1";
        }
        if (i9 == 2) {
            return "HmacSha224";
        }
        if (i9 == 3) {
            return "HmacSha256";
        }
        if (i9 == 4) {
            return "HmacSha384";
        }
        if (i9 == 5) {
            return "HmacSha512";
        }
        throw new NoSuchAlgorithmException("hash unsupported for HMAC: " + hashType);
    }
}
