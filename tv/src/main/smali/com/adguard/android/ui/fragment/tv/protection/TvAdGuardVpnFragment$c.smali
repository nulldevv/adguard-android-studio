.class public final Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment$c;
.super Lkotlin/jvm/internal/r;
.source "TvAdGuardVpnFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lb2/c$c;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lb2/c$c;",
        "config",
        "Lm6/E;",
        "a",
        "(Lb2/c$c;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Lb2/c$c;)V
    .locals 7

    .line 1
    const-string v0, "config"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;->r(Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;->p(Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    if-nez v3, :cond_1

    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;

    .line 25
    .line 26
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;->o(Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;Lb2/c$c;)V

    .line 27
    .line 28
    .line 29
    sget-object v1, Ld4/a;->a:Ld4/a;

    .line 30
    .line 31
    const/4 v5, 0x4

    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-static/range {v1 .. v6}, Ld4/a;->o(Ld4/a;Landroid/view/View;Landroid/view/View;LB6/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lb2/c$c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment$c;->a(Lb2/c$c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
