.class public final Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment$a;
.super Lkotlin/jvm/internal/r;
.source "TvTrackingProtectionFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lb2/F$a;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lb2/F$a;",
        "it",
        "Lm6/E;",
        "a",
        "(Lb2/F$a;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic i:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final synthetic j:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

.field public final synthetic k:Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment$a;->i:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment$a;->j:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment$a;->k:Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment;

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
.method public final a(Lb2/F$a;)V
    .locals 7

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v1, Ld4/a;->a:Ld4/a;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 9
    .line 10
    const-string v0, "$progress"

    .line 11
    .line 12
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment$a;->i:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 16
    .line 17
    const-string v0, "$container"

    .line 18
    .line 19
    invoke-static {v3, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const/4 v5, 0x4

    .line 23
    const/4 v6, 0x0

    .line 24
    const/4 v4, 0x0

    .line 25
    invoke-static/range {v1 .. v6}, Ld4/a;->o(Ld4/a;Landroid/view/View;Landroid/view/View;LB6/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment$a;->j:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 29
    .line 30
    invoke-virtual {p1}, Lb2/F$a;->a()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    new-instance v1, Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment$a$a;

    .line 35
    .line 36
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment$a;->k:Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment;

    .line 37
    .line 38
    invoke-direct {v1, v2}, Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment$a$a;-><init>(Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p1, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;->k(ZLkotlin/jvm/functions/Function1;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lb2/F$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment$a;->a(Lb2/F$a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
