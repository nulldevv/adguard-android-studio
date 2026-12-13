.class public final Lcom/adguard/android/ui/fragment/HomeFragment$r;
.super Lkotlin/jvm/internal/r;
.source "HomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/HomeFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC5/a<",
        "Ljava/util/List<",
        "+",
        "LI2/G$g;",
        ">;>;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "LC5/a;",
        "",
        "LI2/G$g;",
        "holder",
        "Le7/E;",
        "a",
        "(LC5/a;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/HomeFragment;

.field public final synthetic i:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic j:Landroid/view/View;

.field public final synthetic k:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$r;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$r;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$r;->j:Landroid/view/View;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/HomeFragment$r;->k:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LC5/a;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/a<",
            "Ljava/util/List<",
            "LI2/G$g;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const-string v2, "holder"

    .line 4
    .line 5
    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$r;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 9
    .line 10
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/HomeFragment;->A(Lcom/adguard/android/ui/fragment/HomeFragment;)LN4/Q;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v2}, LN4/Q;->a()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$r;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 21
    .line 22
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$r;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 23
    .line 24
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/HomeFragment$r;->j:Landroid/view/View;

    .line 25
    .line 26
    invoke-static {v2, v3, v4, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->U(Lcom/adguard/android/ui/fragment/HomeFragment;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;LC5/a;)LN4/Q;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {v2, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->S(Lcom/adguard/android/ui/fragment/HomeFragment;LN4/Q;)V

    .line 31
    .line 32
    .line 33
    sget-object v3, Lh5/a;->a:Lh5/a;

    .line 34
    .line 35
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$r;->k:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 36
    .line 37
    new-array v4, v1, [Landroid/view/View;

    .line 38
    .line 39
    aput-object p1, v4, v0

    .line 40
    .line 41
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$r;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 42
    .line 43
    new-array v6, v1, [Landroid/view/View;

    .line 44
    .line 45
    aput-object p1, v6, v0

    .line 46
    .line 47
    const/16 v9, 0x1a

    .line 48
    .line 49
    const/4 v10, 0x0

    .line 50
    const/4 v5, 0x0

    .line 51
    const/4 v7, 0x0

    .line 52
    const/4 v8, 0x0

    .line 53
    invoke-static/range {v3 .. v10}, Lh5/a;->r(Lh5/a;[Landroid/view/View;Z[Landroid/view/View;ZLt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$r;->a(LC5/a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
