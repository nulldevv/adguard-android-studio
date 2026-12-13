.class public final Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment$b;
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
        "Ljava/lang/Boolean;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "checked",
        "Lm6/E;",
        "a",
        "(Z)V"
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
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;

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
.method public final a(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;->q(Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    xor-int/lit8 p1, p1, 0x1

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;->setCheckedQuietly(Z)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;->s(Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;)Lb2/c;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Lb2/c;->k()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment$b;->a(Z)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 11
    .line 12
    return-object p1
.end method
