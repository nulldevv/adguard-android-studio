.class public final Lb2/D$b;
.super Lkotlin/jvm/internal/r;
.source "TvResetLicenseViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/D;->c()V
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
.field public final synthetic e:Lb2/D;


# direct methods
.method public constructor <init>(Lb2/D;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/D$b;->e:Lb2/D;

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
    invoke-virtual {p0}, Lb2/D$b;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lb2/D$b;->e:Lb2/D;

    invoke-static {v0}, Lb2/D;->a(Lb2/D;)LE0/a;

    move-result-object v0

    invoke-interface {v0}, LE0/a;->L1()LH0/i;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lb2/D$b;->e:Lb2/D;

    invoke-static {v1}, Lb2/D;->a(Lb2/D;)LE0/a;

    move-result-object v1

    invoke-interface {v1}, LE0/a;->B0()LH0/i;

    move-result-object v1

    .line 4
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lb2/D$b;->e:Lb2/D;

    invoke-virtual {v0}, Lb2/D;->b()Lc4/h;

    move-result-object v0

    new-instance v1, Lb2/D$a;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Lb2/D$a;-><init>(Z)V

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
