.class public final Lcom/adguard/android/ui/fragment/ApplySettingsFragment$i;
.super Lkotlin/jvm/internal/r;
.source "ApplySettingsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/ApplySettingsFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/j$a;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LI2/j$a;",
        "it",
        "Le7/E;",
        "a",
        "(LI2/j$a;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic j:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic k:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$i;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$i;->i:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$i;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$i;->k:Landroid/view/View;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LI2/j$a;)V
    .locals 5

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LI2/j$b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$i;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment;->J(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    instance-of v0, p1, LI2/j$d;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$i;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment;->K(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    instance-of v0, p1, LI2/j$e;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$i;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    .line 31
    .line 32
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment;->A(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    instance-of v0, p1, LI2/j$f;

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$i;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    .line 41
    .line 42
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$i;->i:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 43
    .line 44
    const-string v2, "$preloader"

    .line 45
    .line 46
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$i;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 50
    .line 51
    const-string v3, "$recyclerView"

    .line 52
    .line 53
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$i;->k:Landroid/view/View;

    .line 57
    .line 58
    const-string v4, "$buttonsWrapper"

    .line 59
    .line 60
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    check-cast p1, LI2/j$f;

    .line 64
    .line 65
    invoke-static {v0, v1, v2, v3, p1}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment;->I(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;LI2/j$f;)V

    .line 66
    .line 67
    .line 68
    :cond_3
    :goto_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/j$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$i;->a(LI2/j$a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
