.class public abstract Lcom/adguard/mobile/multikit/common/management/periodic_job/b;
.super Ljava/lang/Object;
.source "PeriodicJob.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/mobile/multikit/common/management/periodic_job/b$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008&\u0018\u0000 /2\u00020\u0001:\u0001\u001bB\u00ad\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0014\u0008\u0002\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0014\u0008\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\n\u0012\u0010\u0008\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010\u0012\u001e\u0010\u0013\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\n\u0012\u0004\u0012\u00020\u000e0\n\u0012\u000e\u0008\u0002\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u0010\u0012\u000e\u0008\u0002\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u0010\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\r\u00a2\u0006\u0004\u0008\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010!\u001a\u0004\u0008\"\u0010#R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010$R\u001c\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010&R,\u0010\u0013\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\n\u0012\u0004\u0012\u00020\u000e0\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010$R\u001a\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010&R\u001d\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u00108\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u0010&\u001a\u0004\u0008%\u0010(R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u0010+R\u001a\u0010.\u001a\u0008\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010&\u00a8\u00060"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;",
        "",
        "LO2/a;",
        "id",
        "Ljava/lang/Class;",
        "Landroidx/work/Worker;",
        "workerClass",
        "",
        "periodicInterval",
        "flexInterval",
        "Lkotlin/Function1;",
        "Landroidx/work/Constraints$Builder;",
        "constraints",
        "Landroidx/work/PeriodicWorkRequest$Builder;",
        "Lm6/E;",
        "configureBuilder",
        "Lkotlin/Function0;",
        "runBeforeJobRunner",
        "",
        "jobRunner",
        "canScheduleRunner",
        "canRun",
        "<init>",
        "(LO2/a;Ljava/lang/Class;JJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;Lkotlin/jvm/functions/Function1;LB6/a;LB6/a;)V",
        "Lcom/adguard/mobile/multikit/common/management/periodic_job/a;",
        "d",
        "()Lcom/adguard/mobile/multikit/common/management/periodic_job/a;",
        "e",
        "()Lm6/E;",
        "a",
        "()Z",
        "b",
        "()Landroidx/work/PeriodicWorkRequest$Builder;",
        "LO2/a;",
        "getId",
        "()LO2/a;",
        "Lkotlin/jvm/functions/Function1;",
        "c",
        "LB6/a;",
        "f",
        "()LB6/a;",
        "Landroidx/work/Constraints;",
        "g",
        "Landroidx/work/Constraints;",
        "actualConstraints",
        "h",
        "createBuilder",
        "i",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final i:Lcom/adguard/mobile/multikit/common/management/periodic_job/b$e;

.field public static final j:LF2/n;


# instance fields
.field public final a:LO2/a;

.field public final b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/work/PeriodicWorkRequest$Builder;",
            "Lm6/E;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LB6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB6/a<",
            "Lm6/E;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lm6/E;",
            ">;",
            "Lm6/E;",
            ">;"
        }
    .end annotation
.end field

.field public final e:LB6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB6/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final f:LB6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB6/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Landroidx/work/Constraints;

.field public final h:LB6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB6/a<",
            "Landroidx/work/PeriodicWorkRequest$Builder;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b$e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/mobile/multikit/common/management/periodic_job/b$e;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->i:Lcom/adguard/mobile/multikit/common/management/periodic_job/b$e;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->j:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(LO2/a;Ljava/lang/Class;JJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;Lkotlin/jvm/functions/Function1;LB6/a;LB6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO2/a;",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/work/Worker;",
            ">;JJ",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/work/Constraints$Builder;",
            "Landroidx/work/Constraints$Builder;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/work/PeriodicWorkRequest$Builder;",
            "Lm6/E;",
            ">;",
            "LB6/a<",
            "Lm6/E;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lm6/E;",
            ">;",
            "Lm6/E;",
            ">;",
            "LB6/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "LB6/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "workerClass"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "constraints"

    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configureBuilder"

    invoke-static {p8, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "jobRunner"

    invoke-static {p10, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "canScheduleRunner"

    invoke-static {p11, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "canRun"

    invoke-static {p12, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->a:LO2/a;

    .line 3
    iput-object p8, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->b:Lkotlin/jvm/functions/Function1;

    .line 4
    iput-object p9, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->c:LB6/a;

    .line 5
    iput-object p10, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->d:Lkotlin/jvm/functions/Function1;

    .line 6
    iput-object p11, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->e:LB6/a;

    .line 7
    iput-object p12, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->f:LB6/a;

    .line 8
    new-instance p1, Landroidx/work/Constraints$Builder;

    invoke-direct {p1}, Landroidx/work/Constraints$Builder;-><init>()V

    invoke-interface {p7, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/work/Constraints$Builder;

    invoke-virtual {p1}, Landroidx/work/Constraints$Builder;->build()Landroidx/work/Constraints;

    move-result-object p1

    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->g:Landroidx/work/Constraints;

    .line 9
    new-instance p1, Lcom/adguard/mobile/multikit/common/management/periodic_job/b$f;

    move-object p7, p1

    move-object p8, p2

    move-wide p9, p3

    move-wide p11, p5

    invoke-direct/range {p7 .. p12}, Lcom/adguard/mobile/multikit/common/management/periodic_job/b$f;-><init>(Ljava/lang/Class;JJ)V

    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->h:LB6/a;

    return-void
.end method

.method public synthetic constructor <init>(LO2/a;Ljava/lang/Class;JJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;Lkotlin/jvm/functions/Function1;LB6/a;LB6/a;ILkotlin/jvm/internal/h;)V
    .locals 15

    move/from16 v0, p13

    and-int/lit8 v1, v0, 0x10

    if-eqz v1, :cond_0

    .line 10
    sget-object v1, Lcom/adguard/mobile/multikit/common/management/periodic_job/b$a;->e:Lcom/adguard/mobile/multikit/common/management/periodic_job/b$a;

    move-object v9, v1

    goto :goto_0

    :cond_0
    move-object/from16 v9, p7

    :goto_0
    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_1

    .line 11
    sget-object v1, Lcom/adguard/mobile/multikit/common/management/periodic_job/b$b;->e:Lcom/adguard/mobile/multikit/common/management/periodic_job/b$b;

    move-object v10, v1

    goto :goto_1

    :cond_1
    move-object/from16 v10, p8

    :goto_1
    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_2

    const/4 v1, 0x0

    move-object v11, v1

    goto :goto_2

    :cond_2
    move-object/from16 v11, p9

    :goto_2
    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_3

    .line 12
    sget-object v1, Lcom/adguard/mobile/multikit/common/management/periodic_job/b$c;->e:Lcom/adguard/mobile/multikit/common/management/periodic_job/b$c;

    move-object v13, v1

    goto :goto_3

    :cond_3
    move-object/from16 v13, p11

    :goto_3
    and-int/lit16 v0, v0, 0x200

    if-eqz v0, :cond_4

    .line 13
    sget-object v0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b$d;->e:Lcom/adguard/mobile/multikit/common/management/periodic_job/b$d;

    move-object v14, v0

    goto :goto_4

    :cond_4
    move-object/from16 v14, p12

    :goto_4
    move-object v2, p0

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    move-wide/from16 v5, p3

    move-wide/from16 v7, p5

    move-object/from16 v12, p10

    .line 14
    invoke-direct/range {v2 .. v14}, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;-><init>(LO2/a;Ljava/lang/Class;JJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;Lkotlin/jvm/functions/Function1;LB6/a;LB6/a;)V

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->e:LB6/a;

    .line 2
    .line 3
    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final b()Landroidx/work/PeriodicWorkRequest$Builder;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->h:LB6/a;

    .line 2
    .line 3
    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/work/PeriodicWorkRequest$Builder;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->a:LO2/a;

    .line 10
    .line 11
    invoke-interface {v1}, LO2/a;->getTag()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Landroidx/work/WorkRequest$Builder;->addTag(Ljava/lang/String;)Landroidx/work/WorkRequest$Builder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->g:Landroidx/work/Constraints;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroidx/work/WorkRequest$Builder;->setConstraints(Landroidx/work/Constraints;)Landroidx/work/WorkRequest$Builder;

    .line 21
    .line 22
    .line 23
    sget-object v1, Landroidx/work/BackoffPolicy;->LINEAR:Landroidx/work/BackoffPolicy;

    .line 24
    .line 25
    const-wide/16 v2, 0x258

    .line 26
    .line 27
    sget-object v4, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/work/WorkRequest$Builder;->setBackoffCriteria(Landroidx/work/BackoffPolicy;JLjava/util/concurrent/TimeUnit;)Landroidx/work/WorkRequest$Builder;

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->b:Lkotlin/jvm/functions/Function1;

    .line 33
    .line 34
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    return-object v0
.end method

.method public final c()LB6/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LB6/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->f:LB6/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()Lcom/adguard/mobile/multikit/common/management/periodic_job/a;
    .locals 8

    .line 1
    const-string v0, "The \'"

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/mobile/multikit/common/management/periodic_job/a$a;->a:Lcom/adguard/mobile/multikit/common/management/periodic_job/a$a;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->j:LF2/n;

    .line 6
    .line 7
    :try_start_0
    iget-object v3, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->a:LO2/a;

    .line 8
    .line 9
    invoke-interface {v3}, LO2/a;->getTag()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    new-instance v4, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v3, "\' job has been started"

    .line 25
    .line 26
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-interface {v2, v3}, LF2/n;->debug(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    new-instance v3, Ljava/util/concurrent/CountDownLatch;

    .line 37
    .line 38
    const/4 v4, 0x1

    .line 39
    invoke-direct {v3, v4}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 40
    .line 41
    .line 42
    new-instance v4, Lkotlin/jvm/internal/F;

    .line 43
    .line 44
    invoke-direct {v4}, Lkotlin/jvm/internal/F;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object v1, v4, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 48
    .line 49
    iget-object v5, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->d:Lkotlin/jvm/functions/Function1;

    .line 50
    .line 51
    new-instance v6, Lcom/adguard/mobile/multikit/common/management/periodic_job/b$g;

    .line 52
    .line 53
    invoke-direct {v6, v4, v3}, Lcom/adguard/mobile/multikit/common/management/periodic_job/b$g;-><init>(Lkotlin/jvm/internal/F;Ljava/util/concurrent/CountDownLatch;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {v5, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    .line 59
    :try_start_1
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 60
    .line 61
    const-wide/16 v6, 0x9

    .line 62
    .line 63
    invoke-virtual {v3, v6, v7, v5}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    .line 64
    .line 65
    .line 66
    move-result v3
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    if-eqz v3, :cond_0

    .line 68
    .line 69
    :try_start_2
    iget-object v3, v4, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v3, Lcom/adguard/mobile/multikit/common/management/periodic_job/a;

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :catchall_0
    move-exception v0

    .line 75
    goto :goto_1

    .line 76
    :cond_0
    sget-object v3, Lcom/adguard/mobile/multikit/common/management/periodic_job/a$d;->a:Lcom/adguard/mobile/multikit/common/management/periodic_job/a$d;

    .line 77
    .line 78
    :goto_0
    iget-object v4, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->a:LO2/a;

    .line 79
    .line 80
    invoke-interface {v4}, LO2/a;->getTag()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    new-instance v5, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v0, "\' job has been finished with result: "

    .line 96
    .line 97
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-interface {v2, v0}, LF2/n;->debug(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    move-object v1, v3

    .line 111
    goto :goto_2

    .line 112
    :catch_0
    sget-object v3, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->j:LF2/n;

    .line 113
    .line 114
    iget-object v4, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->a:LO2/a;

    .line 115
    .line 116
    invoke-interface {v4}, LO2/a;->getTag()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    new-instance v5, Ljava/lang/StringBuilder;

    .line 121
    .line 122
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string v0, "\' job has been interrupted"

    .line 132
    .line 133
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-interface {v3, v0}, LF2/n;->info(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    sget-object v0, Lcom/adguard/mobile/multikit/common/management/periodic_job/a$b;->a:Lcom/adguard/mobile/multikit/common/management/periodic_job/a$b;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 144
    .line 145
    move-object v1, v0

    .line 146
    goto :goto_2

    .line 147
    :goto_1
    iget-object v3, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->a:LO2/a;

    .line 148
    .line 149
    invoke-interface {v3}, LO2/a;->getTag()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    new-instance v4, Ljava/lang/StringBuilder;

    .line 154
    .line 155
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 156
    .line 157
    .line 158
    const-string v5, "The error occurred while running a job with ID \'"

    .line 159
    .line 160
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    const-string v3, "\'"

    .line 167
    .line 168
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    invoke-interface {v2, v3, v0}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 176
    .line 177
    .line 178
    :goto_2
    return-object v1
.end method

.method public final e()Lm6/E;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/management/periodic_job/b;->c:LB6/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    sget-object v0, Lm6/E;->a:Lm6/E;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return-object v0
.end method
