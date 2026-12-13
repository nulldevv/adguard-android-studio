.class public final LB7/e$a;
.super Lkotlin/jvm/internal/r;
.source "GivenFunctionsMemberScope.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LB7/e;-><init>(LH7/n;LR6/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/util/List<",
        "+",
        "LR6/m;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LB7/e;


# direct methods
.method public constructor <init>(LB7/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LB7/e$a;->e:LB7/e;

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
    invoke-virtual {p0}, LB7/e$a;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/m;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LB7/e$a;->e:LB7/e;

    invoke-virtual {v0}, LB7/e;->i()Ljava/util/List;

    move-result-object v0

    .line 3
    iget-object v1, p0, LB7/e$a;->e:LB7/e;

    invoke-static {v1, v0}, LB7/e;->h(LB7/e;Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, Ln6/q;->H0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
