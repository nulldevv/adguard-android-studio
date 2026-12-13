.class public final LM7/d$b;
.super Lkotlin/jvm/internal/r;
.source "AbstractTypeAliasDescriptor.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM7/d;-><init>(Lz8/n;LJ7/m;LK7/g;Li8/f;LJ7/b0;LJ7/u;)V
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
        "LM7/I;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LM7/d;


# direct methods
.method public constructor <init>(LM7/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM7/d$b;->e:LM7/d;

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
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LM7/I;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM7/d$b;->e:LM7/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/d;->I0()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LM7/d$b;->a()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
