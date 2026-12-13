package p064G3;

import android.content.Context;
import android.os.PowerManager;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p214V3.ScreenStateReceiver;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p385k3.AndroidVersion;
import p407m3.Bus;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: G3.a, reason: use source file name */
/* JADX INFO: compiled from: DeviceScreenStateAssistant.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0015\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000f¨\u0006\u001b"}, m34209d2 = {"LG3/a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm3/e;", "bus", "<init>", "(Landroid/content/Context;Lm3/e;)V", "LV3/a$b;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "e", "(LV3/a$b;)V", "", DateTokenConverter.CONVERTER_KEY, "()Z", "a", "Z", "b", "setScreenTurnedOn", "(Z)V", "screenTurnedOn", "", "J", "screenStateChangeTime", "c", "isIdle", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DeviceScreenStateAssistant {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f2604d = LoggerFactory.f756a.m1215b(Reflection.m34216b(DeviceScreenStateAssistant.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public volatile boolean screenTurnedOn;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public long screenStateChangeTime;

    /* JADX INFO: renamed from: G3.a$a */
    /* JADX INFO: compiled from: DeviceScreenStateAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public static final a f2607e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "The Android Power manager not found by unexpected reason, the Android version: " + AndroidVersion.f36465a.m33746c() + ". The default screen state is false";
        }
    }

    /* JADX INFO: renamed from: G3.a$b */
    /* JADX INFO: compiled from: DeviceScreenStateAssistant.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<ScreenStateReceiver.b, Unit> {
        public b(Object obj) {
            super(1, obj, DeviceScreenStateAssistant.class, "onScreenStateChanged", "onScreenStateChanged(Lcom/adguard/mobile/multikit/common/receiver/ScreenStateReceiver$ScreenStateChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m3759b(ScreenStateReceiver.b p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((DeviceScreenStateAssistant) this.receiver).m3758e(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ScreenStateReceiver.b bVar) {
            m3759b(bVar);
            return Unit.f31232a;
        }
    }

    public DeviceScreenStateAssistant(Context context, Bus bus) {
        PowerManager powerManager;
        boolean z9;
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(bus, "bus");
        f2604d.debug("Device screen manager is initializing…");
        try {
            Object systemService = context.getSystemService("power");
            powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        } catch (SecurityException e10) {
            f2604d.warn("Error getting PowerManager", e10);
        }
        Boolean boolValueOf = powerManager != null ? Boolean.valueOf(powerManager.isInteractive()) : null;
        if (Intrinsics3.m34262b(boolValueOf, Boolean.TRUE)) {
            z9 = true;
        } else {
            if (!Intrinsics3.m34262b(boolValueOf, Boolean.FALSE)) {
                if (boolValueOf != null) {
                    throw new NoWhenBranchMatchedException();
                }
                f2604d.mo1123d(a.f2607e);
            }
            z9 = false;
        }
        this.screenTurnedOn = z9;
        bus.mo35002b(Reflection.m34216b(ScreenStateReceiver.b.class), false, false, true, new b(this));
        f2604d.info("Device Screen manager is initialized");
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getScreenTurnedOn() {
        return this.screenTurnedOn;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3756c() {
        return !this.screenTurnedOn && m3757d();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3757d() {
        return System.currentTimeMillis() - this.screenStateChangeTime > 60000;
    }

    /* JADX INFO: renamed from: e */
    public final void m3758e(ScreenStateReceiver.b event) {
        boolean screenTurnedOn = event.getScreenTurnedOn();
        if (this.screenTurnedOn == screenTurnedOn) {
            return;
        }
        f2604d.info("Device screen state changed to " + screenTurnedOn);
        this.screenTurnedOn = screenTurnedOn;
        this.screenStateChangeTime = System.currentTimeMillis();
    }
}
