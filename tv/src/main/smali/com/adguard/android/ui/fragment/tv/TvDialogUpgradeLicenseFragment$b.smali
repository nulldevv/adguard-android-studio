.class public final Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment$b;
.super Lkotlin/jvm/internal/r;
.source "TvDialogUpgradeLicenseFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ly4/b<",
        "Ljava/lang/String;",
        ">;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Ly4/b;",
        "",
        "it",
        "Lm6/E;",
        "a",
        "(Ly4/b;)V"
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

.field public final synthetic i:Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment;


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment$b;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment$b;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment;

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
.method public final a(Ly4/b;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly4/b<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ly4/b;->a()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Ljava/lang/String;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment$b;->e:Landroid/widget/ImageView;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment$b;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment;

    .line 17
    .line 18
    sget-object v2, Lc4/g;->a:Lc4/g;

    .line 19
    .line 20
    invoke-static {v1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment;->r(Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment;)Lb2/u;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, p1}, Lb2/u;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const/4 v4, 0x4

    .line 32
    const/4 v5, 0x0

    .line 33
    const/4 v3, 0x0

    .line 34
    move-object v0, v2

    .line 35
    move-object v2, p1

    .line 36
    invoke-static/range {v0 .. v5}, Lc4/g;->d(Lc4/g;Landroid/widget/ImageView;Ljava/lang/String;IILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    sget-object v6, Lc4/g;->a:Lc4/g;

    .line 41
    .line 42
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment$b;->e:Landroid/widget/ImageView;

    .line 43
    .line 44
    const-string p1, "$imageView"

    .line 45
    .line 46
    invoke-static {v7, p1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment$b;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment;

    .line 50
    .line 51
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment;->r(Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment;)Lb2/u;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const/4 v0, 0x1

    .line 56
    const/4 v1, 0x0

    .line 57
    invoke-static {p1, v1, v0, v1}, Lb2/u;->d(Lb2/u;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    const/4 v10, 0x4

    .line 62
    const/4 v11, 0x0

    .line 63
    const/4 v9, 0x0

    .line 64
    invoke-static/range {v6 .. v11}, Lc4/g;->d(Lc4/g;Landroid/widget/ImageView;Ljava/lang/String;IILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :goto_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ly4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogUpgradeLicenseFragment$b;->a(Ly4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
