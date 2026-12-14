package com.adguard.flm;

import com.adguard.flm.driver.FilterListManagerDriver;
import com.adguard.flm.driver.RustResponse;
import com.adguard.flm.extensions.MessageCompanionExtensionsKt;
import com.adguard.flm.extensions.MessageCompanionExtensions_androidKt;
import com.adguard.flm.logging.FlmLogger;
import com.adguard.flm.protobuf.*;
import com.adguard.flm.support.FFIMethod;
import com.adguard.flm.support.RustResponseType;
import com.squareup.wire.m;
import com.squareup.wire.q;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.r;

public final class FlmAdapterImpl implements FlmAdapter {
    private final FilterListManagerDriver driver;

    public FlmAdapterImpl(FilterListManagerDriver driver) {
        this.driver = Objects.requireNonNull(driver, "driver");
    }

    @Override
    public void close() {
        driver.close();
    }

    private <T> T call(FFIMethod method, m request, Function1 handler) {
        RustResponse response = null;
        try {
            response = driver.call(method, request.encode());
            if (response.getResponseType() != RustResponseType.RustBuffer) {
                FlmLogger.INSTANCE.error$flm_release("Can't process native response for the '"
                        + method + "' method, response type is " + response.getResponseType(), null);
                return null;
            }
            if (!response.getFfiError()) return (T) handler.invoke(response);
            AGOuterError error = MessageCompanionExtensions_androidKt.decodeFromResponse(
                    AGOuterError.ADAPTER, response);
            String message = error == null ? null : error.getMessage();
            FlmLogger.INSTANCE.error$flm_release("Can't process native response for the '"
                    + method + "' method, error message: " + message, null);
            return null;
        } catch (Throwable failure) {
            FlmLogger.INSTANCE.error$flm_release(
                    "The error occurred while calling native method ' " + method + "'", failure);
            return null;
        } finally {
            if (response != null) response.close();
        }
    }

    private static <T extends m> T readResponse(q adapter, RustResponse result, Function1 errorGetter) {
        T message = MessageCompanionExtensions_androidKt.decodeFromResponse(adapter, result);
        if (message == null) return null;
        return MessageCompanionExtensionsKt.getOrProcessError(message, errorGetter);
    }

    @Override
    public Boolean changeLocale(String suggestedLocale) {
        Objects.requireNonNull(suggestedLocale, "suggestedLocale");
        ChangeLocaleRequest request = new ChangeLocaleRequest(suggestedLocale, null, 2, null);
        return call(FFIMethod.ChangeLocale, request, changeLocale$1.INSTANCE);
    }

    @Override
    public Long deleteCustomFilterLists(List<Integer> ids) {
        Objects.requireNonNull(ids, "ids");
        DeleteCustomFilterListsRequest request = new DeleteCustomFilterListsRequest(ids, null, 2, null);
        return call(FFIMethod.DeleteCustomFilterLists, request, deleteCustomFilterLists$1.INSTANCE);
    }

    @Override
    public Long enableFilterLists(List<Integer> ids, boolean isEnabled) {
        Objects.requireNonNull(ids, "ids");
        EnableFilterListsRequest request = new EnableFilterListsRequest(ids, isEnabled, null, 4, null);
        return call(FFIMethod.EnableFilterLists, request, enableFilterLists$1.INSTANCE);
    }

    @Override
    public FilterListMetadata fetchFilterListMetadata(String url) {
        Objects.requireNonNull(url, "url");
        FetchFilterListMetadataRequest request = new FetchFilterListMetadataRequest(url, null, 2, null);
        return call(FFIMethod.FetchFilterListMetadata, request, fetchFilterListMetadata$1.INSTANCE);
    }

    @Override
    public FilterListMetadataWithBody fetchFilterListMetadataWithBody(String url) {
        Objects.requireNonNull(url, "url");
        FetchFilterListMetadataWithBodyRequest request = new FetchFilterListMetadataWithBodyRequest(url, null, 2, null);
        return call(FFIMethod.FetchFilterListMetadataWithBody, request, fetchFilterListMetadataWithBody$1.INSTANCE);
    }

    @Override
    public UpdateResult forceUpdateFiltersByIds(List<Integer> ids, int looseTimeout) {
        Objects.requireNonNull(ids, "ids");
        ForceUpdateFiltersByIdsRequest request = new ForceUpdateFiltersByIdsRequest(ids, looseTimeout, null, 4, null);
        return call(FFIMethod.ForceUpdateFiltersByIds, request, forceUpdateFiltersByIds$1.INSTANCE);
    }

    @Override
    public List<ActiveRulesInfo> getActiveRules() {
        EmptyRequest request = new EmptyRequest();
        return call(FFIMethod.GetActiveRules, request, getActiveRules$1.INSTANCE);
    }

    @Override
    public List<ActiveRulesInfoRaw> getActiveRulesRaw(List<Integer> filterBy) {
        GetActiveRulesRawRequest request = new GetActiveRulesRawRequest(filterBy, null, 2, null);
        return call(FFIMethod.GetActiveRulesRaw, request, getActiveRulesRaw$1.INSTANCE);
    }

    @Override
    public List<FilterGroup> getAllGroups() {
        EmptyRequest request = new EmptyRequest();
        return call(FFIMethod.GetAllGroups, request, getAllGroups$1.INSTANCE);
    }

    @Override
    public List<FilterTag> getAllTags() {
        EmptyRequest request = new EmptyRequest();
        return call(FFIMethod.GetAllTags, request, getAllTags$1.INSTANCE);
    }

    @Override
    public String getDatabasePath() {
        EmptyRequest request = new EmptyRequest();
        return call(FFIMethod.GetDatabasePath, request, getDatabasePath$1.INSTANCE);
    }

    @Override
    public Integer getDatabaseVersion() {
        EmptyRequest request = new EmptyRequest();
        return call(FFIMethod.GetDatabaseVersion, request, getDatabaseVersion$1.INSTANCE);
    }

    @Override
    public List<DisabledRulesRaw> getDisabledRules(List<Integer> ids) {
        Objects.requireNonNull(ids, "ids");
        GetDisabledRulesRequest request = new GetDisabledRulesRequest(ids, null, 2, null);
        return call(FFIMethod.GetDisabledRules, request, getDisabledRules$1.INSTANCE);
    }

    @Override
    public List<FilterListRulesRaw> getFilterRulesAsStrings(List<Integer> ids) {
        Objects.requireNonNull(ids, "ids");
        GetFilterRulesAsStringsRequest request = new GetFilterRulesAsStringsRequest(ids, null, 2, null);
        return call(FFIMethod.GetFilterRulesAsStrings, request, getFilterRulesAsStrings$1.INSTANCE);
    }

    @Override
    public FullFilterList getFullFilterListById(int id) {
        GetFullFilterListByIdRequest request = new GetFullFilterListByIdRequest(id, null, 2, null);
        return call(FFIMethod.GetFullFilterListById, request, getFullFilterListById$1.INSTANCE);
    }

    @Override
    public List<RulesCountByFilter> getRulesCount(List<Integer> ids) {
        Objects.requireNonNull(ids, "ids");
        GetRulesCountRequest request = new GetRulesCountRequest(ids, null, 2, null);
        return call(FFIMethod.GetRulesCount, request, getRulesCount$1.INSTANCE);
    }

    @Override
    public StoredFilterMetadata getStoredFilterMetadataById(int id) {
        GetStoredFilterMetadataByIdRequest request = new GetStoredFilterMetadataByIdRequest(id, null, 2, null);
        return call(FFIMethod.GetStoredFilterMetadataById, request, getStoredFilterMetadataById$1.INSTANCE);
    }

    @Override
    public List<StoredFilterMetadata> getStoredFiltersMetadata() {
        EmptyRequest request = new EmptyRequest();
        return call(FFIMethod.GetStoredFiltersMetadata, request, getStoredFiltersMetadata$1.INSTANCE);
    }

    @Override
    public FullFilterList installCustomFilterFromString(
            String downloadUrl,
            long lastDownloadTime,
            boolean isEnabled,
            boolean isTrusted,
            String filterBody,
            String customTitle,
            String customDescription) {
        Objects.requireNonNull(downloadUrl, "downloadUrl");
        Objects.requireNonNull(filterBody, "filterBody");
        InstallCustomFilterFromStringRequest request = new InstallCustomFilterFromStringRequest(
                downloadUrl,
                lastDownloadTime,
                isEnabled,
                isTrusted,
                filterBody,
                customTitle,
                customDescription,
                null,
                128,
                null);
        return call(FFIMethod.InstallCustomFilterFromString, request, installCustomFilterFromString$1.INSTANCE);
    }

    @Override
    public FullFilterList installCustomFilterList(
            String downloadUrl,
            boolean isTrusted,
            String title,
            String description) {
        Objects.requireNonNull(downloadUrl, "downloadUrl");
        InstallCustomFilterListRequest request = new InstallCustomFilterListRequest(downloadUrl, isTrusted, title, description, null, 16, null);
        return call(FFIMethod.InstallCustomFilterList, request, installCustomFilterList$1.INSTANCE);
    }

    @Override
    public Long installFilterLists(List<Integer> ids, boolean isInstalled) {
        Objects.requireNonNull(ids, "ids");
        InstallFilterListsRequest request = new InstallFilterListsRequest(ids, isInstalled, null, 4, null);
        return call(FFIMethod.InstallFilterLists, request, installFilterLists$1.INSTANCE);
    }

    @Override
    public boolean liftUpDatabase() {
        EmptyRequest request = new EmptyRequest();
        return call(FFIMethod.LiftUpDatabase, request, liftUpDatabase$1.INSTANCE) != null;
    }

    @Override
    public PullMetadataResult pullMetadata() {
        EmptyRequest request = new EmptyRequest();
        return call(FFIMethod.PullMetadata, request, pullMetadata$1.INSTANCE);
    }

    @Override
    public boolean saveCustomFilterRules(FilterListRules rules) {
        Objects.requireNonNull(rules, "rules");
        SaveCustomFilterRulesRequest request = new SaveCustomFilterRulesRequest(rules, null, 2, null);
        return call(FFIMethod.SaveCustomFilterRules, request, saveCustomFilterRules$1.INSTANCE) != null;
    }

    @Override
    public boolean saveDisabledRules(int filterId, List<String> disabledRules) {
        Objects.requireNonNull(disabledRules, "disabledRules");
        SaveDisabledRulesRequest request = new SaveDisabledRulesRequest(filterId, disabledRules, null, 4, null);
        return call(FFIMethod.SaveDisabledRules, request, saveDisabledRules$1.INSTANCE) != null;
    }

    @Override
    public boolean saveRulesToFileBlob(int filterId, String filePath) {
        Objects.requireNonNull(filePath, "filePath");
        SaveRulesToFileBlobRequest request = new SaveRulesToFileBlobRequest(filterId, filePath, null, 4, null);
        return call(FFIMethod.SaveRulesToFileBlob, request, saveRulesToFileBlob$1.INSTANCE) != null;
    }

    @Override
    public boolean setProxyMode(RawRequestProxyMode mode, String customProxyAddr) {
        Objects.requireNonNull(mode, "mode");
        SetProxyModeRequest request = new SetProxyModeRequest(mode, customProxyAddr == null ? "" : customProxyAddr, null, 4, null);
        return call(FFIMethod.SetProxyMode, request, setProxyMode$1.INSTANCE) != null;
    }

    @Override
    public boolean signAllData() {
        EmptyRequest request = new EmptyRequest();
        return call(FFIMethod.SignAllData, request, signAllData$1.INSTANCE) != null;
    }

    @Override
    public boolean signAllDataWithNewKey(String integrityKey) {
        Objects.requireNonNull(integrityKey, "integrityKey");
        SignAllDataWithNewKeyRequest request = new SignAllDataWithNewKeyRequest(integrityKey, null, 2, null);
        return call(FFIMethod.SignAllDataWithNewKey, request, signAllDataWithNewKey$1.INSTANCE) != null;
    }

    @Override
    public Boolean updateCustomFilterMetadata(int filterId, String title, boolean isTrusted) {
        Objects.requireNonNull(title, "title");
        UpdateCustomFilterMetadataRequest request = new UpdateCustomFilterMetadataRequest(filterId, title, isTrusted, null, 8, null);
        return call(FFIMethod.UpdateCustomFilterMetadata, request, updateCustomFilterMetadata$1.INSTANCE);
    }

    @Override
    public UpdateResult updateFilters(
            boolean ignoreFiltersExpiration,
            int looseTimeout,
            boolean ignoreFiltersStatus) {
        UpdateFiltersRequest request = new UpdateFiltersRequest(
                ignoreFiltersExpiration,
                looseTimeout,
                ignoreFiltersStatus,
                null,
                8,
                null);
        return call(FFIMethod.UpdateFilters, request, updateFilters$1.INSTANCE);
    }

    @Override
    public UpdateResult updateFiltersByIds(
            List<Integer> ids,
            boolean ignoreFiltersExpiration,
            int looseTimeout,
            boolean ignoreFiltersStatus) {
        Objects.requireNonNull(ids, "ids");
        UpdateFiltersByIdsRequest request = new UpdateFiltersByIdsRequest(
                ids,
                ignoreFiltersExpiration,
                looseTimeout,
                ignoreFiltersStatus,
                null,
                16,
                null);
        return call(FFIMethod.UpdateFiltersByIds, request, updateFiltersByIds$1.INSTANCE);
    }

    @Override
    public boolean verifyIntegrity() {
        EmptyRequest request = new EmptyRequest();
        return call(FFIMethod.VerifyIntegrity, request, verifyIntegrity$1.INSTANCE) != null;
    }

    // Kotlin callback classes retain their original binary names for existing callers.
    static final class changeLocale$1 extends r implements Function1 {
        public static final changeLocale$1 INSTANCE = new changeLocale$1();

        public changeLocale$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final Boolean invoke(RustResponse result) {
            ChangeLocaleResponse response = readResponse(
                    ChangeLocaleResponse.ADAPTER, result, changeLocale$1$1.INSTANCE);
            return response == null ? null : response.getSuccess();
        }
    }

    static final class changeLocale$1$1 extends B {
        public static final changeLocale$1$1 INSTANCE = new changeLocale$1$1();

        public changeLocale$1$1() {
            super(ChangeLocaleResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((ChangeLocaleResponse) response).getError();
        }
    }

    static final class deleteCustomFilterLists$1 extends r implements Function1 {
        public static final deleteCustomFilterLists$1 INSTANCE = new deleteCustomFilterLists$1();

        public deleteCustomFilterLists$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final Long invoke(RustResponse result) {
            DeleteCustomFilterListsResponse response = readResponse(
                    DeleteCustomFilterListsResponse.ADAPTER, result, deleteCustomFilterLists$1$1.INSTANCE);
            return response == null ? null : response.getCount();
        }
    }

    static final class deleteCustomFilterLists$1$1 extends B {
        public static final deleteCustomFilterLists$1$1 INSTANCE = new deleteCustomFilterLists$1$1();

        public deleteCustomFilterLists$1$1() {
            super(DeleteCustomFilterListsResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((DeleteCustomFilterListsResponse) response).getError();
        }
    }

    static final class enableFilterLists$1 extends r implements Function1 {
        public static final enableFilterLists$1 INSTANCE = new enableFilterLists$1();

        public enableFilterLists$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final Long invoke(RustResponse result) {
            EnableFilterListsResponse response = readResponse(
                    EnableFilterListsResponse.ADAPTER, result, enableFilterLists$1$1.INSTANCE);
            return response == null ? null : response.getCount();
        }
    }

    static final class enableFilterLists$1$1 extends B {
        public static final enableFilterLists$1$1 INSTANCE = new enableFilterLists$1$1();

        public enableFilterLists$1$1() {
            super(EnableFilterListsResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((EnableFilterListsResponse) response).getError();
        }
    }

    static final class fetchFilterListMetadata$1 extends r implements Function1 {
        public static final fetchFilterListMetadata$1 INSTANCE = new fetchFilterListMetadata$1();

        public fetchFilterListMetadata$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final FilterListMetadata invoke(RustResponse result) {
            FetchFilterListMetadataResponse response = readResponse(
                    FetchFilterListMetadataResponse.ADAPTER, result, fetchFilterListMetadata$1$1.INSTANCE);
            return response == null ? null : response.getMetadata();
        }
    }

    static final class fetchFilterListMetadata$1$1 extends B {
        public static final fetchFilterListMetadata$1$1 INSTANCE = new fetchFilterListMetadata$1$1();

        public fetchFilterListMetadata$1$1() {
            super(FetchFilterListMetadataResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((FetchFilterListMetadataResponse) response).getError();
        }
    }

    static final class fetchFilterListMetadataWithBody$1 extends r implements Function1 {
        public static final fetchFilterListMetadataWithBody$1 INSTANCE = new fetchFilterListMetadataWithBody$1();

        public fetchFilterListMetadataWithBody$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final FilterListMetadataWithBody invoke(RustResponse result) {
            FetchFilterListMetadataWithBodyResponse response = readResponse(
                    FetchFilterListMetadataWithBodyResponse.ADAPTER, result, fetchFilterListMetadataWithBody$1$1.INSTANCE);
            return response == null ? null : response.getMetadata();
        }
    }

    static final class fetchFilterListMetadataWithBody$1$1 extends B {
        public static final fetchFilterListMetadataWithBody$1$1 INSTANCE = new fetchFilterListMetadataWithBody$1$1();

        public fetchFilterListMetadataWithBody$1$1() {
            super(FetchFilterListMetadataWithBodyResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((FetchFilterListMetadataWithBodyResponse) response).getError();
        }
    }

    static final class forceUpdateFiltersByIds$1 extends r implements Function1 {
        public static final forceUpdateFiltersByIds$1 INSTANCE = new forceUpdateFiltersByIds$1();

        public forceUpdateFiltersByIds$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final UpdateResult invoke(RustResponse result) {
            ForceUpdateFiltersByIdsResponse response = readResponse(
                    ForceUpdateFiltersByIdsResponse.ADAPTER, result, forceUpdateFiltersByIds$1$1.INSTANCE);
            return response == null ? null : response.getResult();
        }
    }

    static final class forceUpdateFiltersByIds$1$1 extends B {
        public static final forceUpdateFiltersByIds$1$1 INSTANCE = new forceUpdateFiltersByIds$1$1();

        public forceUpdateFiltersByIds$1$1() {
            super(ForceUpdateFiltersByIdsResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((ForceUpdateFiltersByIdsResponse) response).getError();
        }
    }

    static final class getActiveRules$1 extends r implements Function1 {
        public static final getActiveRules$1 INSTANCE = new getActiveRules$1();

        public getActiveRules$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final List<ActiveRulesInfo> invoke(RustResponse result) {
            GetActiveRulesResponse response = readResponse(
                    GetActiveRulesResponse.ADAPTER, result, getActiveRules$1$1.INSTANCE);
            return response == null ? null : response.getRules();
        }
    }

    static final class getActiveRules$1$1 extends B {
        public static final getActiveRules$1$1 INSTANCE = new getActiveRules$1$1();

        public getActiveRules$1$1() {
            super(GetActiveRulesResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((GetActiveRulesResponse) response).getError();
        }
    }

    static final class getActiveRulesRaw$1 extends r implements Function1 {
        public static final getActiveRulesRaw$1 INSTANCE = new getActiveRulesRaw$1();

        public getActiveRulesRaw$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final List<ActiveRulesInfoRaw> invoke(RustResponse result) {
            GetActiveRulesRawResponse response = readResponse(
                    GetActiveRulesRawResponse.ADAPTER, result, getActiveRulesRaw$1$1.INSTANCE);
            return response == null ? null : response.getRules();
        }
    }

    static final class getActiveRulesRaw$1$1 extends B {
        public static final getActiveRulesRaw$1$1 INSTANCE = new getActiveRulesRaw$1$1();

        public getActiveRulesRaw$1$1() {
            super(GetActiveRulesRawResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((GetActiveRulesRawResponse) response).getError();
        }
    }

    static final class getAllGroups$1 extends r implements Function1 {
        public static final getAllGroups$1 INSTANCE = new getAllGroups$1();

        public getAllGroups$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final List<FilterGroup> invoke(RustResponse result) {
            GetAllGroupsResponse response = readResponse(
                    GetAllGroupsResponse.ADAPTER, result, getAllGroups$1$1.INSTANCE);
            return response == null ? null : response.getGroups();
        }
    }

    static final class getAllGroups$1$1 extends B {
        public static final getAllGroups$1$1 INSTANCE = new getAllGroups$1$1();

        public getAllGroups$1$1() {
            super(GetAllGroupsResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((GetAllGroupsResponse) response).getError();
        }
    }

    static final class getAllTags$1 extends r implements Function1 {
        public static final getAllTags$1 INSTANCE = new getAllTags$1();

        public getAllTags$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final List<FilterTag> invoke(RustResponse result) {
            GetAllTagsResponse response = readResponse(
                    GetAllTagsResponse.ADAPTER, result, getAllTags$1$1.INSTANCE);
            return response == null ? null : response.getTags();
        }
    }

    static final class getAllTags$1$1 extends B {
        public static final getAllTags$1$1 INSTANCE = new getAllTags$1$1();

        public getAllTags$1$1() {
            super(GetAllTagsResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((GetAllTagsResponse) response).getError();
        }
    }

    static final class getDatabasePath$1 extends r implements Function1 {
        public static final getDatabasePath$1 INSTANCE = new getDatabasePath$1();

        public getDatabasePath$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final String invoke(RustResponse result) {
            GetDatabasePathResponse response = readResponse(
                    GetDatabasePathResponse.ADAPTER, result, getDatabasePath$1$1.INSTANCE);
            return response == null ? null : response.getPath();
        }
    }

    static final class getDatabasePath$1$1 extends B {
        public static final getDatabasePath$1$1 INSTANCE = new getDatabasePath$1$1();

        public getDatabasePath$1$1() {
            super(GetDatabasePathResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((GetDatabasePathResponse) response).getError();
        }
    }

    static final class getDatabaseVersion$1 extends r implements Function1 {
        public static final getDatabaseVersion$1 INSTANCE = new getDatabaseVersion$1();

        public getDatabaseVersion$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final Integer invoke(RustResponse result) {
            GetDatabaseVersionResponse response = readResponse(
                    GetDatabaseVersionResponse.ADAPTER, result, getDatabaseVersion$1$1.INSTANCE);
            return response == null ? null : response.getVersion();
        }
    }

    static final class getDatabaseVersion$1$1 extends B {
        public static final getDatabaseVersion$1$1 INSTANCE = new getDatabaseVersion$1$1();

        public getDatabaseVersion$1$1() {
            super(GetDatabaseVersionResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((GetDatabaseVersionResponse) response).getError();
        }
    }

    static final class getDisabledRules$1 extends r implements Function1 {
        public static final getDisabledRules$1 INSTANCE = new getDisabledRules$1();

        public getDisabledRules$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final List<DisabledRulesRaw> invoke(RustResponse result) {
            GetDisabledRulesResponse response = readResponse(
                    GetDisabledRulesResponse.ADAPTER, result, getDisabledRules$1$1.INSTANCE);
            return response == null ? null : response.getRules_raw();
        }
    }

    static final class getDisabledRules$1$1 extends B {
        public static final getDisabledRules$1$1 INSTANCE = new getDisabledRules$1$1();

        public getDisabledRules$1$1() {
            super(GetDisabledRulesResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((GetDisabledRulesResponse) response).getError();
        }
    }

    static final class getFilterRulesAsStrings$1 extends r implements Function1 {
        public static final getFilterRulesAsStrings$1 INSTANCE = new getFilterRulesAsStrings$1();

        public getFilterRulesAsStrings$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final List<FilterListRulesRaw> invoke(RustResponse result) {
            GetFilterRulesAsStringsResponse response = readResponse(
                    GetFilterRulesAsStringsResponse.ADAPTER, result, getFilterRulesAsStrings$1$1.INSTANCE);
            return response == null ? null : response.getRules_list();
        }
    }

    static final class getFilterRulesAsStrings$1$1 extends B {
        public static final getFilterRulesAsStrings$1$1 INSTANCE = new getFilterRulesAsStrings$1$1();

        public getFilterRulesAsStrings$1$1() {
            super(GetFilterRulesAsStringsResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((GetFilterRulesAsStringsResponse) response).getError();
        }
    }

    static final class getFullFilterListById$1 extends r implements Function1 {
        public static final getFullFilterListById$1 INSTANCE = new getFullFilterListById$1();

        public getFullFilterListById$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final FullFilterList invoke(RustResponse result) {
            GetFullFilterListByIdResponse response = readResponse(
                    GetFullFilterListByIdResponse.ADAPTER, result, getFullFilterListById$1$1.INSTANCE);
            return response == null ? null : response.getFilter_list();
        }
    }

    static final class getFullFilterListById$1$1 extends B {
        public static final getFullFilterListById$1$1 INSTANCE = new getFullFilterListById$1$1();

        public getFullFilterListById$1$1() {
            super(GetFullFilterListByIdResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((GetFullFilterListByIdResponse) response).getError();
        }
    }

    static final class getRulesCount$1 extends r implements Function1 {
        public static final getRulesCount$1 INSTANCE = new getRulesCount$1();

        public getRulesCount$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final List<RulesCountByFilter> invoke(RustResponse result) {
            GetRulesCountResponse response = readResponse(
                    GetRulesCountResponse.ADAPTER, result, getRulesCount$1$1.INSTANCE);
            return response == null ? null : response.getRules_count_by_filter();
        }
    }

    static final class getRulesCount$1$1 extends B {
        public static final getRulesCount$1$1 INSTANCE = new getRulesCount$1$1();

        public getRulesCount$1$1() {
            super(GetRulesCountResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((GetRulesCountResponse) response).getError();
        }
    }

    static final class getStoredFilterMetadataById$1 extends r implements Function1 {
        public static final getStoredFilterMetadataById$1 INSTANCE = new getStoredFilterMetadataById$1();

        public getStoredFilterMetadataById$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final StoredFilterMetadata invoke(RustResponse result) {
            GetStoredFilterMetadataByIdResponse response = readResponse(
                    GetStoredFilterMetadataByIdResponse.ADAPTER, result, getStoredFilterMetadataById$1$1.INSTANCE);
            return response == null ? null : response.getFilter_list();
        }
    }

    static final class getStoredFilterMetadataById$1$1 extends B {
        public static final getStoredFilterMetadataById$1$1 INSTANCE = new getStoredFilterMetadataById$1$1();

        public getStoredFilterMetadataById$1$1() {
            super(GetStoredFilterMetadataByIdResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((GetStoredFilterMetadataByIdResponse) response).getError();
        }
    }

    static final class getStoredFiltersMetadata$1 extends r implements Function1 {
        public static final getStoredFiltersMetadata$1 INSTANCE = new getStoredFiltersMetadata$1();

        public getStoredFiltersMetadata$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final List<StoredFilterMetadata> invoke(RustResponse result) {
            GetStoredFiltersMetadataResponse response = readResponse(
                    GetStoredFiltersMetadataResponse.ADAPTER, result, getStoredFiltersMetadata$1$1.INSTANCE);
            return response == null ? null : response.getFilter_lists();
        }
    }

    static final class getStoredFiltersMetadata$1$1 extends B {
        public static final getStoredFiltersMetadata$1$1 INSTANCE = new getStoredFiltersMetadata$1$1();

        public getStoredFiltersMetadata$1$1() {
            super(GetStoredFiltersMetadataResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((GetStoredFiltersMetadataResponse) response).getError();
        }
    }

    static final class installCustomFilterFromString$1 extends r implements Function1 {
        public static final installCustomFilterFromString$1 INSTANCE = new installCustomFilterFromString$1();

        public installCustomFilterFromString$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final FullFilterList invoke(RustResponse result) {
            InstallCustomFilterFromStringResponse response = readResponse(
                    InstallCustomFilterFromStringResponse.ADAPTER, result, installCustomFilterFromString$1$1.INSTANCE);
            return response == null ? null : response.getFilter_list();
        }
    }

    static final class installCustomFilterFromString$1$1 extends B {
        public static final installCustomFilterFromString$1$1 INSTANCE = new installCustomFilterFromString$1$1();

        public installCustomFilterFromString$1$1() {
            super(InstallCustomFilterFromStringResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((InstallCustomFilterFromStringResponse) response).getError();
        }
    }

    static final class installCustomFilterList$1 extends r implements Function1 {
        public static final installCustomFilterList$1 INSTANCE = new installCustomFilterList$1();

        public installCustomFilterList$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final FullFilterList invoke(RustResponse result) {
            InstallCustomFilterListResponse response = readResponse(
                    InstallCustomFilterListResponse.ADAPTER, result, installCustomFilterList$1$1.INSTANCE);
            return response == null ? null : response.getFilter_list();
        }
    }

    static final class installCustomFilterList$1$1 extends B {
        public static final installCustomFilterList$1$1 INSTANCE = new installCustomFilterList$1$1();

        public installCustomFilterList$1$1() {
            super(InstallCustomFilterListResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((InstallCustomFilterListResponse) response).getError();
        }
    }

    static final class installFilterLists$1 extends r implements Function1 {
        public static final installFilterLists$1 INSTANCE = new installFilterLists$1();

        public installFilterLists$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final Long invoke(RustResponse result) {
            InstallFilterListsResponse response = readResponse(
                    InstallFilterListsResponse.ADAPTER, result, installFilterLists$1$1.INSTANCE);
            return response == null ? null : response.getCount();
        }
    }

    static final class installFilterLists$1$1 extends B {
        public static final installFilterLists$1$1 INSTANCE = new installFilterLists$1$1();

        public installFilterLists$1$1() {
            super(InstallFilterListsResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((InstallFilterListsResponse) response).getError();
        }
    }

    static final class liftUpDatabase$1 extends r implements Function1 {
        public static final liftUpDatabase$1 INSTANCE = new liftUpDatabase$1();

        public liftUpDatabase$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final EmptyResponse invoke(RustResponse result) {
            EmptyResponse response = readResponse(
                    EmptyResponse.ADAPTER, result, liftUpDatabase$1$1.INSTANCE);
            return response;
        }
    }

    static final class liftUpDatabase$1$1 extends B {
        public static final liftUpDatabase$1$1 INSTANCE = new liftUpDatabase$1$1();

        public liftUpDatabase$1$1() {
            super(EmptyResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((EmptyResponse) response).getError();
        }
    }

    static final class pullMetadata$1 extends r implements Function1 {
        public static final pullMetadata$1 INSTANCE = new pullMetadata$1();

        public pullMetadata$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final PullMetadataResult invoke(RustResponse result) {
            PullMetadataResponse response = readResponse(
                    PullMetadataResponse.ADAPTER, result, pullMetadata$1$1.INSTANCE);
            return response == null ? null : response.getResult();
        }
    }

    static final class pullMetadata$1$1 extends B {
        public static final pullMetadata$1$1 INSTANCE = new pullMetadata$1$1();

        public pullMetadata$1$1() {
            super(PullMetadataResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((PullMetadataResponse) response).getError();
        }
    }

    static final class saveCustomFilterRules$1 extends r implements Function1 {
        public static final saveCustomFilterRules$1 INSTANCE = new saveCustomFilterRules$1();

        public saveCustomFilterRules$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final Boolean invoke(RustResponse result) {
            EmptyResponse response = readResponse(
                    EmptyResponse.ADAPTER, result, saveCustomFilterRules$1$1.INSTANCE);
            return response != null;
        }
    }

    static final class saveCustomFilterRules$1$1 extends B {
        public static final saveCustomFilterRules$1$1 INSTANCE = new saveCustomFilterRules$1$1();

        public saveCustomFilterRules$1$1() {
            super(EmptyResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((EmptyResponse) response).getError();
        }
    }

    static final class saveDisabledRules$1 extends r implements Function1 {
        public static final saveDisabledRules$1 INSTANCE = new saveDisabledRules$1();

        public saveDisabledRules$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final Boolean invoke(RustResponse result) {
            EmptyResponse response = readResponse(
                    EmptyResponse.ADAPTER, result, saveDisabledRules$1$1.INSTANCE);
            return response != null;
        }
    }

    static final class saveDisabledRules$1$1 extends B {
        public static final saveDisabledRules$1$1 INSTANCE = new saveDisabledRules$1$1();

        public saveDisabledRules$1$1() {
            super(EmptyResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((EmptyResponse) response).getError();
        }
    }

    static final class saveRulesToFileBlob$1 extends r implements Function1 {
        public static final saveRulesToFileBlob$1 INSTANCE = new saveRulesToFileBlob$1();

        public saveRulesToFileBlob$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final Boolean invoke(RustResponse result) {
            EmptyResponse response = readResponse(
                    EmptyResponse.ADAPTER, result, saveRulesToFileBlob$1$1.INSTANCE);
            return response != null;
        }
    }

    static final class saveRulesToFileBlob$1$1 extends B {
        public static final saveRulesToFileBlob$1$1 INSTANCE = new saveRulesToFileBlob$1$1();

        public saveRulesToFileBlob$1$1() {
            super(EmptyResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((EmptyResponse) response).getError();
        }
    }

    static final class setProxyMode$1 extends r implements Function1 {
        public static final setProxyMode$1 INSTANCE = new setProxyMode$1();

        public setProxyMode$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final Boolean invoke(RustResponse result) {
            EmptyResponse response = readResponse(
                    EmptyResponse.ADAPTER, result, setProxyMode$1$1.INSTANCE);
            return response != null;
        }
    }

    static final class setProxyMode$1$1 extends B {
        public static final setProxyMode$1$1 INSTANCE = new setProxyMode$1$1();

        public setProxyMode$1$1() {
            super(EmptyResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((EmptyResponse) response).getError();
        }
    }

    static final class signAllData$1 extends r implements Function1 {
        public static final signAllData$1 INSTANCE = new signAllData$1();

        public signAllData$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final Boolean invoke(RustResponse result) {
            EmptyResponse response = readResponse(
                    EmptyResponse.ADAPTER, result, signAllData$1$1.INSTANCE);
            return response != null;
        }
    }

    static final class signAllData$1$1 extends B {
        public static final signAllData$1$1 INSTANCE = new signAllData$1$1();

        public signAllData$1$1() {
            super(EmptyResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((EmptyResponse) response).getError();
        }
    }

    static final class signAllDataWithNewKey$1 extends r implements Function1 {
        public static final signAllDataWithNewKey$1 INSTANCE = new signAllDataWithNewKey$1();

        public signAllDataWithNewKey$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final Boolean invoke(RustResponse result) {
            EmptyResponse response = readResponse(
                    EmptyResponse.ADAPTER, result, signAllDataWithNewKey$1$1.INSTANCE);
            return response != null;
        }
    }

    static final class signAllDataWithNewKey$1$1 extends B {
        public static final signAllDataWithNewKey$1$1 INSTANCE = new signAllDataWithNewKey$1$1();

        public signAllDataWithNewKey$1$1() {
            super(EmptyResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((EmptyResponse) response).getError();
        }
    }

    static final class updateCustomFilterMetadata$1 extends r implements Function1 {
        public static final updateCustomFilterMetadata$1 INSTANCE = new updateCustomFilterMetadata$1();

        public updateCustomFilterMetadata$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final Boolean invoke(RustResponse result) {
            UpdateCustomFilterMetadataResponse response = readResponse(
                    UpdateCustomFilterMetadataResponse.ADAPTER, result, updateCustomFilterMetadata$1$1.INSTANCE);
            return response == null ? null : response.getSuccess();
        }
    }

    static final class updateCustomFilterMetadata$1$1 extends B {
        public static final updateCustomFilterMetadata$1$1 INSTANCE = new updateCustomFilterMetadata$1$1();

        public updateCustomFilterMetadata$1$1() {
            super(UpdateCustomFilterMetadataResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((UpdateCustomFilterMetadataResponse) response).getError();
        }
    }

    static final class updateFilters$1 extends r implements Function1 {
        public static final updateFilters$1 INSTANCE = new updateFilters$1();

        public updateFilters$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final UpdateResult invoke(RustResponse result) {
            UpdateFiltersResponse response = readResponse(
                    UpdateFiltersResponse.ADAPTER, result, updateFilters$1$1.INSTANCE);
            return response == null ? null : response.getResult();
        }
    }

    static final class updateFilters$1$1 extends B {
        public static final updateFilters$1$1 INSTANCE = new updateFilters$1$1();

        public updateFilters$1$1() {
            super(UpdateFiltersResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((UpdateFiltersResponse) response).getError();
        }
    }

    static final class updateFiltersByIds$1 extends r implements Function1 {
        public static final updateFiltersByIds$1 INSTANCE = new updateFiltersByIds$1();

        public updateFiltersByIds$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final UpdateResult invoke(RustResponse result) {
            UpdateFiltersByIdsResponse response = readResponse(
                    UpdateFiltersByIdsResponse.ADAPTER, result, updateFiltersByIds$1$1.INSTANCE);
            return response == null ? null : response.getResult();
        }
    }

    static final class updateFiltersByIds$1$1 extends B {
        public static final updateFiltersByIds$1$1 INSTANCE = new updateFiltersByIds$1$1();

        public updateFiltersByIds$1$1() {
            super(UpdateFiltersByIdsResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((UpdateFiltersByIdsResponse) response).getError();
        }
    }

    static final class verifyIntegrity$1 extends r implements Function1 {
        public static final verifyIntegrity$1 INSTANCE = new verifyIntegrity$1();

        public verifyIntegrity$1() {
            super(1);
        }

        @Override
        public Object invoke(Object result) {
            return invoke((RustResponse) result);
        }

        public final Boolean invoke(RustResponse result) {
            EmptyResponse response = readResponse(
                    EmptyResponse.ADAPTER, result, verifyIntegrity$1$1.INSTANCE);
            return response != null;
        }
    }

    static final class verifyIntegrity$1$1 extends B {
        public static final verifyIntegrity$1$1 INSTANCE = new verifyIntegrity$1$1();

        public verifyIntegrity$1$1() {
            super(EmptyResponse.class, "error", "getError()Lcom/adguard/flm/protobuf/AGOuterError;", 0);
        }

        @Override
        public Object get(Object response) {
            return ((EmptyResponse) response).getError();
        }
    }
}
