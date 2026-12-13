.class public final Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$b;
.super Lkotlin/jvm/internal/r;
.source "TvLogInTabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Integer;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "it",
        "Lm6/E;",
        "a",
        "(I)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroid/widget/ImageView;

.field public final synthetic i:Landroid/widget/TextView;

.field public final synthetic j:Landroid/view/View;

.field public final synthetic k:Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;Landroid/widget/TextView;Landroid/view/View;Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$b;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$b;->i:Landroid/widget/TextView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$b;->j:Landroid/view/View;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$b;->k:Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;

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
.method public final a(I)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$b;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$b;->i:Landroid/widget/TextView;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$b;->j:Landroid/view/View;

    .line 13
    .line 14
    const/high16 v0, 0x3f800000    # 1.0f

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$b;->k:Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;->p(Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;)Lb2/y;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const/4 v0, 0x0

    .line 26
    const/4 v1, 0x1

    .line 27
    invoke-static {p1, v0, v1, v0}, Lb2/y;->n(Lb2/y;LP1/b;ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$b;->a(I)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 11
    .line 12
    return-object p1
.end method
