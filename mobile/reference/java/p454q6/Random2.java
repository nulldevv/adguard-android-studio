package p454q6;

import java.security.SecureRandom;

/* JADX INFO: renamed from: q6.t, reason: use source file name */
/* JADX INFO: compiled from: Random.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Random2 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<SecureRandom> f39421a = new a();

    /* JADX INFO: renamed from: q6.t$a */
    /* JADX INFO: compiled from: Random.java */
    public class a extends ThreadLocal<SecureRandom> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SecureRandom initialValue() {
            return Random2.m37566b();
        }
    }

    /* JADX INFO: renamed from: b */
    public static SecureRandom m37566b() {
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextLong();
        return secureRandom;
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m37567c(int i10) {
        byte[] bArr = new byte[i10];
        f39421a.get().nextBytes(bArr);
        return bArr;
    }
}
