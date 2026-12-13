.class public final LW7/g$k$a;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaClassMemberScope.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW7/g$k;->a(Li8/f;)LJ7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/util/Set<",
        "+",
        "Li8/f;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LW7/g;


# direct methods
.method public constructor <init>(LW7/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW7/g$k$a;->e:LW7/g;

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
.method public final a()Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Li8/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW7/g$k$a;->e:LW7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LW7/j;->b()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LW7/g$k$a;->e:LW7/g;

    .line 8
    .line 9
    invoke-virtual {v1}, LW7/j;->d()Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1}, Lf7/V;->l(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW7/g$k$a;->a()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
