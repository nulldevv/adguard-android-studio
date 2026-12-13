.class public final LI7/J;
.super LI7/y0;
.source "SpecialTypes.kt"


# instance fields
.field public final i:LH7/n;

.field public final j:LB6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB6/a<",
            "LI7/G;",
            ">;"
        }
    .end annotation
.end field

.field public final k:LH7/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH7/i<",
            "LI7/G;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LH7/n;LB6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LH7/n;",
            "LB6/a<",
            "+",
            "LI7/G;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "computation"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, LI7/y0;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LI7/J;->i:LH7/n;

    .line 15
    .line 16
    iput-object p2, p0, LI7/J;->j:LB6/a;

    .line 17
    .line 18
    invoke-interface {p1, p2}, LH7/n;->a(LB6/a;)LH7/i;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, LI7/J;->k:LH7/i;

    .line 23
    .line 24
    return-void
.end method

.method public static final synthetic P0(LI7/J;)LB6/a;
    .locals 0

    .line 1
    iget-object p0, p0, LI7/J;->j:LB6/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public bridge synthetic L0(LJ7/g;)LI7/G;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI7/J;->Q0(LJ7/g;)LI7/J;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public N0()LI7/G;
    .locals 1

    .line 1
    iget-object v0, p0, LI7/J;->k:LH7/i;

    .line 2
    .line 3
    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI7/G;

    .line 8
    .line 9
    return-object v0
.end method

.method public O0()Z
    .locals 1

    .line 1
    iget-object v0, p0, LI7/J;->k:LH7/i;

    .line 2
    .line 3
    invoke-interface {v0}, LH7/i;->i()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Q0(LJ7/g;)LI7/J;
    .locals 3

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LI7/J;

    .line 7
    .line 8
    iget-object v1, p0, LI7/J;->i:LH7/n;

    .line 9
    .line 10
    new-instance v2, LI7/J$a;

    .line 11
    .line 12
    invoke-direct {v2, p1, p0}, LI7/J$a;-><init>(LJ7/g;LI7/J;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v1, v2}, LI7/J;-><init>(LH7/n;LB6/a;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method
