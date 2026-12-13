.class public final LK2/g$g;
.super Lkotlin/jvm/internal/r;
.source "TabAssistant.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK2/g;->L(Z)V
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
.field public final synthetic e:LK2/g;

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(LK2/g;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/g$g;->e:LK2/g;

    .line 2
    .line 3
    iput-boolean p2, p0, LK2/g$g;->i:Z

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
    invoke-virtual {p0}, LK2/g$g;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LK2/g$g;->e:LK2/g;

    invoke-static {v0}, LK2/g;->r(LK2/g;)Lv2/c;

    move-result-object v0

    iget-object v1, p0, LK2/g$g;->e:LK2/g;

    invoke-static {v1}, LK2/g;->x(LK2/g;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lv2/c;->h(Ljava/lang/String;)Lv2/c$c;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v1, p0, LK2/g$g;->e:LK2/g;

    invoke-static {v1}, LK2/g;->s(LK2/g;)LC5/b;

    move-result-object v1

    new-instance v2, LK2/h$d;

    iget-boolean v3, p0, LK2/g$g;->i:Z

    invoke-direct {v2, v0, v3}, LK2/h$d;-><init>(Lv2/c$c;Z)V

    invoke-virtual {v1, v2}, LC5/b;->e(Ljava/lang/Object;)V

    .line 4
    iget-object v0, p0, LK2/g$g;->e:LK2/g;

    invoke-virtual {v0}, LK2/g;->F()Landroidx/lifecycle/MutableLiveData;

    move-result-object v0

    iget-object v1, p0, LK2/g$g;->e:LK2/g;

    invoke-static {v1}, LK2/g;->s(LK2/g;)LC5/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
