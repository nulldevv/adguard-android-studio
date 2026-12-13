.class public final Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g;
.super Lkotlin/jvm/internal/r;
.source "WatchdogFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment;->J(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V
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
        "enabled",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment;

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g;->e:Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g;->e:Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment;->B(Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g;->e:Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment;->C(Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment;)La1/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0, p1}, La1/a;->M9(Z)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setCheckedQuietly(Z)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g;->e:Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment;

    .line 26
    .line 27
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-nez p1, :cond_1

    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g;->e:Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment;

    .line 35
    .line 36
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 37
    .line 38
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g$a;

    .line 39
    .line 40
    invoke-direct {v2, p1, v1}, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g$a;-><init>(Landroidx/fragment/app/FragmentActivity;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v0, p1, v1, v2}, Lb2/o0;->a(Lb2/m0;Landroid/app/Activity;Landroid/view/View;Lt7/a;)V

    .line 44
    .line 45
    .line 46
    :goto_0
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
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g;->a(Z)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
