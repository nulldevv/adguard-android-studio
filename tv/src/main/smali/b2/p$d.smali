.class public final Lb2/p$d;
.super Lkotlin/jvm/internal/r;
.source "TvDialogPurchaseViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/p;->i()V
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
.field public final synthetic e:Lb2/p;


# direct methods
.method public constructor <init>(Lb2/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/p$d;->e:Lb2/p;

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
    invoke-virtual {p0}, Lb2/p$d;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lb2/p$d;->e:Lb2/p;

    invoke-static {v0}, Lb2/p;->a(Lb2/p;)Lp2/G;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Lb2/p$d;->e:Lb2/p;

    invoke-virtual {v0}, Lb2/p;->g()Lc4/h;

    move-result-object v0

    sget-object v1, Lb2/p$b$a;->a:Lb2/p$b$a;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 4
    iget-object v0, p0, Lb2/p$d;->e:Lb2/p;

    invoke-static {v0}, Lb2/p;->c(Lb2/p;)Lp2/K;

    move-result-object v0

    new-instance v1, Lb2/p$d$a;

    iget-object v2, p0, Lb2/p$d;->e:Lb2/p;

    invoke-direct {v1, v2}, Lb2/p$d$a;-><init>(Lb2/p;)V

    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    return-void
.end method
