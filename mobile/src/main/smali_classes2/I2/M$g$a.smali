.class public final LI2/M$g$a;
.super Lkotlin/jvm/internal/r;
.source "LicenseOrTrialExpiredViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/M$g;->invoke()V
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
.field public final synthetic e:LI2/M;

.field public final synthetic i:LR0/a;


# direct methods
.method public constructor <init>(LI2/M;LR0/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/M$g$a;->e:LI2/M;

    .line 2
    .line 3
    iput-object p2, p0, LI2/M$g$a;->i:LR0/a;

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
    invoke-virtual {p0}, LI2/M$g$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LI2/M$g$a;->e:LI2/M;

    invoke-static {v0}, LI2/M;->e(LI2/M;)LC5/b;

    move-result-object v0

    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/M$b;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LI2/M$b;->c()Z

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 3
    :goto_0
    iget-object v1, p0, LI2/M$g$a;->e:LI2/M;

    invoke-static {v1}, LI2/M;->e(LI2/M;)LC5/b;

    move-result-object v1

    new-instance v2, LI2/M$b;

    iget-object v3, p0, LI2/M$g$a;->i:LR0/a;

    invoke-direct {v2, v3, v0}, LI2/M$b;-><init>(LR0/a;Z)V

    invoke-virtual {v1, v2}, LC5/b;->e(Ljava/lang/Object;)V

    .line 4
    iget-object v0, p0, LI2/M$g$a;->e:LI2/M;

    invoke-static {v0}, LI2/M;->j(LI2/M;)V

    return-void
.end method
