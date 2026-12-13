.class public final LA8/V;
.super LA8/m0;
.source "StarProjectionImpl.kt"


# instance fields
.field public final a:LJ7/g0;

.field public final b:Le7/g;


# direct methods
.method public constructor <init>(LJ7/g0;)V
    .locals 1

    .line 1
    const-string v0, "typeParameter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LA8/m0;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LA8/V;->a:LJ7/g0;

    .line 10
    .line 11
    sget-object p1, Le7/k;->PUBLICATION:Le7/k;

    .line 12
    .line 13
    new-instance v0, LA8/V$a;

    .line 14
    .line 15
    invoke-direct {v0, p0}, LA8/V$a;-><init>(LA8/V;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v0}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, LA8/V;->b:Le7/g;

    .line 23
    .line 24
    return-void
.end method

.method public static final synthetic c(LA8/V;)LJ7/g0;
    .locals 0

    .line 1
    iget-object p0, p0, LA8/V;->a:LJ7/g0;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a()LA8/x0;
    .locals 1

    .line 1
    sget-object v0, LA8/x0;->OUT_VARIANCE:LA8/x0;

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

.method public final d()LA8/G;
    .locals 1

    .line 1
    iget-object v0, p0, LA8/V;->b:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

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

.method public getType()LA8/G;
    .locals 1

    .line 1
    invoke-virtual {p0}, LA8/V;->d()LA8/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public q(LB8/g;)LA8/l0;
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
