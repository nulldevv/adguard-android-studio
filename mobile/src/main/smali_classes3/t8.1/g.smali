.class public final Lt8/g;
.super Lt8/a;
.source "LazyScopeAdapter.kt"


# instance fields
.field public final b:Lz8/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz8/i<",
            "Lt8/h;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lt7/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "+",
            "Lt8/h;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "getScope"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, p1, v1, v0}, Lt8/g;-><init>(Lz8/n;Lt7/a;ILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Lz8/n;Lt7/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz8/n;",
            "Lt7/a<",
            "+",
            "Lt8/h;",
            ">;)V"
        }
    .end annotation

    const-string v0, "storageManager"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "getScope"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, Lt8/a;-><init>()V

    .line 5
    new-instance v0, Lt8/g$a;

    invoke-direct {v0, p2}, Lt8/g$a;-><init>(Lt7/a;)V

    invoke-interface {p1, v0}, Lz8/n;->f(Lt7/a;)Lz8/i;

    move-result-object p1

    iput-object p1, p0, Lt8/g;->b:Lz8/i;

    return-void
.end method

.method public synthetic constructor <init>(Lz8/n;Lt7/a;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p3, p3, 0x1

    if-eqz p3, :cond_0

    .line 2
    sget-object p1, Lz8/f;->e:Lz8/n;

    const-string p3, "NO_LOCKS"

    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    :cond_0
    invoke-direct {p0, p1, p2}, Lt8/g;-><init>(Lz8/n;Lt7/a;)V

    return-void
.end method


# virtual methods
.method public i()Lt8/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lt8/g;->b:Lz8/i;

    .line 2
    .line 3
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lt8/h;

    .line 8
    .line 9
    return-object v0
.end method
