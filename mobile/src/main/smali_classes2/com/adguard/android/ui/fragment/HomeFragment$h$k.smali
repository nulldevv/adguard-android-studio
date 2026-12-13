.class public final Lcom/adguard/android/ui/fragment/HomeFragment$h$k;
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

.field public final synthetic i:LI2/G$n;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/HomeFragment$h;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$n;Lcom/adguard/android/ui/fragment/HomeFragment$h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$k;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$k;->i:LI2/G$n;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$k;->j:Lcom/adguard/android/ui/fragment/HomeFragment$h;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$k;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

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
    sget-object v1, Lz/d;->EnableFirewallClick:Lz/d;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v1, Lz/d;->DisableFirewallClick:Lz/d;

    .line 13
    .line 14
    :goto_0
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$k;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$k;->i:LI2/G$n;

    .line 24
    .line 25
    invoke-virtual {v0}, LI2/G$n;->p()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$k;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 32
    .line 33
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/HomeFragment;->K(Lcom/adguard/android/ui/fragment/HomeFragment;)LI2/G;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0, p1}, LI2/G;->B0(Z)V

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$k;->j:Lcom/adguard/android/ui/fragment/HomeFragment$h;

    .line 42
    .line 43
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/HomeFragment$h;->h(Lcom/adguard/android/ui/fragment/HomeFragment$h;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const/4 v1, 0x0

    .line 48
    invoke-virtual {v0, v1}, Lcom/google/android/material/checkbox/MaterialCheckBox;->setChecked(Z)V

    .line 49
    .line 50
    .line 51
    if-eqz p1, :cond_2

    .line 52
    .line 53
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$k;->j:Lcom/adguard/android/ui/fragment/HomeFragment$h;

    .line 54
    .line 55
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$k;->i:LI2/G$n;

    .line 56
    .line 57
    invoke-virtual {v0}, LI2/G$n;->l()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$k;->j:Lcom/adguard/android/ui/fragment/HomeFragment$h;

    .line 62
    .line 63
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/HomeFragment$h;->h(Lcom/adguard/android/ui/fragment/HomeFragment$h;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-static {p1, v0, v1}, Lcom/adguard/android/ui/fragment/HomeFragment$h;->m(Lcom/adguard/android/ui/fragment/HomeFragment$h;Ljava/lang/String;Landroid/view/View;)V

    .line 68
    .line 69
    .line 70
    :cond_2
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
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$h$k;->a(Z)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
