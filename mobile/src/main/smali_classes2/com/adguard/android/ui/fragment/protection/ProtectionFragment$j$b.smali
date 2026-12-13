.class public final Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$b;
.super Lkotlin/jvm/internal/r;
.source "ProtectionFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->c(LI2/U$b;)V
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
.field public final synthetic e:LI2/U$b;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

.field public final synthetic j:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;


# direct methods
.method public constructor <init>(LI2/U$b;Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$b;->e:LI2/U$b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$b;->i:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$b;->j:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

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
    .locals 12

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$b;->e:LI2/U$b;

    .line 4
    .line 5
    invoke-virtual {v0}, LI2/U$b;->b()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$b;->i:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 17
    .line 18
    new-instance v2, LC5/c;

    .line 19
    .line 20
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-direct {v2, p1}, LC5/c;-><init>(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$b;->e:LI2/U$b;

    .line 28
    .line 29
    invoke-virtual {p1}, LI2/U$b;->b()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$b;->e:LI2/U$b;

    .line 34
    .line 35
    invoke-virtual {p1}, LI2/U$b;->d()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$b;->i:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 40
    .line 41
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->C(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lp0/a;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$b;->j:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 46
    .line 47
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$b$a;

    .line 48
    .line 49
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$b;->i:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 50
    .line 51
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$b;->e:LI2/U$b;

    .line 52
    .line 53
    invoke-direct {v9, p1, v0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$b$a;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;LI2/U$b;)V

    .line 54
    .line 55
    .line 56
    const/16 v10, 0x60

    .line 57
    .line 58
    const/4 v11, 0x0

    .line 59
    const/4 v7, 0x0

    .line 60
    const/4 v8, 0x0

    .line 61
    invoke-static/range {v1 .. v11}, Lu2/g;->f(Lu2/f;LC5/c;Ljava/util/List;Ljava/lang/String;Lp0/a;Landroid/view/View;Lt7/a;Lt7/a;Lt7/a;ILjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$b;->i:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 66
    .line 67
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->H(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)LI2/U;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0, p1}, LI2/U;->y(Z)V

    .line 72
    .line 73
    .line 74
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
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$b;->a(Z)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
