package p118N0;

import android.content.Context;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p016B6.InterfaceC0107a;
import p084J2.DeviceScreenStateAssistant;
import p219Y2.ScreenStateReceiver;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.ScheduledWork;
import p402p2.Threading;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: N0.c, reason: use source file name */
/* JADX INFO: compiled from: PauseAutoResumeTrigger.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001 B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010*R\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010+¨\u0006,"}, m19802d2 = {"LN0/c;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LJ2/a;", "deviceScreenStateAssistant", "Lp2/e;", "bus", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;LJ2/a;Lp2/e;Lp2/M;)V", "", "deadlineMillis", "Lkotlin/Function0;", "Lm6/E;", "onExpired", "h", "(JLB6/a;)V", "", DateTokenConverter.CONVERTER_KEY, "()Z", "LY2/a$b;", NotificationCompat.CATEGORY_EVENT, "g", "(LY2/a$b;)V", "f", "()V", "c", "e", "a", "LJ2/a;", "b", "Lp2/M;", "Ljava/lang/Object;", "sync", "LN0/e;", "LN0/e;", "wakeAlarm", "Lp2/G;", "Lp2/G;", "timerTaskId", "J", "LB6/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PauseAutoResumeTrigger {

    /* JADX INFO: renamed from: i */
    public static final Logger2 f3547i = LoggerFactory.f1319a.m1582b(Reflection.m19809b(PauseAutoResumeTrigger.class));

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
    public InterfaceC0107a<Unit> onExpired;

    /* JADX INFO: renamed from: N0.c$a */
    /* JADX INFO: compiled from: PauseAutoResumeTrigger.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<ScreenStateReceiver.b, Unit> {
        public a(Object obj) {
            super(1, obj, PauseAutoResumeTrigger.class, "onScreenStateChanged", "onScreenStateChanged(Lcom/adguard/mobile/multikit/common/receiver/ScreenStateReceiver$ScreenStateChanged;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ScreenStateReceiver.b bVar) {
            m4307t(bVar);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m4307t(ScreenStateReceiver.b p9) {
            Intrinsics.m19859f(p9, "p0");
            ((PauseAutoResumeTrigger) this.receiver).m4305g(p9);
        }
    }

    /* JADX INFO: renamed from: N0.c$c */
    /* JADX INFO: compiled from: PauseAutoResumeTrigger.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PauseAutoResumeTrigger.this.m4304f();
        }
    }

    /* JADX INFO: renamed from: N0.c$d */
    /* JADX INFO: compiled from: PauseAutoResumeTrigger.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final d f3556e = new d();

        public d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* JADX INFO: renamed from: N0.c$e */
    /* JADX INFO: compiled from: PauseAutoResumeTrigger.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {
        public e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PauseAutoResumeTrigger.this.m4304f();
        }
    }

    public PauseAutoResumeTrigger(Context context, DeviceScreenStateAssistant deviceScreenStateAssistant, Bus bus, Threading threading) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(deviceScreenStateAssistant, "deviceScreenStateAssistant");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
        this.deviceScreenStateAssistant = deviceScreenStateAssistant;
        this.threading = threading;
        this.sync = new Object();
        this.wakeAlarm = new PauseAutoResumeWakeAlarm(context);
        this.onExpired = d.f3556e;
        bus.mo23021c(Reflection.m19809b(ScreenStateReceiver.b.class), false, false, true, new a(this));
    }

    /* JADX INFO: renamed from: c */
    public final void m4301c() {
        this.wakeAlarm.m4312d(this.deadlineMillis, new c());
    }

    /* JADX INFO: renamed from: d */
    public final boolean m4302d() {
        boolean zM4303e;
        synchronized (this.sync) {
            zM4303e = m4303e();
        }
        return zM4303e;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m4303e() {
        ScheduledWork scheduledWork = this.timerTaskId;
        boolean z9 = scheduledWork != null;
        if (z9) {
            if (scheduledWork != null) {
                scheduledWork.cancel();
            }
            this.timerTaskId = null;
            f3547i.debug("Cancelled pause auto-resume timer");
        }
        return z9 || this.wakeAlarm.m4311c();
    }

    /* JADX INFO: renamed from: f */
    public final void m4304f() {
        boolean zM4303e;
        synchronized (this.sync) {
            zM4303e = m4303e();
        }
        if (zM4303e) {
            this.onExpired.invoke();
        } else {
            f3547i.info("Pause auto-resume triggers are not armed anymore, skipping");
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m4305g(ScreenStateReceiver.b event) {
        synchronized (this.sync) {
            try {
                if (this.timerTaskId != null) {
                    if (event.getScreenTurnedOn()) {
                        this.wakeAlarm.m4311c();
                    } else {
                        m4301c();
                    }
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m4306h(long deadlineMillis, InterfaceC0107a<Unit> onExpired) {
        Intrinsics.m19859f(onExpired, "onExpired");
        synchronized (this.sync) {
            try {
                m4303e();
                this.deadlineMillis = deadlineMillis;
                this.onExpired = onExpired;
                this.timerTaskId = this.threading.getBackground().mo22950d(deadlineMillis - SystemClock.elapsedRealtime(), new e());
                if (!this.deviceScreenStateAssistant.getScreenTurnedOn()) {
                    m4301c();
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
