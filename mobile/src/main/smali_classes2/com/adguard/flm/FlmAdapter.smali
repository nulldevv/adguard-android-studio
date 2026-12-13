.class public interface abstract Lcom/adguard/flm/FlmAdapter;
.super Ljava/lang/Object;
.source "FlmAdapter.kt"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/flm/FlmAdapter$DefaultImpls;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008f\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a2\u0006\u0002\u0010\u0006J\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u00082\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH&\u00a2\u0006\u0002\u0010\u000cJ%\u0010\r\u001a\u0004\u0018\u00010\u00082\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\u0003H&\u00a2\u0006\u0002\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0005H&J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0012\u001a\u00020\u0005H&J\"\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u000bH&J\u0010\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\nH&J\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\n2\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH&J\u0010\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\nH&J\u0010\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\nH&J\n\u0010 \u001a\u0004\u0018\u00010\u0005H&J\u000f\u0010!\u001a\u0004\u0018\u00010\u000bH&\u00a2\u0006\u0002\u0010\"J\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\n2\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH&J\u001e\u0010%\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\n2\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH&J\u0012\u0010\'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020\u000bH&J\u001e\u0010*\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\n2\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH&J\u0012\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010)\u001a\u00020\u000bH&J\u0010\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010\nH&JJ\u0010/\u001a\u0004\u0018\u00010(2\u0006\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u00052\n\u0008\u0002\u00104\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u00105\u001a\u0004\u0018\u00010\u0005H&J2\u00106\u001a\u0004\u0018\u00010(2\u0006\u00100\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u00032\n\u0008\u0002\u00107\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u00108\u001a\u0004\u0018\u00010\u0005H&J%\u00109\u001a\u0004\u0018\u00010\u00082\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010:\u001a\u00020\u0003H&\u00a2\u0006\u0002\u0010\u000fJ\u0008\u0010;\u001a\u00020\u0003H&J\n\u0010<\u001a\u0004\u0018\u00010=H&J\u0010\u0010>\u001a\u00020\u00032\u0006\u0010?\u001a\u00020@H&J\u001e\u0010A\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u000b2\u000c\u0010B\u001a\u0008\u0012\u0004\u0012\u00020\u00050\nH&J\u0018\u0010C\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u0005H&J\u001c\u0010E\u001a\u00020\u00032\u0006\u0010F\u001a\u00020G2\n\u0008\u0002\u0010H\u001a\u0004\u0018\u00010\u0005H&J\u0008\u0010I\u001a\u00020\u0003H&J\u0010\u0010J\u001a\u00020\u00032\u0006\u0010K\u001a\u00020\u0005H&J\'\u0010L\u001a\u0004\u0018\u00010\u00032\u0006\u0010)\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0003H&\u00a2\u0006\u0002\u0010MJ(\u0010N\u001a\u0004\u0018\u00010\u00162\u0008\u0008\u0002\u0010O\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u000b2\u0008\u0008\u0002\u0010P\u001a\u00020\u0003H&J6\u0010Q\u001a\u0004\u0018\u00010\u00162\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u0008\u0008\u0002\u0010O\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u000b2\u0008\u0008\u0002\u0010P\u001a\u00020\u0003H&J\u0008\u0010R\u001a\u00020\u0003H&\u00a8\u0006S"
    }
    d2 = {
        "Lcom/adguard/flm/FlmAdapter;",
        "Ljava/lang/AutoCloseable;",
        "changeLocale",
        "",
        "suggestedLocale",
        "",
        "(Ljava/lang/String;)Ljava/lang/Boolean;",
        "deleteCustomFilterLists",
        "",
        "ids",
        "",
        "",
        "(Ljava/util/List;)Ljava/lang/Long;",
        "enableFilterLists",
        "isEnabled",
        "(Ljava/util/List;Z)Ljava/lang/Long;",
        "fetchFilterListMetadata",
        "Lcom/adguard/flm/protobuf/FilterListMetadata;",
        "url",
        "fetchFilterListMetadataWithBody",
        "Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;",
        "forceUpdateFiltersByIds",
        "Lcom/adguard/flm/protobuf/UpdateResult;",
        "looseTimeout",
        "getActiveRules",
        "Lcom/adguard/flm/protobuf/ActiveRulesInfo;",
        "getActiveRulesRaw",
        "Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;",
        "getAllGroups",
        "Lcom/adguard/flm/protobuf/FilterGroup;",
        "getAllTags",
        "Lcom/adguard/flm/protobuf/FilterTag;",
        "getDatabasePath",
        "getDatabaseVersion",
        "()Ljava/lang/Integer;",
        "getDisabledRules",
        "Lcom/adguard/flm/protobuf/DisabledRulesRaw;",
        "getFilterRulesAsStrings",
        "Lcom/adguard/flm/protobuf/FilterListRulesRaw;",
        "getFullFilterListById",
        "Lcom/adguard/flm/protobuf/FullFilterList;",
        "id",
        "getRulesCount",
        "Lcom/adguard/flm/protobuf/RulesCountByFilter;",
        "getStoredFilterMetadataById",
        "Lcom/adguard/flm/protobuf/StoredFilterMetadata;",
        "getStoredFiltersMetadata",
        "installCustomFilterFromString",
        "downloadUrl",
        "lastDownloadTime",
        "isTrusted",
        "filterBody",
        "customTitle",
        "customDescription",
        "installCustomFilterList",
        "title",
        "description",
        "installFilterLists",
        "isInstalled",
        "liftUpDatabase",
        "pullMetadata",
        "Lcom/adguard/flm/protobuf/PullMetadataResult;",
        "saveCustomFilterRules",
        "rules",
        "Lcom/adguard/flm/protobuf/FilterListRules;",
        "saveDisabledRules",
        "disabledRules",
        "saveRulesToFileBlob",
        "filePath",
        "setProxyMode",
        "mode",
        "Lcom/adguard/flm/protobuf/RawRequestProxyMode;",
        "customAddr",
        "signAllData",
        "signAllDataWithNewKey",
        "integrityKey",
        "updateCustomFilterMetadata",
        "(ILjava/lang/String;Z)Ljava/lang/Boolean;",
        "updateFilters",
        "ignoreFiltersExpiration",
        "ignoreFiltersStatus",
        "updateFiltersByIds",
        "verifyIntegrity",
        "flm_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public abstract changeLocale(Ljava/lang/String;)Ljava/lang/Boolean;
.end method

.method public abstract deleteCustomFilterLists(Ljava/util/List;)Ljava/lang/Long;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/lang/Long;"
        }
    .end annotation
.end method

.method public abstract enableFilterLists(Ljava/util/List;Z)Ljava/lang/Long;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;Z)",
            "Ljava/lang/Long;"
        }
    .end annotation
.end method

.method public abstract fetchFilterListMetadata(Ljava/lang/String;)Lcom/adguard/flm/protobuf/FilterListMetadata;
.end method

.method public abstract fetchFilterListMetadataWithBody(Ljava/lang/String;)Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;
.end method

.method public abstract forceUpdateFiltersByIds(Ljava/util/List;I)Lcom/adguard/flm/protobuf/UpdateResult;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;I)",
            "Lcom/adguard/flm/protobuf/UpdateResult;"
        }
    .end annotation
.end method

.method public abstract getActiveRules()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/ActiveRulesInfo;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getActiveRulesRaw(Ljava/util/List;)Ljava/util/List;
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
.end method

.method public abstract getAllGroups()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/FilterGroup;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getAllTags()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/FilterTag;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getDatabasePath()Ljava/lang/String;
.end method

.method public abstract getDatabaseVersion()Ljava/lang/Integer;
.end method

.method public abstract getDisabledRules(Ljava/util/List;)Ljava/util/List;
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
.end method

.method public abstract getFilterRulesAsStrings(Ljava/util/List;)Ljava/util/List;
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
.end method

.method public abstract getFullFilterListById(I)Lcom/adguard/flm/protobuf/FullFilterList;
.end method

.method public abstract getRulesCount(Ljava/util/List;)Ljava/util/List;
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
.end method

.method public abstract getStoredFilterMetadataById(I)Lcom/adguard/flm/protobuf/StoredFilterMetadata;
.end method

.method public abstract getStoredFiltersMetadata()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/StoredFilterMetadata;",
            ">;"
        }
    .end annotation
.end method

.method public abstract installCustomFilterFromString(Ljava/lang/String;JZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;
.end method

.method public abstract installCustomFilterList(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;
.end method

.method public abstract installFilterLists(Ljava/util/List;Z)Ljava/lang/Long;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;Z)",
            "Ljava/lang/Long;"
        }
    .end annotation
.end method

.method public abstract liftUpDatabase()Z
.end method

.method public abstract pullMetadata()Lcom/adguard/flm/protobuf/PullMetadataResult;
.end method

.method public abstract saveCustomFilterRules(Lcom/adguard/flm/protobuf/FilterListRules;)Z
.end method

.method public abstract saveDisabledRules(ILjava/util/List;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation
.end method

.method public abstract saveRulesToFileBlob(ILjava/lang/String;)Z
.end method

.method public abstract setProxyMode(Lcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;)Z
.end method

.method public abstract signAllData()Z
.end method

.method public abstract signAllDataWithNewKey(Ljava/lang/String;)Z
.end method

.method public abstract updateCustomFilterMetadata(ILjava/lang/String;Z)Ljava/lang/Boolean;
.end method

.method public abstract updateFilters(ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;
.end method

.method public abstract updateFiltersByIds(Ljava/util/List;ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;ZIZ)",
            "Lcom/adguard/flm/protobuf/UpdateResult;"
        }
    .end annotation
.end method

.method public abstract verifyIntegrity()Z
.end method
