package com.adguard.flm;

import androidx.core.app.NotificationCompat;
import com.adguard.flm.driver.FilterListManagerDriver;
import com.adguard.flm.driver.RustResponse;
import com.adguard.flm.extensions.MessageCompanionExtensions;
import com.adguard.flm.extensions.MessageCompanionExtensions_androidKt;
import com.adguard.flm.logging.FlmLogger;
import com.adguard.flm.protobuf.AGOuterError;
import com.adguard.flm.protobuf.ActiveRulesInfo;
import com.adguard.flm.protobuf.ActiveRulesInfoRaw;
import com.adguard.flm.protobuf.ChangeLocaleRequest;
import com.adguard.flm.protobuf.ChangeLocaleResponse;
import com.adguard.flm.protobuf.DeleteCustomFilterListsRequest;
import com.adguard.flm.protobuf.DeleteCustomFilterListsResponse;
import com.adguard.flm.protobuf.DisabledRulesRaw;
import com.adguard.flm.protobuf.EmptyRequest;
import com.adguard.flm.protobuf.EmptyResponse;
import com.adguard.flm.protobuf.EnableFilterListsRequest;
import com.adguard.flm.protobuf.EnableFilterListsResponse;
import com.adguard.flm.protobuf.FetchFilterListMetadataRequest;
import com.adguard.flm.protobuf.FetchFilterListMetadataResponse;
import com.adguard.flm.protobuf.FetchFilterListMetadataWithBodyRequest;
import com.adguard.flm.protobuf.FetchFilterListMetadataWithBodyResponse;
import com.adguard.flm.protobuf.FilterGroup;
import com.adguard.flm.protobuf.FilterListMetadata;
import com.adguard.flm.protobuf.FilterListMetadataWithBody;
import com.adguard.flm.protobuf.FilterListRules;
import com.adguard.flm.protobuf.FilterListRulesRaw;
import com.adguard.flm.protobuf.FilterTag;
import com.adguard.flm.protobuf.ForceUpdateFiltersByIdsRequest;
import com.adguard.flm.protobuf.ForceUpdateFiltersByIdsResponse;
import com.adguard.flm.protobuf.FullFilterList;
import com.adguard.flm.protobuf.GetActiveRulesRawRequest;
import com.adguard.flm.protobuf.GetActiveRulesRawResponse;
import com.adguard.flm.protobuf.GetActiveRulesResponse;
import com.adguard.flm.protobuf.GetAllGroupsResponse;
import com.adguard.flm.protobuf.GetAllTagsResponse;
import com.adguard.flm.protobuf.GetDatabasePathResponse;
import com.adguard.flm.protobuf.GetDatabaseVersionResponse;
import com.adguard.flm.protobuf.GetDisabledRulesRequest;
import com.adguard.flm.protobuf.GetDisabledRulesResponse;
import com.adguard.flm.protobuf.GetFilterRulesAsStringsRequest;
import com.adguard.flm.protobuf.GetFilterRulesAsStringsResponse;
import com.adguard.flm.protobuf.GetFullFilterListByIdRequest;
import com.adguard.flm.protobuf.GetFullFilterListByIdResponse;
import com.adguard.flm.protobuf.GetRulesCountRequest;
import com.adguard.flm.protobuf.GetRulesCountResponse;
import com.adguard.flm.protobuf.GetStoredFilterMetadataByIdRequest;
import com.adguard.flm.protobuf.GetStoredFilterMetadataByIdResponse;
import com.adguard.flm.protobuf.GetStoredFiltersMetadataResponse;
import com.adguard.flm.protobuf.InstallCustomFilterFromStringRequest;
import com.adguard.flm.protobuf.InstallCustomFilterFromStringResponse;
import com.adguard.flm.protobuf.InstallCustomFilterListRequest;
import com.adguard.flm.protobuf.InstallCustomFilterListResponse;
import com.adguard.flm.protobuf.InstallFilterListsRequest;
import com.adguard.flm.protobuf.InstallFilterListsResponse;
import com.adguard.flm.protobuf.PullMetadataResponse;
import com.adguard.flm.protobuf.PullMetadataResult;
import com.adguard.flm.protobuf.RawRequestProxyMode;
import com.adguard.flm.protobuf.RulesCountByFilter;
import com.adguard.flm.protobuf.SaveCustomFilterRulesRequest;
import com.adguard.flm.protobuf.SaveDisabledRulesRequest;
import com.adguard.flm.protobuf.SaveRulesToFileBlobRequest;
import com.adguard.flm.protobuf.SetProxyModeRequest;
import com.adguard.flm.protobuf.SignAllDataWithNewKeyRequest;
import com.adguard.flm.protobuf.StoredFilterMetadata;
import com.adguard.flm.protobuf.UpdateCustomFilterMetadataRequest;
import com.adguard.flm.protobuf.UpdateCustomFilterMetadataResponse;
import com.adguard.flm.protobuf.UpdateFiltersByIdsRequest;
import com.adguard.flm.protobuf.UpdateFiltersByIdsResponse;
import com.adguard.flm.protobuf.UpdateFiltersRequest;
import com.adguard.flm.protobuf.UpdateFiltersResponse;
import com.adguard.flm.protobuf.UpdateResult;
import com.adguard.flm.support.FFIMethod;
import com.adguard.flm.support.RustResponseType;
import com.squareup.wire.Message2;
import java.util.List;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: FlmAdapterImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JC\u0010\u000e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u00000\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010\"\u001a\u00020\u001cH\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b&\u0010'J'\u0010+\u001a\u0004\u0018\u00010*2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010)\u001a\u00020\u0013H\u0016¢\u0006\u0004\b+\u0010,J'\u0010.\u001a\u0004\u0018\u00010*2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010-\u001a\u00020\u0013H\u0016¢\u0006\u0004\b.\u0010,J\u0019\u00101\u001a\u0004\u0018\u0001002\u0006\u0010/\u001a\u00020\u001fH\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u0016H\u0016¢\u0006\u0004\b4\u0010\u0019J\u0019\u00105\u001a\u0004\u0018\u0001032\u0006\u0010/\u001a\u00020\u001fH\u0016¢\u0006\u0004\b5\u00106J5\u0010;\u001a\u0004\u0018\u0001002\u0006\u00107\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u00132\b\u00109\u001a\u0004\u0018\u00010\u001c2\b\u0010:\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b;\u0010<J)\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010=\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u001f2\u0006\u0010?\u001a\u00020\u0013H\u0016¢\u0006\u0004\bA\u0010BJ'\u0010C\u001a\u0004\u0018\u00010@2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010>\u001a\u00020\u001fH\u0016¢\u0006\u0004\bC\u0010DJ7\u0010E\u001a\u0004\u0018\u00010@2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010=\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u001f2\u0006\u0010?\u001a\u00020\u0013H\u0016¢\u0006\u0004\bE\u0010FJ\u0019\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010G\u001a\u00020\u001cH\u0016¢\u0006\u0004\bI\u0010JJ\u0019\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010G\u001a\u00020\u001cH\u0016¢\u0006\u0004\bL\u0010MJ\u001f\u0010N\u001a\u0004\u0018\u00010*2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0016H\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010R\u001a\u00020\u00132\u0006\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bR\u0010SJ%\u0010U\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u001f2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0016H\u0016¢\u0006\u0004\bU\u0010VJ)\u0010W\u001a\u0004\u0018\u00010\u00132\u0006\u0010/\u001a\u00020\u001f2\u0006\u00109\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u0013H\u0016¢\u0006\u0004\bW\u0010XJM\u0010]\u001a\u0004\u0018\u0001002\u0006\u00107\u001a\u00020\u001c2\u0006\u0010Y\u001a\u00020*2\u0006\u0010-\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u00132\u0006\u0010Z\u001a\u00020\u001c2\b\u0010[\u001a\u0004\u0018\u00010\u001c2\b\u0010\\\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\n\u0012\u0004\u0012\u00020_\u0018\u00010\u0016H\u0016¢\u0006\u0004\b`\u0010\u0019J%\u0010b\u001a\n\u0012\u0004\u0012\u00020a\u0018\u00010\u00162\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0016H\u0016¢\u0006\u0004\bb\u0010cJ%\u0010e\u001a\n\u0012\u0004\u0012\u00020d\u0018\u00010\u00162\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0016H\u0016¢\u0006\u0004\be\u0010cJ\u001f\u0010g\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u001f2\u0006\u0010f\u001a\u00020\u001cH\u0016¢\u0006\u0004\bg\u0010hJ%\u0010j\u001a\n\u0012\u0004\u0012\u00020i\u0018\u00010\u00162\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0016H\u0016¢\u0006\u0004\bj\u0010cJ!\u0010n\u001a\u00020\u00132\u0006\u0010l\u001a\u00020k2\b\u0010m\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\bn\u0010oJ%\u0010q\u001a\n\u0012\u0004\u0012\u00020p\u0018\u00010\u00162\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0016H\u0016¢\u0006\u0004\bq\u0010cJ\u000f\u0010r\u001a\u00020\u0013H\u0016¢\u0006\u0004\br\u0010\u0015J\u000f\u0010s\u001a\u00020\u0013H\u0016¢\u0006\u0004\bs\u0010\u0015J\u0017\u0010u\u001a\u00020\u00132\u0006\u0010t\u001a\u00020\u001cH\u0016¢\u0006\u0004\bu\u0010vR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010w¨\u0006x"}, m19802d2 = {"Lcom/adguard/flm/FlmAdapterImpl;", "Lcom/adguard/flm/FlmAdapter;", "Lcom/adguard/flm/driver/FilterListManagerDriver;", "driver", "<init>", "(Lcom/adguard/flm/driver/FilterListManagerDriver;)V", "T", "Lcom/adguard/flm/support/FFIMethod;", "method", "Lcom/squareup/wire/m;", "request", "Lkotlin/Function1;", "Lcom/adguard/flm/driver/RustResponse;", "processResponse", NotificationCompat.CATEGORY_CALL, "(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lm6/E;", "close", "()V", "", "liftUpDatabase", "()Z", "", "Lcom/adguard/flm/protobuf/FilterTag;", "getAllTags", "()Ljava/util/List;", "Lcom/adguard/flm/protobuf/FilterGroup;", "getAllGroups", "", "getDatabasePath", "()Ljava/lang/String;", "", "getDatabaseVersion", "()Ljava/lang/Integer;", "suggestedLocale", "changeLocale", "(Ljava/lang/String;)Ljava/lang/Boolean;", "Lcom/adguard/flm/protobuf/PullMetadataResult;", "pullMetadata", "()Lcom/adguard/flm/protobuf/PullMetadataResult;", "ids", "isInstalled", "", "installFilterLists", "(Ljava/util/List;Z)Ljava/lang/Long;", "isEnabled", "enableFilterLists", "id", "Lcom/adguard/flm/protobuf/FullFilterList;", "getFullFilterListById", "(I)Lcom/adguard/flm/protobuf/FullFilterList;", "Lcom/adguard/flm/protobuf/StoredFilterMetadata;", "getStoredFiltersMetadata", "getStoredFilterMetadataById", "(I)Lcom/adguard/flm/protobuf/StoredFilterMetadata;", "downloadUrl", "isTrusted", "title", "description", "installCustomFilterList", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;", "ignoreFiltersExpiration", "looseTimeout", "ignoreFiltersStatus", "Lcom/adguard/flm/protobuf/UpdateResult;", "updateFilters", "(ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;", "forceUpdateFiltersByIds", "(Ljava/util/List;I)Lcom/adguard/flm/protobuf/UpdateResult;", "updateFiltersByIds", "(Ljava/util/List;ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;", "url", "Lcom/adguard/flm/protobuf/FilterListMetadata;", "fetchFilterListMetadata", "(Ljava/lang/String;)Lcom/adguard/flm/protobuf/FilterListMetadata;", "Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;", "fetchFilterListMetadataWithBody", "(Ljava/lang/String;)Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;", "deleteCustomFilterLists", "(Ljava/util/List;)Ljava/lang/Long;", "Lcom/adguard/flm/protobuf/FilterListRules;", "rules", "saveCustomFilterRules", "(Lcom/adguard/flm/protobuf/FilterListRules;)Z", "disabledRules", "saveDisabledRules", "(ILjava/util/List;)Z", "updateCustomFilterMetadata", "(ILjava/lang/String;Z)Ljava/lang/Boolean;", "lastDownloadTime", "filterBody", "customTitle", "customDescription", "installCustomFilterFromString", "(Ljava/lang/String;JZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;", "Lcom/adguard/flm/protobuf/ActiveRulesInfo;", "getActiveRules", "Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;", "getActiveRulesRaw", "(Ljava/util/List;)Ljava/util/List;", "Lcom/adguard/flm/protobuf/FilterListRulesRaw;", "getFilterRulesAsStrings", "filePath", "saveRulesToFileBlob", "(ILjava/lang/String;)Z", "Lcom/adguard/flm/protobuf/DisabledRulesRaw;", "getDisabledRules", "Lcom/adguard/flm/protobuf/RawRequestProxyMode;", "mode", "customAddr", "setProxyMode", "(Lcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;)Z", "Lcom/adguard/flm/protobuf/RulesCountByFilter;", "getRulesCount", "verifyIntegrity", "signAllData", "integrityKey", "signAllDataWithNewKey", "(Ljava/lang/String;)Z", "Lcom/adguard/flm/driver/FilterListManagerDriver;", "flm_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FlmAdapterImpl implements FlmAdapter {
    private final FilterListManagerDriver driver;

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$changeLocale$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke", "(Lcom/adguard/flm/driver/RustResponse;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41531 extends Lambda implements Function1<RustResponse, Boolean> {
        public static final C41531 INSTANCE = new C41531();

        public C41531() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final Boolean invoke(RustResponse result) {
            ChangeLocaleResponse changeLocaleResponse;
            Intrinsics.m19859f(result, "result");
            ChangeLocaleResponse changeLocaleResponse2 = (ChangeLocaleResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(ChangeLocaleResponse.ADAPTER, result);
            if (changeLocaleResponse2 == null || (changeLocaleResponse = (ChangeLocaleResponse) MessageCompanionExtensions.getOrProcessError(changeLocaleResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.changeLocale.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((ChangeLocaleResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return Boolean.valueOf(changeLocaleResponse.getSuccess());
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$deleteCustomFilterLists$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke", "(Lcom/adguard/flm/driver/RustResponse;)Ljava/lang/Long;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41541 extends Lambda implements Function1<RustResponse, Long> {
        public static final C41541 INSTANCE = new C41541();

        public C41541() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final Long invoke(RustResponse result) {
            DeleteCustomFilterListsResponse deleteCustomFilterListsResponse;
            Intrinsics.m19859f(result, "result");
            DeleteCustomFilterListsResponse deleteCustomFilterListsResponse2 = (DeleteCustomFilterListsResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(DeleteCustomFilterListsResponse.ADAPTER, result);
            if (deleteCustomFilterListsResponse2 == null || (deleteCustomFilterListsResponse = (DeleteCustomFilterListsResponse) MessageCompanionExtensions.getOrProcessError(deleteCustomFilterListsResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.deleteCustomFilterLists.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((DeleteCustomFilterListsResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return Long.valueOf(deleteCustomFilterListsResponse.getCount());
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$enableFilterLists$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke", "(Lcom/adguard/flm/driver/RustResponse;)Ljava/lang/Long;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41551 extends Lambda implements Function1<RustResponse, Long> {
        public static final C41551 INSTANCE = new C41551();

        public C41551() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final Long invoke(RustResponse result) {
            EnableFilterListsResponse enableFilterListsResponse;
            Intrinsics.m19859f(result, "result");
            EnableFilterListsResponse enableFilterListsResponse2 = (EnableFilterListsResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(EnableFilterListsResponse.ADAPTER, result);
            if (enableFilterListsResponse2 == null || (enableFilterListsResponse = (EnableFilterListsResponse) MessageCompanionExtensions.getOrProcessError(enableFilterListsResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.enableFilterLists.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((EnableFilterListsResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return Long.valueOf(enableFilterListsResponse.getCount());
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$fetchFilterListMetadata$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Lcom/adguard/flm/protobuf/FilterListMetadata;", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41561 extends Lambda implements Function1<RustResponse, FilterListMetadata> {
        public static final C41561 INSTANCE = new C41561();

        public C41561() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final FilterListMetadata invoke(RustResponse result) {
            FetchFilterListMetadataResponse fetchFilterListMetadataResponse;
            Intrinsics.m19859f(result, "result");
            FetchFilterListMetadataResponse fetchFilterListMetadataResponse2 = (FetchFilterListMetadataResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(FetchFilterListMetadataResponse.ADAPTER, result);
            if (fetchFilterListMetadataResponse2 == null || (fetchFilterListMetadataResponse = (FetchFilterListMetadataResponse) MessageCompanionExtensions.getOrProcessError(fetchFilterListMetadataResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.fetchFilterListMetadata.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((FetchFilterListMetadataResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return fetchFilterListMetadataResponse.getMetadata();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$fetchFilterListMetadataWithBody$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41571 extends Lambda implements Function1<RustResponse, FilterListMetadataWithBody> {
        public static final C41571 INSTANCE = new C41571();

        public C41571() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final FilterListMetadataWithBody invoke(RustResponse result) {
            FetchFilterListMetadataWithBodyResponse fetchFilterListMetadataWithBodyResponse;
            Intrinsics.m19859f(result, "result");
            FetchFilterListMetadataWithBodyResponse fetchFilterListMetadataWithBodyResponse2 = (FetchFilterListMetadataWithBodyResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(FetchFilterListMetadataWithBodyResponse.ADAPTER, result);
            if (fetchFilterListMetadataWithBodyResponse2 == null || (fetchFilterListMetadataWithBodyResponse = (FetchFilterListMetadataWithBodyResponse) MessageCompanionExtensions.getOrProcessError(fetchFilterListMetadataWithBodyResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.fetchFilterListMetadataWithBody.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((FetchFilterListMetadataWithBodyResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return fetchFilterListMetadataWithBodyResponse.getMetadata();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$forceUpdateFiltersByIds$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Lcom/adguard/flm/protobuf/UpdateResult;", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41581 extends Lambda implements Function1<RustResponse, UpdateResult> {
        public static final C41581 INSTANCE = new C41581();

        public C41581() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final UpdateResult invoke(RustResponse result) {
            ForceUpdateFiltersByIdsResponse forceUpdateFiltersByIdsResponse;
            Intrinsics.m19859f(result, "result");
            ForceUpdateFiltersByIdsResponse forceUpdateFiltersByIdsResponse2 = (ForceUpdateFiltersByIdsResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(ForceUpdateFiltersByIdsResponse.ADAPTER, result);
            if (forceUpdateFiltersByIdsResponse2 == null || (forceUpdateFiltersByIdsResponse = (ForceUpdateFiltersByIdsResponse) MessageCompanionExtensions.getOrProcessError(forceUpdateFiltersByIdsResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.forceUpdateFiltersByIds.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((ForceUpdateFiltersByIdsResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return forceUpdateFiltersByIdsResponse.getResult();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$getActiveRules$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, m19802d2 = {"<anonymous>", "", "Lcom/adguard/flm/protobuf/ActiveRulesInfo;", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41591 extends Lambda implements Function1<RustResponse, List<? extends ActiveRulesInfo>> {
        public static final C41591 INSTANCE = new C41591();

        public C41591() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final List<ActiveRulesInfo> invoke(RustResponse result) {
            GetActiveRulesResponse getActiveRulesResponse;
            Intrinsics.m19859f(result, "result");
            GetActiveRulesResponse getActiveRulesResponse2 = (GetActiveRulesResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(GetActiveRulesResponse.ADAPTER, result);
            if (getActiveRulesResponse2 == null || (getActiveRulesResponse = (GetActiveRulesResponse) MessageCompanionExtensions.getOrProcessError(getActiveRulesResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.getActiveRules.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((GetActiveRulesResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return getActiveRulesResponse.getRules();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$getActiveRulesRaw$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, m19802d2 = {"<anonymous>", "", "Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41601 extends Lambda implements Function1<RustResponse, List<? extends ActiveRulesInfoRaw>> {
        public static final C41601 INSTANCE = new C41601();

        public C41601() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final List<ActiveRulesInfoRaw> invoke(RustResponse result) {
            GetActiveRulesRawResponse getActiveRulesRawResponse;
            Intrinsics.m19859f(result, "result");
            GetActiveRulesRawResponse getActiveRulesRawResponse2 = (GetActiveRulesRawResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(GetActiveRulesRawResponse.ADAPTER, result);
            if (getActiveRulesRawResponse2 == null || (getActiveRulesRawResponse = (GetActiveRulesRawResponse) MessageCompanionExtensions.getOrProcessError(getActiveRulesRawResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.getActiveRulesRaw.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((GetActiveRulesRawResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return getActiveRulesRawResponse.getRules();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$getAllGroups$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, m19802d2 = {"<anonymous>", "", "Lcom/adguard/flm/protobuf/FilterGroup;", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41611 extends Lambda implements Function1<RustResponse, List<? extends FilterGroup>> {
        public static final C41611 INSTANCE = new C41611();

        public C41611() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final List<FilterGroup> invoke(RustResponse result) {
            GetAllGroupsResponse getAllGroupsResponse;
            Intrinsics.m19859f(result, "result");
            GetAllGroupsResponse getAllGroupsResponse2 = (GetAllGroupsResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(GetAllGroupsResponse.ADAPTER, result);
            if (getAllGroupsResponse2 == null || (getAllGroupsResponse = (GetAllGroupsResponse) MessageCompanionExtensions.getOrProcessError(getAllGroupsResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.getAllGroups.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((GetAllGroupsResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return getAllGroupsResponse.getGroups();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$getAllTags$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, m19802d2 = {"<anonymous>", "", "Lcom/adguard/flm/protobuf/FilterTag;", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41621 extends Lambda implements Function1<RustResponse, List<? extends FilterTag>> {
        public static final C41621 INSTANCE = new C41621();

        public C41621() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final List<FilterTag> invoke(RustResponse result) {
            GetAllTagsResponse getAllTagsResponse;
            Intrinsics.m19859f(result, "result");
            GetAllTagsResponse getAllTagsResponse2 = (GetAllTagsResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(GetAllTagsResponse.ADAPTER, result);
            if (getAllTagsResponse2 == null || (getAllTagsResponse = (GetAllTagsResponse) MessageCompanionExtensions.getOrProcessError(getAllTagsResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.getAllTags.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((GetAllTagsResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return getAllTagsResponse.getTags();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$getDatabasePath$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41631 extends Lambda implements Function1<RustResponse, String> {
        public static final C41631 INSTANCE = new C41631();

        public C41631() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final String invoke(RustResponse result) {
            GetDatabasePathResponse getDatabasePathResponse;
            Intrinsics.m19859f(result, "result");
            GetDatabasePathResponse getDatabasePathResponse2 = (GetDatabasePathResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(GetDatabasePathResponse.ADAPTER, result);
            if (getDatabasePathResponse2 == null || (getDatabasePathResponse = (GetDatabasePathResponse) MessageCompanionExtensions.getOrProcessError(getDatabasePathResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.getDatabasePath.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((GetDatabasePathResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return getDatabasePathResponse.getPath();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$getDatabaseVersion$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke", "(Lcom/adguard/flm/driver/RustResponse;)Ljava/lang/Integer;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41641 extends Lambda implements Function1<RustResponse, Integer> {
        public static final C41641 INSTANCE = new C41641();

        public C41641() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final Integer invoke(RustResponse result) {
            GetDatabaseVersionResponse getDatabaseVersionResponse;
            Intrinsics.m19859f(result, "result");
            GetDatabaseVersionResponse getDatabaseVersionResponse2 = (GetDatabaseVersionResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(GetDatabaseVersionResponse.ADAPTER, result);
            if (getDatabaseVersionResponse2 == null || (getDatabaseVersionResponse = (GetDatabaseVersionResponse) MessageCompanionExtensions.getOrProcessError(getDatabaseVersionResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.getDatabaseVersion.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((GetDatabaseVersionResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return getDatabaseVersionResponse.getVersion();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$getDisabledRules$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, m19802d2 = {"<anonymous>", "", "Lcom/adguard/flm/protobuf/DisabledRulesRaw;", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41651 extends Lambda implements Function1<RustResponse, List<? extends DisabledRulesRaw>> {
        public static final C41651 INSTANCE = new C41651();

        public C41651() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final List<DisabledRulesRaw> invoke(RustResponse result) {
            GetDisabledRulesResponse getDisabledRulesResponse;
            Intrinsics.m19859f(result, "result");
            GetDisabledRulesResponse getDisabledRulesResponse2 = (GetDisabledRulesResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(GetDisabledRulesResponse.ADAPTER, result);
            if (getDisabledRulesResponse2 == null || (getDisabledRulesResponse = (GetDisabledRulesResponse) MessageCompanionExtensions.getOrProcessError(getDisabledRulesResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.getDisabledRules.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((GetDisabledRulesResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return getDisabledRulesResponse.getRules_raw();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$getFilterRulesAsStrings$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, m19802d2 = {"<anonymous>", "", "Lcom/adguard/flm/protobuf/FilterListRulesRaw;", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41661 extends Lambda implements Function1<RustResponse, List<? extends FilterListRulesRaw>> {
        public static final C41661 INSTANCE = new C41661();

        public C41661() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final List<FilterListRulesRaw> invoke(RustResponse result) {
            GetFilterRulesAsStringsResponse getFilterRulesAsStringsResponse;
            Intrinsics.m19859f(result, "result");
            GetFilterRulesAsStringsResponse getFilterRulesAsStringsResponse2 = (GetFilterRulesAsStringsResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(GetFilterRulesAsStringsResponse.ADAPTER, result);
            if (getFilterRulesAsStringsResponse2 == null || (getFilterRulesAsStringsResponse = (GetFilterRulesAsStringsResponse) MessageCompanionExtensions.getOrProcessError(getFilterRulesAsStringsResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.getFilterRulesAsStrings.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((GetFilterRulesAsStringsResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return getFilterRulesAsStringsResponse.getRules_list();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$getFullFilterListById$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Lcom/adguard/flm/protobuf/FullFilterList;", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41671 extends Lambda implements Function1<RustResponse, FullFilterList> {
        public static final C41671 INSTANCE = new C41671();

        public C41671() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final FullFilterList invoke(RustResponse result) {
            GetFullFilterListByIdResponse getFullFilterListByIdResponse;
            Intrinsics.m19859f(result, "result");
            GetFullFilterListByIdResponse getFullFilterListByIdResponse2 = (GetFullFilterListByIdResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(GetFullFilterListByIdResponse.ADAPTER, result);
            if (getFullFilterListByIdResponse2 == null || (getFullFilterListByIdResponse = (GetFullFilterListByIdResponse) MessageCompanionExtensions.getOrProcessError(getFullFilterListByIdResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.getFullFilterListById.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((GetFullFilterListByIdResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return getFullFilterListByIdResponse.getFilter_list();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$getRulesCount$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, m19802d2 = {"<anonymous>", "", "Lcom/adguard/flm/protobuf/RulesCountByFilter;", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41681 extends Lambda implements Function1<RustResponse, List<? extends RulesCountByFilter>> {
        public static final C41681 INSTANCE = new C41681();

        public C41681() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final List<RulesCountByFilter> invoke(RustResponse result) {
            GetRulesCountResponse getRulesCountResponse;
            Intrinsics.m19859f(result, "result");
            GetRulesCountResponse getRulesCountResponse2 = (GetRulesCountResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(GetRulesCountResponse.ADAPTER, result);
            if (getRulesCountResponse2 == null || (getRulesCountResponse = (GetRulesCountResponse) MessageCompanionExtensions.getOrProcessError(getRulesCountResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.getRulesCount.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((GetRulesCountResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return getRulesCountResponse.getRules_count_by_filter();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$getStoredFilterMetadataById$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Lcom/adguard/flm/protobuf/StoredFilterMetadata;", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41691 extends Lambda implements Function1<RustResponse, StoredFilterMetadata> {
        public static final C41691 INSTANCE = new C41691();

        public C41691() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final StoredFilterMetadata invoke(RustResponse result) {
            GetStoredFilterMetadataByIdResponse getStoredFilterMetadataByIdResponse;
            Intrinsics.m19859f(result, "result");
            GetStoredFilterMetadataByIdResponse getStoredFilterMetadataByIdResponse2 = (GetStoredFilterMetadataByIdResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(GetStoredFilterMetadataByIdResponse.ADAPTER, result);
            if (getStoredFilterMetadataByIdResponse2 == null || (getStoredFilterMetadataByIdResponse = (GetStoredFilterMetadataByIdResponse) MessageCompanionExtensions.getOrProcessError(getStoredFilterMetadataByIdResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.getStoredFilterMetadataById.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((GetStoredFilterMetadataByIdResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return getStoredFilterMetadataByIdResponse.getFilter_list();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$getStoredFiltersMetadata$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, m19802d2 = {"<anonymous>", "", "Lcom/adguard/flm/protobuf/StoredFilterMetadata;", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41701 extends Lambda implements Function1<RustResponse, List<? extends StoredFilterMetadata>> {
        public static final C41701 INSTANCE = new C41701();

        public C41701() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final List<StoredFilterMetadata> invoke(RustResponse result) {
            GetStoredFiltersMetadataResponse getStoredFiltersMetadataResponse;
            Intrinsics.m19859f(result, "result");
            GetStoredFiltersMetadataResponse getStoredFiltersMetadataResponse2 = (GetStoredFiltersMetadataResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(GetStoredFiltersMetadataResponse.ADAPTER, result);
            if (getStoredFiltersMetadataResponse2 == null || (getStoredFiltersMetadataResponse = (GetStoredFiltersMetadataResponse) MessageCompanionExtensions.getOrProcessError(getStoredFiltersMetadataResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.getStoredFiltersMetadata.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((GetStoredFiltersMetadataResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return getStoredFiltersMetadataResponse.getFilter_lists();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$installCustomFilterFromString$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Lcom/adguard/flm/protobuf/FullFilterList;", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41711 extends Lambda implements Function1<RustResponse, FullFilterList> {
        public static final C41711 INSTANCE = new C41711();

        public C41711() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final FullFilterList invoke(RustResponse result) {
            InstallCustomFilterFromStringResponse installCustomFilterFromStringResponse;
            Intrinsics.m19859f(result, "result");
            InstallCustomFilterFromStringResponse installCustomFilterFromStringResponse2 = (InstallCustomFilterFromStringResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(InstallCustomFilterFromStringResponse.ADAPTER, result);
            if (installCustomFilterFromStringResponse2 == null || (installCustomFilterFromStringResponse = (InstallCustomFilterFromStringResponse) MessageCompanionExtensions.getOrProcessError(installCustomFilterFromStringResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.installCustomFilterFromString.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((InstallCustomFilterFromStringResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return installCustomFilterFromStringResponse.getFilter_list();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$installCustomFilterList$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Lcom/adguard/flm/protobuf/FullFilterList;", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41721 extends Lambda implements Function1<RustResponse, FullFilterList> {
        public static final C41721 INSTANCE = new C41721();

        public C41721() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final FullFilterList invoke(RustResponse result) {
            InstallCustomFilterListResponse installCustomFilterListResponse;
            Intrinsics.m19859f(result, "result");
            InstallCustomFilterListResponse installCustomFilterListResponse2 = (InstallCustomFilterListResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(InstallCustomFilterListResponse.ADAPTER, result);
            if (installCustomFilterListResponse2 == null || (installCustomFilterListResponse = (InstallCustomFilterListResponse) MessageCompanionExtensions.getOrProcessError(installCustomFilterListResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.installCustomFilterList.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((InstallCustomFilterListResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return installCustomFilterListResponse.getFilter_list();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$installFilterLists$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke", "(Lcom/adguard/flm/driver/RustResponse;)Ljava/lang/Long;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41731 extends Lambda implements Function1<RustResponse, Long> {
        public static final C41731 INSTANCE = new C41731();

        public C41731() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final Long invoke(RustResponse result) {
            InstallFilterListsResponse installFilterListsResponse;
            Intrinsics.m19859f(result, "result");
            InstallFilterListsResponse installFilterListsResponse2 = (InstallFilterListsResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(InstallFilterListsResponse.ADAPTER, result);
            if (installFilterListsResponse2 == null || (installFilterListsResponse = (InstallFilterListsResponse) MessageCompanionExtensions.getOrProcessError(installFilterListsResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.installFilterLists.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((InstallFilterListsResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return Long.valueOf(installFilterListsResponse.getCount());
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$liftUpDatabase$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Lcom/adguard/flm/protobuf/EmptyResponse;", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41741 extends Lambda implements Function1<RustResponse, EmptyResponse> {
        public static final C41741 INSTANCE = new C41741();

        public C41741() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final EmptyResponse invoke(RustResponse result) {
            Intrinsics.m19859f(result, "result");
            EmptyResponse emptyResponse = (EmptyResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(EmptyResponse.ADAPTER, result);
            if (emptyResponse != null) {
                return (EmptyResponse) MessageCompanionExtensions.getOrProcessError(emptyResponse, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.liftUpDatabase.1.1
                    @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                    public Object get(Object obj) {
                        return ((EmptyResponse) obj).getError();
                    }
                });
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$pullMetadata$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Lcom/adguard/flm/protobuf/PullMetadataResult;", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41751 extends Lambda implements Function1<RustResponse, PullMetadataResult> {
        public static final C41751 INSTANCE = new C41751();

        public C41751() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final PullMetadataResult invoke(RustResponse result) {
            PullMetadataResponse pullMetadataResponse;
            Intrinsics.m19859f(result, "result");
            PullMetadataResponse pullMetadataResponse2 = (PullMetadataResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(PullMetadataResponse.ADAPTER, result);
            if (pullMetadataResponse2 == null || (pullMetadataResponse = (PullMetadataResponse) MessageCompanionExtensions.getOrProcessError(pullMetadataResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.pullMetadata.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((PullMetadataResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return pullMetadataResponse.getResult();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$saveCustomFilterRules$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke", "(Lcom/adguard/flm/driver/RustResponse;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41761 extends Lambda implements Function1<RustResponse, Boolean> {
        public static final C41761 INSTANCE = new C41761();

        public C41761() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final Boolean invoke(RustResponse result) {
            Intrinsics.m19859f(result, "result");
            EmptyResponse emptyResponse = (EmptyResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(EmptyResponse.ADAPTER, result);
            return Boolean.valueOf((emptyResponse != null ? (EmptyResponse) MessageCompanionExtensions.getOrProcessError(emptyResponse, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.saveCustomFilterRules.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((EmptyResponse) obj).getError();
                }
            }) : null) != null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$saveDisabledRules$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke", "(Lcom/adguard/flm/driver/RustResponse;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41771 extends Lambda implements Function1<RustResponse, Boolean> {
        public static final C41771 INSTANCE = new C41771();

        public C41771() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final Boolean invoke(RustResponse result) {
            Intrinsics.m19859f(result, "result");
            EmptyResponse emptyResponse = (EmptyResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(EmptyResponse.ADAPTER, result);
            return Boolean.valueOf((emptyResponse != null ? (EmptyResponse) MessageCompanionExtensions.getOrProcessError(emptyResponse, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.saveDisabledRules.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((EmptyResponse) obj).getError();
                }
            }) : null) != null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$saveRulesToFileBlob$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke", "(Lcom/adguard/flm/driver/RustResponse;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41781 extends Lambda implements Function1<RustResponse, Boolean> {
        public static final C41781 INSTANCE = new C41781();

        public C41781() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final Boolean invoke(RustResponse result) {
            Intrinsics.m19859f(result, "result");
            EmptyResponse emptyResponse = (EmptyResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(EmptyResponse.ADAPTER, result);
            return Boolean.valueOf((emptyResponse != null ? (EmptyResponse) MessageCompanionExtensions.getOrProcessError(emptyResponse, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.saveRulesToFileBlob.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((EmptyResponse) obj).getError();
                }
            }) : null) != null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$setProxyMode$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke", "(Lcom/adguard/flm/driver/RustResponse;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41791 extends Lambda implements Function1<RustResponse, Boolean> {
        public static final C41791 INSTANCE = new C41791();

        public C41791() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final Boolean invoke(RustResponse result) {
            Intrinsics.m19859f(result, "result");
            EmptyResponse emptyResponse = (EmptyResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(EmptyResponse.ADAPTER, result);
            return Boolean.valueOf((emptyResponse != null ? (EmptyResponse) MessageCompanionExtensions.getOrProcessError(emptyResponse, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.setProxyMode.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((EmptyResponse) obj).getError();
                }
            }) : null) != null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$signAllData$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke", "(Lcom/adguard/flm/driver/RustResponse;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41801 extends Lambda implements Function1<RustResponse, Boolean> {
        public static final C41801 INSTANCE = new C41801();

        public C41801() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final Boolean invoke(RustResponse result) {
            Intrinsics.m19859f(result, "result");
            EmptyResponse emptyResponse = (EmptyResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(EmptyResponse.ADAPTER, result);
            return Boolean.valueOf((emptyResponse != null ? (EmptyResponse) MessageCompanionExtensions.getOrProcessError(emptyResponse, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.signAllData.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((EmptyResponse) obj).getError();
                }
            }) : null) != null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$signAllDataWithNewKey$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke", "(Lcom/adguard/flm/driver/RustResponse;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41811 extends Lambda implements Function1<RustResponse, Boolean> {
        public static final C41811 INSTANCE = new C41811();

        public C41811() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final Boolean invoke(RustResponse result) {
            Intrinsics.m19859f(result, "result");
            EmptyResponse emptyResponse = (EmptyResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(EmptyResponse.ADAPTER, result);
            return Boolean.valueOf((emptyResponse != null ? (EmptyResponse) MessageCompanionExtensions.getOrProcessError(emptyResponse, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.signAllDataWithNewKey.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((EmptyResponse) obj).getError();
                }
            }) : null) != null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$updateCustomFilterMetadata$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke", "(Lcom/adguard/flm/driver/RustResponse;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41821 extends Lambda implements Function1<RustResponse, Boolean> {
        public static final C41821 INSTANCE = new C41821();

        public C41821() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final Boolean invoke(RustResponse result) {
            UpdateCustomFilterMetadataResponse updateCustomFilterMetadataResponse;
            Intrinsics.m19859f(result, "result");
            UpdateCustomFilterMetadataResponse updateCustomFilterMetadataResponse2 = (UpdateCustomFilterMetadataResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(UpdateCustomFilterMetadataResponse.ADAPTER, result);
            if (updateCustomFilterMetadataResponse2 == null || (updateCustomFilterMetadataResponse = (UpdateCustomFilterMetadataResponse) MessageCompanionExtensions.getOrProcessError(updateCustomFilterMetadataResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.updateCustomFilterMetadata.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((UpdateCustomFilterMetadataResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return Boolean.valueOf(updateCustomFilterMetadataResponse.getSuccess());
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$updateFilters$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Lcom/adguard/flm/protobuf/UpdateResult;", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41831 extends Lambda implements Function1<RustResponse, UpdateResult> {
        public static final C41831 INSTANCE = new C41831();

        public C41831() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final UpdateResult invoke(RustResponse result) {
            UpdateFiltersResponse updateFiltersResponse;
            Intrinsics.m19859f(result, "result");
            UpdateFiltersResponse updateFiltersResponse2 = (UpdateFiltersResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(UpdateFiltersResponse.ADAPTER, result);
            if (updateFiltersResponse2 == null || (updateFiltersResponse = (UpdateFiltersResponse) MessageCompanionExtensions.getOrProcessError(updateFiltersResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.updateFilters.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((UpdateFiltersResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return updateFiltersResponse.getResult();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$updateFiltersByIds$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Lcom/adguard/flm/protobuf/UpdateResult;", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41841 extends Lambda implements Function1<RustResponse, UpdateResult> {
        public static final C41841 INSTANCE = new C41841();

        public C41841() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final UpdateResult invoke(RustResponse result) {
            UpdateFiltersByIdsResponse updateFiltersByIdsResponse;
            Intrinsics.m19859f(result, "result");
            UpdateFiltersByIdsResponse updateFiltersByIdsResponse2 = (UpdateFiltersByIdsResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(UpdateFiltersByIdsResponse.ADAPTER, result);
            if (updateFiltersByIdsResponse2 == null || (updateFiltersByIdsResponse = (UpdateFiltersByIdsResponse) MessageCompanionExtensions.getOrProcessError(updateFiltersByIdsResponse2, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.updateFiltersByIds.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((UpdateFiltersByIdsResponse) obj).getError();
                }
            })) == null) {
                return null;
            }
            return updateFiltersByIdsResponse.getResult();
        }
    }

    /* JADX INFO: renamed from: com.adguard.flm.FlmAdapterImpl$verifyIntegrity$1 */
    /* JADX INFO: compiled from: FlmAdapterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "", "result", "Lcom/adguard/flm/driver/RustResponse;", "invoke", "(Lcom/adguard/flm/driver/RustResponse;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C41851 extends Lambda implements Function1<RustResponse, Boolean> {
        public static final C41851 INSTANCE = new C41851();

        public C41851() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final Boolean invoke(RustResponse result) {
            Intrinsics.m19859f(result, "result");
            EmptyResponse emptyResponse = (EmptyResponse) MessageCompanionExtensions_androidKt.decodeFromResponse(EmptyResponse.ADAPTER, result);
            return Boolean.valueOf((emptyResponse != null ? (EmptyResponse) MessageCompanionExtensions.getOrProcessError(emptyResponse, new PropertyReference1Impl() { // from class: com.adguard.flm.FlmAdapterImpl.verifyIntegrity.1.1
                @Override // p522kotlin.jvm.internal.PropertyReference1Impl, p079I6.KProperty6
                public Object get(Object obj) {
                    return ((EmptyResponse) obj).getError();
                }
            }) : null) != null);
        }
    }

    public FlmAdapterImpl(FilterListManagerDriver driver) {
        Intrinsics.m19859f(driver, "driver");
        this.driver = driver;
    }

    private final <T> T call(FFIMethod method, Message2<?, ?> request, Function1<? super RustResponse, ? extends T> processResponse) {
        RustResponse rustResponseCall;
        try {
            rustResponseCall = this.driver.call(method, request.encode());
            try {
                if (rustResponseCall.getResponseType() != RustResponseType.RustBuffer) {
                    FlmLogger.error$flm_release$default(FlmLogger.INSTANCE, "Can't process native response for the '" + method + "' method, response type is " + rustResponseCall.getResponseType(), null, 2, null);
                    rustResponseCall.close();
                    return null;
                }
                if (!rustResponseCall.getFfiError()) {
                    T tInvoke = processResponse.invoke(rustResponseCall);
                    rustResponseCall.close();
                    return tInvoke;
                }
                AGOuterError aGOuterError = (AGOuterError) MessageCompanionExtensions_androidKt.decodeFromResponse(AGOuterError.ADAPTER, rustResponseCall);
                String message = aGOuterError != null ? aGOuterError.getMessage() : null;
                FlmLogger.error$flm_release$default(FlmLogger.INSTANCE, "Can't process native response for the '" + method + "' method, error message: " + message, null, 2, null);
                rustResponseCall.close();
                return null;
            } catch (Throwable th) {
                th = th;
                try {
                    FlmLogger.INSTANCE.error$flm_release("The error occurred while calling native method ' " + method + "'", th);
                    return null;
                } finally {
                    if (rustResponseCall != null) {
                        rustResponseCall.close();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            rustResponseCall = null;
        }
    }

    @Override // com.adguard.flm.FlmAdapter
    public Boolean changeLocale(String suggestedLocale) {
        Intrinsics.m19859f(suggestedLocale, "suggestedLocale");
        return (Boolean) call(FFIMethod.ChangeLocale, new ChangeLocaleRequest(suggestedLocale, null, 2, null), C41531.INSTANCE);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.driver.close();
    }

    @Override // com.adguard.flm.FlmAdapter
    public Long deleteCustomFilterLists(List<Integer> ids) {
        Intrinsics.m19859f(ids, "ids");
        return (Long) call(FFIMethod.DeleteCustomFilterLists, new DeleteCustomFilterListsRequest(ids, null, 2, null), C41541.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public Long enableFilterLists(List<Integer> ids, boolean isEnabled) {
        Intrinsics.m19859f(ids, "ids");
        return (Long) call(FFIMethod.EnableFilterLists, new EnableFilterListsRequest(ids, isEnabled, null, 4, null), C41551.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public FilterListMetadata fetchFilterListMetadata(String url) {
        Intrinsics.m19859f(url, "url");
        return (FilterListMetadata) call(FFIMethod.FetchFilterListMetadata, new FetchFilterListMetadataRequest(url, null, 2, null), C41561.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public FilterListMetadataWithBody fetchFilterListMetadataWithBody(String url) {
        Intrinsics.m19859f(url, "url");
        return (FilterListMetadataWithBody) call(FFIMethod.FetchFilterListMetadataWithBody, new FetchFilterListMetadataWithBodyRequest(url, null, 2, null), C41571.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public UpdateResult forceUpdateFiltersByIds(List<Integer> ids, int looseTimeout) {
        Intrinsics.m19859f(ids, "ids");
        return (UpdateResult) call(FFIMethod.ForceUpdateFiltersByIds, new ForceUpdateFiltersByIdsRequest(ids, looseTimeout, null, 4, null), C41581.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public List<ActiveRulesInfo> getActiveRules() {
        return (List) call(FFIMethod.GetActiveRules, new EmptyRequest(null, 1, null), C41591.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public List<ActiveRulesInfoRaw> getActiveRulesRaw(List<Integer> ids) {
        Intrinsics.m19859f(ids, "ids");
        return (List) call(FFIMethod.GetActiveRulesRaw, new GetActiveRulesRawRequest(ids, null, 2, null), C41601.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public List<FilterGroup> getAllGroups() {
        return (List) call(FFIMethod.GetAllGroups, new EmptyRequest(null, 1, null), C41611.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public List<FilterTag> getAllTags() {
        return (List) call(FFIMethod.GetAllTags, new EmptyRequest(null, 1, null), C41621.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public String getDatabasePath() {
        return (String) call(FFIMethod.GetDatabasePath, new EmptyRequest(null, 1, null), C41631.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public Integer getDatabaseVersion() {
        return (Integer) call(FFIMethod.GetDatabaseVersion, new EmptyRequest(null, 1, null), C41641.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public List<DisabledRulesRaw> getDisabledRules(List<Integer> ids) {
        Intrinsics.m19859f(ids, "ids");
        return (List) call(FFIMethod.GetDisabledRules, new GetDisabledRulesRequest(ids, null, 2, null), C41651.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public List<FilterListRulesRaw> getFilterRulesAsStrings(List<Integer> ids) {
        Intrinsics.m19859f(ids, "ids");
        return (List) call(FFIMethod.GetFilterRulesAsStrings, new GetFilterRulesAsStringsRequest(ids, null, 2, null), C41661.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public FullFilterList getFullFilterListById(int id) {
        return (FullFilterList) call(FFIMethod.GetFullFilterListById, new GetFullFilterListByIdRequest(id, null, 2, null), C41671.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public List<RulesCountByFilter> getRulesCount(List<Integer> ids) {
        Intrinsics.m19859f(ids, "ids");
        return (List) call(FFIMethod.GetRulesCount, new GetRulesCountRequest(ids, null, 2, null), C41681.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public StoredFilterMetadata getStoredFilterMetadataById(int id) {
        return (StoredFilterMetadata) call(FFIMethod.GetStoredFilterMetadataById, new GetStoredFilterMetadataByIdRequest(id, null, 2, null), C41691.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public List<StoredFilterMetadata> getStoredFiltersMetadata() {
        return (List) call(FFIMethod.GetStoredFiltersMetadata, new EmptyRequest(null, 1, null), C41701.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public FullFilterList installCustomFilterFromString(String downloadUrl, long lastDownloadTime, boolean isEnabled, boolean isTrusted, String filterBody, String customTitle, String customDescription) {
        Intrinsics.m19859f(downloadUrl, "downloadUrl");
        Intrinsics.m19859f(filterBody, "filterBody");
        return (FullFilterList) call(FFIMethod.InstallCustomFilterFromString, new InstallCustomFilterFromStringRequest(downloadUrl, lastDownloadTime, isEnabled, isTrusted, filterBody, customTitle, customDescription, null, 128, null), C41711.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public FullFilterList installCustomFilterList(String downloadUrl, boolean isTrusted, String title, String description) {
        Intrinsics.m19859f(downloadUrl, "downloadUrl");
        return (FullFilterList) call(FFIMethod.InstallCustomFilterList, new InstallCustomFilterListRequest(downloadUrl, isTrusted, title, description, null, 16, null), C41721.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public Long installFilterLists(List<Integer> ids, boolean isInstalled) {
        Intrinsics.m19859f(ids, "ids");
        return (Long) call(FFIMethod.InstallFilterLists, new InstallFilterListsRequest(ids, isInstalled, null, 4, null), C41731.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public boolean liftUpDatabase() {
        return call(FFIMethod.LiftUpDatabase, new EmptyRequest(null, 1, null), C41741.INSTANCE) != null;
    }

    @Override // com.adguard.flm.FlmAdapter
    public PullMetadataResult pullMetadata() {
        return (PullMetadataResult) call(FFIMethod.PullMetadata, new EmptyRequest(null, 1, null), C41751.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public boolean saveCustomFilterRules(FilterListRules rules) {
        Intrinsics.m19859f(rules, "rules");
        return call(FFIMethod.SaveCustomFilterRules, new SaveCustomFilterRulesRequest(rules, null, 2, null), C41761.INSTANCE) != null;
    }

    @Override // com.adguard.flm.FlmAdapter
    public boolean saveDisabledRules(int id, List<String> disabledRules) {
        Intrinsics.m19859f(disabledRules, "disabledRules");
        return call(FFIMethod.SaveDisabledRules, new SaveDisabledRulesRequest(id, disabledRules, null, 4, null), C41771.INSTANCE) != null;
    }

    @Override // com.adguard.flm.FlmAdapter
    public boolean saveRulesToFileBlob(int id, String filePath) {
        Intrinsics.m19859f(filePath, "filePath");
        return call(FFIMethod.SaveRulesToFileBlob, new SaveRulesToFileBlobRequest(id, filePath, null, 4, null), C41781.INSTANCE) != null;
    }

    @Override // com.adguard.flm.FlmAdapter
    public boolean setProxyMode(RawRequestProxyMode mode, String customAddr) {
        Intrinsics.m19859f(mode, "mode");
        if (customAddr == null) {
            customAddr = "";
        }
        return call(FFIMethod.SetProxyMode, new SetProxyModeRequest(mode, customAddr, null, 4, null), C41791.INSTANCE) != null;
    }

    @Override // com.adguard.flm.FlmAdapter
    public boolean signAllData() {
        return call(FFIMethod.SignAllData, new EmptyRequest(null, 1, null), C41801.INSTANCE) != null;
    }

    @Override // com.adguard.flm.FlmAdapter
    public boolean signAllDataWithNewKey(String integrityKey) {
        Intrinsics.m19859f(integrityKey, "integrityKey");
        return call(FFIMethod.SignAllDataWithNewKey, new SignAllDataWithNewKeyRequest(integrityKey, null, 2, null), C41811.INSTANCE) != null;
    }

    @Override // com.adguard.flm.FlmAdapter
    public Boolean updateCustomFilterMetadata(int id, String title, boolean isTrusted) {
        Intrinsics.m19859f(title, "title");
        return (Boolean) call(FFIMethod.UpdateCustomFilterMetadata, new UpdateCustomFilterMetadataRequest(id, title, isTrusted, null, 8, null), C41821.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public UpdateResult updateFilters(boolean ignoreFiltersExpiration, int looseTimeout, boolean ignoreFiltersStatus) {
        return (UpdateResult) call(FFIMethod.UpdateFilters, new UpdateFiltersRequest(ignoreFiltersExpiration, looseTimeout, ignoreFiltersStatus, null, 8, null), C41831.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public UpdateResult updateFiltersByIds(List<Integer> ids, boolean ignoreFiltersExpiration, int looseTimeout, boolean ignoreFiltersStatus) {
        Intrinsics.m19859f(ids, "ids");
        return (UpdateResult) call(FFIMethod.UpdateFiltersByIds, new UpdateFiltersByIdsRequest(ids, ignoreFiltersExpiration, looseTimeout, ignoreFiltersStatus, null, 16, null), C41841.INSTANCE);
    }

    @Override // com.adguard.flm.FlmAdapter
    public boolean verifyIntegrity() {
        return call(FFIMethod.VerifyIntegrity, new EmptyRequest(null, 1, null), C41851.INSTANCE) != null;
    }
}
