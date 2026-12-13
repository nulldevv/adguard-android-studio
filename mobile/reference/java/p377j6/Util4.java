package p377j6;

import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.Objects;
import javax.annotation.Nullable;
import p465r6.Bytes2;

/* JADX INFO: renamed from: j6.t, reason: use source file name */
/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Util4 {

    /* JADX INFO: renamed from: a */
    public static final Charset f36098a = Charset.forName("UTF-8");

    @Nullable
    /* JADX INFO: renamed from: a */
    public static Integer m33149a() {
        if (m33150b()) {
            return BuildDispatchedCode.m33069a();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m33150b() {
        return Objects.equals(System.getProperty("java.vendor"), "The Android Project");
    }

    /* JADX INFO: renamed from: c */
    public static int m33151c() {
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = new byte[4];
        int i10 = 0;
        while (i10 == 0) {
            secureRandom.nextBytes(bArr);
            i10 = ((bArr[0] & 127) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        }
        return i10;
    }

    /* JADX INFO: renamed from: d */
    public static final byte m33152d(char c10) {
        if (c10 >= '!' && c10 <= '~') {
            return (byte) c10;
        }
        throw new TinkBugException("Not a printable ASCII character: " + c10);
    }

    /* JADX INFO: renamed from: e */
    public static final Bytes2 m33153e(String str) {
        byte[] bArr = new byte[str.length()];
        for (int i10 = 0; i10 < str.length(); i10++) {
            bArr[i10] = m33152d(str.charAt(i10));
        }
        return Bytes2.m37773a(bArr);
    }
}
