package p375m5;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import p305f5.Util3;

/* JADX INFO: renamed from: m5.y, reason: use source file name */
/* JADX INFO: compiled from: SubtleUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SubtleUtil {
    @Deprecated
    /* JADX INFO: renamed from: a */
    public static int m21567a() {
        Integer numM14919a = Util3.m14919a();
        if (numM14919a != null) {
            return numM14919a.intValue();
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m21568b() {
        return "The Android Project".equals(System.getProperty("java.vendor"));
    }

    /* JADX INFO: renamed from: c */
    public static void m21569c(ByteBuffer byteBuffer, long j9) throws GeneralSecurityException {
        if (0 > j9 || j9 >= 4294967296L) {
            throw new GeneralSecurityException("Index out of range");
        }
        byteBuffer.putInt((int) j9);
    }
}
