.class public final Lt8/l$a;
.super Lkotlin/jvm/internal/r;
.source "StaticScopeForKotlinEnum.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lt8/l;-><init>(Lz8/n;LJ7/e;Z)V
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
        "LJ7/a0;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lt8/l;


# direct methods
.method public constructor <init>(Lt8/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt8/l$a;->e:Lt8/l;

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
    invoke-virtual {p0}, Lt8/l$a;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LJ7/a0;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lt8/l$a;->e:Lt8/l;

    invoke-static {v0}, Lt8/l;->h(Lt8/l;)LJ7/e;

    move-result-object v0

    invoke-static {v0}, Lm8/e;->g(LJ7/e;)LJ7/a0;

    move-result-object v0

    iget-object v1, p0, Lt8/l$a;->e:Lt8/l;

    invoke-static {v1}, Lt8/l;->h(Lt8/l;)LJ7/e;

    move-result-object v1

    invoke-static {v1}, Lm8/e;->h(LJ7/e;)LJ7/a0;

    move-result-object v1

    const/4 v2, 0x2

    new-array v2, v2, [LJ7/a0;

    const/4 v3, 0x0

    aput-object v0, v2, v3

    const/4 v0, 0x1

    aput-object v1, v2, v0

    invoke-static {v2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
