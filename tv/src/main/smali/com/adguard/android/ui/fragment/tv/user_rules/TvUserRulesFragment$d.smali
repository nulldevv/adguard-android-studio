.class public final Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$d;
.super Lkotlin/jvm/internal/r;
.source "TvUserRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "Lb2/G$a;",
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
        "Lb2/G$a;",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;

.field public final synthetic i:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$d;->e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$d;->i:Landroid/view/View;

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
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly4/b<",
            "Lb2/G$a;",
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
    check-cast v0, Lb2/G$a;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$d;->e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;

    .line 16
    .line 17
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;->u(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;)LL3/o;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, LL3/o;->a()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$d;->e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;

    .line 28
    .line 29
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$d;->i:Landroid/view/View;

    .line 30
    .line 31
    invoke-static {v1, v2, p1}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;->B(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Landroid/view/View;Ly4/b;)LL3/o;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {v1, p1}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;->A(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;LL3/o;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Lb2/G$a;->a()Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    const/4 v1, 0x1

    .line 47
    xor-int/2addr p1, v1

    .line 48
    if-ne p1, v1, :cond_2

    .line 49
    .line 50
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$d;->e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;

    .line 51
    .line 52
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;->t(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;)Landroid/widget/Button;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-eqz p1, :cond_3

    .line 57
    .line 58
    invoke-static {p1}, LT3/p;->c(Landroid/view/View;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$d;->e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;

    .line 63
    .line 64
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;->t(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;)Landroid/widget/Button;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-eqz p1, :cond_3

    .line 69
    .line 70
    const/4 v2, 0x0

    .line 71
    const/4 v3, 0x0

    .line 72
    invoke-static {p1, v2, v1, v3}, LT3/p;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    :goto_0
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$d;->e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;

    .line 76
    .line 77
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;->v(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;)Landroid/widget/TextView;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-nez p1, :cond_4

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_4
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$d;->i:Landroid/view/View;

    .line 85
    .line 86
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$d;->e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;

    .line 91
    .line 92
    invoke-static {v2, v0}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;->x(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Lb2/G$a;)I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 101
    .line 102
    .line 103
    :goto_1
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ly4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$d;->a(Ly4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
