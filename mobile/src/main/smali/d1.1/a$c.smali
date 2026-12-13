.class public final Ld1/a$c;
.super Lkotlin/jvm/internal/r;
.source "AggregatedAppStatisticsAssistant.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld1/a;->d(LL5/l;)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lh4/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lh4/e;",
        "row",
        "Le7/E;",
        "a",
        "(Lh4/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ld1/a;

.field public final synthetic i:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lc1/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ld1/a;Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld1/a;",
            "Ljava/util/ArrayList<",
            "Lc1/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ld1/a$c;->e:Ld1/a;

    .line 2
    .line 3
    iput-object p2, p0, Ld1/a$c;->i:Ljava/util/ArrayList;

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
.method public final a(Lh4/e;)V
    .locals 11

    .line 1
    const-string v0, "row"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    sget-object v0, Ld1/a$b;->ColumnPackageName:Ld1/a$b;

    .line 7
    .line 8
    invoke-virtual {v0}, Ld1/a$b;->getKey()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {p1, v0}, Lh4/e;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    sget-object v0, Ld1/a$b;->ColumnNetworkType:Ld1/a$b;

    .line 17
    .line 18
    invoke-virtual {v0}, Ld1/a$b;->getKey()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {p1, v0}, Lh4/e;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v2, :cond_4

    .line 27
    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_0
    sget-object v1, Ld1/a$b;->ColumnBlockedAds:Ld1/a$b;

    .line 32
    .line 33
    invoke-virtual {v1}, Ld1/a$b;->getKey()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-interface {p1, v1}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const-wide/16 v3, 0x0

    .line 42
    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 46
    .line 47
    .line 48
    move-result-wide v5

    .line 49
    goto :goto_0

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    goto :goto_3

    .line 52
    :cond_1
    move-wide v5, v3

    .line 53
    :goto_0
    sget-object v1, Ld1/a$b;->ColumnBlockedTrackers:Ld1/a$b;

    .line 54
    .line 55
    invoke-virtual {v1}, Ld1/a$b;->getKey()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-interface {p1, v1}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    if-eqz v1, :cond_2

    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 66
    .line 67
    .line 68
    move-result-wide v7

    .line 69
    goto :goto_1

    .line 70
    :cond_2
    move-wide v7, v3

    .line 71
    :goto_1
    sget-object v1, Ld1/a$b;->ColumnTotalRequests:Ld1/a$b;

    .line 72
    .line 73
    invoke-virtual {v1}, Ld1/a$b;->getKey()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-interface {p1, v1}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-eqz p1, :cond_3

    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 84
    .line 85
    .line 86
    move-result-wide v3

    .line 87
    :cond_3
    move-wide v9, v3

    .line 88
    new-instance p1, Lc1/a;

    .line 89
    .line 90
    iget-object v1, p0, Ld1/a$c;->e:Ld1/a;

    .line 91
    .line 92
    invoke-static {v1}, Ld1/a;->b(Ld1/a;)Lc1/l;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    invoke-interface {v1, v0}, Lc1/l;->a(I)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    move-object v1, p1

    .line 105
    move-wide v4, v5

    .line 106
    move-wide v6, v7

    .line 107
    move-wide v8, v9

    .line 108
    invoke-direct/range {v1 .. v9}, Lc1/a;-><init>(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;JJJ)V

    .line 109
    .line 110
    .line 111
    iget-object v0, p0, Ld1/a$c;->i:Ljava/util/ArrayList;

    .line 112
    .line 113
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 114
    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_4
    :goto_2
    return-void

    .line 118
    :goto_3
    invoke-static {}, Ld1/a;->a()LC3/n;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    const-string v1, "An error occurred while accessing the cursor\'s row"

    .line 123
    .line 124
    invoke-interface {v0, v1, p1}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 125
    .line 126
    .line 127
    :goto_4
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lh4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ld1/a$c;->a(Lh4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
