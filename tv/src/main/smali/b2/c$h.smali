.class public final Lb2/c$h;
.super Lkotlin/jvm/internal/r;
.source "TvAdGuardVpnViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/c;->n()V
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
.field public final synthetic e:Lb2/c;


# direct methods
.method public constructor <init>(Lb2/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/c$h;->e:Lb2/c;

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
    invoke-virtual {p0}, Lb2/c$h;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    sget-object v0, Li0/b;->a:Li0/b$c;

    iget-object v1, p0, Lb2/c$h;->e:Lb2/c;

    invoke-static {v1}, Lb2/c;->a(Lb2/c;)Li0/c;

    move-result-object v1

    invoke-interface {v1}, Li0/c;->D0()Lj2/d;

    move-result-object v1

    invoke-virtual {v0, v1}, Li0/b$c;->a(Lj2/d;)Li0/b;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lb2/c$h;->e:Lb2/c;

    invoke-static {v1, v0}, Lb2/c;->e(Lb2/c;Li0/b;)V

    .line 4
    iget-object v1, p0, Lb2/c$h;->e:Lb2/c;

    invoke-virtual {v1}, Lb2/c;->h()Lc4/h;

    move-result-object v1

    iget-object v2, p0, Lb2/c$h;->e:Lb2/c;

    invoke-static {v2, v0}, Lb2/c;->g(Lb2/c;Li0/b;)Lb2/c$c;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 5
    iget-object v1, p0, Lb2/c$h;->e:Lb2/c;

    invoke-static {v1}, Lb2/c;->c(Lb2/c;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    .line 6
    :cond_0
    iget-object v1, p0, Lb2/c$h;->e:Lb2/c;

    const/4 v2, 0x1

    invoke-static {v1, v2}, Lb2/c;->f(Lb2/c;Z)V

    .line 7
    sget-object v1, Li0/b$a;->b:Li0/b$a;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v0, p0, Lb2/c$h;->e:Lb2/c;

    invoke-virtual {v0}, Lb2/c;->i()Lc4/h;

    move-result-object v0

    sget-object v1, Lb2/c$e$e;->a:Lb2/c$e$e;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    goto :goto_0

    .line 8
    :cond_1
    sget-object v1, Li0/b$f;->b:Li0/b$f;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lb2/c$h;->e:Lb2/c;

    invoke-virtual {v0}, Lb2/c;->i()Lc4/h;

    move-result-object v0

    sget-object v1, Lb2/c$e$f;->a:Lb2/c$e$f;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    :cond_2
    :goto_0
    return-void
.end method
