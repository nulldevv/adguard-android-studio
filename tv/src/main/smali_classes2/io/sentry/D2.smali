.class public final Lio/sentry/D2;
.super Ljava/lang/Object;
.source "SentryTracer.java"

# interfaces
.implements Lio/sentry/b0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/sentry/D2$c;
    }
.end annotation


# instance fields
.field public final a:Lio/sentry/protocol/r;

.field public final b:Lio/sentry/K2;

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lio/sentry/K2;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lio/sentry/O;

.field public e:Ljava/lang/String;

.field public f:Lio/sentry/D2$c;

.field public volatile g:Ljava/util/TimerTask;

.field public volatile h:Ljava/util/TimerTask;

.field public volatile i:Ljava/util/Timer;

.field public final j:Ljava/lang/Object;

.field public final k:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final l:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final m:Lio/sentry/d;

.field public n:Lio/sentry/protocol/A;

.field public final o:Lio/sentry/e0;

.field public final p:Lio/sentry/protocol/c;

.field public final q:Lio/sentry/b3;

.field public final r:Lio/sentry/a3;


# direct methods
.method public constructor <init>(Lio/sentry/Y2;Lio/sentry/O;Lio/sentry/a3;Lio/sentry/b3;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lio/sentry/protocol/r;

    .line 5
    .line 6
    invoke-direct {v0}, Lio/sentry/protocol/r;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lio/sentry/D2;->a:Lio/sentry/protocol/r;

    .line 10
    .line 11
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lio/sentry/D2;->c:Ljava/util/List;

    .line 17
    .line 18
    sget-object v0, Lio/sentry/D2$c;->c:Lio/sentry/D2$c;

    .line 19
    .line 20
    iput-object v0, p0, Lio/sentry/D2;->f:Lio/sentry/D2$c;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput-object v0, p0, Lio/sentry/D2;->i:Ljava/util/Timer;

    .line 24
    .line 25
    new-instance v0, Ljava/lang/Object;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lio/sentry/D2;->j:Ljava/lang/Object;

    .line 31
    .line 32
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lio/sentry/D2;->k:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 39
    .line 40
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 41
    .line 42
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lio/sentry/D2;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 46
    .line 47
    new-instance v0, Lio/sentry/protocol/c;

    .line 48
    .line 49
    invoke-direct {v0}, Lio/sentry/protocol/c;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lio/sentry/D2;->p:Lio/sentry/protocol/c;

    .line 53
    .line 54
    const-string v0, "context is required"

    .line 55
    .line 56
    invoke-static {p1, v0}, Lio/sentry/util/p;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    const-string v0, "hub is required"

    .line 60
    .line 61
    invoke-static {p2, v0}, Lio/sentry/util/p;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    new-instance v0, Lio/sentry/K2;

    .line 65
    .line 66
    invoke-virtual {p3}, Lio/sentry/a3;->h()Lio/sentry/z1;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    move-object v1, v0

    .line 71
    move-object v2, p1

    .line 72
    move-object v3, p0

    .line 73
    move-object v4, p2

    .line 74
    move-object v6, p3

    .line 75
    invoke-direct/range {v1 .. v6}, Lio/sentry/K2;-><init>(Lio/sentry/Y2;Lio/sentry/D2;Lio/sentry/O;Lio/sentry/z1;Lio/sentry/O2;)V

    .line 76
    .line 77
    .line 78
    iput-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 79
    .line 80
    invoke-virtual {p1}, Lio/sentry/Y2;->t()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    iput-object v0, p0, Lio/sentry/D2;->e:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {p1}, Lio/sentry/Y2;->s()Lio/sentry/e0;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    iput-object v0, p0, Lio/sentry/D2;->o:Lio/sentry/e0;

    .line 91
    .line 92
    iput-object p2, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 93
    .line 94
    iput-object p4, p0, Lio/sentry/D2;->q:Lio/sentry/b3;

    .line 95
    .line 96
    invoke-virtual {p1}, Lio/sentry/Y2;->v()Lio/sentry/protocol/A;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iput-object v0, p0, Lio/sentry/D2;->n:Lio/sentry/protocol/A;

    .line 101
    .line 102
    iput-object p3, p0, Lio/sentry/D2;->r:Lio/sentry/a3;

    .line 103
    .line 104
    invoke-virtual {p1}, Lio/sentry/Y2;->r()Lio/sentry/d;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    if-eqz v0, :cond_0

    .line 109
    .line 110
    invoke-virtual {p1}, Lio/sentry/Y2;->r()Lio/sentry/d;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    iput-object p1, p0, Lio/sentry/D2;->m:Lio/sentry/d;

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_0
    new-instance p1, Lio/sentry/d;

    .line 118
    .line 119
    invoke-interface {p2}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    invoke-virtual {p2}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    invoke-direct {p1, p2}, Lio/sentry/d;-><init>(Lio/sentry/ILogger;)V

    .line 128
    .line 129
    .line 130
    iput-object p1, p0, Lio/sentry/D2;->m:Lio/sentry/d;

    .line 131
    .line 132
    :goto_0
    if-eqz p4, :cond_1

    .line 133
    .line 134
    invoke-interface {p4, p0}, Lio/sentry/b3;->d(Lio/sentry/b0;)V

    .line 135
    .line 136
    .line 137
    :cond_1
    invoke-virtual {p3}, Lio/sentry/a3;->g()Ljava/lang/Long;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    if-nez p1, :cond_2

    .line 142
    .line 143
    invoke-virtual {p3}, Lio/sentry/a3;->f()Ljava/lang/Long;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    if-eqz p1, :cond_3

    .line 148
    .line 149
    :cond_2
    new-instance p1, Ljava/util/Timer;

    .line 150
    .line 151
    const/4 p2, 0x1

    .line 152
    invoke-direct {p1, p2}, Ljava/util/Timer;-><init>(Z)V

    .line 153
    .line 154
    .line 155
    iput-object p1, p0, Lio/sentry/D2;->i:Ljava/util/Timer;

    .line 156
    .line 157
    invoke-virtual {p0}, Lio/sentry/D2;->c0()V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p0}, Lio/sentry/D2;->p()V

    .line 161
    .line 162
    .line 163
    :cond_3
    return-void
.end method

.method public static synthetic A(Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/concurrent/atomic/AtomicReference;Lio/sentry/V;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lio/sentry/D2;->Z(Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/concurrent/atomic/AtomicReference;Lio/sentry/V;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B(Lio/sentry/D2;Lio/sentry/K2;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/D2;->V(Lio/sentry/K2;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C(Lio/sentry/D2;Lio/sentry/M2;Ljava/util/concurrent/atomic/AtomicReference;Lio/sentry/K2;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lio/sentry/D2;->W(Lio/sentry/M2;Ljava/util/concurrent/atomic/AtomicReference;Lio/sentry/K2;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D(Lio/sentry/D2;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lio/sentry/D2;->b0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E(Lio/sentry/D2;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lio/sentry/D2;->a0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic Z(Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/concurrent/atomic/AtomicReference;Lio/sentry/V;)V
    .locals 1

    .line 1
    invoke-interface {p2}, Lio/sentry/V;->z()Lio/sentry/protocol/B;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p2}, Lio/sentry/V;->l()Lio/sentry/protocol/r;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p1, p0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static synthetic y(Lio/sentry/D2;Lio/sentry/V;Lio/sentry/b0;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/sentry/D2;->X(Lio/sentry/V;Lio/sentry/b0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z(Lio/sentry/D2;Lio/sentry/V;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/D2;->Y(Lio/sentry/V;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final F()V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->j:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lio/sentry/D2;->h:Ljava/util/TimerTask;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lio/sentry/D2;->h:Ljava/util/TimerTask;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/util/TimerTask;->cancel()Z

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lio/sentry/D2;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    iput-object v1, p0, Lio/sentry/D2;->h:Ljava/util/TimerTask;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    monitor-exit v0

    .line 26
    return-void

    .line 27
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw v1
.end method

.method public final G()V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->j:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lio/sentry/D2;->g:Ljava/util/TimerTask;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lio/sentry/D2;->g:Ljava/util/TimerTask;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/util/TimerTask;->cancel()Z

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lio/sentry/D2;->k:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    iput-object v1, p0, Lio/sentry/D2;->g:Ljava/util/TimerTask;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    monitor-exit v0

    .line 26
    return-void

    .line 27
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw v1
.end method

.method public final H(Lio/sentry/N2;Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;Lio/sentry/O2;)Lio/sentry/a0;
    .locals 9

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lio/sentry/H0;->y()Lio/sentry/H0;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    iget-object v0, p0, Lio/sentry/D2;->o:Lio/sentry/e0;

    .line 15
    .line 16
    invoke-virtual {v0, p5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p5

    .line 20
    if-nez p5, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lio/sentry/H0;->y()Lio/sentry/H0;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_1
    iget-object p5, p0, Lio/sentry/D2;->c:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {p5}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result p5

    .line 33
    iget-object v0, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 34
    .line 35
    invoke-interface {v0}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lio/sentry/q2;->getMaxSpans()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-ge p5, v0, :cond_4

    .line 44
    .line 45
    const-string p5, "parentSpanId is required"

    .line 46
    .line 47
    invoke-static {p1, p5}, Lio/sentry/util/p;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    const-string p5, "operation is required"

    .line 51
    .line 52
    invoke-static {p2, p5}, Lio/sentry/util/p;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lio/sentry/D2;->G()V

    .line 56
    .line 57
    .line 58
    new-instance p5, Lio/sentry/K2;

    .line 59
    .line 60
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 61
    .line 62
    invoke-virtual {v0}, Lio/sentry/K2;->K()Lio/sentry/protocol/r;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    iget-object v5, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 67
    .line 68
    new-instance v8, Lio/sentry/A2;

    .line 69
    .line 70
    invoke-direct {v8, p0}, Lio/sentry/A2;-><init>(Lio/sentry/D2;)V

    .line 71
    .line 72
    .line 73
    move-object v0, p5

    .line 74
    move-object v2, p1

    .line 75
    move-object v3, p0

    .line 76
    move-object v4, p2

    .line 77
    move-object v6, p4

    .line 78
    move-object v7, p6

    .line 79
    invoke-direct/range {v0 .. v8}, Lio/sentry/K2;-><init>(Lio/sentry/protocol/r;Lio/sentry/N2;Lio/sentry/D2;Ljava/lang/String;Lio/sentry/O;Lio/sentry/z1;Lio/sentry/O2;Lio/sentry/M2;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p5, p3}, Lio/sentry/K2;->m(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Ljava/lang/Thread;->getId()J

    .line 90
    .line 91
    .line 92
    move-result-wide p1

    .line 93
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    const-string p2, "thread.id"

    .line 98
    .line 99
    invoke-virtual {p5, p2, p1}, Lio/sentry/K2;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    iget-object p1, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 103
    .line 104
    invoke-interface {p1}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p1}, Lio/sentry/q2;->getMainThreadChecker()Lio/sentry/util/thread/a;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-interface {p1}, Lio/sentry/util/thread/a;->a()Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    if-eqz p1, :cond_2

    .line 117
    .line 118
    const-string p1, "main"

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_2
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    :goto_0
    const-string p2, "thread.name"

    .line 130
    .line 131
    invoke-virtual {p5, p2, p1}, Lio/sentry/K2;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    iget-object p1, p0, Lio/sentry/D2;->c:Ljava/util/List;

    .line 135
    .line 136
    invoke-interface {p1, p5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    iget-object p1, p0, Lio/sentry/D2;->q:Lio/sentry/b3;

    .line 140
    .line 141
    if-eqz p1, :cond_3

    .line 142
    .line 143
    invoke-interface {p1, p5}, Lio/sentry/b3;->b(Lio/sentry/a0;)V

    .line 144
    .line 145
    .line 146
    :cond_3
    return-object p5

    .line 147
    :cond_4
    iget-object p1, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 148
    .line 149
    invoke-interface {p1}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-virtual {p1}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    sget-object p4, Lio/sentry/h2;->WARNING:Lio/sentry/h2;

    .line 158
    .line 159
    const-string p5, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan."

    .line 160
    .line 161
    filled-new-array {p2, p3}, [Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object p2

    .line 165
    invoke-interface {p1, p4, p5, p2}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    invoke-static {}, Lio/sentry/H0;->y()Lio/sentry/H0;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    return-object p1
.end method

.method public final I(Lio/sentry/N2;Ljava/lang/String;Ljava/lang/String;Lio/sentry/O2;)Lio/sentry/a0;
    .locals 7

    .line 1
    const/4 v4, 0x0

    .line 2
    sget-object v5, Lio/sentry/e0;->SENTRY:Lio/sentry/e0;

    .line 3
    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object v3, p3

    .line 8
    move-object v6, p4

    .line 9
    invoke-virtual/range {v0 .. v6}, Lio/sentry/D2;->H(Lio/sentry/N2;Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;Lio/sentry/O2;)Lio/sentry/a0;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final J(Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;Lio/sentry/O2;)Lio/sentry/a0;
    .locals 8

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lio/sentry/H0;->y()Lio/sentry/H0;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    iget-object v0, p0, Lio/sentry/D2;->o:Lio/sentry/e0;

    .line 15
    .line 16
    invoke-virtual {v0, p4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lio/sentry/H0;->y()Lio/sentry/H0;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_1
    iget-object v0, p0, Lio/sentry/D2;->c:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object v1, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 34
    .line 35
    invoke-interface {v1}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1}, Lio/sentry/q2;->getMaxSpans()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-ge v0, v1, :cond_2

    .line 44
    .line 45
    iget-object v2, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 46
    .line 47
    move-object v3, p1

    .line 48
    move-object v4, p2

    .line 49
    move-object v5, p3

    .line 50
    move-object v6, p4

    .line 51
    move-object v7, p5

    .line 52
    invoke-virtual/range {v2 .. v7}, Lio/sentry/K2;->P(Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;Lio/sentry/O2;)Lio/sentry/a0;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    return-object p1

    .line 57
    :cond_2
    iget-object p3, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 58
    .line 59
    invoke-interface {p3}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    invoke-virtual {p3}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    sget-object p4, Lio/sentry/h2;->WARNING:Lio/sentry/h2;

    .line 68
    .line 69
    const-string p5, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan."

    .line 70
    .line 71
    filled-new-array {p1, p2}, [Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-interface {p3, p4, p5, p1}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    invoke-static {}, Lio/sentry/H0;->y()Lio/sentry/H0;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    return-object p1
.end method

.method public K(Lio/sentry/P2;Lio/sentry/z1;ZLio/sentry/C;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->s()Lio/sentry/z1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object p2, v0

    .line 11
    :goto_0
    if-nez p2, :cond_1

    .line 12
    .line 13
    iget-object p2, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 14
    .line 15
    invoke-interface {p2}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p2}, Lio/sentry/q2;->getDateProvider()Lio/sentry/A1;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-interface {p2}, Lio/sentry/A1;->now()Lio/sentry/z1;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    :cond_1
    iget-object v0, p0, Lio/sentry/D2;->c:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_4

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Lio/sentry/K2;

    .line 44
    .line 45
    invoke-virtual {v1}, Lio/sentry/K2;->E()Lio/sentry/O2;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v2}, Lio/sentry/O2;->a()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_2

    .line 54
    .line 55
    if-eqz p1, :cond_3

    .line 56
    .line 57
    move-object v2, p1

    .line 58
    goto :goto_2

    .line 59
    :cond_3
    invoke-virtual {p0}, Lio/sentry/D2;->q()Lio/sentry/L2;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    iget-object v2, v2, Lio/sentry/L2;->n:Lio/sentry/P2;

    .line 64
    .line 65
    :goto_2
    invoke-virtual {v1, v2, p2}, Lio/sentry/K2;->u(Lio/sentry/P2;Lio/sentry/z1;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_4
    invoke-static {p1}, Lio/sentry/D2$c;->c(Lio/sentry/P2;)Lio/sentry/D2$c;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iput-object p1, p0, Lio/sentry/D2;->f:Lio/sentry/D2$c;

    .line 74
    .line 75
    iget-object p1, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 76
    .line 77
    invoke-virtual {p1}, Lio/sentry/K2;->d()Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-nez p1, :cond_b

    .line 82
    .line 83
    iget-object p1, p0, Lio/sentry/D2;->r:Lio/sentry/a3;

    .line 84
    .line 85
    invoke-virtual {p1}, Lio/sentry/a3;->l()Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-eqz p1, :cond_5

    .line 90
    .line 91
    invoke-virtual {p0}, Lio/sentry/D2;->S()Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-eqz p1, :cond_b

    .line 96
    .line 97
    :cond_5
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 98
    .line 99
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 100
    .line 101
    .line 102
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 103
    .line 104
    invoke-virtual {v0}, Lio/sentry/K2;->H()Lio/sentry/M2;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    iget-object v1, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 109
    .line 110
    new-instance v2, Lio/sentry/y2;

    .line 111
    .line 112
    invoke-direct {v2, p0, v0, p1}, Lio/sentry/y2;-><init>(Lio/sentry/D2;Lio/sentry/M2;Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1, v2}, Lio/sentry/K2;->O(Lio/sentry/M2;)V

    .line 116
    .line 117
    .line 118
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 119
    .line 120
    iget-object v1, p0, Lio/sentry/D2;->f:Lio/sentry/D2$c;

    .line 121
    .line 122
    invoke-static {v1}, Lio/sentry/D2$c;->a(Lio/sentry/D2$c;)Lio/sentry/P2;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-virtual {v0, v1, p2}, Lio/sentry/K2;->u(Lio/sentry/P2;Lio/sentry/z1;)V

    .line 127
    .line 128
    .line 129
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 130
    .line 131
    invoke-virtual {p0}, Lio/sentry/D2;->U()Ljava/lang/Boolean;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {p2, v0}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    const/4 v1, 0x0

    .line 140
    if-eqz v0, :cond_6

    .line 141
    .line 142
    invoke-virtual {p0}, Lio/sentry/D2;->T()Ljava/lang/Boolean;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-virtual {p2, v0}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result p2

    .line 150
    if-eqz p2, :cond_6

    .line 151
    .line 152
    iget-object p2, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 153
    .line 154
    invoke-interface {p2}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 155
    .line 156
    .line 157
    move-result-object p2

    .line 158
    invoke-virtual {p2}, Lio/sentry/q2;->getTransactionProfiler()Lio/sentry/c0;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    check-cast v0, Ljava/util/List;

    .line 167
    .line 168
    iget-object v2, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 169
    .line 170
    invoke-interface {v2}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    invoke-interface {p2, p0, v0, v2}, Lio/sentry/c0;->a(Lio/sentry/b0;Ljava/util/List;Lio/sentry/q2;)Lio/sentry/V0;

    .line 175
    .line 176
    .line 177
    move-result-object p2

    .line 178
    goto :goto_3

    .line 179
    :cond_6
    move-object p2, v1

    .line 180
    :goto_3
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    if-eqz v0, :cond_7

    .line 185
    .line 186
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    check-cast p1, Ljava/util/List;

    .line 191
    .line 192
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 193
    .line 194
    .line 195
    :cond_7
    iget-object p1, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 196
    .line 197
    new-instance v0, Lio/sentry/z2;

    .line 198
    .line 199
    invoke-direct {v0, p0}, Lio/sentry/z2;-><init>(Lio/sentry/D2;)V

    .line 200
    .line 201
    .line 202
    invoke-interface {p1, v0}, Lio/sentry/O;->s(Lio/sentry/f1;)V

    .line 203
    .line 204
    .line 205
    new-instance p1, Lio/sentry/protocol/y;

    .line 206
    .line 207
    invoke-direct {p1, p0}, Lio/sentry/protocol/y;-><init>(Lio/sentry/D2;)V

    .line 208
    .line 209
    .line 210
    iget-object v0, p0, Lio/sentry/D2;->i:Ljava/util/Timer;

    .line 211
    .line 212
    if-eqz v0, :cond_9

    .line 213
    .line 214
    iget-object v0, p0, Lio/sentry/D2;->j:Ljava/lang/Object;

    .line 215
    .line 216
    monitor-enter v0

    .line 217
    :try_start_0
    iget-object v2, p0, Lio/sentry/D2;->i:Ljava/util/Timer;

    .line 218
    .line 219
    if-eqz v2, :cond_8

    .line 220
    .line 221
    invoke-virtual {p0}, Lio/sentry/D2;->G()V

    .line 222
    .line 223
    .line 224
    invoke-virtual {p0}, Lio/sentry/D2;->F()V

    .line 225
    .line 226
    .line 227
    iget-object v2, p0, Lio/sentry/D2;->i:Ljava/util/Timer;

    .line 228
    .line 229
    invoke-virtual {v2}, Ljava/util/Timer;->cancel()V

    .line 230
    .line 231
    .line 232
    iput-object v1, p0, Lio/sentry/D2;->i:Ljava/util/Timer;

    .line 233
    .line 234
    goto :goto_4

    .line 235
    :catchall_0
    move-exception p1

    .line 236
    goto :goto_5

    .line 237
    :cond_8
    :goto_4
    monitor-exit v0

    .line 238
    goto :goto_6

    .line 239
    :goto_5
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 240
    throw p1

    .line 241
    :cond_9
    :goto_6
    if-eqz p3, :cond_a

    .line 242
    .line 243
    iget-object p3, p0, Lio/sentry/D2;->c:Ljava/util/List;

    .line 244
    .line 245
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 246
    .line 247
    .line 248
    move-result p3

    .line 249
    if-eqz p3, :cond_a

    .line 250
    .line 251
    iget-object p3, p0, Lio/sentry/D2;->r:Lio/sentry/a3;

    .line 252
    .line 253
    invoke-virtual {p3}, Lio/sentry/a3;->g()Ljava/lang/Long;

    .line 254
    .line 255
    .line 256
    move-result-object p3

    .line 257
    if-eqz p3, :cond_a

    .line 258
    .line 259
    iget-object p1, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 260
    .line 261
    invoke-interface {p1}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    invoke-virtual {p1}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    sget-object p2, Lio/sentry/h2;->DEBUG:Lio/sentry/h2;

    .line 270
    .line 271
    const-string p3, "Dropping idle transaction %s because it has no child spans"

    .line 272
    .line 273
    iget-object p4, p0, Lio/sentry/D2;->e:Ljava/lang/String;

    .line 274
    .line 275
    filled-new-array {p4}, [Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object p4

    .line 279
    invoke-interface {p1, p2, p3, p4}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    return-void

    .line 283
    :cond_a
    invoke-virtual {p1}, Lio/sentry/protocol/y;->o0()Ljava/util/Map;

    .line 284
    .line 285
    .line 286
    move-result-object p3

    .line 287
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 288
    .line 289
    invoke-virtual {v0}, Lio/sentry/K2;->C()Ljava/util/Map;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    invoke-interface {p3, v0}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 294
    .line 295
    .line 296
    iget-object p3, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 297
    .line 298
    invoke-virtual {p0}, Lio/sentry/D2;->b()Lio/sentry/V2;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-interface {p3, p1, v0, p4, p2}, Lio/sentry/O;->y(Lio/sentry/protocol/y;Lio/sentry/V2;Lio/sentry/C;Lio/sentry/V0;)Lio/sentry/protocol/r;

    .line 303
    .line 304
    .line 305
    :cond_b
    return-void
.end method

.method public L()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lio/sentry/K2;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->c:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public M()Lio/sentry/protocol/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->p:Lio/sentry/protocol/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public N()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->z()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public O()Lio/sentry/metrics/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->B()Lio/sentry/metrics/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public P()Lio/sentry/K2;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    return-object v0
.end method

.method public Q()Lio/sentry/X2;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->G()Lio/sentry/X2;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public R()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lio/sentry/K2;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->c:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final S()Z
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/D2;->c:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lio/sentry/K2;

    .line 29
    .line 30
    invoke-virtual {v1}, Lio/sentry/K2;->d()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_0

    .line 35
    .line 36
    invoke-virtual {v1}, Lio/sentry/K2;->s()Lio/sentry/z1;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-nez v1, :cond_0

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    return v0

    .line 44
    :cond_1
    const/4 v0, 0x1

    .line 45
    return v0
.end method

.method public T()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->L()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public U()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->M()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final synthetic V(Lio/sentry/K2;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->q:Lio/sentry/b3;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lio/sentry/b3;->a(Lio/sentry/a0;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p1, p0, Lio/sentry/D2;->f:Lio/sentry/D2$c;

    .line 9
    .line 10
    iget-object v0, p0, Lio/sentry/D2;->r:Lio/sentry/a3;

    .line 11
    .line 12
    invoke-virtual {v0}, Lio/sentry/a3;->g()Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    iget-object p1, p0, Lio/sentry/D2;->r:Lio/sentry/a3;

    .line 19
    .line 20
    invoke-virtual {p1}, Lio/sentry/a3;->l()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Lio/sentry/D2;->S()Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_3

    .line 31
    .line 32
    :cond_1
    invoke-virtual {p0}, Lio/sentry/D2;->p()V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-static {p1}, Lio/sentry/D2$c;->b(Lio/sentry/D2$c;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    invoke-static {p1}, Lio/sentry/D2$c;->a(Lio/sentry/D2$c;)Lio/sentry/P2;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p0, p1}, Lio/sentry/D2;->h(Lio/sentry/P2;)V

    .line 47
    .line 48
    .line 49
    :cond_3
    :goto_0
    return-void
.end method

.method public final synthetic W(Lio/sentry/M2;Ljava/util/concurrent/atomic/AtomicReference;Lio/sentry/K2;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1, p3}, Lio/sentry/M2;->a(Lio/sentry/K2;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    iget-object p1, p0, Lio/sentry/D2;->r:Lio/sentry/a3;

    .line 7
    .line 8
    invoke-virtual {p1}, Lio/sentry/a3;->i()Lio/sentry/Z2;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-interface {p1, p0}, Lio/sentry/Z2;->a(Lio/sentry/b0;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    iget-object p1, p0, Lio/sentry/D2;->q:Lio/sentry/b3;

    .line 18
    .line 19
    if-eqz p1, :cond_2

    .line 20
    .line 21
    invoke-interface {p1, p0}, Lio/sentry/b3;->c(Lio/sentry/b0;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p2, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :cond_2
    return-void
.end method

.method public final synthetic X(Lio/sentry/V;Lio/sentry/b0;)V
    .locals 0

    .line 1
    if-ne p2, p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Lio/sentry/V;->e()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method public final synthetic Y(Lio/sentry/V;)V
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/C2;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lio/sentry/C2;-><init>(Lio/sentry/D2;Lio/sentry/V;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lio/sentry/V;->w(Lio/sentry/e1$c;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public a(Lio/sentry/P2;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 10
    .line 11
    invoke-interface {v0}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Lio/sentry/h2;->DEBUG:Lio/sentry/h2;

    .line 20
    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    const-string p1, "null"

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    :goto_0
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const-string v2, "The transaction is already finished. Status %s cannot be set"

    .line 35
    .line 36
    invoke-interface {v0, v1, v2, p1}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Lio/sentry/K2;->a(Lio/sentry/P2;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final a0()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lio/sentry/D2;->r()Lio/sentry/P2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v0, Lio/sentry/P2;->DEADLINE_EXCEEDED:Lio/sentry/P2;

    .line 9
    .line 10
    :goto_0
    iget-object v1, p0, Lio/sentry/D2;->r:Lio/sentry/a3;

    .line 11
    .line 12
    invoke-virtual {v1}, Lio/sentry/a3;->g()Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move v1, v2

    .line 22
    :goto_1
    const/4 v3, 0x0

    .line 23
    invoke-virtual {p0, v0, v1, v3}, Lio/sentry/D2;->e(Lio/sentry/P2;ZLio/sentry/C;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lio/sentry/D2;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public b()Lio/sentry/V2;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 2
    .line 3
    invoke-interface {v0}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lio/sentry/q2;->isTraceSampling()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lio/sentry/D2;->j0()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lio/sentry/D2;->m:Lio/sentry/d;

    .line 17
    .line 18
    invoke-virtual {v0}, Lio/sentry/d;->H()Lio/sentry/V2;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    return-object v0
.end method

.method public final b0()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lio/sentry/D2;->r()Lio/sentry/P2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v0, Lio/sentry/P2;->OK:Lio/sentry/P2;

    .line 9
    .line 10
    :goto_0
    invoke-virtual {p0, v0}, Lio/sentry/D2;->h(Lio/sentry/P2;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lio/sentry/D2;->k:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public c(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 10
    .line 11
    invoke-interface {p2}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-virtual {p2}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    sget-object v0, Lio/sentry/h2;->DEBUG:Lio/sentry/h2;

    .line 20
    .line 21
    const-string v1, "The transaction is already finished. Data %s cannot be set"

    .line 22
    .line 23
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-interface {p2, v0, v1, p1}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 32
    .line 33
    invoke-virtual {v0, p1, p2}, Lio/sentry/K2;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final c0()V
    .locals 6

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->r:Lio/sentry/a3;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/a3;->f()Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v1, p0, Lio/sentry/D2;->j:Ljava/lang/Object;

    .line 10
    .line 11
    monitor-enter v1

    .line 12
    :try_start_0
    iget-object v2, p0, Lio/sentry/D2;->i:Ljava/util/Timer;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lio/sentry/D2;->F()V

    .line 17
    .line 18
    .line 19
    iget-object v2, p0, Lio/sentry/D2;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 23
    .line 24
    .line 25
    new-instance v2, Lio/sentry/D2$b;

    .line 26
    .line 27
    invoke-direct {v2, p0}, Lio/sentry/D2$b;-><init>(Lio/sentry/D2;)V

    .line 28
    .line 29
    .line 30
    iput-object v2, p0, Lio/sentry/D2;->h:Ljava/util/TimerTask;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 31
    .line 32
    :try_start_1
    iget-object v2, p0, Lio/sentry/D2;->i:Ljava/util/Timer;

    .line 33
    .line 34
    iget-object v3, p0, Lio/sentry/D2;->h:Ljava/util/TimerTask;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 37
    .line 38
    .line 39
    move-result-wide v4

    .line 40
    invoke-virtual {v2, v3, v4, v5}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    :try_start_2
    iget-object v2, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 46
    .line 47
    invoke-interface {v2}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v2}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    sget-object v3, Lio/sentry/h2;->WARNING:Lio/sentry/h2;

    .line 56
    .line 57
    const-string v4, "Failed to schedule finish timer"

    .line 58
    .line 59
    invoke-interface {v2, v3, v4, v0}, Lio/sentry/ILogger;->b(Lio/sentry/h2;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Lio/sentry/D2;->a0()V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catchall_1
    move-exception v0

    .line 67
    goto :goto_1

    .line 68
    :cond_0
    :goto_0
    monitor-exit v1

    .line 69
    goto :goto_2

    .line 70
    :goto_1
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 71
    throw v0

    .line 72
    :cond_1
    :goto_2
    return-void
.end method

.method public d()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public d0(Ljava/lang/String;Ljava/lang/Number;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->C()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2}, Lio/sentry/D2;->t(Ljava/lang/String;Ljava/lang/Number;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public e(Lio/sentry/P2;ZLio/sentry/C;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lio/sentry/D2;->d()Z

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
    iget-object v0, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 9
    .line 10
    invoke-interface {v0}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lio/sentry/q2;->getDateProvider()Lio/sentry/A1;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Lio/sentry/A1;->now()Lio/sentry/z1;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lio/sentry/D2;->c:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    invoke-interface {v1, v2}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    :goto_0
    invoke-interface {v1}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    invoke-interface {v1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Lio/sentry/K2;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    invoke-virtual {v2, v3}, Lio/sentry/K2;->O(Lio/sentry/M2;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2, p1, v0}, Lio/sentry/K2;->u(Lio/sentry/P2;Lio/sentry/z1;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-virtual {p0, p1, v0, p2, p3}, Lio/sentry/D2;->K(Lio/sentry/P2;Lio/sentry/z1;ZLio/sentry/C;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public e0(Ljava/lang/String;Ljava/lang/Number;Lio/sentry/u0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->C()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2, p3}, Lio/sentry/D2;->k(Ljava/lang/String;Ljava/lang/Number;Lio/sentry/u0;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public f(Lio/sentry/z1;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lio/sentry/K2;->f(Lio/sentry/z1;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public f0(Lio/sentry/N2;Ljava/lang/String;Ljava/lang/String;)Lio/sentry/a0;
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/O2;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/O2;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2, p3, v0}, Lio/sentry/D2;->h0(Lio/sentry/N2;Ljava/lang/String;Ljava/lang/String;Lio/sentry/O2;)Lio/sentry/a0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public g(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 10
    .line 11
    invoke-interface {p1}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    sget-object v0, Lio/sentry/h2;->DEBUG:Lio/sentry/h2;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    new-array v1, v1, [Ljava/lang/Object;

    .line 23
    .line 24
    const-string v2, "The transaction is already finished. Throwable cannot be set"

    .line 25
    .line 26
    invoke-interface {p1, v0, v2, v1}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Lio/sentry/K2;->g(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public g0(Lio/sentry/N2;Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;Lio/sentry/O2;)Lio/sentry/a0;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, Lio/sentry/D2;->H(Lio/sentry/N2;Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;Lio/sentry/O2;)Lio/sentry/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getDescription()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->getDescription()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(Lio/sentry/P2;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lio/sentry/D2;->u(Lio/sentry/P2;Lio/sentry/z1;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public h0(Lio/sentry/N2;Ljava/lang/String;Ljava/lang/String;Lio/sentry/O2;)Lio/sentry/a0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lio/sentry/D2;->I(Lio/sentry/N2;Ljava/lang/String;Ljava/lang/String;Lio/sentry/O2;)Lio/sentry/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public i(Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;)Lio/sentry/a0;
    .locals 6

    .line 1
    new-instance v5, Lio/sentry/O2;

    .line 2
    .line 3
    invoke-direct {v5}, Lio/sentry/O2;-><init>()V

    .line 4
    .line 5
    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v2, p2

    .line 9
    move-object v3, p3

    .line 10
    move-object v4, p4

    .line 11
    invoke-virtual/range {v0 .. v5}, Lio/sentry/D2;->i0(Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;Lio/sentry/O2;)Lio/sentry/a0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public i0(Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;Lio/sentry/O2;)Lio/sentry/a0;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, Lio/sentry/D2;->J(Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;Lio/sentry/O2;)Lio/sentry/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public j()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/sentry/D2;->r()Lio/sentry/P2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lio/sentry/D2;->h(Lio/sentry/P2;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final j0()V
    .locals 10

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lio/sentry/D2;->m:Lio/sentry/d;

    .line 3
    .line 4
    invoke-virtual {v0}, Lio/sentry/d;->r()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 18
    .line 19
    .line 20
    iget-object v2, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 21
    .line 22
    new-instance v3, Lio/sentry/B2;

    .line 23
    .line 24
    invoke-direct {v3, v0, v1}, Lio/sentry/B2;-><init>(Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v2, v3}, Lio/sentry/O;->s(Lio/sentry/f1;)V

    .line 28
    .line 29
    .line 30
    iget-object v4, p0, Lio/sentry/D2;->m:Lio/sentry/d;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    move-object v6, v0

    .line 37
    check-cast v6, Lio/sentry/protocol/B;

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    move-object v7, v0

    .line 44
    check-cast v7, Lio/sentry/protocol/r;

    .line 45
    .line 46
    iget-object v0, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 47
    .line 48
    invoke-interface {v0}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 49
    .line 50
    .line 51
    move-result-object v8

    .line 52
    invoke-virtual {p0}, Lio/sentry/D2;->Q()Lio/sentry/X2;

    .line 53
    .line 54
    .line 55
    move-result-object v9

    .line 56
    move-object v5, p0

    .line 57
    invoke-virtual/range {v4 .. v9}, Lio/sentry/d;->G(Lio/sentry/b0;Lio/sentry/protocol/B;Lio/sentry/protocol/r;Lio/sentry/q2;Lio/sentry/X2;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lio/sentry/D2;->m:Lio/sentry/d;

    .line 61
    .line 62
    invoke-virtual {v0}, Lio/sentry/d;->a()V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    goto :goto_1

    .line 68
    :cond_0
    :goto_0
    monitor-exit p0

    .line 69
    return-void

    .line 70
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 71
    throw v0
.end method

.method public k(Ljava/lang/String;Ljava/lang/Number;Lio/sentry/u0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lio/sentry/K2;->k(Ljava/lang/String;Ljava/lang/Number;Lio/sentry/u0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public l()Lio/sentry/K2;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/D2;->c:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    add-int/lit8 v1, v1, -0x1

    .line 19
    .line 20
    :goto_0
    if-ltz v1, :cond_1

    .line 21
    .line 22
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lio/sentry/K2;

    .line 27
    .line 28
    invoke-virtual {v2}, Lio/sentry/K2;->d()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-nez v2, :cond_0

    .line 33
    .line 34
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lio/sentry/K2;

    .line 39
    .line 40
    return-object v0

    .line 41
    :cond_0
    add-int/lit8 v1, v1, -0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 v0, 0x0

    .line 45
    return-object v0
.end method

.method public m(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 10
    .line 11
    invoke-interface {v0}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Lio/sentry/h2;->DEBUG:Lio/sentry/h2;

    .line 20
    .line 21
    const-string v2, "The transaction is already finished. Description %s cannot be set"

    .line 22
    .line 23
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-interface {v0, v1, v2, p1}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Lio/sentry/K2;->m(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public n()Lio/sentry/protocol/r;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->a:Lio/sentry/protocol/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public o(Ljava/lang/String;)Lio/sentry/a0;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lio/sentry/D2;->v(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/a0;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public p()V
    .locals 6

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->j:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lio/sentry/D2;->i:Ljava/util/Timer;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lio/sentry/D2;->r:Lio/sentry/a3;

    .line 9
    .line 10
    invoke-virtual {v1}, Lio/sentry/a3;->g()Ljava/lang/Long;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lio/sentry/D2;->G()V

    .line 17
    .line 18
    .line 19
    iget-object v2, p0, Lio/sentry/D2;->k:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 23
    .line 24
    .line 25
    new-instance v2, Lio/sentry/D2$a;

    .line 26
    .line 27
    invoke-direct {v2, p0}, Lio/sentry/D2$a;-><init>(Lio/sentry/D2;)V

    .line 28
    .line 29
    .line 30
    iput-object v2, p0, Lio/sentry/D2;->g:Ljava/util/TimerTask;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 31
    .line 32
    :try_start_1
    iget-object v2, p0, Lio/sentry/D2;->i:Ljava/util/Timer;

    .line 33
    .line 34
    iget-object v3, p0, Lio/sentry/D2;->g:Ljava/util/TimerTask;

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 37
    .line 38
    .line 39
    move-result-wide v4

    .line 40
    invoke-virtual {v2, v3, v4, v5}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception v1

    .line 45
    :try_start_2
    iget-object v2, p0, Lio/sentry/D2;->d:Lio/sentry/O;

    .line 46
    .line 47
    invoke-interface {v2}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v2}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    sget-object v3, Lio/sentry/h2;->WARNING:Lio/sentry/h2;

    .line 56
    .line 57
    const-string v4, "Failed to schedule finish timer"

    .line 58
    .line 59
    invoke-interface {v2, v3, v4, v1}, Lio/sentry/ILogger;->b(Lio/sentry/h2;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Lio/sentry/D2;->b0()V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catchall_1
    move-exception v1

    .line 67
    goto :goto_1

    .line 68
    :cond_0
    :goto_0
    monitor-exit v0

    .line 69
    return-void

    .line 70
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 71
    throw v1
.end method

.method public q()Lio/sentry/L2;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->q()Lio/sentry/L2;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public r()Lio/sentry/P2;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->r()Lio/sentry/P2;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public s()Lio/sentry/z1;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->s()Lio/sentry/z1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public t(Ljava/lang/String;Ljava/lang/Number;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lio/sentry/K2;->t(Ljava/lang/String;Ljava/lang/Number;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public u(Lio/sentry/P2;Lio/sentry/z1;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, p1, p2, v0, v1}, Lio/sentry/D2;->K(Lio/sentry/P2;Lio/sentry/z1;ZLio/sentry/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public v(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/a0;
    .locals 6

    .line 1
    sget-object v4, Lio/sentry/e0;->SENTRY:Lio/sentry/e0;

    .line 2
    .line 3
    new-instance v5, Lio/sentry/O2;

    .line 4
    .line 5
    invoke-direct {v5}, Lio/sentry/O2;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v1, p1

    .line 11
    move-object v2, p2

    .line 12
    invoke-virtual/range {v0 .. v5}, Lio/sentry/D2;->i0(Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;Lio/sentry/O2;)Lio/sentry/a0;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public w()Lio/sentry/protocol/A;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->n:Lio/sentry/protocol/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public x()Lio/sentry/z1;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2;->b:Lio/sentry/K2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/K2;->x()Lio/sentry/z1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
