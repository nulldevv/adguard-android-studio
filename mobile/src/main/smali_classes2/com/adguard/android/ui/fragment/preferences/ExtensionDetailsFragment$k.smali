.class public final Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k;
.super Lkotlin/jvm/internal/r;
.source "ExtensionDetailsFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;->P(Landroid/view/View;LC5/b;)V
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
.field public final synthetic e:Landroid/view/View;

.field public final synthetic i:LI2/u$a;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;

.field public final synthetic k:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LI2/u$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/view/View;LI2/u$a;Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;LC5/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "LI2/u$a;",
            "Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;",
            "LC5/b<",
            "LI2/u$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k;->e:Landroid/view/View;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k;->i:LI2/u$a;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k;->j:Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k;->k:LC5/b;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 14

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k;->e:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "getContext(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    sget v1, Le/l;->h6:I

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k;->i:LI2/u$a;

    invoke-virtual {v2}, LI2/u$a;->b()LC/a;

    move-result-object v2

    invoke-virtual {v2}, LC/a;->d()LC/c;

    move-result-object v2

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k;->j:Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;

    invoke-static {v3}, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;->F(Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;)LF5/f;

    move-result-object v3

    invoke-virtual {v2, v3}, LC/c;->g(LF5/f;)Ljava/lang/String;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_0

    const/4 v0, 0x0

    :goto_0
    move-object v2, v0

    goto :goto_1

    :cond_0
    const/4 v3, 0x1

    .line 3
    invoke-static {v2, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x3f

    invoke-static {v0, v1}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    move-result-object v0

    goto :goto_0

    :goto_1
    if-nez v2, :cond_1

    return-void

    .line 4
    :cond_1
    new-instance v0, LA2/a;

    .line 5
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k;->e:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    sget v3, Le/l;->g6:I

    invoke-virtual {v1, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object v3

    .line 6
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k$a;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k;->k:LC5/b;

    iget-object v5, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k;->j:Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;

    iget-object v6, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k;->i:LI2/u$a;

    iget-object v7, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k;->e:Landroid/view/View;

    invoke-direct {v4, v1, v5, v6, v7}, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k$a;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;LI2/u$a;Landroid/view/View;)V

    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k$b;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k;->j:Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;

    invoke-direct {v5, v1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k$b;-><init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;)V

    new-instance v6, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k$c;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k;->k:LC5/b;

    invoke-direct {v6, v1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k$c;-><init>(LC5/b;)V

    const/16 v12, 0x3e0

    const/4 v13, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    move-object v1, v0

    .line 7
    invoke-direct/range {v1 .. v13}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 8
    invoke-static {v0}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k;->j:Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;

    new-instance v2, LA2/b;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment$k;->e:Landroid/view/View;

    invoke-direct {v2, v3, v0}, LA2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    invoke-static {v1, v2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;->H(Lcom/adguard/android/ui/fragment/preferences/ExtensionDetailsFragment;LA2/b;)V

    return-void
.end method
