.class public final LI2/d0$k$a;
.super Lkotlin/jvm/internal/r;
.source "UpdatesViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/d0$k;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LM3/d;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LM3/d;",
        "it",
        "Le7/E;",
        "a",
        "(LM3/d;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LI2/d0;

.field public final synthetic i:J


# direct methods
.method public constructor <init>(LI2/d0;J)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/d0$k$a;->e:LI2/d0;

    .line 2
    .line 3
    iput-wide p2, p0, LI2/d0$k$a;->i:J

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
.method public final a(LM3/d;)V
    .locals 6

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Li/d$b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p1, Li/d$b;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    if-nez p1, :cond_1

    .line 15
    .line 16
    sget-object p1, LI2/d0$a$b;->a:LI2/d0$a$b;

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    instance-of v0, p1, Li/d$b$b;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    return-void

    .line 24
    :cond_2
    instance-of v0, p1, Li/d$b$a;

    .line 25
    .line 26
    if-eqz v0, :cond_6

    .line 27
    .line 28
    check-cast p1, Li/d$b$a;

    .line 29
    .line 30
    invoke-virtual {p1}, Li/d$b$a;->a()Li/d$d;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    sget-object v0, Li/d$d$b;->a:Li/d$d$b;

    .line 35
    .line 36
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    sget-object p1, LI2/d0$a$a;->a:LI2/d0$a$a;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    sget-object v0, Li/d$d$a;->a:Li/d$d$a;

    .line 46
    .line 47
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_4

    .line 52
    .line 53
    sget-object p1, LI2/d0$a$b;->a:LI2/d0$a$b;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_4
    instance-of v0, p1, Li/d$d$c;

    .line 57
    .line 58
    if-eqz v0, :cond_5

    .line 59
    .line 60
    new-instance v0, LI2/d0$a$d;

    .line 61
    .line 62
    check-cast p1, Li/d$d$c;

    .line 63
    .line 64
    invoke-virtual {p1}, Li/d$d$c;->a()Li/c;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-direct {v0, p1}, LI2/d0$a$d;-><init>(Li/c;)V

    .line 69
    .line 70
    .line 71
    move-object p1, v0

    .line 72
    :goto_1
    iget-object v0, p0, LI2/d0$k$a;->e:LI2/d0;

    .line 73
    .line 74
    iget-wide v1, p0, LI2/d0$k$a;->i:J

    .line 75
    .line 76
    invoke-static {v0}, LI2/d0;->c(LI2/d0;)Ljava/util/concurrent/atomic/AtomicReference;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    new-instance v4, LI2/d0$k$a$a;

    .line 81
    .line 82
    iget-object v5, p0, LI2/d0$k$a;->e:LI2/d0;

    .line 83
    .line 84
    invoke-direct {v4, v5, p1}, LI2/d0$k$a$a;-><init>(LI2/d0;LI2/d0$a;)V

    .line 85
    .line 86
    .line 87
    invoke-static {v0, v1, v2, v3, v4}, LI2/d0;->l(LI2/d0;JLjava/util/concurrent/atomic/AtomicReference;Lt7/a;)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :cond_5
    new-instance p1, Le7/l;

    .line 92
    .line 93
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 94
    .line 95
    .line 96
    throw p1

    .line 97
    :cond_6
    new-instance p1, Le7/l;

    .line 98
    .line 99
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 100
    .line 101
    .line 102
    throw p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM3/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LI2/d0$k$a;->a(LM3/d;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
