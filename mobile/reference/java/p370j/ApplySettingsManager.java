package p370j;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.management.filtering.StealthModeLevel;
import com.adguard.android.model.filter.FilterGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p026C5.OptionalHolder;
import p030D.FilterInfo;
import p030D.FilteringSettings;
import p084I3.DnsProvider;
import p084I3.DnsServer;
import p084I3.FeaturedDnsServer;
import p101K0.PlusManager;
import p101K0.PlusSettings;
import p139N8.StringsJVM;
import p234X3.JsonSerializer2;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7.MutableCollections;
import p334f7._Collections;
import p381k.RawData;
import p381k.RawDataV1;
import p392l.CustomFilterMeta;
import p392l.DnsFilterMeta;
import p392l.PreSetFilterMeta;
import p411m7.EnumEntries;
import p438p1.FilterWithMeta;
import p524x.DistributionManager;
import p524x.DistributionSettings;
import p528x3.CollectionExtensions;
import p528x3.StringExtensions3;
import p534y.DnsFilterInfo;
import p534y.DnsFilteringManager;
import p534y.DnsSettings;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: j.a, reason: use source file name */
/* JADX INFO: compiled from: ApplySettingsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 &2\u00020\u0001:\u0001\u0015B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u00020\u0014*\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u00020\u0014*\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ\u001b\u0010\u001f\u001a\u00020\u0014*\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010\u001cJ\u001b\u0010 \u001a\u00020\u0014*\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010\u001cJ\u001d\u0010$\u001a\u00020\u0014*\u00020!2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b$\u0010%J\u001b\u0010&\u001a\u00020\u0014*\u00020!2\u0006\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\u00020\u0014*\u00020!2\u0006\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b(\u0010'J\u001d\u0010+\u001a\u00020\u0014*\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b+\u0010,J\u001b\u0010-\u001a\u00020\u0014*\u00020)2\u0006\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b-\u0010.J\u001b\u0010/\u001a\u00020\u0014*\u00020)2\u0006\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b/\u0010.J\u001b\u00100\u001a\u00020\u0014*\u00020)2\u0006\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b0\u0010.J\u0013\u00102\u001a\u000201*\u00020\u0010H\u0002¢\u0006\u0004\b2\u00103J\u0013\u00104\u001a\u000201*\u00020!H\u0002¢\u0006\u0004\b4\u00105J\u0013\u00107\u001a\u000201*\u000206H\u0002¢\u0006\u0004\b7\u00108J\u0013\u00109\u001a\u000201*\u00020)H\u0002¢\u0006\u0004\b9\u0010:J\u0013\u0010<\u001a\u000201*\u00020;H\u0002¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010>R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010?R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010@R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010AR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010B¨\u0006C"}, m34209d2 = {"Lj/a;", "", "Ly/c;", "dnsFilteringManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LK0/a;", "plusManager", "Lx/a;", "distributionManager", "LX3/c;", "jsonSerializer", "<init>", "(Ly/c;Lcom/adguard/android/management/filtering/a;LK0/a;Lx/a;LX3/c;)V", "", "json", "Lj/b;", "b", "(Ljava/lang/String;)Lj/b;", "dataToApply", "Le7/E;", "a", "(Lj/b;)V", "Lk/b;", "c", "(Ljava/lang/String;)Lk/b;", "rawDataV1", IntegerTokenConverter.CONVERTER_KEY, "(Lj/b;Lk/b;)V", "rawData", "h", "j", "e", "Ly/f;", "", "serverId", "g", "(Ly/f;Ljava/lang/Integer;)V", "f", "(Ly/f;Lk/b;)V", "n", "LD/g;", "stealthModeLevelCode", "l", "(LD/g;Ljava/lang/Integer;)V", "k", "(LD/g;Lk/b;)V", DateTokenConverter.CONVERTER_KEY, "m", "", "q", "(Lj/b;)Z", "s", "(Ly/f;)Z", "LK0/c;", "p", "(LK0/c;)Z", "o", "(LD/g;)Z", "Lx/c;", "r", "(Lx/c;)Z", "Ly/c;", "Lcom/adguard/android/management/filtering/a;", "LK0/a;", "Lx/a;", "LX3/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ApplySettingsManager {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f35968g = LoggerFactory.f756a.m1215b(Reflection.m34216b(ApplySettingsManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final DistributionManager distributionManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    public ApplySettingsManager(DnsFilteringManager dnsFilteringManager, FilteringManager filteringManager, PlusManager plusManager, DistributionManager distributionManager, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(distributionManager, "distributionManager");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.dnsFilteringManager = dnsFilteringManager;
        this.filteringManager = filteringManager;
        this.plusManager = plusManager;
        this.distributionManager = distributionManager;
        this.jsonSerializer = jsonSerializer;
    }

    /* JADX INFO: renamed from: a */
    public final void m32920a(DataToApply dataToApply) {
        Intrinsics3.m34267g(dataToApply, "dataToApply");
        if (Intrinsics3.m34262b(dataToApply.getDistributionSettings().getDisableSecurityRelatedFeatures(), Boolean.TRUE)) {
            dataToApply.getFilteringSettings().m1518n(Boolean.FALSE);
        }
        this.dnsFilteringManager.mo40046J9(dataToApply.getDnsSettings());
        this.filteringManager.mo16550j6(dataToApply.getFilteringSettings());
        this.plusManager.mo7018z6(dataToApply.getPlusSettings());
        this.distributionManager.mo39732h(dataToApply.getDistributionSettings());
    }

    /* JADX INFO: renamed from: b */
    public final DataToApply m32921b(String json) {
        Intrinsics3.m34267g(json, "json");
        RawDataV1 rawDataV1M32922c = m32922c(json);
        if (rawDataV1M32922c == null) {
            f35968g.info("Failed to convert json " + json + " to RawData");
            return null;
        }
        DataToApply dataToApply = new DataToApply();
        m32927h(dataToApply, rawDataV1M32922c);
        m32929j(dataToApply, rawDataV1M32922c);
        m32928i(dataToApply, rawDataV1M32922c);
        m32924e(dataToApply, rawDataV1M32922c);
        boolean zMo39725a = this.distributionManager.mo39725a();
        boolean zM34262b = Intrinsics3.m34262b(dataToApply.getDistributionSettings().getDisableSecurityRelatedFeatures(), Boolean.TRUE);
        if (zMo39725a || zM34262b) {
            dataToApply.getFilteringSettings().m1518n(null);
        }
        if (!(!m32936q(dataToApply))) {
            dataToApply = null;
        }
        if (dataToApply != null) {
            return dataToApply;
        }
        f35968g.info("There are no settings to be applied");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final RawDataV1 m32922c(String json) {
        Object objMo13517b = this.jsonSerializer.mo13517b(json, RawData.INSTANCE);
        if (objMo13517b instanceof RawDataV1) {
            return (RawDataV1) objMo13517b;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m32923d(FilteringSettings filteringSettings, RawDataV1 rawDataV1) {
        List list;
        List<FilterInfo> list2;
        List<CustomFilterMeta> listM33225c = rawDataV1.m33225c();
        if (listM33225c == null || (list = (List) CollectionExtensions.m39815b(listM33225c)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            list2 = null;
            FilterInfo filterInfo = null;
            if (!it.hasNext()) {
                break;
            }
            CustomFilterMeta customFilterMeta = (CustomFilterMeta) it.next();
            FilterInfo filterInfoMo16538g7 = this.filteringManager.mo16538g7(customFilterMeta.getUrl());
            if (filterInfoMo16538g7 != null) {
                filterInfoMo16538g7.m1492i(customFilterMeta.getName());
                filterInfo = filterInfoMo16538g7;
            }
            if (filterInfo != null) {
                arrayList.add(filterInfo);
            }
        }
        List<FilterInfo> list3 = (List) CollectionExtensions.m39815b(arrayList);
        if (list3 != null) {
            filteringSettings.m1520p(rawDataV1.getOverrideCustomFilters());
            list2 = list3;
        }
        filteringSettings.m1519o(list2);
    }

    /* JADX INFO: renamed from: e */
    public final void m32924e(DataToApply dataToApply, RawDataV1 rawDataV1) {
        dataToApply.getDistributionSettings().m39750i(rawDataV1.getDisableYoutubePlayer());
        dataToApply.getDistributionSettings().m39747f(rawDataV1.getDisableIntegration());
        dataToApply.getDistributionSettings().m39749h(rawDataV1.getDisableSecurityRelatedFeatures());
        dataToApply.getDistributionSettings().m39748g(rawDataV1.getDisablePauseProtection());
        dataToApply.getDistributionSettings().m39751j(rawDataV1.getSimplifiedUiMode());
    }

    /* JADX INFO: renamed from: f */
    public final void m32925f(DnsSettings dnsSettings, RawDataV1 rawDataV1) {
        List list;
        List<DnsFilterInfo> list2;
        List<DnsFilterMeta> listM33231i = rawDataV1.m33231i();
        if (listM33231i == null || (list = (List) CollectionExtensions.m39815b(listM33231i)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            list2 = null;
            DnsFilterInfo dnsFilterInfo = null;
            if (!it.hasNext()) {
                break;
            }
            DnsFilterMeta dnsFilterMeta = (DnsFilterMeta) it.next();
            DnsFilterInfo dnsFilterInfoMo40105ib = this.dnsFilteringManager.mo40105ib(dnsFilterMeta.getUrl());
            if (dnsFilterInfoMo40105ib != null) {
                dnsFilterInfoMo40105ib.m40022f(dnsFilterMeta.getName());
                dnsFilterInfo = dnsFilterInfoMo40105ib;
            }
            if (dnsFilterInfo != null) {
                arrayList.add(dnsFilterInfo);
            }
        }
        List<DnsFilterInfo> list3 = (List) CollectionExtensions.m39815b(arrayList);
        if (list3 != null) {
            dnsSettings.m40258h(rawDataV1.getOverrideDnsFilters());
            list2 = list3;
        }
        dnsSettings.m40256f(list2);
    }

    /* JADX INFO: renamed from: g */
    public final void m32926g(DnsSettings dnsSettings, Integer num) {
        Object next;
        List<FeaturedDnsServer> listM6259g;
        Object next2;
        if (num == null) {
            return;
        }
        DnsProvider dnsProviderMo40092e4 = this.dnsFilteringManager.mo40092e4();
        OptionalHolder<DnsServer> optionalHolder = null;
        if (dnsProviderMo40092e4 != null && (listM6259g = dnsProviderMo40092e4.m6259g()) != null) {
            Iterator<T> it = listM6259g.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (((FeaturedDnsServer) next2).getId() != num.intValue());
            if (((FeaturedDnsServer) next2) != null) {
                dnsSettings.m40257g(new OptionalHolder<>(null));
                return;
            }
        }
        List<DnsProvider> listMo40135u3 = this.dnsFilteringManager.mo40135u3();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = listMo40135u3.iterator();
        while (it2.hasNext()) {
            MutableCollections.m28640C(arrayList, ((DnsProvider) it2.next()).m6259g());
        }
        Iterator it3 = arrayList.iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
        } while (((FeaturedDnsServer) next).getId() != num.intValue());
        FeaturedDnsServer featuredDnsServer = (FeaturedDnsServer) next;
        if (featuredDnsServer != null) {
            optionalHolder = new OptionalHolder<>(featuredDnsServer);
        } else {
            f35968g.info("Failed to find server with id " + num);
        }
        dnsSettings.m40257g(optionalHolder);
    }

    /* JADX INFO: renamed from: h */
    public final void m32927h(DataToApply dataToApply, RawDataV1 rawDataV1) {
        m32933n(dataToApply.getDnsSettings(), rawDataV1);
        m32925f(dataToApply.getDnsSettings(), rawDataV1);
        m32926g(dataToApply.getDnsSettings(), rawDataV1.getDnsServerId());
    }

    /* JADX INFO: renamed from: i */
    public final void m32928i(DataToApply dataToApply, RawDataV1 rawDataV1) {
        List list;
        FilteringSettings filteringSettings = dataToApply.getFilteringSettings();
        List<String> listM33223a = rawDataV1.m33223a();
        filteringSettings.m1516l((listM33223a == null || (list = (List) CollectionExtensions.m39815b(listM33223a)) == null) ? null : _Collections.m28223u0(list, "\n", null, null, 0, null, null, 62, null));
        dataToApply.getFilteringSettings().m1518n(rawDataV1.getBrowsingSecurityEnabled());
        FilteringSettings filteringSettings2 = dataToApply.getFilteringSettings();
        List<String> listM33230h = rawDataV1.m33230h();
        filteringSettings2.m1517m(listM33230h != null ? (List) CollectionExtensions.m39815b(listM33230h) : null);
        m32931l(dataToApply.getFilteringSettings(), rawDataV1.getStealthModeLevel());
        m32930k(dataToApply.getFilteringSettings(), rawDataV1);
        m32923d(dataToApply.getFilteringSettings(), rawDataV1);
        m32932m(dataToApply.getFilteringSettings(), rawDataV1);
    }

    /* JADX INFO: renamed from: j */
    public final void m32929j(DataToApply dataToApply, RawDataV1 rawDataV1) {
        PlusSettings plusSettings = dataToApply.getPlusSettings();
        String license = rawDataV1.getLicense();
        plusSettings.m7046b(license != null ? (String) StringExtensions3.m39841e(license) : null);
    }

    /* JADX INFO: renamed from: k */
    public final void m32930k(FilteringSettings filteringSettings, RawDataV1 rawDataV1) {
        List<PreSetFilterMeta> list;
        List<PreSetFilterMeta> listM33240r = rawDataV1.m33240r();
        if (listM33240r == null || (list = (List) CollectionExtensions.m39815b(listM33240r)) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(list, 10)), 16));
        for (PreSetFilterMeta preSetFilterMeta : list) {
            Tuples tuplesM27680a = Tuples3.m27680a(Integer.valueOf(preSetFilterMeta.getId()), Boolean.valueOf(preSetFilterMeta.getEnable()));
            linkedHashMap.put(tuplesM27680a.m27666c(), tuplesM27680a.m27667d());
        }
        HashMap map = new HashMap();
        EnumEntries<FilterGroup> entries = FilterGroup.getEntries();
        ArrayList arrayList = new ArrayList();
        for (FilterGroup filterGroup : entries) {
            if (filterGroup != FilterGroup.Custom) {
                arrayList.add(filterGroup);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List<FilterWithMeta> listMo16512X5 = this.filteringManager.mo16512X5((FilterGroup) it.next());
            ArrayList<Tuples> arrayList2 = new ArrayList();
            for (FilterWithMeta filterWithMeta : listMo16512X5) {
                Boolean bool = (Boolean) linkedHashMap.get(Integer.valueOf(filterWithMeta.m37226b()));
                Tuples tuplesM27680a2 = bool != null ? Tuples3.m27680a(filterWithMeta, bool) : null;
                if (tuplesM27680a2 != null) {
                    arrayList2.add(tuplesM27680a2);
                }
            }
            for (Tuples tuples : arrayList2) {
                map.put(tuples.m27666c(), tuples.m27667d());
            }
        }
        filteringSettings.m1523s(map);
        filteringSettings.m1521q(rawDataV1.getOverridePreSetFilters());
    }

    /* JADX INFO: renamed from: l */
    public final void m32931l(FilteringSettings filteringSettings, Integer num) {
        if (num != null && num.intValue() == 0) {
            filteringSettings.m1524t(Boolean.TRUE);
            filteringSettings.m1525u(new OptionalHolder<>(StealthModeLevel.High));
            return;
        }
        if (num != null && num.intValue() == 1) {
            filteringSettings.m1524t(Boolean.TRUE);
            filteringSettings.m1525u(new OptionalHolder<>(StealthModeLevel.Ultimate));
            return;
        }
        if (num != null && num.intValue() == 2) {
            filteringSettings.m1524t(Boolean.TRUE);
            filteringSettings.m1525u(new OptionalHolder<>(StealthModeLevel.Custom));
            return;
        }
        if (num != null && num.intValue() == -1) {
            filteringSettings.m1524t(Boolean.FALSE);
            filteringSettings.m1525u(new OptionalHolder<>(null));
        } else if (num != null) {
            f35968g.info("Unknown stealth mode level " + filteringSettings.m1514j());
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m32932m(FilteringSettings filteringSettings, RawDataV1 rawDataV1) {
        List<String> list;
        List<String> listM33243u = rawDataV1.m33243u();
        if (listM33243u == null || (list = (List) CollectionExtensions.m39815b(listM33243u)) == null) {
            return;
        }
        filteringSettings.m1526v(list);
        filteringSettings.m1522r(rawDataV1.getOverrideUserRules());
    }

    /* JADX INFO: renamed from: n */
    public final void m32933n(DnsSettings dnsSettings, RawDataV1 rawDataV1) {
        List<String> list;
        List<String> listM33233k = rawDataV1.m33233k();
        if (listM33233k == null || (list = (List) CollectionExtensions.m39815b(listM33233k)) == null) {
            return;
        }
        dnsSettings.m40260j(list);
        dnsSettings.m40259i(rawDataV1.getOverrideDnsUserRules());
    }

    /* JADX INFO: renamed from: o */
    public final boolean m32934o(FilteringSettings filteringSettings) {
        List<FilterInfo> listM1508d;
        List<String> listM1506b;
        String allowListRules;
        List<String> listM1515k;
        Map<FilterWithMeta, Boolean> mapM1512h = filteringSettings.m1512h();
        return (mapM1512h == null || mapM1512h.isEmpty()) && ((listM1508d = filteringSettings.m1508d()) == null || listM1508d.isEmpty()) && filteringSettings.m1514j() == null && (((listM1506b = filteringSettings.m1506b()) == null || listM1506b.isEmpty()) && (((allowListRules = filteringSettings.getAllowListRules()) == null || StringsJVM.m8997y(allowListRules)) && filteringSettings.getBrowsingSecurityEnabled() == null && ((listM1515k = filteringSettings.m1515k()) == null || listM1515k.isEmpty())));
    }

    /* JADX INFO: renamed from: p */
    public final boolean m32935p(PlusSettings plusSettings) {
        String licenseKey = plusSettings.getLicenseKey();
        return licenseKey == null || StringsJVM.m8997y(licenseKey);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m32936q(DataToApply dataToApply) {
        return m32938s(dataToApply.getDnsSettings()) && m32934o(dataToApply.getFilteringSettings()) && m32935p(dataToApply.getPlusSettings()) && m32937r(dataToApply.getDistributionSettings());
    }

    /* JADX INFO: renamed from: r */
    public final boolean m32937r(DistributionSettings distributionSettings) {
        return distributionSettings.getDisableYoutubePlayer() == null && distributionSettings.getDisableIntegration() == null && distributionSettings.getDisableSecurityRelatedFeatures() == null && distributionSettings.getDisablePauseProtection() == null && distributionSettings.getSimplifiedUiMode() == null;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m32938s(DnsSettings dnsSettings) {
        List<DnsFilterInfo> listM40251a;
        List<String> listM40255e;
        return dnsSettings.m40252b() == null && ((listM40251a = dnsSettings.m40251a()) == null || listM40251a.isEmpty()) && ((listM40255e = dnsSettings.m40255e()) == null || listM40255e.isEmpty());
    }
}
