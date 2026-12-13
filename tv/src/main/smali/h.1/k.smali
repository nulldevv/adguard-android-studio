.class public final Lh/k;
.super LF2/o;
.source "LoggerConfigurator.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh/k$a;,
        Lh/k$b;,
        Lh/k$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0015\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0019"
    }
    d2 = {
        "Lh/k;",
        "LF2/o;",
        "Ls3/a;",
        "storage",
        "Ls3/d;",
        "fsAdapter",
        "LF2/f;",
        "loggerFactory",
        "<init>",
        "(Ls3/a;Ls3/d;LF2/f;)V",
        "Lcom/adguard/android/storage/LogLevel;",
        "logLevel",
        "Lm6/E;",
        "f",
        "(Lcom/adguard/android/storage/LogLevel;)V",
        "Lo3/c;",
        "e",
        "()Lo3/c;",
        "LF2/i;",
        "b",
        "(LF2/i;)V",
        "c",
        "Ls3/d;",
        "d",
        "a",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final d:Lh/k$a;

.field public static final e:LF2/n;

.field public static final f:LF2/n;


# instance fields
.field public final c:Ls3/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lh/k$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lh/k$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lh/k;->d:Lh/k$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-string v1, "DnsProxy log"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LF2/q;->a(Ljava/lang/String;)LF2/n;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sput-object v1, Lh/k;->e:LF2/n;

    .line 18
    .line 19
    const-string v1, "Native log"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LF2/q;->a(Ljava/lang/String;)LF2/n;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lh/k;->f:LF2/n;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>(Ls3/a;Ls3/d;LF2/f;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "storage"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "fsAdapter"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "loggerFactory"

    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0, p1, p3}, LF2/o;-><init>(Ls3/a;LF2/f;)V

    .line 18
    .line 19
    .line 20
    iput-object p2, p0, Lh/k;->c:Ls3/d;

    .line 21
    .line 22
    return-void
.end method

.method public static synthetic c(ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lh/k;->g(ILjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lh/k;->h(ILjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final g(ILjava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, Lh/k$b;->a:Lu6/a;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/dnslibs/proxy/DnsProxy$LogLevel;

    .line 8
    .line 9
    sget-object v0, Lh/k$c;->c:[I

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    aget p0, v0, p0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    if-eq p0, v0, :cond_4

    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    if-eq p0, v0, :cond_3

    .line 22
    .line 23
    const/4 v0, 0x3

    .line 24
    if-eq p0, v0, :cond_2

    .line 25
    .line 26
    const/4 v0, 0x4

    .line 27
    if-eq p0, v0, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x5

    .line 30
    if-eq p0, v0, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    sget-object p0, Lh/k;->e:LF2/n;

    .line 34
    .line 35
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {p0, p1}, LF2/n;->trace(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    sget-object p0, Lh/k;->e:LF2/n;

    .line 43
    .line 44
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-interface {p0, p1}, LF2/n;->debug(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    sget-object p0, Lh/k;->e:LF2/n;

    .line 52
    .line 53
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p0, p1}, LF2/n;->error(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    sget-object p0, Lh/k;->e:LF2/n;

    .line 61
    .line 62
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {p0, p1}, LF2/n;->warn(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_4
    sget-object p0, Lh/k;->e:LF2/n;

    .line 70
    .line 71
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {p0, p1}, LF2/n;->info(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    :goto_0
    return-void
.end method

.method public static final h(ILjava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, Lh/k$b;->b:Lu6/a;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 8
    .line 9
    sget-object v0, Lh/k$c;->d:[I

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    aget p0, v0, p0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    if-eq p0, v0, :cond_4

    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    if-eq p0, v0, :cond_3

    .line 22
    .line 23
    const/4 v0, 0x3

    .line 24
    if-eq p0, v0, :cond_2

    .line 25
    .line 26
    const/4 v0, 0x4

    .line 27
    if-eq p0, v0, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x5

    .line 30
    if-eq p0, v0, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    sget-object p0, Lh/k;->f:LF2/n;

    .line 34
    .line 35
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {p0, p1}, LF2/n;->trace(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    sget-object p0, Lh/k;->f:LF2/n;

    .line 43
    .line 44
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-interface {p0, p1}, LF2/n;->debug(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    sget-object p0, Lh/k;->f:LF2/n;

    .line 52
    .line 53
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p0, p1}, LF2/n;->error(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    sget-object p0, Lh/k;->f:LF2/n;

    .line 61
    .line 62
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {p0, p1}, LF2/n;->warn(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_4
    sget-object p0, Lh/k;->f:LF2/n;

    .line 70
    .line 71
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {p0, p1}, LF2/n;->info(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    :goto_0
    return-void
.end method


# virtual methods
.method public b(LF2/i;)V
    .locals 2

    .line 1
    const-string v0, "logLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, LF2/o;->b(LF2/i;)V

    .line 7
    .line 8
    .line 9
    sget-object v0, Lh/k$c;->b:[I

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    aget p1, v0, p1

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    if-eq p1, v0, :cond_4

    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    if-eq p1, v0, :cond_3

    .line 22
    .line 23
    const/4 v0, 0x3

    .line 24
    if-eq p1, v0, :cond_2

    .line 25
    .line 26
    const/4 v0, 0x4

    .line 27
    if-eq p1, v0, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x5

    .line 30
    if-ne p1, v0, :cond_0

    .line 31
    .line 32
    new-instance p1, Lt4/v;

    .line 33
    .line 34
    sget-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->TRACE:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 35
    .line 36
    sget-object v1, Lcom/adguard/dnslibs/proxy/DnsProxy$LogLevel;->TRACE:Lcom/adguard/dnslibs/proxy/DnsProxy$LogLevel;

    .line 37
    .line 38
    invoke-direct {p1, v0, v1}, Lt4/v;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance p1, Lm6/l;

    .line 43
    .line 44
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 45
    .line 46
    .line 47
    throw p1

    .line 48
    :cond_1
    new-instance p1, Lt4/v;

    .line 49
    .line 50
    sget-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->DEBUG:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 51
    .line 52
    sget-object v1, Lcom/adguard/dnslibs/proxy/DnsProxy$LogLevel;->DEBUG:Lcom/adguard/dnslibs/proxy/DnsProxy$LogLevel;

    .line 53
    .line 54
    invoke-direct {p1, v0, v1}, Lt4/v;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    new-instance p1, Lt4/v;

    .line 59
    .line 60
    sget-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->ERROR:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 61
    .line 62
    sget-object v1, Lcom/adguard/dnslibs/proxy/DnsProxy$LogLevel;->ERROR:Lcom/adguard/dnslibs/proxy/DnsProxy$LogLevel;

    .line 63
    .line 64
    invoke-direct {p1, v0, v1}, Lt4/v;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    new-instance p1, Lt4/v;

    .line 69
    .line 70
    sget-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->WARN:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 71
    .line 72
    sget-object v1, Lcom/adguard/dnslibs/proxy/DnsProxy$LogLevel;->WARN:Lcom/adguard/dnslibs/proxy/DnsProxy$LogLevel;

    .line 73
    .line 74
    invoke-direct {p1, v0, v1}, Lt4/v;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_4
    new-instance p1, Lt4/v;

    .line 79
    .line 80
    sget-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->INFO:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 81
    .line 82
    sget-object v1, Lcom/adguard/dnslibs/proxy/DnsProxy$LogLevel;->INFO:Lcom/adguard/dnslibs/proxy/DnsProxy$LogLevel;

    .line 83
    .line 84
    invoke-direct {p1, v0, v1}, Lt4/v;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    :goto_0
    invoke-virtual {p1}, Lt4/v;->a()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    check-cast v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 92
    .line 93
    invoke-virtual {p1}, Lt4/v;->b()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Lcom/adguard/dnslibs/proxy/DnsProxy$LogLevel;

    .line 98
    .line 99
    invoke-static {p1}, Lcom/adguard/dnslibs/proxy/DnsProxy;->setLogLevel(Lcom/adguard/dnslibs/proxy/DnsProxy$LogLevel;)V

    .line 100
    .line 101
    .line 102
    new-instance p1, Lh/i;

    .line 103
    .line 104
    invoke-direct {p1}, Lh/i;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-static {p1}, Lcom/adguard/dnslibs/proxy/DnsProxy;->setLoggingCallback(Lcom/adguard/dnslibs/proxy/DnsProxy$LoggingCallback;)V

    .line 108
    .line 109
    .line 110
    invoke-static {v0}, Lcom/adguard/corelibs/logger/NativeLogger;->setDefaultLogLevel(Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;)V

    .line 111
    .line 112
    .line 113
    new-instance p1, Lh/j;

    .line 114
    .line 115
    invoke-direct {p1}, Lh/j;-><init>()V

    .line 116
    .line 117
    .line 118
    invoke-static {p1}, Lcom/adguard/corelibs/logger/NativeLogger;->setCallback(Lcom/adguard/corelibs/logger/NativeLogger$Callback;)V

    .line 119
    .line 120
    .line 121
    return-void
.end method

.method public final e()Lo3/c;
    .locals 3

    .line 1
    iget-object v0, p0, Lh/k;->c:Ls3/d;

    .line 2
    .line 3
    invoke-interface {v0}, Lo3/a;->e()Lo3/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    const-string v2, "log"

    .line 11
    .line 12
    invoke-interface {v0, v2}, Lo3/c;->b(Ljava/lang/String;)Lo3/c;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v2, p0, Lh/k;->c:Ls3/d;

    .line 19
    .line 20
    invoke-interface {v2, v0}, Lo3/a;->r(Lo3/c;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    iget-object v2, p0, Lh/k;->c:Ls3/d;

    .line 27
    .line 28
    invoke-interface {v2, v0}, Lo3/a;->n(Lo3/c;)Lo3/c;

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object v2, p0, Lh/k;->c:Ls3/d;

    .line 32
    .line 33
    invoke-interface {v2, v0}, Lo3/a;->r(Lo3/c;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    move-object v1, v0

    .line 40
    :cond_1
    return-object v1
.end method

.method public final f(Lcom/adguard/android/storage/LogLevel;)V
    .locals 1

    .line 1
    const-string v0, "logLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lh/k$c;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-ne p1, v0, :cond_0

    .line 19
    .line 20
    sget-object p1, LF2/i;->Debug:LF2/i;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p1, Lm6/l;

    .line 24
    .line 25
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 26
    .line 27
    .line 28
    throw p1

    .line 29
    :cond_1
    sget-object p1, LF2/i;->Info:LF2/i;

    .line 30
    .line 31
    :goto_0
    invoke-virtual {p0, p1}, Lh/k;->b(LF2/i;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method
