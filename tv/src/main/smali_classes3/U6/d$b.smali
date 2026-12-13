.class public final LU6/d$b;
.super Lkotlin/jvm/internal/r;
.source "AbstractTypeAliasDescriptor.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU6/d;-><init>(LH7/n;LR6/m;LS6/g;Lq7/f;LR6/b0;LR6/u;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/util/Collection<",
        "+",
        "LU6/I;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LU6/d;


# direct methods
.method public constructor <init>(LU6/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU6/d$b;->e:LU6/d;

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
            "LU6/I;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LU6/d$b;->e:LU6/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/d;->I0()Ljava/util/Collection;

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
    invoke-virtual {p0}, LU6/d$b;->a()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
