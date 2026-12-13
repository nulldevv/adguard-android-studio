.class public final Lp2/h$b;
.super Lkotlin/jvm/internal/r;
.source "ChannelReceiver.kt"

# interfaces
.implements LB6/a;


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
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u0002\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "T",
        "Lm6/E;",
        "invoke",
        "()V",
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
.field public final synthetic e:LB6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB6/a<",
            "Lm6/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lp2/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp2/h<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LB6/a;Lp2/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB6/a<",
            "Lm6/E;",
            ">;",
            "Lp2/h<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lp2/h$b;->e:LB6/a;

    .line 2
    .line 3
    iput-object p2, p0, Lp2/h$b;->i:Lp2/h;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lp2/h$b;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    :try_start_0
    iget-object v0, p0, Lp2/h$b;->e:LB6/a;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 3
    iget-object v1, p0, Lp2/h$b;->i:Lp2/h;

    invoke-static {v1, v0}, Lp2/h;->b(Lp2/h;Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    return-void
.end method
