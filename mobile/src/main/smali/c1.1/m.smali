.class public final Lc1/m;
.super Ljava/lang/Object;
.source "StatisticsDataResolverImpl.kt"

# interfaces
.implements Lc1/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc1/m$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lc1/m;",
        "Lc1/l;",
        "<init>",
        "()V",
        "",
        "code",
        "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "a",
        "(I)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "Lcom/adguard/android/model/statistics/generated/CompanyCategory;",
        "b",
        "(I)Lcom/adguard/android/model/statistics/generated/CompanyCategory;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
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
.method public a(I)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->Companion:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-static {v0, p1, v1, v2, v1}, Lx5/e$a;->ofOrNull$default(Lx5/e$a;ILjava/lang/String;ILjava/lang/Object;)Lx5/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    sget-object p1, Lc1/m$a;->a:Lc1/m$a;

    .line 14
    .line 15
    invoke-virtual {p1}, Lc1/m$a;->b()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :cond_0
    return-object p1
.end method

.method public b(I)Lcom/adguard/android/model/statistics/generated/CompanyCategory;
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/android/model/statistics/generated/CompanyCategory;->Companion:Lcom/adguard/android/model/statistics/generated/CompanyCategory$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-static {v0, p1, v1, v2, v1}, Lx5/e$a;->ofOrNull$default(Lx5/e$a;ILjava/lang/String;ILjava/lang/Object;)Lx5/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lcom/adguard/android/model/statistics/generated/CompanyCategory;

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    sget-object p1, Lc1/m$a;->a:Lc1/m$a;

    .line 14
    .line 15
    invoke-virtual {p1}, Lc1/m$a;->a()Lcom/adguard/android/model/statistics/generated/CompanyCategory;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :cond_0
    return-object p1
.end method
