.class public final LW7/f$e;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaClassDescriptor.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW7/f;-><init>(LV7/g;LJ7/m;LZ7/g;LJ7/e;)V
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
        "LZ7/a;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LW7/f;


# direct methods
.method public constructor <init>(LW7/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW7/f$e;->e:LW7/f;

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
    invoke-virtual {p0}, LW7/f$e;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LZ7/a;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LW7/f$e;->e:LW7/f;

    invoke-static {v0}, Lq8/c;->k(LJ7/h;)Li8/b;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, LW7/f$e;->e:LW7/f;

    invoke-virtual {v1}, LW7/f;->O0()LV7/g;

    move-result-object v1

    invoke-virtual {v1}, LV7/g;->a()LV7/b;

    move-result-object v1

    invoke-virtual {v1}, LV7/b;->f()LS7/u;

    move-result-object v1

    invoke-interface {v1, v0}, LS7/u;->a(Li8/b;)Ljava/util/List;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method
