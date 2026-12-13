.class public final Lh1/c$n;
.super Lkotlin/jvm/internal/r;
.source "SimplifiedConnectionsStatisticsReducer.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh1/c;->m(Ljava/util/Map;J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Le7/n<",
        "+",
        "Ljava/lang/Long;",
        "+",
        "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        ">;",
        "Lh1/a;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n\u00a2\u0006\u0004\u0008\u0007\u0010\u0008"
    }
    d2 = {
        "Le7/n;",
        "",
        "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "averageTimeToNetworkType",
        "Lh1/a;",
        "<anonymous parameter 1>",
        "",
        "a",
        "(Le7/n;Lh1/a;)Ljava/lang/Boolean;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lz7/k;

.field public final synthetic i:Le7/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Le7/n<",
            "Ljava/lang/Long;",
            "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lz7/k;Le7/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz7/k;",
            "Le7/n<",
            "Ljava/lang/Long;",
            "+",
            "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lh1/c$n;->e:Lz7/k;

    .line 2
    .line 3
    iput-object p2, p0, Lh1/c$n;->i:Le7/n;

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
.method public final a(Le7/n;Lh1/a;)Ljava/lang/Boolean;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Le7/n<",
            "Ljava/lang/Long;",
            "+",
            "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
            ">;",
            "Lh1/a;",
            ")",
            "Ljava/lang/Boolean;"
        }
    .end annotation

    .line 1
    const-string v0, "averageTimeToNetworkType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "<anonymous parameter 1>"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lh1/c$n;->e:Lz7/k;

    .line 12
    .line 13
    invoke-virtual {p2}, Lz7/i;->b()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iget-object p2, p0, Lh1/c$n;->e:Lz7/k;

    .line 18
    .line 19
    invoke-virtual {p2}, Lz7/i;->c()J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    invoke-virtual {p1}, Le7/n;->c()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    check-cast p2, Ljava/lang/Number;

    .line 28
    .line 29
    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    .line 30
    .line 31
    .line 32
    move-result-wide v4

    .line 33
    cmp-long p2, v0, v4

    .line 34
    .line 35
    if-gtz p2, :cond_0

    .line 36
    .line 37
    cmp-long p2, v4, v2

    .line 38
    .line 39
    if-gtz p2, :cond_0

    .line 40
    .line 41
    iget-object p2, p0, Lh1/c$n;->i:Le7/n;

    .line 42
    .line 43
    invoke-virtual {p2}, Le7/n;->d()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {p1}, Le7/n;->d()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-ne p2, p1, :cond_0

    .line 52
    .line 53
    const/4 p1, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    const/4 p1, 0x0

    .line 56
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Le7/n;

    .line 2
    .line 3
    check-cast p2, Lh1/a;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lh1/c$n;->a(Le7/n;Lh1/a;)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
