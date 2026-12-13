package p185U4;

import android.util.Log;
import com.airbnb.lottie.L2;
import com.airbnb.lottie.LottieLogger;
import io.sentry.android.core.SentryLogcatAdapter;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: U4.c, reason: use source file name */
/* JADX INFO: compiled from: LogcatLogger.java */
/* JADX INFO: loaded from: classes2.dex */
public class LogcatLogger2 implements LottieLogger {

    /* JADX INFO: renamed from: a */
    public static final Set<String> f5602a = new HashSet();

    @Override // com.airbnb.lottie.LottieLogger
    /* JADX INFO: renamed from: a */
    public void mo6528a(String str, Throwable th) {
        Set<String> set = f5602a;
        if (set.contains(str)) {
            return;
        }
        SentryLogcatAdapter.m16949g("LOTTIE", str, th);
        set.add(str);
    }

    @Override // com.airbnb.lottie.LottieLogger
    /* JADX INFO: renamed from: b */
    public void mo6529b(String str) {
        mo6528a(str, null);
    }

    /* JADX INFO: renamed from: c */
    public void m6530c(String str, Throwable th) {
        if (L2.f11455a) {
            Log.d("LOTTIE", str, th);
        }
    }

    @Override // com.airbnb.lottie.LottieLogger
    public void debug(String str) {
        m6530c(str, null);
    }

    @Override // com.airbnb.lottie.LottieLogger
    public void error(String str, Throwable th) {
        if (L2.f11455a) {
            Log.d("LOTTIE", str, th);
        }
    }
}
