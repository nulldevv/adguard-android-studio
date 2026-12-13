.class public final Le7/j$l;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaScope.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le7/j;->J(Lh7/n;)LR6/V;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LH7/j<",
        "+",
        "Lw7/g<",
        "*>;>;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:Le7/j;

.field public final synthetic i:Lh7/n;

.field public final synthetic j:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "LU6/C;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Le7/j;Lh7/n;Lkotlin/jvm/internal/F;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Le7/j;",
            "Lh7/n;",
            "Lkotlin/jvm/internal/F<",
            "LU6/C;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Le7/j$l;->e:Le7/j;

    .line 2
    .line 3
    iput-object p2, p0, Le7/j$l;->i:Lh7/n;

    .line 4
    .line 5
    iput-object p3, p0, Le7/j$l;->j:Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()LH7/j;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LH7/j<",
            "Lw7/g<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le7/j$l;->e:Le7/j;

    .line 2
    .line 3
    invoke-virtual {v0}, Le7/j;->w()Ld7/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ld7/g;->e()LH7/n;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Le7/j$l$a;

    .line 12
    .line 13
    iget-object v2, p0, Le7/j$l;->e:Le7/j;

    .line 14
    .line 15
    iget-object v3, p0, Le7/j$l;->i:Lh7/n;

    .line 16
    .line 17
    iget-object v4, p0, Le7/j$l;->j:Lkotlin/jvm/internal/F;

    .line 18
    .line 19
    invoke-direct {v1, v2, v3, v4}, Le7/j$l$a;-><init>(Le7/j;Lh7/n;Lkotlin/jvm/internal/F;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, v1}, LH7/n;->d(LB6/a;)LH7/j;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Le7/j$l;->a()LH7/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
