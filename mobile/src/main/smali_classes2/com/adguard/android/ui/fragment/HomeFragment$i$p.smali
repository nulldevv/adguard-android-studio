.class public final Lcom/adguard/android/ui/fragment/HomeFragment$i$p;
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/HomeFragment$i;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment$i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$p;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/fragment/HomeFragment$i;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i$p;->b(Lcom/adguard/android/ui/fragment/HomeFragment$i;Landroid/view/View;)V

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
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i$p;->invoke(Ljava/lang/Object;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)V
    .locals 10

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$p;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->w()V

    .line 3
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$p;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->g(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView;

    move-result-object p1

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$p;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    new-instance v1, LP1/P;

    invoke-direct {v1, v0}, LP1/P;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment$i;)V

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$p;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->f(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/ImageView;

    move-result-object p1

    sget v0, Le/e;->a2:I

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 5
    sget-object v1, Lh5/a;->a:Lh5/a;

    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$p;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->n()Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;

    move-result-object p1

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$p;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->h(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView;

    move-result-object v0

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$p;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v2}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->g(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView;

    move-result-object v2

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$p;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v3}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->f(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/ImageView;

    move-result-object v3

    const/4 v4, 0x4

    new-array v4, v4, [Landroid/view/View;

    const/4 v5, 0x0

    aput-object p1, v4, v5

    const/4 p1, 0x1

    aput-object v0, v4, p1

    const/4 p1, 0x2

    aput-object v2, v4, p1

    const/4 p1, 0x3

    aput-object v3, v4, p1

    const/4 v6, 0x6

    const/4 v7, 0x0

    const/4 v3, 0x0

    const-wide/16 v8, 0x0

    move-object v2, v4

    move-wide v4, v8

    invoke-static/range {v1 .. v7}, Lh5/a;->h(Lh5/a;[Landroid/view/View;ZJILjava/lang/Object;)Landroid/animation/Animator;

    .line 6
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$p;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->h(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView;

    move-result-object p1

    sget v0, Le/l;->Fc:I

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 7
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$p;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->g(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView;

    move-result-object p1

    sget v0, Le/l;->vc:I

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 8
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$p;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->n()Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;

    move-result-object p1

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$p;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-virtual {v0}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->n()Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->isChecked()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Ll5/f$e;->a:Ll5/f$e;

    goto :goto_0

    :cond_0
    sget-object v0, Ll5/f$d;->a:Ll5/f$d;

    :goto_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$p;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {v1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->d(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Lkotlin/jvm/functions/Function1;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->u(Ll5/f;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method
