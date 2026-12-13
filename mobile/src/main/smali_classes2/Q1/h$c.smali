.class public final LQ1/h$c;
.super Lkotlin/jvm/internal/r;
.source "AssistantAppTabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQ1/h;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/m$b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LI2/m$b;",
        "it",
        "Le7/E;",
        "a",
        "(LI2/m$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LQ1/h;

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic j:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>(LQ1/h;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ1/h$c;->e:LQ1/h;

    .line 2
    .line 3
    iput-object p2, p0, LQ1/h$c;->i:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 4
    .line 5
    iput-object p3, p0, LQ1/h$c;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LI2/m$b;)V
    .locals 9

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LI2/m$b;->a()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, LQ1/h$c;->e:LQ1/h;

    .line 17
    .line 18
    invoke-static {v0}, LQ1/h;->z(LQ1/h;)LI2/m;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    sget-object v2, Lz/e;->AssistantEmpty:Lz/e;

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, LZ4/m;->i(LM5/a;LJ3/k;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    sget-object v3, Lh5/a;->a:Lh5/a;

    .line 28
    .line 29
    iget-object v4, p0, LQ1/h$c;->i:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 30
    .line 31
    const-string v0, "$preloader"

    .line 32
    .line 33
    invoke-static {v4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object v5, p0, LQ1/h$c;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 37
    .line 38
    const-string v0, "$recycler"

    .line 39
    .line 40
    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const/4 v7, 0x4

    .line 44
    const/4 v8, 0x0

    .line 45
    const/4 v6, 0x0

    .line 46
    invoke-static/range {v3 .. v8}, Lh5/a;->p(Lh5/a;Landroid/view/View;Landroid/view/View;Lt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 47
    .line 48
    .line 49
    iget-object v1, p0, LQ1/h$c;->e:LQ1/h;

    .line 50
    .line 51
    iget-object v2, p0, LQ1/h$c;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 52
    .line 53
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, LI2/m$b;->a()Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-static {v1, v2, p1}, LQ1/h;->B(LQ1/h;Landroidx/recyclerview/widget/RecyclerView;Ljava/util/List;)LN4/Q;

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/m$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LQ1/h$c;->a(LI2/m$b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
