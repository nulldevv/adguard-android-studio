.class public final Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k$a;
.super Lkotlin/jvm/internal/r;
.source "FilterRequestsFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/e;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k$a$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/o<",
        "LN4/e0$a;",
        "Landroid/view/View;",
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
        "Landroid/view/View;",
        "view",
        "LN4/P$b;",
        "LN4/P;",
        "<anonymous parameter 1>",
        "Le7/E;",
        "a",
        "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:I

.field public final synthetic i:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

.field public final synthetic j:LG/e;


# direct methods
.method public constructor <init>(ILcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/e;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k$a;->e:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k$a;->i:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k$a;->j:LG/e;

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


# virtual methods
.method public final a(LN4/e0$a;Landroid/view/View;LN4/P$b;)V
    .locals 3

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
    instance-of p1, p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p2, 0x0

    .line 24
    :goto_0
    if-eqz p2, :cond_3

    .line 25
    .line 26
    iget p1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k$a;->e:I

    .line 27
    .line 28
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k$a;->i:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    .line 29
    .line 30
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k$a;->j:LG/e;

    .line 31
    .line 32
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;->setMiddleTitle(I)V

    .line 33
    .line 34
    .line 35
    invoke-static {p3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->L(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LV2/k;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1}, LV2/k;->g()Ljava/util/Set;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k$a$a;

    .line 48
    .line 49
    invoke-direct {v2, p3, v0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k$a$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/e;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2, v1, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;->t(ZLkotlin/jvm/functions/Function1;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;->setCompoundButtonTalkback(I)V

    .line 56
    .line 57
    .line 58
    sget-object p1, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k$a$d;->a:[I

    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    aget p1, p1, v0

    .line 65
    .line 66
    const/4 v0, 0x1

    .line 67
    if-eq p1, v0, :cond_2

    .line 68
    .line 69
    const/4 v0, 0x2

    .line 70
    if-eq p1, v0, :cond_1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    invoke-static {p3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->E(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LC5/b;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    new-instance p3, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k$a$c;

    .line 78
    .line 79
    invoke-direct {p3, p2}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k$a$c;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, p3}, LC5/b;->e(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_2
    invoke-static {p3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->F(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LC5/b;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    new-instance p3, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k$a$b;

    .line 91
    .line 92
    invoke-direct {p3, p2}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k$a$b;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, p3}, LC5/b;->e(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_3
    :goto_1
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/e0$a;

    .line 2
    .line 3
    check-cast p2, Landroid/view/View;

    .line 4
    .line 5
    check-cast p3, LN4/P$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k$a;->a(LN4/e0$a;Landroid/view/View;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
