.class public final LI2/G$x$a;
.super Lkotlin/jvm/internal/r;
.source "HomeViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/G$x;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "<anonymous>",
        "",
        "invoke",
        "()Ljava/lang/Boolean;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final synthetic e:LI2/G;


# direct methods
.method public constructor <init>(LI2/G;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/G$x$a;->e:LI2/G;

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
.method public final invoke()Ljava/lang/Boolean;
    .locals 2

    .line 2
    iget-object v0, p0, LI2/G$x$a;->e:LI2/G;

    invoke-static {v0}, LI2/G;->s(LI2/G;)LC5/a;

    move-result-object v0

    invoke-virtual {v0}, LC5/a;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/G$m;

    invoke-virtual {v0}, LI2/G$m;->c()LT0/i;

    move-result-object v0

    invoke-virtual {v0}, LT0/i;->f()LT0/i$d;

    move-result-object v0

    sget-object v1, LT0/i$d;->Started:LT0/i$d;

    if-ne v0, v1, :cond_0

    .line 3
    iget-object v0, p0, LI2/G$x$a;->e:LI2/G;

    invoke-virtual {v0}, LI2/G;->Y()Z

    move-result v0

    if-nez v0, :cond_0

    .line 4
    iget-object v0, p0, LI2/G$x$a;->e:LI2/G;

    invoke-static {v0}, LI2/G;->c(LI2/G;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/G$x$a;->invoke()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
