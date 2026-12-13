.class public final Lb2/l$c;
.super Lkotlin/jvm/internal/r;
.source "TvDialogAllowlistViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/l;->h()V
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
.field public final synthetic e:Lb2/l;


# direct methods
.method public constructor <init>(Lb2/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/l$c;->e:Lb2/l;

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
    invoke-virtual {p0}, Lb2/l$c;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lb2/l$c;->e:Lb2/l;

    invoke-static {v0}, Lb2/l;->b(Lb2/l;)Ly4/b;

    move-result-object v0

    new-instance v1, Lb2/l$b;

    iget-object v2, p0, Lb2/l$c;->e:Lb2/l;

    invoke-static {v2}, Lb2/l;->a(Lb2/l;)Ljava/util/List;

    move-result-object v2

    iget-object v3, p0, Lb2/l$c;->e:Lb2/l;

    invoke-static {v3}, Lb2/l;->c(Lb2/l;)Ljava/util/List;

    move-result-object v3

    invoke-direct {v1, v2, v3}, Lb2/l$b;-><init>(Ljava/util/List;Ljava/util/List;)V

    invoke-virtual {v0, v1}, Ly4/b;->d(Ljava/lang/Object;)V

    .line 3
    iget-object v0, p0, Lb2/l$c;->e:Lb2/l;

    invoke-virtual {v0}, Lb2/l;->f()Lc4/h;

    move-result-object v0

    iget-object v1, p0, Lb2/l$c;->e:Lb2/l;

    invoke-static {v1}, Lb2/l;->b(Lb2/l;)Ly4/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
