.class public final Lb2/u$a;
.super Lkotlin/jvm/internal/r;
.source "TvDialogUpgradeLicenseViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/u;->f()V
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
.field public final synthetic e:Lb2/u;


# direct methods
.method public constructor <init>(Lb2/u;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/u$a;->e:Lb2/u;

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
    invoke-virtual {p0}, Lb2/u$a;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lb2/u$a;->e:Lb2/u;

    invoke-static {v0}, Lb2/u;->b(Lb2/u;)LE0/a;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x3

    invoke-static {v0, v1, v1, v2, v1}, LE0/a$b;->a(LE0/a;LE0/a$a;LE0/a$e;ILjava/lang/Object;)LH0/i;

    move-result-object v0

    .line 3
    instance-of v1, v0, LH0/i$e;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lb2/u$a;->e:Lb2/u;

    invoke-static {v1}, Lb2/u;->a(Lb2/u;)Ly4/b;

    move-result-object v1

    check-cast v0, LH0/i$e;

    invoke-virtual {v0}, LH0/i$e;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ly4/b;->d(Ljava/lang/Object;)V

    goto :goto_0

    .line 4
    :cond_0
    instance-of v1, v0, LH0/i$n;

    if-eqz v1, :cond_1

    iget-object v1, p0, Lb2/u$a;->e:Lb2/u;

    invoke-static {v1}, Lb2/u;->a(Lb2/u;)Ly4/b;

    move-result-object v1

    check-cast v0, LH0/i$n;

    invoke-virtual {v0}, LH0/i$n;->c()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ly4/b;->d(Ljava/lang/Object;)V

    goto :goto_0

    .line 5
    :cond_1
    instance-of v1, v0, LH0/i$o;

    if-eqz v1, :cond_2

    iget-object v1, p0, Lb2/u$a;->e:Lb2/u;

    invoke-static {v1}, Lb2/u;->a(Lb2/u;)Ly4/b;

    move-result-object v1

    check-cast v0, LH0/i$o;

    invoke-virtual {v0}, LH0/i$o;->c()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ly4/b;->d(Ljava/lang/Object;)V

    goto :goto_0

    .line 6
    :cond_2
    instance-of v1, v0, LH0/i$p;

    if-eqz v1, :cond_3

    iget-object v1, p0, Lb2/u$a;->e:Lb2/u;

    invoke-static {v1}, Lb2/u;->a(Lb2/u;)Ly4/b;

    move-result-object v1

    check-cast v0, LH0/i$p;

    invoke-virtual {v0}, LH0/i$p;->b()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ly4/b;->d(Ljava/lang/Object;)V

    .line 7
    :cond_3
    :goto_0
    iget-object v0, p0, Lb2/u$a;->e:Lb2/u;

    invoke-virtual {v0}, Lb2/u;->e()Lc4/h;

    move-result-object v0

    iget-object v1, p0, Lb2/u$a;->e:Lb2/u;

    invoke-static {v1}, Lb2/u;->a(Lb2/u;)Ly4/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
