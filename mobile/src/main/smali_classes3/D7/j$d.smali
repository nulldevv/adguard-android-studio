.class public final LD7/j$d;
.super Lkotlin/jvm/internal/r;
.source "KCallableImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LD7/j;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LD7/C;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0006\u0008\u0000\u0010\u0000 \u0001H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "R",
        "LD7/C;",
        "kotlin.jvm.PlatformType",
        "a",
        "()LD7/C;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LD7/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LD7/j<",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LD7/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD7/j<",
            "+TR;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LD7/j$d;->e:LD7/j;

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
.method public final a()LD7/C;
    .locals 4

    .line 1
    new-instance v0, LD7/C;

    .line 2
    .line 3
    iget-object v1, p0, LD7/j$d;->e:LD7/j;

    .line 4
    .line 5
    invoke-virtual {v1}, LD7/j;->F()LJ7/b;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, LJ7/a;->getReturnType()LA8/G;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    new-instance v2, LD7/j$d$a;

    .line 17
    .line 18
    iget-object v3, p0, LD7/j$d;->e:LD7/j;

    .line 19
    .line 20
    invoke-direct {v2, v3}, LD7/j$d$a;-><init>(LD7/j;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {v0, v1, v2}, LD7/C;-><init>(LA8/G;Lt7/a;)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LD7/j$d;->a()LD7/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
