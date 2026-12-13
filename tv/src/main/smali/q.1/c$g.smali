.class public final Lq/c$g;
.super Lkotlin/jvm/internal/r;
.source "ConflictCaseManagerImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq/c;->g2(Lq/d;Ljava/util/Set;)Lkotlin/jvm/functions/Function2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "LJ3/a;",
        "Landroid/content/Context;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LJ3/a;",
        "Landroid/content/Context;",
        "context",
        "Lm6/E;",
        "a",
        "(LJ3/a;Landroid/content/Context;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lq/c;

.field public final synthetic i:Lq/d;

.field public final synthetic j:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lq/c;Lq/d;Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq/c;",
            "Lq/d;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lq/c$g;->e:Lq/c;

    .line 2
    .line 3
    iput-object p2, p0, Lq/c$g;->i:Lq/d;

    .line 4
    .line 5
    iput-object p3, p0, Lq/c$g;->j:Ljava/util/Set;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LJ3/a;Landroid/content/Context;)V
    .locals 7

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LJ3/a;->p()Le4/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lq/c$g;->e:Lq/c;

    .line 16
    .line 17
    iget-object v2, p0, Lq/c$g;->i:Lq/d;

    .line 18
    .line 19
    invoke-static {v1, v2}, Lq/c;->Z1(Lq/c;Lq/d;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Le4/b;->g(Ljava/lang/CharSequence;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, LJ3/a;->j()Le4/b;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lq/c$g;->e:Lq/c;

    .line 31
    .line 32
    iget-object v2, p0, Lq/c$g;->i:Lq/d;

    .line 33
    .line 34
    iget-object v3, p0, Lq/c$g;->j:Ljava/util/Set;

    .line 35
    .line 36
    new-instance v4, Ljava/util/ArrayList;

    .line 37
    .line 38
    const/16 v5, 0xa

    .line 39
    .line 40
    invoke-static {v3, v5}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 45
    .line 46
    .line 47
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-eqz v5, :cond_0

    .line 56
    .line 57
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    check-cast v5, Ljava/lang/String;

    .line 62
    .line 63
    invoke-static {v1}, Lq/c;->z0(Lq/c;)Lh/d;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-virtual {v6, v5}, Lh/d;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    invoke-static {v1, v2, v4}, Lq/c;->Y1(Lq/c;Lq/d;Ljava/util/List;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v0, v1}, Le4/b;->g(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    const/4 v0, 0x1

    .line 83
    invoke-virtual {p1, v0}, LJ3/a;->t(Z)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1}, LJ3/a;->h()Le4/a;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    sget v1, Le/b;->f:I

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Le4/a;->f(I)V

    .line 93
    .line 94
    .line 95
    sget-object v0, LK3/c;->Activity:LK3/c;

    .line 96
    .line 97
    new-instance v1, Lq/c$g$a;

    .line 98
    .line 99
    iget-object v2, p0, Lq/c$g;->e:Lq/c;

    .line 100
    .line 101
    iget-object v3, p0, Lq/c$g;->i:Lq/d;

    .line 102
    .line 103
    iget-object v4, p0, Lq/c$g;->j:Ljava/util/Set;

    .line 104
    .line 105
    invoke-direct {v1, p2, v2, v3, v4}, Lq/c$g$a;-><init>(Landroid/content/Context;Lq/c;Lq/d;Ljava/util/Set;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1, v0, v1}, LJ3/a;->q(LK3/c;Lkotlin/jvm/functions/Function2;)V

    .line 109
    .line 110
    .line 111
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LJ3/a;

    .line 2
    .line 3
    check-cast p2, Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lq/c$g;->a(LJ3/a;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 9
    .line 10
    return-object p1
.end method
