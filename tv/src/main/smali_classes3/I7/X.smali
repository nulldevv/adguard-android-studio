.class public final LI7/X;
.super LI7/e;
.source "StubTypes.kt"

# interfaces
.implements LM7/j;


# instance fields
.field public final m:LI7/h0;

.field public final n:LB7/h;


# direct methods
.method public constructor <init>(LJ7/n;ZLI7/h0;)V
    .locals 1

    .line 1
    const-string v0, "originalTypeVariable"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "constructor"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, LI7/e;-><init>(LJ7/n;Z)V

    .line 12
    .line 13
    .line 14
    iput-object p3, p0, LI7/X;->m:LI7/h0;

    .line 15
    .line 16
    invoke-interface {p1}, LI7/h0;->n()LO6/h;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, LO6/h;->i()LI7/O;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, LI7/G;->o()LB7/h;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, LI7/X;->n:LB7/h;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public J0()LI7/h0;
    .locals 1

    .line 1
    iget-object v0, p0, LI7/X;->m:LI7/h0;

    .line 2
    .line 3
    return-object v0
.end method

.method public T0(Z)LI7/e;
    .locals 3

    .line 1
    new-instance v0, LI7/X;

    .line 2
    .line 3
    invoke-virtual {p0}, LI7/e;->S0()LJ7/n;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, LI7/X;->J0()LI7/h0;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v0, v1, p1, v2}, LI7/X;-><init>(LJ7/n;ZLI7/h0;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public o()LB7/h;
    .locals 1

    .line 1
    iget-object v0, p0, LI7/X;->n:LB7/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Stub (BI): "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LI7/e;->S0()LJ7/n;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, LI7/e;->K0()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    const-string v1, "?"

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const-string v1, ""

    .line 28
    .line 29
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    return-object v0
.end method
