.class public final Lb2/x$e;
.super Lkotlin/jvm/internal/r;
.source "RelatedToImportExportSettingsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/x;->i(Landroid/view/View;Ly4/p;Landroidx/recyclerview/widget/RecyclerView;LC5/c;Lt7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroid/view/View;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroid/view/View;",
        "it",
        "Le7/E;",
        "a",
        "(Landroid/view/View;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ly4/p;

.field public final synthetic i:LC5/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/c<",
            "Lb2/r;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic k:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ly4/p;LC5/c;Landroidx/recyclerview/widget/RecyclerView;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly4/p;",
            "LC5/c<",
            "Lb2/r;",
            ">;",
            "Landroidx/recyclerview/widget/RecyclerView;",
            "Lt7/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb2/x$e;->e:Ly4/p;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/x$e;->i:LC5/c;

    .line 4
    .line 5
    iput-object p3, p0, Lb2/x$e;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    iput-object p4, p0, Lb2/x$e;->k:Lt7/a;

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
.method public final a(Landroid/view/View;)V
    .locals 7

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lb2/x$e;->e:Ly4/p;

    .line 7
    .line 8
    instance-of v0, p1, Landroidx/activity/ComponentActivity;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    check-cast p1, Landroidx/activity/ComponentActivity;

    .line 14
    .line 15
    sget v0, Li3/f;->y:I

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Landroid/widget/LinearLayout;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    const/4 v1, 0x0

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    move-object p1, v0

    .line 33
    :goto_0
    instance-of v2, p1, Landroid/view/ViewGroup;

    .line 34
    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    check-cast p1, Landroid/view/ViewGroup;

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move-object p1, v0

    .line 41
    :goto_1
    if-nez p1, :cond_3

    .line 42
    .line 43
    return-void

    .line 44
    :cond_3
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    move v3, v1

    .line 49
    :goto_2
    if-ge v3, v2, :cond_5

    .line 50
    .line 51
    invoke-virtual {p1, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    instance-of v5, v4, Landroid/widget/Button;

    .line 56
    .line 57
    if-eqz v5, :cond_4

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_5
    move-object v4, v0

    .line 64
    :goto_3
    check-cast v4, Landroid/widget/Button;

    .line 65
    .line 66
    if-nez v4, :cond_6

    .line 67
    .line 68
    return-void

    .line 69
    :cond_6
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    move v3, v1

    .line 74
    :goto_4
    if-ge v3, v2, :cond_8

    .line 75
    .line 76
    invoke-virtual {p1, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    instance-of v6, v5, Landroid/widget/ProgressBar;

    .line 81
    .line 82
    if-eqz v6, :cond_7

    .line 83
    .line 84
    move-object v0, v5

    .line 85
    goto :goto_5

    .line 86
    :cond_7
    add-int/lit8 v3, v3, 0x1

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_8
    :goto_5
    check-cast v0, Landroid/widget/ProgressBar;

    .line 90
    .line 91
    if-nez v0, :cond_9

    .line 92
    .line 93
    return-void

    .line 94
    :cond_9
    iget-object p1, p0, Lb2/x$e;->i:LC5/c;

    .line 95
    .line 96
    new-instance v2, Lb2/r;

    .line 97
    .line 98
    iget-object v3, p0, Lb2/x$e;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 99
    .line 100
    invoke-direct {v2, v0, v4, v3}, Lb2/r;-><init>(Landroid/widget/ProgressBar;Landroid/widget/Button;Landroidx/recyclerview/widget/RecyclerView;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, v2}, LC5/c;->b(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    iget-object p1, p0, Lb2/x$e;->k:Lt7/a;

    .line 107
    .line 108
    invoke-interface {p1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    check-cast p1, Ljava/lang/Boolean;

    .line 113
    .line 114
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    if-eqz p1, :cond_a

    .line 119
    .line 120
    goto :goto_6

    .line 121
    :cond_a
    const/16 v1, 0x8

    .line 122
    .line 123
    :goto_6
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 124
    .line 125
    .line 126
    xor-int/lit8 p1, p1, 0x1

    .line 127
    .line 128
    invoke-virtual {v4, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 129
    .line 130
    .line 131
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb2/x$e;->a(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
