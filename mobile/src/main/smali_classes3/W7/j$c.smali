.class public final LW7/j$c;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaScope.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW7/j;-><init>(LV7/g;LW7/j;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/util/Collection<",
        "+",
        "LJ7/m;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LW7/j;


# direct methods
.method public constructor <init>(LW7/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW7/j$c;->e:LW7/j;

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
.method public final a()Ljava/util/Collection;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LJ7/m;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW7/j$c;->e:LW7/j;

    .line 2
    .line 3
    sget-object v1, Lt8/d;->o:Lt8/d;

    .line 4
    .line 5
    sget-object v2, Lt8/h;->a:Lt8/h$a;

    .line 6
    .line 7
    invoke-virtual {v2}, Lt8/h$a;->a()Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v1, v2}, LW7/j;->m(Lt8/d;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW7/j$c;->a()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
