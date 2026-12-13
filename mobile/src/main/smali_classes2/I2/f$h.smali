.class public final LI2/f$h;
.super Lkotlin/jvm/internal/r;
.source "AddFilterRuleViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/f;->A(LT2/j;)V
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
.field public final synthetic e:LI2/f;

.field public final synthetic i:LT2/j;


# direct methods
.method public constructor <init>(LI2/f;LT2/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/f$h;->e:LI2/f;

    .line 2
    .line 3
    iput-object p2, p0, LI2/f$h;->i:LT2/j;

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
    invoke-virtual {p0}, LI2/f$h;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, LI2/f$h;->e:LI2/f;

    invoke-static {v0}, LI2/f;->q(LI2/f;)LT2/c;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v1, p0, LI2/f$h;->e:LI2/f;

    invoke-static {v1}, LI2/f;->t(LI2/f;)Lf5/a;

    move-result-object v1

    new-instance v2, LI2/f$h$a;

    iget-object v3, p0, LI2/f$h;->i:LT2/j;

    iget-object v4, p0, LI2/f$h;->e:LI2/f;

    invoke-direct {v2, v0, v3, v4}, LI2/f$h$a;-><init>(LT2/c;LT2/j;LI2/f;)V

    invoke-virtual {v1, v2}, Lf5/a;->d(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method
