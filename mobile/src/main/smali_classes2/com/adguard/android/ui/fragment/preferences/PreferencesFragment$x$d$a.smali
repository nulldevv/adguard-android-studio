.class public final Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$x$d$a;
.super Lkotlin/jvm/internal/r;
.source "PreferencesFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$x$d;->a(LL4/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$x$d$a;->e:Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$x$d$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 12

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$x$d$a;->e:Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->E(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)LI2/P;

    move-result-object v0

    sget-object v1, Lz/d;->OpenWizard:Lz/d;

    sget-object v2, Lz/e;->SettingsScreen:Lz/e;

    invoke-virtual {v0, v1, v2}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 3
    sget-object v3, Lg5/k;->a:Lg5/k;

    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$x$d$a;->e:Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v4

    .line 5
    new-instance v6, Landroid/os/Bundle;

    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 6
    sget-object v0, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->Full:Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    invoke-virtual {v0}, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->getCode()I

    move-result v0

    const-string v1, "display_strategy_code"

    invoke-virtual {v6, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 7
    const-string v0, "navigated_from_preferences"

    const/4 v1, 0x1

    invoke-virtual {v6, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 8
    sget-object v0, Le7/E;->a:Le7/E;

    const/16 v10, 0x38

    const/4 v11, 0x0

    .line 9
    const-class v5, Lcom/adguard/android/ui/activity/OnboardingActivity;

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-static/range {v3 .. v11}, Lg5/k;->x(Lg5/k;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    return-void
.end method
