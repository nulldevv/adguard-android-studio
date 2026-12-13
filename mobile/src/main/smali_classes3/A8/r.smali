.class public abstract LA8/r;
.super LA8/O;
.source "SpecialTypes.kt"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LA8/O;-><init>()V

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
            "LA8/l0;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LA8/r;->S0()LA8/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LA8/G;->H0()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public I0()LA8/d0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LA8/r;->S0()LA8/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LA8/G;->I0()LA8/d0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public J0()LA8/h0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LA8/r;->S0()LA8/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LA8/G;->J0()LA8/h0;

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
    invoke-virtual {p0}, LA8/r;->S0()LA8/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LA8/G;->K0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public bridge synthetic L0(LB8/g;)LA8/G;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA8/r;->T0(LB8/g;)LA8/O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic O0(LB8/g;)LA8/w0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA8/r;->T0(LB8/g;)LA8/O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public abstract S0()LA8/O;
.end method

.method public T0(LB8/g;)LA8/O;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LA8/r;->S0()LA8/O;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1, v0}, LB8/g;->h(LE8/i;)LA8/G;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string v0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType"

    .line 15
    .line 16
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    check-cast p1, LA8/O;

    .line 20
    .line 21
    invoke-virtual {p0, p1}, LA8/r;->U0(LA8/O;)LA8/r;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public abstract U0(LA8/O;)LA8/r;
.end method

.method public p()Lt8/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LA8/r;->S0()LA8/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LA8/G;->p()Lt8/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
