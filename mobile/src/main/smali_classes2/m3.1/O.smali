.class public final Lm3/O;
.super Ljava/lang/Object;
.source "ThrottleDebouncer.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm3/O$a;,
        Lm3/O$b;,
        Lm3/O$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0018\u00002\u00020\u0001:\u0003&02B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001b\u0010\u000c\u001a\u00020\n2\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\r\u0010\u000e\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008 \u0010\u001fJ\u0017\u0010!\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008!\u0010\"J%\u0010#\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\tH\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008%\u0010\"J\u001f\u0010&\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008&\u0010\u0019J\u0011\u0010\'\u001a\u0004\u0018\u00010\u001aH\u0002\u00a2\u0006\u0004\u0008\'\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010)H\u0002\u00a2\u0006\u0004\u0008*\u0010+J\u000f\u0010,\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008,\u0010\u000fJ\u0011\u0010-\u001a\u0004\u0018\u00010\u0014H\u0002\u00a2\u0006\u0004\u0008-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u00101R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00105R\u0018\u00109\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00087\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u00108R\u0018\u0010>\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008<\u0010=\u00a8\u0006?"
    }
    d2 = {
        "Lm3/O;",
        "",
        "Lm3/P;",
        "executor",
        "",
        "throttleMillis",
        "debounceMillis",
        "<init>",
        "(Lm3/P;JJ)V",
        "Lkotlin/Function0;",
        "Le7/E;",
        "block",
        "t",
        "(Lt7/a;)V",
        "k",
        "()V",
        "Lm3/O$a;",
        "change",
        "i",
        "(Lm3/O$a;)V",
        "Lm3/O$c;",
        "launch",
        "",
        "failure",
        "p",
        "(Lm3/O$c;Ljava/lang/Throwable;)V",
        "Lm3/O$b;",
        "deadline",
        "",
        "debounce",
        "j",
        "(Lm3/O$b;Z)V",
        "n",
        "s",
        "(Lm3/O$c;)V",
        "r",
        "(Lm3/O$c;Lt7/a;)V",
        "h",
        "a",
        "o",
        "()Lm3/O$b;",
        "Lm3/H;",
        "m",
        "()Lm3/H;",
        "q",
        "l",
        "()Lm3/O$c;",
        "Lm3/P;",
        "b",
        "J",
        "c",
        "Lm3/w;",
        "d",
        "Lm3/w;",
        "lock",
        "e",
        "Lm3/O$b;",
        "window",
        "f",
        "pending",
        "g",
        "Lm3/O$c;",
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
.field public final a:Lm3/P;

.field public final b:J

.field public final c:J

.field public final d:Lm3/w;

.field public e:Lm3/O$b;

.field public f:Lm3/O$b;

.field public g:Lm3/O$c;


# direct methods
.method public constructor <init>(Lm3/P;JJ)V
    .locals 3

    .line 1
    const-string v0, "executor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lm3/O;->a:Lm3/P;

    .line 10
    .line 11
    iput-wide p2, p0, Lm3/O;->b:J

    .line 12
    .line 13
    iput-wide p4, p0, Lm3/O;->c:J

    .line 14
    .line 15
    new-instance p1, Lm3/w;

    .line 16
    .line 17
    invoke-direct {p1}, Lm3/w;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lm3/O;->d:Lm3/w;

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

.method public static final synthetic b(Lm3/O;)Lm3/O$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lm3/O;->g:Lm3/O$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(Lm3/O;)Lm3/w;
    .locals 0

    .line 1
    iget-object p0, p0, Lm3/O;->d:Lm3/w;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(Lm3/O;)Lm3/O$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lm3/O;->f:Lm3/O$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(Lm3/O;Lm3/O$b;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lm3/O;->n(Lm3/O$b;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic f(Lm3/O;Lm3/O$c;Lt7/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lm3/O;->r(Lm3/O$c;Lt7/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic g(Lm3/O;Lm3/O$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm3/O;->f:Lm3/O$b;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final a(Lm3/O$c;Ljava/lang/Throwable;)V
    .locals 7

    .line 1
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lm3/w;->b()V

    .line 6
    .line 7
    .line 8
    :try_start_0
    iget-object v0, p0, Lm3/O;->g:Lm3/O$c;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-ne v0, p1, :cond_4

    .line 12
    .line 13
    invoke-virtual {p1}, Lm3/O$c;->c()Z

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
    iput-object v1, p0, Lm3/O;->g:Lm3/O$c;

    .line 21
    .line 22
    invoke-virtual {p1, v1}, Lm3/O$c;->e(Lt7/a;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Lm3/O$c;->b()Lm3/O$b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lm3/O;->f:Lm3/O$b;

    .line 32
    .line 33
    invoke-virtual {p1}, Lm3/O$c;->b()Lm3/O$b;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    if-ne v0, v2, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, Lm3/O;->m()Lm3/H;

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
    iget-object v0, p0, Lm3/O;->e:Lm3/O$b;

    .line 46
    .line 47
    invoke-virtual {p1}, Lm3/O$c;->d()Lm3/O$b;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-ne v0, p1, :cond_3

    .line 52
    .line 53
    iget-object p1, p0, Lm3/O;->e:Lm3/O$b;

    .line 54
    .line 55
    if-eqz p1, :cond_2

    .line 56
    .line 57
    invoke-virtual {p1}, Lm3/O$b;->c()Lm3/H;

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
    iput-object v1, p0, Lm3/O;->e:Lm3/O$b;

    .line 64
    .line 65
    move-object v1, p1

    .line 66
    :cond_3
    new-instance p1, Lm3/O$a;

    .line 67
    .line 68
    invoke-virtual {p0}, Lm3/O;->l()Lm3/O$c;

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
    invoke-direct/range {v0 .. v6}, Lm3/O$a;-><init>(Lm3/H;Lm3/O$b;ZLm3/O$c;ILkotlin/jvm/internal/h;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    .line 79
    .line 80
    move-object v1, p1

    .line 81
    :cond_4
    :goto_2
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p1}, Lm3/w;->d()V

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
    invoke-virtual {p0, v1}, Lm3/O;->i(Lm3/O$a;)V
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
    invoke-static {p2, p1}, Le7/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 99
    .line 100
    .line 101
    :cond_6
    :goto_3
    return-void

    .line 102
    :goto_4
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    invoke-virtual {p2}, Lm3/w;->d()V

    .line 107
    .line 108
    .line 109
    throw p1
.end method

.method public final h(Lm3/O$c;)V
    .locals 7

    .line 1
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lm3/w;->b()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    :try_start_0
    iput-object v0, p0, Lm3/O;->g:Lm3/O$c;

    .line 10
    .line 11
    invoke-virtual {p1}, Lm3/O$c;->b()Lm3/O$b;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-object v1, p0, Lm3/O;->e:Lm3/O$b;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v1}, Lm3/O$b;->c()Lm3/H;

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
    invoke-virtual {p1}, Lm3/O$c;->b()Lm3/O$b;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0}, Lm3/O;->o()Lm3/O$b;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    :cond_1
    move-object v2, v0

    .line 40
    new-instance p1, Lm3/O$a;

    .line 41
    .line 42
    invoke-virtual {p0}, Lm3/O;->l()Lm3/O$c;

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
    invoke-direct/range {v0 .. v6}, Lm3/O$a;-><init>(Lm3/H;Lm3/O$b;ZLm3/O$c;ILkotlin/jvm/internal/h;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Lm3/w;->d()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, p1}, Lm3/O;->i(Lm3/O$a;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :goto_1
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Lm3/w;->d()V

    .line 69
    .line 70
    .line 71
    throw p1
.end method

.method public final i(Lm3/O$a;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lm3/O$a;->a()Lm3/H;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Lm3/H;->cancel()V

    .line 8
    .line 9
    .line 10
    :cond_0
    :try_start_0
    invoke-virtual {p1}, Lm3/O$a;->d()Lm3/O$b;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, Lm3/O$a;->b()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p0, v0, v1}, Lm3/O;->j(Lm3/O$b;Z)V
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
    invoke-virtual {p1}, Lm3/O$a;->c()Lm3/O$c;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Lm3/O;->s(Lm3/O$c;)V

    .line 33
    .line 34
    .line 35
    :cond_2
    return-void

    .line 36
    :goto_1
    invoke-virtual {p1}, Lm3/O$a;->c()Lm3/O$c;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-eqz p1, :cond_3

    .line 41
    .line 42
    invoke-virtual {p0, p1, v0}, Lm3/O;->p(Lm3/O$c;Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    :cond_3
    throw v0
.end method

.method public final j(Lm3/O$b;Z)V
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
    iget-object v1, p0, Lm3/O;->a:Lm3/P;

    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    iget-wide v2, p0, Lm3/O;->c:J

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
    iget-wide v2, p0, Lm3/O;->b:J

    .line 16
    .line 17
    :goto_0
    new-instance v4, Lm3/O$d;

    .line 18
    .line 19
    invoke-direct {v4, p0, p1, p2, v0}, Lm3/O$d;-><init>(Lm3/O;Lm3/O$b;ZLkotlin/jvm/internal/D;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v1, v2, v3, v4}, Lm3/P;->a(JLt7/a;)Lm3/H;

    .line 23
    .line 24
    .line 25
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Lm3/w;->b()V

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
    iget-object p2, p0, Lm3/O;->f:Lm3/O$b;

    .line 38
    .line 39
    if-ne p2, p1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p1}, Lm3/O$b;->b()Z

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
    iget-object p2, p0, Lm3/O;->e:Lm3/O$b;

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
    invoke-virtual {p1, v0}, Lm3/O$b;->f(Lm3/H;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 59
    .line 60
    .line 61
    :cond_3
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Lm3/w;->d()V

    .line 66
    .line 67
    .line 68
    if-nez v1, :cond_4

    .line 69
    .line 70
    invoke-interface {v0}, Lm3/H;->cancel()V

    .line 71
    .line 72
    .line 73
    :cond_4
    return-void

    .line 74
    :goto_3
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {p2}, Lm3/w;->d()V

    .line 79
    .line 80
    .line 81
    throw p1

    .line 82
    :goto_4
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v2}, Lm3/w;->b()V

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
    iget-object v0, p0, Lm3/O;->f:Lm3/O$b;

    .line 96
    .line 97
    if-ne v0, p1, :cond_5

    .line 98
    .line 99
    invoke-virtual {p0}, Lm3/O;->m()Lm3/H;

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
    iget-object p2, p0, Lm3/O;->e:Lm3/O$b;

    .line 108
    .line 109
    if-ne p2, p1, :cond_6

    .line 110
    .line 111
    const/4 p1, 0x0

    .line 112
    iput-object p1, p0, Lm3/O;->e:Lm3/O$b;

    .line 113
    .line 114
    :cond_6
    sget-object p1, Le7/E;->a:Le7/E;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 115
    .line 116
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p1}, Lm3/w;->d()V

    .line 121
    .line 122
    .line 123
    throw v1

    .line 124
    :goto_6
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    invoke-virtual {p2}, Lm3/w;->d()V

    .line 129
    .line 130
    .line 131
    throw p1
.end method

.method public final k()V
    .locals 2

    .line 1
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lm3/w;->b()V

    .line 6
    .line 7
    .line 8
    :try_start_0
    invoke-virtual {p0}, Lm3/O;->m()Lm3/H;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0}, Lm3/O;->q()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Lm3/w;->d()V

    .line 20
    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-interface {v0}, Lm3/H;->cancel()V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Lm3/w;->d()V

    .line 34
    .line 35
    .line 36
    throw v0
.end method

.method public final l()Lm3/O$c;
    .locals 7

    .line 1
    iget-object v2, p0, Lm3/O;->f:Lm3/O$b;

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
    iget-object v1, p0, Lm3/O;->g:Lm3/O$c;

    .line 8
    .line 9
    if-nez v1, :cond_2

    .line 10
    .line 11
    invoke-virtual {v2}, Lm3/O$b;->b()Z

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
    new-instance v6, Lm3/O$c;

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
    invoke-direct/range {v0 .. v5}, Lm3/O$c;-><init>(Lt7/a;Lm3/O$b;Lm3/O$b;ILkotlin/jvm/internal/h;)V

    .line 26
    .line 27
    .line 28
    iput-object v6, p0, Lm3/O;->g:Lm3/O$c;

    .line 29
    .line 30
    return-object v6

    .line 31
    :cond_2
    :goto_0
    return-object v0
.end method

.method public final m()Lm3/H;
    .locals 3

    .line 1
    iget-object v0, p0, Lm3/O;->f:Lm3/O$b;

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
    iput-object v1, p0, Lm3/O;->f:Lm3/O$b;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lm3/O$b;->d(Lt7/a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lm3/O$b;->c()Lm3/H;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v0, v1}, Lm3/O$b;->f(Lm3/H;)V

    .line 17
    .line 18
    .line 19
    return-object v2
.end method

.method public final n(Lm3/O$b;Z)V
    .locals 1

    .line 1
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lm3/w;->b()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    :try_start_0
    iget-object p2, p0, Lm3/O;->f:Lm3/O$b;

    .line 12
    .line 13
    if-eq p2, p1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1, v0}, Lm3/O$b;->f(Lm3/H;)V

    .line 17
    .line 18
    .line 19
    const/4 p2, 0x1

    .line 20
    invoke-virtual {p1, p2}, Lm3/O$b;->e(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lm3/O;->l()Lm3/O$c;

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
    iget-object p2, p0, Lm3/O;->e:Lm3/O$b;

    .line 31
    .line 32
    if-ne p2, p1, :cond_2

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Lm3/O$b;->f(Lm3/H;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lm3/O;->e:Lm3/O$b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    :cond_2
    :goto_0
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Lm3/w;->d()V

    .line 44
    .line 45
    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lm3/O;->s(Lm3/O$c;)V

    .line 49
    .line 50
    .line 51
    :cond_3
    return-void

    .line 52
    :goto_1
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-virtual {p2}, Lm3/w;->d()V

    .line 57
    .line 58
    .line 59
    throw p1
.end method

.method public final o()Lm3/O$b;
    .locals 4

    .line 1
    iget-wide v0, p0, Lm3/O;->b:J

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
    new-instance v0, Lm3/O$b;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-direct {v0, v1, v2, v1}, Lm3/O$b;-><init>(Lt7/a;ILkotlin/jvm/internal/h;)V

    .line 15
    .line 16
    .line 17
    move-object v1, v0

    .line 18
    :goto_0
    iput-object v1, p0, Lm3/O;->e:Lm3/O$b;

    .line 19
    .line 20
    return-object v1
.end method

.method public final p(Lm3/O$c;Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lm3/O$c;->b()Lm3/O$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Lm3/O;->a(Lm3/O$c;Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    :try_start_0
    invoke-virtual {p0, p1}, Lm3/O;->s(Lm3/O$c;)V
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
    invoke-static {p2, p1}, Le7/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    :goto_0
    return-void
.end method

.method public final q()V
    .locals 2

    .line 1
    iget-object v0, p0, Lm3/O;->g:Lm3/O$c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0}, Lm3/O$c;->b()Lm3/O$b;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lm3/O$c;->c()Z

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
    iput-object v0, p0, Lm3/O;->g:Lm3/O$c;

    .line 20
    .line 21
    :cond_1
    return-void
.end method

.method public final r(Lm3/O$c;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm3/O$c;",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-interface {p2}, Lt7/a;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lm3/O;->h(Lm3/O$c;)V

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p2

    .line 9
    :try_start_1
    invoke-virtual {p0, p1}, Lm3/O;->h(Lm3/O$c;)V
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
    invoke-static {p2, p1}, Le7/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    :goto_0
    throw p2
.end method

.method public final s(Lm3/O$c;)V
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
    iget-object v1, p0, Lm3/O;->a:Lm3/P;

    .line 7
    .line 8
    new-instance v2, Lm3/O$e;

    .line 9
    .line 10
    invoke-direct {v2, p0, p1, v0}, Lm3/O$e;-><init>(Lm3/O;Lm3/O$c;Lkotlin/jvm/internal/D;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v1, v2}, Lm3/P;->d(Lt7/a;)V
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
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2}, Lm3/w;->b()V

    .line 23
    .line 24
    .line 25
    :try_start_1
    iget-boolean v0, v0, Lkotlin/jvm/internal/D;->e:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 26
    .line 27
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, Lm3/w;->d()V

    .line 32
    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    throw v1

    .line 37
    :cond_0
    invoke-virtual {p0, p1, v1}, Lm3/O;->a(Lm3/O$c;Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    throw v1

    .line 41
    :catchall_1
    move-exception p1

    .line 42
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Lm3/w;->d()V

    .line 47
    .line 48
    .line 49
    throw p1
.end method

.method public final t(Lt7/a;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "block"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lm3/w;->b()V

    .line 11
    .line 12
    .line 13
    :try_start_0
    iget-object v0, p0, Lm3/O;->g:Lm3/O$c;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lm3/O;->e:Lm3/O$b;

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lm3/O;->m()Lm3/H;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {p0}, Lm3/O;->o()Lm3/O$b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v9, Lm3/O$c;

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
    invoke-direct/range {v3 .. v8}, Lm3/O$c;-><init>(Lt7/a;Lm3/O$b;Lm3/O$b;ILkotlin/jvm/internal/h;)V

    .line 38
    .line 39
    .line 40
    iput-object v9, p0, Lm3/O;->g:Lm3/O$c;

    .line 41
    .line 42
    new-instance p1, Lm3/O$a;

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
    invoke-direct/range {v1 .. v7}, Lm3/O$a;-><init>(Lm3/H;Lm3/O$b;ZLm3/O$c;ILkotlin/jvm/internal/h;)V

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
    invoke-virtual {p0}, Lm3/O;->m()Lm3/H;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {p0}, Lm3/O;->q()V

    .line 61
    .line 62
    .line 63
    new-instance v2, Lm3/O$b;

    .line 64
    .line 65
    invoke-direct {v2, p1}, Lm3/O$b;-><init>(Lt7/a;)V

    .line 66
    .line 67
    .line 68
    iput-object v2, p0, Lm3/O;->f:Lm3/O$b;

    .line 69
    .line 70
    new-instance p1, Lm3/O$a;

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
    invoke-direct/range {v0 .. v6}, Lm3/O$a;-><init>(Lm3/H;Lm3/O$b;ZLm3/O$c;ILkotlin/jvm/internal/h;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 79
    .line 80
    .line 81
    :goto_0
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, Lm3/w;->d()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, p1}, Lm3/O;->i(Lm3/O$a;)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :goto_1
    invoke-static {p0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v0}, Lm3/w;->d()V

    .line 97
    .line 98
    .line 99
    throw p1
.end method
