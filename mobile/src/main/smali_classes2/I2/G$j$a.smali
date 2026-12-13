.class public final LI2/G$j$a;
.super Lkotlin/jvm/internal/r;
.source "HomeViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/G$j;->g(LI2/G$i;)V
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
.field public final synthetic e:LI2/G$j;

.field public final synthetic i:LI2/G$i;


# direct methods
.method public constructor <init>(LI2/G$j;LI2/G$i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/G$j$a;->e:LI2/G$j;

    .line 2
    .line 3
    iput-object p2, p0, LI2/G$j$a;->i:LI2/G$i;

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
    invoke-virtual {p0}, LI2/G$j$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LI2/G$j$a;->e:LI2/G$j;

    invoke-static {v0}, LI2/G$j;->b(LI2/G$j;)Lkotlin/jvm/functions/Function1;

    move-result-object v0

    iget-object v1, p0, LI2/G$j$a;->i:LI2/G$i;

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    iget-object v0, p0, LI2/G$j$a;->e:LI2/G$j;

    const/4 v1, 0x0

    invoke-static {v0, v1}, LI2/G$j;->d(LI2/G$j;Z)V

    .line 4
    iget-object v0, p0, LI2/G$j$a;->e:LI2/G$j;

    invoke-static {v0}, LI2/G$j;->a(LI2/G$j;)Ljava/util/LinkedList;

    move-result-object v0

    new-instance v2, LI2/G$j$a$a;

    iget-object v3, p0, LI2/G$j$a;->i:LI2/G$i;

    invoke-direct {v2, v3}, LI2/G$j$a$a;-><init>(LI2/G$i;)V

    invoke-static {v0, v2}, Lf7/q;->I(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Z

    .line 5
    iget-object v0, p0, LI2/G$j$a;->e:LI2/G$j;

    invoke-static {v0}, LI2/G$j;->c(LI2/G$j;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 6
    iget-object v0, p0, LI2/G$j$a;->e:LI2/G$j;

    invoke-static {v0, v1}, LI2/G$j;->e(LI2/G$j;Z)V

    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, p0, LI2/G$j$a;->e:LI2/G$j;

    invoke-static {v0}, LI2/G$j;->f(LI2/G$j;)V

    :goto_0
    return-void
.end method
