.class public final Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j;
.super Lkotlin/jvm/internal/r;
.source "QuickActionsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->d0(Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;)LN4/Q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LN4/J;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LN4/J;",
        "Le7/E;",
        "a",
        "(LN4/J;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public final synthetic i:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LI2/W$e;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            "LC5/b<",
            "LI2/W$e;",
            ">;",
            "Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j;->i:LC5/b;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j;->j:Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;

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
.method public final a(LN4/J;)V
    .locals 3

    .line 1
    const-string v0, "$this$linearRecycler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j$a;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j;->i:LC5/b;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j;->j:Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;

    .line 11
    .line 12
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j$a;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, LN4/a;->r(Lkotlin/jvm/functions/Function1;)V

    .line 16
    .line 17
    .line 18
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j$b;->e:Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j$b;

    .line 19
    .line 20
    invoke-virtual {p1, v0}, LN4/a;->q(Lkotlin/jvm/functions/Function1;)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$c;

    .line 24
    .line 25
    invoke-direct {v0}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$c;-><init>()V

    .line 26
    .line 27
    .line 28
    sget-object v1, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j$c;->e:Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j$c;

    .line 29
    .line 30
    invoke-virtual {p1, v0, v1}, LN4/a;->x(LN4/S;Lkotlin/jvm/functions/Function1;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 34
    .line 35
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j$d;

    .line 36
    .line 37
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j;->j:Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;

    .line 38
    .line 39
    invoke-direct {v1, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j$d;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0, v1}, LN4/a;->z(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/J;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j;->a(LN4/J;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
