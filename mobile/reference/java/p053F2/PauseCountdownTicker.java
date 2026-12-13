package p053F2;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Arrays;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: F2.e, reason: use source file name */
/* JADX INFO: compiled from: PauseCountdownTicker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u001b\u0018\u0000 \f2\u00020\u0001:\u0001\u000eB\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001c¨\u0006\u001e"}, m34209d2 = {"LF2/e;", "", "Lkotlin/Function1;", "", "Le7/E;", "onUpdate", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "deadlineMillis", "e", "(J)V", "f", "()V", "a", "Lkotlin/jvm/functions/Function1;", "Landroid/os/Handler;", "b", "Landroid/os/Handler;", "handler", "c", "J", "deadlineElapsedMillis", "", DateTokenConverter.CONVERTER_KEY, "Z", "isRunning", "F2/e$b", "LF2/e$b;", "tickRunnable", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PauseCountdownTicker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function1<String, Unit> onUpdate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public long deadlineElapsedMillis;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isRunning;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final b tickRunnable;

    /* JADX INFO: renamed from: F2.e$b */
    /* JADX INFO: compiled from: PauseCountdownTicker.kt */
    @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"F2/e$b", "Ljava/lang/Runnable;", "Le7/E;", "run", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PauseCountdownTicker.this.isRunning) {
                long jElapsedRealtime = PauseCountdownTicker.this.deadlineElapsedMillis - SystemClock.elapsedRealtime();
                if (jElapsedRealtime <= 0) {
                    PauseCountdownTicker.this.onUpdate.invoke("0:00");
                    PauseCountdownTicker.this.m3117f();
                    return;
                }
                int iCeil = (int) Math.ceil(jElapsedRealtime / 1000.0d);
                Function1 function1 = PauseCountdownTicker.this.onUpdate;
                String str = String.format("%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iCeil / 60), Integer.valueOf(iCeil % 60)}, 2));
                Intrinsics3.m34266f(str, "format(...)");
                function1.invoke(str);
                PauseCountdownTicker.this.handler.postDelayed(this, 1000L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PauseCountdownTicker(Function1<? super String, Unit> onUpdate) {
        Intrinsics3.m34267g(onUpdate, "onUpdate");
        this.onUpdate = onUpdate;
        this.handler = new Handler(Looper.getMainLooper());
        this.tickRunnable = new b();
    }

    /* JADX INFO: renamed from: e */
    public final void m3116e(long deadlineMillis) {
        this.deadlineElapsedMillis = deadlineMillis;
        this.handler.removeCallbacks(this.tickRunnable);
        this.isRunning = true;
        this.tickRunnable.run();
    }

    /* JADX INFO: renamed from: f */
    public final void m3117f() {
        this.isRunning = false;
        this.handler.removeCallbacks(this.tickRunnable);
    }
}
