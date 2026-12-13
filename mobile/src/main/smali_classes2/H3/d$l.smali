.class public final LH3/d$l;
.super Lkotlin/jvm/internal/r;
.source "DnsServersManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH3/d;->s(ILjava/lang/String;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LH3/d$c;",
        "LH3/d$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LH3/d$c;",
        "data",
        "a",
        "(LH3/d$c;)LH3/d$c;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LH3/d;

.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LH3/d;ILjava/lang/String;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LH3/d;",
            "I",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LH3/d$l;->e:LH3/d;

    .line 2
    .line 3
    iput p2, p0, LH3/d$l;->i:I

    .line 4
    .line 5
    iput-object p3, p0, LH3/d$l;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, LH3/d$l;->k:Ljava/util/List;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LH3/d$c;)LH3/d$c;
    .locals 5

    .line 1
    const-string v0, "data"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LH3/d$c;->b()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget v1, p0, LH3/d$l;->i:I

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    move-object v3, v2

    .line 27
    check-cast v3, LI3/b;

    .line 28
    .line 29
    invoke-virtual {v3}, LI3/b;->a()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-ne v3, v1, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v2, 0x0

    .line 37
    :goto_0
    check-cast v2, LI3/b;

    .line 38
    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    iget-object v0, p0, LH3/d$l;->j:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v1, p0, LH3/d$l;->k:Ljava/util/List;

    .line 44
    .line 45
    invoke-virtual {v2, v0}, LI3/b;->e(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2, v1}, LI3/b;->f(Ljava/util/List;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    iget-object v0, p0, LH3/d$l;->e:LH3/d;

    .line 52
    .line 53
    new-instance v1, LH3/d$l$a;

    .line 54
    .line 55
    iget v2, p0, LH3/d$l;->i:I

    .line 56
    .line 57
    iget-object v3, p0, LH3/d$l;->j:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v4, p0, LH3/d$l;->k:Ljava/util/List;

    .line 60
    .line 61
    invoke-direct {v1, v2, v3, v4}, LH3/d$l$a;-><init>(ILjava/lang/String;Ljava/util/List;)V

    .line 62
    .line 63
    .line 64
    invoke-static {v0, v1}, LH3/d;->d(LH3/d;Lkotlin/jvm/functions/Function1;)V

    .line 65
    .line 66
    .line 67
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LH3/d$c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LH3/d$l;->a(LH3/d$c;)LH3/d$c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
