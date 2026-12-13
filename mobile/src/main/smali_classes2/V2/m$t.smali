.class public final LV2/m$t;
.super Lkotlin/jvm/internal/r;
.source "StatisticsViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV2/m;->s(Lh1/a;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;LV2/m$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lh1/a;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lh1/a;",
        "it",
        "Le7/E;",
        "a",
        "(Lh1/a;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LV2/m$a;


# direct methods
.method public constructor <init>(LV2/m$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV2/m$t;->e:LV2/m$a;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Lh1/a;)V
    .locals 5

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LV2/m$t;->e:LV2/m$a;

    .line 7
    .line 8
    invoke-virtual {v0}, LV2/m$a;->h()LV2/m$h;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, LV2/m$h;->a()J

    .line 13
    .line 14
    .line 15
    move-result-wide v1

    .line 16
    invoke-virtual {p1}, Lh1/a;->b()J

    .line 17
    .line 18
    .line 19
    move-result-wide v3

    .line 20
    add-long/2addr v1, v3

    .line 21
    invoke-virtual {v0, v1, v2}, LV2/m$h;->d(J)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LV2/m$t;->e:LV2/m$a;

    .line 25
    .line 26
    invoke-virtual {v0}, LV2/m$a;->h()LV2/m$h;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, LV2/m$h;->b()J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    invoke-virtual {p1}, Lh1/a;->d()J

    .line 35
    .line 36
    .line 37
    move-result-wide v3

    .line 38
    add-long/2addr v1, v3

    .line 39
    invoke-virtual {v0, v1, v2}, LV2/m$h;->e(J)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, LV2/m$t;->e:LV2/m$a;

    .line 43
    .line 44
    invoke-virtual {v0}, LV2/m$a;->h()LV2/m$h;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, LV2/m$h;->c()J

    .line 49
    .line 50
    .line 51
    move-result-wide v1

    .line 52
    invoke-virtual {p1}, Lh1/a;->p()J

    .line 53
    .line 54
    .line 55
    move-result-wide v3

    .line 56
    add-long/2addr v1, v3

    .line 57
    invoke-virtual {v0, v1, v2}, LV2/m$h;->f(J)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, LV2/m$t;->e:LV2/m$a;

    .line 61
    .line 62
    invoke-virtual {v0}, LV2/m$a;->q()Ljava/util/HashMap;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p1}, Lh1/a;->o()J

    .line 67
    .line 68
    .line 69
    move-result-wide v1

    .line 70
    invoke-virtual {p1}, Lh1/a;->b()J

    .line 71
    .line 72
    .line 73
    move-result-wide v3

    .line 74
    invoke-static {v0, v1, v2, v3, v4}, LW2/d;->a(Ljava/util/HashMap;JJ)Lm5/k;

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, LV2/m$t;->e:LV2/m$a;

    .line 78
    .line 79
    invoke-virtual {v0}, LV2/m$a;->r()Ljava/util/HashMap;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {p1}, Lh1/a;->o()J

    .line 84
    .line 85
    .line 86
    move-result-wide v1

    .line 87
    invoke-virtual {p1}, Lh1/a;->d()J

    .line 88
    .line 89
    .line 90
    move-result-wide v3

    .line 91
    invoke-static {v0, v1, v2, v3, v4}, LW2/d;->a(Ljava/util/HashMap;JJ)Lm5/k;

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, LV2/m$t;->e:LV2/m$a;

    .line 95
    .line 96
    invoke-virtual {v0}, LV2/m$a;->s()Ljava/util/HashMap;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {p1}, Lh1/a;->o()J

    .line 101
    .line 102
    .line 103
    move-result-wide v1

    .line 104
    invoke-virtual {p1}, Lh1/a;->p()J

    .line 105
    .line 106
    .line 107
    move-result-wide v3

    .line 108
    invoke-static {v0, v1, v2, v3, v4}, LW2/d;->a(Ljava/util/HashMap;JJ)Lm5/k;

    .line 109
    .line 110
    .line 111
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lh1/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LV2/m$t;->a(Lh1/a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
