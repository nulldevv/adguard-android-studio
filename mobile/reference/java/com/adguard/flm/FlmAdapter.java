package com.adguard.flm;

import com.adguard.flm.protobuf.ActiveRulesInfo;
import com.adguard.flm.protobuf.ActiveRulesInfoRaw;
import com.adguard.flm.protobuf.DisabledRulesRaw;
import com.adguard.flm.protobuf.FilterGroup;
import com.adguard.flm.protobuf.FilterListMetadata;
import com.adguard.flm.protobuf.FilterListMetadataWithBody;
import com.adguard.flm.protobuf.FilterListRules;
import com.adguard.flm.protobuf.FilterListRulesRaw;
import com.adguard.flm.protobuf.FilterTag;
import com.adguard.flm.protobuf.FullFilterList;
import com.adguard.flm.protobuf.PullMetadataResult;
import com.adguard.flm.protobuf.RawRequestProxyMode;
import com.adguard.flm.protobuf.RulesCountByFilter;
import com.adguard.flm.protobuf.StoredFilterMetadata;
import com.adguard.flm.protobuf.UpdateResult;
import java.util.List;
import p568kotlin.Metadata;

/* JADX INFO: compiled from: FlmAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u0006J\u001d\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&¢\u0006\u0002\u0010\fJ%\u0010\r\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\u0003H&¢\u0006\u0002\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0005H&J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0012\u001a\u00020\u0005H&J\"\u0010\u0015\u001a\u0004\u0018\u00010\u00162\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u0017\u001a\u00020\u000bH&J\u0010\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\nH&J\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&J\u0010\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\nH&J\u0010\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\nH&J\n\u0010 \u001a\u0004\u0018\u00010\u0005H&J\u000f\u0010!\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\"J\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&J\u001e\u0010%\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&J\u0012\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020\u000bH&J\u001e\u0010*\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&J\u0012\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010)\u001a\u00020\u000bH&J\u0010\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010\nH&JJ\u0010/\u001a\u0004\u0018\u00010(2\u0006\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u00052\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0005H&J2\u00106\u001a\u0004\u0018\u00010(2\u0006\u00100\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u00032\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0005H&J%\u00109\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010:\u001a\u00020\u0003H&¢\u0006\u0002\u0010\u000fJ\b\u0010;\u001a\u00020\u0003H&J\n\u0010<\u001a\u0004\u0018\u00010=H&J\u0010\u0010>\u001a\u00020\u00032\u0006\u0010?\u001a\u00020@H&J\u001e\u0010A\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u000b2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\nH&J\u0018\u0010C\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u0005H&J\u001c\u0010E\u001a\u00020\u00032\u0006\u0010F\u001a\u00020G2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u0005H&J\b\u0010I\u001a\u00020\u0003H&J\u0010\u0010J\u001a\u00020\u00032\u0006\u0010K\u001a\u00020\u0005H&J'\u0010L\u001a\u0004\u0018\u00010\u00032\u0006\u0010)\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0003H&¢\u0006\u0002\u0010MJ(\u0010N\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010O\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010P\u001a\u00020\u0003H&J6\u0010Q\u001a\u0004\u0018\u00010\u00162\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010O\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010P\u001a\u00020\u0003H&J\b\u0010R\u001a\u00020\u0003H&¨\u0006S"}, m34209d2 = {"Lcom/adguard/flm/FlmAdapter;", "Ljava/lang/AutoCloseable;", "changeLocale", "", "suggestedLocale", "", "(Ljava/lang/String;)Ljava/lang/Boolean;", "deleteCustomFilterLists", "", "ids", "", "", "(Ljava/util/List;)Ljava/lang/Long;", "enableFilterLists", "isEnabled", "(Ljava/util/List;Z)Ljava/lang/Long;", "fetchFilterListMetadata", "Lcom/adguard/flm/protobuf/FilterListMetadata;", "url", "fetchFilterListMetadataWithBody", "Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;", "forceUpdateFiltersByIds", "Lcom/adguard/flm/protobuf/UpdateResult;", "looseTimeout", "getActiveRules", "Lcom/adguard/flm/protobuf/ActiveRulesInfo;", "getActiveRulesRaw", "Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;", "getAllGroups", "Lcom/adguard/flm/protobuf/FilterGroup;", "getAllTags", "Lcom/adguard/flm/protobuf/FilterTag;", "getDatabasePath", "getDatabaseVersion", "()Ljava/lang/Integer;", "getDisabledRules", "Lcom/adguard/flm/protobuf/DisabledRulesRaw;", "getFilterRulesAsStrings", "Lcom/adguard/flm/protobuf/FilterListRulesRaw;", "getFullFilterListById", "Lcom/adguard/flm/protobuf/FullFilterList;", "id", "getRulesCount", "Lcom/adguard/flm/protobuf/RulesCountByFilter;", "getStoredFilterMetadataById", "Lcom/adguard/flm/protobuf/StoredFilterMetadata;", "getStoredFiltersMetadata", "installCustomFilterFromString", "downloadUrl", "lastDownloadTime", "isTrusted", "filterBody", "customTitle", "customDescription", "installCustomFilterList", "title", "description", "installFilterLists", "isInstalled", "liftUpDatabase", "pullMetadata", "Lcom/adguard/flm/protobuf/PullMetadataResult;", "saveCustomFilterRules", "rules", "Lcom/adguard/flm/protobuf/FilterListRules;", "saveDisabledRules", "disabledRules", "saveRulesToFileBlob", "filePath", "setProxyMode", "mode", "Lcom/adguard/flm/protobuf/RawRequestProxyMode;", "customAddr", "signAllData", "signAllDataWithNewKey", "integrityKey", "updateCustomFilterMetadata", "(ILjava/lang/String;Z)Ljava/lang/Boolean;", "updateFilters", "ignoreFiltersExpiration", "ignoreFiltersStatus", "updateFiltersByIds", "verifyIntegrity", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public interface FlmAdapter extends AutoCloseable {

    /* JADX INFO: compiled from: FlmAdapter.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ UpdateResult forceUpdateFiltersByIds$default(FlmAdapter flmAdapter, List list, int i10, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forceUpdateFiltersByIds");
            }
            if ((i11 & 2) != 0) {
                i10 = 0;
            }
            return flmAdapter.forceUpdateFiltersByIds(list, i10);
        }

        public static /* synthetic */ FullFilterList installCustomFilterFromString$default(FlmAdapter flmAdapter, String str, long j10, boolean z9, boolean z10, String str2, String str3, String str4, int i10, Object obj) {
            if (obj == null) {
                return flmAdapter.installCustomFilterFromString(str, j10, z9, z10, str2, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : str4);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: installCustomFilterFromString");
        }

        public static /* synthetic */ FullFilterList installCustomFilterList$default(FlmAdapter flmAdapter, String str, boolean z9, String str2, String str3, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: installCustomFilterList");
            }
            if ((i10 & 4) != 0) {
                str2 = null;
            }
            if ((i10 & 8) != 0) {
                str3 = null;
            }
            return flmAdapter.installCustomFilterList(str, z9, str2, str3);
        }

        public static /* synthetic */ boolean setProxyMode$default(FlmAdapter flmAdapter, RawRequestProxyMode rawRequestProxyMode, String str, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setProxyMode");
            }
            if ((i10 & 2) != 0) {
                str = null;
            }
            return flmAdapter.setProxyMode(rawRequestProxyMode, str);
        }

        public static /* synthetic */ UpdateResult updateFilters$default(FlmAdapter flmAdapter, boolean z9, int i10, boolean z10, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateFilters");
            }
            if ((i11 & 1) != 0) {
                z9 = false;
            }
            if ((i11 & 2) != 0) {
                i10 = 0;
            }
            if ((i11 & 4) != 0) {
                z10 = false;
            }
            return flmAdapter.updateFilters(z9, i10, z10);
        }

        public static /* synthetic */ UpdateResult updateFiltersByIds$default(FlmAdapter flmAdapter, List list, boolean z9, int i10, boolean z10, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateFiltersByIds");
            }
            if ((i11 & 2) != 0) {
                z9 = false;
            }
            if ((i11 & 4) != 0) {
                i10 = 0;
            }
            if ((i11 & 8) != 0) {
                z10 = false;
            }
            return flmAdapter.updateFiltersByIds(list, z9, i10, z10);
        }
    }

    Boolean changeLocale(String suggestedLocale);

    Long deleteCustomFilterLists(List<Integer> ids);

    Long enableFilterLists(List<Integer> ids, boolean isEnabled);

    FilterListMetadata fetchFilterListMetadata(String url);

    FilterListMetadataWithBody fetchFilterListMetadataWithBody(String url);

    UpdateResult forceUpdateFiltersByIds(List<Integer> ids, int looseTimeout);

    List<ActiveRulesInfo> getActiveRules();

    List<ActiveRulesInfoRaw> getActiveRulesRaw(List<Integer> ids);

    List<FilterGroup> getAllGroups();

    List<FilterTag> getAllTags();

    String getDatabasePath();

    Integer getDatabaseVersion();

    List<DisabledRulesRaw> getDisabledRules(List<Integer> ids);

    List<FilterListRulesRaw> getFilterRulesAsStrings(List<Integer> ids);

    FullFilterList getFullFilterListById(int id);

    List<RulesCountByFilter> getRulesCount(List<Integer> ids);

    StoredFilterMetadata getStoredFilterMetadataById(int id);

    List<StoredFilterMetadata> getStoredFiltersMetadata();

    FullFilterList installCustomFilterFromString(String downloadUrl, long lastDownloadTime, boolean isEnabled, boolean isTrusted, String filterBody, String customTitle, String customDescription);

    FullFilterList installCustomFilterList(String downloadUrl, boolean isTrusted, String title, String description);

    Long installFilterLists(List<Integer> ids, boolean isInstalled);

    boolean liftUpDatabase();

    PullMetadataResult pullMetadata();

    boolean saveCustomFilterRules(FilterListRules rules);

    boolean saveDisabledRules(int id, List<String> disabledRules);

    boolean saveRulesToFileBlob(int id, String filePath);

    boolean setProxyMode(RawRequestProxyMode mode, String customAddr);

    boolean signAllData();

    boolean signAllDataWithNewKey(String integrityKey);

    Boolean updateCustomFilterMetadata(int id, String title, boolean isTrusted);

    UpdateResult updateFilters(boolean ignoreFiltersExpiration, int looseTimeout, boolean ignoreFiltersStatus);

    UpdateResult updateFiltersByIds(List<Integer> ids, boolean ignoreFiltersExpiration, int looseTimeout, boolean ignoreFiltersStatus);

    boolean verifyIntegrity();
}
