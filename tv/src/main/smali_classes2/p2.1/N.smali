.class public final Lp2/N;
.super Ljava/lang/Object;
.source "ThrottleDebouncer.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lp2/N$a;,
        Lp2/N$b;,
        Lp2/N$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0018\u00002\u00020\u0001:\u0003$/1B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001b\u0010\u000c\u001a\u00020\n2\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J%\u0010!\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\tH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008#\u0010 J\u001f\u0010$\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008$\u0010\u0017J\u0011\u0010%\u001a\u0004\u0018\u00010\u0018H\u0002\u00a2\u0006\u0004\u0008%\u0010&J\u0011\u0010(\u001a\u0004\u0018\u00010\'H\u0002\u00a2\u0006\u0004\u0008(\u0010)J\u000f\u0010*\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008*\u0010+J\u0011\u0010,\u001a\u0004\u0018\u00010\u0012H\u0002\u00a2\u0006\u0004\u0008,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00081\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00086\u00107R\u0018\u0010:\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00089\u00107R\u0018\u0010=\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010<\u00a8\u0006>"
    }
    d2 = {
        "Lp2/N;",
        "",
        "Lp2/O;",
        "executor",
        "",
        "throttleMillis",
        "debounceMillis",
        "<init>",
        "(Lp2/O;JJ)V",
        "Lkotlin/Function0;",
        "Lm6/E;",
        "block",
        "s",
        "(LB6/a;)V",
        "Lp2/N$a;",
        "change",
        "i",
        "(Lp2/N$a;)V",
        "Lp2/N$c;",
        "launch",
        "",
        "failure",
        "o",
        "(Lp2/N$c;Ljava/lang/Throwable;)V",
        "Lp2/N$b;",
        "deadline",
        "",
        "debounce",
        "j",
        "(Lp2/N$b;Z)V",
        "m",
        "r",
        "(Lp2/N$c;)V",
        "q",
        "(Lp2/N$c;LB6/a;)V",
        "h",
        "a",
        "n",
        "()Lp2/N$b;",
        "Lp2/G;",
        "l",
        "()Lp2/G;",
        "p",
        "()V",
        "k",
        "()Lp2/N$c;",
        "Lp2/O;",
        "b",
        "J",
        "c",
        "Lp2/v;",
        "d",
        "Lp2/v;",
        "lock",
        "e",
        "Lp2/N$b;",
        "window",
        "f",
        "pending",
        "g",
        "Lp2/N$c;",
        "flight",
        "concurrency_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lp2/O;

.field public final b:J

.field public final c:J

.field public final d:Lp2/v;

.field public e:Lp2/N$b;

.field public f:Lp2/N$b;

.field public g:Lp2/N$c;


# direct methods
.method public constructor <init>(Lp2/O;JJ)V
    .locals 3

    .line 1
    const-string v0, "executor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lp2/N;->a:Lp2/O;

    .line 10
    .line 11
    iput-wide p2, p0, Lp2/N;->b:J

    .line 12
    .line 13
    iput-wide p4, p0, Lp2/N;->c:J

    .line 14
    .line 15
    new-instance p1, Lp2/v;

    .line 16
    .line 17
    invoke-direct {p1}, Lp2/v;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lp2/N;->d:Lp2/v;

    .line 21
    .line 22
    const-wide/16 v0, 0x0

    .line 23
    .line 24
    cmp-long p1, p2, v0

    .line 25
    .line 26
    const-string v2, " ms"

    .line 27
    .line 28
    if-ltz p1, :cond_1

    .line 29
    .line 30
    cmp-long p1, p4, v0

    .line 31
    .line 32
    if-ltz p1, :cond_0

    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string p2, "The debounce cannot be negative: "

    .line 41
    .line 42
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, p4, p5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p2

    .line 65
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string p4, "The throttle cannot be negative: "

    .line 71
    .line 72
    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw p2
.end method

.method public static final synthetic b(Lp2/N;)Lp2/N$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lp2/N;->g:Lp2/N$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(Lp2/N;)Lp2/v;
    .locals 0

    .line 1
    iget-object p0, p0, Lp2/N;->d:Lp2/v;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(Lp2/N;)Lp2/N$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lp2/N;->f:Lp2/N$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(Lp2/N;Lp2/N$b;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lp2/N;->m(Lp2/N$b;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic f(Lp2/N;Lp2/N$c;LB6/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lp2/N;->q(Lp2/N$c;LB6/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic g(Lp2/N;Lp2/N$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp2/N;->f:Lp2/N$b;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final a(Lp2/N$c;Ljava/lang/Throwable;)V
    .locals 7

    .line 1
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lp2/v;->b()V

    .line 6
    .line 7
    .line 8
    :try_start_0
    iget-object v0, p0, Lp2/N;->g:Lp2/N$c;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-ne v0, p1, :cond_4

    .line 12
    .line 13
    invoke-virtual {p1}, Lp2/N$c;->c()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    iput-object v1, p0, Lp2/N;->g:Lp2/N$c;

    .line 21
    .line 22
    invoke-virtual {p1, v1}, Lp2/N$c;->e(LB6/a;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Lp2/N$c;->b()Lp2/N$b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lp2/N;->f:Lp2/N$b;

    .line 32
    .line 33
    invoke-virtual {p1}, Lp2/N$c;->b()Lp2/N$b;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    if-ne v0, v2, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, Lp2/N;->l()Lp2/G;

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    goto :goto_4

    .line 45
    :cond_1
    :goto_0
    iget-object v0, p0, Lp2/N;->e:Lp2/N$b;

    .line 46
    .line 47
    invoke-virtual {p1}, Lp2/N$c;->d()Lp2/N$b;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-ne v0, p1, :cond_3

    .line 52
    .line 53
    iget-object p1, p0, Lp2/N;->e:Lp2/N$b;

    .line 54
    .line 55
    if-eqz p1, :cond_2

    .line 56
    .line 57
    invoke-virtual {p1}, Lp2/N$b;->c()Lp2/G;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    move-object p1, v1

    .line 63
    :goto_1
    iput-object v1, p0, Lp2/N;->e:Lp2/N$b;

    .line 64
    .line 65
    move-object v1, p1

    .line 66
    :cond_3
    new-instance p1, Lp2/N$a;

    .line 67
    .line 68
    invoke-virtual {p0}, Lp2/N;->k()Lp2/N$c;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    const/4 v5, 0x6

    .line 73
    const/4 v6, 0x0

    .line 74
    const/4 v2, 0x0

    .line 75
    const/4 v3, 0x0

    .line 76
    move-object v0, p1

    .line 77
    invoke-direct/range {v0 .. v6}, Lp2/N$a;-><init>(Lp2/G;Lp2/N$b;ZLp2/N$c;ILkotlin/jvm/internal/h;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    .line 79
    .line 80
    move-object v1, p1

    .line 81
    :cond_4
    :goto_2
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p1}, Lp2/v;->d()V

    .line 86
    .line 87
    .line 88
    if-nez v1, :cond_5

    .line 89
    .line 90
    return-void

    .line 91
    :cond_5
    :try_start_1
    invoke-virtual {p0, v1}, Lp2/N;->i(Lp2/N$a;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 92
    .line 93
    .line 94
    goto :goto_3

    .line 95
    :catchall_1
    move-exception p1

    .line 96
    if-eq p1, p2, :cond_6

    .line 97
    .line 98
    invoke-static {p2, p1}, Lm6/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 99
    .line 100
    .line 101
    :cond_6
    :goto_3
    return-void

    .line 102
    :goto_4
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    invoke-virtual {p2}, Lp2/v;->d()V

    .line 107
    .line 108
    .line 109
    throw p1
.end method

.method public final h(Lp2/N$c;)V
    .locals 7

    .line 1
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lp2/v;->b()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    :try_start_0
    iput-object v0, p0, Lp2/N;->g:Lp2/N$c;

    .line 10
    .line 11
    invoke-virtual {p1}, Lp2/N$c;->b()Lp2/N$b;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-object v1, p0, Lp2/N;->e:Lp2/N$b;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v1}, Lp2/N$b;->c()Lp2/G;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    move-object v1, v0

    .line 29
    :goto_0
    invoke-virtual {p1}, Lp2/N$c;->b()Lp2/N$b;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0}, Lp2/N;->n()Lp2/N$b;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    :cond_1
    move-object v2, v0

    .line 40
    new-instance p1, Lp2/N$a;

    .line 41
    .line 42
    invoke-virtual {p0}, Lp2/N;->k()Lp2/N$c;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    const/4 v5, 0x4

    .line 47
    const/4 v6, 0x0

    .line 48
    const/4 v3, 0x0

    .line 49
    move-object v0, p1

    .line 50
    invoke-direct/range {v0 .. v6}, Lp2/N$a;-><init>(Lp2/G;Lp2/N$b;ZLp2/N$c;ILkotlin/jvm/internal/h;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Lp2/v;->d()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, p1}, Lp2/N;->i(Lp2/N$a;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :goto_1
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Lp2/v;->d()V

    .line 69
    .line 70
    .line 71
    throw p1
.end method

.method public final i(Lp2/N$a;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lp2/N$a;->a()Lp2/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Lp2/G;->cancel()V

    .line 8
    .line 9
    .line 10
    :cond_0
    :try_start_0
    invoke-virtual {p1}, Lp2/N$a;->d()Lp2/N$b;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, Lp2/N$a;->b()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p0, v0, v1}, Lp2/N;->j(Lp2/N$b;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    invoke-virtual {p1}, Lp2/N$a;->c()Lp2/N$c;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Lp2/N;->r(Lp2/N$c;)V

    .line 33
    .line 34
    .line 35
    :cond_2
    return-void

    .line 36
    :goto_1
    invoke-virtual {p1}, Lp2/N$a;->c()Lp2/N$c;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-eqz p1, :cond_3

    .line 41
    .line 42
    invoke-virtual {p0, p1, v0}, Lp2/N;->o(Lp2/N$c;Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    :cond_3
    throw v0
.end method

.method public final j(Lp2/N$b;Z)V
    .locals 5

    .line 1
    new-instance v0, Lkotlin/jvm/internal/D;

    .line 2
    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/D;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v1, p0, Lp2/N;->a:Lp2/O;

    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    iget-wide v2, p0, Lp2/N;->c:J

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception v1

    .line 14
    goto :goto_4

    .line 15
    :cond_0
    iget-wide v2, p0, Lp2/N;->b:J

    .line 16
    .line 17
    :goto_0
    new-instance v4, Lp2/N$d;

    .line 18
    .line 19
    invoke-direct {v4, p0, p1, p2, v0}, Lp2/N$d;-><init>(Lp2/N;Lp2/N$b;ZLkotlin/jvm/internal/D;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v1, v2, v3, v4}, Lp2/O;->d(JLB6/a;)Lp2/G;

    .line 23
    .line 24
    .line 25
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Lp2/v;->b()V

    .line 31
    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    const/4 v2, 0x1

    .line 35
    if-eqz p2, :cond_1

    .line 36
    .line 37
    :try_start_1
    iget-object p2, p0, Lp2/N;->f:Lp2/N$b;

    .line 38
    .line 39
    if-ne p2, p1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p1}, Lp2/N$b;->b()Z

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    if-nez p2, :cond_2

    .line 46
    .line 47
    :goto_1
    move v1, v2

    .line 48
    goto :goto_2

    .line 49
    :catchall_1
    move-exception p1

    .line 50
    goto :goto_3

    .line 51
    :cond_1
    iget-object p2, p0, Lp2/N;->e:Lp2/N$b;

    .line 52
    .line 53
    if-ne p2, p1, :cond_2

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    :goto_2
    if-eqz v1, :cond_3

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Lp2/N$b;->f(Lp2/G;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 59
    .line 60
    .line 61
    :cond_3
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Lp2/v;->d()V

    .line 66
    .line 67
    .line 68
    if-nez v1, :cond_4

    .line 69
    .line 70
    invoke-interface {v0}, Lp2/G;->cancel()V

    .line 71
    .line 72
    .line 73
    :cond_4
    return-void

    .line 74
    :goto_3
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {p2}, Lp2/v;->d()V

    .line 79
    .line 80
    .line 81
    throw p1

    .line 82
    :goto_4
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v2}, Lp2/v;->b()V

    .line 87
    .line 88
    .line 89
    :try_start_2
    iget-boolean v0, v0, Lkotlin/jvm/internal/D;->e:Z

    .line 90
    .line 91
    if-nez v0, :cond_6

    .line 92
    .line 93
    if-eqz p2, :cond_5

    .line 94
    .line 95
    iget-object v0, p0, Lp2/N;->f:Lp2/N$b;

    .line 96
    .line 97
    if-ne v0, p1, :cond_5

    .line 98
    .line 99
    invoke-virtual {p0}, Lp2/N;->l()Lp2/G;

    .line 100
    .line 101
    .line 102
    goto :goto_5

    .line 103
    :catchall_2
    move-exception p1

    .line 104
    goto :goto_6

    .line 105
    :cond_5
    :goto_5
    if-nez p2, :cond_6

    .line 106
    .line 107
    iget-object p2, p0, Lp2/N;->e:Lp2/N$b;

    .line 108
    .line 109
    if-ne p2, p1, :cond_6

    .line 110
    .line 111
    const/4 p1, 0x0

    .line 112
    iput-object p1, p0, Lp2/N;->e:Lp2/N$b;

    .line 113
    .line 114
    :cond_6
    sget-object p1, Lm6/E;->a:Lm6/E;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 115
    .line 116
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p1}, Lp2/v;->d()V

    .line 121
    .line 122
    .line 123
    throw v1

    .line 124
    :goto_6
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    invoke-virtual {p2}, Lp2/v;->d()V

    .line 129
    .line 130
    .line 131
    throw p1
.end method

.method public final k()Lp2/N$c;
    .locals 7

    .line 1
    iget-object v2, p0, Lp2/N;->f:Lp2/N$b;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez v2, :cond_0

    .line 5
    .line 6
    return-object v0

    .line 7
    :cond_0
    iget-object v1, p0, Lp2/N;->g:Lp2/N$c;

    .line 8
    .line 9
    if-nez v1, :cond_2

    .line 10
    .line 11
    invoke-virtual {v2}, Lp2/N$b;->b()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    new-instance v6, Lp2/N$c;

    .line 19
    .line 20
    const/4 v4, 0x5

    .line 21
    const/4 v5, 0x0

    .line 22
    const/4 v1, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    move-object v0, v6

    .line 25
    invoke-direct/range {v0 .. v5}, Lp2/N$c;-><init>(LB6/a;Lp2/N$b;Lp2/N$b;ILkotlin/jvm/internal/h;)V

    .line 26
    .line 27
    .line 28
    iput-object v6, p0, Lp2/N;->g:Lp2/N$c;

    .line 29
    .line 30
    return-object v6

    .line 31
    :cond_2
    :goto_0
    return-object v0
.end method

.method public final l()Lp2/G;
    .locals 3

    .line 1
    iget-object v0, p0, Lp2/N;->f:Lp2/N$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    iput-object v1, p0, Lp2/N;->f:Lp2/N$b;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lp2/N$b;->d(LB6/a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lp2/N$b;->c()Lp2/G;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v0, v1}, Lp2/N$b;->f(Lp2/G;)V

    .line 17
    .line 18
    .line 19
    return-object v2
.end method

.method public final m(Lp2/N$b;Z)V
    .locals 1

    .line 1
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lp2/v;->b()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    :try_start_0
    iget-object p2, p0, Lp2/N;->f:Lp2/N$b;

    .line 12
    .line 13
    if-eq p2, p1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1, v0}, Lp2/N$b;->f(Lp2/G;)V

    .line 17
    .line 18
    .line 19
    const/4 p2, 0x1

    .line 20
    invoke-virtual {p1, p2}, Lp2/N$b;->e(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lp2/N;->k()Lp2/N$c;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    iget-object p2, p0, Lp2/N;->e:Lp2/N$b;

    .line 31
    .line 32
    if-ne p2, p1, :cond_2

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Lp2/N$b;->f(Lp2/G;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lp2/N;->e:Lp2/N$b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    :cond_2
    :goto_0
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Lp2/v;->d()V

    .line 44
    .line 45
    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lp2/N;->r(Lp2/N$c;)V

    .line 49
    .line 50
    .line 51
    :cond_3
    return-void

    .line 52
    :goto_1
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-virtual {p2}, Lp2/v;->d()V

    .line 57
    .line 58
    .line 59
    throw p1
.end method

.method public final n()Lp2/N$b;
    .locals 4

    .line 1
    iget-wide v0, p0, Lp2/N;->b:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v0, v0, v2

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance v0, Lp2/N$b;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-direct {v0, v1, v2, v1}, Lp2/N$b;-><init>(LB6/a;ILkotlin/jvm/internal/h;)V

    .line 15
    .line 16
    .line 17
    move-object v1, v0

    .line 18
    :goto_0
    iput-object v1, p0, Lp2/N;->e:Lp2/N$b;

    .line 19
    .line 20
    return-object v1
.end method

.method public final o(Lp2/N$c;Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lp2/N$c;->b()Lp2/N$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Lp2/N;->a(Lp2/N$c;Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    :try_start_0
    invoke-virtual {p0, p1}, Lp2/N;->r(Lp2/N$c;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    if-eq p1, p2, :cond_1

    .line 17
    .line 18
    invoke-static {p2, p1}, Lm6/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    :goto_0
    return-void
.end method

.method public final p()V
    .locals 2

    .line 1
    iget-object v0, p0, Lp2/N;->g:Lp2/N$c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0}, Lp2/N$c;->b()Lp2/N$b;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lp2/N$c;->c()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Lp2/N;->g:Lp2/N$c;

    .line 20
    .line 21
    :cond_1
    return-void
.end method

.method public final q(Lp2/N$c;LB6/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp2/N$c;",
            "LB6/a<",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-interface {p2}, LB6/a;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lp2/N;->h(Lp2/N$c;)V

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p2

    .line 9
    :try_start_1
    invoke-virtual {p0, p1}, Lp2/N;->h(Lp2/N$c;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_1
    move-exception p1

    .line 14
    if-eq p1, p2, :cond_0

    .line 15
    .line 16
    invoke-static {p2, p1}, Lm6/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    :goto_0
    throw p2
.end method

.method public final r(Lp2/N$c;)V
    .locals 3

    .line 1
    new-instance v0, Lkotlin/jvm/internal/D;

    .line 2
    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/D;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v1, p0, Lp2/N;->a:Lp2/O;

    .line 7
    .line 8
    new-instance v2, Lp2/N$e;

    .line 9
    .line 10
    invoke-direct {v2, p0, p1, v0}, Lp2/N$e;-><init>(Lp2/N;Lp2/N$c;Lkotlin/jvm/internal/D;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v1, v2}, Lp2/O;->a(LB6/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2}, Lp2/v;->b()V

    .line 23
    .line 24
    .line 25
    :try_start_1
    iget-boolean v0, v0, Lkotlin/jvm/internal/D;->e:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 26
    .line 27
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, Lp2/v;->d()V

    .line 32
    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    throw v1

    .line 37
    :cond_0
    invoke-virtual {p0, p1, v1}, Lp2/N;->a(Lp2/N$c;Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    throw v1

    .line 41
    :catchall_1
    move-exception p1

    .line 42
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Lp2/v;->d()V

    .line 47
    .line 48
    .line 49
    throw p1
.end method

.method public final s(LB6/a;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB6/a<",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "block"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lp2/v;->b()V

    .line 11
    .line 12
    .line 13
    :try_start_0
    iget-object v0, p0, Lp2/N;->g:Lp2/N$c;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lp2/N;->e:Lp2/N$b;

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lp2/N;->l()Lp2/G;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {p0}, Lp2/N;->n()Lp2/N$b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v9, Lp2/N$c;

    .line 30
    .line 31
    const/4 v7, 0x2

    .line 32
    const/4 v8, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    move-object v3, v9

    .line 35
    move-object v4, p1

    .line 36
    move-object v6, v0

    .line 37
    invoke-direct/range {v3 .. v8}, Lp2/N$c;-><init>(LB6/a;Lp2/N$b;Lp2/N$b;ILkotlin/jvm/internal/h;)V

    .line 38
    .line 39
    .line 40
    iput-object v9, p0, Lp2/N;->g:Lp2/N$c;

    .line 41
    .line 42
    new-instance p1, Lp2/N$a;

    .line 43
    .line 44
    const/4 v6, 0x4

    .line 45
    const/4 v7, 0x0

    .line 46
    const/4 v4, 0x0

    .line 47
    move-object v1, p1

    .line 48
    move-object v3, v0

    .line 49
    move-object v5, v9

    .line 50
    invoke-direct/range {v1 .. v7}, Lp2/N$a;-><init>(Lp2/G;Lp2/N$b;ZLp2/N$c;ILkotlin/jvm/internal/h;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catchall_0
    move-exception p1

    .line 55
    goto :goto_1

    .line 56
    :cond_0
    invoke-virtual {p0}, Lp2/N;->l()Lp2/G;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {p0}, Lp2/N;->p()V

    .line 61
    .line 62
    .line 63
    new-instance v2, Lp2/N$b;

    .line 64
    .line 65
    invoke-direct {v2, p1}, Lp2/N$b;-><init>(LB6/a;)V

    .line 66
    .line 67
    .line 68
    iput-object v2, p0, Lp2/N;->f:Lp2/N$b;

    .line 69
    .line 70
    new-instance p1, Lp2/N$a;

    .line 71
    .line 72
    const/16 v5, 0x8

    .line 73
    .line 74
    const/4 v6, 0x0

    .line 75
    const/4 v3, 0x1

    .line 76
    const/4 v4, 0x0

    .line 77
    move-object v0, p1

    .line 78
    invoke-direct/range {v0 .. v6}, Lp2/N$a;-><init>(Lp2/G;Lp2/N$b;ZLp2/N$c;ILkotlin/jvm/internal/h;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 79
    .line 80
    .line 81
    :goto_0
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, Lp2/v;->d()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, p1}, Lp2/N;->i(Lp2/N$a;)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :goto_1
    invoke-static {p0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v0}, Lp2/v;->d()V

    .line 97
    .line 98
    .line 99
    throw p1
.end method
