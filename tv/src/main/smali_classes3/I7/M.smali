.class public final LI7/M;
.super LI7/s;
.source "KotlinTypeFactory.kt"


# direct methods
.method public constructor <init>(LI7/O;)V
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, LI7/s;-><init>(LI7/O;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public K0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public bridge synthetic U0(LI7/O;)LI7/r;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI7/M;->V0(LI7/O;)LI7/M;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public V0(LI7/O;)LI7/M;
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LI7/M;

    .line 7
    .line 8
    invoke-direct {v0, p1}, LI7/M;-><init>(LI7/O;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
