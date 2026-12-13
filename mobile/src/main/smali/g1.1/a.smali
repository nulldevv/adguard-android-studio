.class public final Lg1/a;
.super Lg1/b;
.source "CurrentProtectionSessionStrategy.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lg1/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0018\u00002\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJO\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u001dR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0017\u0010\u001f\u001a\u0004\u0008 \u0010!\"\u0004\u0008\"\u0010#R\"\u0010\u000f\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0015\u0010\u001f\u001a\u0004\u0008$\u0010!\"\u0004\u0008%\u0010#R\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008&\u0010\u001f\u001a\u0004\u0008\'\u0010!\"\u0004\u0008(\u0010#R\"\u0010\u0010\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008 \u0010\u001f\u001a\u0004\u0008)\u0010!\"\u0004\u0008*\u0010#\u00a8\u0006+"
    }
    d2 = {
        "Lg1/a;",
        "Lg1/b;",
        "Lm3/e;",
        "bus",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Lm3/e;Lm3/N;)V",
        "Lc1/k;",
        "data",
        "Le7/E;",
        "b",
        "(Lc1/k;)V",
        "",
        "blockedAds",
        "blockedTrackers",
        "blockedThreats",
        "totalRequests",
        "bytesSent",
        "bytesReceived",
        "bytesSaved",
        "d",
        "(Lc1/k;JJJJJJJ)V",
        "c",
        "()V",
        "a",
        "j",
        "Lm3/e;",
        "Lm3/O;",
        "Lm3/O;",
        "notifications",
        "J",
        "f",
        "()J",
        "setBlockedAds",
        "(J)V",
        "h",
        "setBlockedTrackers",
        "e",
        "i",
        "setBytesSaved",
        "g",
        "setBlockedThreats",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lm3/e;

.field public final b:Lm3/O;

.field public c:J

.field public d:J

.field public e:J

.field public f:J


# direct methods
.method public constructor <init>(Lm3/e;Lm3/N;)V
    .locals 7

    .line 1
    const-string v0, "bus"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "threading"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lg1/b;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lg1/a;->a:Lm3/e;

    .line 15
    .line 16
    new-instance p1, Lm3/O;

    .line 17
    .line 18
    invoke-interface {p2}, Lm3/N;->getBackground()Lm3/P;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const-wide/32 v3, 0xea60

    .line 23
    .line 24
    .line 25
    const-wide/32 v5, 0xea60

    .line 26
    .line 27
    .line 28
    move-object v1, p1

    .line 29
    invoke-direct/range {v1 .. v6}, Lm3/O;-><init>(Lm3/P;JJ)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lg1/a;->b:Lm3/O;

    .line 33
    .line 34
    return-void
.end method

.method public static final synthetic e(Lg1/a;)Lm3/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lg1/a;->a:Lm3/e;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lg1/a;->c:J

    .line 4
    .line 5
    iput-wide v0, p0, Lg1/a;->d:J

    .line 6
    .line 7
    iput-wide v0, p0, Lg1/a;->e:J

    .line 8
    .line 9
    invoke-virtual {p0}, Lg1/a;->j()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public b(Lc1/k;)V
    .locals 4

    .line 1
    const-string v0, "data"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lg1/a;->c:J

    .line 7
    .line 8
    invoke-virtual {p1}, Lc1/k;->b()J

    .line 9
    .line 10
    .line 11
    move-result-wide v2

    .line 12
    add-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lg1/a;->c:J

    .line 14
    .line 15
    iget-wide v0, p0, Lg1/a;->d:J

    .line 16
    .line 17
    invoke-virtual {p1}, Lc1/k;->d()J

    .line 18
    .line 19
    .line 20
    move-result-wide v2

    .line 21
    add-long/2addr v0, v2

    .line 22
    iput-wide v0, p0, Lg1/a;->d:J

    .line 23
    .line 24
    iget-wide v0, p0, Lg1/a;->e:J

    .line 25
    .line 26
    invoke-virtual {p1}, Lc1/k;->f()J

    .line 27
    .line 28
    .line 29
    move-result-wide v2

    .line 30
    add-long/2addr v0, v2

    .line 31
    iput-wide v0, p0, Lg1/a;->e:J

    .line 32
    .line 33
    iget-wide v0, p0, Lg1/a;->f:J

    .line 34
    .line 35
    invoke-virtual {p1}, Lc1/k;->c()J

    .line 36
    .line 37
    .line 38
    move-result-wide v2

    .line 39
    add-long/2addr v0, v2

    .line 40
    iput-wide v0, p0, Lg1/a;->f:J

    .line 41
    .line 42
    invoke-virtual {p0}, Lg1/a;->j()V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public c()V
    .locals 0

    .line 1
    return-void
.end method

.method public d(Lc1/k;JJJJJJJ)V
    .locals 0

    .line 1
    const-string p6, "data"

    .line 2
    .line 3
    invoke-static {p1, p6}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide p6, p0, Lg1/a;->c:J

    .line 7
    .line 8
    add-long/2addr p6, p2

    .line 9
    iput-wide p6, p0, Lg1/a;->c:J

    .line 10
    .line 11
    iget-wide p1, p0, Lg1/a;->d:J

    .line 12
    .line 13
    add-long/2addr p1, p4

    .line 14
    iput-wide p1, p0, Lg1/a;->d:J

    .line 15
    .line 16
    iget-wide p1, p0, Lg1/a;->e:J

    .line 17
    .line 18
    add-long/2addr p1, p14

    .line 19
    iput-wide p1, p0, Lg1/a;->e:J

    .line 20
    .line 21
    invoke-virtual {p0}, Lg1/a;->j()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final f()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lg1/a;->c:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final g()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lg1/a;->f:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final h()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lg1/a;->d:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final i()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lg1/a;->e:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final j()V
    .locals 2

    .line 1
    iget-object v0, p0, Lg1/a;->b:Lm3/O;

    .line 2
    .line 3
    new-instance v1, Lg1/a$b;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lg1/a$b;-><init>(Lg1/a;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lm3/O;->t(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
