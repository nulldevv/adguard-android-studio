.class public final LL2/b$c;
.super Lkotlin/jvm/internal/r;
.source "DnsCustomServerDetailsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL2/b;->d(LI3/b;)V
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
.field public final synthetic e:LL2/b;

.field public final synthetic i:LI3/b;


# direct methods
.method public constructor <init>(LL2/b;LI3/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL2/b$c;->e:LL2/b;

    .line 2
    .line 3
    iput-object p2, p0, LL2/b$c;->i:LI3/b;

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
    invoke-virtual {p0}, LL2/b$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LL2/b$c;->e:LL2/b;

    invoke-static {v0}, LL2/b;->b(LL2/b;)Ly/c;

    move-result-object v0

    iget-object v1, p0, LL2/b$c;->i:LI3/b;

    invoke-interface {v0, v1}, Ly/c;->r8(LI3/b;)LI3/b;

    move-result-object v0

    .line 3
    iget-object v1, p0, LL2/b$c;->e:LL2/b;

    invoke-static {v1}, LL2/b;->a(LL2/b;)LC5/b;

    move-result-object v1

    if-eqz v0, :cond_0

    .line 4
    new-instance v2, LL2/b$b$d;

    invoke-direct {v2, v0}, LL2/b$b$d;-><init>(LI3/b;)V

    goto :goto_0

    .line 5
    :cond_0
    new-instance v2, LL2/b$b$c;

    iget-object v0, p0, LL2/b$c;->i:LI3/b;

    invoke-direct {v2, v0}, LL2/b$b$c;-><init>(LI3/b;)V

    .line 6
    :goto_0
    invoke-virtual {v1, v2}, LC5/b;->e(Ljava/lang/Object;)V

    .line 7
    iget-object v0, p0, LL2/b$c;->e:LL2/b;

    invoke-virtual {v0}, LL2/b;->e()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LL2/b$c;->e:LL2/b;

    invoke-static {v1}, LL2/b;->a(LL2/b;)LC5/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
