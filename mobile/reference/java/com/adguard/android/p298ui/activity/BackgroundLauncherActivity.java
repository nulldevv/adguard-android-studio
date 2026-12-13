package com.adguard.android.p298ui.activity;

import androidx.core.app.NotificationCompat;
import com.adguard.android.service.vpn.LocalVpnService;
import com.adguard.android.storage.RoutingMode;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p026C5.C0280c;
import p132N1.RoutingActivity;
import p191T0.ProtectionManager;
import p191T0.StateInfo;
import p191T0.VpnPrepareState;
import p241Y0.ProtectionSettingsManager;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p407m3.Bus;
import p407m3.ChannelExtensions;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: BackgroundLauncherActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003R\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, m34209d2 = {"Lcom/adguard/android/ui/activity/BackgroundLauncherActivity;", "LN1/t;", "<init>", "()V", "Le7/E;", "N", "LT0/g;", "v", "Le7/g;", "O", "()LT0/g;", "protectionManager", "LY0/c;", "w", "P", "()LY0/c;", "protectionSettingsManager", "Lm3/e;", "x", "B", "()Lm3/e;", "bus", "Lm3/N;", "y", "Q", "()Lm3/N;", "threading", "z", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
    public static final Logger2 f16112A = LoggerFactory.f756a.m1215b(Reflection.m34216b(BackgroundLauncherActivity.class));

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.BackgroundLauncherActivity$b */
    /* JADX INFO: compiled from: BackgroundLauncherActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", NotificationCompat.CATEGORY_EVENT, "", "a", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4533b extends Lambda implements Function1<Object, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final C4533b f16118e = new C4533b();

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.BackgroundLauncherActivity$b$a */
        /* JADX INFO: compiled from: BackgroundLauncherActivity.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f16119a;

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
                f16119a = iArr;
            }
        }

        public C4533b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object event) {
            Intrinsics3.m34267g(event, "event");
            boolean z9 = true;
            if (!(event instanceof VpnPrepareState)) {
                if (event instanceof StateInfo) {
                    int i10 = a.f16119a[((StateInfo) event).getState().ordinal()];
                    if (i10 != 1 && i10 != 2 && i10 != 3) {
                        if (i10 != 4 && i10 != 5) {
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
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4534c extends Lambda implements InterfaceC10177a<ProtectionManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16120e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4534c(String str) {
            super(0);
            this.f16120e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T0.g, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final ProtectionManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(ProtectionManager.class), this.f16120e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.BackgroundLauncherActivity$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4535d extends Lambda implements InterfaceC10177a<ProtectionSettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16121e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4535d(String str) {
            super(0);
            this.f16121e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [Y0.c, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final ProtectionSettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(ProtectionSettingsManager.class), this.f16121e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.BackgroundLauncherActivity$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4536e extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16122e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4536e(String str) {
            super(0);
            this.f16122e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f16122e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.BackgroundLauncherActivity$f */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4537f extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16123e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4537f(String str) {
            super(0);
            this.f16123e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f16123e);
        }
    }

    public BackgroundLauncherActivity() {
        super("background-launcher");
        DI di = DI.f41138a;
        this.protectionManager = LazyJVM.m27662b(new C4534c(null));
        this.protectionSettingsManager = LazyJVM.m27662b(new C4535d(null));
        this.bus = LazyJVM.m27662b(new C4536e(null));
        this.threading = LazyJVM.m27662b(new C4537f(null));
    }

    /* JADX INFO: renamed from: B */
    private final Bus m17193B() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: Q */
    private final Threading m17194Q() {
        return (Threading) this.threading.getValue();
    }

    @Override // p474s4.RoutingActivity2
    /* JADX INFO: renamed from: N */
    public void mo17173N() {
        if (getIntent().getBooleanExtra("START_PROTECTION_FROM_NOTIFICATION", false)) {
            f16112A.info("Processing notification Connect button tap");
        } else {
            if (!getIntent().getBooleanExtra("START_PROTECTION_FROM_TILE", false)) {
                f16112A.warn("Unknown launch source");
                finish();
                return;
            }
            f16112A.info("Processing Quick Settings tile tap");
        }
        boolean z9 = m17196P().mo13726w3() == RoutingMode.LocalVpn && !LocalVpnService.INSTANCE.m17072o(this);
        m17195O().mo11299a(new C0280c<>(this));
        if (!z9) {
            finish();
        } else {
            ChannelExtensions.m35016a(m17193B(), m17194Q().getBackground(), 10000L, new KClass[]{Reflection.m34216b(VpnPrepareState.class), Reflection.m34216b(StateInfo.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : C4533b.f16118e, (496 & 256) != 0 ? null : null);
            finish();
        }
    }

    /* JADX INFO: renamed from: O */
    public final ProtectionManager m17195O() {
        return (ProtectionManager) this.protectionManager.getValue();
    }

    /* JADX INFO: renamed from: P */
    public final ProtectionSettingsManager m17196P() {
        return (ProtectionSettingsManager) this.protectionSettingsManager.getValue();
    }
}
