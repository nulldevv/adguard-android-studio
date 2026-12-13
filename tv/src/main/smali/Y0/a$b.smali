.class public final LY0/a$b;
.super Lcom/adguard/mobile/multikit/common/management/periodic_job/b;
.source "PeriodicStatisticsMergeJobFactory.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LY0/a;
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
        "LY0/a$b;",
        "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;",
        "LW0/d;",
        "statisticsManager",
        "<init>",
        "(LW0/d;)V",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>(LW0/d;)V
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string/jumbo v1, "statisticsManager"

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sget-object v3, LY0/b;->MergeStatistics:LY0/b;

    .line 10
    .line 11
    sget-object v9, LY0/a$b$a;->e:LY0/a$b$a;

    .line 12
    .line 13
    new-instance v12, LY0/a$b$b;

    .line 14
    .line 15
    invoke-direct {v12, v0}, LY0/a$b$b;-><init>(LW0/d;)V

    .line 16
    .line 17
    .line 18
    const/16 v15, 0x360

    .line 19
    .line 20
    const/16 v16, 0x0

    .line 21
    .line 22
    const-class v4, Lcom/adguard/android/management/statistics/periodic_merge/PeriodicStatisticsMergeWorker;

    .line 23
    .line 24
    const-wide/32 v5, 0x5265c00

    .line 25
    .line 26
    .line 27
    const-wide/32 v7, 0x1b7740

    .line 28
    .line 29
    .line 30
    const/4 v10, 0x0

    .line 31
    const/4 v11, 0x0

    .line 32
    const/4 v13, 0x0

    .line 33
    const/4 v14, 0x0

    .line 34
    move-object/from16 v2, p0

    .line 35
    .line 36
    invoke-direct/range {v2 .. v16}, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;-><init>(LO2/a;Ljava/lang/Class;JJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;Lkotlin/jvm/functions/Function1;LB6/a;LB6/a;ILkotlin/jvm/internal/h;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method
