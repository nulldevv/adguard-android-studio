.class public final LN2/b$d$b;
.super Lkotlin/jvm/internal/r;
.source "ImportViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN2/b$d;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LO2/j;",
        "LO2/j;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LO2/j;",
        "state",
        "a",
        "(LO2/j;)LO2/j;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LO2/c;

.field public final synthetic i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LL/a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:LN2/b;


# direct methods
.method public constructor <init>(LO2/c;Ljava/util/List;LN2/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO2/c;",
            "Ljava/util/List<",
            "+",
            "LL/a;",
            ">;",
            "LN2/b;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LN2/b$d$b;->e:LO2/c;

    .line 2
    .line 3
    iput-object p2, p0, LN2/b$d$b;->i:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, LN2/b$d$b;->j:LN2/b;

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
.method public final a(LO2/j;)LO2/j;
    .locals 8

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LO2/j;->e()LO2/k;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    instance-of v0, v0, LO2/k$e;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_0
    iget-object v1, p0, LN2/b$d$b;->e:LO2/c;

    .line 16
    .line 17
    iget-object v5, p0, LN2/b$d$b;->i:Ljava/util/List;

    .line 18
    .line 19
    const/4 v6, 0x7

    .line 20
    const/4 v7, 0x0

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    invoke-static/range {v1 .. v7}, LO2/c;->b(LO2/c;Landroid/net/Uri;Lj0/e;LO2/o;Ljava/util/List;ILjava/lang/Object;)LO2/c;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p1, v0}, LO2/j;->f(LO2/c;)V

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, LN2/b$d$b;->j:LN2/b;

    .line 32
    .line 33
    invoke-static {v1, p1}, LN2/b;->l(LN2/b;LO2/j;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    invoke-virtual {p1, v1}, LO2/j;->g(Z)V

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, LN2/b$d$b;->j:LN2/b;

    .line 44
    .line 45
    invoke-static {v1}, LN2/b;->n(LN2/b;)LC2/a;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-interface {v1}, LC2/a;->b()V

    .line 50
    .line 51
    .line 52
    :cond_1
    iget-object v1, p0, LN2/b$d$b;->j:LN2/b;

    .line 53
    .line 54
    const/4 v2, 0x2

    .line 55
    const/4 v3, 0x0

    .line 56
    invoke-static {v1, v0, v3, v2, v3}, LN2/b;->A(LN2/b;LO2/c;Ljava/util/Set;ILjava/lang/Object;)LO2/k;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {p1, v0}, LO2/j;->j(LO2/k;)V

    .line 61
    .line 62
    .line 63
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LO2/j;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN2/b$d$b;->a(LO2/j;)LO2/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
