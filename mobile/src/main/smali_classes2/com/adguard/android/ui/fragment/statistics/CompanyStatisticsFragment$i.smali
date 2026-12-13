.class public final Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;
.super LN4/v;
.source "CompanyStatisticsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "i"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/v<",
        "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0011\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0008\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\r\u001a\u0004\u0008\u0011\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0012\u0010\u0014R\u0017\u0010\u0008\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0013\u001a\u0004\u0008\u0015\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0013\u001a\u0004\u0008\u0016\u0010\u0014\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;",
        "LN4/v;",
        "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;",
        "",
        "companyName",
        "domain",
        "",
        "blockedAds",
        "blockedTrackers",
        "totalRequests",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V",
        "g",
        "Ljava/lang/String;",
        "getCompanyName",
        "()Ljava/lang/String;",
        "h",
        "k",
        "i",
        "J",
        "()J",
        "j",
        "l",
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

.field public final i:J

.field public final j:J

.field public final k:J

.field public final synthetic l:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V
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
    const-string v0, "companyName"

    .line 8
    .line 9
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "domain"

    .line 13
    .line 14
    invoke-static {v6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    move-object/from16 v0, p1

    .line 18
    .line 19
    iput-object v0, v8, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;->l:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    .line 20
    .line 21
    new-instance v1, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i$a;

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
    invoke-direct/range {v9 .. v18}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V

    .line 37
    .line 38
    .line 39
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i$b;

    .line 40
    .line 41
    invoke-direct {v3, v6}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i$b;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i$c;

    .line 45
    .line 46
    move-object v9, v4

    .line 47
    move-wide/from16 v10, p4

    .line 48
    .line 49
    move-wide/from16 v12, p6

    .line 50
    .line 51
    move-wide/from16 v14, p8

    .line 52
    .line 53
    invoke-direct/range {v9 .. v15}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i$c;-><init>(JJJ)V

    .line 54
    .line 55
    .line 56
    const/16 v9, 0x12

    .line 57
    .line 58
    const/4 v10, 0x0

    .line 59
    const/4 v2, 0x0

    .line 60
    const/4 v5, 0x0

    .line 61
    move-object/from16 v0, p0

    .line 62
    .line 63
    move-object v11, v6

    .line 64
    move v6, v9

    .line 65
    move-object v9, v7

    .line 66
    move-object v7, v10

    .line 67
    invoke-direct/range {v0 .. v7}, LN4/v;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 68
    .line 69
    .line 70
    iput-object v9, v8, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;->g:Ljava/lang/String;

    .line 71
    .line 72
    iput-object v11, v8, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;->h:Ljava/lang/String;

    .line 73
    .line 74
    move-wide/from16 v0, p4

    .line 75
    .line 76
    iput-wide v0, v8, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;->i:J

    .line 77
    .line 78
    move-wide/from16 v0, p6

    .line 79
    .line 80
    iput-wide v0, v8, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;->j:J

    .line 81
    .line 82
    move-wide/from16 v0, p8

    .line 83
    .line 84
    iput-wide v0, v8, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;->k:J

    .line 85
    .line 86
    return-void
.end method


# virtual methods
.method public final i()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;->i:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final j()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;->j:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final k()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final l()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;->k:J

    .line 2
    .line 3
    return-wide v0
.end method
