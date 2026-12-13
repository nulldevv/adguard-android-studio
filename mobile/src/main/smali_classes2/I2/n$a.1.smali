.class public final LI2/n$a;
.super Lkotlin/jvm/internal/r;
.source "BackgroundWorkStoryViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/n;->d(Z)Lm3/H;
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
.field public final synthetic e:LI2/n;

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(LI2/n;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/n$a;->e:LI2/n;

    .line 2
    .line 3
    iput-boolean p2, p0, LI2/n$a;->i:Z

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
    invoke-virtual {p0}, LI2/n$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LI2/n$a;->e:LI2/n;

    invoke-static {v0}, LI2/n;->c(LI2/n;)Lo/a;

    move-result-object v0

    invoke-interface {v0}, Lo/a;->b()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-boolean v0, p0, LI2/n$a;->i:Z

    if-eqz v0, :cond_1

    .line 4
    iget-object v0, p0, LI2/n$a;->e:LI2/n;

    sget-object v1, Lz/d;->BackgroundServiceAllowed:Lz/d;

    sget-object v2, Lz/e;->StayAlwaysProtectedStory:Lz/e;

    invoke-virtual {v0, v1, v2}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 5
    :cond_1
    iget-object v0, p0, LI2/n$a;->e:LI2/n;

    invoke-virtual {v0}, LI2/n;->e()Lg5/l;

    move-result-object v0

    sget-object v1, Le7/E;->a:Le7/E;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
