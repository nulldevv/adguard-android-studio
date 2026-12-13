.class public final Lcom/adguard/android/ui/fragment/HomeFragment$i$t;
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

.field public final synthetic i:Lcom/adguard/android/ui/fragment/HomeFragment$i;

.field public final synthetic j:Landroid/view/View;

.field public final synthetic k:Lcom/adguard/android/ui/fragment/HomeFragment;


# direct methods
.method public constructor <init>(LC5/a;Lcom/adguard/android/ui/fragment/HomeFragment$i;Landroid/view/View;Lcom/adguard/android/ui/fragment/HomeFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/a<",
            "LI2/G$m;",
            ">;",
            "Lcom/adguard/android/ui/fragment/HomeFragment$i;",
            "Landroid/view/View;",
            "Lcom/adguard/android/ui/fragment/HomeFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->e:LC5/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->i:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->j:Landroid/view/View;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->k:Lcom/adguard/android/ui/fragment/HomeFragment;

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

.method public static synthetic a(Lcom/adguard/android/ui/fragment/HomeFragment;Lcom/adguard/android/ui/fragment/HomeFragment$i;LT0/i$c$e;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->b(Lcom/adguard/android/ui/fragment/HomeFragment;Lcom/adguard/android/ui/fragment/HomeFragment$i;LT0/i$c$e;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final b(Lcom/adguard/android/ui/fragment/HomeFragment;Lcom/adguard/android/ui/fragment/HomeFragment$i;LT0/i$c$e;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p3, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p3, "this$1"

    .line 7
    .line 8
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p3, "$state"

    .line 12
    .line 13
    invoke-static {p2, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->K(Lcom/adguard/android/ui/fragment/HomeFragment;)LI2/G;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0}, LI2/G;->V()Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p2}, LT0/i$c$e;->b()Lcom/adguard/android/management/protection/PauseDuration;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->n()Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-static {p1, p0, p2}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->l(Lcom/adguard/android/ui/fragment/HomeFragment$i;Lcom/adguard/android/management/protection/PauseDuration;Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->k(Lcom/adguard/android/ui/fragment/HomeFragment$i;)V

    .line 39
    .line 40
    .line 41
    :goto_0
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->invoke(Ljava/lang/Object;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)V
    .locals 10

    const/4 v0, 0x0

    const-string v1, "it"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->e:LC5/a;

    invoke-virtual {p1}, LC5/a;->a()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LI2/G$m;

    invoke-virtual {p1}, LI2/G$m;->c()LT0/i;

    move-result-object p1

    invoke-virtual {p1}, LT0/i;->e()LT0/i$c;

    move-result-object p1

    instance-of v1, p1, LT0/i$c$e;

    if-eqz v1, :cond_0

    check-cast p1, LT0/i$c$e;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_1

    return-void

    .line 3
    :cond_1
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->i:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-virtual {v1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->w()V

    .line 4
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->i:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->g(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView;

    move-result-object v1

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->k:Lcom/adguard/android/ui/fragment/HomeFragment;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->i:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    new-instance v4, LP1/U;

    invoke-direct {v4, v2, v3, p1}, LP1/U;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;Lcom/adguard/android/ui/fragment/HomeFragment$i;LT0/i$c$e;)V

    invoke-virtual {v1, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 5
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->i:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->f(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/ImageView;

    move-result-object v1

    sget v2, Le/e;->a2:I

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 6
    sget-object v3, Lh5/a;->a:Lh5/a;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->i:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-virtual {v1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->n()Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;

    move-result-object v1

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->i:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v2}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->h(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView;

    move-result-object v2

    iget-object v4, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->i:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v4}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->g(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView;

    move-result-object v4

    iget-object v5, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->i:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v5}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->f(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/ImageView;

    move-result-object v5

    const/4 v6, 0x4

    new-array v6, v6, [Landroid/view/View;

    aput-object v1, v6, v0

    const/4 v1, 0x1

    aput-object v2, v6, v1

    const/4 v1, 0x2

    aput-object v4, v6, v1

    const/4 v1, 0x3

    aput-object v5, v6, v1

    const/4 v8, 0x6

    const/4 v9, 0x0

    const/4 v5, 0x0

    const-wide/16 v1, 0x0

    move-object v4, v6

    move-wide v6, v1

    invoke-static/range {v3 .. v9}, Lh5/a;->h(Lh5/a;[Landroid/view/View;ZJILjava/lang/Object;)Landroid/animation/Animator;

    .line 7
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->i:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->h(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView;

    move-result-object v1

    sget v2, Le/l;->Dc:I

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->i:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-virtual {v1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->n()Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;

    move-result-object v1

    sget-object v2, Ll5/f$f;->a:Ll5/f$f;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->i:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v3}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->d(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Lkotlin/jvm/functions/Function1;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->u(Ll5/f;Lkotlin/jvm/functions/Function1;)V

    .line 9
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->j:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "getContext(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    sget v2, Le/b;->E:I

    invoke-static {v1, v2}, Ly3/c;->a(Landroid/content/Context;I)I

    move-result v1

    invoke-static {v1, v0}, Ly3/c;->c(IZ)Ljava/lang/String;

    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->i:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    new-instance v2, LF2/e;

    new-instance v3, Lcom/adguard/android/ui/fragment/HomeFragment$i$t$a;

    iget-object v4, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->i:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    iget-object v5, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->j:Landroid/view/View;

    invoke-direct {v3, v4, v5, v0}, Lcom/adguard/android/ui/fragment/HomeFragment$i$t$a;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment$i;Landroid/view/View;Ljava/lang/String;)V

    invoke-direct {v2, v3}, LF2/e;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-static {v1, v2}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->j(Lcom/adguard/android/ui/fragment/HomeFragment$i;LF2/e;)V

    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$t;->i:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->e(Lcom/adguard/android/ui/fragment/HomeFragment$i;)LF2/e;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {p1}, LT0/i$c$e;->a()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, LF2/e;->e(J)V

    :cond_2
    return-void
.end method
