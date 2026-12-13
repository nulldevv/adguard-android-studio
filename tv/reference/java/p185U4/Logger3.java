package p185U4;

import com.airbnb.lottie.LottieLogger;

/* JADX INFO: renamed from: U4.d, reason: use source file name */
/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes2.dex */
public class Logger3 {

    /* JADX INFO: renamed from: a */
    public static LottieLogger f5603a = new LogcatLogger2();

    /* JADX INFO: renamed from: a */
    public static void m6531a(String str) {
        f5603a.debug(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m6532b(String str, Throwable th) {
        f5603a.error(str, th);
    }

    /* JADX INFO: renamed from: c */
    public static void m6533c(String str) {
        f5603a.mo6529b(str);
    }

    /* JADX INFO: renamed from: d */
    public static void m6534d(String str, Throwable th) {
        f5603a.mo6528a(str, th);
    }
}
