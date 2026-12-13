.class public final LJ0/a$d;
.super Lcom/adguard/mobile/multikit/common/management/periodic_job/b;
.source "PeriodicUpdateJobFactory.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0004\u0008\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "LJ0/a$d;",
        "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;",
        "Lk1/d;",
        "updateManager",
        "",
        "periodicInterval",
        "<init>",
        "(Lk1/d;J)V",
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
.method public constructor <init>(Lk1/d;J)V
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string/jumbo v1, "updateManager"

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sget-object v3, LJ0/b;->CrLiteDbUpdate:LJ0/b;

    .line 10
    .line 11
    new-instance v12, LJ0/a$d$a;

    .line 12
    .line 13
    invoke-direct {v12, v0}, LJ0/a$d$a;-><init>(Lk1/d;)V

    .line 14
    .line 15
    .line 16
    new-instance v14, LJ0/a$d$b;

    .line 17
    .line 18
    invoke-direct {v14, v0}, LJ0/a$d$b;-><init>(Lk1/d;)V

    .line 19
    .line 20
    .line 21
    const/16 v15, 0x170

    .line 22
    .line 23
    const/16 v16, 0x0

    .line 24
    .line 25
    const-class v4, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;

    .line 26
    .line 27
    const-wide/32 v7, 0x1b7740

    .line 28
    .line 29
    .line 30
    const/4 v9, 0x0

    .line 31
    const/4 v10, 0x0

    .line 32
    const/4 v11, 0x0

    .line 33
    const/4 v13, 0x0

    .line 34
    move-object/from16 v2, p0

    .line 35
    .line 36
    move-wide/from16 v5, p2

    .line 37
    .line 38
    invoke-direct/range {v2 .. v16}, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;-><init>(LL3/a;Ljava/lang/Class;JJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;ILkotlin/jvm/internal/h;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method
