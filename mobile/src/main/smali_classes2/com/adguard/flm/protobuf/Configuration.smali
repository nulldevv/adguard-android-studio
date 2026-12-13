.class public final Lcom/adguard/flm/protobuf/Configuration;
.super Lcom/squareup/wire/m;
.source "Configuration.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/flm/protobuf/Configuration$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0000\n\u0002\u0008)\u0018\u0000 I2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001IB\u00cd\u0001\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\r\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f\u0012\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u000f\u0012\n\u0008\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u0008\u0012\n\u0008\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000f\u0012\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u001b\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0002H\u0017\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001a\u0010#\u001a\u00020\u000f2\u0008\u0010\"\u001a\u0004\u0018\u00010!H\u0096\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u000f\u0010%\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010\'\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\'\u0010(J\u00d3\u0001\u0010)\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00052\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u00052\u0008\u0008\u0002\u0010\r\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u00112\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u000f2\n\u0008\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u00082\n\u0008\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u001b\u00a2\u0006\u0004\u0008)\u0010*R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010+\u001a\u0004\u0008,\u0010-R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010.\u001a\u0004\u0008/\u0010(R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010.\u001a\u0004\u00080\u0010(R\u001a\u0010\t\u001a\u00020\u00088\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u00101\u001a\u0004\u00082\u0010&R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000b\u00103\u001a\u0004\u00084\u00105R\u001a\u0010\u000c\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010.\u001a\u0004\u00086\u0010(R\u001a\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\r\u0010.\u001a\u0004\u00087\u0010(R\u001a\u0010\u000e\u001a\u00020\u00088\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000e\u00101\u001a\u0004\u00088\u0010&R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0010\u00109\u001a\u0004\u0008:\u0010;R\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010<\u001a\u0004\u0008=\u0010>R\u001a\u0010\u0013\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010.\u001a\u0004\u0008?\u0010(R\u001a\u0010\u0014\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010.\u001a\u0004\u0008@\u0010(R\u001a\u0010\u0015\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010.\u001a\u0004\u0008A\u0010(R\u001a\u0010\u0016\u001a\u00020\u000f8\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0016\u00109\u001a\u0004\u0008B\u0010;R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010.\u001a\u0004\u0008C\u0010(R\u001a\u0010\u0018\u001a\u00020\u00088\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0018\u00101\u001a\u0004\u0008D\u0010&R\u001a\u0010\u0019\u001a\u00020\u00088\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0019\u00101\u001a\u0004\u0008E\u0010&R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010F\u001a\u0004\u0008G\u0010H\u00a8\u0006J"
    }
    d2 = {
        "Lcom/adguard/flm/protobuf/Configuration;",
        "Lcom/squareup/wire/m;",
        "",
        "Lcom/adguard/flm/protobuf/FilterListType;",
        "filter_list_type",
        "",
        "working_directory",
        "locale",
        "",
        "default_filter_list_expires_period_sec",
        "Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;",
        "filters_compilation_policy",
        "metadata_url",
        "metadata_locales_url",
        "request_timeout_ms",
        "",
        "auto_lift_up_database",
        "Lcom/adguard/flm/protobuf/RawRequestProxyMode;",
        "request_proxy_mode",
        "request_custom_proxy_addr",
        "app_name",
        "version",
        "should_ignore_expires_for_local_urls",
        "integrity_key",
        "filter_update_concurrency",
        "filter_update_dispatch_delay_ms",
        "always_compare_filters_hashes_on_update",
        "LZ8/e;",
        "unknownFields",
        "<init>",
        "(Lcom/adguard/flm/protobuf/FilterListType;Ljava/lang/String;Ljava/lang/String;ILcom/adguard/flm/protobuf/FiltersCompilationPolicy;Ljava/lang/String;Ljava/lang/String;IZLcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/Boolean;LZ8/e;)V",
        "newBuilder",
        "()Ljava/lang/Void;",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "toString",
        "()Ljava/lang/String;",
        "copy",
        "(Lcom/adguard/flm/protobuf/FilterListType;Ljava/lang/String;Ljava/lang/String;ILcom/adguard/flm/protobuf/FiltersCompilationPolicy;Ljava/lang/String;Ljava/lang/String;IZLcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/Boolean;LZ8/e;)Lcom/adguard/flm/protobuf/Configuration;",
        "Lcom/adguard/flm/protobuf/FilterListType;",
        "getFilter_list_type",
        "()Lcom/adguard/flm/protobuf/FilterListType;",
        "Ljava/lang/String;",
        "getWorking_directory",
        "getLocale",
        "I",
        "getDefault_filter_list_expires_period_sec",
        "Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;",
        "getFilters_compilation_policy",
        "()Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;",
        "getMetadata_url",
        "getMetadata_locales_url",
        "getRequest_timeout_ms",
        "Z",
        "getAuto_lift_up_database",
        "()Z",
        "Lcom/adguard/flm/protobuf/RawRequestProxyMode;",
        "getRequest_proxy_mode",
        "()Lcom/adguard/flm/protobuf/RawRequestProxyMode;",
        "getRequest_custom_proxy_addr",
        "getApp_name",
        "getVersion",
        "getShould_ignore_expires_for_local_urls",
        "getIntegrity_key",
        "getFilter_update_concurrency",
        "getFilter_update_dispatch_delay_ms",
        "Ljava/lang/Boolean;",
        "getAlways_compare_filters_hashes_on_update",
        "()Ljava/lang/Boolean;",
        "Companion",
        "flm_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final ADAPTER:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Lcom/adguard/flm/protobuf/Configuration;",
            ">;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/adguard/flm/protobuf/Configuration$Companion;

.field private static final serialVersionUID:J


# instance fields
.field private final always_compare_filters_hashes_on_update:Ljava/lang/Boolean;
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#BOOL"
        jsonName = "alwaysCompareFiltersHashesOnUpdate"
        schemaIndex = 0x11
        tag = 0x12
    .end annotation
.end field

.field private final app_name:Ljava/lang/String;
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#STRING"
        jsonName = "appName"
        label = .enum Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;
        schemaIndex = 0xb
        tag = 0xc
    .end annotation
.end field

.field private final auto_lift_up_database:Z
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#BOOL"
        jsonName = "autoLiftUpDatabase"
        label = .enum Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;
        schemaIndex = 0x8
        tag = 0x9
    .end annotation
.end field

.field private final default_filter_list_expires_period_sec:I
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#INT32"
        jsonName = "defaultFilterListExpiresPeriodSec"
        label = .enum Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;
        schemaIndex = 0x3
        tag = 0x4
    .end annotation
.end field

.field private final filter_list_type:Lcom/adguard/flm/protobuf/FilterListType;
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.adguard.flm.protobuf.FilterListType#ADAPTER"
        jsonName = "filterListType"
        label = .enum Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;
        schemaIndex = 0x0
        tag = 0x1
    .end annotation
.end field

.field private final filter_update_concurrency:I
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#INT32"
        jsonName = "filterUpdateConcurrency"
        label = .enum Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;
        schemaIndex = 0xf
        tag = 0x10
    .end annotation
.end field

.field private final filter_update_dispatch_delay_ms:I
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#INT32"
        jsonName = "filterUpdateDispatchDelayMs"
        label = .enum Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;
        schemaIndex = 0x10
        tag = 0x11
    .end annotation
.end field

.field private final filters_compilation_policy:Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.adguard.flm.protobuf.FiltersCompilationPolicy#ADAPTER"
        jsonName = "filtersCompilationPolicy"
        schemaIndex = 0x4
        tag = 0x5
    .end annotation
.end field

.field private final integrity_key:Ljava/lang/String;
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#STRING"
        jsonName = "integrityKey"
        schemaIndex = 0xe
        tag = 0xf
    .end annotation
.end field

.field private final locale:Ljava/lang/String;
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#STRING"
        label = .enum Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;
        schemaIndex = 0x2
        tag = 0x3
    .end annotation
.end field

.field private final metadata_locales_url:Ljava/lang/String;
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#STRING"
        jsonName = "metadataLocalesUrl"
        label = .enum Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;
        schemaIndex = 0x6
        tag = 0x7
    .end annotation
.end field

.field private final metadata_url:Ljava/lang/String;
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#STRING"
        jsonName = "metadataUrl"
        label = .enum Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;
        schemaIndex = 0x5
        tag = 0x6
    .end annotation
.end field

.field private final request_custom_proxy_addr:Ljava/lang/String;
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#STRING"
        jsonName = "requestCustomProxyAddr"
        label = .enum Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;
        schemaIndex = 0xa
        tag = 0xb
    .end annotation
.end field

.field private final request_proxy_mode:Lcom/adguard/flm/protobuf/RawRequestProxyMode;
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.adguard.flm.protobuf.RawRequestProxyMode#ADAPTER"
        jsonName = "requestProxyMode"
        label = .enum Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;
        schemaIndex = 0x9
        tag = 0xa
    .end annotation
.end field

.field private final request_timeout_ms:I
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#INT32"
        jsonName = "requestTimeoutMs"
        label = .enum Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;
        schemaIndex = 0x7
        tag = 0x8
    .end annotation
.end field

.field private final should_ignore_expires_for_local_urls:Z
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#BOOL"
        jsonName = "shouldIgnoreExpiresForLocalUrls"
        label = .enum Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;
        schemaIndex = 0xd
        tag = 0xe
    .end annotation
.end field

.field private final version:Ljava/lang/String;
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#STRING"
        label = .enum Lcom/squareup/wire/A$a;->OMIT_IDENTITY:Lcom/squareup/wire/A$a;
        schemaIndex = 0xc
        tag = 0xd
    .end annotation
.end field

.field private final working_directory:Ljava/lang/String;
    .annotation runtime Lcom/squareup/wire/A;
        adapter = "com.squareup.wire.ProtoAdapter#STRING"
        jsonName = "workingDirectory"
        schemaIndex = 0x1
        tag = 0x2
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/adguard/flm/protobuf/Configuration$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/flm/protobuf/Configuration$Companion;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/flm/protobuf/Configuration;->Companion:Lcom/adguard/flm/protobuf/Configuration$Companion;

    .line 8
    .line 9
    sget-object v0, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    .line 10
    .line 11
    const-class v1, Lcom/adguard/flm/protobuf/Configuration;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Lcom/squareup/wire/y;->PROTO_3:Lcom/squareup/wire/y;

    .line 18
    .line 19
    new-instance v3, Lcom/adguard/flm/protobuf/Configuration$Companion$ADAPTER$1;

    .line 20
    .line 21
    invoke-direct {v3, v0, v1, v2}, Lcom/adguard/flm/protobuf/Configuration$Companion$ADAPTER$1;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 22
    .line 23
    .line 24
    sput-object v3, Lcom/adguard/flm/protobuf/Configuration;->ADAPTER:Lcom/squareup/wire/q;

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>()V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    const v20, 0x7ffff

    const/16 v21, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    invoke-direct/range {v0 .. v21}, Lcom/adguard/flm/protobuf/Configuration;-><init>(Lcom/adguard/flm/protobuf/FilterListType;Ljava/lang/String;Ljava/lang/String;ILcom/adguard/flm/protobuf/FiltersCompilationPolicy;Ljava/lang/String;Ljava/lang/String;IZLcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/Boolean;LZ8/e;ILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Lcom/adguard/flm/protobuf/FilterListType;Ljava/lang/String;Ljava/lang/String;ILcom/adguard/flm/protobuf/FiltersCompilationPolicy;Ljava/lang/String;Ljava/lang/String;IZLcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/Boolean;LZ8/e;)V
    .locals 11

    move-object v0, p0

    move-object v1, p1

    move-object v2, p3

    move-object/from16 v3, p6

    move-object/from16 v4, p7

    move-object/from16 v5, p10

    move-object/from16 v6, p11

    move-object/from16 v7, p12

    move-object/from16 v8, p13

    move-object/from16 v9, p19

    const-string v10, "filter_list_type"

    invoke-static {p1, v10}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "locale"

    invoke-static {p3, v10}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "metadata_url"

    invoke-static {v3, v10}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "metadata_locales_url"

    invoke-static {v4, v10}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "request_proxy_mode"

    invoke-static {v5, v10}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "request_custom_proxy_addr"

    invoke-static {v6, v10}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "app_name"

    invoke-static {v7, v10}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "version"

    invoke-static {v8, v10}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "unknownFields"

    invoke-static {v9, v10}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    sget-object v10, Lcom/adguard/flm/protobuf/Configuration;->ADAPTER:Lcom/squareup/wire/q;

    invoke-direct {p0, v10, v9}, Lcom/squareup/wire/m;-><init>(Lcom/squareup/wire/q;LZ8/e;)V

    .line 8
    iput-object v1, v0, Lcom/adguard/flm/protobuf/Configuration;->filter_list_type:Lcom/adguard/flm/protobuf/FilterListType;

    move-object v1, p2

    .line 9
    iput-object v1, v0, Lcom/adguard/flm/protobuf/Configuration;->working_directory:Ljava/lang/String;

    .line 10
    iput-object v2, v0, Lcom/adguard/flm/protobuf/Configuration;->locale:Ljava/lang/String;

    move v1, p4

    .line 11
    iput v1, v0, Lcom/adguard/flm/protobuf/Configuration;->default_filter_list_expires_period_sec:I

    move-object/from16 v1, p5

    .line 12
    iput-object v1, v0, Lcom/adguard/flm/protobuf/Configuration;->filters_compilation_policy:Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;

    .line 13
    iput-object v3, v0, Lcom/adguard/flm/protobuf/Configuration;->metadata_url:Ljava/lang/String;

    .line 14
    iput-object v4, v0, Lcom/adguard/flm/protobuf/Configuration;->metadata_locales_url:Ljava/lang/String;

    move/from16 v1, p8

    .line 15
    iput v1, v0, Lcom/adguard/flm/protobuf/Configuration;->request_timeout_ms:I

    move/from16 v1, p9

    .line 16
    iput-boolean v1, v0, Lcom/adguard/flm/protobuf/Configuration;->auto_lift_up_database:Z

    .line 17
    iput-object v5, v0, Lcom/adguard/flm/protobuf/Configuration;->request_proxy_mode:Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    .line 18
    iput-object v6, v0, Lcom/adguard/flm/protobuf/Configuration;->request_custom_proxy_addr:Ljava/lang/String;

    .line 19
    iput-object v7, v0, Lcom/adguard/flm/protobuf/Configuration;->app_name:Ljava/lang/String;

    .line 20
    iput-object v8, v0, Lcom/adguard/flm/protobuf/Configuration;->version:Ljava/lang/String;

    move/from16 v1, p14

    .line 21
    iput-boolean v1, v0, Lcom/adguard/flm/protobuf/Configuration;->should_ignore_expires_for_local_urls:Z

    move-object/from16 v1, p15

    .line 22
    iput-object v1, v0, Lcom/adguard/flm/protobuf/Configuration;->integrity_key:Ljava/lang/String;

    move/from16 v1, p16

    .line 23
    iput v1, v0, Lcom/adguard/flm/protobuf/Configuration;->filter_update_concurrency:I

    move/from16 v1, p17

    .line 24
    iput v1, v0, Lcom/adguard/flm/protobuf/Configuration;->filter_update_dispatch_delay_ms:I

    move-object/from16 v1, p18

    .line 25
    iput-object v1, v0, Lcom/adguard/flm/protobuf/Configuration;->always_compare_filters_hashes_on_update:Ljava/lang/Boolean;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adguard/flm/protobuf/FilterListType;Ljava/lang/String;Ljava/lang/String;ILcom/adguard/flm/protobuf/FiltersCompilationPolicy;Ljava/lang/String;Ljava/lang/String;IZLcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/Boolean;LZ8/e;ILkotlin/jvm/internal/h;)V
    .locals 20

    move/from16 v0, p20

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_0

    .line 2
    sget-object v1, Lcom/adguard/flm/protobuf/FilterListType;->STANDARD:Lcom/adguard/flm/protobuf/FilterListType;

    goto :goto_0

    :cond_0
    move-object/from16 v1, p1

    :goto_0
    and-int/lit8 v2, v0, 0x2

    if-eqz v2, :cond_1

    const/4 v2, 0x0

    goto :goto_1

    :cond_1
    move-object/from16 v2, p2

    :goto_1
    and-int/lit8 v4, v0, 0x4

    .line 3
    const-string v5, ""

    if-eqz v4, :cond_2

    move-object v4, v5

    goto :goto_2

    :cond_2
    move-object/from16 v4, p3

    :goto_2
    and-int/lit8 v6, v0, 0x8

    if-eqz v6, :cond_3

    const/4 v6, 0x0

    goto :goto_3

    :cond_3
    move/from16 v6, p4

    :goto_3
    and-int/lit8 v8, v0, 0x10

    if-eqz v8, :cond_4

    const/4 v8, 0x0

    goto :goto_4

    :cond_4
    move-object/from16 v8, p5

    :goto_4
    and-int/lit8 v9, v0, 0x20

    if-eqz v9, :cond_5

    move-object v9, v5

    goto :goto_5

    :cond_5
    move-object/from16 v9, p6

    :goto_5
    and-int/lit8 v10, v0, 0x40

    if-eqz v10, :cond_6

    move-object v10, v5

    goto :goto_6

    :cond_6
    move-object/from16 v10, p7

    :goto_6
    and-int/lit16 v11, v0, 0x80

    if-eqz v11, :cond_7

    const/4 v11, 0x0

    goto :goto_7

    :cond_7
    move/from16 v11, p8

    :goto_7
    and-int/lit16 v12, v0, 0x100

    if-eqz v12, :cond_8

    const/4 v12, 0x0

    goto :goto_8

    :cond_8
    move/from16 v12, p9

    :goto_8
    and-int/lit16 v13, v0, 0x200

    if-eqz v13, :cond_9

    .line 4
    sget-object v13, Lcom/adguard/flm/protobuf/RawRequestProxyMode;->USE_SYSTEM_PROXY:Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    goto :goto_9

    :cond_9
    move-object/from16 v13, p10

    :goto_9
    and-int/lit16 v14, v0, 0x400

    if-eqz v14, :cond_a

    move-object v14, v5

    goto :goto_a

    :cond_a
    move-object/from16 v14, p11

    :goto_a
    and-int/lit16 v15, v0, 0x800

    if-eqz v15, :cond_b

    move-object v15, v5

    goto :goto_b

    :cond_b
    move-object/from16 v15, p12

    :goto_b
    and-int/lit16 v3, v0, 0x1000

    if-eqz v3, :cond_c

    goto :goto_c

    :cond_c
    move-object/from16 v5, p13

    :goto_c
    and-int/lit16 v3, v0, 0x2000

    if-eqz v3, :cond_d

    const/4 v3, 0x0

    goto :goto_d

    :cond_d
    move/from16 v3, p14

    :goto_d
    and-int/lit16 v7, v0, 0x4000

    if-eqz v7, :cond_e

    const/4 v7, 0x0

    goto :goto_e

    :cond_e
    move-object/from16 v7, p15

    :goto_e
    const v16, 0x8000

    and-int v16, v0, v16

    if-eqz v16, :cond_f

    const/16 v16, 0x0

    goto :goto_f

    :cond_f
    move/from16 v16, p16

    :goto_f
    const/high16 v17, 0x10000

    and-int v17, v0, v17

    if-eqz v17, :cond_10

    const/16 v17, 0x0

    goto :goto_10

    :cond_10
    move/from16 v17, p17

    :goto_10
    const/high16 v18, 0x20000

    and-int v18, v0, v18

    if-eqz v18, :cond_11

    const/16 v18, 0x0

    goto :goto_11

    :cond_11
    move-object/from16 v18, p18

    :goto_11
    const/high16 v19, 0x40000

    and-int v0, v0, v19

    if-eqz v0, :cond_12

    .line 5
    sget-object v0, LZ8/e;->l:LZ8/e;

    goto :goto_12

    :cond_12
    move-object/from16 v0, p19

    :goto_12
    move-object/from16 p1, p0

    move-object/from16 p2, v1

    move-object/from16 p3, v2

    move-object/from16 p4, v4

    move/from16 p5, v6

    move-object/from16 p6, v8

    move-object/from16 p7, v9

    move-object/from16 p8, v10

    move/from16 p9, v11

    move/from16 p10, v12

    move-object/from16 p11, v13

    move-object/from16 p12, v14

    move-object/from16 p13, v15

    move-object/from16 p14, v5

    move/from16 p15, v3

    move-object/from16 p16, v7

    move/from16 p17, v16

    move/from16 p18, v17

    move-object/from16 p19, v18

    move-object/from16 p20, v0

    .line 6
    invoke-direct/range {p1 .. p20}, Lcom/adguard/flm/protobuf/Configuration;-><init>(Lcom/adguard/flm/protobuf/FilterListType;Ljava/lang/String;Ljava/lang/String;ILcom/adguard/flm/protobuf/FiltersCompilationPolicy;Ljava/lang/String;Ljava/lang/String;IZLcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/Boolean;LZ8/e;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/adguard/flm/protobuf/Configuration;Lcom/adguard/flm/protobuf/FilterListType;Ljava/lang/String;Ljava/lang/String;ILcom/adguard/flm/protobuf/FiltersCompilationPolicy;Ljava/lang/String;Ljava/lang/String;IZLcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/Boolean;LZ8/e;ILjava/lang/Object;)Lcom/adguard/flm/protobuf/Configuration;
    .locals 17

    move-object/from16 v0, p0

    move/from16 v1, p20

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    .line 1
    iget-object v2, v0, Lcom/adguard/flm/protobuf/Configuration;->filter_list_type:Lcom/adguard/flm/protobuf/FilterListType;

    goto :goto_0

    :cond_0
    move-object/from16 v2, p1

    :goto_0
    and-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_1

    .line 2
    iget-object v3, v0, Lcom/adguard/flm/protobuf/Configuration;->working_directory:Ljava/lang/String;

    goto :goto_1

    :cond_1
    move-object/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v1, 0x4

    if-eqz v4, :cond_2

    .line 3
    iget-object v4, v0, Lcom/adguard/flm/protobuf/Configuration;->locale:Ljava/lang/String;

    goto :goto_2

    :cond_2
    move-object/from16 v4, p3

    :goto_2
    and-int/lit8 v5, v1, 0x8

    if-eqz v5, :cond_3

    .line 4
    iget v5, v0, Lcom/adguard/flm/protobuf/Configuration;->default_filter_list_expires_period_sec:I

    goto :goto_3

    :cond_3
    move/from16 v5, p4

    :goto_3
    and-int/lit8 v6, v1, 0x10

    if-eqz v6, :cond_4

    .line 5
    iget-object v6, v0, Lcom/adguard/flm/protobuf/Configuration;->filters_compilation_policy:Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;

    goto :goto_4

    :cond_4
    move-object/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v1, 0x20

    if-eqz v7, :cond_5

    .line 6
    iget-object v7, v0, Lcom/adguard/flm/protobuf/Configuration;->metadata_url:Ljava/lang/String;

    goto :goto_5

    :cond_5
    move-object/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v1, 0x40

    if-eqz v8, :cond_6

    .line 7
    iget-object v8, v0, Lcom/adguard/flm/protobuf/Configuration;->metadata_locales_url:Ljava/lang/String;

    goto :goto_6

    :cond_6
    move-object/from16 v8, p7

    :goto_6
    and-int/lit16 v9, v1, 0x80

    if-eqz v9, :cond_7

    .line 8
    iget v9, v0, Lcom/adguard/flm/protobuf/Configuration;->request_timeout_ms:I

    goto :goto_7

    :cond_7
    move/from16 v9, p8

    :goto_7
    and-int/lit16 v10, v1, 0x100

    if-eqz v10, :cond_8

    .line 9
    iget-boolean v10, v0, Lcom/adguard/flm/protobuf/Configuration;->auto_lift_up_database:Z

    goto :goto_8

    :cond_8
    move/from16 v10, p9

    :goto_8
    and-int/lit16 v11, v1, 0x200

    if-eqz v11, :cond_9

    .line 10
    iget-object v11, v0, Lcom/adguard/flm/protobuf/Configuration;->request_proxy_mode:Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    goto :goto_9

    :cond_9
    move-object/from16 v11, p10

    :goto_9
    and-int/lit16 v12, v1, 0x400

    if-eqz v12, :cond_a

    .line 11
    iget-object v12, v0, Lcom/adguard/flm/protobuf/Configuration;->request_custom_proxy_addr:Ljava/lang/String;

    goto :goto_a

    :cond_a
    move-object/from16 v12, p11

    :goto_a
    and-int/lit16 v13, v1, 0x800

    if-eqz v13, :cond_b

    .line 12
    iget-object v13, v0, Lcom/adguard/flm/protobuf/Configuration;->app_name:Ljava/lang/String;

    goto :goto_b

    :cond_b
    move-object/from16 v13, p12

    :goto_b
    and-int/lit16 v14, v1, 0x1000

    if-eqz v14, :cond_c

    .line 13
    iget-object v14, v0, Lcom/adguard/flm/protobuf/Configuration;->version:Ljava/lang/String;

    goto :goto_c

    :cond_c
    move-object/from16 v14, p13

    :goto_c
    and-int/lit16 v15, v1, 0x2000

    if-eqz v15, :cond_d

    .line 14
    iget-boolean v15, v0, Lcom/adguard/flm/protobuf/Configuration;->should_ignore_expires_for_local_urls:Z

    goto :goto_d

    :cond_d
    move/from16 v15, p14

    :goto_d
    move/from16 p14, v15

    and-int/lit16 v15, v1, 0x4000

    if-eqz v15, :cond_e

    .line 15
    iget-object v15, v0, Lcom/adguard/flm/protobuf/Configuration;->integrity_key:Ljava/lang/String;

    goto :goto_e

    :cond_e
    move-object/from16 v15, p15

    :goto_e
    const v16, 0x8000

    and-int v16, v1, v16

    move-object/from16 p15, v15

    if-eqz v16, :cond_f

    .line 16
    iget v15, v0, Lcom/adguard/flm/protobuf/Configuration;->filter_update_concurrency:I

    goto :goto_f

    :cond_f
    move/from16 v15, p16

    :goto_f
    const/high16 v16, 0x10000

    and-int v16, v1, v16

    move/from16 p16, v15

    if-eqz v16, :cond_10

    .line 17
    iget v15, v0, Lcom/adguard/flm/protobuf/Configuration;->filter_update_dispatch_delay_ms:I

    goto :goto_10

    :cond_10
    move/from16 v15, p17

    :goto_10
    const/high16 v16, 0x20000

    and-int v16, v1, v16

    move/from16 p17, v15

    if-eqz v16, :cond_11

    .line 18
    iget-object v15, v0, Lcom/adguard/flm/protobuf/Configuration;->always_compare_filters_hashes_on_update:Ljava/lang/Boolean;

    goto :goto_11

    :cond_11
    move-object/from16 v15, p18

    :goto_11
    const/high16 v16, 0x40000

    and-int v1, v1, v16

    if-eqz v1, :cond_12

    .line 19
    invoke-virtual/range {p0 .. p0}, Lcom/squareup/wire/m;->unknownFields()LZ8/e;

    move-result-object v1

    goto :goto_12

    :cond_12
    move-object/from16 v1, p19

    :goto_12
    move-object/from16 p1, v2

    move-object/from16 p2, v3

    move-object/from16 p3, v4

    move/from16 p4, v5

    move-object/from16 p5, v6

    move-object/from16 p6, v7

    move-object/from16 p7, v8

    move/from16 p8, v9

    move/from16 p9, v10

    move-object/from16 p10, v11

    move-object/from16 p11, v12

    move-object/from16 p12, v13

    move-object/from16 p13, v14

    move-object/from16 p18, v15

    move-object/from16 p19, v1

    .line 20
    invoke-virtual/range {p0 .. p19}, Lcom/adguard/flm/protobuf/Configuration;->copy(Lcom/adguard/flm/protobuf/FilterListType;Ljava/lang/String;Ljava/lang/String;ILcom/adguard/flm/protobuf/FiltersCompilationPolicy;Ljava/lang/String;Ljava/lang/String;IZLcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/Boolean;LZ8/e;)Lcom/adguard/flm/protobuf/Configuration;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final copy(Lcom/adguard/flm/protobuf/FilterListType;Ljava/lang/String;Ljava/lang/String;ILcom/adguard/flm/protobuf/FiltersCompilationPolicy;Ljava/lang/String;Ljava/lang/String;IZLcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/Boolean;LZ8/e;)Lcom/adguard/flm/protobuf/Configuration;
    .locals 22

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    move/from16 v4, p4

    .line 8
    .line 9
    move-object/from16 v5, p5

    .line 10
    .line 11
    move-object/from16 v6, p6

    .line 12
    .line 13
    move-object/from16 v7, p7

    .line 14
    .line 15
    move/from16 v8, p8

    .line 16
    .line 17
    move/from16 v9, p9

    .line 18
    .line 19
    move-object/from16 v10, p10

    .line 20
    .line 21
    move-object/from16 v11, p11

    .line 22
    .line 23
    move-object/from16 v12, p12

    .line 24
    .line 25
    move-object/from16 v13, p13

    .line 26
    .line 27
    move/from16 v14, p14

    .line 28
    .line 29
    move-object/from16 v15, p15

    .line 30
    .line 31
    move/from16 v16, p16

    .line 32
    .line 33
    move/from16 v17, p17

    .line 34
    .line 35
    move-object/from16 v18, p18

    .line 36
    .line 37
    move-object/from16 v19, p19

    .line 38
    .line 39
    const-string v0, "filter_list_type"

    .line 40
    .line 41
    move-object/from16 v20, v1

    .line 42
    .line 43
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string v0, "locale"

    .line 47
    .line 48
    move-object/from16 v1, p3

    .line 49
    .line 50
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-string v0, "metadata_url"

    .line 54
    .line 55
    move-object/from16 v1, p6

    .line 56
    .line 57
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const-string v0, "metadata_locales_url"

    .line 61
    .line 62
    move-object/from16 v1, p7

    .line 63
    .line 64
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const-string v0, "request_proxy_mode"

    .line 68
    .line 69
    move-object/from16 v1, p10

    .line 70
    .line 71
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const-string v0, "request_custom_proxy_addr"

    .line 75
    .line 76
    move-object/from16 v1, p11

    .line 77
    .line 78
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    const-string v0, "app_name"

    .line 82
    .line 83
    move-object/from16 v1, p12

    .line 84
    .line 85
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    const-string v0, "version"

    .line 89
    .line 90
    move-object/from16 v1, p13

    .line 91
    .line 92
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    const-string v0, "unknownFields"

    .line 96
    .line 97
    move-object/from16 v1, p19

    .line 98
    .line 99
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    new-instance v21, Lcom/adguard/flm/protobuf/Configuration;

    .line 103
    .line 104
    move-object/from16 v0, v21

    .line 105
    .line 106
    move-object/from16 v1, v20

    .line 107
    .line 108
    invoke-direct/range {v0 .. v19}, Lcom/adguard/flm/protobuf/Configuration;-><init>(Lcom/adguard/flm/protobuf/FilterListType;Ljava/lang/String;Ljava/lang/String;ILcom/adguard/flm/protobuf/FiltersCompilationPolicy;Ljava/lang/String;Ljava/lang/String;IZLcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/Boolean;LZ8/e;)V

    .line 109
    .line 110
    .line 111
    return-object v21
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/adguard/flm/protobuf/Configuration;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    invoke-virtual {p0}, Lcom/squareup/wire/m;->unknownFields()LZ8/e;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast p1, Lcom/adguard/flm/protobuf/Configuration;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/squareup/wire/m;->unknownFields()LZ8/e;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_2

    .line 26
    .line 27
    return v2

    .line 28
    :cond_2
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->filter_list_type:Lcom/adguard/flm/protobuf/FilterListType;

    .line 29
    .line 30
    iget-object v3, p1, Lcom/adguard/flm/protobuf/Configuration;->filter_list_type:Lcom/adguard/flm/protobuf/FilterListType;

    .line 31
    .line 32
    if-eq v1, v3, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->working_directory:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v3, p1, Lcom/adguard/flm/protobuf/Configuration;->working_directory:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->locale:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v3, p1, Lcom/adguard/flm/protobuf/Configuration;->locale:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_5

    .line 55
    .line 56
    return v2

    .line 57
    :cond_5
    iget v1, p0, Lcom/adguard/flm/protobuf/Configuration;->default_filter_list_expires_period_sec:I

    .line 58
    .line 59
    iget v3, p1, Lcom/adguard/flm/protobuf/Configuration;->default_filter_list_expires_period_sec:I

    .line 60
    .line 61
    if-eq v1, v3, :cond_6

    .line 62
    .line 63
    return v2

    .line 64
    :cond_6
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->filters_compilation_policy:Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;

    .line 65
    .line 66
    iget-object v3, p1, Lcom/adguard/flm/protobuf/Configuration;->filters_compilation_policy:Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;

    .line 67
    .line 68
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-nez v1, :cond_7

    .line 73
    .line 74
    return v2

    .line 75
    :cond_7
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->metadata_url:Ljava/lang/String;

    .line 76
    .line 77
    iget-object v3, p1, Lcom/adguard/flm/protobuf/Configuration;->metadata_url:Ljava/lang/String;

    .line 78
    .line 79
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-nez v1, :cond_8

    .line 84
    .line 85
    return v2

    .line 86
    :cond_8
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->metadata_locales_url:Ljava/lang/String;

    .line 87
    .line 88
    iget-object v3, p1, Lcom/adguard/flm/protobuf/Configuration;->metadata_locales_url:Ljava/lang/String;

    .line 89
    .line 90
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-nez v1, :cond_9

    .line 95
    .line 96
    return v2

    .line 97
    :cond_9
    iget v1, p0, Lcom/adguard/flm/protobuf/Configuration;->request_timeout_ms:I

    .line 98
    .line 99
    iget v3, p1, Lcom/adguard/flm/protobuf/Configuration;->request_timeout_ms:I

    .line 100
    .line 101
    if-eq v1, v3, :cond_a

    .line 102
    .line 103
    return v2

    .line 104
    :cond_a
    iget-boolean v1, p0, Lcom/adguard/flm/protobuf/Configuration;->auto_lift_up_database:Z

    .line 105
    .line 106
    iget-boolean v3, p1, Lcom/adguard/flm/protobuf/Configuration;->auto_lift_up_database:Z

    .line 107
    .line 108
    if-eq v1, v3, :cond_b

    .line 109
    .line 110
    return v2

    .line 111
    :cond_b
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->request_proxy_mode:Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    .line 112
    .line 113
    iget-object v3, p1, Lcom/adguard/flm/protobuf/Configuration;->request_proxy_mode:Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    .line 114
    .line 115
    if-eq v1, v3, :cond_c

    .line 116
    .line 117
    return v2

    .line 118
    :cond_c
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->request_custom_proxy_addr:Ljava/lang/String;

    .line 119
    .line 120
    iget-object v3, p1, Lcom/adguard/flm/protobuf/Configuration;->request_custom_proxy_addr:Ljava/lang/String;

    .line 121
    .line 122
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    if-nez v1, :cond_d

    .line 127
    .line 128
    return v2

    .line 129
    :cond_d
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->app_name:Ljava/lang/String;

    .line 130
    .line 131
    iget-object v3, p1, Lcom/adguard/flm/protobuf/Configuration;->app_name:Ljava/lang/String;

    .line 132
    .line 133
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-nez v1, :cond_e

    .line 138
    .line 139
    return v2

    .line 140
    :cond_e
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->version:Ljava/lang/String;

    .line 141
    .line 142
    iget-object v3, p1, Lcom/adguard/flm/protobuf/Configuration;->version:Ljava/lang/String;

    .line 143
    .line 144
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    if-nez v1, :cond_f

    .line 149
    .line 150
    return v2

    .line 151
    :cond_f
    iget-boolean v1, p0, Lcom/adguard/flm/protobuf/Configuration;->should_ignore_expires_for_local_urls:Z

    .line 152
    .line 153
    iget-boolean v3, p1, Lcom/adguard/flm/protobuf/Configuration;->should_ignore_expires_for_local_urls:Z

    .line 154
    .line 155
    if-eq v1, v3, :cond_10

    .line 156
    .line 157
    return v2

    .line 158
    :cond_10
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->integrity_key:Ljava/lang/String;

    .line 159
    .line 160
    iget-object v3, p1, Lcom/adguard/flm/protobuf/Configuration;->integrity_key:Ljava/lang/String;

    .line 161
    .line 162
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    if-nez v1, :cond_11

    .line 167
    .line 168
    return v2

    .line 169
    :cond_11
    iget v1, p0, Lcom/adguard/flm/protobuf/Configuration;->filter_update_concurrency:I

    .line 170
    .line 171
    iget v3, p1, Lcom/adguard/flm/protobuf/Configuration;->filter_update_concurrency:I

    .line 172
    .line 173
    if-eq v1, v3, :cond_12

    .line 174
    .line 175
    return v2

    .line 176
    :cond_12
    iget v1, p0, Lcom/adguard/flm/protobuf/Configuration;->filter_update_dispatch_delay_ms:I

    .line 177
    .line 178
    iget v3, p1, Lcom/adguard/flm/protobuf/Configuration;->filter_update_dispatch_delay_ms:I

    .line 179
    .line 180
    if-eq v1, v3, :cond_13

    .line 181
    .line 182
    return v2

    .line 183
    :cond_13
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->always_compare_filters_hashes_on_update:Ljava/lang/Boolean;

    .line 184
    .line 185
    iget-object p1, p1, Lcom/adguard/flm/protobuf/Configuration;->always_compare_filters_hashes_on_update:Ljava/lang/Boolean;

    .line 186
    .line 187
    invoke-static {v1, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result p1

    .line 191
    if-nez p1, :cond_14

    .line 192
    .line 193
    return v2

    .line 194
    :cond_14
    return v0
.end method

.method public final getAlways_compare_filters_hashes_on_update()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/protobuf/Configuration;->always_compare_filters_hashes_on_update:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getApp_name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/protobuf/Configuration;->app_name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getAuto_lift_up_database()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/flm/protobuf/Configuration;->auto_lift_up_database:Z

    .line 2
    .line 3
    return v0
.end method

.method public final getDefault_filter_list_expires_period_sec()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/flm/protobuf/Configuration;->default_filter_list_expires_period_sec:I

    .line 2
    .line 3
    return v0
.end method

.method public final getFilter_list_type()Lcom/adguard/flm/protobuf/FilterListType;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/protobuf/Configuration;->filter_list_type:Lcom/adguard/flm/protobuf/FilterListType;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getFilter_update_concurrency()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/flm/protobuf/Configuration;->filter_update_concurrency:I

    .line 2
    .line 3
    return v0
.end method

.method public final getFilter_update_dispatch_delay_ms()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/flm/protobuf/Configuration;->filter_update_dispatch_delay_ms:I

    .line 2
    .line 3
    return v0
.end method

.method public final getFilters_compilation_policy()Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/protobuf/Configuration;->filters_compilation_policy:Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getIntegrity_key()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/protobuf/Configuration;->integrity_key:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getLocale()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/protobuf/Configuration;->locale:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getMetadata_locales_url()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/protobuf/Configuration;->metadata_locales_url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getMetadata_url()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/protobuf/Configuration;->metadata_url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getRequest_custom_proxy_addr()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/protobuf/Configuration;->request_custom_proxy_addr:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getRequest_proxy_mode()Lcom/adguard/flm/protobuf/RawRequestProxyMode;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/protobuf/Configuration;->request_proxy_mode:Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getRequest_timeout_ms()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/flm/protobuf/Configuration;->request_timeout_ms:I

    .line 2
    .line 3
    return v0
.end method

.method public final getShould_ignore_expires_for_local_urls()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/flm/protobuf/Configuration;->should_ignore_expires_for_local_urls:Z

    .line 2
    .line 3
    return v0
.end method

.method public final getVersion()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/protobuf/Configuration;->version:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getWorking_directory()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/flm/protobuf/Configuration;->working_directory:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/squareup/wire/m;->hashCode:I

    .line 2
    .line 3
    if-nez v0, :cond_4

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/squareup/wire/m;->unknownFields()LZ8/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, LZ8/e;->hashCode()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    mul-int/lit8 v0, v0, 0x25

    .line 14
    .line 15
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->filter_list_type:Lcom/adguard/flm/protobuf/FilterListType;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    add-int/2addr v0, v1

    .line 22
    mul-int/lit8 v0, v0, 0x25

    .line 23
    .line 24
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->working_directory:Ljava/lang/String;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move v1, v2

    .line 35
    :goto_0
    add-int/2addr v0, v1

    .line 36
    mul-int/lit8 v0, v0, 0x25

    .line 37
    .line 38
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->locale:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    add-int/2addr v0, v1

    .line 45
    mul-int/lit8 v0, v0, 0x25

    .line 46
    .line 47
    iget v1, p0, Lcom/adguard/flm/protobuf/Configuration;->default_filter_list_expires_period_sec:I

    .line 48
    .line 49
    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    add-int/2addr v0, v1

    .line 54
    mul-int/lit8 v0, v0, 0x25

    .line 55
    .line 56
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->filters_compilation_policy:Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;

    .line 57
    .line 58
    if-eqz v1, :cond_1

    .line 59
    .line 60
    invoke-virtual {v1}, Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;->hashCode()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    move v1, v2

    .line 66
    :goto_1
    add-int/2addr v0, v1

    .line 67
    mul-int/lit8 v0, v0, 0x25

    .line 68
    .line 69
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->metadata_url:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    add-int/2addr v0, v1

    .line 76
    mul-int/lit8 v0, v0, 0x25

    .line 77
    .line 78
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->metadata_locales_url:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    add-int/2addr v0, v1

    .line 85
    mul-int/lit8 v0, v0, 0x25

    .line 86
    .line 87
    iget v1, p0, Lcom/adguard/flm/protobuf/Configuration;->request_timeout_ms:I

    .line 88
    .line 89
    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    add-int/2addr v0, v1

    .line 94
    mul-int/lit8 v0, v0, 0x25

    .line 95
    .line 96
    iget-boolean v1, p0, Lcom/adguard/flm/protobuf/Configuration;->auto_lift_up_database:Z

    .line 97
    .line 98
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    add-int/2addr v0, v1

    .line 103
    mul-int/lit8 v0, v0, 0x25

    .line 104
    .line 105
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->request_proxy_mode:Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    .line 106
    .line 107
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    add-int/2addr v0, v1

    .line 112
    mul-int/lit8 v0, v0, 0x25

    .line 113
    .line 114
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->request_custom_proxy_addr:Ljava/lang/String;

    .line 115
    .line 116
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    add-int/2addr v0, v1

    .line 121
    mul-int/lit8 v0, v0, 0x25

    .line 122
    .line 123
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->app_name:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    add-int/2addr v0, v1

    .line 130
    mul-int/lit8 v0, v0, 0x25

    .line 131
    .line 132
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->version:Ljava/lang/String;

    .line 133
    .line 134
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    add-int/2addr v0, v1

    .line 139
    mul-int/lit8 v0, v0, 0x25

    .line 140
    .line 141
    iget-boolean v1, p0, Lcom/adguard/flm/protobuf/Configuration;->should_ignore_expires_for_local_urls:Z

    .line 142
    .line 143
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    add-int/2addr v0, v1

    .line 148
    mul-int/lit8 v0, v0, 0x25

    .line 149
    .line 150
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->integrity_key:Ljava/lang/String;

    .line 151
    .line 152
    if-eqz v1, :cond_2

    .line 153
    .line 154
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    goto :goto_2

    .line 159
    :cond_2
    move v1, v2

    .line 160
    :goto_2
    add-int/2addr v0, v1

    .line 161
    mul-int/lit8 v0, v0, 0x25

    .line 162
    .line 163
    iget v1, p0, Lcom/adguard/flm/protobuf/Configuration;->filter_update_concurrency:I

    .line 164
    .line 165
    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    add-int/2addr v0, v1

    .line 170
    mul-int/lit8 v0, v0, 0x25

    .line 171
    .line 172
    iget v1, p0, Lcom/adguard/flm/protobuf/Configuration;->filter_update_dispatch_delay_ms:I

    .line 173
    .line 174
    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    add-int/2addr v0, v1

    .line 179
    mul-int/lit8 v0, v0, 0x25

    .line 180
    .line 181
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->always_compare_filters_hashes_on_update:Ljava/lang/Boolean;

    .line 182
    .line 183
    if-eqz v1, :cond_3

    .line 184
    .line 185
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    :cond_3
    add-int/2addr v0, v2

    .line 190
    iput v0, p0, Lcom/squareup/wire/m;->hashCode:I

    .line 191
    .line 192
    :cond_4
    return v0
.end method

.method public bridge synthetic newBuilder()Lcom/squareup/wire/m$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/flm/protobuf/Configuration;->newBuilder()Ljava/lang/Void;

    move-result-object v0

    check-cast v0, Lcom/squareup/wire/m$a;

    return-object v0
.end method

.method public synthetic newBuilder()Ljava/lang/Void;
    .locals 2

    .line 2
    new-instance v0, Ljava/lang/AssertionError;

    const-string v1, "Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin"

    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0
.end method

.method public toString()Ljava/lang/String;
    .locals 9

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->filter_list_type:Lcom/adguard/flm/protobuf/FilterListType;

    .line 7
    .line 8
    new-instance v2, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v3, "filter_list_type="

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->working_directory:Ljava/lang/String;

    .line 29
    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    invoke-static {v1}, LE6/d;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    new-instance v2, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string v3, "working_directory="

    .line 42
    .line 43
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    :cond_0
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->locale:Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {v1}, LE6/d;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    new-instance v2, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    const-string v3, "locale="

    .line 68
    .line 69
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    iget v1, p0, Lcom/adguard/flm/protobuf/Configuration;->default_filter_list_expires_period_sec:I

    .line 83
    .line 84
    new-instance v2, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    const-string v3, "default_filter_list_expires_period_sec="

    .line 90
    .line 91
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->filters_compilation_policy:Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;

    .line 105
    .line 106
    if-eqz v1, :cond_1

    .line 107
    .line 108
    new-instance v2, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    const-string v3, "filters_compilation_policy="

    .line 114
    .line 115
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    :cond_1
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->metadata_url:Ljava/lang/String;

    .line 129
    .line 130
    invoke-static {v1}, LE6/d;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    new-instance v2, Ljava/lang/StringBuilder;

    .line 135
    .line 136
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 137
    .line 138
    .line 139
    const-string v3, "metadata_url="

    .line 140
    .line 141
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->metadata_locales_url:Ljava/lang/String;

    .line 155
    .line 156
    invoke-static {v1}, LE6/d;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    new-instance v2, Ljava/lang/StringBuilder;

    .line 161
    .line 162
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 163
    .line 164
    .line 165
    const-string v3, "metadata_locales_url="

    .line 166
    .line 167
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    iget v1, p0, Lcom/adguard/flm/protobuf/Configuration;->request_timeout_ms:I

    .line 181
    .line 182
    new-instance v2, Ljava/lang/StringBuilder;

    .line 183
    .line 184
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 185
    .line 186
    .line 187
    const-string v3, "request_timeout_ms="

    .line 188
    .line 189
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    iget-boolean v1, p0, Lcom/adguard/flm/protobuf/Configuration;->auto_lift_up_database:Z

    .line 203
    .line 204
    new-instance v2, Ljava/lang/StringBuilder;

    .line 205
    .line 206
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 207
    .line 208
    .line 209
    const-string v3, "auto_lift_up_database="

    .line 210
    .line 211
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->request_proxy_mode:Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    .line 225
    .line 226
    new-instance v2, Ljava/lang/StringBuilder;

    .line 227
    .line 228
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 229
    .line 230
    .line 231
    const-string v3, "request_proxy_mode="

    .line 232
    .line 233
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->request_custom_proxy_addr:Ljava/lang/String;

    .line 247
    .line 248
    invoke-static {v1}, LE6/d;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    new-instance v2, Ljava/lang/StringBuilder;

    .line 253
    .line 254
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 255
    .line 256
    .line 257
    const-string v3, "request_custom_proxy_addr="

    .line 258
    .line 259
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->app_name:Ljava/lang/String;

    .line 273
    .line 274
    invoke-static {v1}, LE6/d;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    new-instance v2, Ljava/lang/StringBuilder;

    .line 279
    .line 280
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 281
    .line 282
    .line 283
    const-string v3, "app_name="

    .line 284
    .line 285
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v1

    .line 295
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->version:Ljava/lang/String;

    .line 299
    .line 300
    invoke-static {v1}, LE6/d;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v1

    .line 304
    new-instance v2, Ljava/lang/StringBuilder;

    .line 305
    .line 306
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 307
    .line 308
    .line 309
    const-string v3, "version="

    .line 310
    .line 311
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 312
    .line 313
    .line 314
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 315
    .line 316
    .line 317
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    iget-boolean v1, p0, Lcom/adguard/flm/protobuf/Configuration;->should_ignore_expires_for_local_urls:Z

    .line 325
    .line 326
    new-instance v2, Ljava/lang/StringBuilder;

    .line 327
    .line 328
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 329
    .line 330
    .line 331
    const-string v3, "should_ignore_expires_for_local_urls="

    .line 332
    .line 333
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 344
    .line 345
    .line 346
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->integrity_key:Ljava/lang/String;

    .line 347
    .line 348
    if-eqz v1, :cond_2

    .line 349
    .line 350
    invoke-static {v1}, LE6/d;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v1

    .line 354
    new-instance v2, Ljava/lang/StringBuilder;

    .line 355
    .line 356
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 357
    .line 358
    .line 359
    const-string v3, "integrity_key="

    .line 360
    .line 361
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 365
    .line 366
    .line 367
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v1

    .line 371
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    :cond_2
    iget v1, p0, Lcom/adguard/flm/protobuf/Configuration;->filter_update_concurrency:I

    .line 375
    .line 376
    new-instance v2, Ljava/lang/StringBuilder;

    .line 377
    .line 378
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 379
    .line 380
    .line 381
    const-string v3, "filter_update_concurrency="

    .line 382
    .line 383
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 387
    .line 388
    .line 389
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v1

    .line 393
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 394
    .line 395
    .line 396
    iget v1, p0, Lcom/adguard/flm/protobuf/Configuration;->filter_update_dispatch_delay_ms:I

    .line 397
    .line 398
    new-instance v2, Ljava/lang/StringBuilder;

    .line 399
    .line 400
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 401
    .line 402
    .line 403
    const-string v3, "filter_update_dispatch_delay_ms="

    .line 404
    .line 405
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 406
    .line 407
    .line 408
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 409
    .line 410
    .line 411
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v1

    .line 415
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    iget-object v1, p0, Lcom/adguard/flm/protobuf/Configuration;->always_compare_filters_hashes_on_update:Ljava/lang/Boolean;

    .line 419
    .line 420
    if-eqz v1, :cond_3

    .line 421
    .line 422
    new-instance v2, Ljava/lang/StringBuilder;

    .line 423
    .line 424
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 425
    .line 426
    .line 427
    const-string v3, "always_compare_filters_hashes_on_update="

    .line 428
    .line 429
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 430
    .line 431
    .line 432
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 433
    .line 434
    .line 435
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v1

    .line 439
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 440
    .line 441
    .line 442
    :cond_3
    const/16 v7, 0x38

    .line 443
    .line 444
    const/4 v8, 0x0

    .line 445
    const-string v1, ", "

    .line 446
    .line 447
    const-string v2, "Configuration{"

    .line 448
    .line 449
    const-string v3, "}"

    .line 450
    .line 451
    const/4 v4, 0x0

    .line 452
    const/4 v5, 0x0

    .line 453
    const/4 v6, 0x0

    .line 454
    invoke-static/range {v0 .. v8}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 455
    .line 456
    .line 457
    move-result-object v0

    .line 458
    return-object v0
.end method
