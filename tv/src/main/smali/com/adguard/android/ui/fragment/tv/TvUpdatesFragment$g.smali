.class public final Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$g;
.super Lkotlin/jvm/internal/r;
.source "TvUpdatesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->F(Landroid/view/View;)V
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
        "Lm6/E;",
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
        "Lm6/E;",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;

.field public final synthetic i:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final synthetic j:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final synthetic k:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final synthetic l:Landroid/widget/TextView;

.field public final synthetic m:Landroid/view/View;

.field public final synthetic n:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/TextView;Landroid/view/View;Landroid/widget/TextView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$g;->e:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$g;->i:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$g;->j:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$g;->k:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$g;->l:Landroid/widget/TextView;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$g;->m:Landroid/view/View;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$g;->n:Landroid/widget/TextView;

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$g;->invoke(Ljava/lang/Object;)V

    sget-object p1, Lm6/E;->a:Lm6/E;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)V
    .locals 7

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$g;->e:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;

    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$g;->i:Landroidx/constraintlayout/widget/ConstraintLayout;

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$g;->j:Landroidx/constraintlayout/widget/ConstraintLayout;

    const/4 v2, 0x2

    new-array v2, v2, [Landroid/view/View;

    const/4 v3, 0x0

    aput-object p1, v2, v3

    const/4 p1, 0x1

    aput-object v0, v2, p1

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$g;->k:Landroidx/constraintlayout/widget/ConstraintLayout;

    const-string v0, "$loadingContainer"

    invoke-static {v3, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v6}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->z(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;[Landroid/view/View;Landroid/view/View;LB6/a;ILjava/lang/Object;)V

    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$g;->l:Landroid/widget/TextView;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$g;->m:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    sget v2, Le/j;->x2:I

    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$g;->n:Landroid/widget/TextView;

    const-string v1, "$loadingSummary"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, p1}, LT3/p;->a(Landroid/view/View;Z)V

    return-void
.end method
