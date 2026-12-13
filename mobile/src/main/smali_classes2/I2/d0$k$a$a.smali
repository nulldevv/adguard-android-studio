.class public final LI2/d0$k$a$a;
.super Lkotlin/jvm/internal/r;
.source "UpdatesViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/d0$k$a;->a(LM3/d;)V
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
.field public final synthetic e:LI2/d0;

.field public final synthetic i:LI2/d0$a;


# direct methods
.method public constructor <init>(LI2/d0;LI2/d0$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/d0$k$a$a;->e:LI2/d0;

    .line 2
    .line 3
    iput-object p2, p0, LI2/d0$k$a$a;->i:LI2/d0$a;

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
    invoke-virtual {p0}, LI2/d0$k$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LI2/d0$k$a$a;->e:LI2/d0;

    invoke-virtual {v0}, LI2/d0;->o()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LI2/d0$k$a$a;->i:LI2/d0$a;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 3
    iget-object v0, p0, LI2/d0$k$a$a;->e:LI2/d0;

    sget-object v1, LI2/d0$i;->Application:LI2/d0$i;

    invoke-static {v0, v1}, LI2/d0;->j(LI2/d0;LI2/d0$i;)V

    .line 4
    iget-object v0, p0, LI2/d0$k$a$a;->e:LI2/d0;

    iget-object v1, p0, LI2/d0$k$a$a;->i:LI2/d0$a;

    instance-of v1, v1, LI2/d0$a$d;

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-static {v0, v3, v1, v2, v3}, LI2/d0;->W(LI2/d0;Ljava/lang/Boolean;Ljava/lang/Boolean;ILjava/lang/Object;)V

    return-void
.end method
