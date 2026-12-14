package com.adguard.flm;

import com.adguard.flm.protobuf.*;
import java.util.List;

public interface FlmAdapter extends AutoCloseable {
    Boolean changeLocale(String suggestedLocale);

    Long deleteCustomFilterLists(List<Integer> ids);

    Long enableFilterLists(List<Integer> ids, boolean isEnabled);

    FilterListMetadata fetchFilterListMetadata(String url);

    FilterListMetadataWithBody fetchFilterListMetadataWithBody(String url);

    UpdateResult forceUpdateFiltersByIds(List<Integer> ids, int looseTimeout);

    List<ActiveRulesInfo> getActiveRules();

    List<ActiveRulesInfoRaw> getActiveRulesRaw(List<Integer> filterBy);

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

    FullFilterList installCustomFilterFromString(
            String downloadUrl,
            long lastDownloadTime,
            boolean isEnabled,
            boolean isTrusted,
            String filterBody,
            String customTitle,
            String customDescription);

    FullFilterList installCustomFilterList(
            String downloadUrl,
            boolean isTrusted,
            String title,
            String description);

    Long installFilterLists(List<Integer> ids, boolean isInstalled);

    boolean liftUpDatabase();

    PullMetadataResult pullMetadata();

    boolean saveCustomFilterRules(FilterListRules rules);

    boolean saveDisabledRules(int filterId, List<String> disabledRules);

    boolean saveRulesToFileBlob(int filterId, String filePath);

    boolean setProxyMode(RawRequestProxyMode mode, String customProxyAddr);

    boolean signAllData();

    boolean signAllDataWithNewKey(String integrityKey);

    Boolean updateCustomFilterMetadata(int filterId, String title, boolean isTrusted);

    UpdateResult updateFilters(
            boolean ignoreFiltersExpiration,
            int looseTimeout,
            boolean ignoreFiltersStatus);

    UpdateResult updateFiltersByIds(
            List<Integer> ids,
            boolean ignoreFiltersExpiration,
            int looseTimeout,
            boolean ignoreFiltersStatus);

    boolean verifyIntegrity();

    final class DefaultImpls {
        private DefaultImpls() {}

        public static UpdateResult forceUpdateFiltersByIds$default(
                FlmAdapter adapter,
                List<Integer> ids,
                int looseTimeout,
                int mask,
                Object marker) {
            if (marker != null) {
                throw new UnsupportedOperationException(
                        "Super calls with default arguments not supported in this target, function: forceUpdateFiltersByIds");
            }
            return adapter.forceUpdateFiltersByIds(ids, (mask & 2) != 0 ? 0 : looseTimeout);
        }

        public static FullFilterList installCustomFilterFromString$default(
                FlmAdapter adapter,
                String downloadUrl,
                long lastDownloadTime,
                boolean isEnabled,
                boolean isTrusted,
                String filterBody,
                String customTitle,
                String customDescription,
                int mask,
                Object marker) {
            if (marker != null) {
                throw new UnsupportedOperationException(
                        "Super calls with default arguments not supported in this target, function: installCustomFilterFromString");
            }
            return adapter.installCustomFilterFromString(
                    downloadUrl,
                    lastDownloadTime,
                    isEnabled,
                    isTrusted,
                    filterBody,
                    (mask & 32) != 0 ? null : customTitle,
                    (mask & 64) != 0 ? null : customDescription);
        }

        public static FullFilterList installCustomFilterList$default(
                FlmAdapter adapter,
                String downloadUrl,
                boolean isTrusted,
                String title,
                String description,
                int mask,
                Object marker) {
            if (marker != null) {
                throw new UnsupportedOperationException(
                        "Super calls with default arguments not supported in this target, function: installCustomFilterList");
            }
            return adapter.installCustomFilterList(
                    downloadUrl,
                    isTrusted,
                    (mask & 4) != 0 ? null : title,
                    (mask & 8) != 0 ? null : description);
        }

        public static boolean setProxyMode$default(
                FlmAdapter adapter,
                RawRequestProxyMode mode,
                String customProxyAddr,
                int mask,
                Object marker) {
            if (marker != null) {
                throw new UnsupportedOperationException(
                        "Super calls with default arguments not supported in this target, function: setProxyMode");
            }
            return adapter.setProxyMode(mode, (mask & 2) != 0 ? null : customProxyAddr);
        }

        public static UpdateResult updateFilters$default(
                FlmAdapter adapter,
                boolean ignoreFiltersExpiration,
                int looseTimeout,
                boolean ignoreFiltersStatus,
                int mask,
                Object marker) {
            if (marker != null) {
                throw new UnsupportedOperationException(
                        "Super calls with default arguments not supported in this target, function: updateFilters");
            }
            return adapter.updateFilters(
                    (mask & 1) != 0 ? false : ignoreFiltersExpiration,
                    (mask & 2) != 0 ? 0 : looseTimeout,
                    (mask & 4) != 0 ? false : ignoreFiltersStatus);
        }

        public static UpdateResult updateFiltersByIds$default(
                FlmAdapter adapter,
                List<Integer> ids,
                boolean ignoreFiltersExpiration,
                int looseTimeout,
                boolean ignoreFiltersStatus,
                int mask,
                Object marker) {
            if (marker != null) {
                throw new UnsupportedOperationException(
                        "Super calls with default arguments not supported in this target, function: updateFiltersByIds");
            }
            return adapter.updateFiltersByIds(
                    ids,
                    (mask & 2) != 0 ? false : ignoreFiltersExpiration,
                    (mask & 4) != 0 ? 0 : looseTimeout,
                    (mask & 8) != 0 ? false : ignoreFiltersStatus);
        }
    }
}
