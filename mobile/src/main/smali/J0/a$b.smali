.class public final LJ0/a$b;
.super Lcom/adguard/mobile/multikit/common/management/periodic_job/b;
.source "PeriodicUpdateJobFactory.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0004\u0008\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "LJ0/a$b;",
        "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;",
        "Lk1/d;",
        "updateManager",
        "LJ0/a$a;",
        "appUpdateAssistant",
        "",
        "periodicInterval",
        "<init>",
        "(Lk1/d;LJ0/a$a;J)V",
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
.method public constructor <init>(Lk1/d;LJ0/a$a;J)V
    .locals 18

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const-string/jumbo v2, "updateManager"

    .line 6
    .line 7
    .line 8
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v2, "appUpdateAssistant"

    .line 12
    .line 13
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v4, LJ0/b;->ApplicationUpdate:LJ0/b;

    .line 17
    .line 18
    new-instance v13, LJ0/a$b$a;

    .line 19
    .line 20
    invoke-direct {v13, v0, v1}, LJ0/a$b$a;-><init>(Lk1/d;LJ0/a$a;)V

    .line 21
    .line 22
    .line 23
    new-instance v15, LJ0/a$b$b;

    .line 24
    .line 25
    invoke-direct {v15, v0}, LJ0/a$b$b;-><init>(Lk1/d;)V

    .line 26
    .line 27
    .line 28
    const/16 v16, 0x170

    .line 29
    .line 30
    const/16 v17, 0x0

    .line 31
    .line 32
    const-class v5, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;

    .line 33
    .line 34
    const-wide/32 v8, 0x1b7740

    .line 35
    .line 36
    .line 37
    const/4 v10, 0x0

    .line 38
    const/4 v11, 0x0

    .line 39
    const/4 v12, 0x0

    .line 40
    const/4 v14, 0x0

    .line 41
    move-object/from16 v3, p0

    .line 42
    .line 43
    move-wide/from16 v6, p3

    .line 44
    .line 45
    invoke-direct/range {v3 .. v17}, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;-><init>(LL3/a;Ljava/lang/Class;JJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;ILkotlin/jvm/internal/h;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method
