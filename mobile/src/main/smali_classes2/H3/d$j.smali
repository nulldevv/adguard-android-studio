.class public final LH3/d$j;
.super Lkotlin/jvm/internal/r;
.source "DnsServersManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH3/d;->q(Ljava/util/List;)V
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
.field public final synthetic e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LI3/b;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:LH3/d;


# direct methods
.method public constructor <init>(Ljava/util/List;LH3/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LI3/b;",
            ">;",
            "LH3/d;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LH3/d$j;->e:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, LH3/d$j;->i:LH3/d;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(LH3/d$c;)LH3/d$c;
    .locals 3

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
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, LH3/d$c;->b()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, LH3/d$j;->e:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, LH3/d$j;->i:LH3/d;

    .line 23
    .line 24
    new-instance v1, LH3/d$j$a;

    .line 25
    .line 26
    iget-object v2, p0, LH3/d$j;->e:Ljava/util/List;

    .line 27
    .line 28
    invoke-direct {v1, v2}, LH3/d$j$a;-><init>(Ljava/util/List;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0, v1}, LH3/d;->d(LH3/d;Lkotlin/jvm/functions/Function1;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LH3/d$c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LH3/d$j;->a(LH3/d$c;)LH3/d$c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
