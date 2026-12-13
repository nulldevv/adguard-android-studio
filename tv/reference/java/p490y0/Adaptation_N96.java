package p490y0;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.flm.FlmAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import p070H6.PrimitiveRanges2;
import p070H6._Ranges;
import p197V7.StringsJVM;
import p323h3.StorageKeyImpl;
import p352k2.FlmAdapters;
import p370m0.AppMigrationAdapterFactory;
import p370m0.FlmMigrationPreset;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.MapsJVM;
import p386n6.PrimitiveIterators;
import p386n6._Collections;
import p393o3.InterfaceC6790a;
import p393o3.InterfaceC6792c;
import p413q3.Adaptation;
import p413q3.AdaptationResult;
import p423r3.PreferencesAdapter;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: y0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N96.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \u00132\u00020\u0001:\u0003\u0007!\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ;\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0018\u001a\u00020\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001f\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010 ¨\u0006#"}, m19802d2 = {"Ly0/a;", "Lq3/a;", "Lm0/a;", "appAdapterFactory", "<init>", "(Lm0/a;)V", "Lq3/b;", "a", "()Lq3/b;", "Lcom/adguard/flm/FlmAdapter;", TypedValues.Attributes.S_TARGET, "", "Ly0/a$b;", "filtersList", "Ly0/a$c;", "metaList", "", "standard", "Lm6/E;", "e", "(Lcom/adguard/flm/FlmAdapter;Ljava/util/List;Ljava/util/List;Z)V", "", Action.KEY_ATTRIBUTE, "label", "h", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", DateTokenConverter.CONVERTER_KEY, "()V", "json", "g", "(Ljava/lang/String;)Ljava/util/List;", "f", "Lm0/a;", "b", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Adaptation_N96 extends Adaptation {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f21764f = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Adaptation_N96.class));

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final AppMigrationAdapterFactory appAdapterFactory;

    /* JADX INFO: renamed from: y0.a$b, reason: from toString */
    /* JADX INFO: compiled from: Adaptation_N96.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0012\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, m19802d2 = {"Ly0/a$b;", "", "", "id", "", Action.NAME_ATTRIBUTE, "description", "subscriptionUrl", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "Ljava/lang/String;", "c", DateTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class OldFilterData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String description;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String subscriptionUrl;

        public OldFilterData(int i9, String str, String str2, String str3) {
            this.id = i9;
            this.name = str;
            this.description = str2;
            this.subscriptionUrl = str3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getSubscriptionUrl() {
            return this.subscriptionUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OldFilterData)) {
                return false;
            }
            OldFilterData oldFilterData = (OldFilterData) other;
            return this.id == oldFilterData.id && Intrinsics.m19854a(this.name, oldFilterData.name) && Intrinsics.m19854a(this.description, oldFilterData.description) && Intrinsics.m19854a(this.subscriptionUrl, oldFilterData.subscriptionUrl);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.id) * 31;
            String str = this.name;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.description;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.subscriptionUrl;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "OldFilterData(id=" + this.id + ", name=" + this.name + ", description=" + this.description + ", subscriptionUrl=" + this.subscriptionUrl + ")";
        }
    }

    /* JADX INFO: renamed from: y0.a$c, reason: from toString */
    /* JADX INFO: compiled from: Adaptation_N96.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m19802d2 = {"Ly0/a$c;", "", "", "id", "", "enabled", "trusted", "<init>", "(IZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "Z", "()Z", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class OldMetaData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean enabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean trusted;

        public OldMetaData(int i9, boolean z9, boolean z10) {
            this.id = i9;
            this.enabled = z9;
            this.trusted = z10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getTrusted() {
            return this.trusted;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OldMetaData)) {
                return false;
            }
            OldMetaData oldMetaData = (OldMetaData) other;
            return this.id == oldMetaData.id && this.enabled == oldMetaData.enabled && this.trusted == oldMetaData.trusted;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.id) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.trusted);
        }

        public String toString() {
            return "OldMetaData(id=" + this.id + ", enabled=" + this.enabled + ", trusted=" + this.trusted + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N96(AppMigrationAdapterFactory appAdapterFactory) {
        super(appAdapterFactory);
        Intrinsics.m19859f(appAdapterFactory, "appAdapterFactory");
        this.appAdapterFactory = appAdapterFactory;
    }

    @Override // p413q3.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo60a() throws Exception {
        PreferencesAdapter preferencesAdapterMo21163b = this.appAdapterFactory.mo21163b("base");
        List<OldMetaData> listM26144g = m26144g(preferencesAdapterMo21163b.mo18782c(new StorageKeyImpl("filters_list_meta"), null));
        List<OldFilterData> listM26143f = m26143f(preferencesAdapterMo21163b.mo18782c(new StorageKeyImpl("filters_list"), null));
        List<OldMetaData> listM26144g2 = m26144g(preferencesAdapterMo21163b.mo18782c(new StorageKeyImpl("dns_filters_meta"), null));
        List<OldFilterData> listM26143f2 = m26143f(preferencesAdapterMo21163b.mo18782c(new StorageKeyImpl("dns_filters_list"), null));
        if (!(!listM26144g.isEmpty()) && !(!listM26144g2.isEmpty())) {
            f21764f.info("No old filter data to migrate");
            m26141d();
            return AdaptationResult.a.f19660a;
        }
        FlmAdapters flmAdaptersMo21164e = this.appAdapterFactory.mo21164e(FlmMigrationPreset.Filters);
        if (flmAdaptersMo21164e != null) {
            try {
                flmAdaptersMo21164e.getStandard().pullMetadata();
                m26142e(flmAdaptersMo21164e.getStandard(), listM26143f, listM26144g, true);
                m26142e(flmAdaptersMo21164e.getDns(), listM26143f2, listM26144g2, false);
                flmAdaptersMo21164e.close();
            } catch (Throwable th) {
                flmAdaptersMo21164e.close();
                throw th;
            }
        }
        FlmAdapters flmAdaptersMo21164e2 = this.appAdapterFactory.mo21164e(FlmMigrationPreset.DnsFilters);
        if (flmAdaptersMo21164e2 != null) {
            try {
                flmAdaptersMo21164e2.getDns().pullMetadata();
                FlmAdapter.DefaultImpls.forceUpdateFiltersByIds$default(flmAdaptersMo21164e2.getDns(), CollectionsJVM.m22317e(1), 0, 2, null);
                flmAdaptersMo21164e2.getDns().enableFilterLists(CollectionsJVM.m22317e(1), true);
                f21764f.info("DNS preset filter initialized with rules");
                flmAdaptersMo21164e2.close();
            } catch (Throwable th2) {
                flmAdaptersMo21164e2.close();
                throw th2;
            }
        }
        m26145h(listM26144g, "enabled_ids", "standard");
        m26145h(listM26144g2, "dns_enabled_ids", "DNS");
        m26141d();
        return AdaptationResult.a.f19660a;
    }

    /* JADX INFO: renamed from: d */
    public final void m26141d() {
        this.appAdapterFactory.mo21163b("flm_bootstrap").mo18796q(new StorageKeyImpl("initialized"), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: e */
    public final void m26142e(FlmAdapter target, List<OldFilterData> filtersList, List<OldMetaData> metaList, boolean standard) {
        ArrayList<OldMetaData> arrayList = new ArrayList();
        for (Object obj : metaList) {
            if (((OldMetaData) obj).getId() >= 10000) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(filtersList, 10)), 16));
        for (Object obj2 : filtersList) {
            linkedHashMap.put(Integer.valueOf(((OldFilterData) obj2).getId()), obj2);
        }
        InterfaceC6790a fsAdapter = this.appAdapterFactory.getFsAdapter();
        InterfaceC6792c interfaceC6792cMo22546b = fsAdapter.mo18832q().mo22546b("files").mo22546b(standard ? "filters" : "dns_filters");
        for (OldMetaData oldMetaData : arrayList) {
            OldFilterData oldFilterData = (OldFilterData) linkedHashMap.get(Integer.valueOf(oldMetaData.getId()));
            String strMo18824g = fsAdapter.mo18824g(interfaceC6792cMo22546b.mo22546b("filter_" + oldMetaData.getId() + ".txt"));
            String subscriptionUrl = oldFilterData != null ? oldFilterData.getSubscriptionUrl() : null;
            String str = subscriptionUrl == null ? "" : subscriptionUrl;
            if (strMo18824g == null || strMo18824g.length() == 0) {
                if (StringsJVM.m7143y(str)) {
                    f21764f.warn("Skipping custom filter id=" + oldMetaData.getId() + ": neither rules on disk nor a subscription URL");
                } else {
                    f21764f.warn("Custom filter id=" + oldMetaData.getId() + " has no rules on disk, keeping it by its subscription URL");
                }
            }
            target.installCustomFilterFromString(str, 0L, oldMetaData.getEnabled(), oldMetaData.getTrusted(), strMo18824g == null ? "" : strMo18824g, oldFilterData != null ? oldFilterData.getName() : null, oldFilterData != null ? oldFilterData.getDescription() : null);
            f21764f.info("Migrated custom " + (standard ? "CL" : "DNS") + " filter id=" + oldMetaData.getId() + " name=" + (oldFilterData != null ? oldFilterData.getName() : null));
        }
    }

    /* JADX INFO: renamed from: f */
    public final List<OldFilterData> m26143f(String json) {
        if (json == null || json.length() == 0) {
            return Collections5.m22325m();
        }
        try {
            JSONArray jSONArray = new JSONArray(json);
            PrimitiveRanges2 primitiveRanges2M2291o = _Ranges.m2291o(0, jSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = primitiveRanges2M2291o.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(((PrimitiveIterators) it).nextInt());
                String string = null;
                OldFilterData oldFilterData = null;
                string = null;
                if (jSONObjectOptJSONObject != null) {
                    Intrinsics.m19856c(jSONObjectOptJSONObject);
                    int iOptInt = jSONObjectOptJSONObject.optInt("id", -1);
                    String string2 = (!jSONObjectOptJSONObject.has(Action.NAME_ATTRIBUTE) || jSONObjectOptJSONObject.isNull(Action.NAME_ATTRIBUTE)) ? null : jSONObjectOptJSONObject.getString(Action.NAME_ATTRIBUTE);
                    String string3 = (!jSONObjectOptJSONObject.has("description") || jSONObjectOptJSONObject.isNull("description")) ? null : jSONObjectOptJSONObject.getString("description");
                    if (jSONObjectOptJSONObject.has("subscriptionUrl") && !jSONObjectOptJSONObject.isNull("subscriptionUrl")) {
                        string = jSONObjectOptJSONObject.getString("subscriptionUrl");
                    }
                    oldFilterData = new OldFilterData(iOptInt, string2, string3, string);
                }
                if (oldFilterData != null) {
                    arrayList.add(oldFilterData);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((OldFilterData) obj).getId() >= 0) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        } catch (Exception e9) {
            f21764f.error("Failed to parse filters list JSON", e9);
            return Collections5.m22325m();
        }
    }

    /* JADX INFO: renamed from: g */
    public final List<OldMetaData> m26144g(String json) {
        OldMetaData oldMetaData;
        if (json == null || json.length() == 0) {
            return Collections5.m22325m();
        }
        try {
            JSONArray jSONArray = new JSONArray(json);
            PrimitiveRanges2 primitiveRanges2M2291o = _Ranges.m2291o(0, jSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = primitiveRanges2M2291o.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(((PrimitiveIterators) it).nextInt());
                if (jSONObjectOptJSONObject == null) {
                    oldMetaData = null;
                } else {
                    Intrinsics.m19856c(jSONObjectOptJSONObject);
                    oldMetaData = new OldMetaData(jSONObjectOptJSONObject.optInt("id", -1), jSONObjectOptJSONObject.optBoolean("enabled", false), jSONObjectOptJSONObject.optBoolean("trusted", false));
                }
                if (oldMetaData != null) {
                    arrayList.add(oldMetaData);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((OldMetaData) obj).getId() >= 0) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        } catch (Exception e9) {
            f21764f.error("Failed to parse filter meta JSON", e9);
            return Collections5.m22325m();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m26145h(List<OldMetaData> metaList, String key, String label) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : metaList) {
            OldMetaData oldMetaData = (OldMetaData) obj;
            int id = oldMetaData.getId();
            if (1 <= id && id < 10000 && oldMetaData.getEnabled()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(String.valueOf(((OldMetaData) it.next()).getId()));
        }
        Set<String> setM21910d1 = _Collections.m21910d1(arrayList2);
        if (setM21910d1.isEmpty()) {
            return;
        }
        f21764f.info("Staging " + setM21910d1.size() + " enabled " + label + " preset filter IDs");
        this.appAdapterFactory.mo21163b("flm_staged_filter_states").mo18785f(new StorageKeyImpl(key), setM21910d1);
    }
}
