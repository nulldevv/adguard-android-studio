.class public final Lio/sentry/d2;
.super Lio/sentry/z1;
.source "SentryInstantDate.java"


# instance fields
.field public final e:Ljava/time/Instant;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-static {}, Ljava/time/Instant;->now()Ljava/time/Instant;

    move-result-object v0

    invoke-direct {p0, v0}, Lio/sentry/d2;-><init>(Ljava/time/Instant;)V

    return-void
.end method

.method public constructor <init>(Ljava/time/Instant;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lio/sentry/z1;-><init>()V

    .line 3
    iput-object p1, p0, Lio/sentry/d2;->e:Ljava/time/Instant;

    return-void
.end method


# virtual methods
.method public j()J
    .locals 4

    .line 1
    iget-object v0, p0, Lio/sentry/d2;->e:Ljava/time/Instant;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/time/Instant;->getEpochSecond()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-static {v0, v1}, Lio/sentry/j;->m(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    iget-object v2, p0, Lio/sentry/d2;->e:Ljava/time/Instant;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/time/Instant;->getNano()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    int-to-long v2, v2

    .line 18
    add-long/2addr v0, v2

    .line 19
    return-wide v0
.end method
