.class public final LM2/t$g;
.super Lkotlin/jvm/internal/r;
.source "EventsManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM2/t;->a()V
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
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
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
.field public final synthetic e:LM2/t;


# direct methods
.method public constructor <init>(LM2/t;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM2/t$g;->e:LM2/t;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LM2/t$g;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LM2/t$g;->e:LM2/t;

    const/4 v1, 0x1

    invoke-static {v0, v1}, LM2/t;->l(LM2/t;Z)LM2/t$c;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v1, p0, LM2/t$g;->e:LM2/t;

    invoke-static {v1}, LM2/t;->k(LM2/t;)Lp2/K;

    move-result-object v1

    new-instance v2, LM2/t$g$a;

    iget-object v3, p0, LM2/t$g;->e:LM2/t;

    invoke-direct {v2, v3, v0}, LM2/t$g$a;-><init>(LM2/t;LM2/t$c;)V

    invoke-interface {v1, v2}, Lp2/O;->a(LB6/a;)V

    return-void
.end method
