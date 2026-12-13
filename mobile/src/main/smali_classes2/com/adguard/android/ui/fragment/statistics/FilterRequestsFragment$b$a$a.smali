.class public final Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$b$a$a;
.super Lkotlin/jvm/internal/r;
.source "FilterRequestsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$b$a;->a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;LN4/P$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;",
        "<anonymous parameter 0>",
        "Le7/E;",
        "a",
        "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$b$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$b$a$a;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;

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
.method public final a(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V
    .locals 4

    .line 1
    const-string v0, "<anonymous parameter 0>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$b$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->L(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LV2/k;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, LV2/k;->A()V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$b$a$a;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;

    .line 16
    .line 17
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$b$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->L(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LV2/k;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, LV2/k;->o()LV2/o;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->Q(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LV2/o;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;->setStateQuietly(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V

    .line 32
    .line 33
    .line 34
    sget-object p1, LV2/k;->k:LV2/k$a;

    .line 35
    .line 36
    invoke-virtual {p1}, LV2/k$a;->a()Ljava/util/Set;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$b$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    .line 41
    .line 42
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Ld3/a;

    .line 57
    .line 58
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->I(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)Ljava/util/Map;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, LC5/b;

    .line 67
    .line 68
    if-eqz v2, :cond_0

    .line 69
    .line 70
    invoke-virtual {v2}, LC5/b;->a()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 75
    .line 76
    if-eqz v2, :cond_0

    .line 77
    .line 78
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->L(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LV2/k;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-virtual {v3}, LV2/k;->j()Ljava/util/Set;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-interface {v3, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_1
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$b$a$a;->a(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
