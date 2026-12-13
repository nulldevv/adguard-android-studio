.class public final Lo8/w;
.super Lo8/b;
.source "constantValues.kt"


# instance fields
.field public final c:LA8/G;


# direct methods
.method public constructor <init>(Ljava/util/List;LA8/G;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lo8/g<",
            "*>;>;",
            "LA8/G;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "type"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lo8/w$a;

    .line 12
    .line 13
    invoke-direct {v0, p2}, Lo8/w$a;-><init>(LA8/G;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1, v0}, Lo8/b;-><init>(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, Lo8/w;->c:LA8/G;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final c()LA8/G;
    .locals 1

    .line 1
    iget-object v0, p0, Lo8/w;->c:LA8/G;

    .line 2
    .line 3
    return-object v0
.end method
