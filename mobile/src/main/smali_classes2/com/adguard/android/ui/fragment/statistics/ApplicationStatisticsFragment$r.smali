.class public final Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;
.super Lkotlin/jvm/internal/r;
.source "ApplicationStatisticsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;->W(Lcom/adguard/android/ui/view/ConstructTTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LF2/g;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LF2/g;",
        "item",
        "Le7/E;",
        "a",
        "(LF2/g;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LF2/g;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:LC5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:LN4/P$b;

.field public final synthetic k:LN4/e0$a;

.field public final synthetic l:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "LF2/g;",
            "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic m:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;


# direct methods
.method public constructor <init>(LC5/b;LC5/a;LN4/P$b;LN4/e0$a;Ljava/util/Map;Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LF2/g;",
            ">;",
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "LN4/P$b;",
            "LN4/e0$a;",
            "Ljava/util/Map<",
            "LF2/g;",
            "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;",
            ">;",
            "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->i:LC5/a;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->j:LN4/P$b;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->k:LN4/e0$a;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->l:Ljava/util/Map;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->m:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a(LF2/g;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->e:LC5/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->i:LC5/a;

    .line 9
    .line 10
    invoke-virtual {v0}, LC5/a;->a()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->i:LC5/a;

    .line 23
    .line 24
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 25
    .line 26
    invoke-virtual {p1, v0}, LC5/a;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->j:LN4/P$b;

    .line 30
    .line 31
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->k:LN4/e0$a;

    .line 32
    .line 33
    invoke-virtual {p1, v0}, LN4/P$b;->n(LN4/e0$a;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    if-eqz p1, :cond_2

    .line 38
    .line 39
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->i:LC5/a;

    .line 40
    .line 41
    invoke-virtual {v0}, LC5/a;->a()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Ljava/lang/Boolean;

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-nez v0, :cond_2

    .line 52
    .line 53
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->l:Ljava/util/Map;

    .line 54
    .line 55
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;

    .line 60
    .line 61
    if-nez p1, :cond_1

    .line 62
    .line 63
    return-void

    .line 64
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->i:LC5/a;

    .line 65
    .line 66
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, LC5/a;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e;

    .line 72
    .line 73
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->m:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    .line 74
    .line 75
    invoke-direct {v0, v1, p1}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e;-><init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;)V

    .line 76
    .line 77
    .line 78
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->j:LN4/P$b;

    .line 79
    .line 80
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->k:LN4/e0$a;

    .line 81
    .line 82
    invoke-virtual {p1, v1, v0}, LN4/P$b;->e(LN4/e0$a;LN4/S;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_2
    if-nez p1, :cond_3

    .line 87
    .line 88
    return-void

    .line 89
    :cond_3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->l:Ljava/util/Map;

    .line 90
    .line 91
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    check-cast p1, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;

    .line 96
    .line 97
    if-eqz p1, :cond_4

    .line 98
    .line 99
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->j:LN4/P$b;

    .line 100
    .line 101
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->k:LN4/e0$a;

    .line 102
    .line 103
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->m:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    .line 104
    .line 105
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e;

    .line 106
    .line 107
    invoke-direct {v3, v2, p1}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e;-><init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, v1, v3}, LN4/P$b;->p(LN4/e0$a;LN4/S;)V

    .line 111
    .line 112
    .line 113
    :cond_4
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LF2/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$r;->a(LF2/g;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
