.class public final Lcom/adguard/android/ui/fragment/HomeFragment$i$r;
.super Lkotlin/jvm/internal/r;
.source "HomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/HomeFragment$i;->t(Landroid/view/View;LC5/a;)LJ5/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Object;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "it",
        "Le7/E;",
        "invoke",
        "(Ljava/lang/Object;)V",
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
.field public final synthetic e:LC5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/a<",
            "LI2/G$m;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/HomeFragment$i;

.field public final synthetic k:Lcom/adguard/android/ui/fragment/HomeFragment;


# direct methods
.method public constructor <init>(LC5/a;Landroid/view/View;Lcom/adguard/android/ui/fragment/HomeFragment$i;Lcom/adguard/android/ui/fragment/HomeFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/a<",
            "LI2/G$m;",
            ">;",
            "Landroid/view/View;",
            "Lcom/adguard/android/ui/fragment/HomeFragment$i;",
            "Lcom/adguard/android/ui/fragment/HomeFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->e:LC5/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->i:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->j:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->k:Lcom/adguard/android/ui/fragment/HomeFragment;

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

.method public static synthetic a(Lcom/adguard/android/ui/fragment/HomeFragment$i;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->b(Lcom/adguard/android/ui/fragment/HomeFragment$i;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final b(Lcom/adguard/android/ui/fragment/HomeFragment$i;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->k(Lcom/adguard/android/ui/fragment/HomeFragment$i;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->invoke(Ljava/lang/Object;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)V
    .locals 13

    const/4 v0, 0x0

    const-string v1, "it"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->e:LC5/a;

    invoke-virtual {p1}, LC5/a;->a()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LI2/G$m;

    .line 3
    invoke-virtual {p1}, LI2/G$m;->d()LI2/G$o;

    move-result-object p1

    instance-of v1, p1, LI2/G$o$b;

    if-eqz v1, :cond_0

    check-cast p1, LI2/G$o$b;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, LI2/G$o$b;->a()Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    .line 4
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->i:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    const-string v3, "getContext(...)"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    sget v4, Le/b;->t:I

    invoke-static {v2, v4}, Ly3/c;->a(Landroid/content/Context;I)I

    move-result v2

    invoke-static {v2, v0}, Ly3/c;->c(IZ)Ljava/lang/String;

    move-result-object v2

    .line 5
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->j:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-virtual {v4}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->w()V

    .line 6
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->j:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v4}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->g(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView;

    move-result-object v4

    iget-object v5, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->j:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    new-instance v6, LP1/S;

    invoke-direct {v6, v5}, LP1/S;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment$i;)V

    invoke-virtual {v4, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 7
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->j:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v4}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->f(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/ImageView;

    move-result-object v4

    sget v5, Le/e;->Z1:I

    invoke-virtual {v4, v5}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 8
    sget-object v6, Lh5/a;->a:Lh5/a;

    iget-object v4, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->j:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-virtual {v4}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->n()Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;

    move-result-object v4

    iget-object v5, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->j:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v5}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->h(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView;

    move-result-object v5

    iget-object v7, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->j:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v7}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->g(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView;

    move-result-object v7

    iget-object v8, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->j:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v8}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->f(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/ImageView;

    move-result-object v8

    const/4 v9, 0x4

    new-array v9, v9, [Landroid/view/View;

    aput-object v4, v9, v0

    const/4 v0, 0x1

    aput-object v5, v9, v0

    const/4 v0, 0x2

    aput-object v7, v9, v0

    const/4 v0, 0x3

    aput-object v8, v9, v0

    const/4 v11, 0x6

    const/4 v12, 0x0

    const/4 v8, 0x0

    const-wide/16 v4, 0x0

    move-object v7, v9

    move-wide v9, v4

    invoke-static/range {v6 .. v12}, Lh5/a;->h(Lh5/a;[Landroid/view/View;ZJILjava/lang/Object;)Landroid/animation/Animator;

    .line 9
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->j:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->h(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView;

    move-result-object v0

    sget v4, Le/l;->Bc:I

    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(I)V

    .line 10
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->j:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->g(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView;

    move-result-object v0

    iget-object v4, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->i:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-static {v4, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    sget v3, Le/j;->e:I

    sget v5, Le/l;->Y3:I

    const-string v6, "showPromoActivity"

    filled-new-array {p1, v2, v6}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {v4, v3, v1, v5, p1}, Ly3/k;->d(Landroid/content/Context;III[Ljava/lang/Object;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 11
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->j:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->g(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView;

    move-result-object p1

    new-instance v0, Lj5/b;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->i:Landroid/view/View;

    new-instance v2, Lcom/adguard/android/ui/fragment/HomeFragment$i$r$a;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->k:Lcom/adguard/android/ui/fragment/HomeFragment;

    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/HomeFragment$i$r$a;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;)V

    invoke-static {v6, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v2

    filled-new-array {v2}, [Le7/n;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lj5/b;-><init>(Landroid/view/View;[Le7/n;)V

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 12
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->j:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->n()Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;

    move-result-object p1

    sget-object v0, Ll5/f$e;->a:Ll5/f$e;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->j:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->d(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Lkotlin/jvm/functions/Function1;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->u(Ll5/f;Lkotlin/jvm/functions/Function1;)V

    .line 13
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$r;->k:Lcom/adguard/android/ui/fragment/HomeFragment;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->K(Lcom/adguard/android/ui/fragment/HomeFragment;)LI2/G;

    move-result-object p1

    invoke-virtual {p1}, LI2/G;->r0()V

    :cond_1
    return-void
.end method
