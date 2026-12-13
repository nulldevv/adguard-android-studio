.class public final Lb2/w$e;
.super Lkotlin/jvm/internal/r;
.source "TvHomeViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/w;->q(LN0/i;)V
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
.field public final synthetic e:LN0/i;

.field public final synthetic i:Lb2/w;


# direct methods
.method public constructor <init>(LN0/i;Lb2/w;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/w$e;->e:LN0/i;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/w$e;->i:Lb2/w;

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
    invoke-virtual {p0}, Lb2/w$e;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    invoke-static {}, Lb2/w;->c()LF2/a;

    move-result-object v0

    iget-object v1, p0, Lb2/w$e;->e:LN0/i;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "The protection state info received: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LF2/a;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lb2/w$e;->i:Lb2/w;

    invoke-static {v0}, Lb2/w;->e(Lb2/w;)Ly4/a;

    move-result-object v0

    iget-object v1, p0, Lb2/w$e;->e:LN0/i;

    invoke-virtual {v0, v1}, Ly4/a;->b(Ljava/lang/Object;)V

    .line 4
    iget-object v0, p0, Lb2/w$e;->i:Lb2/w;

    invoke-virtual {v0}, Lb2/w;->m()Lc4/h;

    move-result-object v0

    iget-object v1, p0, Lb2/w$e;->i:Lb2/w;

    invoke-static {v1}, Lb2/w;->e(Lb2/w;)Ly4/a;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
