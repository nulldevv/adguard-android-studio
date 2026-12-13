.class public final LK2/d$d;
.super Lkotlin/jvm/internal/r;
.source "DnsServersManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK2/d;->f(Ljava/lang/String;Ljava/util/List;ZLL2/c;)LL2/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LK2/d$c;",
        "LK2/d$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LK2/d$c;",
        "data",
        "a",
        "(LK2/d$c;)LK2/d$c;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LL2/b;

.field public final synthetic i:LK2/d;

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(LL2/b;LK2/d;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/d$d;->e:LL2/b;

    .line 2
    .line 3
    iput-object p2, p0, LK2/d$d;->i:LK2/d;

    .line 4
    .line 5
    iput-boolean p3, p0, LK2/d$d;->j:Z

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LK2/d$c;)LK2/d$c;
    .locals 3

    .line 1
    const-string v0, "data"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LK2/d$c;->b()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, LK2/d$d;->e:LL2/b;

    .line 11
    .line 12
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LK2/d$d;->i:LK2/d;

    .line 16
    .line 17
    new-instance v1, LK2/d$d$a;

    .line 18
    .line 19
    iget-object v2, p0, LK2/d$d;->e:LL2/b;

    .line 20
    .line 21
    invoke-direct {v1, v2}, LK2/d$d$a;-><init>(LL2/b;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v0, v1}, LK2/d;->d(LK2/d;Lkotlin/jvm/functions/Function1;)V

    .line 25
    .line 26
    .line 27
    iget-boolean v0, p0, LK2/d$d;->j:Z

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    iget-object v0, p0, LK2/d$d;->e:LL2/b;

    .line 32
    .line 33
    invoke-virtual {p1, v0}, LK2/d$c;->g(LL2/b;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, LK2/d$d;->i:LK2/d;

    .line 37
    .line 38
    invoke-static {v0}, LK2/d;->b(LK2/d;)LK2/f;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget-object v1, p0, LK2/d$d;->e:LL2/b;

    .line 43
    .line 44
    invoke-virtual {v1}, LL2/b;->a()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-interface {v0, v1}, LK2/f;->q0(Ljava/lang/Integer;)V

    .line 53
    .line 54
    .line 55
    :cond_0
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LK2/d$c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LK2/d$d;->a(LK2/d$c;)LK2/d$c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
