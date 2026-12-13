.class public final Le7/g$h;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaClassMemberScope.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le7/g;-><init>(Ld7/g;LR6/e;Lh7/g;ZLe7/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/util/Set<",
        "+",
        "Lq7/f;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:Ld7/g;

.field public final synthetic i:Le7/g;


# direct methods
.method public constructor <init>(Ld7/g;Le7/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le7/g$h;->e:Ld7/g;

    .line 2
    .line 3
    iput-object p2, p0, Le7/g$h;->i:Le7/g;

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
.method public final a()Ljava/util/Set;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lq7/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le7/g$h;->e:Ld7/g;

    .line 2
    .line 3
    iget-object v1, p0, Le7/g$h;->i:Le7/g;

    .line 4
    .line 5
    invoke-virtual {v0}, Ld7/g;->a()Ld7/b;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, Ld7/b;->w()Lz7/f;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v1}, Le7/g;->z0()LR6/e;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v2, v0, v1}, Lz7/f;->h(Ld7/g;LR6/e;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Ln6/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Le7/g$h;->a()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
