.class public final LP8/C$b;
.super Lkotlin/jvm/internal/r;
.source "CoroutineContext.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP8/C;->a(Lj7/g;Lj7/g;Z)Lj7/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Lj7/g;",
        "Lj7/g$b;",
        "Lj7/g;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Lj7/g;",
        "result",
        "Lj7/g$b;",
        "element",
        "a",
        "(Lj7/g;Lj7/g$b;)Lj7/g;"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Lj7/g;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/G;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/G<",
            "Lj7/g;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP8/C$b;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iput-boolean p2, p0, LP8/C$b;->i:Z

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Lj7/g;Lj7/g$b;)Lj7/g;
    .locals 4

    .line 1
    instance-of v0, p2, LP8/B;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p1, p2}, Lj7/g;->plus(Lj7/g;)Lj7/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object v0, p0, LP8/C$b;->e:Lkotlin/jvm/internal/G;

    .line 11
    .line 12
    iget-object v0, v0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lj7/g;

    .line 15
    .line 16
    invoke-interface {p2}, Lj7/g$b;->getKey()Lj7/g$c;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v0, v1}, Lj7/g;->get(Lj7/g$c;)Lj7/g$b;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-nez v0, :cond_2

    .line 25
    .line 26
    iget-boolean v0, p0, LP8/C$b;->i:Z

    .line 27
    .line 28
    check-cast p2, LP8/B;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-interface {p2}, LP8/B;->f0()LP8/B;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    :cond_1
    invoke-interface {p1, p2}, Lj7/g;->plus(Lj7/g;)Lj7/g;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_2
    iget-object v1, p0, LP8/C$b;->e:Lkotlin/jvm/internal/G;

    .line 42
    .line 43
    iget-object v2, v1, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v2, Lj7/g;

    .line 46
    .line 47
    invoke-interface {p2}, Lj7/g$b;->getKey()Lj7/g$c;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-interface {v2, v3}, Lj7/g;->minusKey(Lj7/g$c;)Lj7/g;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    iput-object v2, v1, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p2, LP8/B;

    .line 58
    .line 59
    invoke-interface {p2, v0}, LP8/B;->K(Lj7/g$b;)Lj7/g;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-interface {p1, p2}, Lj7/g;->plus(Lj7/g;)Lj7/g;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lj7/g;

    .line 2
    .line 3
    check-cast p2, Lj7/g$b;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LP8/C$b;->a(Lj7/g;Lj7/g$b;)Lj7/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
