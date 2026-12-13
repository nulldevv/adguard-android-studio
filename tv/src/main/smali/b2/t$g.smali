.class public final Lb2/t$g;
.super Lkotlin/jvm/internal/r;
.source "TvDialogUpdatesViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/t;->k()Lb2/t$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LP2/d;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LP2/d;",
        "it",
        "Lm6/E;",
        "a",
        "(LP2/d;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lb2/t$a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Ljava/util/concurrent/CountDownLatch;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/F;Ljava/util/concurrent/CountDownLatch;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/F<",
            "Lb2/t$a;",
            ">;",
            "Ljava/util/concurrent/CountDownLatch;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb2/t$g;->e:Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/t$g;->i:Ljava/util/concurrent/CountDownLatch;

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
.method public final a(LP2/d;)V
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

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
    sget-object p1, Lb2/t$a$b;->a:Lb2/t$a$b;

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
    sget-object p1, Lb2/t$a$c;->a:Lb2/t$a$c;

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_2
    instance-of v0, p1, Li/d$b$a;

    .line 27
    .line 28
    if-eqz v0, :cond_7

    .line 29
    .line 30
    check-cast p1, Li/d$b$a;

    .line 31
    .line 32
    invoke-virtual {p1}, Li/d$b$a;->a()Li/d$d;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    sget-object v0, Li/d$d$b;->a:Li/d$d$b;

    .line 37
    .line 38
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    sget-object p1, Lb2/t$a$a;->a:Lb2/t$a$a;

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_3
    sget-object v0, Li/d$d$a;->a:Li/d$d$a;

    .line 48
    .line 49
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    sget-object p1, Lb2/t$a$b;->a:Lb2/t$a$b;

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_4
    instance-of v0, p1, Li/d$d$c;

    .line 59
    .line 60
    if-eqz v0, :cond_6

    .line 61
    .line 62
    new-instance v0, Lb2/t$a$d;

    .line 63
    .line 64
    check-cast p1, Li/d$d$c;

    .line 65
    .line 66
    invoke-virtual {p1}, Li/d$d$c;->a()Li/c;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-direct {v0, p1}, Lb2/t$a$d;-><init>(Li/c;)V

    .line 71
    .line 72
    .line 73
    move-object p1, v0

    .line 74
    :goto_1
    sget-object v0, Lb2/t$a$c;->a:Lb2/t$a$c;

    .line 75
    .line 76
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-nez v0, :cond_5

    .line 81
    .line 82
    iget-object v0, p0, Lb2/t$g;->e:Lkotlin/jvm/internal/F;

    .line 83
    .line 84
    iput-object p1, v0, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 85
    .line 86
    iget-object p1, p0, Lb2/t$g;->i:Ljava/util/concurrent/CountDownLatch;

    .line 87
    .line 88
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 89
    .line 90
    .line 91
    :cond_5
    return-void

    .line 92
    :cond_6
    new-instance p1, Lm6/l;

    .line 93
    .line 94
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 95
    .line 96
    .line 97
    throw p1

    .line 98
    :cond_7
    new-instance p1, Lm6/l;

    .line 99
    .line 100
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 101
    .line 102
    .line 103
    throw p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LP2/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb2/t$g;->a(LP2/d;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
