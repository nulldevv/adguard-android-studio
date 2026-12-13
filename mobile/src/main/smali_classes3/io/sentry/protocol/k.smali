.class public final Lio/sentry/protocol/k;
.super Ljava/lang/Object;
.source "MetricSummary.java"

# interfaces
.implements Lio/sentry/r0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/sentry/protocol/k$a;
    }
.end annotation


# instance fields
.field public e:D

.field public i:D

.field public j:D

.field public k:I

.field public l:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public m:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(DDDILjava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(DDDI",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p8, p0, Lio/sentry/protocol/k;->l:Ljava/util/Map;

    .line 4
    iput-wide p1, p0, Lio/sentry/protocol/k;->e:D

    .line 5
    iput-wide p3, p0, Lio/sentry/protocol/k;->i:D

    .line 6
    iput p7, p0, Lio/sentry/protocol/k;->k:I

    .line 7
    iput-wide p5, p0, Lio/sentry/protocol/k;->j:D

    const/4 p1, 0x0

    .line 8
    iput-object p1, p0, Lio/sentry/protocol/k;->m:Ljava/util/Map;

    return-void
.end method

.method public static synthetic a(Lio/sentry/protocol/k;Ljava/util/Map;)Ljava/util/Map;
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/protocol/k;->l:Ljava/util/Map;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public b(I)V
    .locals 0

    .line 1
    iput p1, p0, Lio/sentry/protocol/k;->k:I

    .line 2
    .line 3
    return-void
.end method

.method public c(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lio/sentry/protocol/k;->i:D

    .line 2
    .line 3
    return-void
.end method

.method public d(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lio/sentry/protocol/k;->e:D

    .line 2
    .line 3
    return-void
.end method

.method public e(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lio/sentry/protocol/k;->j:D

    .line 2
    .line 3
    return-void
.end method

.method public f(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lio/sentry/protocol/k;->m:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V
    .locals 3

    .line 1
    invoke-interface {p1}, Lio/sentry/N0;->m()Lio/sentry/N0;

    .line 2
    .line 3
    .line 4
    const-string v0, "min"

    .line 5
    .line 6
    invoke-interface {p1, v0}, Lio/sentry/N0;->n(Ljava/lang/String;)Lio/sentry/N0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-wide v1, p0, Lio/sentry/protocol/k;->e:D

    .line 11
    .line 12
    invoke-interface {v0, v1, v2}, Lio/sentry/N0;->b(D)Lio/sentry/N0;

    .line 13
    .line 14
    .line 15
    const-string v0, "max"

    .line 16
    .line 17
    invoke-interface {p1, v0}, Lio/sentry/N0;->n(Ljava/lang/String;)Lio/sentry/N0;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-wide v1, p0, Lio/sentry/protocol/k;->i:D

    .line 22
    .line 23
    invoke-interface {v0, v1, v2}, Lio/sentry/N0;->b(D)Lio/sentry/N0;

    .line 24
    .line 25
    .line 26
    const-string v0, "sum"

    .line 27
    .line 28
    invoke-interface {p1, v0}, Lio/sentry/N0;->n(Ljava/lang/String;)Lio/sentry/N0;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-wide v1, p0, Lio/sentry/protocol/k;->j:D

    .line 33
    .line 34
    invoke-interface {v0, v1, v2}, Lio/sentry/N0;->b(D)Lio/sentry/N0;

    .line 35
    .line 36
    .line 37
    const-string v0, "count"

    .line 38
    .line 39
    invoke-interface {p1, v0}, Lio/sentry/N0;->n(Ljava/lang/String;)Lio/sentry/N0;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget v1, p0, Lio/sentry/protocol/k;->k:I

    .line 44
    .line 45
    int-to-long v1, v1

    .line 46
    invoke-interface {v0, v1, v2}, Lio/sentry/N0;->a(J)Lio/sentry/N0;

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lio/sentry/protocol/k;->l:Ljava/util/Map;

    .line 50
    .line 51
    if-eqz v0, :cond_0

    .line 52
    .line 53
    const-string v0, "tags"

    .line 54
    .line 55
    invoke-interface {p1, v0}, Lio/sentry/N0;->n(Ljava/lang/String;)Lio/sentry/N0;

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lio/sentry/protocol/k;->l:Ljava/util/Map;

    .line 59
    .line 60
    invoke-interface {p1, p2, v0}, Lio/sentry/N0;->g(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/N0;

    .line 61
    .line 62
    .line 63
    :cond_0
    invoke-interface {p1}, Lio/sentry/N0;->k()Lio/sentry/N0;

    .line 64
    .line 65
    .line 66
    return-void
.end method
