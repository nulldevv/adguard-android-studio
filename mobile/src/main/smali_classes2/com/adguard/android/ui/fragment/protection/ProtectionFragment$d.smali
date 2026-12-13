.class public final Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d;
.super Lkotlin/jvm/internal/r;
.source "ProtectionFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->P(LJ5/b;Landroid/view/View;)LJ5/b;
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
.field public final synthetic e:Landroid/view/View;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;


# direct methods
.method public constructor <init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d;->e:Landroid/view/View;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d;->i:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d;->invoke(Ljava/lang/Object;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)V
    .locals 9

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d;->e:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const-string v0, "getContext(...)"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    sget v1, Le/b;->E:I

    invoke-static {p1, v1}, Ly3/c;->a(Landroid/content/Context;I)I

    move-result p1

    const/4 v1, 0x0

    invoke-static {p1, v1}, Ly3/c;->c(IZ)Ljava/lang/String;

    move-result-object p1

    .line 3
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d$d;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d;->i:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d;->e:Landroid/view/View;

    invoke-direct {v2, v3, v4}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d$d;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Landroid/view/View;)V

    .line 4
    new-instance v3, Lj5/b;

    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d;->e:Landroid/view/View;

    const-string v5, "showPromoActivity"

    invoke-static {v5, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v6

    filled-new-array {v6}, [Le7/n;

    move-result-object v6

    invoke-direct {v3, v4, v6}, Lj5/b;-><init>(Landroid/view/View;[Le7/n;)V

    .line 5
    new-instance v4, Lj5/b;

    iget-object v6, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d;->e:Landroid/view/View;

    invoke-static {v5, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v2

    filled-new-array {v2}, [Le7/n;

    move-result-object v2

    invoke-direct {v4, v6, v2}, Lj5/b;-><init>(Landroid/view/View;[Le7/n;)V

    .line 6
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d;->e:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    sget v0, Le/l;->Z3:I

    filled-new-array {p1, v5}, [Ljava/lang/Object;

    move-result-object p1

    if-nez v0, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const/4 v5, 0x2

    .line 7
    invoke-static {p1, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v2, v0, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const/16 v0, 0x3f

    invoke-static {p1, v0}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    move-result-object p1

    .line 8
    :goto_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d;->i:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->G(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d;->i:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 9
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->setMiddleNote(Ljava/lang/CharSequence;)V

    .line 10
    invoke-virtual {v0, v3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->setMiddleNoteMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 11
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d$a;

    invoke-direct {v3, v0, v2}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    invoke-virtual {v0, v1, v3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->u(ZLkotlin/jvm/functions/Function1;)V

    .line 12
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d;->i:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->A(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d;->i:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 13
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->setMiddleNote(Ljava/lang/CharSequence;)V

    .line 14
    invoke-virtual {v0, v4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->setMiddleNoteMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 15
    new-instance p1, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d$b;

    invoke-direct {p1, v0, v2}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d$b;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    invoke-virtual {v0, v1, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->u(ZLkotlin/jvm/functions/Function1;)V

    .line 16
    :cond_2
    sget-object v3, Lh5/a;->a:Lh5/a;

    .line 17
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d;->i:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->D(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    move-result-object p1

    const/4 v0, 0x1

    new-array v4, v0, [Landroid/view/View;

    aput-object p1, v4, v1

    .line 18
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d;->i:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->E(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Landroid/view/View;

    move-result-object p1

    filled-new-array {p1}, [Landroid/view/View;

    move-result-object v6

    .line 19
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d$c;

    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d;->i:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    invoke-direct {v8, p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d$c;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    const/4 v5, 0x1

    const/4 v7, 0x1

    invoke-virtual/range {v3 .. v8}, Lh5/a;->o([Landroid/view/View;Z[Landroid/view/View;ZLt7/a;)Landroid/animation/Animator;

    return-void
.end method
