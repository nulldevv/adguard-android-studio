.class public final Ld7/b$e;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "ReplaySubject.java"

# interfaces
.implements Ld7/b$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld7/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicReference<",
        "Ljava/lang/Object;",
        ">;",
        "Ld7/b$b<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public volatile i:Z

.field public volatile j:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(I)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Ld7/b$e;->e:Ljava/util/List;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ld7/b$e;->e:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ld7/b$e;->c()V

    .line 7
    .line 8
    .line 9
    iget p1, p0, Ld7/b$e;->j:I

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    add-int/2addr p1, v0

    .line 13
    iput p1, p0, Ld7/b$e;->j:I

    .line 14
    .line 15
    iput-boolean v0, p0, Ld7/b$e;->i:Z

    .line 16
    .line 17
    return-void
.end method

.method public add(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ld7/b$e;->e:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget p1, p0, Ld7/b$e;->j:I

    .line 7
    .line 8
    add-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Ld7/b$e;->j:I

    .line 11
    .line 12
    return-void
.end method

.method public b(Ld7/b$c;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld7/b$c<",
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
    iget-object v0, p0, Ld7/b$e;->e:Ljava/util/List;

    .line 9
    .line 10
    iget-object v1, p1, Ld7/b$c;->e:LP6/f;

    .line 11
    .line 12
    iget-object v2, p1, Ld7/b$c;->j:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Ljava/lang/Integer;

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    :goto_0
    move v4, v3

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    const/4 v2, 0x0

    .line 26
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    iput-object v4, p1, Ld7/b$c;->j:Ljava/lang/Object;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    :goto_1
    iget-boolean v5, p1, Ld7/b$c;->k:Z

    .line 34
    .line 35
    const/4 v6, 0x0

    .line 36
    if-eqz v5, :cond_3

    .line 37
    .line 38
    iput-object v6, p1, Ld7/b$c;->j:Ljava/lang/Object;

    .line 39
    .line 40
    return-void

    .line 41
    :cond_3
    iget v5, p0, Ld7/b$e;->j:I

    .line 42
    .line 43
    :goto_2
    if-eq v5, v2, :cond_7

    .line 44
    .line 45
    iget-boolean v7, p1, Ld7/b$c;->k:Z

    .line 46
    .line 47
    if-eqz v7, :cond_4

    .line 48
    .line 49
    iput-object v6, p1, Ld7/b$c;->j:Ljava/lang/Object;

    .line 50
    .line 51
    return-void

    .line 52
    :cond_4
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    iget-boolean v8, p0, Ld7/b$e;->i:Z

    .line 57
    .line 58
    if-eqz v8, :cond_6

    .line 59
    .line 60
    add-int/lit8 v8, v2, 0x1

    .line 61
    .line 62
    if-ne v8, v5, :cond_6

    .line 63
    .line 64
    iget v5, p0, Ld7/b$e;->j:I

    .line 65
    .line 66
    if-ne v8, v5, :cond_6

    .line 67
    .line 68
    invoke-static {v7}, LZ6/b;->isComplete(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_5

    .line 73
    .line 74
    invoke-interface {v1}, LP6/f;->a()V

    .line 75
    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_5
    invoke-static {v7}, LZ6/b;->getError(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-interface {v1, v0}, LP6/f;->onError(Ljava/lang/Throwable;)V

    .line 83
    .line 84
    .line 85
    :goto_3
    iput-object v6, p1, Ld7/b$c;->j:Ljava/lang/Object;

    .line 86
    .line 87
    iput-boolean v3, p1, Ld7/b$c;->k:Z

    .line 88
    .line 89
    return-void

    .line 90
    :cond_6
    invoke-interface {v1, v7}, LP6/f;->c(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    add-int/lit8 v2, v2, 0x1

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_7
    iget v5, p0, Ld7/b$e;->j:I

    .line 97
    .line 98
    if-eq v2, v5, :cond_8

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_8
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    iput-object v5, p1, Ld7/b$c;->j:Ljava/lang/Object;

    .line 106
    .line 107
    neg-int v4, v4

    .line 108
    invoke-virtual {p1, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    if-nez v4, :cond_2

    .line 113
    .line 114
    return-void
.end method

.method public c()V
    .locals 0

    .line 1
    return-void
.end method
