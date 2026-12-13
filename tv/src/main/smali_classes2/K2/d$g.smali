.class public final LK2/d$g;
.super Lkotlin/jvm/internal/r;
.source "DnsServersManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK2/d;->n(I)V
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
.field public final synthetic e:LK2/d;

.field public final synthetic i:I


# direct methods
.method public constructor <init>(LK2/d;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/d$g;->e:LK2/d;

    .line 2
    .line 3
    iput p2, p0, LK2/d$g;->i:I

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
    new-instance v1, LK2/d$g$a;

    .line 11
    .line 12
    iget v2, p0, LK2/d$g;->i:I

    .line 13
    .line 14
    invoke-direct {v1, v2}, LK2/d$g$a;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1}, Ln6/q;->I(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Z

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, LK2/d$g;->e:LK2/d;

    .line 21
    .line 22
    new-instance v1, LK2/d$g$b;

    .line 23
    .line 24
    iget v2, p0, LK2/d$g;->i:I

    .line 25
    .line 26
    invoke-direct {v1, v0, v2}, LK2/d$g$b;-><init>(LK2/d;I)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0, v1}, LK2/d;->d(LK2/d;Lkotlin/jvm/functions/Function1;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, LK2/d$g;->e:LK2/d;

    .line 33
    .line 34
    invoke-static {v0}, LK2/d;->b(LK2/d;)LK2/f;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v0}, LK2/f;->t0()Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget v1, p0, LK2/d$g;->i:I

    .line 43
    .line 44
    if-nez v0, :cond_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-ne v0, v1, :cond_1

    .line 52
    .line 53
    iget-object v0, p0, LK2/d$g;->e:LK2/d;

    .line 54
    .line 55
    invoke-static {v0}, LK2/d;->b(LK2/d;)LK2/f;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-interface {v0, v1}, LK2/f;->q0(Ljava/lang/Integer;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v1}, LK2/d$c;->g(LL2/b;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    :goto_0
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LK2/d$c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LK2/d$g;->a(LK2/d$c;)LK2/d$c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
