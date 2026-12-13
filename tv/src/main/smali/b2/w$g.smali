.class public final Lb2/w$g;
.super Lkotlin/jvm/internal/r;
.source "TvHomeViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/w;->s()V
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
.field public final synthetic e:Lb2/w;


# direct methods
.method public constructor <init>(Lb2/w;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/w$g;->e:Lb2/w;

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
    invoke-virtual {p0}, Lb2/w$g;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, Lb2/w$g;->e:Lb2/w;

    invoke-static {v0}, Lb2/w;->h(Lb2/w;)Ld1/c;

    move-result-object v0

    invoke-interface {v0}, Ld1/c;->A1()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Lb2/w$g;->e:Lb2/w;

    invoke-static {v0}, Lb2/w;->b(Lb2/w;)Li0/c;

    move-result-object v0

    invoke-interface {v0}, Li0/c;->x1()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    .line 4
    :cond_1
    sget-object v0, Li0/b;->a:Li0/b$c;

    iget-object v1, p0, Lb2/w$g;->e:Lb2/w;

    invoke-static {v1}, Lb2/w;->b(Lb2/w;)Li0/c;

    move-result-object v1

    invoke-interface {v1}, Li0/c;->D0()Lj2/d;

    move-result-object v1

    invoke-virtual {v0, v1}, Li0/b$c;->a(Lj2/d;)Li0/b;

    move-result-object v0

    .line 5
    sget-object v1, Li0/b$a;->b:Li0/b$a;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v0, p0, Lb2/w$g;->e:Lb2/w;

    invoke-virtual {v0}, Lb2/w;->p()Lc4/h;

    move-result-object v0

    sget-object v1, Lb2/w$d$a;->a:Lb2/w$d$a;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    goto :goto_0

    .line 6
    :cond_2
    sget-object v1, Li0/b$f;->b:Li0/b$f;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Lb2/w$g;->e:Lb2/w;

    invoke-virtual {v0}, Lb2/w;->p()Lc4/h;

    move-result-object v0

    sget-object v1, Lb2/w$d$b;->a:Lb2/w$d$b;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    :cond_3
    :goto_0
    return-void
.end method
