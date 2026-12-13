.class public final Le7/j$l$a;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaScope.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le7/j$l;->a()LH7/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lw7/g<",
        "*>;>;"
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
    iput-object p1, p0, Le7/j$l$a;->e:Le7/j;

    .line 2
    .line 3
    iput-object p2, p0, Le7/j$l$a;->i:Lh7/n;

    .line 4
    .line 5
    iput-object p3, p0, Le7/j$l$a;->j:Lkotlin/jvm/internal/F;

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
.method public final a()Lw7/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lw7/g<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le7/j$l$a;->e:Le7/j;

    .line 2
    .line 3
    invoke-virtual {v0}, Le7/j;->w()Ld7/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ld7/g;->a()Ld7/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ld7/b;->g()Lb7/f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Le7/j$l$a;->i:Lh7/n;

    .line 16
    .line 17
    iget-object v2, p0, Le7/j$l$a;->j:Lkotlin/jvm/internal/F;

    .line 18
    .line 19
    iget-object v2, v2, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v2, LR6/V;

    .line 22
    .line 23
    invoke-interface {v0, v1, v2}, Lb7/f;->a(Lh7/n;LR6/V;)Lw7/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Le7/j$l$a;->a()Lw7/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
