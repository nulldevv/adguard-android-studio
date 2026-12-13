.class public final LI2/i$j;
.super Lkotlin/jvm/internal/r;
.source "AppDetailsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/i;->q(I)V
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
.field public final synthetic e:LI2/i;

.field public final synthetic i:I


# direct methods
.method public constructor <init>(LI2/i;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/i$j;->e:LI2/i;

    .line 2
    .line 3
    iput p2, p0, LI2/i$j;->i:I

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
    invoke-virtual {p0}, LI2/i$j;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, LI2/i$j;->e:LI2/i;

    invoke-static {v0}, LI2/i;->f(LI2/i;)LJ/i;

    move-result-object v1

    invoke-interface {v1}, LJ/i;->m4()LJ/h;

    move-result-object v1

    invoke-static {v0, v1}, LI2/i;->k(LI2/i;LJ/h;)V

    .line 3
    iget-object v0, p0, LI2/i$j;->e:LI2/i;

    iget v1, p0, LI2/i$j;->i:I

    invoke-static {v0, v1}, LI2/i;->j(LI2/i;I)V

    .line 4
    iget-object v0, p0, LI2/i$j;->e:LI2/i;

    iget v1, p0, LI2/i$j;->i:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v0, v1}, LI2/i;->l(LI2/i;Ljava/lang/Integer;)V

    return-void
.end method
