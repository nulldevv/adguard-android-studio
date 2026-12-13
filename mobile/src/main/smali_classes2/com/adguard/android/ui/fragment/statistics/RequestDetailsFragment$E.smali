.class public final Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E;
.super Lkotlin/jvm/internal/r;
.source "RequestDetailsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->N0(LT2/g$b$b;ILjava/lang/String;)LN4/Q;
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

.field public final synthetic i:LT2/g$b$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/g$b$b<",
            "*>;"
        }
    .end annotation
.end field

.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;",
            "LT2/g$b$b<",
            "*>;I",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E;->i:LT2/g$b$b;

    .line 4
    .line 5
    iput p3, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E;->j:I

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E;->k:Ljava/lang/String;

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
.method public final a(LN4/J;)V
    .locals 5

    .line 1
    const-string v0, "$this$linearRecycler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lh5/a;->a:Lh5/a;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 9
    .line 10
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->K(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x0

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    const-string v1, "progress"

    .line 18
    .line 19
    invoke-static {v1}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    move-object v1, v2

    .line 23
    :cond_0
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 24
    .line 25
    invoke-static {v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)Landroidx/recyclerview/widget/RecyclerView;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    if-nez v3, :cond_1

    .line 30
    .line 31
    const-string v3, "recyclerView"

    .line 32
    .line 33
    invoke-static {v3}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move-object v2, v3

    .line 38
    :goto_0
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E$a;

    .line 39
    .line 40
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 41
    .line 42
    invoke-direct {v3, v4}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1, v2, v3}, Lh5/a;->m(Landroid/view/View;Landroid/view/View;Lt7/a;)Landroid/animation/Animator;

    .line 46
    .line 47
    .line 48
    sget-object v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E$b;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E$b;

    .line 49
    .line 50
    invoke-virtual {p1, v0}, LN4/a;->q(Lkotlin/jvm/functions/Function1;)V

    .line 51
    .line 52
    .line 53
    sget-object v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E$c;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E$c;

    .line 54
    .line 55
    invoke-virtual {p1, v0}, LN4/a;->N(Lkotlin/jvm/functions/Function1;)V

    .line 56
    .line 57
    .line 58
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E$d;

    .line 59
    .line 60
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 61
    .line 62
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E;->i:LT2/g$b$b;

    .line 63
    .line 64
    iget v3, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E;->j:I

    .line 65
    .line 66
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E;->k:Ljava/lang/String;

    .line 67
    .line 68
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v0}, LN4/a;->r(Lkotlin/jvm/functions/Function1;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/J;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E;->a(LN4/J;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
