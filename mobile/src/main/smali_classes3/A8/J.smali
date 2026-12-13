.class public final LA8/J;
.super LA8/y0;
.source "SpecialTypes.kt"


# instance fields
.field public final i:Lz8/n;

.field public final j:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "LA8/G;",
            ">;"
        }
    .end annotation
.end field

.field public final k:Lz8/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz8/i<",
            "LA8/G;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lz8/n;Lt7/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz8/n;",
            "Lt7/a<",
            "+",
            "LA8/G;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "computation"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, LA8/y0;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LA8/J;->i:Lz8/n;

    .line 15
    .line 16
    iput-object p2, p0, LA8/J;->j:Lt7/a;

    .line 17
    .line 18
    invoke-interface {p1, p2}, Lz8/n;->f(Lt7/a;)Lz8/i;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, LA8/J;->k:Lz8/i;

    .line 23
    .line 24
    return-void
.end method

.method public static final synthetic P0(LA8/J;)Lt7/a;
    .locals 0

    .line 1
    iget-object p0, p0, LA8/J;->j:Lt7/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public bridge synthetic L0(LB8/g;)LA8/G;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA8/J;->Q0(LB8/g;)LA8/J;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public N0()LA8/G;
    .locals 1

    .line 1
    iget-object v0, p0, LA8/J;->k:Lz8/i;

    .line 2
    .line 3
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LA8/G;

    .line 8
    .line 9
    return-object v0
.end method

.method public O0()Z
    .locals 1

    .line 1
    iget-object v0, p0, LA8/J;->k:Lz8/i;

    .line 2
    .line 3
    invoke-interface {v0}, Lz8/i;->k()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Q0(LB8/g;)LA8/J;
    .locals 3

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LA8/J;

    .line 7
    .line 8
    iget-object v1, p0, LA8/J;->i:Lz8/n;

    .line 9
    .line 10
    new-instance v2, LA8/J$a;

    .line 11
    .line 12
    invoke-direct {v2, p1, p0}, LA8/J$a;-><init>(LB8/g;LA8/J;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v1, v2}, LA8/J;-><init>(Lz8/n;Lt7/a;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method
