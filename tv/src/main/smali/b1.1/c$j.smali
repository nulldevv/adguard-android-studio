.class public final Lb1/c$j;
.super Lkotlin/jvm/internal/r;
.source "SimplifiedConnectionsStatisticsReducer.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb1/c;->j(ZLcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;JJJJJJJJJ)Lb1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Lm6/n<",
        "+",
        "Ljava/lang/Long;",
        "+",
        "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        ">;",
        "Lb1/a;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n\u00a2\u0006\u0004\u0008\u0007\u0010\u0008"
    }
    d2 = {
        "Lm6/n;",
        "",
        "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "averageTimeToNetworkType",
        "Lb1/a;",
        "stats",
        "",
        "a",
        "(Lm6/n;Lb1/a;)Ljava/lang/Boolean;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LH6/k;

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;


# direct methods
.method public constructor <init>(LH6/k;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb1/c$j;->e:LH6/k;

    .line 2
    .line 3
    iput-object p2, p0, Lb1/c$j;->i:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Lm6/n;Lb1/a;)Ljava/lang/Boolean;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm6/n<",
            "Ljava/lang/Long;",
            "+",
            "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
            ">;",
            "Lb1/a;",
            ")",
            "Ljava/lang/Boolean;"
        }
    .end annotation

    .line 1
    const-string v0, "averageTimeToNetworkType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "stats"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lb1/c$j;->e:LH6/k;

    .line 13
    .line 14
    invoke-virtual {v0}, LH6/i;->b()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    iget-object v2, p0, Lb1/c$j;->e:LH6/k;

    .line 19
    .line 20
    invoke-virtual {v2}, LH6/i;->c()J

    .line 21
    .line 22
    .line 23
    move-result-wide v2

    .line 24
    invoke-virtual {p1}, Lm6/n;->c()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Ljava/lang/Number;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 31
    .line 32
    .line 33
    move-result-wide v4

    .line 34
    cmp-long p1, v0, v4

    .line 35
    .line 36
    if-gtz p1, :cond_0

    .line 37
    .line 38
    cmp-long p1, v4, v2

    .line 39
    .line 40
    if-gtz p1, :cond_0

    .line 41
    .line 42
    invoke-virtual {p2}, Lb1/a;->f()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iget-object p2, p0, Lb1/c$j;->i:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 47
    .line 48
    if-ne p1, p2, :cond_0

    .line 49
    .line 50
    const/4 p1, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/4 p1, 0x0

    .line 53
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lm6/n;

    .line 2
    .line 3
    check-cast p2, Lb1/a;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lb1/c$j;->a(Lm6/n;Lb1/a;)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
