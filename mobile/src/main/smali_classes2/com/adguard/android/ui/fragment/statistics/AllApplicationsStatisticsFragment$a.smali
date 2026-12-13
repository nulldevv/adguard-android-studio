.class public final Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a;
.super LN4/v;
.source "AllApplicationsStatisticsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/v<",
        "Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u000c\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0008\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\r\u001a\u0004\u0008\u0011\u0010\u000f\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a;",
        "LN4/v;",
        "Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;",
        "",
        "packageName",
        "name",
        "",
        "blockedAds",
        "blockedTrackers",
        "totalRequests",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V",
        "g",
        "Ljava/lang/String;",
        "j",
        "()Ljava/lang/String;",
        "h",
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

.field public final synthetic i:Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    const-string v0, "packageName"

    .line 8
    .line 9
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "name"

    .line 13
    .line 14
    invoke-static {v6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    move-object/from16 v0, p1

    .line 18
    .line 19
    iput-object v0, v8, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a;->i:Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;

    .line 20
    .line 21
    new-instance v1, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;

    .line 22
    .line 23
    move-object v9, v1

    .line 24
    move-object/from16 v10, p1

    .line 25
    .line 26
    move-object/from16 v11, p2

    .line 27
    .line 28
    move-object/from16 v12, p3

    .line 29
    .line 30
    move-wide/from16 v13, p4

    .line 31
    .line 32
    move-wide/from16 v15, p6

    .line 33
    .line 34
    move-wide/from16 v17, p8

    .line 35
    .line 36
    invoke-direct/range {v9 .. v18}, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V

    .line 37
    .line 38
    .line 39
    const/16 v9, 0x1e

    .line 40
    .line 41
    const/4 v10, 0x0

    .line 42
    const/4 v2, 0x0

    .line 43
    const/4 v3, 0x0

    .line 44
    const/4 v4, 0x0

    .line 45
    const/4 v5, 0x0

    .line 46
    move-object/from16 v0, p0

    .line 47
    .line 48
    move-object v11, v6

    .line 49
    move v6, v9

    .line 50
    move-object v9, v7

    .line 51
    move-object v7, v10

    .line 52
    invoke-direct/range {v0 .. v7}, LN4/v;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 53
    .line 54
    .line 55
    iput-object v9, v8, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a;->g:Ljava/lang/String;

    .line 56
    .line 57
    iput-object v11, v8, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a;->h:Ljava/lang/String;

    .line 58
    .line 59
    return-void
.end method


# virtual methods
.method public final i()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
