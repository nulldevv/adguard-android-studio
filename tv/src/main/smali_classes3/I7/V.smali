.class public final LI7/V;
.super LI7/m0;
.source "StarProjectionImpl.kt"


# instance fields
.field public final a:LR6/g0;

.field public final b:Lm6/g;


# direct methods
.method public constructor <init>(LR6/g0;)V
    .locals 1

    .line 1
    const-string v0, "typeParameter"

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
    iput-object p1, p0, LI7/V;->a:LR6/g0;

    .line 10
    .line 11
    sget-object p1, Lm6/k;->PUBLICATION:Lm6/k;

    .line 12
    .line 13
    new-instance v0, LI7/V$a;

    .line 14
    .line 15
    invoke-direct {v0, p0}, LI7/V$a;-><init>(LI7/V;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v0}, Lm6/h;->b(Lm6/k;LB6/a;)Lm6/g;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, LI7/V;->b:Lm6/g;

    .line 23
    .line 24
    return-void
.end method

.method public static final synthetic c(LI7/V;)LR6/g0;
    .locals 0

    .line 1
    iget-object p0, p0, LI7/V;->a:LR6/g0;

    .line 2
    .line 3
    return-object p0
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

.method public final d()LI7/G;
    .locals 1

    .line 1
    iget-object v0, p0, LI7/V;->b:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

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

.method public getType()LI7/G;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI7/V;->d()LI7/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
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
