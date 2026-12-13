.class public final Lcom/adguard/mobile/multikit/common/management/periodic_job/b$f;
.super Lkotlin/jvm/internal/r;
.source "PeriodicJob.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/management/periodic_job/b;-><init>(LO2/a;Ljava/lang/Class;JJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;Lkotlin/jvm/functions/Function1;LB6/a;LB6/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Landroidx/work/PeriodicWorkRequest$Builder;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Landroidx/work/PeriodicWorkRequest$Builder;",
        "a",
        "()Landroidx/work/PeriodicWorkRequest$Builder;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "+",
            "Landroidx/work/Worker;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:J

.field public final synthetic j:J


# direct methods
.method public constructor <init>(Ljava/lang/Class;JJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/work/Worker;",
            ">;JJ)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b$f;->e:Ljava/lang/Class;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b$f;->i:J

    .line 4
    .line 5
    iput-wide p4, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b$f;->j:J

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Landroidx/work/PeriodicWorkRequest$Builder;
    .locals 9

    .line 1
    new-instance v8, Landroidx/work/PeriodicWorkRequest$Builder;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b$f;->e:Ljava/lang/Class;

    .line 4
    .line 5
    iget-wide v2, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b$f;->i:J

    .line 6
    .line 7
    sget-object v7, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 8
    .line 9
    iget-wide v5, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b$f;->j:J

    .line 10
    .line 11
    move-object v0, v8

    .line 12
    move-object v4, v7

    .line 13
    invoke-direct/range {v0 .. v7}, Landroidx/work/PeriodicWorkRequest$Builder;-><init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;JLjava/util/concurrent/TimeUnit;)V

    .line 14
    .line 15
    .line 16
    return-object v8
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/management/periodic_job/b$f;->a()Landroidx/work/PeriodicWorkRequest$Builder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
