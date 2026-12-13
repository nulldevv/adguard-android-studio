package p570o2;

import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import java.util.Set;
import p081I0.OutboundProxy;
import p081I0.OutboundProxyManager;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7996l;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Sets2;
import p334f7.SetsJVM;
import p334f7._Sets;
import p407m3.SerialWorkExecutor2;
import p407m3.Threading;
import p415n0.IntegrationManager;
import p488t7.InterfaceC10177a;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: o2.i0, reason: use source file name */
/* JADX INFO: compiled from: ProxySettingsCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001dR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001d¨\u0006%"}, m34209d2 = {"Lo2/i0;", "Lo2/G0;", "LI0/d;", "outboundProxyManager", "Ln0/b;", "integrationManager", "Lm3/N;", "threading", "<init>", "(LI0/d;Ln0/b;Lm3/N;)V", "", "Lo2/y0;", "a", "()Ljava/util/List;", "", "enabled", "LX4/a;", "g", "(Z)LX4/a;", "e", "LI0/d;", IntegerTokenConverter.CONVERTER_KEY, "Ln0/b;", "j", "Lm3/N;", "", "Lkotlin/reflect/KClass;", "Ln0/b$a;", "k", "Ljava/util/Set;", "INTEGRATION_EVENTS", "Lo2/A0$d;", "l", "proxyDeps", "Lz1/p;", "m", "proxyStorageKeys", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProxySettingsCatalog implements SettingsCatalog {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final IntegrationManager integrationManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Set<KClass<IntegrationManager.IntegrationEnabledStateSynchronizedEvent>> INTEGRATION_EVENTS;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Set<SettingKey.Static> proxyDeps;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Set<StorageKey2> proxyStorageKeys;

    /* JADX INFO: renamed from: o2.i0$a */
    /* JADX INFO: compiled from: ProxySettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "state", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Boolean, ColorStrategy> {
        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m35976a(boolean z9) {
            return ProxySettingsCatalog.this.m35975g(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m35976a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.i0$b */
    /* JADX INFO: compiled from: ProxySettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements InterfaceC10177a<Boolean> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(ProxySettingsCatalog.this.outboundProxyManager.mo4575f0());
        }
    }

    /* JADX INFO: renamed from: o2.i0$c */
    /* JADX INFO: compiled from: ProxySettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Boolean, Unit> {
        public c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35977a(boolean z9) {
            ProxySettingsCatalog.this.outboundProxyManager.mo4584s8(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35977a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.i0$d */
    /* JADX INFO: compiled from: ProxySettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<SettingText> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            String name;
            OutboundProxy outboundProxyMo4578h5 = ProxySettingsCatalog.this.outboundProxyManager.mo4578h5();
            if (outboundProxyMo4578h5 == null || (name = outboundProxyMo4578h5.getName()) == null) {
                return null;
            }
            return new SettingText.Raw(name, name);
        }
    }

    /* JADX INFO: renamed from: o2.i0$e */
    /* JADX INFO: compiled from: ProxySettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "<anonymous parameter 0>", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<Boolean, ColorStrategy> {
        public e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m35979a(boolean z9) {
            ProxySettingsCatalog proxySettingsCatalog = ProxySettingsCatalog.this;
            return proxySettingsCatalog.m35975g(proxySettingsCatalog.outboundProxyManager.mo4575f0());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m35979a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.i0$f */
    /* JADX INFO: compiled from: ProxySettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "<anonymous parameter 0>", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<Boolean, ColorStrategy> {
        public f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m35980a(boolean z9) {
            ProxySettingsCatalog proxySettingsCatalog = ProxySettingsCatalog.this;
            return proxySettingsCatalog.m35975g(proxySettingsCatalog.outboundProxyManager.mo4575f0());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m35980a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.i0$g */
    /* JADX INFO: compiled from: ProxySettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/view/View;", "sourceView", "Le7/E;", "a", "(Lo2/z0;Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function2<SettingHost, View, Unit> {

        /* JADX INFO: renamed from: o2.i0$g$a */
        /* JADX INFO: compiled from: ProxySettingsCatalog.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProxySettingsCatalog f38391e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SettingHost f38392i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f38393j;

            /* JADX INFO: renamed from: o2.i0$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ProxySettingsCatalog.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11651a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ SettingHost f38394e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ boolean f38395i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ View f38396j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11651a(SettingHost settingHost, boolean z9, View view) {
                    super(0);
                    this.f38394e = settingHost;
                    this.f38395i = z9;
                    this.f38396j = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ProxySettingActions.f38337a.m35944k(this.f38394e, this.f38395i, this.f38396j);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ProxySettingsCatalog proxySettingsCatalog, SettingHost settingHost, View view) {
                super(0);
                this.f38391e = proxySettingsCatalog;
                this.f38392i = settingHost;
                this.f38393j = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SerialWorkExecutor2.m34952a(this.f38391e.threading.mo34953a(), new C11651a(this.f38392i, this.f38391e.outboundProxyManager.mo4564F4(), this.f38393j));
            }
        }

        public g() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m35981a(SettingHost host, View sourceView) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(sourceView, "sourceView");
            OutcomeDelivery2.f38448a.m36043b().mo34931d(new a(ProxySettingsCatalog.this, host, sourceView));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SettingHost settingHost, View view) {
            m35981a(settingHost, view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.i0$h */
    /* JADX INFO: compiled from: ProxySettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "<anonymous parameter 0>", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<Boolean, ColorStrategy> {
        public h() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m35982a(boolean z9) {
            return ViewColorStrategyExtensions.m13529j(ProxySettingsCatalog.this.outboundProxyManager.mo4575f0() || ProxySettingsCatalog.this.integrationManager.mo35322A8());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m35982a(bool.booleanValue());
        }
    }

    public ProxySettingsCatalog(OutboundProxyManager outboundProxyManager, IntegrationManager integrationManager, Threading threading) {
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(integrationManager, "integrationManager");
        Intrinsics3.m34267g(threading, "threading");
        this.outboundProxyManager = outboundProxyManager;
        this.integrationManager = integrationManager;
        this.threading = threading;
        this.INTEGRATION_EVENTS = SetsJVM.m28320c(Reflection.m34216b(IntegrationManager.IntegrationEnabledStateSynchronizedEvent.class));
        this.proxyDeps = Sets2.m28326i(new SettingKey.Static(StaticSettingId.ProxyEnabled), new SettingKey.Static(StaticSettingId.NetworkProxy));
        this.proxyStorageKeys = Sets2.m28326i(StorageKey2.OutboundProxyEnabled, StorageKey2.IntegrationEnabled);
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: a */
    public List<SettingDescriptor> mo35527a() {
        SettingKey.Static r10 = new SettingKey.Static(StaticSettingId.ProxyEnabled);
        SettingCategories settingCategories = SettingCategories.f38571a;
        SettingCategory settingCategoryM36171r = settingCategories.m36171r();
        SettingText.Resource resource = new SettingText.Resource(C7996l.f30096kr, null, 2, null);
        int i10 = C7989e.f27488l2;
        int i11 = C7989e.f27493m2;
        Set<KClass<IntegrationManager.IntegrationEnabledStateSynchronizedEvent>> set = this.INTEGRATION_EVENTS;
        RowDynamic rowDynamic = new RowDynamic(null, null, new a(), null, null, SetsJVM.m28320c(new SettingKey.Static(StaticSettingId.NetworkProxy)), this.proxyStorageKeys, set, 27, null);
        SettingDescriptor settingDescriptor = new SettingDescriptor(r10, settingCategoryM36171r, resource, null, null, Integer.valueOf(i10), Integer.valueOf(i11), Function0.m35599b(new b(), new c()), rowDynamic, false, 24, null);
        SettingKey.Static r11 = new SettingKey.Static(StaticSettingId.ProxyServer);
        SettingCategory settingCategoryM36171r2 = settingCategories.m36171r();
        SettingText.Resource resource2 = new SettingText.Resource(C7996l.f29668ar, null, 2, null);
        SettingText.Resource resource3 = new SettingText.Resource(C7996l.f29624Zq, null, 2, null);
        Set<KClass<IntegrationManager.IntegrationEnabledStateSynchronizedEvent>> set2 = this.INTEGRATION_EVENTS;
        RowDynamic rowDynamic2 = new RowDynamic(new d(), null, new e(), null, null, this.proxyDeps, _Sets.m28329l(this.proxyStorageKeys, Sets2.m28326i(StorageKey2.SelectedProxyId, StorageKey2.Proxies)), set2, 26, null);
        int i12 = C7989e.f27483k2;
        SettingDescriptor settingDescriptor2 = new SettingDescriptor(r11, settingCategoryM36171r2, resource2, resource3, null, Integer.valueOf(i12), null, new SettingBehavior.Navigation(new SettingRoute(C7990f.f27986m5, null, 2, null)), rowDynamic2, false, 592, null);
        SettingKey.Static r12 = new SettingKey.Static(StaticSettingId.ProxyIntegrateWithTor);
        SettingCategory settingCategoryM36171r3 = settingCategories.m36171r();
        SettingText.Resource resource4 = new SettingText.Resource(C7996l.f29288Rq, null, 2, null);
        Set<KClass<IntegrationManager.IntegrationEnabledStateSynchronizedEvent>> set3 = this.INTEGRATION_EVENTS;
        RowDynamic rowDynamic3 = new RowDynamic(null, null, new f(), null, null, this.proxyDeps, this.proxyStorageKeys, set3, 27, null);
        int i13 = C7989e.f27412V1;
        SettingDescriptor settingDescriptor3 = new SettingDescriptor(r12, settingCategoryM36171r3, resource4, null, null, Integer.valueOf(i13), null, new SettingBehavior.Action(new SettingBehavior.BodyAction(new g())), rowDynamic3, false, TypedValues.Motion.TYPE_STAGGER, null);
        SettingKey.Static r13 = new SettingKey.Static(StaticSettingId.ProxyApps);
        SettingCategory settingCategoryM36171r4 = settingCategories.m36171r();
        SettingText.Resource resource5 = new SettingText.Resource(C7996l.f28697Dq, null, 2, null);
        Set<KClass<IntegrationManager.IntegrationEnabledStateSynchronizedEvent>> set4 = this.INTEGRATION_EVENTS;
        RowDynamic rowDynamic4 = new RowDynamic(null, null, new h(), null, null, this.proxyDeps, this.proxyStorageKeys, set4, 27, null);
        int i14 = C7989e.f27478j2;
        return Collections4.m28627p(settingDescriptor, settingDescriptor2, settingDescriptor3, new SettingDescriptor(r13, settingCategoryM36171r4, resource5, null, null, Integer.valueOf(i14), null, new SettingBehavior.Navigation(new SettingRoute(C7990f.f27996n4, null, 2, null)), rowDynamic4, false, TypedValues.Motion.TYPE_STAGGER, null));
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: b */
    public List<CatalogRow> mo35528b(CatalogStore catalogStore) {
        return SettingsCatalog.a.m35529a(this, catalogStore);
    }

    /* JADX INFO: renamed from: g */
    public final ColorStrategy m35975g(boolean enabled) {
        return ViewColorStrategyExtensions.m13529j(enabled && !this.integrationManager.mo35322A8());
    }
}
