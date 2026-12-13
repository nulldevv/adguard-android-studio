.class public final LI7/Q;
.super LI7/s;
.source "KotlinTypeFactory.kt"


# instance fields
.field public final j:LI7/d0;


# direct methods
.method public constructor <init>(LI7/O;LI7/d0;)V
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "attributes"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, LI7/s;-><init>(LI7/O;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, LI7/Q;->j:LI7/d0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public I0()LI7/d0;
    .locals 1

    .line 1
    iget-object v0, p0, LI7/Q;->j:LI7/d0;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic U0(LI7/O;)LI7/r;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI7/Q;->V0(LI7/O;)LI7/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public V0(LI7/O;)LI7/Q;
    .locals 2

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LI7/Q;

    .line 7
    .line 8
    invoke-virtual {p0}, LI7/Q;->I0()LI7/d0;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-direct {v0, p1, v1}, LI7/Q;-><init>(LI7/O;LI7/d0;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method
