package p040E;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.flm.protobuf.ActiveRulesInfoRaw;
import com.adguard.flm.protobuf.FilterListMetadataWithBody;
import com.adguard.flm.protobuf.FilterListRulesRaw;
import com.adguard.flm.protobuf.FullFilterList;
import com.adguard.flm.protobuf.RulesCountByFilter;
import com.adguard.flm.protobuf.StoredFilterMetadata;
import java.io.File;
import java.util.List;
import p139N8.StringsJVM;
import p330f3.FlmAdapters;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p455q7.FileReadWrite2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E.d, reason: use source file name */
/* JADX INFO: compiled from: FlmFilterCrudDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\u00020\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0013\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u001c\u0010\tJ#\u0010\u001d\u001a\u00020\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u0010J!\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b\u001e\u0010\u0013J7\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b$\u0010%JO\u0010*\u001a\u0004\u0018\u00010#2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010 \u001a\u00020\f2\u0006\u0010'\u001a\u00020\u00162\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\u00020\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b,\u0010-JM\u00100\u001a\u0004\u0018\u00010#2\u0006\u0010\u001f\u001a\u00020\u00162\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010 \u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010\u00162\b\u0010)\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b0\u00101J%\u00103\u001a\u00020\f2\u0006\u00102\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\f¢\u0006\u0004\b3\u00104J!\u00106\u001a\b\u0012\u0004\u0012\u0002050\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b6\u0010\u0013J\u001d\u00109\u001a\u00020\f2\u0006\u00107\u001a\u00020\n2\u0006\u00108\u001a\u00020\u0016¢\u0006\u0004\b9\u0010:J7\u0010;\u001a\u0004\u0018\u00010#2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b;\u0010%JO\u0010<\u001a\u0004\u0018\u00010#2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010 \u001a\u00020\f2\u0006\u0010'\u001a\u00020\u00162\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b<\u0010+J\u001b\u0010=\u001a\u00020\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b=\u0010-JM\u0010>\u001a\u0004\u0018\u00010#2\u0006\u0010\u001f\u001a\u00020\u00162\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010 \u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010\u00162\b\u0010)\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b>\u00101J!\u0010?\u001a\b\u0012\u0004\u0012\u0002050\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b?\u0010\u0013J\u001d\u0010@\u001a\u00020\f2\u0006\u00107\u001a\u00020\n2\u0006\u00108\u001a\u00020\u0016¢\u0006\u0004\b@\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010A¨\u0006B"}, m34209d2 = {"LE/d;", "", "Lf3/d;", "adapters", "<init>", "(Lf3/d;)V", "", "Lcom/adguard/flm/protobuf/StoredFilterMetadata;", "m", "()Ljava/util/List;", "", "ids", "", "isEnabled", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/util/List;Z)J", "Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;", "g", "(Ljava/util/List;)Ljava/util/List;", "Lcom/adguard/flm/protobuf/RulesCountByFilter;", "l", "", "url", "Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;", "f", "(Ljava/lang/String;)Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;", "e", "j", "c", IntegerTokenConverter.CONVERTER_KEY, "downloadUrl", "isTrusted", "title", "description", "Lcom/adguard/flm/protobuf/FullFilterList;", "n", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;", "lastDownloadTime", "filterBody", "customTitle", "customDescription", "p", "(Ljava/lang/String;JZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;", "a", "(Ljava/util/List;)J", "Ljava/io/File;", "bodyFile", "o", "(Ljava/lang/String;Ljava/io/File;JZZLjava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;", "id", "v", "(ILjava/lang/String;Z)Z", "Lcom/adguard/flm/protobuf/FilterListRulesRaw;", "k", "filterId", "filePath", "u", "(ILjava/lang/String;)Z", "q", "s", "b", "r", "h", "t", "Lf3/d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FlmFilterCrudDelegate {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FlmAdapters adapters;

    public FlmFilterCrudDelegate(FlmAdapters adapters) {
        Intrinsics3.m34267g(adapters, "adapters");
        this.adapters = adapters;
    }

    /* JADX INFO: renamed from: a */
    public final long m2142a(List<Integer> ids) {
        Intrinsics3.m34267g(ids, "ids");
        Long lDeleteCustomFilterLists = this.adapters.getStandard().deleteCustomFilterLists(ids);
        if (lDeleteCustomFilterLists != null) {
            return lDeleteCustomFilterLists.longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: b */
    public final long m2143b(List<Integer> ids) {
        Intrinsics3.m34267g(ids, "ids");
        Long lDeleteCustomFilterLists = this.adapters.getDns().deleteCustomFilterLists(ids);
        if (lDeleteCustomFilterLists != null) {
            return lDeleteCustomFilterLists.longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: c */
    public final long m2144c(List<Integer> ids, boolean isEnabled) {
        Intrinsics3.m34267g(ids, "ids");
        Long lEnableFilterLists = this.adapters.getDns().enableFilterLists(ids, isEnabled);
        if (lEnableFilterLists != null) {
            return lEnableFilterLists.longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: d */
    public final long m2145d(List<Integer> ids, boolean isEnabled) {
        Intrinsics3.m34267g(ids, "ids");
        Long lEnableFilterLists = this.adapters.getStandard().enableFilterLists(ids, isEnabled);
        if (lEnableFilterLists != null) {
            return lEnableFilterLists.longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: e */
    public final FilterListMetadataWithBody m2146e(String url) {
        Intrinsics3.m34267g(url, "url");
        return this.adapters.getDns().fetchFilterListMetadataWithBody(url);
    }

    /* JADX INFO: renamed from: f */
    public final FilterListMetadataWithBody m2147f(String url) {
        Intrinsics3.m34267g(url, "url");
        return this.adapters.getStandard().fetchFilterListMetadataWithBody(url);
    }

    /* JADX INFO: renamed from: g */
    public final List<ActiveRulesInfoRaw> m2148g(List<Integer> ids) {
        Intrinsics3.m34267g(ids, "ids");
        return this.adapters.getStandard().getActiveRulesRaw(ids);
    }

    /* JADX INFO: renamed from: h */
    public final List<FilterListRulesRaw> m2149h(List<Integer> ids) {
        Intrinsics3.m34267g(ids, "ids");
        List<FilterListRulesRaw> filterRulesAsStrings = this.adapters.getDns().getFilterRulesAsStrings(ids);
        return filterRulesAsStrings == null ? Collections4.m28624m() : filterRulesAsStrings;
    }

    /* JADX INFO: renamed from: i */
    public final List<RulesCountByFilter> m2150i(List<Integer> ids) {
        Intrinsics3.m34267g(ids, "ids");
        List<RulesCountByFilter> rulesCount = this.adapters.getDns().getRulesCount(ids);
        return rulesCount == null ? Collections4.m28624m() : rulesCount;
    }

    /* JADX INFO: renamed from: j */
    public final List<StoredFilterMetadata> m2151j() {
        List<StoredFilterMetadata> storedFiltersMetadata = this.adapters.getDns().getStoredFiltersMetadata();
        return storedFiltersMetadata == null ? Collections4.m28624m() : storedFiltersMetadata;
    }

    /* JADX INFO: renamed from: k */
    public final List<FilterListRulesRaw> m2152k(List<Integer> ids) {
        Intrinsics3.m34267g(ids, "ids");
        List<FilterListRulesRaw> filterRulesAsStrings = this.adapters.getStandard().getFilterRulesAsStrings(ids);
        return filterRulesAsStrings == null ? Collections4.m28624m() : filterRulesAsStrings;
    }

    /* JADX INFO: renamed from: l */
    public final List<RulesCountByFilter> m2153l(List<Integer> ids) {
        Intrinsics3.m34267g(ids, "ids");
        List<RulesCountByFilter> rulesCount = this.adapters.getStandard().getRulesCount(ids);
        return rulesCount == null ? Collections4.m28624m() : rulesCount;
    }

    /* JADX INFO: renamed from: m */
    public final List<StoredFilterMetadata> m2154m() {
        List<StoredFilterMetadata> storedFiltersMetadata = this.adapters.getStandard().getStoredFiltersMetadata();
        return storedFiltersMetadata == null ? Collections4.m28624m() : storedFiltersMetadata;
    }

    /* JADX INFO: renamed from: n */
    public final FullFilterList m2155n(String downloadUrl, boolean isTrusted, String title, String description) {
        Intrinsics3.m34267g(downloadUrl, "downloadUrl");
        return this.adapters.getStandard().installCustomFilterList(downloadUrl, isTrusted, title, description);
    }

    /* JADX INFO: renamed from: o */
    public final FullFilterList m2156o(String downloadUrl, File bodyFile, long lastDownloadTime, boolean isEnabled, boolean isTrusted, String customTitle, String customDescription) {
        FullFilterList fullFilterListM2155n;
        Intrinsics3.m34267g(downloadUrl, "downloadUrl");
        if (bodyFile != null && bodyFile.exists()) {
            return m2157p(downloadUrl, lastDownloadTime, isEnabled, isTrusted, FileReadWrite2.m37609f(bodyFile, null, 1, null), customTitle, customDescription);
        }
        if (StringsJVM.m8997y(downloadUrl) || (fullFilterListM2155n = m2155n(downloadUrl, isTrusted, customTitle, customDescription)) == null) {
            return null;
        }
        m2145d(CollectionsJVM.m28616e(Integer.valueOf(fullFilterListM2155n.getId())), isEnabled);
        return fullFilterListM2155n;
    }

    /* JADX INFO: renamed from: p */
    public final FullFilterList m2157p(String downloadUrl, long lastDownloadTime, boolean isEnabled, boolean isTrusted, String filterBody, String customTitle, String customDescription) {
        Intrinsics3.m34267g(downloadUrl, "downloadUrl");
        Intrinsics3.m34267g(filterBody, "filterBody");
        return this.adapters.getStandard().installCustomFilterFromString(downloadUrl, lastDownloadTime, isEnabled, isTrusted, filterBody, customTitle, customDescription);
    }

    /* JADX INFO: renamed from: q */
    public final FullFilterList m2158q(String downloadUrl, boolean isTrusted, String title, String description) {
        Intrinsics3.m34267g(downloadUrl, "downloadUrl");
        return this.adapters.getDns().installCustomFilterList(downloadUrl, isTrusted, title, description);
    }

    /* JADX INFO: renamed from: r */
    public final FullFilterList m2159r(String downloadUrl, File bodyFile, long lastDownloadTime, boolean isEnabled, boolean isTrusted, String customTitle, String customDescription) {
        FullFilterList fullFilterListM2158q;
        Intrinsics3.m34267g(downloadUrl, "downloadUrl");
        if (bodyFile != null && bodyFile.exists()) {
            return m2160s(downloadUrl, lastDownloadTime, isEnabled, isTrusted, FileReadWrite2.m37609f(bodyFile, null, 1, null), customTitle, customDescription);
        }
        if (StringsJVM.m8997y(downloadUrl) || (fullFilterListM2158q = m2158q(downloadUrl, false, customTitle, customDescription)) == null) {
            return null;
        }
        m2144c(CollectionsJVM.m28616e(Integer.valueOf(fullFilterListM2158q.getId())), isEnabled);
        return fullFilterListM2158q;
    }

    /* JADX INFO: renamed from: s */
    public final FullFilterList m2160s(String downloadUrl, long lastDownloadTime, boolean isEnabled, boolean isTrusted, String filterBody, String customTitle, String customDescription) {
        Intrinsics3.m34267g(downloadUrl, "downloadUrl");
        Intrinsics3.m34267g(filterBody, "filterBody");
        return this.adapters.getDns().installCustomFilterFromString(downloadUrl, lastDownloadTime, isEnabled, isTrusted, filterBody, customTitle, customDescription);
    }

    /* JADX INFO: renamed from: t */
    public final boolean m2161t(int filterId, String filePath) {
        Intrinsics3.m34267g(filePath, "filePath");
        return this.adapters.getDns().saveRulesToFileBlob(filterId, filePath);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m2162u(int filterId, String filePath) {
        Intrinsics3.m34267g(filePath, "filePath");
        return this.adapters.getStandard().saveRulesToFileBlob(filterId, filePath);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m2163v(int id, String title, boolean isTrusted) {
        Intrinsics3.m34267g(title, "title");
        Boolean boolUpdateCustomFilterMetadata = this.adapters.getStandard().updateCustomFilterMetadata(id, title, isTrusted);
        if (boolUpdateCustomFilterMetadata != null) {
            return boolUpdateCustomFilterMetadata.booleanValue();
        }
        return false;
    }
}
