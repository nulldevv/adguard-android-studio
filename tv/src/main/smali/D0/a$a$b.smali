.class public final LD0/a$a$b;
.super Lkotlin/jvm/internal/r;
.source "PeriodicUpdateJobFactory.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LD0/a$a;->e(Ljava/lang/String;)Lkotlin/jvm/functions/Function2;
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
.field public final synthetic e:LD0/a$a;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LD0/a$a;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD0/a$a$b;->e:LD0/a$a;

    .line 2
    .line 3
    iput-object p2, p0, LD0/a$a$b;->i:Ljava/lang/String;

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
.method public final a(LJ3/a;Landroid/content/Context;)V
    .locals 3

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
    sget v1, Le/j;->n1:I

    .line 16
    .line 17
    invoke-virtual {p2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v2, "getString(...)"

    .line 22
    .line 23
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Le4/b;->g(Ljava/lang/CharSequence;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, LJ3/a;->j()Le4/b;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, LD0/a$a$b;->e:LD0/a$a;

    .line 34
    .line 35
    iget-object v2, p0, LD0/a$a$b;->i:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {v1, p2, v2}, LD0/a$a;->a(LD0/a$a;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v0, v1}, Le4/b;->g(Ljava/lang/CharSequence;)V

    .line 42
    .line 43
    .line 44
    sget v0, Le/d;->b:I

    .line 45
    .line 46
    invoke-virtual {p1, v0}, LJ3/a;->w(I)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, LD0/a$a$b;->e:LD0/a$a;

    .line 50
    .line 51
    invoke-static {v0}, LD0/a$a;->c(LD0/a$a;)LU0/a;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-interface {v0}, LU0/a;->c0()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    const/4 v1, 0x5

    .line 60
    const/4 v2, 0x1

    .line 61
    if-ge v0, v1, :cond_0

    .line 62
    .line 63
    invoke-virtual {p1, v2}, LJ3/a;->t(Z)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, LD0/a$a$b;->e:LD0/a$a;

    .line 67
    .line 68
    invoke-static {v0}, LD0/a$a;->c(LD0/a$a;)LU0/a;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-interface {v0}, LU0/a;->c0()I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    add-int/2addr v1, v2

    .line 77
    invoke-interface {v0, v1}, LU0/a;->S0(I)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_0
    invoke-virtual {p1, v2}, LJ3/a;->v(Z)V

    .line 82
    .line 83
    .line 84
    const/4 v0, 0x0

    .line 85
    invoke-virtual {p1, v0}, LJ3/a;->t(Z)V

    .line 86
    .line 87
    .line 88
    :goto_0
    iget-object v0, p0, LD0/a$a$b;->e:LD0/a$a;

    .line 89
    .line 90
    invoke-static {v0}, LD0/a$a;->b(LD0/a$a;)LQ1/h;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    sget-object v1, LQ1/i;->Updates:LQ1/i;

    .line 95
    .line 96
    invoke-interface {v0, p2, v1}, LQ1/h;->b(Landroid/content/Context;LQ1/i;)Landroid/content/Intent;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    if-eqz p2, :cond_1

    .line 101
    .line 102
    sget-object v0, LK3/c;->Activity:LK3/c;

    .line 103
    .line 104
    new-instance v1, LD0/a$a$b$a;

    .line 105
    .line 106
    invoke-direct {v1, p2}, LD0/a$a$b$a;-><init>(Landroid/content/Intent;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1, v0, v1}, LJ3/a;->q(LK3/c;Lkotlin/jvm/functions/Function2;)V

    .line 110
    .line 111
    .line 112
    :cond_1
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
    invoke-virtual {p0, p1, p2}, LD0/a$a$b;->a(LJ3/a;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 9
    .line 10
    return-object p1
.end method
