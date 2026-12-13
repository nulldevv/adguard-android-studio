.class public final LI2/h$f;
.super Lkotlin/jvm/internal/r;
.source "AnnoyanceBlockingViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/h;->l(Lp1/d;Z)V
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
.field public final synthetic e:LI2/h;

.field public final synthetic i:Lp1/d;

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(LI2/h;Lp1/d;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/h$f;->e:LI2/h;

    .line 2
    .line 3
    iput-object p2, p0, LI2/h$f;->i:Lp1/d;

    .line 4
    .line 5
    iput-boolean p3, p0, LI2/h$f;->j:Z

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
    invoke-virtual {p0}, LI2/h$f;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LI2/h$f;->e:LI2/h;

    iget-object v1, p0, LI2/h$f;->i:Lp1/d;

    iget-boolean v2, p0, LI2/h$f;->j:Z

    invoke-static {v0, v1, v2}, LI2/h;->e(LI2/h;Lp1/d;Z)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, LI2/h$f;->e:LI2/h;

    invoke-static {v0}, LI2/h;->d(LI2/h;)V

    return-void
.end method
