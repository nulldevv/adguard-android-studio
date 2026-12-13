.class public final LB8/j$b;
.super Lkotlin/jvm/internal/r;
.source "NewCapturedType.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LB8/j;-><init>(LA8/l0;Lt7/a;LB8/j;LJ7/g0;)V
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
        "LA8/w0;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LB8/j;


# direct methods
.method public constructor <init>(LB8/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LB8/j$b;->e:LB8/j;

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
    invoke-virtual {p0}, LB8/j$b;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LA8/w0;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LB8/j$b;->e:LB8/j;

    invoke-static {v0}, LB8/j;->c(LB8/j;)Lt7/a;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method
