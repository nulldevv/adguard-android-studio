.class public final LA8/v;
.super LA8/A;
.source "dynamicTypes.kt"

# interfaces
.implements LE8/f;


# instance fields
.field public final k:LA8/d0;


# direct methods
.method public constructor <init>(LG7/h;LA8/d0;)V
    .locals 2

    .line 1
    const-string v0, "builtIns"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "attributes"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LG7/h;->H()LA8/O;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "getNothingType(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, LG7/h;->I()LA8/O;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string v1, "getNullableAnyType(...)"

    .line 25
    .line 26
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0, v0, p1}, LA8/A;-><init>(LA8/O;LA8/O;)V

    .line 30
    .line 31
    .line 32
    iput-object p2, p0, LA8/v;->k:LA8/d0;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public I0()LA8/d0;
    .locals 1

    .line 1
    iget-object v0, p0, LA8/v;->k:LA8/d0;

    .line 2
    .line 3
    return-object v0
.end method

.method public K0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public bridge synthetic L0(LB8/g;)LA8/G;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA8/v;->V0(LB8/g;)LA8/v;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic N0(Z)LA8/w0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA8/v;->U0(Z)LA8/v;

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
    invoke-virtual {p0, p1}, LA8/v;->V0(LB8/g;)LA8/v;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic P0(LA8/d0;)LA8/w0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA8/v;->W0(LA8/d0;)LA8/v;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public Q0()LA8/O;
    .locals 1

    .line 1
    invoke-virtual {p0}, LA8/A;->S0()LA8/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public T0(Ll8/c;Ll8/f;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "renderer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "options"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "dynamic"

    .line 12
    .line 13
    return-object p1
.end method

.method public U0(Z)LA8/v;
    .locals 0

    .line 1
    return-object p0
.end method

.method public V0(LB8/g;)LA8/v;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public W0(LA8/d0;)LA8/v;
    .locals 2

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LA8/v;

    .line 7
    .line 8
    invoke-virtual {p0}, LA8/v;->Q0()LA8/O;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v1}, LF8/a;->i(LA8/G;)LG7/h;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, v1, p1}, LA8/v;-><init>(LG7/h;LA8/d0;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method
