.class public final Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a$a$a;
.super Lkotlin/jvm/internal/r;
.source "AdGuardVPNIntegrationFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a$a;->c(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;)V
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
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "<anonymous parameter 0>",
        "Le7/E;",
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
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a$a$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a$a$a;->i:Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;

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
.method public final a(Z)V
    .locals 5

    .line 1
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a$a$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setCheckedQuietly(Z)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a$a$a;->i:Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    sget-object v0, Lb2/a;->a:Lb2/a;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a$a$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 18
    .line 19
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a$a$a$a;

    .line 20
    .line 21
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a$a$a;->i:Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;

    .line 22
    .line 23
    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a$a$a$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;)V

    .line 24
    .line 25
    .line 26
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a$a$a$b;

    .line 27
    .line 28
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a$a$a;->i:Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;

    .line 29
    .line 30
    invoke-direct {v3, v4}, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a$a$a$b;-><init>(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p1, v1, v2, v3}, Lb2/a;->c(Landroid/app/Activity;Landroid/view/View;Lt7/a;Lt7/a;)V

    .line 34
    .line 35
    .line 36
    :cond_0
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
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a$a$a;->a(Z)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
