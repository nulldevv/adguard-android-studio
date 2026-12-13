.class public final LI2/f$g;
.super Lkotlin/jvm/internal/r;
.source "AddFilterRuleViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/f;->z(LT2/i;Z)V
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

.field public final synthetic i:LT2/i;

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(LI2/f;LT2/i;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/f$g;->e:LI2/f;

    .line 2
    .line 3
    iput-object p2, p0, LI2/f$g;->i:LT2/i;

    .line 4
    .line 5
    iput-boolean p3, p0, LI2/f$g;->j:Z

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
    invoke-virtual {p0}, LI2/f$g;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, LI2/f$g;->e:LI2/f;

    invoke-static {v0}, LI2/f;->q(LI2/f;)LT2/c;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v1, p0, LI2/f$g;->e:LI2/f;

    invoke-static {v1}, LI2/f;->t(LI2/f;)Lf5/a;

    move-result-object v1

    new-instance v2, LI2/f$g$a;

    iget-object v3, p0, LI2/f$g;->e:LI2/f;

    iget-object v4, p0, LI2/f$g;->i:LT2/i;

    iget-boolean v5, p0, LI2/f$g;->j:Z

    invoke-direct {v2, v0, v3, v4, v5}, LI2/f$g$a;-><init>(LT2/c;LI2/f;LT2/i;Z)V

    invoke-virtual {v1, v2}, Lf5/a;->d(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method
