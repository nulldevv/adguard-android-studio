.class public final LJ7/j$b;
.super Lkotlin/jvm/internal/r;
.source "NewCapturedType.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ7/j;-><init>(LI7/l0;LB6/a;LJ7/j;LR6/g0;)V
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
        "LI7/w0;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LJ7/j;


# direct methods
.method public constructor <init>(LJ7/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ7/j$b;->e:LJ7/j;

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
    invoke-virtual {p0}, LJ7/j$b;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LI7/w0;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LJ7/j$b;->e:LJ7/j;

    invoke-static {v0}, LJ7/j;->c(LJ7/j;)LB6/a;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method
