.class public abstract LI7/r;
.super LI7/O;
.source "SpecialTypes.kt"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LI7/O;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public H0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LI7/l0;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI7/r;->S0()LI7/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LI7/G;->H0()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public I0()LI7/d0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI7/r;->S0()LI7/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LI7/G;->I0()LI7/d0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public J0()LI7/h0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI7/r;->S0()LI7/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LI7/G;->J0()LI7/h0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public K0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LI7/r;->S0()LI7/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LI7/G;->K0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public bridge synthetic L0(LJ7/g;)LI7/G;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI7/r;->T0(LJ7/g;)LI7/O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic O0(LJ7/g;)LI7/w0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI7/r;->T0(LJ7/g;)LI7/O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public abstract S0()LI7/O;
.end method

.method public T0(LJ7/g;)LI7/O;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI7/r;->S0()LI7/O;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1, v0}, LJ7/g;->h(LM7/i;)LI7/G;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string v0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType"

    .line 15
    .line 16
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    check-cast p1, LI7/O;

    .line 20
    .line 21
    invoke-virtual {p0, p1}, LI7/r;->U0(LI7/O;)LI7/r;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public abstract U0(LI7/O;)LI7/r;
.end method

.method public o()LB7/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI7/r;->S0()LI7/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LI7/G;->o()LB7/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
