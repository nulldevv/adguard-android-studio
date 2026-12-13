package p191T0;

import android.app.AlarmManager;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p385k3.AndroidVersion;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: T0.e, reason: use source file name */
/* JADX INFO: compiled from: PauseAutoResumeWakeAlarm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001b¨\u0006\u001e"}, m34209d2 = {"LT0/e;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "deadlineMillis", "Lkotlin/Function0;", "Le7/E;", "onAlarm", DateTokenConverter.CONVERTER_KEY, "(JLt7/a;)V", "", "c", "()Z", "Landroid/app/AlarmManager;", "alarmManager", "b", "(Landroid/app/AlarmManager;)Z", "a", "Landroid/content/Context;", "Landroid/app/AlarmManager;", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "Landroid/app/AlarmManager$OnAlarmListener;", "Landroid/app/AlarmManager$OnAlarmListener;", "listener", "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PauseAutoResumeWakeAlarm {

    /* JADX INFO: renamed from: f */
    public static final AsyncLoggerDecorator f9719f = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(PauseAutoResumeWakeAlarm.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public AlarmManager alarmManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Handler handler;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public AlarmManager.OnAlarmListener listener;

    public PauseAutoResumeWakeAlarm(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
    }

    /* JADX INFO: renamed from: e */
    public static final void m11213e(InterfaceC10177a onAlarm) {
        Intrinsics3.m34267g(onAlarm, "$onAlarm");
        onAlarm.invoke();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11214b(AlarmManager alarmManager) {
        AndroidVersion androidVersion = AndroidVersion.f36465a;
        if (!androidVersion.m33753j() && androidVersion.m33751h()) {
            return alarmManager.canScheduleExactAlarms();
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m11215c() {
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
            f9719f.debug("Cancelled pause auto-resume alarm");
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m11216d(long deadlineMillis, final InterfaceC10177a<Unit> onAlarm) {
        Handler handler;
        try {
            Intrinsics3.m34267g(onAlarm, "onAlarm");
            AlarmManager alarmManager = this.alarmManager;
            if (alarmManager == null) {
                Object systemService = this.context.getSystemService((Class<Object>) AlarmManager.class);
                this.alarmManager = (AlarmManager) systemService;
                alarmManager = (AlarmManager) systemService;
            }
            if (alarmManager == null) {
                f9719f.warn("Cannot get AlarmManager, the pause auto-resume alarm is not scheduled");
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
            m11215c();
            AlarmManager.OnAlarmListener onAlarmListener = new AlarmManager.OnAlarmListener() { // from class: T0.d
                @Override // android.app.AlarmManager.OnAlarmListener
                public final void onAlarm() {
                    PauseAutoResumeWakeAlarm.m11213e(onAlarm);
                }
            };
            this.listener = onAlarmListener;
            if (m11214b(alarmManager)) {
                alarmManager.setExact(2, deadlineMillis, "pause-auto-resume", onAlarmListener, handler);
                f9719f.debug("Scheduled exact pause auto-resume alarm");
            } else {
                alarmManager.set(2, deadlineMillis, "pause-auto-resume", onAlarmListener, handler);
                f9719f.debug("Scheduled inexact pause auto-resume alarm");
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
