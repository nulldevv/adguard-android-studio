.class public interface abstract Lio/sentry/O;
.super Ljava/lang/Object;
.source "IHub.java"


# virtual methods
.method public abstract b(Z)V
.end method

.method public abstract d()Lio/sentry/transport/z;
.end method

.method public abstract e()Z
.end method

.method public abstract g(J)V
.end method

.method public abstract h(Lio/sentry/e;Lio/sentry/C;)V
.end method

.method public abstract i()Lio/sentry/a0;
.end method

.method public abstract isEnabled()Z
.end method

.method public abstract j()Lio/sentry/O;
.end method

.method public abstract k()Lio/sentry/b0;
.end method

.method public abstract l(Lio/sentry/e;)V
.end method

.method public abstract m(Lio/sentry/B1;Lio/sentry/C;)Lio/sentry/protocol/r;
.end method

.method public abstract n()V
.end method

.method public o(Lio/sentry/B1;)Lio/sentry/protocol/r;
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/C;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/C;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1, v0}, Lio/sentry/O;->m(Lio/sentry/B1;Lio/sentry/C;)Lio/sentry/protocol/r;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public abstract p()V
.end method

.method public abstract q(Lio/sentry/Y2;Lio/sentry/a3;)Lio/sentry/b0;
.end method

.method public r(Lio/sentry/protocol/y;Lio/sentry/V2;Lio/sentry/C;)Lio/sentry/protocol/r;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, p1, p2, p3, v0}, Lio/sentry/O;->y(Lio/sentry/protocol/y;Lio/sentry/V2;Lio/sentry/C;Lio/sentry/V0;)Lio/sentry/protocol/r;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public abstract s(Lio/sentry/f1;)V
.end method

.method public abstract t(Lio/sentry/r2;Lio/sentry/C;)Lio/sentry/protocol/r;
.end method

.method public abstract u(Ljava/lang/Throwable;Lio/sentry/a0;Ljava/lang/String;)V
.end method

.method public abstract v()Lio/sentry/q2;
.end method

.method public w(Ljava/lang/Throwable;)Lio/sentry/protocol/r;
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/C;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/C;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1, v0}, Lio/sentry/O;->x(Ljava/lang/Throwable;Lio/sentry/C;)Lio/sentry/protocol/r;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public abstract x(Ljava/lang/Throwable;Lio/sentry/C;)Lio/sentry/protocol/r;
.end method

.method public abstract y(Lio/sentry/protocol/y;Lio/sentry/V2;Lio/sentry/C;Lio/sentry/V0;)Lio/sentry/protocol/r;
.end method

.method public abstract z(Lio/sentry/a2;Lio/sentry/C;)Lio/sentry/protocol/r;
.end method
