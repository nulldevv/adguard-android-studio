.class public final LI2/M$e;
.super Lkotlin/jvm/internal/r;
.source "LicenseOrTrialExpiredViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/M;->m()V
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


# direct methods
.method public constructor <init>(LI2/M;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/M$e;->e:LI2/M;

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
    invoke-virtual {p0}, LI2/M$e;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LI2/M$e;->e:LI2/M;

    invoke-static {v0}, LI2/M;->e(LI2/M;)LC5/b;

    move-result-object v0

    iget-object v1, p0, LI2/M$e;->e:LI2/M;

    invoke-static {v1}, LI2/M;->e(LI2/M;)LC5/b;

    move-result-object v1

    invoke-virtual {v1}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LI2/M$b;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    const/4 v3, 0x1

    invoke-static {v1, v2, v3, v3, v2}, LI2/M$b;->b(LI2/M$b;LR0/a;ZILjava/lang/Object;)LI2/M$b;

    move-result-object v2

    :cond_0
    invoke-virtual {v0, v2}, LC5/b;->e(Ljava/lang/Object;)V

    .line 3
    iget-object v0, p0, LI2/M$e;->e:LI2/M;

    invoke-static {v0}, LI2/M;->j(LI2/M;)V

    return-void
.end method
