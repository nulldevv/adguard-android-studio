.class public final Le1/a$b;
.super Lcom/adguard/mobile/multikit/common/management/periodic_job/b;
.source "PeriodicStatisticsMergeJobFactory.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Le1/a$b;",
        "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;",
        "Lc1/n;",
        "statisticsManager",
        "<init>",
        "(Lc1/n;)V",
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
.method public constructor <init>(Lc1/n;)V
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "statisticsManager"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v3, Le1/b;->MergeStatistics:Le1/b;

    .line 9
    .line 10
    sget-object v9, Le1/a$b$a;->e:Le1/a$b$a;

    .line 11
    .line 12
    new-instance v12, Le1/a$b$b;

    .line 13
    .line 14
    invoke-direct {v12, v0}, Le1/a$b$b;-><init>(Lc1/n;)V

    .line 15
    .line 16
    .line 17
    const/16 v15, 0x360

    .line 18
    .line 19
    const/16 v16, 0x0

    .line 20
    .line 21
    const-class v4, Lcom/adguard/android/management/statistics/periodic_merge/PeriodicStatisticsMergeWorker;

    .line 22
    .line 23
    const-wide/32 v5, 0x5265c00

    .line 24
    .line 25
    .line 26
    const-wide/32 v7, 0x1b7740

    .line 27
    .line 28
    .line 29
    const/4 v10, 0x0

    .line 30
    const/4 v11, 0x0

    .line 31
    const/4 v13, 0x0

    .line 32
    const/4 v14, 0x0

    .line 33
    move-object/from16 v2, p0

    .line 34
    .line 35
    invoke-direct/range {v2 .. v16}, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;-><init>(LL3/a;Ljava/lang/Class;JJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;ILkotlin/jvm/internal/h;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
