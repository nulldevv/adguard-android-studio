package com.adguard.android.p269ui.activity;

import androidx.core.app.NotificationCompat;
import com.adguard.android.service.vpn.LocalVpnService;
import com.adguard.android.storage.RoutingMode;
import p016B6.InterfaceC0107a;
import p020C1.RoutingActivity;
import p118N0.ProtectionManager;
import p118N0.StateInfo;
import p118N0.VpnPrepareState;
import p163S0.ProtectionSettingsManager;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
import p402p2.Bus;
import p402p2.ChannelExtensions;
import p402p2.Threading;
import p492y2.DI;
import p494y4.C7577c;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: compiled from: BackgroundLauncherActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003R\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, m19802d2 = {"Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;", "LC1/g;", "<init>", "()V", "Lm6/E;", "F", "LN0/g;", "v", "Lm6/g;", "G", "()LN0/g;", "protectionManager", "LS0/a;", "w", "H", "()LS0/a;", "protectionSettingsManager", "Lp2/e;", "x", "u", "()Lp2/e;", "bus", "Lp2/M;", "y", "I", "()Lp2/M;", "threading", "z", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class BackgroundLauncherActivity extends RoutingActivity {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Lazy5 protectionManager;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Lazy5 protectionSettingsManager;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: A */
    public static final Logger2 f9623A = LoggerFactory.f1319a.m1582b(Reflection.m19809b(BackgroundLauncherActivity.class));

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.BackgroundLauncherActivity$b */
    /* JADX INFO: compiled from: BackgroundLauncherActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", NotificationCompat.CATEGORY_EVENT, "", "a", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3691b extends Lambda implements Function1<Object, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final C3691b f9629e = new C3691b();

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.BackgroundLauncherActivity$b$a */
        /* JADX INFO: compiled from: BackgroundLauncherActivity.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f9630a;

            static {
                int[] iArr = new int[StateInfo.d.values().length];
                try {
                    iArr[StateInfo.d.Stopped.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StateInfo.d.Started.ordinal()] = 2;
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
                f9630a = iArr;
            }
        }

        public C3691b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object event) {
            Intrinsics.m19859f(event, "event");
            boolean z9 = true;
            if (!(event instanceof VpnPrepareState)) {
                if (event instanceof StateInfo) {
                    int i9 = a.f9630a[((StateInfo) event).getState().ordinal()];
                    if (i9 != 1 && i9 != 2 && i9 != 3) {
                        if (i9 != 4 && i9 != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        z9 = false;
                    }
                } else {
                    z9 = false;
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.BackgroundLauncherActivity$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3692c extends Lambda implements InterfaceC0107a<ProtectionManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9631e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3692c(String str) {
            super(0);
            this.f9631e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [N0.g, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final ProtectionManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(ProtectionManager.class), this.f9631e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.BackgroundLauncherActivity$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3693d extends Lambda implements InterfaceC0107a<ProtectionSettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9632e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3693d(String str) {
            super(0);
            this.f9632e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [S0.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final ProtectionSettingsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(ProtectionSettingsManager.class), this.f9632e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.BackgroundLauncherActivity$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3694e extends Lambda implements InterfaceC0107a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9633e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3694e(String str) {
            super(0);
            this.f9633e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.e] */
        @Override // p016B6.InterfaceC0107a
        public final Bus invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Bus.class), this.f9633e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.BackgroundLauncherActivity$f */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3695f extends Lambda implements InterfaceC0107a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9634e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3695f(String str) {
            super(0);
            this.f9634e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.M] */
        @Override // p016B6.InterfaceC0107a
        public final Threading invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Threading.class), this.f9634e);
        }
    }

    public BackgroundLauncherActivity() {
        super("background-launcher");
        DI di = DI.f21784a;
        this.protectionManager = LazyJVM.m21605a(new C3692c(null));
        this.protectionSettingsManager = LazyJVM.m21605a(new C3693d(null));
        this.bus = LazyJVM.m21605a(new C3694e(null));
        this.threading = LazyJVM.m21605a(new C3695f(null));
    }

    /* JADX INFO: renamed from: I */
    private final Threading m10995I() {
        return (Threading) this.threading.getValue();
    }

    @Override // p463v3.RoutingActivity2
    /* JADX INFO: renamed from: F */
    public void mo10976F() {
        if (getIntent().getBooleanExtra("START_PROTECTION_FROM_NOTIFICATION", false)) {
            f9623A.info("Processing notification Connect button tap");
        } else {
            if (!getIntent().getBooleanExtra("START_PROTECTION_FROM_TILE", false)) {
                f9623A.warn("Unknown launch source");
                finish();
                return;
            }
            f9623A.info("Processing Quick Settings tile tap");
        }
        boolean z9 = m10997H().mo5914q0() == RoutingMode.LocalVpn && !LocalVpnService.INSTANCE.m10951o(this);
        m10996G().mo4397b(new C7577c<>(this));
        if (!z9) {
            finish();
        } else {
            ChannelExtensions.m23033a(m10998u(), m10995I().getBackground(), 10000L, new KClass[]{Reflection.m19809b(VpnPrepareState.class), Reflection.m19809b(StateInfo.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : C3691b.f9629e, (496 & 256) != 0 ? null : null);
            finish();
        }
    }

    /* JADX INFO: renamed from: G */
    public final ProtectionManager m10996G() {
        return (ProtectionManager) this.protectionManager.getValue();
    }

    /* JADX INFO: renamed from: H */
    public final ProtectionSettingsManager m10997H() {
        return (ProtectionSettingsManager) this.protectionSettingsManager.getValue();
    }

    /* JADX INFO: renamed from: u */
    public final Bus m10998u() {
        return (Bus) this.bus.getValue();
    }
}
