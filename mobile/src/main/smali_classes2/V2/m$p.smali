.class public final LV2/m$p;
.super Lkotlin/jvm/internal/r;
.source "StatisticsViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV2/m;->q(Lh1/a;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;LV2/m$a;)V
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
    iput-object p1, p0, LV2/m$p;->e:LV2/m$a;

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
    .locals 7

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lh1/a;->h()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-virtual {p1}, Lh1/a;->i()J

    .line 11
    .line 12
    .line 13
    move-result-wide v2

    .line 14
    add-long/2addr v0, v2

    .line 15
    iget-object v2, p0, LV2/m$p;->e:LV2/m$a;

    .line 16
    .line 17
    invoke-virtual {v2}, LV2/m$a;->f()LV2/m$d;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2}, LV2/m$d;->a()J

    .line 22
    .line 23
    .line 24
    move-result-wide v3

    .line 25
    add-long/2addr v3, v0

    .line 26
    invoke-virtual {v2, v3, v4}, LV2/m$d;->c(J)V

    .line 27
    .line 28
    .line 29
    iget-object v2, p0, LV2/m$p;->e:LV2/m$a;

    .line 30
    .line 31
    invoke-virtual {v2}, LV2/m$a;->f()LV2/m$d;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, LV2/m$d;->b()J

    .line 36
    .line 37
    .line 38
    move-result-wide v3

    .line 39
    invoke-virtual {p1}, Lh1/a;->m()J

    .line 40
    .line 41
    .line 42
    move-result-wide v5

    .line 43
    add-long/2addr v3, v5

    .line 44
    invoke-virtual {v2, v3, v4}, LV2/m$d;->d(J)V

    .line 45
    .line 46
    .line 47
    iget-object v2, p0, LV2/m$p;->e:LV2/m$a;

    .line 48
    .line 49
    invoke-virtual {v2}, LV2/m$a;->l()Ljava/util/HashMap;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {p1}, Lh1/a;->o()J

    .line 54
    .line 55
    .line 56
    move-result-wide v3

    .line 57
    invoke-static {v2, v3, v4, v0, v1}, LW2/d;->a(Ljava/util/HashMap;JJ)Lm5/k;

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, LV2/m$p;->e:LV2/m$a;

    .line 61
    .line 62
    invoke-virtual {v0}, LV2/m$a;->m()Ljava/util/HashMap;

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
    invoke-virtual {p1}, Lh1/a;->m()J

    .line 71
    .line 72
    .line 73
    move-result-wide v3

    .line 74
    invoke-static {v0, v1, v2, v3, v4}, LW2/d;->a(Ljava/util/HashMap;JJ)Lm5/k;

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lh1/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LV2/m$p;->a(Lh1/a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
