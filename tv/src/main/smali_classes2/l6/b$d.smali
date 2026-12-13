.class public final Ll6/b$d;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "ReplaySubject.java"

# interfaces
.implements Ll6/b$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll6/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicReference<",
        "Ljava/lang/Object;",
        ">;",
        "Ll6/b$b<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final e:I

.field public i:I

.field public volatile j:Ll6/b$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ll6/b$a<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public k:Ll6/b$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ll6/b$a<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public volatile l:Z


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Ll6/b$d;->e:I

    .line 5
    .line 6
    new-instance p1, Ll6/b$a;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p1, v0}, Ll6/b$a;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Ll6/b$d;->k:Ll6/b$a;

    .line 13
    .line 14
    iput-object p1, p0, Ll6/b$d;->j:Ll6/b$a;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .locals 3

    .line 1
    new-instance v0, Ll6/b$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ll6/b$a;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Ll6/b$d;->k:Ll6/b$a;

    .line 7
    .line 8
    iput-object v0, p0, Ll6/b$d;->k:Ll6/b$a;

    .line 9
    .line 10
    iget v1, p0, Ll6/b$d;->i:I

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    add-int/2addr v1, v2

    .line 14
    iput v1, p0, Ll6/b$d;->i:I

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Ll6/b$d;->d()V

    .line 20
    .line 21
    .line 22
    iput-boolean v2, p0, Ll6/b$d;->l:Z

    .line 23
    .line 24
    return-void
.end method

.method public add(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ll6/b$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ll6/b$a;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Ll6/b$d;->k:Ll6/b$a;

    .line 7
    .line 8
    iput-object v0, p0, Ll6/b$d;->k:Ll6/b$a;

    .line 9
    .line 10
    iget v1, p0, Ll6/b$d;->i:I

    .line 11
    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    iput v1, p0, Ll6/b$d;->i:I

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Ll6/b$d;->c()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public b(Ll6/b$c;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ll6/b$c<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p1, Ll6/b$c;->e:LX5/f;

    .line 9
    .line 10
    iget-object v1, p1, Ll6/b$c;->j:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Ll6/b$a;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    iget-object v1, p0, Ll6/b$d;->j:Ll6/b$a;

    .line 18
    .line 19
    :cond_1
    move v3, v2

    .line 20
    :cond_2
    :goto_0
    iget-boolean v4, p1, Ll6/b$c;->k:Z

    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    if-eqz v4, :cond_3

    .line 24
    .line 25
    iput-object v5, p1, Ll6/b$c;->j:Ljava/lang/Object;

    .line 26
    .line 27
    return-void

    .line 28
    :cond_3
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    check-cast v4, Ll6/b$a;

    .line 33
    .line 34
    if-nez v4, :cond_5

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    if-eqz v4, :cond_4

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_4
    iput-object v1, p1, Ll6/b$c;->j:Ljava/lang/Object;

    .line 44
    .line 45
    neg-int v3, v3

    .line 46
    invoke-virtual {p1, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-nez v3, :cond_2

    .line 51
    .line 52
    return-void

    .line 53
    :cond_5
    iget-object v1, v4, Ll6/b$a;->e:Ljava/lang/Object;

    .line 54
    .line 55
    iget-boolean v6, p0, Ll6/b$d;->l:Z

    .line 56
    .line 57
    if-eqz v6, :cond_7

    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    if-nez v6, :cond_7

    .line 64
    .line 65
    invoke-static {v1}, Lh6/b;->isComplete(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-eqz v3, :cond_6

    .line 70
    .line 71
    invoke-interface {v0}, LX5/f;->a()V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_6
    invoke-static {v1}, Lh6/b;->getError(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-interface {v0, v1}, LX5/f;->onError(Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    :goto_1
    iput-object v5, p1, Ll6/b$c;->j:Ljava/lang/Object;

    .line 83
    .line 84
    iput-boolean v2, p1, Ll6/b$c;->k:Z

    .line 85
    .line 86
    return-void

    .line 87
    :cond_7
    invoke-interface {v0, v1}, LX5/f;->c(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    move-object v1, v4

    .line 91
    goto :goto_0
.end method

.method public c()V
    .locals 2

    .line 1
    iget v0, p0, Ll6/b$d;->i:I

    .line 2
    .line 3
    iget v1, p0, Ll6/b$d;->e:I

    .line 4
    .line 5
    if-le v0, v1, :cond_0

    .line 6
    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 8
    .line 9
    iput v0, p0, Ll6/b$d;->i:I

    .line 10
    .line 11
    iget-object v0, p0, Ll6/b$d;->j:Ll6/b$a;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ll6/b$a;

    .line 18
    .line 19
    iput-object v0, p0, Ll6/b$d;->j:Ll6/b$a;

    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public d()V
    .locals 3

    .line 1
    iget-object v0, p0, Ll6/b$d;->j:Ll6/b$a;

    .line 2
    .line 3
    iget-object v1, v0, Ll6/b$a;->e:Ljava/lang/Object;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    new-instance v1, Ll6/b$a;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v1, v2}, Ll6/b$a;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Ll6/b$d;->j:Ll6/b$a;

    .line 21
    .line 22
    :cond_0
    return-void
.end method
