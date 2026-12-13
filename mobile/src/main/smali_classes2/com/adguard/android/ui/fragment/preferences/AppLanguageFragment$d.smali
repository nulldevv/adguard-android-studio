.class public final Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$d;
.super Lkotlin/jvm/internal/r;
.source "AppLanguageFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LJ2/a$a;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LJ2/a$a;",
        "configuration",
        "Le7/E;",
        "b",
        "(LJ2/a$a;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;

.field public final synthetic i:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic j:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$d;->e:Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$d;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$d;->j:Landroid/view/View;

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

.method public static synthetic a(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;LJ2/a$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$d;->c(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;LJ2/a$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;LJ2/a$a;)V
    .locals 9

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$configuration"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {p1}, LJ2/a$a;->e()Lcom/adguard/android/storage/Theme;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    invoke-virtual {p1}, LJ2/a$a;->b()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    xor-int/lit8 v5, v3, 0x1

    .line 27
    .line 28
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;->C(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;)Lm3/e;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    sget-object p1, LN1/e;->SlideWithLine:LN1/e;

    .line 33
    .line 34
    filled-new-array {p1}, [LN1/e;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {p1}, Lf7/V;->e([Ljava/lang/Object;)Ljava/util/HashSet;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    new-instance v8, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$d$a;

    .line 43
    .line 44
    invoke-direct {v8, p0}, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$d$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;)V

    .line 45
    .line 46
    .line 47
    move-object v2, v4

    .line 48
    invoke-static/range {v1 .. v8}, LD2/c;->b(Landroid/app/Activity;Lcom/adguard/android/storage/Theme;ZLcom/adguard/android/storage/Theme;ZLm3/e;Ljava/util/HashSet;Lt7/a;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method


# virtual methods
.method public final b(LJ2/a$a;)V
    .locals 5

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$d;->e:Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;->B(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;)LN4/Q;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$d;->e:Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$d;->j:Landroid/view/View;

    .line 17
    .line 18
    invoke-virtual {v0}, LN4/Q;->a()V

    .line 19
    .line 20
    .line 21
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;->D(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1}, LJ2/a$a;->c()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;->D(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-static {v0, v3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_0

    .line 40
    .line 41
    new-instance v0, LW1/A;

    .line 42
    .line 43
    invoke-direct {v0, v1, p1}, LW1/A;-><init>(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;LJ2/a$a;)V

    .line 44
    .line 45
    .line 46
    const-wide/16 v3, 0x12c

    .line 47
    .line 48
    invoke-virtual {v2, v0, v3, v4}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 49
    .line 50
    .line 51
    :cond_0
    invoke-virtual {p1}, LJ2/a$a;->c()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-static {v1, p1}, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;->J(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$d;->e:Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;

    .line 60
    .line 61
    invoke-virtual {p1}, LJ2/a$a;->c()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;->J(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$d;->e:Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;

    .line 69
    .line 70
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$d;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 71
    .line 72
    const-string v2, "$recyclerView"

    .line 73
    .line 74
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;->K(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;Landroidx/recyclerview/widget/RecyclerView;LJ2/a$a;)LN4/Q;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;->I(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;LN4/Q;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LJ2/a$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$d;->b(LJ2/a$a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
