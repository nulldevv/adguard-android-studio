.class public final Lb2/t$f;
.super Lkotlin/jvm/internal/r;
.source "TvDialogUpdatesViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/t;->j()V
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
.field public final synthetic e:Lb2/t;


# direct methods
.method public constructor <init>(Lb2/t;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/t$f;->e:Lb2/t;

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
    invoke-virtual {p0}, Lb2/t$f;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, Lb2/t$f;->e:Lb2/t;

    invoke-static {v0}, Lb2/t;->c(Lb2/t;)Lb2/t$a;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lb2/t$f;->e:Lb2/t;

    invoke-static {v1}, Lb2/t;->e(Lb2/t;)Lb2/t$c;

    move-result-object v1

    .line 4
    iget-object v2, p0, Lb2/t$f;->e:Lb2/t;

    invoke-static {v2}, Lb2/t;->f(Lb2/t;)Lb2/t$d;

    move-result-object v2

    .line 5
    iget-object v3, p0, Lb2/t$f;->e:Lb2/t;

    invoke-static {v3}, Lb2/t;->d(Lb2/t;)Lb2/t$b;

    move-result-object v3

    .line 6
    iget-object v4, p0, Lb2/t$f;->e:Lb2/t;

    invoke-static {v4}, Lb2/t;->b(Lb2/t;)Ly4/b;

    move-result-object v4

    new-instance v5, Lb2/t$e;

    invoke-direct {v5, v0, v1, v2, v3}, Lb2/t$e;-><init>(Lb2/t$a;Lb2/t$c;Lb2/t$d;Lb2/t$b;)V

    invoke-virtual {v4, v5}, Ly4/b;->d(Ljava/lang/Object;)V

    .line 7
    iget-object v0, p0, Lb2/t$f;->e:Lb2/t;

    invoke-virtual {v0}, Lb2/t;->h()Lc4/h;

    move-result-object v0

    iget-object v1, p0, Lb2/t$f;->e:Lb2/t;

    invoke-static {v1}, Lb2/t;->b(Lb2/t;)Ly4/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
