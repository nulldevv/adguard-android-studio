package p246Y5;

import com.airbnb.lottie.LottieLogger;

/* JADX INFO: renamed from: Y5.d, reason: use source file name */
/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes2.dex */
public class Logger3 {

    /* JADX INFO: renamed from: a */
    public static LottieLogger f12390a = new LogcatLogger2();

    /* JADX INFO: renamed from: a */
    public static void m13822a(String str) {
        f12390a.debug(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m13823b(String str, Throwable th) {
        f12390a.error(str, th);
    }

    /* JADX INFO: renamed from: c */
    public static void m13824c(String str) {
        f12390a.mo13820b(str);
    }

    /* JADX INFO: renamed from: d */
    public static void m13825d(String str, Throwable th) {
        f12390a.mo13819a(str, th);
    }
}
