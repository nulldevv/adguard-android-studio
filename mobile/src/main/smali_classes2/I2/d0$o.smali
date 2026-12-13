.class public final LI2/d0$o;
.super Lkotlin/jvm/internal/r;
.source "UpdatesViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/d0;->O()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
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
.field public final synthetic e:LI2/d0;


# direct methods
.method public constructor <init>(LI2/d0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/d0$o;->e:LI2/d0;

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
    invoke-virtual {p0}, LI2/d0$o;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LI2/d0$o;->e:LI2/d0;

    invoke-virtual {v0}, LI2/d0;->r()Lx/a;

    move-result-object v0

    invoke-interface {v0}, Lx/a;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, LI2/d0$o;->e:LI2/d0;

    invoke-virtual {v0}, LI2/d0;->B()Lg5/l;

    move-result-object v0

    sget-object v1, LI2/d0$g$b;->a:LI2/d0$g$b;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void

    .line 4
    :cond_0
    iget-object v0, p0, LI2/d0$o;->e:LI2/d0;

    invoke-virtual {v0}, LI2/d0;->z()LK0/a;

    move-result-object v0

    const/4 v1, 0x3

    const/4 v2, 0x0

    invoke-static {v0, v2, v2, v1, v2}, LK0/a$b;->a(LK0/a;LK0/a$a;LK0/a$e;ILjava/lang/Object;)LN0/k;

    move-result-object v0

    invoke-static {v0}, LM0/a;->a(LN0/k;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LI2/d0$o;->e:LI2/d0;

    invoke-virtual {v0}, LI2/d0;->w()Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->j3()Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    .line 5
    :cond_1
    iget-object v0, p0, LI2/d0$o;->e:LI2/d0;

    sget-object v1, LI2/d0$i;->Safebrowsing:LI2/d0$i;

    invoke-static {v0, v1}, LI2/d0;->k(LI2/d0;LI2/d0$i;)V

    .line 6
    iget-object v0, p0, LI2/d0$o;->e:LI2/d0;

    invoke-virtual {v0}, LI2/d0;->D()Lk1/d;

    move-result-object v0

    new-instance v1, LI2/d0$o$a;

    iget-object v2, p0, LI2/d0$o;->e:LI2/d0;

    invoke-direct {v1, v2}, LI2/d0$o$a;-><init>(LI2/d0;)V

    const-string v2, "safebrowsing"

    invoke-virtual {v0, v2, v1}, LM3/c;->c(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    return-void

    .line 7
    :cond_2
    :goto_0
    iget-object v0, p0, LI2/d0$o;->e:LI2/d0;

    invoke-virtual {v0}, LI2/d0;->B()Lg5/l;

    move-result-object v0

    sget-object v1, LI2/d0$g$d;->a:LI2/d0$g$d;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
