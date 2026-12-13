package p084J2;

import android.content.Context;
import android.os.PowerManager;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p016B6.InterfaceC0107a;
import p219Y2.ScreenStateReceiver;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p402p2.Bus;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: J2.a, reason: use source file name */
/* JADX INFO: compiled from: DeviceScreenStateAssistant.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0015\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000f¨\u0006\u001b"}, m19802d2 = {"LJ2/a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lp2/e;", "bus", "<init>", "(Landroid/content/Context;Lp2/e;)V", "LY2/a$b;", NotificationCompat.CATEGORY_EVENT, "Lm6/E;", "e", "(LY2/a$b;)V", "", DateTokenConverter.CONVERTER_KEY, "()Z", "a", "Z", "b", "setScreenTurnedOn", "(Z)V", "screenTurnedOn", "", "J", "screenStateChangeTime", "c", "isIdle", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DeviceScreenStateAssistant {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f2432d = LoggerFactory.f1319a.m1582b(Reflection.m19809b(DeviceScreenStateAssistant.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public volatile boolean screenTurnedOn;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public long screenStateChangeTime;

    /* JADX INFO: renamed from: J2.a$a */
    /* JADX INFO: compiled from: DeviceScreenStateAssistant.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public static final a f2435e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "The Android Power manager not found by unexpected reason, the Android version: " + AndroidVersion.f18740a.m21830c() + ". The default screen state is false";
        }
    }

    /* JADX INFO: renamed from: J2.a$b */
    /* JADX INFO: compiled from: DeviceScreenStateAssistant.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<ScreenStateReceiver.b, Unit> {
        public b(Object obj) {
            super(1, obj, DeviceScreenStateAssistant.class, "onScreenStateChanged", "onScreenStateChanged(Lcom/adguard/mobile/multikit/common/receiver/ScreenStateReceiver$ScreenStateChanged;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ScreenStateReceiver.b bVar) {
            m2918t(bVar);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m2918t(ScreenStateReceiver.b p9) {
            Intrinsics.m19859f(p9, "p0");
            ((DeviceScreenStateAssistant) this.receiver).m2917e(p9);
        }
    }

    public DeviceScreenStateAssistant(Context context, Bus bus) {
        PowerManager powerManager;
        boolean z9;
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(bus, "bus");
        f2432d.debug("Device screen manager is initializing…");
        try {
            Object systemService = context.getSystemService("power");
            powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        } catch (SecurityException e9) {
            f2432d.warn("Error getting PowerManager", e9);
        }
        Boolean boolValueOf = powerManager != null ? Boolean.valueOf(powerManager.isInteractive()) : null;
        if (Intrinsics.m19854a(boolValueOf, Boolean.TRUE)) {
            z9 = true;
        } else {
            if (!Intrinsics.m19854a(boolValueOf, Boolean.FALSE)) {
                if (boolValueOf != null) {
                    throw new NoWhenBranchMatchedException();
                }
                f2432d.mo1493e(a.f2435e);
            }
            z9 = false;
        }
        this.screenTurnedOn = z9;
        bus.mo23021c(Reflection.m19809b(ScreenStateReceiver.b.class), false, false, true, new b(this));
        f2432d.info("Device Screen manager is initialized");
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getScreenTurnedOn() {
        return this.screenTurnedOn;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m2915c() {
        return !this.screenTurnedOn && m2916d();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2916d() {
        return System.currentTimeMillis() - this.screenStateChangeTime > 60000;
    }

    /* JADX INFO: renamed from: e */
    public final void m2917e(ScreenStateReceiver.b event) {
        boolean screenTurnedOn = event.getScreenTurnedOn();
        if (this.screenTurnedOn == screenTurnedOn) {
            return;
        }
        f2432d.info("Device screen state changed to " + screenTurnedOn);
        this.screenTurnedOn = screenTurnedOn;
        this.screenStateChangeTime = System.currentTimeMillis();
    }
}
