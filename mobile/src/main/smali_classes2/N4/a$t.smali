.class public final LN4/a$t;
.super Lkotlin/jvm/internal/r;
.source "AbstractRecyclerPackager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN4/a;->H(Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;)Le7/E;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LN4/a0;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0006\u001a\u00020\u0005\"\u000c\u0008\u0000\u0010\u0002*\u00020\u0000*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n\u00a2\u0006\u0004\u0008\u0006\u0010\u0007"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;",
        "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;",
        "T",
        "LN4/a0;",
        "handler",
        "Le7/E;",
        "a",
        "(LN4/a0;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LN4/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LN4/a<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic i:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic j:LN4/P$d;

.field public final synthetic k:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/google/android/material/snackbar/Snackbar;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;


# direct methods
.method public constructor <init>(LN4/a;Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN4/a<",
            "TT;>;",
            "Landroidx/recyclerview/widget/RecyclerView;",
            "LN4/P$d;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/google/android/material/snackbar/Snackbar;",
            "Le7/E;",
            ">;",
            "Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LN4/a$t;->e:LN4/a;

    .line 2
    .line 3
    iput-object p2, p0, LN4/a$t;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    iput-object p3, p0, LN4/a$t;->j:LN4/P$d;

    .line 6
    .line 7
    iput-object p4, p0, LN4/a$t;->k:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    iput-object p5, p0, LN4/a$t;->l:Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(LN4/a0;)V
    .locals 4

    .line 1
    const-string v0, "handler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LN4/m;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, LN4/a$t;->e:LN4/a;

    .line 11
    .line 12
    check-cast p1, LN4/m;

    .line 13
    .line 14
    iget-object v1, p0, LN4/a$t;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 15
    .line 16
    iget-object v2, p0, LN4/a$t;->j:LN4/P$d;

    .line 17
    .line 18
    iget-object v3, p0, LN4/a$t;->k:Lkotlin/jvm/functions/Function1;

    .line 19
    .line 20
    invoke-static {v0, p1, v1, v2, v3}, LN4/a;->h(LN4/a;LN4/m;Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;)LR4/k;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object v0, p0, LN4/a$t;->l:Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    new-instance v1, LN4/a$t$a;

    .line 29
    .line 30
    invoke-direct {v1, p1}, LN4/a$t$a;-><init>(LR4/k;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;->a(Lt7/a;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    :cond_0
    if-eqz v0, :cond_5

    .line 37
    .line 38
    new-instance v1, LN4/a$t$b;

    .line 39
    .line 40
    invoke-direct {v1, p1}, LN4/a$t$b;-><init>(LR4/k;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;->b(Lt7/a;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    instance-of v0, p1, LN4/l;

    .line 48
    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    iget-object v0, p0, LN4/a$t;->e:LN4/a;

    .line 52
    .line 53
    check-cast p1, LN4/l;

    .line 54
    .line 55
    iget-object v1, p0, LN4/a$t;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 56
    .line 57
    iget-object v2, p0, LN4/a$t;->j:LN4/P$d;

    .line 58
    .line 59
    iget-object v3, p0, LN4/a$t;->k:Lkotlin/jvm/functions/Function1;

    .line 60
    .line 61
    invoke-static {v0, p1, v1, v2, v3}, LN4/a;->g(LN4/a;LN4/l;Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;)LR4/j;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iget-object v0, p0, LN4/a$t;->l:Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;

    .line 66
    .line 67
    if-eqz v0, :cond_2

    .line 68
    .line 69
    new-instance v1, LN4/a$t$c;

    .line 70
    .line 71
    invoke-direct {v1, p1}, LN4/a$t$c;-><init>(LR4/j;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;->a(Lt7/a;)Ljava/util/List;

    .line 75
    .line 76
    .line 77
    :cond_2
    if-eqz v0, :cond_5

    .line 78
    .line 79
    new-instance v1, LN4/a$t$d;

    .line 80
    .line 81
    invoke-direct {v1, p1}, LN4/a$t$d;-><init>(LR4/j;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;->b(Lt7/a;)Ljava/util/List;

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_3
    instance-of v0, p1, LN4/f;

    .line 89
    .line 90
    if-eqz v0, :cond_5

    .line 91
    .line 92
    iget-object v0, p0, LN4/a$t;->e:LN4/a;

    .line 93
    .line 94
    check-cast p1, LN4/f;

    .line 95
    .line 96
    iget-object v1, p0, LN4/a$t;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 97
    .line 98
    iget-object v2, p0, LN4/a$t;->j:LN4/P$d;

    .line 99
    .line 100
    iget-object v3, p0, LN4/a$t;->k:Lkotlin/jvm/functions/Function1;

    .line 101
    .line 102
    invoke-static {v0, p1, v1, v2, v3}, LN4/a;->f(LN4/a;LN4/f;Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;)LR4/b;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    iget-object v0, p0, LN4/a$t;->l:Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;

    .line 107
    .line 108
    if-eqz v0, :cond_4

    .line 109
    .line 110
    new-instance v1, LN4/a$t$e;

    .line 111
    .line 112
    invoke-direct {v1, p1}, LN4/a$t$e;-><init>(LR4/b;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;->a(Lt7/a;)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    :cond_4
    if-eqz v0, :cond_5

    .line 119
    .line 120
    new-instance v1, LN4/a$t$f;

    .line 121
    .line 122
    invoke-direct {v1, p1}, LN4/a$t$f;-><init>(LR4/b;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;->b(Lt7/a;)Ljava/util/List;

    .line 126
    .line 127
    .line 128
    :cond_5
    :goto_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/a0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN4/a$t;->a(LN4/a0;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
