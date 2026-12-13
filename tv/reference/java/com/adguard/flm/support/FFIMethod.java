package com.adguard.flm.support;

import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;

/* JADX INFO: compiled from: FFIMethod.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b#\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#¨\u0006$"}, m19802d2 = {"Lcom/adguard/flm/support/FFIMethod;", "", "(Ljava/lang/String;I)V", "InstallCustomFilterList", "EnableFilterLists", "InstallFilterLists", "DeleteCustomFilterLists", "GetFullFilterListById", "GetStoredFiltersMetadata", "GetStoredFilterMetadataById", "SaveCustomFilterRules", "SaveDisabledRules", "UpdateFilters", "ForceUpdateFiltersByIds", "UpdateFiltersByIds", "FetchFilterListMetadata", "FetchFilterListMetadataWithBody", "LiftUpDatabase", "GetAllTags", "GetAllGroups", "ChangeLocale", "PullMetadata", "UpdateCustomFilterMetadata", "GetDatabasePath", "GetDatabaseVersion", "InstallCustomFilterFromString", "GetActiveRules", "GetActiveRulesRaw", "GetFilterRulesAsStrings", "SaveRulesToFileBlob", "GetDisabledRules", "SetProxyMode", "GetRulesCount", "VerifyIntegrity", "SignAllData", "SignAllDataWithNewKey", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0}, m19806xi = 48)
public enum FFIMethod {
    InstallCustomFilterList,
    EnableFilterLists,
    InstallFilterLists,
    DeleteCustomFilterLists,
    GetFullFilterListById,
    GetStoredFiltersMetadata,
    GetStoredFilterMetadataById,
    SaveCustomFilterRules,
    SaveDisabledRules,
    UpdateFilters,
    ForceUpdateFiltersByIds,
    UpdateFiltersByIds,
    FetchFilterListMetadata,
    FetchFilterListMetadataWithBody,
    LiftUpDatabase,
    GetAllTags,
    GetAllGroups,
    ChangeLocale,
    PullMetadata,
    UpdateCustomFilterMetadata,
    GetDatabasePath,
    GetDatabaseVersion,
    InstallCustomFilterFromString,
    GetActiveRules,
    GetActiveRulesRaw,
    GetFilterRulesAsStrings,
    SaveRulesToFileBlob,
    GetDisabledRules,
    SetProxyMode,
    GetRulesCount,
    VerifyIntegrity,
    SignAllData,
    SignAllDataWithNewKey;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    public static EnumEntries<FFIMethod> getEntries() {
        return $ENTRIES;
    }
}
