.class public final Lio/sentry/p0;
.super Ljava/lang/Object;
.source "JsonObjectWriter.java"

# interfaces
.implements Lio/sentry/N0;


# instance fields
.field public final a:Lio/sentry/vendor/gson/stream/c;

.field public final b:Lio/sentry/o0;


# direct methods
.method public constructor <init>(Ljava/io/Writer;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lio/sentry/vendor/gson/stream/c;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Lio/sentry/vendor/gson/stream/c;-><init>(Ljava/io/Writer;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lio/sentry/p0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 10
    .line 11
    new-instance p1, Lio/sentry/o0;

    .line 12
    .line 13
    invoke-direct {p1, p2}, Lio/sentry/o0;-><init>(I)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lio/sentry/p0;->b:Lio/sentry/o0;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public A(Ljava/lang/Number;)Lio/sentry/p0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/p0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lio/sentry/vendor/gson/stream/c;->S0(Ljava/lang/Number;)Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public B(Ljava/lang/String;)Lio/sentry/p0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/p0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lio/sentry/vendor/gson/stream/c;->T0(Ljava/lang/String;)Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public C(Z)Lio/sentry/p0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/p0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lio/sentry/vendor/gson/stream/c;->U0(Z)Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public bridge synthetic a(J)Lio/sentry/N0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/sentry/p0;->x(J)Lio/sentry/p0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic b(D)Lio/sentry/N0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/sentry/p0;->w(D)Lio/sentry/p0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/String;)Lio/sentry/N0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/p0;->B(Ljava/lang/String;)Lio/sentry/p0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic d(Z)Lio/sentry/N0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/p0;->C(Z)Lio/sentry/p0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e(Ljava/lang/String;)Lio/sentry/N0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/p0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lio/sentry/vendor/gson/stream/c;->N(Ljava/lang/String;)Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public bridge synthetic f(Ljava/lang/Number;)Lio/sentry/N0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/p0;->A(Ljava/lang/Number;)Lio/sentry/p0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic g(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/N0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/sentry/p0;->y(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public h(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/p0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lio/sentry/vendor/gson/stream/c;->h(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic i(Ljava/lang/Boolean;)Lio/sentry/N0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/p0;->z(Ljava/lang/Boolean;)Lio/sentry/p0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic j()Lio/sentry/N0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/sentry/p0;->u()Lio/sentry/p0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic k()Lio/sentry/N0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/sentry/p0;->s()Lio/sentry/p0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic l()Lio/sentry/N0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/sentry/p0;->r()Lio/sentry/p0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic m()Lio/sentry/N0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/sentry/p0;->q()Lio/sentry/p0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic n(Ljava/lang/String;)Lio/sentry/N0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/p0;->t(Ljava/lang/String;)Lio/sentry/p0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o()Lio/sentry/N0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/sentry/p0;->p()Lio/sentry/p0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public p()Lio/sentry/p0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/p0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/vendor/gson/stream/c;->n()Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public q()Lio/sentry/p0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/p0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/vendor/gson/stream/c;->p()Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public r()Lio/sentry/p0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/p0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/vendor/gson/stream/c;->D()Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public s()Lio/sentry/p0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/p0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/vendor/gson/stream/c;->K()Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public t(Ljava/lang/String;)Lio/sentry/p0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/p0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lio/sentry/vendor/gson/stream/c;->R(Ljava/lang/String;)Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public u()Lio/sentry/p0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/p0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/vendor/gson/stream/c;->f0()Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public v(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/p0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lio/sentry/vendor/gson/stream/c;->E0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public w(D)Lio/sentry/p0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/p0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lio/sentry/vendor/gson/stream/c;->P0(D)Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public x(J)Lio/sentry/p0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/p0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lio/sentry/vendor/gson/stream/c;->Q0(J)Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public y(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/p0;->b:Lio/sentry/o0;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1, p2}, Lio/sentry/o0;->a(Lio/sentry/N0;Lio/sentry/ILogger;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public z(Ljava/lang/Boolean;)Lio/sentry/p0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/p0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lio/sentry/vendor/gson/stream/c;->R0(Ljava/lang/Boolean;)Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
