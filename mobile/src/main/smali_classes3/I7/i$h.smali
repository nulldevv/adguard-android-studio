.class public final LI7/i$h;
.super Lkotlin/jvm/internal/r;
.source "JvmBuiltInsCustomizer.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI7/i;->b(Li8/f;LJ7/e;)Ljava/util/Collection;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lt8/h;",
        "Ljava/util/Collection<",
        "+",
        "LJ7/a0;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:Li8/f;


# direct methods
.method public constructor <init>(Li8/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI7/i$h;->e:Li8/f;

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
.method public final a(Lt8/h;)Ljava/util/Collection;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt8/h;",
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
    iget-object v0, p0, LI7/i$h;->e:Li8/f;

    .line 7
    .line 8
    sget-object v1, LR7/d;->FROM_BUILTINS:LR7/d;

    .line 9
    .line 10
    invoke-interface {p1, v0, v1}, Lt8/h;->c(Li8/f;LR7/b;)Ljava/util/Collection;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lt8/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LI7/i$h;->a(Lt8/h;)Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
