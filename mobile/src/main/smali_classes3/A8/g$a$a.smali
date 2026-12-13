.class public final LA8/g$a$a;
.super Lkotlin/jvm/internal/r;
.source "AbstractTypeConstructor.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LA8/g$a;-><init>(LA8/g;LB8/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/util/List<",
        "+",
        "LA8/G;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LA8/g$a;

.field public final synthetic i:LA8/g;


# direct methods
.method public constructor <init>(LA8/g$a;LA8/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA8/g$a$a;->e:LA8/g$a;

    .line 2
    .line 3
    iput-object p2, p0, LA8/g$a$a;->i:LA8/g;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LA8/g$a$a;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LA8/G;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LA8/g$a$a;->e:LA8/g$a;

    invoke-static {v0}, LA8/g$a;->c(LA8/g$a;)LB8/g;

    move-result-object v0

    iget-object v1, p0, LA8/g$a$a;->i:LA8/g;

    invoke-virtual {v1}, LA8/g;->m()Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LB8/h;->b(LB8/g;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
