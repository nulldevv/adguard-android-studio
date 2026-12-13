.class public final LI2/e$f;
.super Lkotlin/jvm/internal/r;
.source "AdGuardVPNIntegrationViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/e;->o(Z)V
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
.field public final synthetic e:LI2/e;

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(LI2/e;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/e$f;->e:LI2/e;

    .line 2
    .line 3
    iput-boolean p2, p0, LI2/e$f;->i:Z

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
    invoke-virtual {p0}, LI2/e$f;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, LI2/e$f;->e:LI2/e;

    invoke-static {v0}, LI2/e;->d(LI2/e;)Ln0/b;

    move-result-object v0

    iget-boolean v1, p0, LI2/e$f;->i:Z

    invoke-interface {v0, v1}, Ln0/b;->p4(Z)V

    .line 3
    iget-boolean v0, p0, LI2/e$f;->i:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LI2/e$f;->e:LI2/e;

    invoke-static {v0}, LI2/e;->g(LI2/e;)Lj1/c;

    move-result-object v0

    invoke-interface {v0}, Lj1/c;->l0()Z

    move-result v0

    if-nez v0, :cond_0

    .line 4
    iget-object v0, p0, LI2/e$f;->e:LI2/e;

    invoke-static {v0}, LI2/e;->g(LI2/e;)Lj1/c;

    move-result-object v0

    const/4 v1, 0x1

    invoke-interface {v0, v1}, Lj1/c;->ha(Z)V

    .line 5
    :cond_0
    iget-object v0, p0, LI2/e$f;->e:LI2/e;

    invoke-virtual {v0}, LI2/e;->n()V

    return-void
.end method
