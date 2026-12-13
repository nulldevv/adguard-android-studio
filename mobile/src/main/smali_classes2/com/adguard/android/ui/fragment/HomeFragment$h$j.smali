.class public final Lcom/adguard/android/ui/fragment/HomeFragment$h$j;
.super Lkotlin/jvm/internal/r;
.source "HomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/HomeFragment$h;->y(LI2/G$n;)V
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
        "it",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/HomeFragment;

.field public final synthetic i:Z

.field public final synthetic j:Lcom/adguard/android/ui/fragment/HomeFragment$h;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment;ZLcom/adguard/android/ui/fragment/HomeFragment$h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$j;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$j;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$j;->j:Lcom/adguard/android/ui/fragment/HomeFragment$h;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$j;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/HomeFragment;->K(Lcom/adguard/android/ui/fragment/HomeFragment;)LI2/G;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    sget-object v1, Lz/d;->EnableTrackingProtectionClick:Lz/d;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v1, Lz/d;->DisableTrackingProtectionClick:Lz/d;

    .line 13
    .line 14
    :goto_0
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$j;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 15
    .line 16
    invoke-virtual {v2}, Lcom/adguard/android/ui/fragment/HomeFragment;->f0()Lz/e;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v0, v1, v2}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 21
    .line 22
    .line 23
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$j;->i:Z

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$j;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/HomeFragment;->K(Lcom/adguard/android/ui/fragment/HomeFragment;)LI2/G;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, p1}, LI2/G;->I0(Z)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$j;->j:Lcom/adguard/android/ui/fragment/HomeFragment$h;

    .line 38
    .line 39
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/HomeFragment$h;->j(Lcom/adguard/android/ui/fragment/HomeFragment$h;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const/4 v0, 0x0

    .line 44
    invoke-virtual {p1, v0}, Lcom/google/android/material/checkbox/MaterialCheckBox;->setChecked(Z)V

    .line 45
    .line 46
    .line 47
    sget-object v1, Lg5/k;->a:Lg5/k;

    .line 48
    .line 49
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$j;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 50
    .line 51
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    new-instance p1, Landroid/os/Bundle;

    .line 56
    .line 57
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$j;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/adguard/android/ui/fragment/HomeFragment;->f0()Lz/e;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-static {p1, v0}, Lx3/c;->i(Landroid/os/Bundle;LJ3/k;)Landroid/os/Bundle;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    const/16 v8, 0x38

    .line 71
    .line 72
    const/4 v9, 0x0

    .line 73
    const-class v3, Lcom/adguard/android/ui/activity/PromoActivity;

    .line 74
    .line 75
    const/4 v5, 0x0

    .line 76
    const/4 v6, 0x0

    .line 77
    const/4 v7, 0x0

    .line 78
    invoke-static/range {v1 .. v9}, Lg5/k;->x(Lg5/k;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    :goto_1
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
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$h$j;->a(Z)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
