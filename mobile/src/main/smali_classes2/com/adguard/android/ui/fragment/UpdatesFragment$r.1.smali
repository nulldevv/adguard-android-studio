.class public final Lcom/adguard/android/ui/fragment/UpdatesFragment$r;
.super Lkotlin/jvm/internal/r;
.source "UpdatesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/UpdatesFragment;->v0(Landroid/view/View;)V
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

.field public final synthetic i:Lcom/adguard/android/ui/fragment/UpdatesFragment;


# direct methods
.method public constructor <init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$r;->e:Landroid/view/View;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$r;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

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
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment$r;->invoke(Ljava/lang/Object;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)V
    .locals 9

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$r;->e:Landroid/view/View;

    instance-of v0, p1, Landroid/view/ViewGroup;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Landroid/view/ViewGroup;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-nez p1, :cond_1

    return-void

    .line 3
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$r;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->D(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/ViewGroup;)V

    .line 4
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$r;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->P(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    move-result-object p1

    const-string v0, "updateApplicationView"

    if-nez p1, :cond_2

    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    move-object p1, v1

    :cond_2
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$r;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    sget v3, Le/l;->IE:I

    const/4 v8, 0x0

    new-array v4, v8, [Ljava/lang/Object;

    const/4 v6, 0x4

    const/4 v7, 0x0

    const/4 v5, 0x0

    invoke-static/range {v2 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$r;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-virtual {v3}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v3

    sget v4, Le/b;->H:I

    invoke-static {v2, v3, v4}, Lg/o;->c(Ljava/lang/String;Landroid/content/Context;I)Landroid/text/SpannableString;

    move-result-object v2

    invoke-virtual {p1, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(Ljava/lang/CharSequence;)V

    .line 5
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$r;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->P(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    move-result-object p1

    if-nez p1, :cond_3

    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    move-object p1, v1

    :cond_3
    sget v2, Le/e;->c1:I

    const/4 v3, 0x2

    invoke-static {p1, v2, v8, v3, v1}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 6
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$r;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->P(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    move-result-object p1

    if-nez p1, :cond_4

    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    move-object p1, v1

    :cond_4
    sget v2, Le/e;->b3:I

    invoke-static {p1, v2, v8, v3, v1}, Lp5/d$a;->a(Lp5/d;IZILjava/lang/Object;)V

    .line 7
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$r;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->P(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    move-result-object p1

    if-nez p1, :cond_5

    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    move-object p1, v1

    :cond_5
    new-instance v0, Lcom/adguard/android/ui/fragment/UpdatesFragment$r$a;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$r;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-direct {v0, v2}, Lcom/adguard/android/ui/fragment/UpdatesFragment$r$a;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setEndIconClickListener(Lt7/a;)V

    .line 8
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$r;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->O(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Landroid/widget/Button;

    move-result-object p1

    if-nez p1, :cond_6

    const-string p1, "updateAppButton"

    invoke-static {p1}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    goto :goto_1

    :cond_6
    move-object v1, p1

    :goto_1
    const/16 p1, 0x8

    invoke-virtual {v1, p1}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method
