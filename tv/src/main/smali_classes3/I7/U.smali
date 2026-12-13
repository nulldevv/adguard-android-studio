.class public final LI7/U;
.super LI7/m0;
.source "StarProjectionImpl.kt"


# instance fields
.field public final a:LI7/G;


# direct methods
.method public constructor <init>(LO6/h;)V
    .locals 1

    .line 1
    const-string v0, "kotlinBuiltIns"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LI7/m0;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, LO6/h;->I()LI7/O;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string v0, "getNullableAnyType(...)"

    .line 14
    .line 15
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, LI7/U;->a:LI7/G;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public a()LI7/x0;
    .locals 1

    .line 1
    sget-object v0, LI7/x0;->OUT_VARIANCE:LI7/x0;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public getType()LI7/G;
    .locals 1

    .line 1
    iget-object v0, p0, LI7/U;->a:LI7/G;

    .line 2
    .line 3
    return-object v0
.end method

.method public p(LJ7/g;)LI7/l0;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
