package p305f5;

import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.Objects;
import javax.annotation.Nullable;
import p385n5.Bytes2;

/* JADX INFO: renamed from: f5.t, reason: use source file name */
/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Util3 {

    /* JADX INFO: renamed from: a */
    public static final Charset f13226a = Charset.forName("UTF-8");

    @Nullable
    /* JADX INFO: renamed from: a */
    public static Integer m14919a() {
        if (m14920b()) {
            return BuildDispatchedCode.m14839a();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m14920b() {
        return Objects.equals(System.getProperty("java.vendor"), "The Android Project");
    }

    /* JADX INFO: renamed from: c */
    public static int m14921c() {
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = new byte[4];
        int i9 = 0;
        while (i9 == 0) {
            secureRandom.nextBytes(bArr);
            i9 = ((bArr[0] & 127) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        }
        return i9;
    }

    /* JADX INFO: renamed from: d */
    public static final byte m14922d(char c9) {
        if (c9 >= '!' && c9 <= '~') {
            return (byte) c9;
        }
        throw new TinkBugException("Not a printable ASCII character: " + c9);
    }

    /* JADX INFO: renamed from: e */
    public static final Bytes2 m14923e(String str) {
        byte[] bArr = new byte[str.length()];
        for (int i9 = 0; i9 < str.length(); i9++) {
            bArr[i9] = m14922d(str.charAt(i9));
        }
        return Bytes2.m21870a(bArr);
    }
}
