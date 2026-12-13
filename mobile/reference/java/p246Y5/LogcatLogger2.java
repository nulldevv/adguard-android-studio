package p246Y5;

import android.util.Log;
import com.airbnb.lottie.L2;
import com.airbnb.lottie.LottieLogger;
import io.sentry.android.core.SentryLogcatAdapter;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: Y5.c, reason: use source file name */
/* JADX INFO: compiled from: LogcatLogger.java */
/* JADX INFO: loaded from: classes2.dex */
public class LogcatLogger2 implements LottieLogger {

    /* JADX INFO: renamed from: a */
    public static final Set<String> f12389a = new HashSet();

    @Override // com.airbnb.lottie.LottieLogger
    /* JADX INFO: renamed from: a */
    public void mo13819a(String str, Throwable th) {
        Set<String> set = f12389a;
        if (set.contains(str)) {
            return;
        }
        SentryLogcatAdapter.m31128g("LOTTIE", str, th);
        set.add(str);
    }

    @Override // com.airbnb.lottie.LottieLogger
    /* JADX INFO: renamed from: b */
    public void mo13820b(String str) {
        mo13819a(str, null);
    }

    /* JADX INFO: renamed from: c */
    public void m13821c(String str, Throwable th) {
        if (L2.f25842a) {
            Log.d("LOTTIE", str, th);
        }
    }

    @Override // com.airbnb.lottie.LottieLogger
    public void debug(String str) {
        m13821c(str, null);
    }

    @Override // com.airbnb.lottie.LottieLogger
    public void error(String str, Throwable th) {
        if (L2.f25842a) {
            Log.d("LOTTIE", str, th);
        }
    }
}
