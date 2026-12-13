package p375m5;

import java.security.SecureRandom;

/* JADX INFO: renamed from: m5.t, reason: use source file name */
/* JADX INFO: compiled from: Random.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Random4 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<SecureRandom> f18525a = new a();

    /* JADX INFO: renamed from: m5.t$a */
    /* JADX INFO: compiled from: Random.java */
    public class a extends ThreadLocal<SecureRandom> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SecureRandom initialValue() {
            return Random4.m21561b();
        }
    }

    /* JADX INFO: renamed from: b */
    public static SecureRandom m21561b() {
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextLong();
        return secureRandom;
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m21562c(int i9) {
        byte[] bArr = new byte[i9];
        f18525a.get().nextBytes(bArr);
        return bArr;
    }
}
