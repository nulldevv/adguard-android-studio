.class public final LA8/Q;
.super LA8/s;
.source "KotlinTypeFactory.kt"


# instance fields
.field public final j:LA8/d0;


# direct methods
.method public constructor <init>(LA8/O;LA8/d0;)V
    .locals 1

    .line 1
    const-string v0, "delegate"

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
    invoke-direct {p0, p1}, LA8/s;-><init>(LA8/O;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, LA8/Q;->j:LA8/d0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public I0()LA8/d0;
    .locals 1

    .line 1
    iget-object v0, p0, LA8/Q;->j:LA8/d0;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic U0(LA8/O;)LA8/r;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA8/Q;->V0(LA8/O;)LA8/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public V0(LA8/O;)LA8/Q;
    .locals 2

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LA8/Q;

    .line 7
    .line 8
    invoke-virtual {p0}, LA8/Q;->I0()LA8/d0;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-direct {v0, p1, v1}, LA8/Q;-><init>(LA8/O;LA8/d0;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method
