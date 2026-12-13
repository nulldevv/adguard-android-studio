.class public final Lcom/adguard/flm/FlmAdapterImpl;
.super Ljava/lang/Object;
.source "FlmAdapterImpl.kt"

# interfaces
.implements Lcom/adguard/flm/FlmAdapter;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005JC\u0010\u000e\u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010\u00062\u0006\u0010\u0008\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00028\u00000\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0016H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u0019J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u0019\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010\"\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008#\u0010$J\u0011\u0010&\u001a\u0004\u0018\u00010%H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\'\u0010+\u001a\u0004\u0018\u00010*2\u000c\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010)\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008+\u0010,J\'\u0010.\u001a\u0004\u0018\u00010*2\u000c\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010-\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008.\u0010,J\u0019\u00101\u001a\u0004\u0018\u0001002\u0006\u0010/\u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u00081\u00102J\u0017\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u0016H\u0016\u00a2\u0006\u0004\u00084\u0010\u0019J\u0019\u00105\u001a\u0004\u0018\u0001032\u0006\u0010/\u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u00085\u00106J5\u0010;\u001a\u0004\u0018\u0001002\u0006\u00107\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u00132\u0008\u00109\u001a\u0004\u0018\u00010\u001c2\u0008\u0010:\u001a\u0004\u0018\u00010\u001cH\u0016\u00a2\u0006\u0004\u0008;\u0010<J)\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010=\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u001f2\u0006\u0010?\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008A\u0010BJ\'\u0010C\u001a\u0004\u0018\u00010@2\u000c\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010>\u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008C\u0010DJ7\u0010E\u001a\u0004\u0018\u00010@2\u000c\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010=\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u001f2\u0006\u0010?\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008E\u0010FJ\u0019\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010G\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008I\u0010JJ\u0019\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010G\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008L\u0010MJ\u001f\u0010N\u001a\u0004\u0018\u00010*2\u000c\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u0016H\u0016\u00a2\u0006\u0004\u0008N\u0010OJ\u0017\u0010R\u001a\u00020\u00132\u0006\u0010Q\u001a\u00020PH\u0016\u00a2\u0006\u0004\u0008R\u0010SJ%\u0010U\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u001f2\u000c\u0010T\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u0016H\u0016\u00a2\u0006\u0004\u0008U\u0010VJ)\u0010W\u001a\u0004\u0018\u00010\u00132\u0006\u0010/\u001a\u00020\u001f2\u0006\u00109\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008W\u0010XJM\u0010]\u001a\u0004\u0018\u0001002\u0006\u00107\u001a\u00020\u001c2\u0006\u0010Y\u001a\u00020*2\u0006\u0010-\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u00132\u0006\u0010Z\u001a\u00020\u001c2\u0008\u0010[\u001a\u0004\u0018\u00010\u001c2\u0008\u0010\\\u001a\u0004\u0018\u00010\u001cH\u0016\u00a2\u0006\u0004\u0008]\u0010^J\u0017\u0010`\u001a\n\u0012\u0004\u0012\u00020_\u0018\u00010\u0016H\u0016\u00a2\u0006\u0004\u0008`\u0010\u0019J%\u0010b\u001a\n\u0012\u0004\u0012\u00020a\u0018\u00010\u00162\u000c\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u0016H\u0016\u00a2\u0006\u0004\u0008b\u0010cJ%\u0010e\u001a\n\u0012\u0004\u0012\u00020d\u0018\u00010\u00162\u000c\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u0016H\u0016\u00a2\u0006\u0004\u0008e\u0010cJ\u001f\u0010g\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u001f2\u0006\u0010f\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008g\u0010hJ%\u0010j\u001a\n\u0012\u0004\u0012\u00020i\u0018\u00010\u00162\u000c\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u0016H\u0016\u00a2\u0006\u0004\u0008j\u0010cJ!\u0010n\u001a\u00020\u00132\u0006\u0010l\u001a\u00020k2\u0008\u0010m\u001a\u0004\u0018\u00010\u001cH\u0016\u00a2\u0006\u0004\u0008n\u0010oJ%\u0010q\u001a\n\u0012\u0004\u0012\u00020p\u0018\u00010\u00162\u000c\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u0016H\u0016\u00a2\u0006\u0004\u0008q\u0010cJ\u000f\u0010r\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008r\u0010\u0015J\u000f\u0010s\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008s\u0010\u0015J\u0017\u0010u\u001a\u00020\u00132\u0006\u0010t\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008u\u0010vR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010w\u00a8\u0006x"
    }
    d2 = {
        "Lcom/adguard/flm/FlmAdapterImpl;",
        "Lcom/adguard/flm/FlmAdapter;",
        "Lcom/adguard/flm/driver/FilterListManagerDriver;",
        "driver",
        "<init>",
        "(Lcom/adguard/flm/driver/FilterListManagerDriver;)V",
        "T",
        "Lcom/adguard/flm/support/FFIMethod;",
        "method",
        "Lcom/squareup/wire/m;",
        "request",
        "Lkotlin/Function1;",
        "Lcom/adguard/flm/driver/RustResponse;",
        "processResponse",
        "call",
        "(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;",
        "Lm6/E;",
        "close",
        "()V",
        "",
        "liftUpDatabase",
        "()Z",
        "",
        "Lcom/adguard/flm/protobuf/FilterTag;",
        "getAllTags",
        "()Ljava/util/List;",
        "Lcom/adguard/flm/protobuf/FilterGroup;",
        "getAllGroups",
        "",
        "getDatabasePath",
        "()Ljava/lang/String;",
        "",
        "getDatabaseVersion",
        "()Ljava/lang/Integer;",
        "suggestedLocale",
        "changeLocale",
        "(Ljava/lang/String;)Ljava/lang/Boolean;",
        "Lcom/adguard/flm/protobuf/PullMetadataResult;",
        "pullMetadata",
        "()Lcom/adguard/flm/protobuf/PullMetadataResult;",
        "ids",
        "isInstalled",
        "",
        "installFilterLists",
        "(Ljava/util/List;Z)Ljava/lang/Long;",
        "isEnabled",
        "enableFilterLists",
        "id",
        "Lcom/adguard/flm/protobuf/FullFilterList;",
        "getFullFilterListById",
        "(I)Lcom/adguard/flm/protobuf/FullFilterList;",
        "Lcom/adguard/flm/protobuf/StoredFilterMetadata;",
        "getStoredFiltersMetadata",
        "getStoredFilterMetadataById",
        "(I)Lcom/adguard/flm/protobuf/StoredFilterMetadata;",
        "downloadUrl",
        "isTrusted",
        "title",
        "description",
        "installCustomFilterList",
        "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;",
        "ignoreFiltersExpiration",
        "looseTimeout",
        "ignoreFiltersStatus",
        "Lcom/adguard/flm/protobuf/UpdateResult;",
        "updateFilters",
        "(ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;",
        "forceUpdateFiltersByIds",
        "(Ljava/util/List;I)Lcom/adguard/flm/protobuf/UpdateResult;",
        "updateFiltersByIds",
        "(Ljava/util/List;ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;",
        "url",
        "Lcom/adguard/flm/protobuf/FilterListMetadata;",
        "fetchFilterListMetadata",
        "(Ljava/lang/String;)Lcom/adguard/flm/protobuf/FilterListMetadata;",
        "Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;",
        "fetchFilterListMetadataWithBody",
        "(Ljava/lang/String;)Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;",
        "deleteCustomFilterLists",
        "(Ljava/util/List;)Ljava/lang/Long;",
        "Lcom/adguard/flm/protobuf/FilterListRules;",
        "rules",
        "saveCustomFilterRules",
        "(Lcom/adguard/flm/protobuf/FilterListRules;)Z",
        "disabledRules",
        "saveDisabledRules",
        "(ILjava/util/List;)Z",
        "updateCustomFilterMetadata",
        "(ILjava/lang/String;Z)Ljava/lang/Boolean;",
        "lastDownloadTime",
        "filterBody",
        "customTitle",
        "customDescription",
        "installCustomFilterFromString",
        "(Ljava/lang/String;JZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;",
        "Lcom/adguard/flm/protobuf/ActiveRulesInfo;",
        "getActiveRules",
        "Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;",
        "getActiveRulesRaw",
        "(Ljava/util/List;)Ljava/util/List;",
        "Lcom/adguard/flm/protobuf/FilterListRulesRaw;",
        "getFilterRulesAsStrings",
        "filePath",
        "saveRulesToFileBlob",
        "(ILjava/lang/String;)Z",
        "Lcom/adguard/flm/protobuf/DisabledRulesRaw;",
        "getDisabledRules",
        "Lcom/adguard/flm/protobuf/RawRequestProxyMode;",
        "mode",
        "customAddr",
        "setProxyMode",
        "(Lcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;)Z",
        "Lcom/adguard/flm/protobuf/RulesCountByFilter;",
        "getRulesCount",
        "verifyIntegrity",
        "signAllData",
        "integrityKey",
        "signAllDataWithNewKey",
        "(Ljava/lang/String;)Z",
        "Lcom/adguard/flm/driver/FilterListManagerDriver;",
        "flm_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field private final driver:Lcom/adguard/flm/driver/FilterListManagerDriver;


# direct methods
.method public constructor <init>(Lcom/adguard/flm/driver/FilterListManagerDriver;)V
    .locals 1

    .line 1
    const-string v0, "driver"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/adguard/flm/FlmAdapterImpl;->driver:Lcom/adguard/flm/driver/FilterListManagerDriver;

    .line 10
    .line 11
    return-void
.end method

.method private final call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/adguard/flm/support/FFIMethod;",
            "Lcom/squareup/wire/m<",
            "**>;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/adguard/flm/driver/RustResponse;",
            "+TT;>;)TT;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/adguard/flm/FlmAdapterImpl;->driver:Lcom/adguard/flm/driver/FilterListManagerDriver;

    .line 3
    .line 4
    invoke-virtual {p2}, Lcom/squareup/wire/m;->encode()[B

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {v1, p1, p2}, Lcom/adguard/flm/driver/FilterListManagerDriver;->call(Lcom/adguard/flm/support/FFIMethod;[B)Lcom/adguard/flm/driver/RustResponse;

    .line 9
    .line 10
    .line 11
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 12
    :try_start_1
    invoke-virtual {p2}, Lcom/adguard/flm/driver/RustResponse;->getResponseType()Lcom/adguard/flm/support/RustResponseType;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    sget-object v2, Lcom/adguard/flm/support/RustResponseType;->RustBuffer:Lcom/adguard/flm/support/RustResponseType;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    .line 18
    const/4 v3, 0x2

    .line 19
    const-string v4, "Can\'t process native response for the \'"

    .line 20
    .line 21
    if-eq v1, v2, :cond_0

    .line 22
    .line 23
    :try_start_2
    sget-object p3, Lcom/adguard/flm/logging/FlmLogger;->INSTANCE:Lcom/adguard/flm/logging/FlmLogger;

    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/adguard/flm/driver/RustResponse;->getResponseType()Lcom/adguard/flm/support/RustResponseType;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    new-instance v2, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v4, "\' method, response type is "

    .line 41
    .line 42
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-static {p3, v1, v0, v3, v0}, Lcom/adguard/flm/logging/FlmLogger;->error$flm_release$default(Lcom/adguard/flm/logging/FlmLogger;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2}, Lcom/adguard/flm/driver/RustResponse;->close()V

    .line 56
    .line 57
    .line 58
    return-object v0

    .line 59
    :catchall_0
    move-exception p3

    .line 60
    goto :goto_1

    .line 61
    :cond_0
    :try_start_3
    invoke-virtual {p2}, Lcom/adguard/flm/driver/RustResponse;->getFfiError()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_2

    .line 66
    .line 67
    sget-object p3, Lcom/adguard/flm/protobuf/AGOuterError;->ADAPTER:Lcom/squareup/wire/q;

    .line 68
    .line 69
    invoke-static {p3, p2}, Lcom/adguard/flm/extensions/MessageCompanionExtensions_androidKt;->decodeFromResponse(Lcom/squareup/wire/q;Lcom/adguard/flm/driver/RustResponse;)Lcom/squareup/wire/m;

    .line 70
    .line 71
    .line 72
    move-result-object p3

    .line 73
    check-cast p3, Lcom/adguard/flm/protobuf/AGOuterError;

    .line 74
    .line 75
    if-eqz p3, :cond_1

    .line 76
    .line 77
    invoke-virtual {p3}, Lcom/adguard/flm/protobuf/AGOuterError;->getMessage()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    goto :goto_0

    .line 82
    :cond_1
    move-object p3, v0

    .line 83
    :goto_0
    sget-object v1, Lcom/adguard/flm/logging/FlmLogger;->INSTANCE:Lcom/adguard/flm/logging/FlmLogger;

    .line 84
    .line 85
    new-instance v2, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string v4, "\' method, error message: "

    .line 97
    .line 98
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p3

    .line 108
    invoke-static {v1, p3, v0, v3, v0}, Lcom/adguard/flm/logging/FlmLogger;->error$flm_release$default(Lcom/adguard/flm/logging/FlmLogger;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 109
    .line 110
    .line 111
    invoke-virtual {p2}, Lcom/adguard/flm/driver/RustResponse;->close()V

    .line 112
    .line 113
    .line 114
    return-object v0

    .line 115
    :cond_2
    :try_start_4
    invoke-interface {p3, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 119
    invoke-virtual {p2}, Lcom/adguard/flm/driver/RustResponse;->close()V

    .line 120
    .line 121
    .line 122
    return-object p1

    .line 123
    :catchall_1
    move-exception p3

    .line 124
    move-object p2, v0

    .line 125
    :goto_1
    :try_start_5
    sget-object v1, Lcom/adguard/flm/logging/FlmLogger;->INSTANCE:Lcom/adguard/flm/logging/FlmLogger;

    .line 126
    .line 127
    new-instance v2, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    const-string v3, "The error occurred while calling native method \' "

    .line 133
    .line 134
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    const-string p1, "\'"

    .line 141
    .line 142
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {v1, p1, p3}, Lcom/adguard/flm/logging/FlmLogger;->error$flm_release(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 150
    .line 151
    .line 152
    if-eqz p2, :cond_3

    .line 153
    .line 154
    invoke-virtual {p2}, Lcom/adguard/flm/driver/RustResponse;->close()V

    .line 155
    .line 156
    .line 157
    :cond_3
    return-object v0

    .line 158
    :catchall_2
    move-exception p1

    .line 159
    if-eqz p2, :cond_4

    .line 160
    .line 161
    invoke-virtual {p2}, Lcom/adguard/flm/driver/RustResponse;->close()V

    .line 162
    .line 163
    .line 164
    :cond_4
    throw p1
.end method


# virtual methods
.method public changeLocale(Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 3

    .line 1
    const-string/jumbo v0, "suggestedLocale"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/adguard/flm/protobuf/ChangeLocaleRequest;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x2

    .line 11
    invoke-direct {v0, p1, v1, v2, v1}, Lcom/adguard/flm/protobuf/ChangeLocaleRequest;-><init>(Ljava/lang/String;Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 12
    .line 13
    .line 14
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->ChangeLocale:Lcom/adguard/flm/support/FFIMethod;

    .line 15
    .line 16
    sget-object v1, Lcom/adguard/flm/FlmAdapterImpl$changeLocale$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$changeLocale$1;

    .line 17
    .line 18
    invoke-direct {p0, p1, v0, v1}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Ljava/lang/Boolean;

    .line 23
    .line 24
    return-object p1
.end method

.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/FlmAdapterImpl;->driver:Lcom/adguard/flm/driver/FilterListManagerDriver;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/adguard/flm/driver/FilterListManagerDriver;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public deleteCustomFilterLists(Ljava/util/List;)Ljava/lang/Long;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/lang/Long;"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsRequest;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-direct {v0, p1, v1, v2, v1}, Lcom/adguard/flm/protobuf/DeleteCustomFilterListsRequest;-><init>(Ljava/util/List;Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 11
    .line 12
    .line 13
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->DeleteCustomFilterLists:Lcom/adguard/flm/support/FFIMethod;

    .line 14
    .line 15
    sget-object v1, Lcom/adguard/flm/FlmAdapterImpl$deleteCustomFilterLists$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$deleteCustomFilterLists$1;

    .line 16
    .line 17
    invoke-direct {p0, p1, v0, v1}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Ljava/lang/Long;

    .line 22
    .line 23
    return-object p1
.end method

.method public enableFilterLists(Ljava/util/List;Z)Ljava/lang/Long;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;Z)",
            "Ljava/lang/Long;"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/flm/protobuf/EnableFilterListsRequest;

    .line 7
    .line 8
    const/4 v5, 0x4

    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    move-object v1, v0

    .line 12
    move-object v2, p1

    .line 13
    move v3, p2

    .line 14
    invoke-direct/range {v1 .. v6}, Lcom/adguard/flm/protobuf/EnableFilterListsRequest;-><init>(Ljava/util/List;ZLh8/e;ILkotlin/jvm/internal/h;)V

    .line 15
    .line 16
    .line 17
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->EnableFilterLists:Lcom/adguard/flm/support/FFIMethod;

    .line 18
    .line 19
    sget-object p2, Lcom/adguard/flm/FlmAdapterImpl$enableFilterLists$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$enableFilterLists$1;

    .line 20
    .line 21
    invoke-direct {p0, p1, v0, p2}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Ljava/lang/Long;

    .line 26
    .line 27
    return-object p1
.end method

.method public fetchFilterListMetadata(Ljava/lang/String;)Lcom/adguard/flm/protobuf/FilterListMetadata;
    .locals 3

    .line 1
    const-string/jumbo v0, "url"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/adguard/flm/protobuf/FetchFilterListMetadataRequest;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x2

    .line 11
    invoke-direct {v0, p1, v1, v2, v1}, Lcom/adguard/flm/protobuf/FetchFilterListMetadataRequest;-><init>(Ljava/lang/String;Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 12
    .line 13
    .line 14
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->FetchFilterListMetadata:Lcom/adguard/flm/support/FFIMethod;

    .line 15
    .line 16
    sget-object v1, Lcom/adguard/flm/FlmAdapterImpl$fetchFilterListMetadata$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$fetchFilterListMetadata$1;

    .line 17
    .line 18
    invoke-direct {p0, p1, v0, v1}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lcom/adguard/flm/protobuf/FilterListMetadata;

    .line 23
    .line 24
    return-object p1
.end method

.method public fetchFilterListMetadataWithBody(Ljava/lang/String;)Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;
    .locals 3

    .line 1
    const-string/jumbo v0, "url"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyRequest;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x2

    .line 11
    invoke-direct {v0, p1, v1, v2, v1}, Lcom/adguard/flm/protobuf/FetchFilterListMetadataWithBodyRequest;-><init>(Ljava/lang/String;Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 12
    .line 13
    .line 14
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->FetchFilterListMetadataWithBody:Lcom/adguard/flm/support/FFIMethod;

    .line 15
    .line 16
    sget-object v1, Lcom/adguard/flm/FlmAdapterImpl$fetchFilterListMetadataWithBody$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$fetchFilterListMetadataWithBody$1;

    .line 17
    .line 18
    invoke-direct {p0, p1, v0, v1}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;

    .line 23
    .line 24
    return-object p1
.end method

.method public forceUpdateFiltersByIds(Ljava/util/List;I)Lcom/adguard/flm/protobuf/UpdateResult;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;I)",
            "Lcom/adguard/flm/protobuf/UpdateResult;"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/flm/protobuf/ForceUpdateFiltersByIdsRequest;

    .line 7
    .line 8
    const/4 v5, 0x4

    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    move-object v1, v0

    .line 12
    move-object v2, p1

    .line 13
    move v3, p2

    .line 14
    invoke-direct/range {v1 .. v6}, Lcom/adguard/flm/protobuf/ForceUpdateFiltersByIdsRequest;-><init>(Ljava/util/List;ILh8/e;ILkotlin/jvm/internal/h;)V

    .line 15
    .line 16
    .line 17
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->ForceUpdateFiltersByIds:Lcom/adguard/flm/support/FFIMethod;

    .line 18
    .line 19
    sget-object p2, Lcom/adguard/flm/FlmAdapterImpl$forceUpdateFiltersByIds$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$forceUpdateFiltersByIds$1;

    .line 20
    .line 21
    invoke-direct {p0, p1, v0, p2}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lcom/adguard/flm/protobuf/UpdateResult;

    .line 26
    .line 27
    return-object p1
.end method

.method public getActiveRules()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/ActiveRulesInfo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/flm/protobuf/EmptyRequest;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, v2, v1}, Lcom/adguard/flm/protobuf/EmptyRequest;-><init>(Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lcom/adguard/flm/support/FFIMethod;->GetActiveRules:Lcom/adguard/flm/support/FFIMethod;

    .line 9
    .line 10
    sget-object v2, Lcom/adguard/flm/FlmAdapterImpl$getActiveRules$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$getActiveRules$1;

    .line 11
    .line 12
    invoke-direct {p0, v1, v0, v2}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/List;

    .line 17
    .line 18
    return-object v0
.end method

.method public getActiveRulesRaw(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/flm/protobuf/GetActiveRulesRawRequest;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-direct {v0, p1, v1, v2, v1}, Lcom/adguard/flm/protobuf/GetActiveRulesRawRequest;-><init>(Ljava/util/List;Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 11
    .line 12
    .line 13
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->GetActiveRulesRaw:Lcom/adguard/flm/support/FFIMethod;

    .line 14
    .line 15
    sget-object v1, Lcom/adguard/flm/FlmAdapterImpl$getActiveRulesRaw$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$getActiveRulesRaw$1;

    .line 16
    .line 17
    invoke-direct {p0, p1, v0, v1}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Ljava/util/List;

    .line 22
    .line 23
    return-object p1
.end method

.method public getAllGroups()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/FilterGroup;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/flm/protobuf/EmptyRequest;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, v2, v1}, Lcom/adguard/flm/protobuf/EmptyRequest;-><init>(Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lcom/adguard/flm/support/FFIMethod;->GetAllGroups:Lcom/adguard/flm/support/FFIMethod;

    .line 9
    .line 10
    sget-object v2, Lcom/adguard/flm/FlmAdapterImpl$getAllGroups$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$getAllGroups$1;

    .line 11
    .line 12
    invoke-direct {p0, v1, v0, v2}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/List;

    .line 17
    .line 18
    return-object v0
.end method

.method public getAllTags()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/FilterTag;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/flm/protobuf/EmptyRequest;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, v2, v1}, Lcom/adguard/flm/protobuf/EmptyRequest;-><init>(Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lcom/adguard/flm/support/FFIMethod;->GetAllTags:Lcom/adguard/flm/support/FFIMethod;

    .line 9
    .line 10
    sget-object v2, Lcom/adguard/flm/FlmAdapterImpl$getAllTags$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$getAllTags$1;

    .line 11
    .line 12
    invoke-direct {p0, v1, v0, v2}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/List;

    .line 17
    .line 18
    return-object v0
.end method

.method public getDatabasePath()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/flm/protobuf/EmptyRequest;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, v2, v1}, Lcom/adguard/flm/protobuf/EmptyRequest;-><init>(Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lcom/adguard/flm/support/FFIMethod;->GetDatabasePath:Lcom/adguard/flm/support/FFIMethod;

    .line 9
    .line 10
    sget-object v2, Lcom/adguard/flm/FlmAdapterImpl$getDatabasePath$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$getDatabasePath$1;

    .line 11
    .line 12
    invoke-direct {p0, v1, v0, v2}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/String;

    .line 17
    .line 18
    return-object v0
.end method

.method public getDatabaseVersion()Ljava/lang/Integer;
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/flm/protobuf/EmptyRequest;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, v2, v1}, Lcom/adguard/flm/protobuf/EmptyRequest;-><init>(Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lcom/adguard/flm/support/FFIMethod;->GetDatabaseVersion:Lcom/adguard/flm/support/FFIMethod;

    .line 9
    .line 10
    sget-object v2, Lcom/adguard/flm/FlmAdapterImpl$getDatabaseVersion$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$getDatabaseVersion$1;

    .line 11
    .line 12
    invoke-direct {p0, v1, v0, v2}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/Integer;

    .line 17
    .line 18
    return-object v0
.end method

.method public getDisabledRules(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/DisabledRulesRaw;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/flm/protobuf/GetDisabledRulesRequest;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-direct {v0, p1, v1, v2, v1}, Lcom/adguard/flm/protobuf/GetDisabledRulesRequest;-><init>(Ljava/util/List;Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 11
    .line 12
    .line 13
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->GetDisabledRules:Lcom/adguard/flm/support/FFIMethod;

    .line 14
    .line 15
    sget-object v1, Lcom/adguard/flm/FlmAdapterImpl$getDisabledRules$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$getDisabledRules$1;

    .line 16
    .line 17
    invoke-direct {p0, p1, v0, v1}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Ljava/util/List;

    .line 22
    .line 23
    return-object p1
.end method

.method public getFilterRulesAsStrings(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/FilterListRulesRaw;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/flm/protobuf/GetFilterRulesAsStringsRequest;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-direct {v0, p1, v1, v2, v1}, Lcom/adguard/flm/protobuf/GetFilterRulesAsStringsRequest;-><init>(Ljava/util/List;Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 11
    .line 12
    .line 13
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->GetFilterRulesAsStrings:Lcom/adguard/flm/support/FFIMethod;

    .line 14
    .line 15
    sget-object v1, Lcom/adguard/flm/FlmAdapterImpl$getFilterRulesAsStrings$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$getFilterRulesAsStrings$1;

    .line 16
    .line 17
    invoke-direct {p0, p1, v0, v1}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Ljava/util/List;

    .line 22
    .line 23
    return-object p1
.end method

.method public getFullFilterListById(I)Lcom/adguard/flm/protobuf/FullFilterList;
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/flm/protobuf/GetFullFilterListByIdRequest;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-direct {v0, p1, v1, v2, v1}, Lcom/adguard/flm/protobuf/GetFullFilterListByIdRequest;-><init>(ILh8/e;ILkotlin/jvm/internal/h;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->GetFullFilterListById:Lcom/adguard/flm/support/FFIMethod;

    .line 9
    .line 10
    sget-object v1, Lcom/adguard/flm/FlmAdapterImpl$getFullFilterListById$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$getFullFilterListById$1;

    .line 11
    .line 12
    invoke-direct {p0, p1, v0, v1}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lcom/adguard/flm/protobuf/FullFilterList;

    .line 17
    .line 18
    return-object p1
.end method

.method public getRulesCount(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/RulesCountByFilter;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/flm/protobuf/GetRulesCountRequest;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-direct {v0, p1, v1, v2, v1}, Lcom/adguard/flm/protobuf/GetRulesCountRequest;-><init>(Ljava/util/List;Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 11
    .line 12
    .line 13
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->GetRulesCount:Lcom/adguard/flm/support/FFIMethod;

    .line 14
    .line 15
    sget-object v1, Lcom/adguard/flm/FlmAdapterImpl$getRulesCount$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$getRulesCount$1;

    .line 16
    .line 17
    invoke-direct {p0, p1, v0, v1}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Ljava/util/List;

    .line 22
    .line 23
    return-object p1
.end method

.method public getStoredFilterMetadataById(I)Lcom/adguard/flm/protobuf/StoredFilterMetadata;
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/flm/protobuf/GetStoredFilterMetadataByIdRequest;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-direct {v0, p1, v1, v2, v1}, Lcom/adguard/flm/protobuf/GetStoredFilterMetadataByIdRequest;-><init>(ILh8/e;ILkotlin/jvm/internal/h;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->GetStoredFilterMetadataById:Lcom/adguard/flm/support/FFIMethod;

    .line 9
    .line 10
    sget-object v1, Lcom/adguard/flm/FlmAdapterImpl$getStoredFilterMetadataById$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$getStoredFilterMetadataById$1;

    .line 11
    .line 12
    invoke-direct {p0, p1, v0, v1}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lcom/adguard/flm/protobuf/StoredFilterMetadata;

    .line 17
    .line 18
    return-object p1
.end method

.method public getStoredFiltersMetadata()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/StoredFilterMetadata;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/flm/protobuf/EmptyRequest;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, v2, v1}, Lcom/adguard/flm/protobuf/EmptyRequest;-><init>(Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lcom/adguard/flm/support/FFIMethod;->GetStoredFiltersMetadata:Lcom/adguard/flm/support/FFIMethod;

    .line 9
    .line 10
    sget-object v2, Lcom/adguard/flm/FlmAdapterImpl$getStoredFiltersMetadata$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$getStoredFiltersMetadata$1;

    .line 11
    .line 12
    invoke-direct {p0, v1, v0, v2}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/List;

    .line 17
    .line 18
    return-object v0
.end method

.method public installCustomFilterFromString(Ljava/lang/String;JZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;
    .locals 13

    .line 1
    const-string v0, "downloadUrl"

    .line 2
    .line 3
    move-object v2, p1

    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "filterBody"

    .line 8
    .line 9
    move-object/from16 v7, p6

    .line 10
    .line 11
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Lcom/adguard/flm/protobuf/InstallCustomFilterFromStringRequest;

    .line 15
    .line 16
    const/16 v11, 0x80

    .line 17
    .line 18
    const/4 v12, 0x0

    .line 19
    const/4 v10, 0x0

    .line 20
    move-object v1, v0

    .line 21
    move-wide v3, p2

    .line 22
    move/from16 v5, p4

    .line 23
    .line 24
    move/from16 v6, p5

    .line 25
    .line 26
    move-object/from16 v8, p7

    .line 27
    .line 28
    move-object/from16 v9, p8

    .line 29
    .line 30
    invoke-direct/range {v1 .. v12}, Lcom/adguard/flm/protobuf/InstallCustomFilterFromStringRequest;-><init>(Ljava/lang/String;JZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 31
    .line 32
    .line 33
    sget-object v1, Lcom/adguard/flm/support/FFIMethod;->InstallCustomFilterFromString:Lcom/adguard/flm/support/FFIMethod;

    .line 34
    .line 35
    sget-object v2, Lcom/adguard/flm/FlmAdapterImpl$installCustomFilterFromString$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$installCustomFilterFromString$1;

    .line 36
    .line 37
    move-object v3, p0

    .line 38
    invoke-direct {p0, v1, v0, v2}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lcom/adguard/flm/protobuf/FullFilterList;

    .line 43
    .line 44
    return-object v0
.end method

.method public installCustomFilterList(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;
    .locals 9

    .line 1
    const-string v0, "downloadUrl"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;

    .line 7
    .line 8
    const/16 v7, 0x10

    .line 9
    .line 10
    const/4 v8, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    move-object v1, v0

    .line 13
    move-object v2, p1

    .line 14
    move v3, p2

    .line 15
    move-object v4, p3

    .line 16
    move-object v5, p4

    .line 17
    invoke-direct/range {v1 .. v8}, Lcom/adguard/flm/protobuf/InstallCustomFilterListRequest;-><init>(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 18
    .line 19
    .line 20
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->InstallCustomFilterList:Lcom/adguard/flm/support/FFIMethod;

    .line 21
    .line 22
    sget-object p2, Lcom/adguard/flm/FlmAdapterImpl$installCustomFilterList$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$installCustomFilterList$1;

    .line 23
    .line 24
    invoke-direct {p0, p1, v0, p2}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/adguard/flm/protobuf/FullFilterList;

    .line 29
    .line 30
    return-object p1
.end method

.method public installFilterLists(Ljava/util/List;Z)Ljava/lang/Long;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;Z)",
            "Ljava/lang/Long;"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/flm/protobuf/InstallFilterListsRequest;

    .line 7
    .line 8
    const/4 v5, 0x4

    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    move-object v1, v0

    .line 12
    move-object v2, p1

    .line 13
    move v3, p2

    .line 14
    invoke-direct/range {v1 .. v6}, Lcom/adguard/flm/protobuf/InstallFilterListsRequest;-><init>(Ljava/util/List;ZLh8/e;ILkotlin/jvm/internal/h;)V

    .line 15
    .line 16
    .line 17
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->InstallFilterLists:Lcom/adguard/flm/support/FFIMethod;

    .line 18
    .line 19
    sget-object p2, Lcom/adguard/flm/FlmAdapterImpl$installFilterLists$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$installFilterLists$1;

    .line 20
    .line 21
    invoke-direct {p0, p1, v0, p2}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Ljava/lang/Long;

    .line 26
    .line 27
    return-object p1
.end method

.method public liftUpDatabase()Z
    .locals 4

    .line 1
    new-instance v0, Lcom/adguard/flm/protobuf/EmptyRequest;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, v2, v1}, Lcom/adguard/flm/protobuf/EmptyRequest;-><init>(Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lcom/adguard/flm/support/FFIMethod;->LiftUpDatabase:Lcom/adguard/flm/support/FFIMethod;

    .line 9
    .line 10
    sget-object v3, Lcom/adguard/flm/FlmAdapterImpl$liftUpDatabase$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$liftUpDatabase$1;

    .line 11
    .line 12
    invoke-direct {p0, v1, v0, v3}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v2, 0x0

    .line 20
    :goto_0
    return v2
.end method

.method public pullMetadata()Lcom/adguard/flm/protobuf/PullMetadataResult;
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/flm/protobuf/EmptyRequest;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, v2, v1}, Lcom/adguard/flm/protobuf/EmptyRequest;-><init>(Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lcom/adguard/flm/support/FFIMethod;->PullMetadata:Lcom/adguard/flm/support/FFIMethod;

    .line 9
    .line 10
    sget-object v2, Lcom/adguard/flm/FlmAdapterImpl$pullMetadata$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$pullMetadata$1;

    .line 11
    .line 12
    invoke-direct {p0, v1, v0, v2}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/adguard/flm/protobuf/PullMetadataResult;

    .line 17
    .line 18
    return-object v0
.end method

.method public saveCustomFilterRules(Lcom/adguard/flm/protobuf/FilterListRules;)Z
    .locals 3

    .line 1
    const-string v0, "rules"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/flm/protobuf/SaveCustomFilterRulesRequest;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-direct {v0, p1, v1, v2, v1}, Lcom/adguard/flm/protobuf/SaveCustomFilterRulesRequest;-><init>(Lcom/adguard/flm/protobuf/FilterListRules;Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 11
    .line 12
    .line 13
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->SaveCustomFilterRules:Lcom/adguard/flm/support/FFIMethod;

    .line 14
    .line 15
    sget-object v1, Lcom/adguard/flm/FlmAdapterImpl$saveCustomFilterRules$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$saveCustomFilterRules$1;

    .line 16
    .line 17
    invoke-direct {p0, p1, v0, v1}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    :goto_0
    return p1
.end method

.method public saveDisabledRules(ILjava/util/List;)Z
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "disabledRules"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/flm/protobuf/SaveDisabledRulesRequest;

    .line 7
    .line 8
    const/4 v5, 0x4

    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    move-object v1, v0

    .line 12
    move v2, p1

    .line 13
    move-object v3, p2

    .line 14
    invoke-direct/range {v1 .. v6}, Lcom/adguard/flm/protobuf/SaveDisabledRulesRequest;-><init>(ILjava/util/List;Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 15
    .line 16
    .line 17
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->SaveDisabledRules:Lcom/adguard/flm/support/FFIMethod;

    .line 18
    .line 19
    sget-object p2, Lcom/adguard/flm/FlmAdapterImpl$saveDisabledRules$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$saveDisabledRules$1;

    .line 20
    .line 21
    invoke-direct {p0, p1, v0, p2}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p1, 0x0

    .line 30
    :goto_0
    return p1
.end method

.method public saveRulesToFileBlob(ILjava/lang/String;)Z
    .locals 7

    .line 1
    const-string v0, "filePath"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/flm/protobuf/SaveRulesToFileBlobRequest;

    .line 7
    .line 8
    const/4 v5, 0x4

    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    move-object v1, v0

    .line 12
    move v2, p1

    .line 13
    move-object v3, p2

    .line 14
    invoke-direct/range {v1 .. v6}, Lcom/adguard/flm/protobuf/SaveRulesToFileBlobRequest;-><init>(ILjava/lang/String;Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 15
    .line 16
    .line 17
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->SaveRulesToFileBlob:Lcom/adguard/flm/support/FFIMethod;

    .line 18
    .line 19
    sget-object p2, Lcom/adguard/flm/FlmAdapterImpl$saveRulesToFileBlob$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$saveRulesToFileBlob$1;

    .line 20
    .line 21
    invoke-direct {p0, p1, v0, p2}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p1, 0x0

    .line 30
    :goto_0
    return p1
.end method

.method public setProxyMode(Lcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;)Z
    .locals 7

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/flm/protobuf/SetProxyModeRequest;

    .line 7
    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    const-string p2, ""

    .line 11
    .line 12
    :cond_0
    move-object v3, p2

    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    move-object v1, v0

    .line 17
    move-object v2, p1

    .line 18
    invoke-direct/range {v1 .. v6}, Lcom/adguard/flm/protobuf/SetProxyModeRequest;-><init>(Lcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 19
    .line 20
    .line 21
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->SetProxyMode:Lcom/adguard/flm/support/FFIMethod;

    .line 22
    .line 23
    sget-object p2, Lcom/adguard/flm/FlmAdapterImpl$setProxyMode$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$setProxyMode$1;

    .line 24
    .line 25
    invoke-direct {p0, p1, v0, p2}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 p1, 0x0

    .line 34
    :goto_0
    return p1
.end method

.method public signAllData()Z
    .locals 4

    .line 1
    new-instance v0, Lcom/adguard/flm/protobuf/EmptyRequest;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, v2, v1}, Lcom/adguard/flm/protobuf/EmptyRequest;-><init>(Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lcom/adguard/flm/support/FFIMethod;->SignAllData:Lcom/adguard/flm/support/FFIMethod;

    .line 9
    .line 10
    sget-object v3, Lcom/adguard/flm/FlmAdapterImpl$signAllData$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$signAllData$1;

    .line 11
    .line 12
    invoke-direct {p0, v1, v0, v3}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v2, 0x0

    .line 20
    :goto_0
    return v2
.end method

.method public signAllDataWithNewKey(Ljava/lang/String;)Z
    .locals 3

    .line 1
    const-string v0, "integrityKey"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/flm/protobuf/SignAllDataWithNewKeyRequest;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-direct {v0, p1, v1, v2, v1}, Lcom/adguard/flm/protobuf/SignAllDataWithNewKeyRequest;-><init>(Ljava/lang/String;Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 11
    .line 12
    .line 13
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->SignAllDataWithNewKey:Lcom/adguard/flm/support/FFIMethod;

    .line 14
    .line 15
    sget-object v1, Lcom/adguard/flm/FlmAdapterImpl$signAllDataWithNewKey$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$signAllDataWithNewKey$1;

    .line 16
    .line 17
    invoke-direct {p0, p1, v0, v1}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    :goto_0
    return p1
.end method

.method public updateCustomFilterMetadata(ILjava/lang/String;Z)Ljava/lang/Boolean;
    .locals 8

    .line 1
    const-string/jumbo v0, "title"

    .line 2
    .line 3
    .line 4
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/adguard/flm/protobuf/UpdateCustomFilterMetadataRequest;

    .line 8
    .line 9
    const/16 v6, 0x8

    .line 10
    .line 11
    const/4 v7, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    move-object v1, v0

    .line 14
    move v2, p1

    .line 15
    move-object v3, p2

    .line 16
    move v4, p3

    .line 17
    invoke-direct/range {v1 .. v7}, Lcom/adguard/flm/protobuf/UpdateCustomFilterMetadataRequest;-><init>(ILjava/lang/String;ZLh8/e;ILkotlin/jvm/internal/h;)V

    .line 18
    .line 19
    .line 20
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->UpdateCustomFilterMetadata:Lcom/adguard/flm/support/FFIMethod;

    .line 21
    .line 22
    sget-object p2, Lcom/adguard/flm/FlmAdapterImpl$updateCustomFilterMetadata$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$updateCustomFilterMetadata$1;

    .line 23
    .line 24
    invoke-direct {p0, p1, v0, p2}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Ljava/lang/Boolean;

    .line 29
    .line 30
    return-object p1
.end method

.method public updateFilters(ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;
    .locals 8

    .line 1
    new-instance v7, Lcom/adguard/flm/protobuf/UpdateFiltersRequest;

    .line 2
    .line 3
    const/16 v5, 0x8

    .line 4
    .line 5
    const/4 v6, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    move-object v0, v7

    .line 8
    move v1, p1

    .line 9
    move v2, p2

    .line 10
    move v3, p3

    .line 11
    invoke-direct/range {v0 .. v6}, Lcom/adguard/flm/protobuf/UpdateFiltersRequest;-><init>(ZIZLh8/e;ILkotlin/jvm/internal/h;)V

    .line 12
    .line 13
    .line 14
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->UpdateFilters:Lcom/adguard/flm/support/FFIMethod;

    .line 15
    .line 16
    sget-object p2, Lcom/adguard/flm/FlmAdapterImpl$updateFilters$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$updateFilters$1;

    .line 17
    .line 18
    invoke-direct {p0, p1, v7, p2}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lcom/adguard/flm/protobuf/UpdateResult;

    .line 23
    .line 24
    return-object p1
.end method

.method public updateFiltersByIds(Ljava/util/List;ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;ZIZ)",
            "Lcom/adguard/flm/protobuf/UpdateResult;"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;

    .line 7
    .line 8
    const/16 v7, 0x10

    .line 9
    .line 10
    const/4 v8, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    move-object v1, v0

    .line 13
    move-object v2, p1

    .line 14
    move v3, p2

    .line 15
    move v4, p3

    .line 16
    move v5, p4

    .line 17
    invoke-direct/range {v1 .. v8}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;-><init>(Ljava/util/List;ZIZLh8/e;ILkotlin/jvm/internal/h;)V

    .line 18
    .line 19
    .line 20
    sget-object p1, Lcom/adguard/flm/support/FFIMethod;->UpdateFiltersByIds:Lcom/adguard/flm/support/FFIMethod;

    .line 21
    .line 22
    sget-object p2, Lcom/adguard/flm/FlmAdapterImpl$updateFiltersByIds$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$updateFiltersByIds$1;

    .line 23
    .line 24
    invoke-direct {p0, p1, v0, p2}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/adguard/flm/protobuf/UpdateResult;

    .line 29
    .line 30
    return-object p1
.end method

.method public verifyIntegrity()Z
    .locals 4

    .line 1
    new-instance v0, Lcom/adguard/flm/protobuf/EmptyRequest;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, v2, v1}, Lcom/adguard/flm/protobuf/EmptyRequest;-><init>(Lh8/e;ILkotlin/jvm/internal/h;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lcom/adguard/flm/support/FFIMethod;->VerifyIntegrity:Lcom/adguard/flm/support/FFIMethod;

    .line 9
    .line 10
    sget-object v3, Lcom/adguard/flm/FlmAdapterImpl$verifyIntegrity$1;->INSTANCE:Lcom/adguard/flm/FlmAdapterImpl$verifyIntegrity$1;

    .line 11
    .line 12
    invoke-direct {p0, v1, v0, v3}, Lcom/adguard/flm/FlmAdapterImpl;->call(Lcom/adguard/flm/support/FFIMethod;Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v2, 0x0

    .line 20
    :goto_0
    return v2
.end method
