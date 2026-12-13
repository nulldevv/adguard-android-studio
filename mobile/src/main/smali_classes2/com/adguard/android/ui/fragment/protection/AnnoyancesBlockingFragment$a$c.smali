.class public final Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$c;
.super Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;
.source "AnnoyancesBlockingFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$c;",
        "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;",
        "Lp1/d;",
        "blockMobileAppBannersFilter",
        "<init>",
        "(Lp1/d;)V",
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
.method public constructor <init>(Lp1/d;)V
    .locals 8

    .line 1
    const-string v0, "blockMobileAppBannersFilter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v3, Le/l;->I1:I

    .line 7
    .line 8
    sget v4, Le/l;->J1:I

    .line 9
    .line 10
    sget v5, Le/e;->Q1:I

    .line 11
    .line 12
    sget v6, Le/e;->R1:I

    .line 13
    .line 14
    const/4 v7, 0x0

    .line 15
    move-object v1, p0

    .line 16
    move-object v2, p1

    .line 17
    invoke-direct/range {v1 .. v7}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;-><init>(Lp1/d;IIIILkotlin/jvm/internal/h;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
