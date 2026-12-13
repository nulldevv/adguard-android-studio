package p454q6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import p377j6.Util4;

/* JADX INFO: renamed from: q6.y, reason: use source file name */
/* JADX INFO: compiled from: SubtleUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SubtleUtil {
    @Deprecated
    /* JADX INFO: renamed from: a */
    public static int m37572a() {
        Integer numM33149a = Util4.m33149a();
        if (numM33149a != null) {
            return numM33149a.intValue();
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m37573b() {
        return "The Android Project".equals(System.getProperty("java.vendor"));
    }

    /* JADX INFO: renamed from: c */
    public static void m37574c(ByteBuffer byteBuffer, long j10) throws GeneralSecurityException {
        if (0 > j10 || j10 >= 4294967296L) {
            throw new GeneralSecurityException("Index out of range");
        }
        byteBuffer.putInt((int) j10);
    }
}
