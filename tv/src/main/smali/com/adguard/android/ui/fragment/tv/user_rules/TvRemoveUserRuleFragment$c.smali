.class public final Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$c;
.super Lkotlin/jvm/internal/r;
.source "TvRemoveUserRuleFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "Lb2/C$a;",
        ">;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Ly4/b;",
        "Lb2/C$a;",
        "configurationHolder",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;

.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Lc2/a;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;Landroid/view/View;Lc2/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$c;->i:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$c;->j:Lc2/a;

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
.method public final a(Ly4/b;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly4/b<",
            "Lb2/C$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "configurationHolder"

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
    move-result-object v0

    .line 10
    check-cast v0, Lb2/C$a;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Lb2/C$a;->a()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x1

    .line 25
    if-ne v0, v1, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;->s(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;

    .line 34
    .line 35
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;->t(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;)LL3/o;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0}, LL3/o;->a()V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;

    .line 46
    .line 47
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$c;->i:Landroid/view/View;

    .line 48
    .line 49
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$c;->j:Lc2/a;

    .line 50
    .line 51
    invoke-static {v0, v1, p1, v2}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;->w(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;Landroid/view/View;Ly4/b;Lc2/a;)LL3/o;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;->v(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;LL3/o;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ly4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$c;->a(Ly4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
