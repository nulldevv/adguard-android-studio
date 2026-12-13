.class public final LT8/i$a$a;
.super Ll7/l;
.source "Combine.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LT8/i$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ll7/l;",
        "Lkotlin/jvm/functions/Function2<",
        "LP8/G;",
        "Lj7/d<",
        "-",
        "Le7/E;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\u0008\u0000\u0010\u0000\"\u0004\u0008\u0001\u0010\u0001*\u00020\u0002H\u008a@\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "R",
        "T",
        "LP8/G;",
        "Le7/E;",
        "<anonymous>",
        "(LP8/G;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation

.annotation runtime Ll7/f;
    c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1"
    f = "Combine.kt"
    l = {
        0x1f
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public e:I

.field public final synthetic i:[LS8/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "LS8/e<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic j:I

.field public final synthetic k:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final synthetic l:LR8/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LR8/d<",
            "Lf7/F<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>([LS8/e;ILjava/util/concurrent/atomic/AtomicInteger;LR8/d;Lj7/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LS8/e<",
            "+TT;>;I",
            "Ljava/util/concurrent/atomic/AtomicInteger;",
            "LR8/d<",
            "Lf7/F<",
            "Ljava/lang/Object;",
            ">;>;",
            "Lj7/d<",
            "-",
            "LT8/i$a$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LT8/i$a$a;->i:[LS8/e;

    .line 2
    .line 3
    iput p2, p0, LT8/i$a$a;->j:I

    .line 4
    .line 5
    iput-object p3, p0, LT8/i$a$a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    .line 7
    iput-object p4, p0, LT8/i$a$a;->l:LR8/d;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Ll7/l;-><init>(ILj7/d;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lj7/d;)Lj7/d;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lj7/d<",
            "*>;)",
            "Lj7/d<",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, LT8/i$a$a;

    .line 2
    .line 3
    iget-object v1, p0, LT8/i$a$a;->i:[LS8/e;

    .line 4
    .line 5
    iget v2, p0, LT8/i$a$a;->j:I

    .line 6
    .line 7
    iget-object v3, p0, LT8/i$a$a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 8
    .line 9
    iget-object v4, p0, LT8/i$a$a;->l:LR8/d;

    .line 10
    .line 11
    move-object v0, p1

    .line 12
    move-object v5, p2

    .line 13
    invoke-direct/range {v0 .. v5}, LT8/i$a$a;-><init>([LS8/e;ILjava/util/concurrent/atomic/AtomicInteger;LR8/d;Lj7/d;)V

    .line 14
    .line 15
    .line 16
    return-object p1
.end method

.method public final invoke(LP8/G;Lj7/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LP8/G;",
            "Lj7/d<",
            "-",
            "Le7/E;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LT8/i$a$a;->create(Ljava/lang/Object;Lj7/d;)Lj7/d;

    move-result-object p1

    check-cast p1, LT8/i$a$a;

    sget-object p2, Le7/E;->a:Le7/E;

    invoke-virtual {p1, p2}, LT8/i$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LP8/G;

    check-cast p2, Lj7/d;

    invoke-virtual {p0, p1, p2}, LT8/i$a$a;->invoke(LP8/G;Lj7/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-static {}, Lk7/b;->d()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LT8/i$a$a;->e:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-ne v1, v3, :cond_0

    .line 12
    .line 13
    :try_start_0
    invoke-static {p1}, Le7/p;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p1

    .line 27
    :cond_1
    invoke-static {p1}, Le7/p;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :try_start_1
    iget-object p1, p0, LT8/i$a$a;->i:[LS8/e;

    .line 31
    .line 32
    iget v1, p0, LT8/i$a$a;->j:I

    .line 33
    .line 34
    aget-object p1, p1, v1

    .line 35
    .line 36
    new-instance v4, LT8/i$a$a$a;

    .line 37
    .line 38
    iget-object v5, p0, LT8/i$a$a;->l:LR8/d;

    .line 39
    .line 40
    invoke-direct {v4, v5, v1}, LT8/i$a$a$a;-><init>(LR8/d;I)V

    .line 41
    .line 42
    .line 43
    iput v3, p0, LT8/i$a$a;->e:I

    .line 44
    .line 45
    invoke-interface {p1, v4, p0}, LS8/e;->collect(LS8/f;Lj7/d;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    if-ne p1, v0, :cond_2

    .line 50
    .line 51
    return-object v0

    .line 52
    :cond_2
    :goto_0
    iget-object p1, p0, LT8/i$a$a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-nez p1, :cond_3

    .line 59
    .line 60
    iget-object p1, p0, LT8/i$a$a;->l:LR8/d;

    .line 61
    .line 62
    invoke-static {p1, v2, v3, v2}, LR8/u$a;->a(LR8/u;Ljava/lang/Throwable;ILjava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    :cond_3
    sget-object p1, Le7/E;->a:Le7/E;

    .line 66
    .line 67
    return-object p1

    .line 68
    :goto_1
    iget-object v0, p0, LT8/i$a$a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-nez v0, :cond_4

    .line 75
    .line 76
    iget-object v0, p0, LT8/i$a$a;->l:LR8/d;

    .line 77
    .line 78
    invoke-static {v0, v2, v3, v2}, LR8/u$a;->a(LR8/u;Ljava/lang/Throwable;ILjava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    :cond_4
    throw p1
.end method
