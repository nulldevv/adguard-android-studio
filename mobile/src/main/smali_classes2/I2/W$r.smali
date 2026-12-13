.class public final LI2/W$r;
.super Lkotlin/jvm/internal/r;
.source "QuickActionsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/W;->F(IZ)V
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
.field public final synthetic e:LI2/W;

.field public final synthetic i:I

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(LI2/W;IZ)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/W$r;->e:LI2/W;

    .line 2
    .line 3
    iput p2, p0, LI2/W$r;->i:I

    .line 4
    .line 5
    iput-boolean p3, p0, LI2/W$r;->j:Z

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/W$r;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LI2/W$r;->e:LI2/W;

    invoke-static {v0}, LI2/W;->g(LI2/W;)LH/x;

    move-result-object v0

    iget v1, p0, LI2/W$r;->i:I

    iget-boolean v2, p0, LI2/W$r;->j:Z

    invoke-interface {v0, v1, v2}, LH/x;->M6(IZ)Lm3/s;

    move-result-object v0

    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    .line 3
    iget-object v0, p0, LI2/W$r;->e:LI2/W;

    invoke-static {v0}, LI2/W;->g(LI2/W;)LH/x;

    move-result-object v0

    iget v1, p0, LI2/W$r;->i:I

    invoke-interface {v0, v1}, LH/x;->P7(I)V

    .line 4
    iget-object v0, p0, LI2/W$r;->e:LI2/W;

    invoke-static {v0}, LI2/W;->g(LI2/W;)LH/x;

    move-result-object v1

    invoke-interface {v1}, LH/x;->F8()Ljava/util/Map;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, LI2/W;->m(LI2/W;Ljava/util/Map;Z)V

    return-void
.end method
