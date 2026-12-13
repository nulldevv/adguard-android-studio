.class public final Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$b;
.super LN4/v;
.source "AllSubdomainsStatisticsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/v<",
        "Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\r\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u000e\u001a\u0004\u0008\u0012\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u000e\u001a\u0004\u0008\u0013\u0010\u0010\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$b;",
        "LN4/v;",
        "Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;",
        "",
        "companyName",
        "domain",
        "subdomain",
        "",
        "blockedAds",
        "blockedTrackers",
        "totalRequests",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJ)V",
        "g",
        "Ljava/lang/String;",
        "getCompanyName",
        "()Ljava/lang/String;",
        "h",
        "getDomain",
        "i",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final g:Ljava/lang/String;

.field public final h:Ljava/lang/String;

.field public final i:Ljava/lang/String;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJ)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "JJJ)V"
        }
    .end annotation

    .line 1
    move-object/from16 v8, p0

    .line 2
    .line 3
    move-object/from16 v7, p2

    .line 4
    .line 5
    move-object/from16 v6, p3

    .line 6
    .line 7
    move-object/from16 v5, p4

    .line 8
    .line 9
    const-string v0, "companyName"

    .line 10
    .line 11
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "domain"

    .line 15
    .line 16
    invoke-static {v6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "subdomain"

    .line 20
    .line 21
    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    move-object/from16 v0, p1

    .line 25
    .line 26
    iput-object v0, v8, Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$b;->j:Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;

    .line 27
    .line 28
    new-instance v1, Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$b$a;

    .line 29
    .line 30
    move-object v9, v1

    .line 31
    move-object/from16 v10, p1

    .line 32
    .line 33
    move-object/from16 v11, p2

    .line 34
    .line 35
    move-object/from16 v12, p4

    .line 36
    .line 37
    move-wide/from16 v13, p5

    .line 38
    .line 39
    move-wide/from16 v15, p7

    .line 40
    .line 41
    move-wide/from16 v17, p9

    .line 42
    .line 43
    move-object/from16 v19, p3

    .line 44
    .line 45
    invoke-direct/range {v9 .. v19}, Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$b$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJLjava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const/16 v9, 0x1e

    .line 49
    .line 50
    const/4 v10, 0x0

    .line 51
    const/4 v2, 0x0

    .line 52
    const/4 v3, 0x0

    .line 53
    const/4 v4, 0x0

    .line 54
    const/4 v11, 0x0

    .line 55
    move-object/from16 v0, p0

    .line 56
    .line 57
    move-object v12, v5

    .line 58
    move v5, v11

    .line 59
    move-object v11, v6

    .line 60
    move v6, v9

    .line 61
    move-object v9, v7

    .line 62
    move-object v7, v10

    .line 63
    invoke-direct/range {v0 .. v7}, LN4/v;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 64
    .line 65
    .line 66
    iput-object v9, v8, Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$b;->g:Ljava/lang/String;

    .line 67
    .line 68
    iput-object v11, v8, Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$b;->h:Ljava/lang/String;

    .line 69
    .line 70
    iput-object v12, v8, Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$b;->i:Ljava/lang/String;

    .line 71
    .line 72
    return-void
.end method


# virtual methods
.method public final i()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$b;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
