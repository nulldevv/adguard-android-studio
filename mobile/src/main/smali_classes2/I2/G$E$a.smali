.class public final LI2/G$E$a;
.super Lkotlin/jvm/internal/r;
.source "HomeViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/G$E;->invoke()V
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
    iput-object p1, p0, LI2/G$E$a;->e:LI2/G;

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
    .locals 5

    .line 2
    iget-object v0, p0, LI2/G$E$a;->e:LI2/G;

    invoke-static {v0}, LI2/G;->o(LI2/G;)LN0/k;

    move-result-object v0

    invoke-static {v0}, LM0/a;->a(LN0/k;)Z

    move-result v0

    .line 3
    iget-object v1, p0, LI2/G$E$a;->e:LI2/G;

    invoke-static {v1}, LI2/G;->p(LI2/G;)LG0/c;

    move-result-object v1

    invoke-virtual {v1}, LG0/c;->I()Z

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_0

    iget-object v1, p0, LI2/G$E$a;->e:LI2/G;

    invoke-static {v1}, LI2/G;->p(LI2/G;)LG0/c;

    move-result-object v1

    invoke-virtual {v1}, LG0/c;->L()Z

    move-result v1

    if-eqz v1, :cond_0

    move v1, v3

    goto :goto_0

    :cond_0
    move v1, v2

    .line 4
    :goto_0
    iget-object v4, p0, LI2/G$E$a;->e:LI2/G;

    invoke-static {v4}, LI2/G;->w(LI2/G;)Lj1/c;

    move-result-object v4

    invoke-interface {v4}, Lj1/c;->i()Z

    move-result v4

    if-eqz v4, :cond_2

    .line 5
    iget-object v4, p0, LI2/G$E$a;->e:LI2/G;

    invoke-virtual {v4}, LI2/G;->W()Z

    move-result v4

    if-nez v4, :cond_1

    if-eqz v0, :cond_2

    :cond_1
    if-nez v1, :cond_2

    .line 6
    iget-object v0, p0, LI2/G$E$a;->e:LI2/G;

    invoke-static {v0}, LI2/G;->w(LI2/G;)Lj1/c;

    move-result-object v0

    invoke-interface {v0}, Lj1/c;->I3()Z

    move-result v0

    if-nez v0, :cond_2

    .line 7
    iget-object v0, p0, LI2/G$E$a;->e:LI2/G;

    invoke-virtual {v0}, LI2/G;->Y()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 8
    iget-object v0, p0, LI2/G$E$a;->e:LI2/G;

    invoke-static {v0}, LI2/G;->c(LI2/G;)Z

    move-result v0

    if-eqz v0, :cond_2

    move v2, v3

    :cond_2
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/G$E$a;->invoke()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
