package p118N0;

import android.app.AlarmManager;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: N0.e, reason: use source file name */
/* JADX INFO: compiled from: PauseAutoResumeWakeAlarm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001b¨\u0006\u001e"}, m19802d2 = {"LN0/e;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "deadlineMillis", "Lkotlin/Function0;", "Lm6/E;", "onAlarm", DateTokenConverter.CONVERTER_KEY, "(JLB6/a;)V", "", "c", "()Z", "Landroid/app/AlarmManager;", "alarmManager", "b", "(Landroid/app/AlarmManager;)Z", "a", "Landroid/content/Context;", "Landroid/app/AlarmManager;", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "Landroid/app/AlarmManager$OnAlarmListener;", "Landroid/app/AlarmManager$OnAlarmListener;", "listener", "e", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PauseAutoResumeWakeAlarm {

    /* JADX INFO: renamed from: f */
    public static final AsyncLoggerDecorator f3560f = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(PauseAutoResumeWakeAlarm.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public AlarmManager alarmManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Handler handler;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public AlarmManager.OnAlarmListener listener;

    public PauseAutoResumeWakeAlarm(Context context) {
        Intrinsics.m19859f(context, "context");
        this.context = context;
    }

    /* JADX INFO: renamed from: e */
    public static final void m4309e(InterfaceC0107a onAlarm) {
        Intrinsics.m19859f(onAlarm, "$onAlarm");
        onAlarm.invoke();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4310b(AlarmManager alarmManager) {
        AndroidVersion androidVersion = AndroidVersion.f18740a;
        if (!androidVersion.m21837j() && androidVersion.m21835h()) {
            return alarmManager.canScheduleExactAlarms();
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m4311c() {
        try {
            AlarmManager.OnAlarmListener onAlarmListener = this.listener;
            if (onAlarmListener == null) {
                return false;
            }
            this.listener = null;
            AlarmManager alarmManager = this.alarmManager;
            if (alarmManager != null) {
                alarmManager.cancel(onAlarmListener);
            }
            f3560f.debug("Cancelled pause auto-resume alarm");
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m4312d(long deadlineMillis, final InterfaceC0107a<Unit> onAlarm) {
        Handler handler;
        try {
            Intrinsics.m19859f(onAlarm, "onAlarm");
            AlarmManager alarmManager = this.alarmManager;
            if (alarmManager == null) {
                Object systemService = this.context.getSystemService((Class<Object>) AlarmManager.class);
                this.alarmManager = (AlarmManager) systemService;
                alarmManager = (AlarmManager) systemService;
            }
            if (alarmManager == null) {
                f3560f.warn("Cannot get AlarmManager, the pause auto-resume alarm is not scheduled");
                return;
            }
            Handler handler2 = this.handler;
            if (handler2 == null) {
                HandlerThread handlerThread = new HandlerThread("pause-auto-resume-alarm");
                handlerThread.start();
                Handler handler3 = new Handler(handlerThread.getLooper());
                this.handler = handler3;
                handler = handler3;
            } else {
                handler = handler2;
            }
            m4311c();
            AlarmManager.OnAlarmListener onAlarmListener = new AlarmManager.OnAlarmListener() { // from class: N0.d
                @Override // android.app.AlarmManager.OnAlarmListener
                public final void onAlarm() {
                    PauseAutoResumeWakeAlarm.m4309e(onAlarm);
                }
            };
            this.listener = onAlarmListener;
            if (m4310b(alarmManager)) {
                alarmManager.setExact(2, deadlineMillis, "pause-auto-resume", onAlarmListener, handler);
                f3560f.debug("Scheduled exact pause auto-resume alarm");
            } else {
                alarmManager.set(2, deadlineMillis, "pause-auto-resume", onAlarmListener, handler);
                f3560f.debug("Scheduled inexact pause auto-resume alarm");
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
