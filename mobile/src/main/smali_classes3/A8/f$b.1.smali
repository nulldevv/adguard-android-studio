.class public final LA8/f$b;
.super Lkotlin/jvm/internal/r;
.source "AbstractTypeChecker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LA8/f;->u(LA8/g0;LE8/j;LE8/j;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LA8/g0$a;",
        "Le7/E;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LE8/j;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:LA8/g0;

.field public final synthetic j:LE8/o;

.field public final synthetic k:LE8/j;


# direct methods
.method public constructor <init>(Ljava/util/List;LA8/g0;LE8/o;LE8/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LE8/j;",
            ">;",
            "LA8/g0;",
            "LE8/o;",
            "LE8/j;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LA8/f$b;->e:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, LA8/f$b;->i:LA8/g0;

    .line 4
    .line 5
    iput-object p3, p0, LA8/f$b;->j:LE8/o;

    .line 6
    .line 7
    iput-object p4, p0, LA8/f$b;->k:LE8/j;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LA8/g0$a;)V
    .locals 6

    .line 1
    const-string v0, "$this$runForkingPoint"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LA8/f$b;->e:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, LE8/j;

    .line 23
    .line 24
    new-instance v2, LA8/f$b$a;

    .line 25
    .line 26
    iget-object v3, p0, LA8/f$b;->i:LA8/g0;

    .line 27
    .line 28
    iget-object v4, p0, LA8/f$b;->j:LE8/o;

    .line 29
    .line 30
    iget-object v5, p0, LA8/f$b;->k:LE8/j;

    .line 31
    .line 32
    invoke-direct {v2, v3, v4, v1, v5}, LA8/f$b$a;-><init>(LA8/g0;LE8/o;LE8/j;LE8/j;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p1, v2}, LA8/g0$a;->a(Lt7/a;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LA8/g0$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LA8/f$b;->a(LA8/g0$a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
