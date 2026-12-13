.class public final Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$k;
.super Lkotlin/jvm/internal/r;
.source "TvAboutLicenseFragment.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->n0(Lb2/a$c$c$e;)V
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

.field public final synthetic i:Lb2/a$c$c$e;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lb2/a$c$c$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$k;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$k;->i:Lb2/a$c$c$e;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$k;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$k;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->s(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;->e()V

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$k;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$k;->i:Lb2/a$c$c$e;

    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->I(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lb2/a$c$c;)V

    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$k;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->r(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    invoke-static {v0, v3, v2, v1}, LT3/p;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 5
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$k;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->p(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-static {v0, v3, v2, v1}, LT3/p;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 6
    :cond_2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$k;->i:Lb2/a$c$c$e;

    invoke-virtual {v0}, Lb2/a$c$c$e;->h()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$k;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->w(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-static {v0, v3, v2, v1}, LT3/p;->b(Landroid/view/View;ZILjava/lang/Object;)V

    goto :goto_0

    :cond_3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$k;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->w(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-static {v0}, LT3/p;->c(Landroid/view/View;)V

    .line 7
    :cond_4
    :goto_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$k;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$k;->i:Lb2/a$c$c$e;

    invoke-virtual {v1}, Lb2/a$c$c$e;->e()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$k;->i:Lb2/a$c$c$e;

    invoke-virtual {v2}, Lb2/a$c$c$e;->a()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->L(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$k;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->Q(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)V

    .line 9
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$k;->i:Lb2/a$c$c$e;

    invoke-virtual {v0}, Lb2/a$c$c$e;->i()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$k;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->y(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)V

    :cond_5
    return-void
.end method
