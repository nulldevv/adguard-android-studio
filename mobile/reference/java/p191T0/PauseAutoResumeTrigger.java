package p191T0;

import android.content.Context;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p064G3.DeviceScreenStateAssistant;
import p214V3.ScreenStateReceiver;
import p323e7.Unit;
import p407m3.Bus;
import p407m3.ScheduledWork;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: T0.c, reason: use source file name */
/* JADX INFO: compiled from: PauseAutoResumeTrigger.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001 B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010*R\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010+¨\u0006,"}, m34209d2 = {"LT0/c;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LG3/a;", "deviceScreenStateAssistant", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;LG3/a;Lm3/e;Lm3/N;)V", "", "deadlineMillis", "Lkotlin/Function0;", "Le7/E;", "onExpired", "h", "(JLt7/a;)V", "", DateTokenConverter.CONVERTER_KEY, "()Z", "LV3/a$b;", NotificationCompat.CATEGORY_EVENT, "g", "(LV3/a$b;)V", "f", "()V", "c", "e", "a", "LG3/a;", "b", "Lm3/N;", "Ljava/lang/Object;", "sync", "LT0/e;", "LT0/e;", "wakeAlarm", "Lm3/H;", "Lm3/H;", "timerTaskId", "J", "Lt7/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PauseAutoResumeTrigger {

    /* JADX INFO: renamed from: i */
    public static final Logger2 f9706i = LoggerFactory.f756a.m1215b(Reflection.m34216b(PauseAutoResumeTrigger.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DeviceScreenStateAssistant deviceScreenStateAssistant;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final PauseAutoResumeWakeAlarm wakeAlarm;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ScheduledWork timerTaskId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long deadlineMillis;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public InterfaceC10177a<Unit> onExpired;

    /* JADX INFO: renamed from: T0.c$a */
    /* JADX INFO: compiled from: PauseAutoResumeTrigger.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<ScreenStateReceiver.b, Unit> {
        public a(Object obj) {
            super(1, obj, PauseAutoResumeTrigger.class, "onScreenStateChanged", "onScreenStateChanged(Lcom/adguard/mobile/multikit/common/receiver/ScreenStateReceiver$ScreenStateChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m11211b(ScreenStateReceiver.b p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((PauseAutoResumeTrigger) this.receiver).m11209g(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ScreenStateReceiver.b bVar) {
            m11211b(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.c$c */
    /* JADX INFO: compiled from: PauseAutoResumeTrigger.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PauseAutoResumeTrigger.this.m11208f();
        }
    }

    /* JADX INFO: renamed from: T0.c$d */
    /* JADX INFO: compiled from: PauseAutoResumeTrigger.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final d f9715e = new d();

        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* JADX INFO: renamed from: T0.c$e */
    /* JADX INFO: compiled from: PauseAutoResumeTrigger.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PauseAutoResumeTrigger.this.m11208f();
        }
    }

    public PauseAutoResumeTrigger(Context context, DeviceScreenStateAssistant deviceScreenStateAssistant, Bus bus, Threading threading) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(deviceScreenStateAssistant, "deviceScreenStateAssistant");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.deviceScreenStateAssistant = deviceScreenStateAssistant;
        this.threading = threading;
        this.sync = new Object();
        this.wakeAlarm = new PauseAutoResumeWakeAlarm(context);
        this.onExpired = d.f9715e;
        bus.mo35002b(Reflection.m34216b(ScreenStateReceiver.b.class), false, false, true, new a(this));
    }

    /* JADX INFO: renamed from: c */
    public final void m11205c() {
        this.wakeAlarm.m11216d(this.deadlineMillis, new c());
    }

    /* JADX INFO: renamed from: d */
    public final boolean m11206d() {
        boolean zM11207e;
        synchronized (this.sync) {
            zM11207e = m11207e();
        }
        return zM11207e;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m11207e() {
        ScheduledWork scheduledWork = this.timerTaskId;
        boolean z9 = scheduledWork != null;
        if (z9) {
            if (scheduledWork != null) {
                scheduledWork.cancel();
            }
            this.timerTaskId = null;
            f9706i.debug("Cancelled pause auto-resume timer");
        }
        return z9 || this.wakeAlarm.m11215c();
    }

    /* JADX INFO: renamed from: f */
    public final void m11208f() {
        boolean zM11207e;
        synchronized (this.sync) {
            zM11207e = m11207e();
        }
        if (zM11207e) {
            this.onExpired.invoke();
        } else {
            f9706i.info("Pause auto-resume triggers are not armed anymore, skipping");
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m11209g(ScreenStateReceiver.b event) {
        synchronized (this.sync) {
            try {
                if (this.timerTaskId != null) {
                    if (event.getScreenTurnedOn()) {
                        this.wakeAlarm.m11215c();
                    } else {
                        m11205c();
                    }
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m11210h(long deadlineMillis, InterfaceC10177a<Unit> onExpired) {
        Intrinsics3.m34267g(onExpired, "onExpired");
        synchronized (this.sync) {
            try {
                m11207e();
                this.deadlineMillis = deadlineMillis;
                this.onExpired = onExpired;
                this.timerTaskId = this.threading.getBackground().mo34930a(deadlineMillis - SystemClock.elapsedRealtime(), new e());
                if (!this.deviceScreenStateAssistant.getScreenTurnedOn()) {
                    m11205c();
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
