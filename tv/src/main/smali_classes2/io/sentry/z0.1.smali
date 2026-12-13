.class public final Lio/sentry/z0;
.super Ljava/lang/Object;
.source "NoOpHub.java"

# interfaces
.implements Lio/sentry/O;


# static fields
.field public static final j:Lio/sentry/z0;


# instance fields
.field public final e:Lio/sentry/q2;

.field public final i:Lio/sentry/metrics/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/z0;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/z0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lio/sentry/z0;->j:Lio/sentry/z0;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lio/sentry/q2;->empty()Lio/sentry/q2;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lio/sentry/z0;->e:Lio/sentry/q2;

    .line 9
    .line 10
    new-instance v0, Lio/sentry/metrics/g;

    .line 11
    .line 12
    invoke-static {}, Lio/sentry/metrics/i;->f()Lio/sentry/metrics/i;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, v1}, Lio/sentry/metrics/g;-><init>(Lio/sentry/metrics/g$a;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lio/sentry/z0;->i:Lio/sentry/metrics/g;

    .line 20
    .line 21
    return-void
.end method

.method public static a()Lio/sentry/z0;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/z0;->j:Lio/sentry/z0;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public b(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/sentry/z0;->j()Lio/sentry/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d()Lio/sentry/transport/z;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public e()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public g(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public h(Lio/sentry/e;Lio/sentry/C;)V
    .locals 0

    .line 1
    return-void
.end method

.method public i()Lio/sentry/a0;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public isEnabled()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public j()Lio/sentry/O;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/z0;->j:Lio/sentry/z0;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()Lio/sentry/b0;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public l(Lio/sentry/e;)V
    .locals 0

    .line 1
    return-void
.end method

.method public m(Lio/sentry/B1;Lio/sentry/C;)Lio/sentry/protocol/r;
    .locals 0

    .line 1
    sget-object p1, Lio/sentry/protocol/r;->i:Lio/sentry/protocol/r;

    .line 2
    .line 3
    return-object p1
.end method

.method public n()V
    .locals 0

    .line 1
    return-void
.end method

.method public p()V
    .locals 0

    .line 1
    return-void
.end method

.method public q(Lio/sentry/Y2;Lio/sentry/a3;)Lio/sentry/b0;
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/I0;->y()Lio/sentry/I0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public s(Lio/sentry/f1;)V
    .locals 0

    .line 1
    return-void
.end method

.method public t(Lio/sentry/r2;Lio/sentry/C;)Lio/sentry/protocol/r;
    .locals 0

    .line 1
    sget-object p1, Lio/sentry/protocol/r;->i:Lio/sentry/protocol/r;

    .line 2
    .line 3
    return-object p1
.end method

.method public u(Ljava/lang/Throwable;Lio/sentry/a0;Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public v()Lio/sentry/q2;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/z0;->e:Lio/sentry/q2;

    .line 2
    .line 3
    return-object v0
.end method

.method public x(Ljava/lang/Throwable;Lio/sentry/C;)Lio/sentry/protocol/r;
    .locals 0

    .line 1
    sget-object p1, Lio/sentry/protocol/r;->i:Lio/sentry/protocol/r;

    .line 2
    .line 3
    return-object p1
.end method

.method public y(Lio/sentry/protocol/y;Lio/sentry/V2;Lio/sentry/C;Lio/sentry/V0;)Lio/sentry/protocol/r;
    .locals 0

    .line 1
    sget-object p1, Lio/sentry/protocol/r;->i:Lio/sentry/protocol/r;

    .line 2
    .line 3
    return-object p1
.end method

.method public z(Lio/sentry/a2;Lio/sentry/C;)Lio/sentry/protocol/r;
    .locals 0

    .line 1
    sget-object p1, Lio/sentry/protocol/r;->i:Lio/sentry/protocol/r;

    .line 2
    .line 3
    return-object p1
.end method
