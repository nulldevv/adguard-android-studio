.class public final LM2/t$e;
.super Lkotlin/jvm/internal/r;
.source "EventsManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM2/t;->b(LM2/b;)V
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

.field public final synthetic i:LM2/b;


# direct methods
.method public constructor <init>(LM2/t;LM2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM2/t$e;->e:LM2/t;

    .line 2
    .line 3
    iput-object p2, p0, LM2/t$e;->i:LM2/b;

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
    invoke-virtual {p0}, LM2/t$e;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LM2/t$e;->e:LM2/t;

    invoke-static {v0}, LM2/t;->e(LM2/t;)LM2/r;

    move-result-object v0

    invoke-interface {v0}, LM2/r;->h()Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    invoke-static {}, LM2/t;->d()LM2/t$b;

    move-result-object v0

    invoke-virtual {v0}, LM2/t$b;->a()LF2/n;

    move-result-object v0

    iget-object v1, p0, LM2/t$e;->i:LM2/b;

    invoke-virtual {v1}, LM2/b;->a()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Skip sending event with name="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", permission restricted by user"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, LF2/n;->debug(Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    iget-object v0, p0, LM2/t$e;->e:LM2/t;

    iget-object v1, p0, LM2/t$e;->i:LM2/b;

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, LM2/t;->c(LM2/t;LM2/b;LM2/g;)V

    return-void
.end method
