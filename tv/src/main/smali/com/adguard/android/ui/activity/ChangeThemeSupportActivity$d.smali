.class public final Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$d;
.super Lkotlin/jvm/internal/r;
.source "ChangeThemeSupportActivity.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;->k(LS1/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroid/view/View;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroid/view/View;",
        "view",
        "Lm6/E;",
        "a",
        "(Landroid/view/View;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;

.field public final synthetic i:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$d;->e:Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$d;->i:Landroid/widget/ImageView;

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
.method public final a(Landroid/view/View;)V
    .locals 3

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$d;->e:Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$d;->i:Landroid/widget/ImageView;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    neg-int v2, v2

    .line 16
    invoke-static {v0, v1, v2}, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;->f(Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;Landroid/view/View;I)Landroid/animation/ObjectAnimator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$d;->e:Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;

    .line 21
    .line 22
    new-instance v2, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$d$a;

    .line 23
    .line 24
    invoke-direct {v2, v1, p1}, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$d$a;-><init>(Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;Landroid/view/View;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$d;->e:Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;

    .line 31
    .line 32
    new-instance v1, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$d$b;

    .line 33
    .line 34
    invoke-direct {v1, p1}, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$d$b;-><init>(Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/animation/ObjectAnimator;->start()V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$d;->a(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
