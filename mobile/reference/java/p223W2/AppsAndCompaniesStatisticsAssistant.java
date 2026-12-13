package p223W2;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import p066G5.C0661e;
import p066G5.NetworkerCommonPart;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p139N8._Strings;
import p288c1.AggregatedAppStatistics;
import p288c1.AggregatedCompanyStatistics;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p348h.AppsProvider;
import p367i7.Comparisons;
import p482t1.Company;
import p530x5.Urlizer;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W2.c, reason: use source file name */
/* JADX INFO: compiled from: AppsAndCompaniesStatisticsAssistant.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u0016\u001a\u00020\u00152\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001b\u001a\u00020\u00152\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00180\fj\u0002`\u00192\u0006\u0010\u0011\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u0004\u0018\u00010\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b$\u0010#J)\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0\u00122\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0%2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J+\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00180\u00122\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00180%2\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b+\u0010*J\u0019\u0010,\u001a\u0004\u0018\u00010\u00022\b\u0010!\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b,\u0010#J\u0017\u0010-\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b-\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010.R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010/R \u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010/¨\u00061"}, m34209d2 = {"LW2/c;", "", "", "iconsLink", "", "Lt1/c;", "domainsWithCompanies", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", Action.NAME_ATTRIBUTE, "e", "(Ljava/lang/String;)Lt1/c;", "Ljava/util/HashMap;", "LW2/a;", "Lcom/adguard/android/ui/viewmodel/statistics/support/PackageNamesWithData;", "container", "Lc1/a;", "data", "", "Lh/d$d;", "apps", "Le7/E;", "b", "(Ljava/util/HashMap;Lc1/a;Ljava/util/List;)V", "LW2/g;", "Lcom/adguard/android/ui/viewmodel/statistics/support/SimplifiedCompaniesData;", "Lc1/b;", "c", "(Ljava/util/HashMap;Lc1/b;)V", "serverAddress", "Le7/n;", "a", "(Ljava/lang/String;)Le7/n;", "url", "g", "(Ljava/lang/String;)Ljava/lang/String;", "h", "", "collection", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/Collection;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)Ljava/util/List;", "j", DateTokenConverter.CONVERTER_KEY, "f", "Ljava/lang/String;", "Ljava/util/Map;", "companies", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AppsAndCompaniesStatisticsAssistant {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String iconsLink;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Map<String, Company> domainsWithCompanies;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Map<String, Company> companies;

    /* JADX INFO: renamed from: W2.c$a */
    /* JADX INFO: compiled from: AppsAndCompaniesStatisticsAssistant.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11610a;

        static {
            int[] iArr = new int[GroupedStatisticsSortedBy.values().length];
            try {
                iArr[GroupedStatisticsSortedBy.MostBlocked.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GroupedStatisticsSortedBy.MostTracked.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GroupedStatisticsSortedBy.MostRequested.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f11610a = iArr;
        }
    }

    /* JADX INFO: renamed from: W2.c$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b<T> implements Comparator {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ GroupedStatisticsSortedBy f11611e;

        public b(GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
            this.f11611e = groupedStatisticsSortedBy;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            Long lValueOf;
            Long lValueOf2;
            AppStatisticsData appStatisticsData = (AppStatisticsData) t11;
            GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.f11611e;
            int[] iArr = a.f11610a;
            int i10 = iArr[groupedStatisticsSortedBy.ordinal()];
            if (i10 == 1) {
                lValueOf = Long.valueOf(appStatisticsData.getAds());
            } else if (i10 == 2) {
                lValueOf = Long.valueOf(appStatisticsData.getTrackers());
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                lValueOf = Long.valueOf(appStatisticsData.getRequests());
            }
            AppStatisticsData appStatisticsData2 = (AppStatisticsData) t10;
            int i11 = iArr[this.f11611e.ordinal()];
            if (i11 == 1) {
                lValueOf2 = Long.valueOf(appStatisticsData2.getAds());
            } else if (i11 == 2) {
                lValueOf2 = Long.valueOf(appStatisticsData2.getTrackers());
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                lValueOf2 = Long.valueOf(appStatisticsData2.getRequests());
            }
            return Comparisons.m29845d(lValueOf, lValueOf2);
        }
    }

    /* JADX INFO: renamed from: W2.c$c */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c<T> implements Comparator {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ GroupedStatisticsSortedBy f11612e;

        public c(GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
            this.f11612e = groupedStatisticsSortedBy;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            Long lValueOf;
            Long lValueOf2;
            SimplifiedCompanyStatisticsData simplifiedCompanyStatisticsData = (SimplifiedCompanyStatisticsData) t11;
            GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.f11612e;
            int[] iArr = a.f11610a;
            int i10 = iArr[groupedStatisticsSortedBy.ordinal()];
            if (i10 == 1) {
                lValueOf = Long.valueOf(simplifiedCompanyStatisticsData.getBlockedAds());
            } else if (i10 == 2) {
                lValueOf = Long.valueOf(simplifiedCompanyStatisticsData.getBlockedTrackers());
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                lValueOf = Long.valueOf(simplifiedCompanyStatisticsData.getTotalRequests());
            }
            SimplifiedCompanyStatisticsData simplifiedCompanyStatisticsData2 = (SimplifiedCompanyStatisticsData) t10;
            int i11 = iArr[this.f11612e.ordinal()];
            if (i11 == 1) {
                lValueOf2 = Long.valueOf(simplifiedCompanyStatisticsData2.getBlockedAds());
            } else if (i11 == 2) {
                lValueOf2 = Long.valueOf(simplifiedCompanyStatisticsData2.getBlockedTrackers());
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                lValueOf2 = Long.valueOf(simplifiedCompanyStatisticsData2.getTotalRequests());
            }
            return Comparisons.m29845d(lValueOf, lValueOf2);
        }
    }

    /* JADX INFO: renamed from: W2.c$d */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d<T> implements Comparator {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Comparator f11613e;

        public d(Comparator comparator) {
            this.f11613e = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            int iCompare = this.f11613e.compare(t10, t11);
            return iCompare != 0 ? iCompare : Comparisons.m29845d(((AppStatisticsData) t10).getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), ((AppStatisticsData) t11).getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String());
        }
    }

    /* JADX INFO: renamed from: W2.c$e */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e<T> implements Comparator {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Comparator f11614e;

        public e(Comparator comparator) {
            this.f11614e = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            int iCompare = this.f11614e.compare(t10, t11);
            return iCompare != 0 ? iCompare : Comparisons.m29845d(((SimplifiedCompanyStatisticsData) t10).getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), ((SimplifiedCompanyStatisticsData) t11).getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String());
        }
    }

    public AppsAndCompaniesStatisticsAssistant(String iconsLink, Map<String, Company> domainsWithCompanies) {
        Intrinsics3.m34267g(iconsLink, "iconsLink");
        Intrinsics3.m34267g(domainsWithCompanies, "domainsWithCompanies");
        this.iconsLink = iconsLink;
        this.domainsWithCompanies = domainsWithCompanies;
        Collection<Company> collectionValues = domainsWithCompanies.values();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(collectionValues, 10));
        for (Company company : collectionValues) {
            arrayList.add(Tuples3.m27680a(company.getName(), company));
        }
        this.companies = Maps2.m28289s(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public final Tuples<String, Company> m12860a(String serverAddress) {
        List listM9001C0;
        String strM12867h = m12867h(serverAddress);
        if (strM12867h == null || (listM9001C0 = Strings2.m9001C0(strM12867h, new char[]{CoreConstants.DOT}, false, 0, 6, null)) == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList();
        if (!listM9001C0.isEmpty()) {
            ListIterator listIterator = listM9001C0.listIterator(listM9001C0.size());
            while (listIterator.hasPrevious()) {
                String str = (String) listIterator.previous();
                String str2 = (String) _Collections.m28216n0(arrayList);
                if (str2 != null) {
                    arrayList.add(0, str + "." + str2);
                } else {
                    arrayList.add(str);
                }
            }
        }
        for (String str3 : arrayList) {
            Company company = this.domainsWithCompanies.get(str3);
            if (company != null) {
                return Tuples3.m27680a(str3, company);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m12861b(HashMap<String, AppStatisticsData> container, AggregatedAppStatistics data, List<AppsProvider.d> apps) {
        Object next;
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(data, "data");
        Intrinsics3.m34267g(apps, "apps");
        Iterator<T> it = apps.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics3.m34262b(((AppsProvider.d) next).getPackageName(), data.getPackageName()));
        AppsProvider.d dVar = (AppsProvider.d) next;
        if (dVar == null) {
            return;
        }
        String packageName = data.getPackageName();
        AppStatisticsData appStatisticsData = container.get(packageName);
        if (appStatisticsData == null) {
            appStatisticsData = new AppStatisticsData(dVar, 0L, 0L, 0L);
            container.put(packageName, appStatisticsData);
        }
        appStatisticsData.m12854e(data.getBlockedAds(), data.getBlockedTrackers(), data.getTotalRequests());
    }

    /* JADX INFO: renamed from: c */
    public final void m12862c(HashMap<String, SimplifiedCompanyStatisticsData> container, AggregatedCompanyStatistics data) {
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(data, "data");
        String companyDisplayName = data.getCompanyDisplayName();
        SimplifiedCompanyStatisticsData simplifiedCompanyStatisticsData = container.get(companyDisplayName);
        if (simplifiedCompanyStatisticsData == null) {
            simplifiedCompanyStatisticsData = new SimplifiedCompanyStatisticsData(data.getCompanyName(), data.getCompanyDisplayName(), m12866g(data.getUrl()), 0L, 0L, 0L);
            container.put(companyDisplayName, simplifiedCompanyStatisticsData);
        }
        simplifiedCompanyStatisticsData.m12884g(data.getBlockedAds(), data.getBlockedTrackers(), data.getTotalRequests());
    }

    /* JADX INFO: renamed from: d */
    public final String m12863d(String url) {
        if (url != null) {
            return StringsJVM.m8982E(url, "?domain=www.", "?domain=", false, 4, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final Company m12864e(String name) {
        Intrinsics3.m34267g(name, "name");
        return this.companies.get(name);
    }

    /* JADX INFO: renamed from: f */
    public final String m12865f(String url) {
        return Strings2.m9037Y0(Strings2.m9021Q0(url, "//", null, 2, null), "/", null, 2, null);
    }

    /* JADX INFO: renamed from: g */
    public final String m12866g(String url) {
        Intrinsics3.m34267g(url, "url");
        return Urlizer.f41809a.m39966d(this.iconsLink, MapsJVM.m28275e(Tuples3.m27680a("domain", m12865f(url))));
    }

    /* JADX INFO: renamed from: h */
    public final String m12867h(String serverAddress) {
        if (serverAddress == null || NetworkerCommonPart.m3784d(C0661e.f2609n, serverAddress, false, 2, null)) {
            return null;
        }
        Character chM8829l1 = _Strings.m8829l1(serverAddress);
        return (chM8829l1 != null && chM8829l1.charValue() == '.') ? _Strings.m8826i1(serverAddress, 1) : serverAddress;
    }

    /* JADX INFO: renamed from: i */
    public final List<AppStatisticsData> m12868i(Collection<AppStatisticsData> collection, GroupedStatisticsSortedBy sortedBy) {
        Intrinsics3.m34267g(collection, "collection");
        Intrinsics3.m34267g(sortedBy, "sortedBy");
        return _Collections.m28185S0(collection, new d(new b(sortedBy)));
    }

    /* JADX INFO: renamed from: j */
    public final List<SimplifiedCompanyStatisticsData> m12869j(Collection<SimplifiedCompanyStatisticsData> collection, GroupedStatisticsSortedBy sortedBy) {
        Intrinsics3.m34267g(collection, "collection");
        Intrinsics3.m34267g(sortedBy, "sortedBy");
        return _Collections.m28185S0(collection, new e(new c(sortedBy)));
    }
}
