package com.adguard.android.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.service.StartOnBootService;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p063G2.ContextExtensions;
import p191T0.ProtectionManager;
import p191T0.ProtectionStarter;
import p224W3.Respawner;
import p241Y0.ProtectionSettingsManager;
import p262a1.SettingsManager;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p407m3.Bus;
import p407m3.ChannelExtensions;
import p407m3.Future;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: BootUpReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ,2\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\b*\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\"R\u001b\u0010\u0010\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010&R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0016\u001a\u0004\b)\u0010*¨\u0006-"}, m34209d2 = {"Lcom/adguard/android/receiver/BootUpReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Le7/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lkotlin/Function0;", "payload", "n", "(Landroid/content/Context;Lt7/a;)V", "Lm3/e;", "bus", "", "m", "(Landroid/content/Context;Lm3/e;)Z", "LY0/c;", "a", "Le7/g;", "j", "()LY0/c;", "protectionSettingsManager", "La1/a;", "b", "k", "()La1/a;", "settingsManager", "LT0/g;", "c", IntegerTokenConverter.CONVERTER_KEY, "()LT0/g;", "protectionManager", DateTokenConverter.CONVERTER_KEY, "h", "()Lm3/e;", "Lm3/N;", "e", "l", "()Lm3/N;", "threading", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BootUpReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f15731g = LoggerFactory.f756a.m1215b(Reflection.m34216b(BootUpReceiver.class));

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
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4399b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f15737e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f15738i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ BootUpReceiver f15739j;

        /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$b$a */
        /* JADX INFO: compiled from: BootUpReceiver.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f15740e = new a();

            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                BootUpReceiver.f15731g.info("Failed to start foreground service");
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$b$b */
        /* JADX INFO: compiled from: BootUpReceiver.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f15741e = new b();

            public b() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                BootUpReceiver.f15731g.info("Last protection state is disabled, do nothing");
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$b$c */
        /* JADX INFO: compiled from: BootUpReceiver.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f15742e = new c();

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
                BootUpReceiver.f15731g.info("Start on boot is disabled, do nothing");
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$b$d */
        /* JADX INFO: compiled from: BootUpReceiver.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BootUpReceiver f15743e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(BootUpReceiver bootUpReceiver) {
                super(0);
                this.f15743e = bootUpReceiver;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ProtectionStarter.a.m11396a(this.f15743e.m16845i(), null, 1, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4399b(Intent intent, Context context, BootUpReceiver bootUpReceiver) {
            super(0);
            this.f15737e = intent;
            this.f15738i = context;
            this.f15739j = bootUpReceiver;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BootUpReceiver.f15731g.info("Receiver got an action " + this.f15737e.getAction());
            if (Intrinsics3.m34262b("android.intent.action.BOOT_COMPLETED", this.f15737e.getAction()) || Intrinsics3.m34262b("android.intent.action.QUICKBOOT_POWERON", this.f15737e.getAction()) || Intrinsics3.m34262b("com.htc.intent.action.QUICKBOOT_POWERON", this.f15737e.getAction()) || Intrinsics3.m34262b("android.intent.action.MY_PACKAGE_REPLACED", this.f15737e.getAction())) {
                Future<Unit> futureM12970g = Respawner.f11701a.m12970g(ContextExtensions.m3748a(this.f15738i));
                BootUpReceiver bootUpReceiver = this.f15739j;
                if (!bootUpReceiver.m16849m(this.f15738i, bootUpReceiver.m16844h())) {
                    this.f15739j.m16850n(this.f15738i, a.f15740e);
                    return;
                }
                if (!this.f15739j.m16846j().mo13707d0()) {
                    this.f15739j.m16850n(this.f15738i, b.f15741e);
                    return;
                }
                if (!this.f15739j.m16847k().mo14272e3()) {
                    this.f15739j.m16850n(this.f15738i, c.f15742e);
                    return;
                }
                if (futureM12970g != null) {
                    futureM12970g.m35048c();
                }
                BootUpReceiver.f15731g.info("Start Core manager on boot");
                BootUpReceiver bootUpReceiver2 = this.f15739j;
                bootUpReceiver2.m16850n(this.f15738i, new d(bootUpReceiver2));
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4400c extends Lambda implements InterfaceC10177a<ProtectionSettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15744e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4400c(String str) {
            super(0);
            this.f15744e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [Y0.c, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final ProtectionSettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(ProtectionSettingsManager.class), this.f15744e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4401d extends Lambda implements InterfaceC10177a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15745e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4401d(String str) {
            super(0);
            this.f15745e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [a1.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final SettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(SettingsManager.class), this.f15745e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4402e extends Lambda implements InterfaceC10177a<ProtectionManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15746e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4402e(String str) {
            super(0);
            this.f15746e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T0.g, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final ProtectionManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(ProtectionManager.class), this.f15746e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$f */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4403f extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15747e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4403f(String str) {
            super(0);
            this.f15747e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f15747e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4404g extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15748e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4404g(String str) {
            super(0);
            this.f15748e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f15748e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.BootUpReceiver$h */
    /* JADX INFO: compiled from: BootUpReceiver.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4405h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f15749e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4405h(Context context) {
            super(0);
            this.f15749e = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StartOnBootService.INSTANCE.m26386h(this.f15749e);
        }
    }

    public BootUpReceiver() {
        DI di = DI.f41138a;
        this.protectionSettingsManager = LazyJVM.m27662b(new C4400c(null));
        this.settingsManager = LazyJVM.m27662b(new C4401d(null));
        this.protectionManager = LazyJVM.m27662b(new C4402e(null));
        this.bus = LazyJVM.m27662b(new C4403f(null));
        this.threading = LazyJVM.m27662b(new C4404g(null));
    }

    /* JADX INFO: renamed from: h */
    public final Bus m16844h() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final ProtectionManager m16845i() {
        return (ProtectionManager) this.protectionManager.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final ProtectionSettingsManager m16846j() {
        return (ProtectionSettingsManager) this.protectionSettingsManager.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final SettingsManager m16847k() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: l */
    public final Threading m16848l() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: m */
    public final boolean m16849m(Context context, Bus bus) {
        return ChannelExtensions.m35016a(bus, m16848l().getBackground(), 15000L, new KClass[]{Reflection.m34216b(StartOnBootService.EnumC4426b.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new C4405h(context)) == StartOnBootService.EnumC4426b.Started;
    }

    /* JADX INFO: renamed from: n */
    public final void m16850n(Context context, InterfaceC10177a<Unit> interfaceC10177a) {
        StartOnBootService.INSTANCE.mo16904k(context);
        interfaceC10177a.invoke();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(intent, "intent");
        m16848l().getBackground().mo34931d(new C4399b(intent, context, this));
    }
}
