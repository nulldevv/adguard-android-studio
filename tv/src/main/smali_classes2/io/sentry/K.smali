.class public final Lio/sentry/K;
.super Ljava/lang/Object;
.source "HubAdapter.java"

# interfaces
.implements Lio/sentry/O;


# static fields
.field public static final e:Lio/sentry/K;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/K;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/K;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lio/sentry/K;->e:Lio/sentry/K;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a()Lio/sentry/K;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/K;->e:Lio/sentry/K;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public b(Z)V
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/r1;->k()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/sentry/K;->j()Lio/sentry/O;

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
    invoke-static {}, Lio/sentry/r1;->p()Lio/sentry/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lio/sentry/O;->d()Lio/sentry/transport/z;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public e()Z
    .locals 1

    .line 1
    invoke-static {}, Lio/sentry/r1;->w()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public g(J)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lio/sentry/r1;->o(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public h(Lio/sentry/e;Lio/sentry/C;)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lio/sentry/r1;->f(Lio/sentry/e;Lio/sentry/C;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public i()Lio/sentry/a0;
    .locals 1

    .line 1
    invoke-static {}, Lio/sentry/r1;->p()Lio/sentry/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lio/sentry/O;->i()Lio/sentry/a0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public isEnabled()Z
    .locals 1

    .line 1
    invoke-static {}, Lio/sentry/r1;->v()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public j()Lio/sentry/O;
    .locals 1

    .line 1
    invoke-static {}, Lio/sentry/r1;->p()Lio/sentry/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lio/sentry/O;->j()Lio/sentry/O;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public k()Lio/sentry/b0;
    .locals 1

    .line 1
    invoke-static {}, Lio/sentry/r1;->p()Lio/sentry/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lio/sentry/O;->k()Lio/sentry/b0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public l(Lio/sentry/e;)V
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/C;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/C;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lio/sentry/K;->h(Lio/sentry/e;Lio/sentry/C;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public m(Lio/sentry/B1;Lio/sentry/C;)Lio/sentry/protocol/r;
    .locals 1

    .line 1
    invoke-static {}, Lio/sentry/r1;->p()Lio/sentry/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1, p2}, Lio/sentry/O;->m(Lio/sentry/B1;Lio/sentry/C;)Lio/sentry/protocol/r;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public n()V
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/r1;->m()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public p()V
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/r1;->D()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public q(Lio/sentry/Y2;Lio/sentry/a3;)Lio/sentry/b0;
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lio/sentry/r1;->E(Lio/sentry/Y2;Lio/sentry/a3;)Lio/sentry/b0;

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
    invoke-static {p1}, Lio/sentry/r1;->l(Lio/sentry/f1;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public t(Lio/sentry/r2;Lio/sentry/C;)Lio/sentry/protocol/r;
    .locals 1

    .line 1
    invoke-static {}, Lio/sentry/r1;->p()Lio/sentry/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1, p2}, Lio/sentry/O;->t(Lio/sentry/r2;Lio/sentry/C;)Lio/sentry/protocol/r;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public u(Ljava/lang/Throwable;Lio/sentry/a0;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {}, Lio/sentry/r1;->p()Lio/sentry/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1, p2, p3}, Lio/sentry/O;->u(Ljava/lang/Throwable;Lio/sentry/a0;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public v()Lio/sentry/q2;
    .locals 1

    .line 1
    invoke-static {}, Lio/sentry/r1;->p()Lio/sentry/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public x(Ljava/lang/Throwable;Lio/sentry/C;)Lio/sentry/protocol/r;
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lio/sentry/r1;->j(Ljava/lang/Throwable;Lio/sentry/C;)Lio/sentry/protocol/r;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public y(Lio/sentry/protocol/y;Lio/sentry/V2;Lio/sentry/C;Lio/sentry/V0;)Lio/sentry/protocol/r;
    .locals 1

    .line 1
    invoke-static {}, Lio/sentry/r1;->p()Lio/sentry/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1, p2, p3, p4}, Lio/sentry/O;->y(Lio/sentry/protocol/y;Lio/sentry/V2;Lio/sentry/C;Lio/sentry/V0;)Lio/sentry/protocol/r;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public z(Lio/sentry/a2;Lio/sentry/C;)Lio/sentry/protocol/r;
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lio/sentry/r1;->h(Lio/sentry/a2;Lio/sentry/C;)Lio/sentry/protocol/r;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
