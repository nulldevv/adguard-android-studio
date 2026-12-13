package p031D0;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.flm.FlmAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import org.json.JSONArray;
import org.json.JSONObject;
import p139N8.StringsJVM;
import p320e4.StorageKeyImpl;
import p330f3.FlmAdapters;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7.PrimitiveIterators;
import p334f7._Collections;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p419n4.Adaptation;
import p419n4.AdaptationResult;
import p430o4.PreferencesAdapter;
import p459r0.AppMigrationAdapterFactory;
import p459r0.FlmMigrationPreset;
import p552z7.PrimitiveRanges2;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: D0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N96.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \u00132\u00020\u0001:\u0003\u0007!\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ;\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0018\u001a\u00020\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001f\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010 ¨\u0006#"}, m34209d2 = {"LD0/a;", "Ln4/a;", "Lr0/a;", "appAdapterFactory", "<init>", "(Lr0/a;)V", "Ln4/b;", "a", "()Ln4/b;", "Lcom/adguard/flm/FlmAdapter;", TypedValues.Attributes.S_TARGET, "", "LD0/a$b;", "filtersList", "LD0/a$c;", "metaList", "", "standard", "Le7/E;", "e", "(Lcom/adguard/flm/FlmAdapter;Ljava/util/List;Ljava/util/List;Z)V", "", Action.KEY_ATTRIBUTE, "label", "h", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", DateTokenConverter.CONVERTER_KEY, "()V", "json", "g", "(Ljava/lang/String;)Ljava/util/List;", "f", "Lr0/a;", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Adaptation_N96 extends Adaptation {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f953f = LoggerFactory.f756a.m1215b(Reflection.m34216b(Adaptation_N96.class));

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final AppMigrationAdapterFactory appAdapterFactory;

    /* JADX INFO: renamed from: D0.a$b, reason: from toString */
    /* JADX INFO: compiled from: Adaptation_N96.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0012\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, m34209d2 = {"LD0/a$b;", "", "", "id", "", Action.NAME_ATTRIBUTE, "description", "subscriptionUrl", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "Ljava/lang/String;", "c", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class OldFilterData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String description;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String subscriptionUrl;

        public OldFilterData(int i10, String str, String str2, String str3) {
            this.id = i10;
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
            return this.id == oldFilterData.id && Intrinsics3.m34262b(this.name, oldFilterData.name) && Intrinsics3.m34262b(this.description, oldFilterData.description) && Intrinsics3.m34262b(this.subscriptionUrl, oldFilterData.subscriptionUrl);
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

    /* JADX INFO: renamed from: D0.a$c, reason: from toString */
    /* JADX INFO: compiled from: Adaptation_N96.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m34209d2 = {"LD0/a$c;", "", "", "id", "", "enabled", "trusted", "<init>", "(IZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "Z", "()Z", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class OldMetaData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean enabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean trusted;

        public OldMetaData(int i10, boolean z9, boolean z10) {
            this.id = i10;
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
        Intrinsics3.m34267g(appAdapterFactory, "appAdapterFactory");
        this.appAdapterFactory = appAdapterFactory;
    }

    @Override // p419n4.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo16a() throws Exception {
        PreferencesAdapter preferencesAdapterMo9077b = this.appAdapterFactory.mo9077b("base");
        List<OldMetaData> listM1581g = m1581g(preferencesAdapterMo9077b.mo9392n(new StorageKeyImpl("filters_list_meta"), null));
        List<OldFilterData> listM1580f = m1580f(preferencesAdapterMo9077b.mo9392n(new StorageKeyImpl("filters_list"), null));
        List<OldMetaData> listM1581g2 = m1581g(preferencesAdapterMo9077b.mo9392n(new StorageKeyImpl("dns_filters_meta"), null));
        List<OldFilterData> listM1580f2 = m1580f(preferencesAdapterMo9077b.mo9392n(new StorageKeyImpl("dns_filters_list"), null));
        if (!(!listM1581g.isEmpty()) && !(!listM1581g2.isEmpty())) {
            f953f.info("No old filter data to migrate");
            m1578d();
            return AdaptationResult.a.f37562a;
        }
        FlmAdapters flmAdaptersMo9078c = this.appAdapterFactory.mo9078c(FlmMigrationPreset.Filters);
        if (flmAdaptersMo9078c != null) {
            try {
                flmAdaptersMo9078c.getStandard().pullMetadata();
                m1579e(flmAdaptersMo9078c.getStandard(), listM1580f, listM1581g, true);
                m1579e(flmAdaptersMo9078c.getDns(), listM1580f2, listM1581g2, false);
                flmAdaptersMo9078c.close();
            } catch (Throwable th) {
                flmAdaptersMo9078c.close();
                throw th;
            }
        }
        FlmAdapters flmAdaptersMo9078c2 = this.appAdapterFactory.mo9078c(FlmMigrationPreset.DnsFilters);
        if (flmAdaptersMo9078c2 != null) {
            try {
                flmAdaptersMo9078c2.getDns().pullMetadata();
                FlmAdapter.DefaultImpls.forceUpdateFiltersByIds$default(flmAdaptersMo9078c2.getDns(), CollectionsJVM.m28616e(1), 0, 2, null);
                flmAdaptersMo9078c2.getDns().enableFilterLists(CollectionsJVM.m28616e(1), true);
                f953f.info("DNS preset filter initialized with rules");
                flmAdaptersMo9078c2.close();
            } catch (Throwable th2) {
                flmAdaptersMo9078c2.close();
                throw th2;
            }
        }
        m1582h(listM1581g, "enabled_ids", "standard");
        m1582h(listM1581g2, "dns_enabled_ids", "DNS");
        m1578d();
        return AdaptationResult.a.f37562a;
    }

    /* JADX INFO: renamed from: d */
    public final void m1578d() {
        this.appAdapterFactory.mo9077b("flm_bootstrap").mo9391m(new StorageKeyImpl("initialized"), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: e */
    public final void m1579e(FlmAdapter target, List<OldFilterData> filtersList, List<OldMetaData> metaList, boolean standard) {
        ArrayList<OldMetaData> arrayList = new ArrayList();
        for (Object obj : metaList) {
            if (((OldMetaData) obj).getId() >= 10000) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(filtersList, 10)), 16));
        for (Object obj2 : filtersList) {
            linkedHashMap.put(Integer.valueOf(((OldFilterData) obj2).getId()), obj2);
        }
        InterfaceC9494c fsAdapter = this.appAdapterFactory.getFsAdapter();
        InterfaceC9496e interfaceC9496eMo34367b = fsAdapter.getVirtualRootDir().mo34367b("files").mo34367b(standard ? "filters" : "dns_filters");
        for (OldMetaData oldMetaData : arrayList) {
            OldFilterData oldFilterData = (OldFilterData) linkedHashMap.get(Integer.valueOf(oldMetaData.getId()));
            String strMo9419p = fsAdapter.mo9419p(interfaceC9496eMo34367b.mo34367b("filter_" + oldMetaData.getId() + ".txt"));
            String subscriptionUrl = oldFilterData != null ? oldFilterData.getSubscriptionUrl() : null;
            String str = subscriptionUrl == null ? "" : subscriptionUrl;
            if (strMo9419p == null || strMo9419p.length() == 0) {
                if (StringsJVM.m8997y(str)) {
                    f953f.warn("Skipping custom filter id=" + oldMetaData.getId() + ": neither rules on disk nor a subscription URL");
                } else {
                    f953f.warn("Custom filter id=" + oldMetaData.getId() + " has no rules on disk, keeping it by its subscription URL");
                }
            }
            target.installCustomFilterFromString(str, 0L, oldMetaData.getEnabled(), oldMetaData.getTrusted(), strMo9419p == null ? "" : strMo9419p, oldFilterData != null ? oldFilterData.getName() : null, oldFilterData != null ? oldFilterData.getDescription() : null);
            f953f.info("Migrated custom " + (standard ? "CL" : "DNS") + " filter id=" + oldMetaData.getId() + " name=" + (oldFilterData != null ? oldFilterData.getName() : null));
        }
    }

    /* JADX INFO: renamed from: f */
    public final List<OldFilterData> m1580f(String json) {
        if (json == null || json.length() == 0) {
            return Collections4.m28624m();
        }
        try {
            JSONArray jSONArray = new JSONArray(json);
            PrimitiveRanges2 primitiveRanges2M40833q = _Ranges.m40833q(0, jSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = primitiveRanges2M40833q.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(((PrimitiveIterators) it).nextInt());
                String string = null;
                OldFilterData oldFilterData = null;
                string = null;
                if (jSONObjectOptJSONObject != null) {
                    Intrinsics3.m34264d(jSONObjectOptJSONObject);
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
        } catch (Exception e10) {
            f953f.error("Failed to parse filters list JSON", e10);
            return Collections4.m28624m();
        }
    }

    /* JADX INFO: renamed from: g */
    public final List<OldMetaData> m1581g(String json) {
        OldMetaData oldMetaData;
        if (json == null || json.length() == 0) {
            return Collections4.m28624m();
        }
        try {
            JSONArray jSONArray = new JSONArray(json);
            PrimitiveRanges2 primitiveRanges2M40833q = _Ranges.m40833q(0, jSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = primitiveRanges2M40833q.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(((PrimitiveIterators) it).nextInt());
                if (jSONObjectOptJSONObject == null) {
                    oldMetaData = null;
                } else {
                    Intrinsics3.m34264d(jSONObjectOptJSONObject);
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
        } catch (Exception e10) {
            f953f.error("Failed to parse filter meta JSON", e10);
            return Collections4.m28624m();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m1582h(List<OldMetaData> metaList, String key, String label) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : metaList) {
            OldMetaData oldMetaData = (OldMetaData) obj;
            int id = oldMetaData.getId();
            if (1 <= id && id < 10000 && oldMetaData.getEnabled()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(String.valueOf(((OldMetaData) it.next()).getId()));
        }
        Set<String> setM28202d1 = _Collections.m28202d1(arrayList2);
        if (setM28202d1.isEmpty()) {
            return;
        }
        f953f.info("Staging " + setM28202d1.size() + " enabled " + label + " preset filter IDs");
        this.appAdapterFactory.mo9077b("flm_staged_filter_states").mo9393o(new StorageKeyImpl(key), setM28202d1);
    }
}
