.class public final Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$L;
.super Lkotlin/jvm/internal/r;
.source "SecurityCertificateFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC5/b<",
        "LS2/i$d;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LC5/b;",
        "LS2/i$d;",
        "holder",
        "Le7/E;",
        "a",
        "(LC5/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;

.field public final synthetic i:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$L;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$L;->i:Landroid/view/View;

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
.method public final a(LC5/b;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LS2/i$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC5/b;->a()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, LS2/i$d;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$L;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$L;->i:Landroid/view/View;

    .line 18
    .line 19
    invoke-static {v1, v2, v0}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;->m0(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;Landroid/view/View;LS2/i$d;)V

    .line 20
    .line 21
    .line 22
    sget-object v3, Lh5/a;->a:Lh5/a;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$L;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;->U(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const/4 v1, 0x0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    const-string v0, "preloader"

    .line 34
    .line 35
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    move-object v4, v1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move-object v4, v0

    .line 41
    :goto_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$L;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;

    .line 42
    .line 43
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;->W(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;)Landroidx/recyclerview/widget/RecyclerView;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    const-string v0, "recyclerView"

    .line 50
    .line 51
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    move-object v5, v1

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    move-object v5, v0

    .line 57
    :goto_1
    const/4 v7, 0x4

    .line 58
    const/4 v8, 0x0

    .line 59
    const/4 v6, 0x0

    .line 60
    invoke-static/range {v3 .. v8}, Lh5/a;->p(Lh5/a;Landroid/view/View;Landroid/view/View;Lt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$L;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;

    .line 64
    .line 65
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;->V(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;)LN4/Q;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-eqz v0, :cond_3

    .line 70
    .line 71
    invoke-virtual {v0}, LN4/Q;->a()V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$L;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;

    .line 76
    .line 77
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;->k0(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LC5/b;)LN4/Q;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;->i0(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LN4/Q;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$L;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
