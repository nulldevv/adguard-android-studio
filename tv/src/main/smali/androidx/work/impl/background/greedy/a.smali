.class public final synthetic Landroidx/work/impl/background/greedy/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/work/impl/background/greedy/TimeLimiter;

.field public final synthetic i:Landroidx/work/impl/StartStopToken;


# direct methods
.method public synthetic constructor <init>(Landroidx/work/impl/background/greedy/TimeLimiter;Landroidx/work/impl/StartStopToken;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/work/impl/background/greedy/a;->e:Landroidx/work/impl/background/greedy/TimeLimiter;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/work/impl/background/greedy/a;->i:Landroidx/work/impl/StartStopToken;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/work/impl/background/greedy/a;->e:Landroidx/work/impl/background/greedy/TimeLimiter;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/work/impl/background/greedy/a;->i:Landroidx/work/impl/StartStopToken;

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroidx/work/impl/background/greedy/TimeLimiter;->a(Landroidx/work/impl/background/greedy/TimeLimiter;Landroidx/work/impl/StartStopToken;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
