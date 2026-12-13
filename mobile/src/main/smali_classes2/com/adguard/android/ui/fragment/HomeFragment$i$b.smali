.class public final Lcom/adguard/android/ui/fragment/HomeFragment$i$b;
.super Lkotlin/jvm/internal/r;
.source "HomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/HomeFragment$i;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V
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
        "checked",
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

.field public final synthetic i:Lcom/adguard/android/ui/fragment/HomeFragment$i;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment;Lcom/adguard/android/ui/fragment/HomeFragment$i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$b;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$b;->i:Lcom/adguard/android/ui/fragment/HomeFragment$i;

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
    .locals 2

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$b;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->K(Lcom/adguard/android/ui/fragment/HomeFragment;)LI2/G;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$b;->i:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->i(Lcom/adguard/android/ui/fragment/HomeFragment$i;)LJ5/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, LJ5/a;->b()Lu3/c;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/adguard/android/ui/fragment/HomeFragment$l;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    sget-object v1, Lcom/adguard/android/ui/fragment/HomeFragment$l;->PausedTimer:Lcom/adguard/android/ui/fragment/HomeFragment$l;

    .line 26
    .line 27
    if-ne v0, v1, :cond_1

    .line 28
    .line 29
    sget-object v0, Lz/d;->PauseCancelClick:Lz/d;

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    sget-object v0, Lz/d;->ProtectionEnableClick:Lz/d;

    .line 33
    .line 34
    :goto_1
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$b;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 35
    .line 36
    invoke-virtual {v1}, Lcom/adguard/android/ui/fragment/HomeFragment;->f0()Lz/e;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {p1, v0, v1}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$b;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->K(Lcom/adguard/android/ui/fragment/HomeFragment;)LI2/G;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, LI2/G;->L0()V

    .line 50
    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$b;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 54
    .line 55
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->K(Lcom/adguard/android/ui/fragment/HomeFragment;)LI2/G;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    sget-object v0, Lz/d;->ProtectionDisableClick:Lz/d;

    .line 60
    .line 61
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$b;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 62
    .line 63
    invoke-virtual {v1}, Lcom/adguard/android/ui/fragment/HomeFragment;->f0()Lz/e;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {p1, v0, v1}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$b;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 71
    .line 72
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->K(Lcom/adguard/android/ui/fragment/HomeFragment;)LI2/G;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, LI2/G;->M0()V

    .line 77
    .line 78
    .line 79
    :goto_2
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
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i$b;->a(Z)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
