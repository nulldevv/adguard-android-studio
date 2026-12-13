package p041E0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.flm.FlmAdapter;
import com.adguard.flm.protobuf.FilterListRulesRaw;
import com.adguard.flm.protobuf.StoredFilterMetadata;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p122M1.Filter_N97_b4ffe63840;
import p323e7.Result2;
import p323e7.Result3;
import p330f3.FlmAdapters;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p419n4.Adaptation;
import p419n4.AdaptationResult;
import p459r0.AppMigrationAdapterFactory;
import p459r0.FlmMigrationPreset;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: E0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N97.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"LE0/a;", "Ln4/a;", "Lr0/a;", "appAdapterFactory", "<init>", "(Lr0/a;)V", "Ln4/b;", "a", "()Ln4/b;", "Lcom/adguard/flm/FlmAdapter;", "adapter", "", "label", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "(Lcom/adguard/flm/FlmAdapter;Ljava/lang/String;)V", "Lr0/a;", "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Adaptation_N97 extends Adaptation {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f1381f = LoggerFactory.f756a.m1215b(Reflection.m34216b(Adaptation_N97.class));

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final AppMigrationAdapterFactory appAdapterFactory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N97(AppMigrationAdapterFactory appAdapterFactory) {
        super(appAdapterFactory);
        Intrinsics3.m34267g(appAdapterFactory, "appAdapterFactory");
        this.appAdapterFactory = appAdapterFactory;
    }

    @Override // p419n4.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo16a() throws Exception {
        Logger2 logger2 = f1381f;
        logger2.info("Applying N97 recovery (b4ffe63840): reinstall custom filters with download_url='null' via FLM API");
        FlmAdapters flmAdaptersMo9078c = this.appAdapterFactory.mo9078c(FlmMigrationPreset.Filters);
        if (flmAdaptersMo9078c == null) {
            logger2.info("The storage has no FLM, nothing to repair");
            return AdaptationResult.a.f37562a;
        }
        try {
            m2186d(flmAdaptersMo9078c.getStandard(), "standard");
            m2186d(flmAdaptersMo9078c.getDns(), "dns");
            return AdaptationResult.a.f37562a;
        } finally {
            flmAdaptersMo9078c.close();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2186d(FlmAdapter adapter, String label) {
        Object objM27668a;
        FlmAdapter flmAdapter = adapter;
        List<StoredFilterMetadata> storedFiltersMetadata = adapter.getStoredFiltersMetadata();
        if (storedFiltersMetadata == null) {
            storedFiltersMetadata = Collections4.m28624m();
        }
        ArrayList<StoredFilterMetadata> arrayList = new ArrayList();
        for (Object obj : storedFiltersMetadata) {
            StoredFilterMetadata storedFilterMetadata = (StoredFilterMetadata) obj;
            if (Intrinsics3.m34262b(storedFilterMetadata.getDownload_url(), "null") && storedFilterMetadata.getIs_custom()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            f1381f.debug("No broken custom filters found in " + label + " adapter");
            return;
        }
        f1381f.info("Found " + arrayList.size() + " broken custom filters in " + label + " adapter");
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((StoredFilterMetadata) it.next()).getId()));
        }
        try {
            Result2.Companion companion = Result2.INSTANCE;
            List<FilterListRulesRaw> filterRulesAsStrings = flmAdapter.getFilterRulesAsStrings(arrayList2);
            if (filterRulesAsStrings == null) {
                filterRulesAsStrings = Collections4.m28624m();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(filterRulesAsStrings, 10)), 16));
            for (Object obj2 : filterRulesAsStrings) {
                linkedHashMap.put(Integer.valueOf(((FilterListRulesRaw) obj2).getFilter_id()), obj2);
            }
            objM27668a = Result2.m27668a(linkedHashMap);
        } catch (Throwable th) {
            Result2.Companion companion2 = Result2.INSTANCE;
            objM27668a = Result2.m27668a(Result3.m27672a(th));
        }
        Throwable thM27669b = Result2.m27669b(objM27668a);
        if (thM27669b != null) {
            f1381f.warn("Failed to batch-extract rules for " + label + " adapter: " + thM27669b.getMessage(), thM27669b);
            objM27668a = Maps2.m28278h();
        }
        Map map = (Map) objM27668a;
        for (StoredFilterMetadata storedFilterMetadata2 : arrayList) {
            try {
                FilterListRulesRaw filterListRulesRaw = (FilterListRulesRaw) map.get(Integer.valueOf(storedFilterMetadata2.getId()));
                String rules = filterListRulesRaw != null ? filterListRulesRaw.getRules() : null;
                if (rules == null || rules.length() == 0) {
                    f1381f.warn("Skipping " + label + " filter id=" + storedFilterMetadata2.getId() + ": no rules found");
                } else {
                    Filter_N97_b4ffe63840 filter_N97_b4ffe63840 = new Filter_N97_b4ffe63840(storedFilterMetadata2.getId(), storedFilterMetadata2.getTitle(), storedFilterMetadata2.getDescription(), "", storedFilterMetadata2.getIs_enabled(), storedFilterMetadata2.getIs_trusted(), Long.valueOf(storedFilterMetadata2.getLast_download_time()), rules);
                    flmAdapter.deleteCustomFilterLists(CollectionsJVM.m28616e(Integer.valueOf(filter_N97_b4ffe63840.getId())));
                    Logger2 logger2 = f1381f;
                    logger2.debug("Deleted " + label + " filter id=" + filter_N97_b4ffe63840.getId() + " title=" + filter_N97_b4ffe63840.getTitle());
                    String downloadUrl = filter_N97_b4ffe63840.getDownloadUrl();
                    Long lastDownloadTime = filter_N97_b4ffe63840.getLastDownloadTime();
                    adapter.installCustomFilterFromString(downloadUrl, lastDownloadTime != null ? lastDownloadTime.longValue() : System.currentTimeMillis() / ((long) 1000), filter_N97_b4ffe63840.getIsEnabled(), filter_N97_b4ffe63840.getIsTrusted(), filter_N97_b4ffe63840.getFilterBody(), filter_N97_b4ffe63840.getTitle(), filter_N97_b4ffe63840.getDescription());
                    logger2.info("Reinstalled " + label + " filter (old id=" + filter_N97_b4ffe63840.getId() + ") title=" + filter_N97_b4ffe63840.getTitle());
                }
            } catch (Exception e10) {
                f1381f.warn("Failed to reinstall " + label + " filter id=" + storedFilterMetadata2.getId() + ": " + e10.getMessage(), e10);
            }
            flmAdapter = adapter;
        }
    }
}
