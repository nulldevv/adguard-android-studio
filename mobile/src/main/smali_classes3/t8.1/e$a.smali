.class public final Lt8/e$a;
.super Lkotlin/jvm/internal/r;
.source "GivenFunctionsMemberScope.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lt8/e;-><init>(Lz8/n;LJ7/e;)V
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
        "LJ7/m;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lt8/e;


# direct methods
.method public constructor <init>(Lt8/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt8/e$a;->e:Lt8/e;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lt8/e$a;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LJ7/m;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lt8/e$a;->e:Lt8/e;

    invoke-virtual {v0}, Lt8/e;->i()Ljava/util/List;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lt8/e$a;->e:Lt8/e;

    invoke-static {v1, v0}, Lt8/e;->h(Lt8/e;Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, Lf7/q;->H0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
