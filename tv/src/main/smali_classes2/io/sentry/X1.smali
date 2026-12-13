.class public final synthetic Lio/sentry/X1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic e:Lio/sentry/b;

.field public final synthetic i:J

.field public final synthetic j:Lio/sentry/Z;

.field public final synthetic k:Lio/sentry/ILogger;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/b;JLio/sentry/Z;Lio/sentry/ILogger;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/X1;->e:Lio/sentry/b;

    .line 5
    .line 6
    iput-wide p2, p0, Lio/sentry/X1;->i:J

    .line 7
    .line 8
    iput-object p4, p0, Lio/sentry/X1;->j:Lio/sentry/Z;

    .line 9
    .line 10
    iput-object p5, p0, Lio/sentry/X1;->k:Lio/sentry/ILogger;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lio/sentry/X1;->e:Lio/sentry/b;

    .line 2
    .line 3
    iget-wide v1, p0, Lio/sentry/X1;->i:J

    .line 4
    .line 5
    iget-object v3, p0, Lio/sentry/X1;->j:Lio/sentry/Z;

    .line 6
    .line 7
    iget-object v4, p0, Lio/sentry/X1;->k:Lio/sentry/ILogger;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3, v4}, Lio/sentry/Y1;->i(Lio/sentry/b;JLio/sentry/Z;Lio/sentry/ILogger;)[B

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
