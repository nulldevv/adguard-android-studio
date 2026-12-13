.class public interface abstract Lio/sentry/X;
.super Ljava/lang/Object;
.source "ISentryClient.java"


# virtual methods
.method public abstract a(Lio/sentry/F2;Lio/sentry/C;)V
.end method

.method public abstract b(Z)V
.end method

.method public abstract c(Lio/sentry/r2;Lio/sentry/V;Lio/sentry/C;)Lio/sentry/protocol/r;
.end method

.method public abstract d()Lio/sentry/transport/z;
.end method

.method public e()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public abstract g(J)V
.end method

.method public abstract h(Lio/sentry/protocol/y;Lio/sentry/V2;Lio/sentry/V;Lio/sentry/C;Lio/sentry/V0;)Lio/sentry/protocol/r;
.end method

.method public abstract i(Lio/sentry/a2;Lio/sentry/V;Lio/sentry/C;)Lio/sentry/protocol/r;
.end method

.method public abstract m(Lio/sentry/B1;Lio/sentry/C;)Lio/sentry/protocol/r;
.end method

.method public o(Lio/sentry/B1;)Lio/sentry/protocol/r;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, p1, v0}, Lio/sentry/X;->m(Lio/sentry/B1;Lio/sentry/C;)Lio/sentry/protocol/r;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method
