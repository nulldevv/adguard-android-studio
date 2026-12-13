.class public final Lt8/l$b;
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
        "LJ7/V;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lt8/l;


# direct methods
.method public constructor <init>(Lt8/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt8/l$b;->e:Lt8/l;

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
    invoke-virtual {p0}, Lt8/l$b;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LJ7/V;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lt8/l$b;->e:Lt8/l;

    invoke-static {v0}, Lt8/l;->i(Lt8/l;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lt8/l$b;->e:Lt8/l;

    invoke-static {v0}, Lt8/l;->h(Lt8/l;)LJ7/e;

    move-result-object v0

    invoke-static {v0}, Lm8/e;->f(LJ7/e;)LJ7/V;

    move-result-object v0

    invoke-static {v0}, Lf7/q;->q(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    goto :goto_0

    .line 4
    :cond_0
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    move-result-object v0

    :goto_0
    return-object v0
.end method
