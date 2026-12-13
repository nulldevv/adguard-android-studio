package p213V2;

import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p060G.FilterEventType;
import p060G.FilterRequestOrigin;
import p060G.FilterRequestType;
import p060G.FilteringLogFilterSettings;
import p308d3.ResourceType;
import p334f7.Sets2;
import p334f7._Collections;
import p334f7._Sets;
import p348h.AppsProvider;
import p348h.ManagedAppsProvider;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p482t1.Company;
import p546z1.CompaniesDataProvider;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: V2.k, reason: use source file name */
/* JADX INFO: compiled from: FilterRequestsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 82\u00020\u0001:\u0001DB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\n¢\u0006\u0004\b\u0015\u0010\rJ\u001d\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\n¢\u0006\u0004\b\u001a\u0010\rJ\u001d\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\n¢\u0006\u0004\b\u001e\u0010\rJ\u001d\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\"\u001a\u00020\u00112\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0\n¢\u0006\u0004\b\"\u0010#J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0011¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0011¢\u0006\u0004\b)\u0010(J\r\u0010+\u001a\u00020*¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u000f¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b/\u00100J\u0013\u00102\u001a\b\u0012\u0004\u0012\u0002010\n¢\u0006\u0004\b2\u0010\rJ\u001d\u00104\u001a\u00020\u00112\u0006\u00103\u001a\u0002012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b4\u00105J\u0013\u00108\u001a\b\u0012\u0004\u0012\u00020706¢\u0006\u0004\b8\u00109J\u0013\u0010:\u001a\b\u0012\u0004\u0012\u00020706¢\u0006\u0004\b:\u00109J\u0013\u0010;\u001a\b\u0012\u0004\u0012\u0002010\n¢\u0006\u0004\b;\u0010\rJ\u001d\u0010=\u001a\u00020\u00112\u0006\u0010<\u001a\u0002012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b=\u00105J\u0013\u0010?\u001a\b\u0012\u0004\u0012\u00020>06¢\u0006\u0004\b?\u00109J\u0013\u0010@\u001a\b\u0012\u0004\u0012\u00020>06¢\u0006\u0004\b@\u00109J\r\u0010A\u001a\u00020\u000f¢\u0006\u0004\bA\u0010.J\r\u0010B\u001a\u00020\u0011¢\u0006\u0004\bB\u0010(J\r\u0010C\u001a\u00020\u0011¢\u0006\u0004\bC\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010FR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010GR\u001e\u0010I\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010HR\u001e\u0010J\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010HR\u001e\u0010K\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010HR\u001e\u0010L\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010HR\u0018\u0010N\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010MR\u001e\u0010O\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010HR\u001e\u0010P\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010H¨\u0006Q"}, m34209d2 = {"LV2/k;", "Landroidx/lifecycle/ViewModel;", "LG/m;", "filterSettings", "Lh/l;", "appsProvider", "Lz1/d;", "companiesDataProvider", "<init>", "(LG/m;Lh/l;Lz1/d;)V", "", "LG/g;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/Set;", "type", "", "enabled", "Le7/E;", "v", "(LG/g;Z)V", "LG/f;", "h", "origin", "u", "(LG/f;Z)V", "LG/e;", "g", "t", "(LG/e;Z)V", "Ld3/a;", "j", "w", "(Ld3/a;Z)V", "types", "x", "(Ljava/util/Set;)V", "LV2/i;", DateTokenConverter.CONVERTER_KEY, "()LV2/i;", "z", "()V", "A", "LV2/o;", "o", "()LV2/o;", "n", "()Z", "y", "(Z)V", "", "e", "packageName", "r", "(Ljava/lang/String;Z)V", "", "Lh/d$d;", "k", "()Ljava/util/List;", "l", "f", "companyName", "s", "Lt1/c;", "c", "m", "p", "b", "q", "a", "LG/m;", "Lh/l;", "Lz1/d;", "Ljava/util/Set;", "localFilterRequestTypes", "localFilterRequestOrigins", "localFilterEventTypes", "localFilterResourceTypes", "Ljava/lang/Boolean;", "localShowUniqueUrlsOnly", "localFilterApps", "localFilterCompanies", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilterRequestsViewModel2 extends ViewModel {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l */
    public static final Set<ResourceType> f11001l;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FilteringLogFilterSettings filterSettings;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ManagedAppsProvider appsProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final CompaniesDataProvider companiesDataProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Set<? extends FilterRequestType> localFilterRequestTypes;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Set<? extends FilterRequestOrigin> localFilterRequestOrigins;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Set<? extends FilterEventType> localFilterEventTypes;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Set<? extends ResourceType> localFilterResourceTypes;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Boolean localShowUniqueUrlsOnly;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Set<String> localFilterApps;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Set<String> localFilterCompanies;

    /* JADX INFO: renamed from: V2.k$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilterRequestsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LV2/k$a;", "", "<init>", "()V", "", "Ld3/a;", "ALL_DISPLAYED_RESOURCE_TYPES", "Ljava/util/Set;", "a", "()Ljava/util/Set;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Set<ResourceType> m12426a() {
            return FilterRequestsViewModel2.f11001l;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: V2.k$b */
    /* JADX INFO: compiled from: FilterRequestsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ EnumEntries<ResourceType> f11012a = EnumEntries2.m35125a(ResourceType.values());
    }

    static {
        EnumEntries<ResourceType> enumEntries = b.f11012a;
        ArrayList arrayList = new ArrayList();
        for (ResourceType resourceType : enumEntries) {
            if (resourceType != ResourceType.ANY) {
                arrayList.add(resourceType);
            }
        }
        f11001l = _Collections.m28202d1(arrayList);
    }

    public FilterRequestsViewModel2(FilteringLogFilterSettings filterSettings, ManagedAppsProvider appsProvider, CompaniesDataProvider companiesDataProvider) {
        Intrinsics3.m34267g(filterSettings, "filterSettings");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(companiesDataProvider, "companiesDataProvider");
        this.filterSettings = filterSettings;
        this.appsProvider = appsProvider;
        this.companiesDataProvider = companiesDataProvider;
    }

    /* JADX INFO: renamed from: A */
    public final void m12400A() {
        boolean z9 = m12414o() != FilterRequestsViewModel3.None;
        m12419t(FilterEventType.WebRequest, !z9);
        m12423x(!z9 ? f11001l : Sets2.m28321d());
    }

    /* JADX INFO: renamed from: b */
    public final void m12401b() {
        Set<? extends FilterRequestType> set = this.localFilterRequestTypes;
        if (set != null) {
            this.filterSettings.mo3557o7(set);
        }
        Set<? extends FilterRequestOrigin> set2 = this.localFilterRequestOrigins;
        if (set2 != null) {
            this.filterSettings.mo3558s6(set2);
        }
        Set<? extends FilterEventType> set3 = this.localFilterEventTypes;
        if (set3 != null) {
            this.filterSettings.mo3549O2(set3);
        }
        Set<? extends ResourceType> set4 = this.localFilterResourceTypes;
        if (set4 != null) {
            this.filterSettings.mo3555e2(set4);
        }
        Boolean bool = this.localShowUniqueUrlsOnly;
        if (bool != null) {
            this.filterSettings.mo3556fa(bool.booleanValue());
        }
        Set<String> set5 = this.localFilterApps;
        if (set5 != null) {
            this.filterSettings.mo3546D(set5);
        }
        Set<String> set6 = this.localFilterCompanies;
        if (set6 != null) {
            this.filterSettings.mo3554c2(set6);
        }
    }

    /* JADX INFO: renamed from: c */
    public final List<Company> m12402c() {
        return this.companiesDataProvider.m40620c();
    }

    /* JADX INFO: renamed from: d */
    public final ConnectionGroupSelection m12403d() {
        Set<FilterEventType> setM12406g = m12406g();
        return new ConnectionGroupSelection(setM12406g.contains(FilterEventType.Firewall), setM12406g.contains(FilterEventType.Connection));
    }

    /* JADX INFO: renamed from: e */
    public final Set<String> m12404e() {
        Set<String> set = this.localFilterApps;
        return set == null ? this.filterSettings.mo3553U0() : set;
    }

    /* JADX INFO: renamed from: f */
    public final Set<String> m12405f() {
        Set<String> set = this.localFilterCompanies;
        return set == null ? this.filterSettings.mo3547K1() : set;
    }

    /* JADX INFO: renamed from: g */
    public final Set<FilterEventType> m12406g() {
        Set set = this.localFilterEventTypes;
        return set == null ? this.filterSettings.mo3551S2() : set;
    }

    /* JADX INFO: renamed from: h */
    public final Set<FilterRequestOrigin> m12407h() {
        Set set = this.localFilterRequestOrigins;
        return set == null ? this.filterSettings.mo3544A5() : set;
    }

    /* JADX INFO: renamed from: i */
    public final Set<FilterRequestType> m12408i() {
        Set set = this.localFilterRequestTypes;
        return set == null ? this.filterSettings.mo3552T9() : set;
    }

    /* JADX INFO: renamed from: j */
    public final Set<ResourceType> m12409j() {
        Set set = this.localFilterResourceTypes;
        return set == null ? this.filterSettings.mo3550R0() : set;
    }

    /* JADX INFO: renamed from: k */
    public final List<AppsProvider.d> m12410k() {
        return ManagedAppsProvider.a.m29432a(this.appsProvider, false, 1, null);
    }

    /* JADX INFO: renamed from: l */
    public final List<AppsProvider.d> m12411l() {
        Object next;
        List<AppsProvider.d> listM12410k = m12410k();
        Set<String> setM12404e = m12404e();
        ArrayList arrayList = new ArrayList();
        for (String str : setM12404e) {
            Iterator<T> it = listM12410k.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics3.m34262b(((AppsProvider.d) next).getPackageName(), str));
            AppsProvider.d dVar = (AppsProvider.d) next;
            if (dVar != null) {
                arrayList.add(dVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public final List<Company> m12412m() {
        Object next;
        List<Company> listM12402c = m12402c();
        Set<String> setM12405f = m12405f();
        ArrayList arrayList = new ArrayList();
        for (String str : setM12405f) {
            Iterator<T> it = listM12402c.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics3.m34262b(((Company) next).getName(), str));
            Company company = (Company) next;
            if (company != null) {
                arrayList.add(company);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m12413n() {
        Boolean bool = this.localShowUniqueUrlsOnly;
        return bool != null ? bool.booleanValue() : this.filterSettings.mo3559z();
    }

    /* JADX INFO: renamed from: o */
    public final FilterRequestsViewModel3 m12414o() {
        boolean zContains = m12406g().contains(FilterEventType.WebRequest);
        Set<ResourceType> setM12409j = m12409j();
        if (!zContains || setM12409j.isEmpty()) {
            return FilterRequestsViewModel3.None;
        }
        return setM12409j.containsAll(f11001l) ? FilterRequestsViewModel3.All : FilterRequestsViewModel3.Partial;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m12415p() {
        return (this.localFilterRequestTypes == null && this.localFilterRequestOrigins == null && this.localFilterEventTypes == null && this.localFilterResourceTypes == null && this.localShowUniqueUrlsOnly == null && this.localFilterApps == null && this.localFilterCompanies == null && !this.filterSettings.mo3545C7()) ? false : true;
    }

    /* JADX INFO: renamed from: q */
    public final void m12416q() {
        this.localFilterRequestTypes = null;
        this.localFilterRequestOrigins = null;
        this.localFilterEventTypes = null;
        this.localFilterResourceTypes = null;
        this.localShowUniqueUrlsOnly = null;
        this.localFilterApps = null;
        this.localFilterCompanies = null;
        this.filterSettings.mo3548N6();
    }

    /* JADX INFO: renamed from: r */
    public final void m12417r(String packageName, boolean enabled) {
        Intrinsics3.m34267g(packageName, "packageName");
        Set<String> setM12404e = this.localFilterApps;
        if (setM12404e == null) {
            setM12404e = m12404e();
        }
        this.localFilterApps = enabled ? _Sets.m28330m(setM12404e, packageName) : _Sets.m28328k(setM12404e, packageName);
    }

    /* JADX INFO: renamed from: s */
    public final void m12418s(String companyName, boolean enabled) {
        Intrinsics3.m34267g(companyName, "companyName");
        Set<String> setM12405f = this.localFilterCompanies;
        if (setM12405f == null) {
            setM12405f = m12405f();
        }
        this.localFilterCompanies = enabled ? _Sets.m28330m(setM12405f, companyName) : _Sets.m28328k(setM12405f, companyName);
    }

    /* JADX INFO: renamed from: t */
    public final void m12419t(FilterEventType type, boolean enabled) {
        Intrinsics3.m34267g(type, "type");
        Set<FilterEventType> setM12406g = m12406g();
        this.localFilterEventTypes = enabled ? _Sets.m28330m(setM12406g, type) : _Sets.m28328k(setM12406g, type);
    }

    /* JADX INFO: renamed from: u */
    public final void m12420u(FilterRequestOrigin origin, boolean enabled) {
        Intrinsics3.m34267g(origin, "origin");
        Set<FilterRequestOrigin> setM12407h = m12407h();
        this.localFilterRequestOrigins = enabled ? _Sets.m28330m(setM12407h, origin) : _Sets.m28328k(setM12407h, origin);
    }

    /* JADX INFO: renamed from: v */
    public final void m12421v(FilterRequestType type, boolean enabled) {
        Intrinsics3.m34267g(type, "type");
        Set<FilterRequestType> setM12408i = m12408i();
        this.localFilterRequestTypes = enabled ? _Sets.m28330m(setM12408i, type) : _Sets.m28328k(setM12408i, type);
    }

    /* JADX INFO: renamed from: w */
    public final void m12422w(ResourceType type, boolean enabled) {
        Intrinsics3.m34267g(type, "type");
        Set<ResourceType> setM12409j = m12409j();
        this.localFilterResourceTypes = enabled ? _Sets.m28330m(setM12409j, type) : _Sets.m28328k(setM12409j, type);
        m12419t(FilterEventType.WebRequest, !m12409j().isEmpty());
    }

    /* JADX INFO: renamed from: x */
    public final void m12423x(Set<? extends ResourceType> types) {
        Intrinsics3.m34267g(types, "types");
        this.localFilterResourceTypes = types;
    }

    /* JADX INFO: renamed from: y */
    public final void m12424y(boolean enabled) {
        this.localShowUniqueUrlsOnly = Boolean.valueOf(enabled);
    }

    /* JADX INFO: renamed from: z */
    public final void m12425z() {
        ConnectionGroupSelection connectionGroupSelectionM12403d = m12403d();
        boolean z9 = connectionGroupSelectionM12403d.getIsFirewallSelected() || connectionGroupSelectionM12403d.getIsConnectionSelected();
        m12419t(FilterEventType.Firewall, !z9);
        m12419t(FilterEventType.Connection, !z9);
    }
}
