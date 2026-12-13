.class public final Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;
.super Lkotlin/jvm/internal/r;
.source "RecentActivityFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;LV2/l$j;JZZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/o<",
        "LN4/e0$a;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;",
        "LN4/P$b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0008\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n\u00a2\u0006\u0004\u0008\u0008\u0010\t"
    }
    d2 = {
        "LN4/e0$a;",
        "LN4/e0;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;",
        "view",
        "LN4/P$b;",
        "LN4/P;",
        "<anonymous parameter 1>",
        "Le7/E;",
        "b",
        "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;LN4/P$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:J

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Z

.field public final synthetic n:LV2/l$j;

.field public final synthetic o:Z

.field public final synthetic p:J


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ZLV2/l$j;ZJ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->e:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-wide p4, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->k:J

    .line 8
    .line 9
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->l:Ljava/lang/String;

    .line 10
    .line 11
    iput-boolean p7, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->m:Z

    .line 12
    .line 13
    iput-object p8, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->n:LV2/l$j;

    .line 14
    .line 15
    iput-boolean p9, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->o:Z

    .line 16
    .line 17
    iput-wide p10, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->p:J

    .line 18
    .line 19
    const/4 p1, 0x3

    .line 20
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;JLandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->c(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;JLandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;JLandroid/view/View;)V
    .locals 2

    .line 1
    const-string p3, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p3, Le/f;->w0:I

    .line 7
    .line 8
    new-instance v0, Landroid/os/Bundle;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "event_id"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1, p2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 16
    .line 17
    .line 18
    sget-object p1, Le7/E;->a:Le7/E;

    .line 19
    .line 20
    invoke-static {p0, p3, v0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->M(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;ILandroid/os/Bundle;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->c(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_2

    .line 28
    .line 29
    invoke-virtual {p1}, Landroidx/navigation/NavController;->getPreviousBackStackEntry()Landroidx/navigation/NavBackStackEntry;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    invoke-virtual {p1}, Landroidx/navigation/NavBackStackEntry;->getSavedStateHandle()Landroidx/lifecycle/SavedStateHandle;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->J(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    const/4 p3, 0x0

    .line 46
    if-eqz p2, :cond_0

    .line 47
    .line 48
    invoke-virtual {p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    if-eqz p2, :cond_0

    .line 53
    .line 54
    invoke-virtual {p2}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    if-eqz p2, :cond_0

    .line 59
    .line 60
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    goto :goto_0

    .line 65
    :cond_0
    move-object p2, p3

    .line 66
    :goto_0
    const-string v0, "search query"

    .line 67
    .line 68
    invoke-virtual {p1, v0, p2}, Landroidx/lifecycle/SavedStateHandle;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->I(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Landroidx/recyclerview/widget/RecyclerView;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    if-eqz p0, :cond_1

    .line 76
    .line 77
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    if-eqz p0, :cond_1

    .line 82
    .line 83
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 84
    .line 85
    .line 86
    move-result-object p3

    .line 87
    :cond_1
    const-string p0, "recent_list_state"

    .line 88
    .line 89
    invoke-virtual {p1, p0, p3}, Landroidx/lifecycle/SavedStateHandle;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    :cond_2
    return-void
.end method


# virtual methods
.method public final b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;LN4/P$b;)V
    .locals 2

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "view"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "<anonymous parameter 1>"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->e:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->F(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Lx5/n;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->i:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p1, p3}, Lx5/n;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, LE5/b;

    .line 29
    .line 30
    const/4 p3, 0x0

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    invoke-virtual {p1}, LE5/b;->a()Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move-object p1, p3

    .line 39
    :goto_0
    const/4 v0, 0x0

    .line 40
    const/4 v1, 0x2

    .line 41
    invoke-static {p2, p1, v0, v1, p3}, Lp5/l$a;->b(Lp5/l;Landroid/graphics/drawable/Drawable;ZILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->j:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->setMiddleSummary(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const/4 p1, 0x1

    .line 50
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->setMiddleTitleSingleLine(Z)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->K()Ljava/text/SimpleDateFormat;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    new-instance p3, Ljava/util/Date;

    .line 58
    .line 59
    iget-wide v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->k:J

    .line 60
    .line 61
    invoke-direct {p3, v0, v1}, Ljava/util/Date;-><init>(J)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, p3}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->l:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->setMiddleTitle(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    sget-object p3, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->Middle:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 74
    .line 75
    invoke-virtual {p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->setMiddleSummaryEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->setEndTitle(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iget-boolean p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->m:Z

    .line 82
    .line 83
    if-eqz p1, :cond_1

    .line 84
    .line 85
    sget p1, Le/b;->G:I

    .line 86
    .line 87
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->setEndTitleColorByAttr(I)V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_1
    sget p1, Le/b;->t:I

    .line 92
    .line 93
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->setEndTitleColorByAttr(I)V

    .line 94
    .line 95
    .line 96
    :goto_1
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->e:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

    .line 97
    .line 98
    iget-wide v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->p:J

    .line 99
    .line 100
    new-instance p3, Ll2/b0;

    .line 101
    .line 102
    invoke-direct {p3, p1, v0, v1}, Ll2/b0;-><init>(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;J)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 106
    .line 107
    .line 108
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->n:LV2/l$j;

    .line 109
    .line 110
    invoke-virtual {p1}, LV2/l$j;->getBackgroundId()I

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-eqz p1, :cond_2

    .line 115
    .line 116
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->n:LV2/l$j;

    .line 117
    .line 118
    invoke-virtual {p1}, LV2/l$j;->getBackgroundId()I

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    invoke-virtual {p2, p1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 123
    .line 124
    .line 125
    :cond_2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->e:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

    .line 126
    .line 127
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->n:LV2/l$j;

    .line 128
    .line 129
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->o:Z

    .line 130
    .line 131
    invoke-static {p1, p2, p3, v0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->T(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;LV2/l$j;Z)V

    .line 132
    .line 133
    .line 134
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/e0$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;

    .line 4
    .line 5
    check-cast p3, LN4/P$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b$a;->b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
