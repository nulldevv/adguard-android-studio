.class public final Lc1/m$a;
.super Ljava/lang/Object;
.source "StatisticsDataResolverImpl.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc1/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c2\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0017\u0010\u0008\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0005\u0010\u0007R\u0017\u0010\u000e\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000f"
    }
    d2 = {
        "Lc1/m$a;",
        "",
        "<init>",
        "()V",
        "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "b",
        "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "UNDECODABLE_NETWORK_TYPE",
        "Lcom/adguard/android/model/statistics/generated/CompanyCategory;",
        "c",
        "Lcom/adguard/android/model/statistics/generated/CompanyCategory;",
        "a",
        "()Lcom/adguard/android/model/statistics/generated/CompanyCategory;",
        "UNDECODABLE_COMPANY_CATEGORY",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final a:Lc1/m$a;

.field public static final b:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

.field public static final c:Lcom/adguard/android/model/statistics/generated/CompanyCategory;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lc1/m$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lc1/m$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lc1/m$a;->a:Lc1/m$a;

    .line 7
    .line 8
    sget-object v0, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->None:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 9
    .line 10
    sput-object v0, Lc1/m$a;->b:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 11
    .line 12
    sget-object v0, Lcom/adguard/android/model/statistics/generated/CompanyCategory;->OTHER:Lcom/adguard/android/model/statistics/generated/CompanyCategory;

    .line 13
    .line 14
    sput-object v0, Lc1/m$a;->c:Lcom/adguard/android/model/statistics/generated/CompanyCategory;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a()Lcom/adguard/android/model/statistics/generated/CompanyCategory;
    .locals 1

    .line 1
    sget-object v0, Lc1/m$a;->c:Lcom/adguard/android/model/statistics/generated/CompanyCategory;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;
    .locals 1

    .line 1
    sget-object v0, Lc1/m$a;->b:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 2
    .line 3
    return-object v0
.end method
