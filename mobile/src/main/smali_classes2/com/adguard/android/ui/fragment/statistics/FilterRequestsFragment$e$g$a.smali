.class public final Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g$a;
.super Lkotlin/jvm/internal/r;
.source "FilterRequestsFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;I)V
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

.field public final synthetic j:Ld3/a;


# direct methods
.method public constructor <init>(ILcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g$a;->e:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g$a;->i:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g$a;->j:Ld3/a;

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
    .locals 4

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
    const/4 p3, 0x0

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object p2, p3

    .line 25
    :goto_0
    if-eqz p2, :cond_2

    .line 26
    .line 27
    iget p1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g$a;->e:I

    .line 28
    .line 29
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g$a;->i:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g$a;->j:Ld3/a;

    .line 32
    .line 33
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;->setMiddleTitle(I)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->L(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LV2/k;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2}, LV2/k;->j()Ljava/util/Set;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-interface {v2, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g$a$a;

    .line 49
    .line 50
    invoke-direct {v3, v0, v1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g$a$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2, v2, v3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;->t(ZLkotlin/jvm/functions/Function1;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;->setCompoundButtonTalkback(I)V

    .line 57
    .line 58
    .line 59
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->I(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)Ljava/util/Map;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-nez v0, :cond_1

    .line 68
    .line 69
    new-instance v0, LC5/b;

    .line 70
    .line 71
    const/4 v2, 0x1

    .line 72
    invoke-direct {v0, p3, v2, p3}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 73
    .line 74
    .line 75
    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    :cond_1
    check-cast v0, LC5/b;

    .line 79
    .line 80
    new-instance p1, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g$a$b;

    .line 81
    .line 82
    invoke-direct {p1, p2}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g$a$b;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, p1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    :cond_2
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
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g$a;->a(LN4/e0$a;Landroid/view/View;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
