.class public final LI2/G$x;
.super Lkotlin/jvm/internal/r;
.source "HomeViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/G;->i0(LT0/i;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/G$x$b;
    }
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
.field public final synthetic e:LT0/i;

.field public final synthetic i:LI2/G;


# direct methods
.method public constructor <init>(LT0/i;LI2/G;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/G$x;->e:LT0/i;

    .line 2
    .line 3
    iput-object p2, p0, LI2/G$x;->i:LI2/G;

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
    invoke-virtual {p0}, LI2/G$x;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    invoke-static {}, LI2/G;->m()LC3/a;

    move-result-object v0

    iget-object v1, p0, LI2/G$x;->e:LT0/i;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "The protection state info received: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, LI2/G$x;->i:LI2/G;

    invoke-static {v0}, LI2/G;->s(LI2/G;)LC5/a;

    move-result-object v0

    new-instance v1, LI2/G$m;

    .line 4
    iget-object v2, p0, LI2/G$x;->e:LT0/i;

    .line 5
    invoke-virtual {v2}, LT0/i;->f()LT0/i$d;

    move-result-object v3

    sget-object v4, LI2/G$x$b;->a:[I

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v3, v4, v3

    const/4 v4, 0x1

    if-ne v3, v4, :cond_0

    .line 6
    sget-object v3, LI2/G$f$c;->a:LI2/G$f$c;

    goto :goto_0

    .line 7
    :cond_0
    sget-object v3, LI2/G$f$a;->a:LI2/G$f$a;

    .line 8
    :goto_0
    iget-object v4, p0, LI2/G$x;->i:LI2/G;

    invoke-static {v4}, LI2/G;->s(LI2/G;)LC5/a;

    move-result-object v4

    invoke-virtual {v4}, LC5/a;->a()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LI2/G$m;

    invoke-virtual {v4}, LI2/G$m;->d()LI2/G$o;

    move-result-object v4

    .line 9
    iget-object v5, p0, LI2/G$x;->i:LI2/G;

    invoke-static {v5}, LI2/G;->s(LI2/G;)LC5/a;

    move-result-object v5

    invoke-virtual {v5}, LC5/a;->a()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LI2/G$m;

    invoke-virtual {v5}, LI2/G$m;->b()Z

    move-result v5

    .line 10
    invoke-direct {v1, v2, v3, v4, v5}, LI2/G$m;-><init>(LT0/i;LI2/G$f;LI2/G$o;Z)V

    invoke-virtual {v0, v1}, LC5/a;->b(Ljava/lang/Object;)V

    .line 11
    iget-object v0, p0, LI2/G$x;->i:LI2/G;

    invoke-virtual {v0}, LI2/G;->a0()LI2/G$j;

    move-result-object v0

    new-instance v1, LI2/G$i$c;

    new-instance v2, LI2/G$x$a;

    iget-object v3, p0, LI2/G$x;->i:LI2/G;

    invoke-direct {v2, v3}, LI2/G$x$a;-><init>(LI2/G;)V

    invoke-direct {v1, v2}, LI2/G$i$c;-><init>(Lt7/a;)V

    invoke-virtual {v0, v1}, LI2/G$j;->k(LI2/G$i;)V

    .line 12
    iget-object v0, p0, LI2/G$x;->i:LI2/G;

    invoke-virtual {v0}, LI2/G;->X()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LI2/G$x;->i:LI2/G;

    invoke-static {v1}, LI2/G;->s(LI2/G;)LC5/a;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
