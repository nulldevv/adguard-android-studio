package p554I2;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p094J3.EventsManager;
import p126M5.TelemetryViewModel;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.ChannelExtensions;
import p407m3.ScheduledWork;
import p407m3.Threading;
import p425o.AndroidPermissionManager;
import p488t7.InterfaceC10177a;
import p544z.EventName2;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: I2.O, reason: use source file name */
/* JADX INFO: compiled from: PermissionsForAutoUpdateViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002+\u0016B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\"R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020&0%8\u0006¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\b(\u0010)¨\u0006,"}, m34209d2 = {"LI2/O;", "LM5/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lo/a;", "androidPermissionManager", "LJ3/t;", "eventsManager", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;Lo/a;LJ3/t;Lm3/e;Lm3/N;)V", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "()V", "", "delay", "Lm3/H;", "e", "(J)Lm3/H;", "b", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "c", "Lo/a;", "g", "()Lo/a;", DateTokenConverter.CONVERTER_KEY, "LJ3/t;", "getEventsManager", "()LJ3/t;", "Lm3/e;", "f", "Lm3/N;", "Lg5/l;", "LI2/O$b;", "Lg5/l;", "h", "()Lg5/l;", "permissionsLiveData", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PermissionsForAutoUpdateViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final AndroidPermissionManager androidPermissionManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final EventsManager eventsManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final RealTimeLiveData<b> permissionsLiveData;

    /* JADX INFO: renamed from: I2.O$a, reason: from toString */
    /* JADX INFO: compiled from: PermissionsForAutoUpdateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"LI2/O$a;", "", "Lz/d;", "eventName", "Lz/e;", "refererPage", "<init>", "(Lz/d;Lz/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lz/d;", "()Lz/d;", "b", "Lz/e;", "()Lz/e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BatterySettingsDialogShownEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final EventName2 eventName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final EventRefererPage refererPage;

        public BatterySettingsDialogShownEvent(EventName2 eventName, EventRefererPage refererPage) {
            Intrinsics3.m34267g(eventName, "eventName");
            Intrinsics3.m34267g(refererPage, "refererPage");
            this.eventName = eventName;
            this.refererPage = refererPage;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final EventName2 getEventName() {
            return this.eventName;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final EventRefererPage getRefererPage() {
            return this.refererPage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BatterySettingsDialogShownEvent)) {
                return false;
            }
            BatterySettingsDialogShownEvent batterySettingsDialogShownEvent = (BatterySettingsDialogShownEvent) other;
            return this.eventName == batterySettingsDialogShownEvent.eventName && this.refererPage == batterySettingsDialogShownEvent.refererPage;
        }

        public int hashCode() {
            return (this.eventName.hashCode() * 31) + this.refererPage.hashCode();
        }

        public String toString() {
            return "BatterySettingsDialogShownEvent(eventName=" + this.eventName + ", refererPage=" + this.refererPage + ")";
        }
    }

    /* JADX INFO: renamed from: I2.O$b */
    /* JADX INFO: compiled from: PermissionsForAutoUpdateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m34209d2 = {"LI2/O$b;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "LI2/O$b$a;", "LI2/O$b$b;", "LI2/O$b$c;", "LI2/O$b$d;", "LI2/O$b$e;", "LI2/O$b$f;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class b {

        /* JADX INFO: renamed from: I2.O$b$a */
        /* JADX INFO: compiled from: PermissionsForAutoUpdateViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/O$b$a;", "LI2/O$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            public static final a f4030a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.O$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PermissionsForAutoUpdateViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/O$b$b;", "LI2/O$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10916b extends b {

            /* JADX INFO: renamed from: a */
            public static final C10916b f4031a = new C10916b();

            public C10916b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.O$b$c */
        /* JADX INFO: compiled from: PermissionsForAutoUpdateViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/O$b$c;", "LI2/O$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends b {

            /* JADX INFO: renamed from: a */
            public static final c f4032a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.O$b$d */
        /* JADX INFO: compiled from: PermissionsForAutoUpdateViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/O$b$d;", "LI2/O$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d extends b {

            /* JADX INFO: renamed from: a */
            public static final d f4033a = new d();

            public d() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.O$b$e */
        /* JADX INFO: compiled from: PermissionsForAutoUpdateViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/O$b$e;", "LI2/O$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class e extends b {

            /* JADX INFO: renamed from: a */
            public static final e f4034a = new e();

            public e() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.O$b$f */
        /* JADX INFO: compiled from: PermissionsForAutoUpdateViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/O$b$f;", "LI2/O$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class f extends b {

            /* JADX INFO: renamed from: a */
            public static final f f4035a = new f();

            public f() {
                super(null);
            }
        }

        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: I2.O$c */
    /* JADX INFO: compiled from: PermissionsForAutoUpdateViewModel.kt */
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
            b bVar;
            BatterySettingsDialogShownEvent batterySettingsDialogShownEvent;
            boolean zMo35461a = PermissionsForAutoUpdateViewModel.this.getAndroidPermissionManager().mo35461a();
            boolean zMo35462b = PermissionsForAutoUpdateViewModel.this.getAndroidPermissionManager().mo35462b();
            if (!zMo35461a && !zMo35462b) {
                bVar = b.C10916b.f4031a;
            } else if (zMo35461a) {
                bVar = !zMo35462b ? b.d.f4033a : b.c.f4032a;
            } else {
                bVar = b.a.f4030a;
            }
            PermissionsForAutoUpdateViewModel.this.m5133h().postValue(bVar);
            if ((Intrinsics3.m34262b(bVar, b.c.f4032a) || Intrinsics3.m34262b(bVar, b.a.f4030a)) && (batterySettingsDialogShownEvent = (BatterySettingsDialogShownEvent) ChannelExtensions.m35016a(PermissionsForAutoUpdateViewModel.this.bus, PermissionsForAutoUpdateViewModel.this.threading.getBackground(), 100L, new KClass[]{Reflection.m34216b(BatterySettingsDialogShownEvent.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : true, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : null)) != null) {
                PermissionsForAutoUpdateViewModel.this.bus.mo35004d(Reflection.m34216b(BatterySettingsDialogShownEvent.class));
                PermissionsForAutoUpdateViewModel.this.m7880a(batterySettingsDialogShownEvent.getEventName(), batterySettingsDialogShownEvent.getRefererPage());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionsForAutoUpdateViewModel(Context context, AndroidPermissionManager androidPermissionManager, EventsManager eventsManager, Bus bus, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(androidPermissionManager, "androidPermissionManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.androidPermissionManager = androidPermissionManager;
        this.eventsManager = eventsManager;
        this.bus = bus;
        this.threading = threading;
        this.permissionsLiveData = new RealTimeLiveData<>();
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ ScheduledWork m5130f(PermissionsForAutoUpdateViewModel permissionsForAutoUpdateViewModel, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        return permissionsForAutoUpdateViewModel.m5131e(j10);
    }

    /* JADX INFO: renamed from: e */
    public final ScheduledWork m5131e(long delay) {
        return this.threading.getBackground().mo34930a(delay, new c());
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final AndroidPermissionManager getAndroidPermissionManager() {
        return this.androidPermissionManager;
    }

    /* JADX INFO: renamed from: h */
    public final RealTimeLiveData<b> m5133h() {
        return this.permissionsLiveData;
    }

    /* JADX INFO: renamed from: i */
    public final void m5134i() {
        this.permissionsLiveData.postValue(b.f.f4035a);
    }
}
