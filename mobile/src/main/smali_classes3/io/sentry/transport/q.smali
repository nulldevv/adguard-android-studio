.class public interface abstract Lio/sentry/transport/q;
.super Ljava/lang/Object;
.source "ITransport.java"

# interfaces
.implements Ljava/io/Closeable;


# virtual methods
.method public abstract Q(Lio/sentry/B1;Lio/sentry/C;)V
.end method

.method public abstract b(Z)V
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

.method public v0(Lio/sentry/B1;)V
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/C;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/C;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1, v0}, Lio/sentry/transport/q;->Q(Lio/sentry/B1;Lio/sentry/C;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
