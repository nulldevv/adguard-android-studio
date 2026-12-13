package p570o2;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.adguard.android.management.https.HttpsFilteringMode;
import java.util.List;
import java.util.Set;
import p090J.HttpsFilteringManager;
import p090J.HttpsFilteringState;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p315e.C7990f;
import p315e.C7996l;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Sets2;
import p334f7.SetsJVM;
import p488t7.InterfaceC10177a;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.K, reason: use source file name */
/* JADX INFO: compiled from: HttpsFilteredWebsitesCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lo2/K;", "Lo2/G0;", "LJ/i;", "httpsFilteringManager", "<init>", "(LJ/i;)V", "", "Lo2/y0;", "a", "()Ljava/util/List;", "e", "LJ/i;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HttpsFilteredWebsitesCatalog implements SettingsCatalog {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: o2.K$a, reason: from toString */
    /* JADX INFO: compiled from: HttpsFilteredWebsitesCatalog.kt */
    @Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"Lo2/K$a;", "Lo2/n0;", "", "disabled", "<init>", "(Z)V", "Landroid/view/ViewGroup;", "container", "Lo2/z0;", "host", "Landroid/view/View;", "rowView", "Le7/E;", "a", "(Landroid/view/ViewGroup;Lo2/z0;Landroid/view/View;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class DisabledRowContent implements RowCustomContent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean disabled;

        public DisabledRowContent(boolean z9) {
            this.disabled = z9;
        }

        @Override // p570o2.RowCustomContent
        /* JADX INFO: renamed from: a */
        public void mo35571a(ViewGroup container, SettingHost host, View rowView) {
            Intrinsics3.m34267g(container, "container");
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(rowView, "rowView");
            rowView.setEnabled(!this.disabled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisabledRowContent) && this.disabled == ((DisabledRowContent) other).disabled;
        }

        public int hashCode() {
            return Boolean.hashCode(this.disabled);
        }

        public String toString() {
            return "DisabledRowContent(disabled=" + this.disabled + ")";
        }
    }

    /* JADX INFO: renamed from: o2.K$b */
    /* JADX INFO: compiled from: HttpsFilteredWebsitesCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements InterfaceC10177a<Boolean> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(HttpsFilteredWebsitesCatalog.this.httpsFilteringManager.mo6553F());
        }
    }

    /* JADX INFO: renamed from: o2.K$c */
    /* JADX INFO: compiled from: HttpsFilteredWebsitesCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Boolean, Unit> {
        public c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35572a(boolean z9) {
            HttpsFilteredWebsitesCatalog.this.httpsFilteringManager.mo6558K4(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35572a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.K$d */
    /* JADX INFO: compiled from: HttpsFilteredWebsitesCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class d extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Boolean> f37779e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC10177a<Boolean> interfaceC10177a) {
            super(0);
            this.f37779e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return this.f37779e.invoke();
        }
    }

    /* JADX INFO: renamed from: o2.K$e */
    /* JADX INFO: compiled from: HttpsFilteredWebsitesCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<Boolean, Unit> {
        public e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35573a(boolean z9) {
            HttpsFilteredWebsitesCatalog.this.httpsFilteringManager.mo6545A1(z9 ? HttpsFilteringMode.OnlyDomainsFromList : HttpsFilteringMode.AllExceptDomainsFromList);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35573a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.K$f */
    /* JADX INFO: compiled from: HttpsFilteredWebsitesCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/n0;", "a", "()Lo2/n0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<RowCustomContent> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Boolean> f37781e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC10177a<Boolean> interfaceC10177a) {
            super(0);
            this.f37781e = interfaceC10177a;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RowCustomContent invoke() {
            return new DisabledRowContent(this.f37781e.invoke().booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.K$g */
    /* JADX INFO: compiled from: HttpsFilteredWebsitesCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<Bundle, Unit> {

        /* JADX INFO: renamed from: e */
        public static final g f37782e = new g();

        public g() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35575a(Bundle $receiver) {
            Intrinsics3.m34267g($receiver, "$this$$receiver");
            $receiver.putBoolean("show_allowlist", true);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m35575a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.K$h */
    /* JADX INFO: compiled from: HttpsFilteredWebsitesCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/n0;", "a", "()Lo2/n0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<RowCustomContent> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Boolean> f37783e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC10177a<Boolean> interfaceC10177a) {
            super(0);
            this.f37783e = interfaceC10177a;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RowCustomContent invoke() {
            return new DisabledRowContent(!this.f37783e.invoke().booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.K$i */
    /* JADX INFO: compiled from: HttpsFilteredWebsitesCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<Bundle, Unit> {

        /* JADX INFO: renamed from: e */
        public static final i f37784e = new i();

        public i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35577a(Bundle $receiver) {
            Intrinsics3.m34267g($receiver, "$this$$receiver");
            $receiver.putBoolean("show_allowlist", false);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m35577a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.K$j */
    /* JADX INFO: compiled from: HttpsFilteredWebsitesCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class j extends Lambda implements InterfaceC10177a<Boolean> {
        public j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(HttpsFilteredWebsitesCatalog.this.httpsFilteringManager.mo6591v1() == HttpsFilteringMode.OnlyDomainsFromList);
        }
    }

    /* JADX INFO: renamed from: o2.K$k */
    /* JADX INFO: compiled from: HttpsFilteredWebsitesCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "<anonymous parameter 0>", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function1<Boolean, ColorStrategy> {
        public k() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m35578a(boolean z9) {
            HttpsFilteringState httpsFilteringStateMo6546B4 = HttpsFilteredWebsitesCatalog.this.httpsFilteringManager.mo6546B4();
            return ViewColorStrategyExtensions.m13529j(httpsFilteringStateMo6546B4.getHttpsFilteringEnabled() && httpsFilteringStateMo6546B4.m6683d());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m35578a(bool.booleanValue());
        }
    }

    public HttpsFilteredWebsitesCatalog(HttpsFilteringManager httpsFilteringManager) {
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        this.httpsFilteringManager = httpsFilteringManager;
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: a */
    public List<SettingDescriptor> mo35527a() {
        k kVar = new k();
        j jVar = new j();
        Set setM28326i = Sets2.m28326i(new SettingKey.Static(StaticSettingId.HttpsFilteringEnabled), new SettingKey.Static(StaticSettingId.NetworkHttpsFiltering));
        StaticSettingId staticSettingId = StaticSettingId.HttpsFilteredWebsitesExclusions;
        Set setM28320c = SetsJVM.m28320c(new SettingKey.Static(staticSettingId));
        SettingKey.Static r11 = new SettingKey.Static(StaticSettingId.HttpsFilteredWebsitesFilterWithEvCertificate);
        SettingCategories settingCategories = SettingCategories.f38571a;
        SettingCategory settingCategoryM36161h = settingCategories.m36161h();
        SettingText.Resource resource = new SettingText.Resource(C7996l.f29192Pe, null, 2, null);
        SettingText.Resource resource2 = new SettingText.Resource(C7996l.f29150Oe, null, 2, null);
        StorageKey2 storageKey2 = StorageKey2.HttpsFilteringEnabled;
        SettingDescriptor settingDescriptor = new SettingDescriptor(r11, settingCategoryM36161h, resource, resource2, null, null, null, Function0.m35599b(new b(), new c()), new RowDynamic(null, null, kVar, null, null, setM28326i, Sets2.m28326i(storageKey2, StorageKey2.FilterWithEvCertificate), null, 155, null), false, 624, null);
        SettingKey.Static r10 = new SettingKey.Static(staticSettingId);
        SettingCategory settingCategoryM36161h2 = settingCategories.m36161h();
        SettingText.Resource resource3 = new SettingText.Resource(C7996l.f29108Ne, null, 2, null);
        SettingText.Resource resource4 = new SettingText.Resource(C7996l.f29066Me, null, 2, null);
        StorageKey2 storageKey3 = StorageKey2.HttpsFilteringMode;
        return Collections4.m28627p(settingDescriptor, new SettingDescriptor(r10, settingCategoryM36161h2, resource3, resource4, null, null, null, Function0.m35599b(new d(jVar), new e()), new RowDynamic(null, null, kVar, null, null, setM28326i, Sets2.m28326i(storageKey2, storageKey3), null, 155, null), false, 624, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.HttpsFilteredWebsitesAllowlist), settingCategories.m36161h(), new SettingText.Resource(C7996l.f28940Je, null, 2, null), new SettingText.Resource(C7996l.f28898Ie, null, 2, null), null, null, null, new SettingBehavior.Navigation(new SettingRoute(C7990f.f27763S4, g.f37782e)), new RowDynamic(null, null, null, null, new f(jVar), setM28320c, SetsJVM.m28320c(storageKey3), null, 143, null), false, 624, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.HttpsFilteredWebsitesBlocklist), settingCategories.m36161h(), new SettingText.Resource(C7996l.f29024Le, null, 2, null), new SettingText.Resource(C7996l.f28982Ke, null, 2, null), null, null, null, new SettingBehavior.Navigation(new SettingRoute(C7990f.f27763S4, i.f37784e)), new RowDynamic(null, null, null, null, new h(jVar), setM28320c, SetsJVM.m28320c(storageKey3), null, 143, null), false, 624, null));
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: b */
    public List<CatalogRow> mo35528b(CatalogStore catalogStore) {
        return SettingsCatalog.a.m35529a(this, catalogStore);
    }
}
