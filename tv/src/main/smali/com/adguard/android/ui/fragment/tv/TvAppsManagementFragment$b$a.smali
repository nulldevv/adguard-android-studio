.class public final Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$a;
.super Lkotlin/jvm/internal/r;
.source "TvAppsManagementFragment.kt"

# interfaces
.implements LB6/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;-><init>(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;Lb2/e$b;Ly4/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/o<",
        "LL3/v$a;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;",
        "LL3/n$b;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0008\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n\u00a2\u0006\u0004\u0008\u0008\u0010\t"
    }
    d2 = {
        "LL3/v$a;",
        "LL3/v;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;",
        "view",
        "LL3/n$b;",
        "LL3/n;",
        "<anonymous parameter 1>",
        "Lm6/E;",
        "b",
        "(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;LL3/n$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lb2/e$b;

.field public final synthetic i:Ly4/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly4/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;


# direct methods
.method public constructor <init>(Lb2/e$b;Ly4/a;Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb2/e$b;",
            "Ly4/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$a;->e:Lb2/e$b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$a;->i:Ly4/a;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$a;->j:Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;

    .line 6
    .line 7
    const/4 p1, 0x3

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(LL3/v$a;Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;Landroid/view/View;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$a;->c(LL3/v$a;Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;Landroid/view/View;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(LL3/v$a;Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;Landroid/view/View;Z)V
    .locals 0

    .line 1
    const-string p2, "$this_bind"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo p2, "this$0"

    .line 7
    .line 8
    .line 9
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, LL3/v$a;->a()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    const/4 p2, 0x2

    .line 17
    if-ne p0, p2, :cond_0

    .line 18
    .line 19
    if-eqz p3, :cond_0

    .line 20
    .line 21
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->p(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;)Landroidx/recyclerview/widget/RecyclerView;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method


# virtual methods
.method public final b(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;LL3/n$b;)V
    .locals 4

    .line 1
    const-string v0, "$this$bind"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "view"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "<anonymous parameter 1>"

    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$a;->e:Lb2/e$b;

    .line 18
    .line 19
    invoke-virtual {p3}, Lb2/e$b;->a()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {p3, v0}, Lg/a;->a(Ljava/util/List;Landroid/content/Context;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p3

    .line 31
    invoke-virtual {p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;->setMiddleTitle(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$a;->e:Lb2/e$b;

    .line 35
    .line 36
    invoke-virtual {p3}, Lb2/e$b;->a()Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p3

    .line 40
    invoke-static {p3}, Ln6/q;->o0(Ljava/util/List;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p3

    .line 44
    check-cast p3, Lh/d$d;

    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    if-eqz p3, :cond_1

    .line 48
    .line 49
    invoke-virtual {p3}, Lh/d$d;->b()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    if-eqz p3, :cond_1

    .line 54
    .line 55
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$a;->j:Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;

    .line 56
    .line 57
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->n(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;)Lt4/n;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v1, p3}, Lt4/n;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p3

    .line 65
    check-cast p3, LA4/b;

    .line 66
    .line 67
    if-eqz p3, :cond_0

    .line 68
    .line 69
    invoke-virtual {p3}, LA4/b;->a()Landroid/graphics/drawable/Drawable;

    .line 70
    .line 71
    .line 72
    move-result-object p3

    .line 73
    goto :goto_0

    .line 74
    :cond_0
    move-object p3, v0

    .line 75
    :goto_0
    if-nez p3, :cond_2

    .line 76
    .line 77
    :cond_1
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    sget v1, Ll2/d;->a:I

    .line 82
    .line 83
    invoke-static {p3, v1}, Landroidx/core/content/ContextCompat;->getDrawable(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 84
    .line 85
    .line 86
    move-result-object p3

    .line 87
    :cond_2
    const/4 v1, 0x0

    .line 88
    const/4 v2, 0x2

    .line 89
    invoke-static {p2, p3, v1, v2, v0}, Lj4/d$a;->b(Lj4/d;Landroid/graphics/drawable/Drawable;ZILjava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$a;->i:Ly4/a;

    .line 93
    .line 94
    invoke-virtual {p3}, Ly4/a;->a()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p3

    .line 98
    check-cast p3, Ljava/lang/Boolean;

    .line 99
    .line 100
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 101
    .line 102
    .line 103
    move-result p3

    .line 104
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$a$a;

    .line 105
    .line 106
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$a;->j:Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;

    .line 107
    .line 108
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$a;->e:Lb2/e$b;

    .line 109
    .line 110
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$a;->i:Ly4/a;

    .line 111
    .line 112
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$a$a;-><init>(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;Lb2/e$b;Ly4/a;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p2, p3, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;->k(ZLkotlin/jvm/functions/Function1;)V

    .line 116
    .line 117
    .line 118
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$a;->j:Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;

    .line 119
    .line 120
    new-instance v0, LG1/h;

    .line 121
    .line 122
    invoke-direct {v0, p1, p3}, LG1/h;-><init>(LL3/v$a;Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 126
    .line 127
    .line 128
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LL3/v$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 4
    .line 5
    check-cast p3, LL3/n$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$a;->b(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;LL3/n$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 11
    .line 12
    return-object p1
.end method
