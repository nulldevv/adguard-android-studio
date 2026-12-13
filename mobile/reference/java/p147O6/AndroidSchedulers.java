package p147O6;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import p137N6.RxAndroidPlugins;
import p157P6.Scheduler2;

/* JADX INFO: renamed from: O6.b, reason: use source file name */
/* JADX INFO: compiled from: AndroidSchedulers.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidSchedulers {

    /* JADX INFO: renamed from: a */
    public static final Scheduler2 f7949a = RxAndroidPlugins.m8823d(new Callable() { // from class: O6.a
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return AndroidSchedulers.a.f7950a;
        }
    });

    /* JADX INFO: renamed from: O6.b$a */
    /* JADX INFO: compiled from: AndroidSchedulers.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final Scheduler2 f7950a = AndroidSchedulers.m9284c(Looper.getMainLooper(), true);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: c */
    public static Scheduler2 m9284c(Looper looper, boolean z9) {
        return new HandlerScheduler(new Handler(looper), z9);
    }

    /* JADX INFO: renamed from: e */
    public static Scheduler2 m9286e() {
        return RxAndroidPlugins.m8824e(f7949a);
    }
}
