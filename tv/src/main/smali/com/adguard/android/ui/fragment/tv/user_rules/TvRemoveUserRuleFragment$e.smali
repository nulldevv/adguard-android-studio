.class public final Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$e;
.super Lkotlin/jvm/internal/r;
.source "TvRemoveUserRuleFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;->z(Landroid/view/View;Ly4/b;Lc2/a;)LL3/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LL3/k;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LL3/k;",
        "Lm6/E;",
        "a",
        "(LL3/k;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;

.field public final synthetic i:Ly4/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly4/b<",
            "Lb2/C$a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Lc2/a;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;Ly4/b;Lc2/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;",
            "Ly4/b<",
            "Lb2/C$a;",
            ">;",
            "Lc2/a;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$e;->i:Ly4/b;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$e;->j:Lc2/a;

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
.method public final a(LL3/k;)V
    .locals 4

    .line 1
    const-string v0, "$this$linearRecycler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$e$a;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$e;->i:Ly4/b;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;

    .line 11
    .line 12
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$e;->j:Lc2/a;

    .line 13
    .line 14
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$e$a;-><init>(Ly4/b;Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;Lc2/a;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, LL3/a;->n(Lkotlin/jvm/functions/Function1;)V

    .line 18
    .line 19
    .line 20
    sget-object v0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$e$b;->e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$e$b;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, LL3/a;->m(Lkotlin/jvm/functions/Function1;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;

    .line 26
    .line 27
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    sget v0, Le/e;->m1:I

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 40
    .line 41
    if-eqz p1, :cond_0

    .line 42
    .line 43
    new-instance v0, LU1/b;

    .line 44
    .line 45
    const/4 v1, 0x1

    .line 46
    const/4 v2, 0x0

    .line 47
    const/4 v3, 0x0

    .line 48
    invoke-direct {v0, v3, v1, v2}, LU1/b;-><init>(IILkotlin/jvm/internal/h;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->addOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;)V

    .line 52
    .line 53
    .line 54
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LL3/k;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$e;->a(LL3/k;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
