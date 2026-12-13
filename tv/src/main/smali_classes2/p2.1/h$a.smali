.class public final Lp2/h$a;
.super Lkotlin/jvm/internal/r;
.source "ChannelReceiver.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp2/h;->c(J[Ljava/lang/Object;ZZLkotlin/jvm/functions/Function1;LB6/a;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "TT;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0006\u001a\u00020\u0003\"\u0008\u0008\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "",
        "T",
        "data",
        "Lm6/E;",
        "invoke",
        "(Ljava/lang/Object;)V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lp2/j;

.field public final synthetic i:Lp2/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp2/h<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic j:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "TT;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Lkotlin/jvm/internal/D;


# direct methods
.method public constructor <init>(Lp2/j;Lp2/h;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/D;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp2/j;",
            "Lp2/h<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/jvm/internal/D;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lp2/h$a;->e:Lp2/j;

    .line 2
    .line 3
    iput-object p2, p0, Lp2/h$a;->i:Lp2/h;

    .line 4
    .line 5
    iput-object p3, p0, Lp2/h$a;->j:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    iput-object p4, p0, Lp2/h$a;->k:Lkotlin/jvm/internal/D;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lp2/h$a;->invoke(Ljava/lang/Object;)V

    sget-object p1, Lm6/E;->a:Lm6/E;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lp2/h$a;->e:Lp2/j;

    invoke-virtual {v0}, Lp2/j;->d()I

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Lp2/h$a;->i:Lp2/h;

    iget-object v1, p0, Lp2/h$a;->j:Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, Lp2/h$a;->k:Lkotlin/jvm/internal/D;

    iget-object v3, p0, Lp2/h$a;->e:Lp2/j;

    .line 4
    monitor-enter v0

    if-eqz v1, :cond_2

    .line 5
    :try_start_0
    iget-boolean v4, v2, Lkotlin/jvm/internal/D;->e:Z

    if-nez v4, :cond_1

    const/4 v4, 0x1

    .line 6
    iput-boolean v4, v2, Lkotlin/jvm/internal/D;->e:Z

    .line 7
    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_3

    invoke-virtual {v3}, Lp2/j;->c()V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 8
    :cond_1
    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_3

    .line 9
    invoke-static {v0, p1}, Lp2/h;->a(Lp2/h;Ljava/lang/Object;)V

    .line 10
    invoke-virtual {v3}, Lp2/j;->c()V

    goto :goto_0

    .line 11
    :cond_2
    invoke-static {v0, p1}, Lp2/h;->a(Lp2/h;Ljava/lang/Object;)V

    .line 12
    invoke-virtual {v3}, Lp2/j;->c()V

    .line 13
    :cond_3
    :goto_0
    sget-object p1, Lm6/E;->a:Lm6/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0

    throw p1
.end method
