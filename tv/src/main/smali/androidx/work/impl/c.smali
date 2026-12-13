.class public final synthetic Landroidx/work/impl/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/work/impl/Processor;

.field public final synthetic i:LW4/a;

.field public final synthetic j:Landroidx/work/impl/WorkerWrapper;


# direct methods
.method public synthetic constructor <init>(Landroidx/work/impl/Processor;LW4/a;Landroidx/work/impl/WorkerWrapper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/work/impl/c;->e:Landroidx/work/impl/Processor;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/work/impl/c;->i:LW4/a;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/work/impl/c;->j:Landroidx/work/impl/WorkerWrapper;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/work/impl/c;->e:Landroidx/work/impl/Processor;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/work/impl/c;->i:LW4/a;

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/work/impl/c;->j:Landroidx/work/impl/WorkerWrapper;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Landroidx/work/impl/Processor;->c(Landroidx/work/impl/Processor;LW4/a;Landroidx/work/impl/WorkerWrapper;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
