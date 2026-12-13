package p570o2;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.RoutingMode;
import java.util.List;
import java.util.Set;
import p081I0.OutboundProxyManager;
import p090J.HttpsFilteringManager;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p241Y0.ProtectionSettingsManager;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Sets2;
import p334f7.SetsJVM;
import p415n0.IntegrationManager;
import p488t7.InterfaceC10177a;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: o2.b0, reason: use source file name */
/* JADX INFO: compiled from: NetworkSettingsCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m34209d2 = {"Lo2/b0;", "Lo2/G0;", "LI0/d;", "outboundProxyManager", "Ln0/b;", "integrationManager", "LJ/i;", "httpsFilteringManager", "LY0/c;", "protectionSettingsManager", "<init>", "(LI0/d;Ln0/b;LJ/i;LY0/c;)V", "", "Lo2/y0;", "a", "()Ljava/util/List;", "Lo2/F0;", "g", "()Lo2/F0;", "e", "LI0/d;", IntegerTokenConverter.CONVERTER_KEY, "Ln0/b;", "j", "LJ/i;", "k", "LY0/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class NetworkSettingsCatalog implements SettingsCatalog {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final IntegrationManager integrationManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: o2.b0$a */
    /* JADX INFO: compiled from: NetworkSettingsCatalog.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38232a;

        static {
            int[] iArr = new int[RoutingMode.values().length];
            try {
                iArr[RoutingMode.LocalVpn.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RoutingMode.ManualProxy.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RoutingMode.AutoProxy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f38232a = iArr;
        }
    }

    /* JADX INFO: renamed from: o2.b0$b */
    /* JADX INFO: compiled from: NetworkSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements InterfaceC10177a<Boolean> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(NetworkSettingsCatalog.this.httpsFilteringManager.mo6546B4().m6684e());
        }
    }

    /* JADX INFO: renamed from: o2.b0$c */
    /* JADX INFO: compiled from: NetworkSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "enabled", "Lo2/z0;", "<anonymous parameter 1>", "Lo2/N0;", "a", "(ZLo2/z0;)Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function2<Boolean, SettingHost, ToggleOutcome> {

        /* JADX INFO: renamed from: o2.b0$c$a */
        /* JADX INFO: compiled from: NetworkSettingsCatalog.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/N0;", "a", "()Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<ToggleOutcome> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ NetworkSettingsCatalog f38235e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f38236i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(NetworkSettingsCatalog networkSettingsCatalog, boolean z9) {
                super(0);
                this.f38235e = networkSettingsCatalog;
                this.f38236i = z9;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ToggleOutcome invoke() {
                this.f38235e.httpsFilteringManager.mo6563R7(this.f38236i);
                return !this.f38235e.httpsFilteringManager.mo6546B4().m6683d() ? new ToggleOutcome.AppliedWithRequest(SettingConfirmationRequest.d.f38628a) : ToggleOutcome.a.f37822a;
            }
        }

        public c() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final ToggleOutcome m35885a(boolean z9, SettingHost settingHost) {
            Intrinsics3.m34267g(settingHost, "<anonymous parameter 1>");
            return C12032c0.m35907d(new a(NetworkSettingsCatalog.this, z9));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ ToggleOutcome mo40893invoke(Boolean bool, SettingHost settingHost) {
            return m35885a(bool.booleanValue(), settingHost);
        }
    }

    /* JADX INFO: renamed from: o2.b0$d */
    /* JADX INFO: compiled from: NetworkSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "state", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<Boolean, ColorStrategy> {
        public d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m35887a(boolean z9) {
            return ViewColorStrategyExtensions.m13529j(z9 && !NetworkSettingsCatalog.this.integrationManager.mo35322A8());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m35887a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.b0$e */
    /* JADX INFO: compiled from: NetworkSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class e extends Lambda implements InterfaceC10177a<Boolean> {
        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(NetworkSettingsCatalog.this.outboundProxyManager.mo4575f0());
        }
    }

    /* JADX INFO: renamed from: o2.b0$f */
    /* JADX INFO: compiled from: NetworkSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<Boolean, Unit> {
        public f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35888a(boolean z9) {
            NetworkSettingsCatalog.this.outboundProxyManager.mo4584s8(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35888a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.b0$g */
    /* JADX INFO: compiled from: NetworkSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<SettingText> {
        public g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            return NetworkSettingsCatalog.this.m35884g();
        }
    }

    public NetworkSettingsCatalog(OutboundProxyManager outboundProxyManager, IntegrationManager integrationManager, HttpsFilteringManager httpsFilteringManager, ProtectionSettingsManager protectionSettingsManager) {
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(integrationManager, "integrationManager");
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        this.outboundProxyManager = outboundProxyManager;
        this.integrationManager = integrationManager;
        this.httpsFilteringManager = httpsFilteringManager;
        this.protectionSettingsManager = protectionSettingsManager;
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: a */
    public List<SettingDescriptor> mo35527a() {
        SettingKey.Static r10 = new SettingKey.Static(StaticSettingId.NetworkHttpsFiltering);
        SettingCategories settingCategories = SettingCategories.f38571a;
        SettingCategory settingCategoryM36170q = settingCategories.m36170q();
        SettingText.Resource resource = new SettingText.Resource(C7996l.f28568Aq, null, 2, null);
        SettingText.Resource resource2 = new SettingText.Resource(C7996l.f30525uq, null, 2, null);
        int i10 = C7989e.f27349H1;
        int i11 = C7989e.f27354I1;
        RowDynamic rowDynamic = new RowDynamic(null, null, null, null, null, SetsJVM.m28320c(new SettingKey.Static(StaticSettingId.HttpsFilteringEnabled)), SetsJVM.m28320c(StorageKey2.HttpsFilteringEnabled), null, 159, null);
        SettingRoutes settingRoutes = SettingRoutes.f37676a;
        SettingDescriptor settingDescriptor = new SettingDescriptor(r10, settingCategoryM36170q, resource, resource2, null, Integer.valueOf(i10), Integer.valueOf(i11), new SettingBehavior.NavigationWithToggle(settingRoutes.m35490i(), new SettingBehavior.Switch(new b(), new c())), rowDynamic, false, 528, null);
        SettingKey.Static r11 = new SettingKey.Static(StaticSettingId.NetworkProxy);
        SettingCategory settingCategoryM36170q2 = settingCategories.m36170q();
        SettingText.Resource resource3 = new SettingText.Resource(C7996l.f28611Bq, null, 2, null);
        SettingText.Resource resource4 = new SettingText.Resource(C7996l.f30568vq, null, 2, null);
        int i12 = C7989e.f27488l2;
        int i13 = C7989e.f27493m2;
        Set setM28320c = SetsJVM.m28320c(Reflection.m34216b(IntegrationManager.IntegrationEnabledStateSynchronizedEvent.class));
        RowDynamic rowDynamic2 = new RowDynamic(null, null, new d(), null, null, SetsJVM.m28320c(new SettingKey.Static(StaticSettingId.ProxyEnabled)), Sets2.m28326i(StorageKey2.OutboundProxyEnabled, StorageKey2.IntegrationEnabled), setM28320c, 27, null);
        SettingDescriptor settingDescriptor2 = new SettingDescriptor(r11, settingCategoryM36170q2, resource3, resource4, null, Integer.valueOf(i12), Integer.valueOf(i13), Function0.m35598a(settingRoutes.m35494m(), new e(), new f()), rowDynamic2, false, 528, null);
        SettingKey.Static r12 = new SettingKey.Static(StaticSettingId.NetworkRoutingMode);
        SettingCategory settingCategoryM36170q3 = settingCategories.m36170q();
        SettingText.Resource resource5 = new SettingText.Resource(C7996l.f28654Cq, null, 2, null);
        int i14 = C7989e.f27558z2;
        RowDynamic rowDynamic3 = new RowDynamic(new g(), null, null, null, null, null, Sets2.m28326i(StorageKey2.RoutingMode, StorageKey2.ProxyPort), null, 190, null);
        return Collections4.m28627p(settingDescriptor, settingDescriptor2, new SettingDescriptor(r12, settingCategoryM36170q3, resource5, null, null, Integer.valueOf(i14), null, new SettingBehavior.Navigation(new SettingRoute(C7990f.f28008o5, null, 2, null)), rowDynamic3, false, TypedValues.Motion.TYPE_STAGGER, null));
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: b */
    public List<CatalogRow> mo35528b(CatalogStore catalogStore) {
        return SettingsCatalog.a.m35529a(this, catalogStore);
    }

    /* JADX INFO: renamed from: g */
    public final SettingText m35884g() {
        int i10 = a.f38232a[this.protectionSettingsManager.mo13726w3().ordinal()];
        if (i10 == 1) {
            return new SettingText.Resource(C7996l.f30611wq, null, 2, null);
        }
        if (i10 == 2) {
            return new SettingText.Resource(C7996l.f30654xq, CollectionsJVM.m28616e(Integer.valueOf(this.protectionSettingsManager.mo13730y0())));
        }
        if (i10 == 3) {
            return new SettingText.Resource(C7996l.f30697yq, null, 2, null);
        }
        throw new NoWhenBranchMatchedException();
    }
}
