package p500z0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.flm.FlmAdapter;
import com.adguard.flm.protobuf.FilterListRulesRaw;
import com.adguard.flm.protobuf.StoredFilterMetadata;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p011B1.Filter_N97_b4ffe63840;
import p070H6._Ranges;
import p352k2.FlmAdapters;
import p370m0.AppMigrationAdapterFactory;
import p370m0.FlmMigrationPreset;
import p376m6.Result2;
import p376m6.Result3;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.MapsJVM;
import p413q3.Adaptation;
import p413q3.AdaptationResult;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: z0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N97.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, m19802d2 = {"Lz0/a;", "Lq3/a;", "Lm0/a;", "appAdapterFactory", "<init>", "(Lm0/a;)V", "Lq3/b;", "a", "()Lq3/b;", "Lcom/adguard/flm/FlmAdapter;", "adapter", "", "label", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(Lcom/adguard/flm/FlmAdapter;Ljava/lang/String;)V", "Lm0/a;", "e", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Adaptation_N97 extends Adaptation {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f21887f = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Adaptation_N97.class));

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final AppMigrationAdapterFactory appAdapterFactory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N97(AppMigrationAdapterFactory appAdapterFactory) {
        super(appAdapterFactory);
        Intrinsics.m19859f(appAdapterFactory, "appAdapterFactory");
        this.appAdapterFactory = appAdapterFactory;
    }

    @Override // p413q3.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo60a() throws Exception {
        Logger2 logger2 = f21887f;
        logger2.info("Applying N97 recovery (b4ffe63840): reinstall custom filters with download_url='null' via FLM API");
        FlmAdapters flmAdaptersMo21164e = this.appAdapterFactory.mo21164e(FlmMigrationPreset.Filters);
        if (flmAdaptersMo21164e == null) {
            logger2.info("The storage has no FLM, nothing to repair");
            return AdaptationResult.a.f19660a;
        }
        try {
            m26285d(flmAdaptersMo21164e.getStandard(), "standard");
            m26285d(flmAdaptersMo21164e.getDns(), "dns");
            return AdaptationResult.a.f19660a;
        } finally {
            flmAdaptersMo21164e.close();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m26285d(FlmAdapter adapter, String label) {
        Object objM21612a;
        FlmAdapter flmAdapter = adapter;
        List<StoredFilterMetadata> storedFiltersMetadata = adapter.getStoredFiltersMetadata();
        if (storedFiltersMetadata == null) {
            storedFiltersMetadata = Collections5.m22325m();
        }
        ArrayList<StoredFilterMetadata> arrayList = new ArrayList();
        for (Object obj : storedFiltersMetadata) {
            StoredFilterMetadata storedFilterMetadata = (StoredFilterMetadata) obj;
            if (Intrinsics.m19854a(storedFilterMetadata.getDownload_url(), "null") && storedFilterMetadata.getIs_custom()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            f21887f.debug("No broken custom filters found in " + label + " adapter");
            return;
        }
        f21887f.info("Found " + arrayList.size() + " broken custom filters in " + label + " adapter");
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((StoredFilterMetadata) it.next()).getId()));
        }
        try {
            Result2.Companion companion = Result2.INSTANCE;
            List<FilterListRulesRaw> filterRulesAsStrings = flmAdapter.getFilterRulesAsStrings(arrayList2);
            if (filterRulesAsStrings == null) {
                filterRulesAsStrings = Collections5.m22325m();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(filterRulesAsStrings, 10)), 16));
            for (Object obj2 : filterRulesAsStrings) {
                linkedHashMap.put(Integer.valueOf(((FilterListRulesRaw) obj2).getFilter_id()), obj2);
            }
            objM21612a = Result2.m21612a(linkedHashMap);
        } catch (Throwable th) {
            Result2.Companion companion2 = Result2.INSTANCE;
            objM21612a = Result2.m21612a(Result3.m21616a(th));
        }
        Throwable thM21613b = Result2.m21613b(objM21612a);
        if (thM21613b != null) {
            f21887f.warn("Failed to batch-extract rules for " + label + " adapter: " + thM21613b.getMessage(), thM21613b);
            objM21612a = Maps2.m21986h();
        }
        Map map = (Map) objM21612a;
        for (StoredFilterMetadata storedFilterMetadata2 : arrayList) {
            try {
                FilterListRulesRaw filterListRulesRaw = (FilterListRulesRaw) map.get(Integer.valueOf(storedFilterMetadata2.getId()));
                String rules = filterListRulesRaw != null ? filterListRulesRaw.getRules() : null;
                if (rules == null || rules.length() == 0) {
                    f21887f.warn("Skipping " + label + " filter id=" + storedFilterMetadata2.getId() + ": no rules found");
                } else {
                    Filter_N97_b4ffe63840 filter_N97_b4ffe63840 = new Filter_N97_b4ffe63840(storedFilterMetadata2.getId(), storedFilterMetadata2.getTitle(), storedFilterMetadata2.getDescription(), "", storedFilterMetadata2.getIs_enabled(), storedFilterMetadata2.getIs_trusted(), Long.valueOf(storedFilterMetadata2.getLast_download_time()), rules);
                    flmAdapter.deleteCustomFilterLists(CollectionsJVM.m22317e(Integer.valueOf(filter_N97_b4ffe63840.getId())));
                    Logger2 logger2 = f21887f;
                    logger2.debug("Deleted " + label + " filter id=" + filter_N97_b4ffe63840.getId() + " title=" + filter_N97_b4ffe63840.getTitle());
                    String downloadUrl = filter_N97_b4ffe63840.getDownloadUrl();
                    Long lastDownloadTime = filter_N97_b4ffe63840.getLastDownloadTime();
                    adapter.installCustomFilterFromString(downloadUrl, lastDownloadTime != null ? lastDownloadTime.longValue() : System.currentTimeMillis() / ((long) 1000), filter_N97_b4ffe63840.getIsEnabled(), filter_N97_b4ffe63840.getIsTrusted(), filter_N97_b4ffe63840.getFilterBody(), filter_N97_b4ffe63840.getTitle(), filter_N97_b4ffe63840.getDescription());
                    logger2.info("Reinstalled " + label + " filter (old id=" + filter_N97_b4ffe63840.getId() + ") title=" + filter_N97_b4ffe63840.getTitle());
                }
            } catch (Exception e9) {
                f21887f.warn("Failed to reinstall " + label + " filter id=" + storedFilterMetadata2.getId() + ": " + e9.getMessage(), e9);
            }
            flmAdapter = adapter;
        }
    }
}
