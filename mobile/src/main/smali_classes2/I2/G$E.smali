.class public final LI2/G$E;
.super Lkotlin/jvm/internal/r;
.source "HomeViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/G;->s0()V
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
.field public final synthetic e:LI2/G;


# direct methods
.method public constructor <init>(LI2/G;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/G$E;->e:LI2/G;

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
    invoke-virtual {p0}, LI2/G$E;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LI2/G$E;->e:LI2/G;

    invoke-static {v0}, LI2/G;->w(LI2/G;)Lj1/c;

    move-result-object v0

    invoke-interface {v0}, Lj1/c;->i()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, LI2/G$E;->e:LI2/G;

    invoke-virtual {v0}, LI2/G;->a0()LI2/G$j;

    move-result-object v0

    .line 4
    new-instance v1, LI2/G$i$b;

    .line 5
    new-instance v2, LI2/G$E$a;

    iget-object v3, p0, LI2/G$E;->e:LI2/G;

    invoke-direct {v2, v3}, LI2/G$E$a;-><init>(LI2/G;)V

    .line 6
    invoke-direct {v1, v2}, LI2/G$i$b;-><init>(Lt7/a;)V

    .line 7
    invoke-virtual {v0, v1}, LI2/G$j;->k(LI2/G$i;)V

    return-void
.end method
