.class public final LG0/e$e;
.super Lkotlin/jvm/internal/r;
.source "SlowDownNotificationManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG0/e;->g(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "LJ4/a;",
        "Landroid/content/Context;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LJ4/a;",
        "Landroid/content/Context;",
        "context",
        "Le7/E;",
        "a",
        "(LJ4/a;Landroid/content/Context;)V"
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
            "LG0/e$d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LG0/e$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LG0/e$e;->e:Ljava/util/List;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(LJ4/a;Landroid/content/Context;)V
    .locals 10

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LG0/e$e;->e:Ljava/util/List;

    .line 12
    .line 13
    sget v0, Le/l;->Mf:I

    .line 14
    .line 15
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const-string v0, "getString(...)"

    .line 20
    .line 21
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    new-instance v7, LG0/e$e$b;

    .line 25
    .line 26
    invoke-direct {v7, p2}, LG0/e$e$b;-><init>(Landroid/content/Context;)V

    .line 27
    .line 28
    .line 29
    const/16 v8, 0x1e

    .line 30
    .line 31
    const/4 v9, 0x0

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    const/4 v6, 0x0

    .line 36
    invoke-static/range {v1 .. v9}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    sget v3, Le/l;->sA:I

    .line 45
    .line 46
    invoke-virtual {v2, v3}, Li5/c;->g(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    sget v3, Le/l;->rA:I

    .line 54
    .line 55
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {p2, v3, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2, v1}, Li5/c;->h(Ljava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    sget v0, Le/e;->z:I

    .line 70
    .line 71
    invoke-virtual {p1, v0}, LJ4/a;->w(I)V

    .line 72
    .line 73
    .line 74
    sget-object v0, LK4/c;->BroadcastReceiver:LK4/c;

    .line 75
    .line 76
    new-instance v1, LG0/e$e$a;

    .line 77
    .line 78
    iget-object v2, p0, LG0/e$e;->e:Ljava/util/List;

    .line 79
    .line 80
    invoke-direct {v1, p2, v2}, LG0/e$e$a;-><init>(Landroid/content/Context;Ljava/util/List;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v0, v1}, LJ4/a;->e(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 84
    .line 85
    .line 86
    const/4 p2, 0x1

    .line 87
    invoke-virtual {p1, p2}, LJ4/a;->v(Z)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LJ4/a;

    .line 2
    .line 3
    check-cast p2, Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LG0/e$e;->a(LJ4/a;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Le7/E;->a:Le7/E;

    .line 9
    .line 10
    return-object p1
.end method
