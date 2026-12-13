.class public final LW7/g$d;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaClassMemberScope.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW7/g;->s(Li8/f;Ljava/util/Collection;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Li8/f;",
        "Ljava/util/Collection<",
        "+",
        "LJ7/a0;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LW7/g;


# direct methods
.method public constructor <init>(LW7/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW7/g$d;->e:LW7/g;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Li8/f;)Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li8/f;",
            ")",
            "Ljava/util/Collection<",
            "LJ7/a0;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LW7/g$d;->e:LW7/g;

    .line 7
    .line 8
    invoke-static {v0, p1}, LW7/g;->T(LW7/g;Li8/f;)Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li8/f;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LW7/g$d;->a(Li8/f;)Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
