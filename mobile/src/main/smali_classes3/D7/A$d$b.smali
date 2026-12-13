.class public final LD7/A$d$b;
.super Lkotlin/jvm/internal/r;
.source "KPropertyImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LD7/A$d;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LJ7/X;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0004\u0008\u0000\u0010\u0000\"\u0006\u0008\u0001\u0010\u0000 \u0001H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "V",
        "LJ7/X;",
        "kotlin.jvm.PlatformType",
        "a",
        "()LJ7/X;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LD7/A$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LD7/A$d<",
            "TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LD7/A$d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD7/A$d<",
            "TV;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LD7/A$d$b;->e:LD7/A$d;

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
.method public final a()LJ7/X;
    .locals 3

    .line 1
    iget-object v0, p0, LD7/A$d$b;->e:LD7/A$d;

    .line 2
    .line 3
    invoke-virtual {v0}, LD7/A$a;->K()LD7/A;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LD7/A;->M()LJ7/V;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, LJ7/V;->getSetter()LJ7/X;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LD7/A$d$b;->e:LD7/A$d;

    .line 18
    .line 19
    invoke-virtual {v0}, LD7/A$a;->K()LD7/A;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, LD7/A;->M()LJ7/V;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sget-object v1, LK7/g;->a:LK7/g$a;

    .line 28
    .line 29
    invoke-virtual {v1}, LK7/g$a;->b()LK7/g;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1}, LK7/g$a;->b()LK7/g;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v0, v2, v1}, Lm8/e;->e(LJ7/V;LK7/g;LK7/g;)LM7/E;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    :cond_0
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LD7/A$d$b;->a()LJ7/X;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
