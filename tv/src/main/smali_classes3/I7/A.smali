.class public abstract LI7/A;
.super LI7/w0;
.source "KotlinType.kt"

# interfaces
.implements LM7/g;


# instance fields
.field public final i:LI7/O;

.field public final j:LI7/O;


# direct methods
.method public constructor <init>(LI7/O;LI7/O;)V
    .locals 1

    .line 1
    const-string v0, "lowerBound"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "upperBound"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-direct {p0, v0}, LI7/w0;-><init>(Lkotlin/jvm/internal/h;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LI7/A;->i:LI7/O;

    .line 16
    .line 17
    iput-object p2, p0, LI7/A;->j:LI7/O;

    .line 18
    .line 19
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
    invoke-virtual {p0}, LI7/A;->Q0()LI7/O;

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
    invoke-virtual {p0}, LI7/A;->Q0()LI7/O;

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
    invoke-virtual {p0}, LI7/A;->Q0()LI7/O;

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
    invoke-virtual {p0}, LI7/A;->Q0()LI7/O;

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

.method public abstract Q0()LI7/O;
.end method

.method public final R0()LI7/O;
    .locals 1

    .line 1
    iget-object v0, p0, LI7/A;->i:LI7/O;

    .line 2
    .line 3
    return-object v0
.end method

.method public final S0()LI7/O;
    .locals 1

    .line 1
    iget-object v0, p0, LI7/A;->j:LI7/O;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract T0(Lt7/c;Lt7/f;)Ljava/lang/String;
.end method

.method public o()LB7/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI7/A;->Q0()LI7/O;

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

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lt7/c;->j:Lt7/c;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lt7/c;->w(LI7/G;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
