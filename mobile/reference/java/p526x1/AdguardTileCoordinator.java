package p526x1;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.activity.BackgroundLauncherActivity;
import com.adguard.android.p298ui.activity.SplashActivity;
import com.adguard.android.service.AdguardTileService;
import com.adguard.android.service.vpn.LocalVpnService;
import com.adguard.android.storage.RoutingMode;
import kotlin.AsyncLoggerDecorator;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p191T0.ProtectionManager;
import p191T0.ProtectionStarter;
import p191T0.StateInfo;
import p241Y0.ProtectionSettingsManager;
import p262a1.SettingsManager;
import p315e.C7989e;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p343g5.Navigation2;
import p385k3.AndroidVersion;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: x1.b, reason: use source file name */
/* JADX INFO: compiled from: AdguardTileCoordinator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 @2\u00020\u0001:\u0001,B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0016J\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u0016J\r\u0010\u001a\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u0016J\r\u0010\u001b\u001a\u00020\u0012¢\u0006\u0004\b\u001b\u0010\u0016J\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b \u0010\u0016J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0012H\u0002¢\u0006\u0004\b&\u0010\u0016J\u000f\u0010'\u001a\u00020\u0012H\u0002¢\u0006\u0004\b'\u0010\u0016J\u000f\u0010(\u001a\u00020\u0012H\u0003¢\u0006\u0004\b(\u0010\u0016J\u000f\u0010)\u001a\u00020\u0012H\u0002¢\u0006\u0004\b)\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006A"}, m34209d2 = {"Lx1/b;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm3/e;", "bus", "LT0/g;", "protectionManager", "LY0/c;", "protectionSettingsManager", "La1/a;", "settingsManager", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;Lm3/e;LT0/g;LY0/c;La1/a;Lm3/N;)V", "Lcom/adguard/android/service/AdguardTileService;", NotificationCompat.CATEGORY_SERVICE, "Le7/E;", "q", "(Lcom/adguard/android/service/AdguardTileService;)V", "r", "()V", "u", "v", "s", "t", "n", "LT0/i;", "stateInfo", "p", "(LT0/i;)V", "w", "LT0/i$d;", "protectionState", "", "y", "(LT0/i$d;)I", "x", "z", "A", "o", "a", "Landroid/content/Context;", "b", "LT0/g;", "c", "LY0/c;", DateTokenConverter.CONVERTER_KEY, "La1/a;", "Lm3/L;", "e", "Lm3/L;", "singleThread", "f", "Lcom/adguard/android/service/AdguardTileService;", "tileService", "", "g", "Z", "listening", "h", "LT0/i$d;", "lastState", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AdguardTileCoordinator {

    /* JADX INFO: renamed from: j */
    public static final Logger2 f41708j = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(AdguardTileCoordinator.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ProtectionManager protectionManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public AdguardTileService tileService;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean listening;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public StateInfo.d lastState;

    /* JADX INFO: renamed from: x1.b$a */
    /* JADX INFO: compiled from: AdguardTileCoordinator.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
        public a(Object obj) {
            super(1, obj, AdguardTileCoordinator.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m39787b(StateInfo p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((AdguardTileCoordinator) this.receiver).m39776p(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m39787b(stateInfo);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: x1.b$c */
    /* JADX INFO: compiled from: AdguardTileCoordinator.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41717a;

        static {
            int[] iArr = new int[StateInfo.d.values().length];
            try {
                iArr[StateInfo.d.Started.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateInfo.d.Stopped.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateInfo.d.Paused.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StateInfo.d.Starting.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StateInfo.d.Restarting.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f41717a = iArr;
        }
    }

    /* JADX INFO: renamed from: x1.b$d */
    /* JADX INFO: compiled from: AdguardTileCoordinator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {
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
            if (!AdguardTileCoordinator.this.settingsManager.mo14294r7()) {
                AdguardTileCoordinator.this.m39775o();
            } else if (AdguardTileCoordinator.this.protectionManager.m11337z0()) {
                AdguardTileCoordinator.this.m39786z();
            } else {
                AdguardTileCoordinator.f41708j.info("User stopping protection via tile");
                AdguardTileCoordinator.this.protectionManager.m11307d1();
            }
        }
    }

    /* JADX INFO: renamed from: x1.b$e */
    /* JADX INFO: compiled from: AdguardTileCoordinator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StateInfo f41719e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AdguardTileCoordinator f41720i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(StateInfo stateInfo, AdguardTileCoordinator adguardTileCoordinator) {
            super(0);
            this.f41719e = stateInfo;
            this.f41720i = adguardTileCoordinator;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f41719e.getState() == this.f41720i.lastState) {
                return;
            }
            this.f41720i.lastState = this.f41719e.getState();
            AdguardTileCoordinator.f41708j.info("Protection state changed: " + this.f41719e.getState());
            if (this.f41720i.listening) {
                this.f41720i.m39783w();
            } else {
                this.f41720i.m39784x();
            }
        }
    }

    /* JADX INFO: renamed from: x1.b$f */
    /* JADX INFO: compiled from: AdguardTileCoordinator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AdguardTileService f41722i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AdguardTileService adguardTileService) {
            super(0);
            this.f41722i = adguardTileService;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AdguardTileCoordinator.this.tileService = this.f41722i;
        }
    }

    /* JADX INFO: renamed from: x1.b$g */
    /* JADX INFO: compiled from: AdguardTileCoordinator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {
        public g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AdguardTileCoordinator.this.tileService = null;
            AdguardTileCoordinator.this.listening = false;
        }
    }

    /* JADX INFO: renamed from: x1.b$h */
    /* JADX INFO: compiled from: AdguardTileCoordinator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {
        public h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AdguardTileCoordinator.f41708j.info("Adguard tile is now visible");
            AdguardTileCoordinator.this.listening = true;
            AdguardTileCoordinator.this.m39783w();
        }
    }

    /* JADX INFO: renamed from: x1.b$i */
    /* JADX INFO: compiled from: AdguardTileCoordinator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {
        public i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AdguardTileCoordinator.f41708j.info("Adguard tile is no longer visible");
            AdguardTileCoordinator.this.listening = false;
        }
    }

    /* JADX INFO: renamed from: x1.b$j */
    /* JADX INFO: compiled from: AdguardTileCoordinator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {
        public j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AdguardTileCoordinator.f41708j.info("Adguard tile added to Quick Settings");
            AdguardTileCoordinator.this.m39783w();
        }
    }

    /* JADX INFO: renamed from: x1.b$k */
    /* JADX INFO: compiled from: AdguardTileCoordinator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final k f41727e = new k();

        public k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AdguardTileCoordinator.f41708j.info("Adguard tile removed from Quick Settings");
        }
    }

    public AdguardTileCoordinator(Context context, Bus bus, ProtectionManager protectionManager, ProtectionSettingsManager protectionSettingsManager, SettingsManager settingsManager, Threading threading) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(protectionManager, "protectionManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.protectionManager = protectionManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.settingsManager = settingsManager;
        this.singleThread = threading.mo34954b("adguard-tile");
        bus.mo35002b(Reflection.m34216b(StateInfo.class), false, true, true, new a(this));
        f41708j.info("AdguardTileCoordinator initialized");
    }

    @SuppressLint({"StartActivityAndCollapseDeprecated"})
    /* JADX INFO: renamed from: A */
    public final void m39773A() {
        f41708j.info("VPN profile not prepared, starting via activity");
        AdguardTileService adguardTileService = this.tileService;
        if (adguardTileService == null) {
            return;
        }
        Intent intent = new Intent(this.context, (Class<?>) BackgroundLauncherActivity.class);
        intent.putExtra("START_PROTECTION_FROM_TILE", true);
        intent.addFlags(276824064);
        if (AndroidVersion.f36465a.m33753j()) {
            adguardTileService.startActivityAndCollapse(PendingIntent.getActivity(this.context, 0, intent, 201326592));
        } else {
            adguardTileService.startActivityAndCollapse(intent);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m39774n() {
        this.singleThread.mo34931d(new d());
    }

    /* JADX INFO: renamed from: o */
    public final void m39775o() {
        f41708j.info("Application is not configured, navigating to splash activity");
        Navigation2.m29032x(Navigation2.f32346a, this.context, SplashActivity.class, null, null, null, 0, 60, null);
    }

    /* JADX INFO: renamed from: p */
    public final void m39776p(StateInfo stateInfo) {
        this.singleThread.mo34931d(new e(stateInfo, this));
    }

    /* JADX INFO: renamed from: q */
    public final void m39777q(AdguardTileService service) {
        Intrinsics3.m34267g(service, "service");
        this.singleThread.mo34931d(new f(service));
    }

    /* JADX INFO: renamed from: r */
    public final void m39778r() {
        this.singleThread.mo34931d(new g());
    }

    /* JADX INFO: renamed from: s */
    public final void m39779s() {
        this.singleThread.mo34931d(new h());
    }

    /* JADX INFO: renamed from: t */
    public final void m39780t() {
        this.singleThread.mo34931d(new i());
    }

    /* JADX INFO: renamed from: u */
    public final void m39781u() {
        this.singleThread.mo34931d(new j());
    }

    /* JADX INFO: renamed from: v */
    public final void m39782v() {
        this.singleThread.mo34931d(k.f41727e);
    }

    /* JADX INFO: renamed from: w */
    public final void m39783w() {
        int state;
        int iM39785y;
        AdguardTileService adguardTileService = this.tileService;
        Tile qsTile = adguardTileService != null ? adguardTileService.getQsTile() : null;
        if (qsTile == null || (state = qsTile.getState()) == (iM39785y = m39785y(this.protectionManager.m11330s0().getState()))) {
            return;
        }
        qsTile.setState(iM39785y);
        f41708j.info("Tile state: " + state + " -> " + iM39785y);
        qsTile.setIcon(Icon.createWithResource(this.context, C7989e.f27357J));
        qsTile.updateTile();
    }

    /* JADX INFO: renamed from: x */
    public final void m39784x() {
        try {
            TileService.requestListeningState(this.context, new ComponentName(this.context, (Class<?>) AdguardTileService.class));
        } catch (Exception e10) {
            f41708j.warn("Failed to request tile listening state", e10);
        }
    }

    /* JADX INFO: renamed from: y */
    public final int m39785y(StateInfo.d protectionState) {
        int i10 = c.f41717a[protectionState.ordinal()];
        if (i10 == 1) {
            return 2;
        }
        if (i10 == 2 || i10 == 3) {
            return 1;
        }
        if (i10 == 4 || i10 == 5) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: z */
    public final void m39786z() {
        Logger2 logger2 = f41708j;
        logger2.info("User starting protection via tile");
        if (this.protectionSettingsManager.mo13726w3() == RoutingMode.LocalVpn && !LocalVpnService.INSTANCE.m17072o(this.context)) {
            m39773A();
        } else {
            logger2.info("Starting protection directly");
            ProtectionStarter.a.m11396a(this.protectionManager, null, 1, null);
        }
    }
}
