package com.adguard.android.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.service.StartOnBootService;
import p016B6.InterfaceC0107a;
import p118N0.ProtectionManager;
import p118N0.ProtectionStarter;
import p163S0.ProtectionSettingsManager;
import p181U0.SettingsManager;
import p191V1.ContextExtensions;
import p228Z2.Respawner;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.ChannelExtensions;
import p402p2.Future;
import p402p2.Threading;
import p492y2.DI;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: compiled from: BootUpReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ,2\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\b*\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\"R\u001b\u0010\u0010\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010&R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0016\u001a\u0004\b)\u0010*¨\u0006-"}, m19802d2 = {"Lcom/adguard/android/receiver/BootUpReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Lm6/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lkotlin/Function0;", "payload", "n", "(Landroid/content/Context;LB6/a;)V", "Lp2/e;", "bus", "", "m", "(Landroid/content/Context;Lp2/e;)Z", "LS0/a;", "a", "Lm6/g;", "j", "()LS0/a;", "protectionSettingsManager", "LU0/a;", "b", "k", "()LU0/a;", "settingsManager", "LN0/g;", "c", IntegerTokenConverter.CONVERTER_KEY, "()LN0/g;", "protectionManager", DateTokenConverter.CONVERTER_KEY, "h", "()Lp2/e;", "Lp2/M;", "e", "l", "()Lp2/M;", "threading", "f", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class BootUpReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f9373g = LoggerFactory.f1319a.m1582b(Reflection.m19809b(BootUpReceiver.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy5 protectionSettingsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy5 protectionManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$b */
    /* JADX INFO: compiled from: BootUpReceiver.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3585b extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f9379e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f9380i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ BootUpReceiver f9381j;

        /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$b$a */
        /* JADX INFO: compiled from: BootUpReceiver.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f9382e = new a();

            public a() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                BootUpReceiver.f9373g.info("Failed to start foreground service");
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$b$b */
        /* JADX INFO: compiled from: BootUpReceiver.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f9383e = new b();

            public b() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                BootUpReceiver.f9373g.info("Last protection state is disabled, do nothing");
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$b$c */
        /* JADX INFO: compiled from: BootUpReceiver.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f9384e = new c();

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
                BootUpReceiver.f9373g.info("Start on boot is disabled, do nothing");
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$b$d */
        /* JADX INFO: compiled from: BootUpReceiver.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BootUpReceiver f9385e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(BootUpReceiver bootUpReceiver) {
                super(0);
                this.f9385e = bootUpReceiver;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ProtectionStarter.a.m4492a(this.f9385e.m10735i(), null, 1, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3585b(Intent intent, Context context, BootUpReceiver bootUpReceiver) {
            super(0);
            this.f9379e = intent;
            this.f9380i = context;
            this.f9381j = bootUpReceiver;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BootUpReceiver.f9373g.info("Receiver got an action " + this.f9379e.getAction());
            if (Intrinsics.m19854a("android.intent.action.BOOT_COMPLETED", this.f9379e.getAction()) || Intrinsics.m19854a("android.intent.action.QUICKBOOT_POWERON", this.f9379e.getAction()) || Intrinsics.m19854a("com.htc.intent.action.QUICKBOOT_POWERON", this.f9379e.getAction()) || Intrinsics.m19854a("android.intent.action.MY_PACKAGE_REPLACED", this.f9379e.getAction())) {
                Future<Unit> futureM8434g = Respawner.f6781a.m8434g(ContextExtensions.m6944a(this.f9380i));
                BootUpReceiver bootUpReceiver = this.f9381j;
                if (!bootUpReceiver.m10739m(this.f9380i, bootUpReceiver.m10734h())) {
                    this.f9381j.m10740n(this.f9380i, a.f9382e);
                    return;
                }
                if (!this.f9381j.m10736j().mo5915r()) {
                    this.f9381j.m10740n(this.f9380i, b.f9383e);
                    return;
                }
                if (!this.f9381j.m10737k().mo6453i0()) {
                    this.f9381j.m10740n(this.f9380i, c.f9384e);
                    return;
                }
                if (futureM8434g != null) {
                    futureM8434g.m23065c();
                }
                BootUpReceiver.f9373g.info("Start Core manager on boot");
                BootUpReceiver bootUpReceiver2 = this.f9381j;
                bootUpReceiver2.m10740n(this.f9380i, new d(bootUpReceiver2));
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3586c extends Lambda implements InterfaceC0107a<ProtectionSettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9386e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3586c(String str) {
            super(0);
            this.f9386e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [S0.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final ProtectionSettingsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(ProtectionSettingsManager.class), this.f9386e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3587d extends Lambda implements InterfaceC0107a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9387e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3587d(String str) {
            super(0);
            this.f9387e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [U0.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final SettingsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(SettingsManager.class), this.f9387e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3588e extends Lambda implements InterfaceC0107a<ProtectionManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9388e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3588e(String str) {
            super(0);
            this.f9388e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [N0.g, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final ProtectionManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(ProtectionManager.class), this.f9388e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$f */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3589f extends Lambda implements InterfaceC0107a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9389e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3589f(String str) {
            super(0);
            this.f9389e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.e] */
        @Override // p016B6.InterfaceC0107a
        public final Bus invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Bus.class), this.f9389e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3590g extends Lambda implements InterfaceC0107a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9390e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3590g(String str) {
            super(0);
            this.f9390e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.M] */
        @Override // p016B6.InterfaceC0107a
        public final Threading invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Threading.class), this.f9390e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$h */
    /* JADX INFO: compiled from: BootUpReceiver.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3591h extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f9391e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3591h(Context context) {
            super(0);
            this.f9391e = context;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StartOnBootService.INSTANCE.m15096h(this.f9391e);
        }
    }

    public BootUpReceiver() {
        DI di = DI.f21784a;
        this.protectionSettingsManager = LazyJVM.m21605a(new C3586c(null));
        this.settingsManager = LazyJVM.m21605a(new C3587d(null));
        this.protectionManager = LazyJVM.m21605a(new C3588e(null));
        this.bus = LazyJVM.m21605a(new C3589f(null));
        this.threading = LazyJVM.m21605a(new C3590g(null));
    }

    /* JADX INFO: renamed from: h */
    public final Bus m10734h() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final ProtectionManager m10735i() {
        return (ProtectionManager) this.protectionManager.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final ProtectionSettingsManager m10736j() {
        return (ProtectionSettingsManager) this.protectionSettingsManager.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final SettingsManager m10737k() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: l */
    public final Threading m10738l() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: m */
    public final boolean m10739m(Context context, Bus bus) {
        return ChannelExtensions.m23033a(bus, m10738l().getBackground(), 15000L, new KClass[]{Reflection.m19809b(StartOnBootService.EnumC3600b.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new C3591h(context)) == StartOnBootService.EnumC3600b.Started;
    }

    /* JADX INFO: renamed from: n */
    public final void m10740n(Context context, InterfaceC0107a<Unit> interfaceC0107a) {
        StartOnBootService.INSTANCE.mo10783k(context);
        interfaceC0107a.invoke();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(intent, "intent");
        m10738l().getBackground().mo22949a(new C3585b(intent, context, this));
    }
}
