.class public final Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$e;
.super Lkotlin/jvm/internal/r;
.source "TvAboutLicenseFragment.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->l0(Lb2/a$c$c$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

.field public final synthetic i:Lb2/a$c$c$a;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lb2/a$c$c$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$e;->i:Lb2/a$c$c$a;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$e;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->s(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;->e()V

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$e;->i:Lb2/a$c$c$a;

    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->I(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lb2/a$c$c;)V

    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->r(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    invoke-static {v0, v2, v1, v3}, LT3/p;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 5
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->p(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-static {v0, v2, v1, v3}, LT3/p;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 6
    :cond_2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->w(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-static {v0, v2, v1, v3}, LT3/p;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 7
    :cond_3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    const/4 v1, 0x3

    invoke-static {v0, v3, v3, v1, v3}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->u0(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 8
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->Q(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)V

    return-void
.end method
