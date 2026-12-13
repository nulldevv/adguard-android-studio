.class public final Lcom/adguard/android/ui/fragment/HomeFragment$h$b$a;
.super Lkotlin/jvm/internal/r;
.source "HomeFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/HomeFragment$h$b;->a(Lt7/a;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/HomeFragment;

.field public final synthetic i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lp1/d;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Z

.field public final synthetic k:Lcom/adguard/android/ui/fragment/HomeFragment$h;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment;Ljava/util/List;ZLcom/adguard/android/ui/fragment/HomeFragment$h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/HomeFragment;",
            "Ljava/util/List<",
            "+",
            "Lp1/d;",
            ">;Z",
            "Lcom/adguard/android/ui/fragment/HomeFragment$h;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b$a;->i:Ljava/util/List;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b$a;->j:Z

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b$a;->k:Lcom/adguard/android/ui/fragment/HomeFragment$h;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment$h$b$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 10

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/HomeFragment;->K(Lcom/adguard/android/ui/fragment/HomeFragment;)LI2/G;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b$a;->i:Ljava/util/List;

    .line 3
    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 4
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 5
    check-cast v3, Lp1/d;

    .line 6
    invoke-virtual {v3}, Lp1/d;->b()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 7
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0, v2}, LI2/G;->y0(Ljava/util/List;)V

    .line 9
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/HomeFragment;->K(Lcom/adguard/android/ui/fragment/HomeFragment;)LI2/G;

    move-result-object v0

    iget-boolean v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b$a;->j:Z

    invoke-virtual {v0, v1}, LI2/G;->z0(Z)V

    .line 10
    sget-object v2, Lh5/a;->a:Lh5/a;

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b$a;->k:Lcom/adguard/android/ui/fragment/HomeFragment$h;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/HomeFragment$h;->e(Lcom/adguard/android/ui/fragment/HomeFragment$h;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b$a;->k:Lcom/adguard/android/ui/fragment/HomeFragment$h;

    invoke-static {v1}, Lcom/adguard/android/ui/fragment/HomeFragment$h;->j(Lcom/adguard/android/ui/fragment/HomeFragment$h;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;

    move-result-object v1

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b$a;->k:Lcom/adguard/android/ui/fragment/HomeFragment$h;

    invoke-static {v3}, Lcom/adguard/android/ui/fragment/HomeFragment$h;->f(Lcom/adguard/android/ui/fragment/HomeFragment$h;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;

    move-result-object v3

    iget-object v4, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b$a;->k:Lcom/adguard/android/ui/fragment/HomeFragment$h;

    invoke-static {v4}, Lcom/adguard/android/ui/fragment/HomeFragment$h;->g(Lcom/adguard/android/ui/fragment/HomeFragment$h;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;

    move-result-object v4

    iget-object v5, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b$a;->k:Lcom/adguard/android/ui/fragment/HomeFragment$h;

    invoke-static {v5}, Lcom/adguard/android/ui/fragment/HomeFragment$h;->i(Lcom/adguard/android/ui/fragment/HomeFragment$h;)Landroid/widget/ImageView;

    move-result-object v5

    iget-object v6, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$b$a;->k:Lcom/adguard/android/ui/fragment/HomeFragment$h;

    invoke-static {v6}, Lcom/adguard/android/ui/fragment/HomeFragment$h;->h(Lcom/adguard/android/ui/fragment/HomeFragment$h;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;

    move-result-object v6

    const/4 v7, 0x6

    new-array v7, v7, [Landroid/view/View;

    const/4 v8, 0x0

    aput-object v0, v7, v8

    const/4 v0, 0x1

    aput-object v1, v7, v0

    const/4 v0, 0x2

    aput-object v3, v7, v0

    const/4 v0, 0x3

    aput-object v4, v7, v0

    const/4 v0, 0x4

    aput-object v5, v7, v0

    const/4 v0, 0x5

    aput-object v6, v7, v0

    const/16 v8, 0xe

    const/4 v9, 0x0

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    const/4 v0, 0x0

    move-object v3, v7

    move-object v7, v0

    invoke-static/range {v2 .. v9}, Lh5/a;->l(Lh5/a;[Landroid/view/View;ZJLt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    return-void
.end method
