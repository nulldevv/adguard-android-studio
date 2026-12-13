.class public abstract LA8/A;
.super LA8/w0;
.source "KotlinType.kt"

# interfaces
.implements LE8/g;


# instance fields
.field public final i:LA8/O;

.field public final j:LA8/O;


# direct methods
.method public constructor <init>(LA8/O;LA8/O;)V
    .locals 1

    .line 1
    const-string v0, "lowerBound"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "upperBound"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-direct {p0, v0}, LA8/w0;-><init>(Lkotlin/jvm/internal/h;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LA8/A;->i:LA8/O;

    .line 16
    .line 17
    iput-object p2, p0, LA8/A;->j:LA8/O;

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
            "LA8/l0;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LA8/A;->Q0()LA8/O;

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
    invoke-virtual {p0}, LA8/A;->Q0()LA8/O;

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
    invoke-virtual {p0}, LA8/A;->Q0()LA8/O;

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
    invoke-virtual {p0}, LA8/A;->Q0()LA8/O;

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

.method public abstract Q0()LA8/O;
.end method

.method public final R0()LA8/O;
    .locals 1

    .line 1
    iget-object v0, p0, LA8/A;->i:LA8/O;

    .line 2
    .line 3
    return-object v0
.end method

.method public final S0()LA8/O;
    .locals 1

    .line 1
    iget-object v0, p0, LA8/A;->j:LA8/O;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract T0(Ll8/c;Ll8/f;)Ljava/lang/String;
.end method

.method public p()Lt8/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LA8/A;->Q0()LA8/O;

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

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Ll8/c;->j:Ll8/c;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ll8/c;->w(LA8/G;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
