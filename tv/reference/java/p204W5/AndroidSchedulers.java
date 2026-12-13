package p204W5;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import p195V5.RxAndroidPlugins;
import p213X5.Scheduler2;

/* JADX INFO: renamed from: W5.b, reason: use source file name */
/* JADX INFO: compiled from: AndroidSchedulers.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidSchedulers {

    /* JADX INFO: renamed from: a */
    public static final Scheduler2 f6119a = RxAndroidPlugins.m6976d(new Callable() { // from class: W5.a
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return AndroidSchedulers.a.f6120a;
        }
    });

    /* JADX INFO: renamed from: W5.b$a */
    /* JADX INFO: compiled from: AndroidSchedulers.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final Scheduler2 f6120a = AndroidSchedulers.m7353c(Looper.getMainLooper(), true);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: c */
    public static Scheduler2 m7353c(Looper looper, boolean z9) {
        return new HandlerScheduler(new Handler(looper), z9);
    }

    /* JADX INFO: renamed from: e */
    public static Scheduler2 m7355e() {
        return RxAndroidPlugins.m6977e(f6119a);
    }
}
