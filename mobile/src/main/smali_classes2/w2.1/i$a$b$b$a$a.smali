.class public final Lw2/i$a$b$b$a$a;
.super Lkotlin/jvm/internal/r;
.source "RelatedToLicenseExtensions.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw2/i$a$b$b$a;->invoke()V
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
.field public final synthetic e:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;

.field public final synthetic j:LN0/f;

.field public final synthetic k:Landroid/app/Activity;

.field public final synthetic l:Ly4/p;

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:Lz/e;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/G;Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;LN0/f;Landroid/app/Activity;Ly4/p;Ljava/lang/String;Lz/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;",
            "Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;",
            "LN0/f;",
            "Landroid/app/Activity;",
            "Ly4/p;",
            "Ljava/lang/String;",
            "Lz/e;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw2/i$a$b$b$a$a;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iput-object p2, p0, Lw2/i$a$b$b$a$a;->i:Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;

    .line 4
    .line 5
    iput-object p3, p0, Lw2/i$a$b$b$a$a;->j:LN0/f;

    .line 6
    .line 7
    iput-object p4, p0, Lw2/i$a$b$b$a$a;->k:Landroid/app/Activity;

    .line 8
    .line 9
    iput-object p5, p0, Lw2/i$a$b$b$a$a;->l:Ly4/p;

    .line 10
    .line 11
    iput-object p6, p0, Lw2/i$a$b$b$a$a;->m:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p7, p0, Lw2/i$a$b$b$a$a;->n:Lz/e;

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw2/i$a$b$b$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 15

    .line 2
    iget-object v0, p0, Lw2/i$a$b$b$a$a;->e:Lkotlin/jvm/internal/G;

    iget-object v0, v0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    const/4 v1, 0x1

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setEnabled(Z)V

    .line 3
    :goto_0
    iget-object v0, p0, Lw2/i$a$b$b$a$a;->i:Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;

    const-string v2, "$button"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x2

    invoke-static {v0, v2, v3, v4, v2}, Lp5/d$a;->b(Lp5/d;Landroid/graphics/drawable/Drawable;ZILjava/lang/Object;)V

    .line 4
    iget-object v0, p0, Lw2/i$a$b$b$a$a;->j:LN0/f;

    .line 5
    instance-of v5, v0, LN0/f$e;

    if-eqz v5, :cond_1

    .line 6
    sget-object v6, Lg5/k;->a:Lg5/k;

    iget-object v7, p0, Lw2/i$a$b$b$a$a;->k:Landroid/app/Activity;

    new-instance v9, Landroid/os/Bundle;

    invoke-direct {v9}, Landroid/os/Bundle;-><init>()V

    iget-object v0, p0, Lw2/i$a$b$b$a$a;->j:LN0/f;

    iget-object v1, p0, Lw2/i$a$b$b$a$a;->n:Lz/e;

    .line 7
    check-cast v0, LN0/f$e;

    invoke-virtual {v0}, LN0/f$e;->a()Lw2/b;

    move-result-object v0

    const-string v2, "LICENSE_OR_TRIAL_SUCCESS_ACTIVATION_STRATEGY_KEY"

    invoke-virtual {v9, v2, v0}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 8
    invoke-static {v9, v1}, Lx3/c;->i(Landroid/os/Bundle;LJ3/k;)Landroid/os/Bundle;

    .line 9
    sget-object v0, Le7/E;->a:Le7/E;

    const/16 v13, 0x38

    const/4 v14, 0x0

    .line 10
    const-class v8, Lcom/adguard/android/ui/activity/LicenseOrTrialSuccessActivationActivity;

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    invoke-static/range {v6 .. v14}, Lg5/k;->x(Lg5/k;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    .line 11
    iget-object v0, p0, Lw2/i$a$b$b$a$a;->l:Ly4/p;

    invoke-interface {v0}, Ly4/d;->dismiss()V

    goto/16 :goto_7

    .line 12
    :cond_1
    instance-of v5, v0, LN0/f$a;

    if-eqz v5, :cond_2

    iget-object v0, p0, Lw2/i$a$b$b$a$a;->e:Lkotlin/jvm/internal/G;

    iget-object v0, v0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    if-eqz v0, :cond_11

    sget v2, Le/l;->h:I

    invoke-virtual {v0, v2, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    goto/16 :goto_7

    .line 13
    :cond_2
    instance-of v5, v0, LN0/f$b;

    if-eqz v5, :cond_3

    iget-object v0, p0, Lw2/i$a$b$b$a$a;->e:Lkotlin/jvm/internal/G;

    iget-object v0, v0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    if-eqz v0, :cond_11

    sget v2, Le/l;->i:I

    invoke-virtual {v0, v2, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    goto/16 :goto_7

    .line 14
    :cond_3
    instance-of v5, v0, LN0/f$d;

    if-eqz v5, :cond_4

    iget-object v0, p0, Lw2/i$a$b$b$a$a;->e:Lkotlin/jvm/internal/G;

    iget-object v0, v0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    if-eqz v0, :cond_11

    sget v2, Le/l;->k:I

    invoke-virtual {v0, v2, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    goto/16 :goto_7

    .line 15
    :cond_4
    instance-of v5, v0, LN0/f$f;

    const-string v6, ""

    const/16 v7, 0x3f

    if-eqz v5, :cond_a

    .line 16
    iget-object v0, p0, Lw2/i$a$b$b$a$a;->k:Landroid/app/Activity;

    sget v5, Le/b;->G:I

    invoke-static {v0, v5}, Ly3/c;->a(Landroid/content/Context;I)I

    move-result v0

    invoke-static {v0, v3}, Ly3/c;->c(IZ)Ljava/lang/String;

    move-result-object v0

    .line 17
    iget-object v3, p0, Lw2/i$a$b$b$a$a;->e:Lkotlin/jvm/internal/G;

    iget-object v3, v3, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    check-cast v3, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    const-string v5, "support"

    if-eqz v3, :cond_7

    iget-object v8, p0, Lw2/i$a$b$b$a$a;->k:Landroid/app/Activity;

    sget v9, Le/l;->l:I

    filled-new-array {v0, v5}, [Ljava/lang/Object;

    move-result-object v0

    if-nez v9, :cond_5

    goto :goto_1

    .line 18
    :cond_5
    invoke-static {v0, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v8, v9, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v7}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    move-result-object v2

    :goto_1
    if-nez v2, :cond_6

    goto :goto_2

    :cond_6
    move-object v6, v2

    .line 19
    :goto_2
    invoke-virtual {v3, v6, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->z(Ljava/lang/CharSequence;I)V

    .line 20
    :cond_7
    iget-object v0, p0, Lw2/i$a$b$b$a$a;->e:Lkotlin/jvm/internal/G;

    iget-object v0, v0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    if-eqz v0, :cond_8

    sget v2, Li3/f;->a:I

    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    if-eqz v0, :cond_8

    iget-object v2, p0, Lw2/i$a$b$b$a$a;->k:Landroid/app/Activity;

    iget-object v3, p0, Lw2/i$a$b$b$a$a;->l:Ly4/p;

    .line 21
    new-instance v4, Lj5/b;

    new-instance v6, Lw2/i$a$b$b$a$a$a;

    invoke-direct {v6, v2, v3}, Lw2/i$a$b$b$a$a$a;-><init>(Landroid/app/Activity;Ly4/p;)V

    invoke-static {v5, v6}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v2

    filled-new-array {v2}, [Le7/n;

    move-result-object v2

    invoke-direct {v4, v0, v2}, Lj5/b;-><init>(Landroid/view/View;[Le7/n;)V

    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 22
    :cond_8
    iget-object v0, p0, Lw2/i$a$b$b$a$a;->i:Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;

    if-nez v0, :cond_9

    goto :goto_7

    :cond_9
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;->setEnabled(Z)V

    goto :goto_7

    .line 23
    :cond_a
    instance-of v0, v0, LN0/f$c;

    if-eqz v0, :cond_11

    .line 24
    iget-object v0, p0, Lw2/i$a$b$b$a$a;->k:Landroid/app/Activity;

    sget v5, Le/b;->G:I

    invoke-static {v0, v5}, Ly3/c;->a(Landroid/content/Context;I)I

    move-result v0

    invoke-static {v0, v3}, Ly3/c;->c(IZ)Ljava/lang/String;

    move-result-object v0

    .line 25
    iget-object v5, p0, Lw2/i$a$b$b$a$a;->e:Lkotlin/jvm/internal/G;

    iget-object v5, v5, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    check-cast v5, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    if-eqz v5, :cond_b

    sget v8, Li3/f;->a:I

    invoke-virtual {v5, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/TextView;

    goto :goto_3

    :cond_b
    move-object v5, v2

    :goto_3
    if-nez v5, :cond_c

    goto :goto_4

    :cond_c
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    move-result-object v8

    invoke-virtual {v5, v8}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 26
    :goto_4
    iget-object v5, p0, Lw2/i$a$b$b$a$a;->e:Lkotlin/jvm/internal/G;

    iget-object v5, v5, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    check-cast v5, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    if-eqz v5, :cond_f

    iget-object v8, p0, Lw2/i$a$b$b$a$a;->k:Landroid/app/Activity;

    sget v9, Le/l;->j:I

    iget-object v10, p0, Lw2/i$a$b$b$a$a;->m:Ljava/lang/String;

    filled-new-array {v0, v10}, [Ljava/lang/Object;

    move-result-object v0

    if-nez v9, :cond_d

    goto :goto_5

    .line 27
    :cond_d
    invoke-static {v0, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v8, v9, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v7}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    move-result-object v2

    :goto_5
    if-nez v2, :cond_e

    goto :goto_6

    :cond_e
    move-object v6, v2

    .line 28
    :goto_6
    invoke-virtual {v5, v6, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->z(Ljava/lang/CharSequence;I)V

    .line 29
    :cond_f
    iget-object v0, p0, Lw2/i$a$b$b$a$a;->i:Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;

    if-nez v0, :cond_10

    goto :goto_7

    :cond_10
    invoke-virtual {v0, v3}, Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;->setEnabled(Z)V

    :cond_11
    :goto_7
    return-void
.end method
