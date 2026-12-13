.class public final Lcom/adguard/android/management/filtering/c;
.super Ljava/lang/Object;
.source "InitialSafeBrowsingUpdateAssistantImpl.kt"

# interfaces
.implements LB/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/management/filtering/c$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 +2\u00020\u0001:\u0001\u001bB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#R$\u0010*\u001a\u0012\u0012\u0004\u0012\u00020&0%j\u0008\u0012\u0004\u0012\u00020&`\'8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010)\u00a8\u0006,"
    }
    d2 = {
        "Lcom/adguard/android/management/filtering/c;",
        "LB/d;",
        "Le1/d;",
        "updateManager",
        "Lp2/e;",
        "bus",
        "LU0/a;",
        "settingsManager",
        "Lp2/M;",
        "threading",
        "",
        "retryOnFailure",
        "<init>",
        "(Le1/d;Lp2/e;LU0/a;Lp2/M;Z)V",
        "LI2/g;",
        "state",
        "Lm6/E;",
        "i",
        "(LI2/g;)V",
        "LP2/d;",
        "updateState",
        "Ljava/util/concurrent/CountDownLatch;",
        "latch",
        "h",
        "(LP2/d;Ljava/util/concurrent/CountDownLatch;)V",
        "a",
        "Le1/d;",
        "b",
        "Lp2/e;",
        "c",
        "LU0/a;",
        "d",
        "Z",
        "Lp2/K;",
        "e",
        "Lp2/K;",
        "singleThread",
        "Ljava/util/ArrayList;",
        "Ls2/a;",
        "Lkotlin/collections/ArrayList;",
        "f",
        "Ljava/util/ArrayList;",
        "subscriptions",
        "g",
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
.field public static final g:Lcom/adguard/android/management/filtering/c$b;

.field public static final h:LF2/n;


# instance fields
.field public final a:Le1/d;

.field public final b:Lp2/e;

.field public final c:LU0/a;

.field public final d:Z

.field public final e:Lp2/K;

.field public final f:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ls2/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/management/filtering/c$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/management/filtering/c$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/management/filtering/c;->g:Lcom/adguard/android/management/filtering/c$b;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, LB/d;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/adguard/android/management/filtering/c;->h:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Le1/d;Lp2/e;LU0/a;Lp2/M;Z)V
    .locals 6

    const-string/jumbo v0, "updateManager"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bus"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "settingsManager"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "threading"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/adguard/android/management/filtering/c;->a:Le1/d;

    .line 3
    iput-object p2, p0, Lcom/adguard/android/management/filtering/c;->b:Lp2/e;

    .line 4
    iput-object p3, p0, Lcom/adguard/android/management/filtering/c;->c:LU0/a;

    .line 5
    iput-boolean p5, p0, Lcom/adguard/android/management/filtering/c;->d:Z

    .line 6
    const-string p1, "initial-sb-update"

    invoke-interface {p4, p1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    move-result-object p1

    iput-object p1, p0, Lcom/adguard/android/management/filtering/c;->e:Lp2/K;

    .line 7
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/adguard/android/management/filtering/c;->f:Ljava/util/ArrayList;

    .line 8
    new-instance v5, Lcom/adguard/android/management/filtering/c$a;

    invoke-direct {v5, p0}, Lcom/adguard/android/management/filtering/c$a;-><init>(Ljava/lang/Object;)V

    .line 9
    const-class p3, LI2/g;

    invoke-static {p3}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v4, 0x1

    move-object v0, p2

    invoke-interface/range {v0 .. v5}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    move-result-object p2

    .line 10
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 11
    sget-object p1, Lcom/adguard/android/management/filtering/c;->h:LF2/n;

    const-string p2, "InitialSafeBrowsingUpdateAssistant is initialized"

    invoke-interface {p1, p2}, LF2/n;->info(Ljava/lang/String;)V

    return-void
.end method

.method public synthetic constructor <init>(Le1/d;Lp2/e;LU0/a;Lp2/M;ZILkotlin/jvm/internal/h;)V
    .locals 6

    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_0

    const/4 p5, 0x0

    :cond_0
    move v5, p5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/management/filtering/c;-><init>(Le1/d;Lp2/e;LU0/a;Lp2/M;Z)V

    return-void
.end method

.method public static final synthetic a(Lcom/adguard/android/management/filtering/c;)Lp2/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/management/filtering/c;->b:Lp2/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b()LF2/n;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/management/filtering/c;->h:LF2/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic c(Lcom/adguard/android/management/filtering/c;)LU0/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/management/filtering/c;->c:LU0/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(Lcom/adguard/android/management/filtering/c;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/management/filtering/c;->f:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(Lcom/adguard/android/management/filtering/c;)Le1/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/management/filtering/c;->a:Le1/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(Lcom/adguard/android/management/filtering/c;LP2/d;Ljava/util/concurrent/CountDownLatch;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/management/filtering/c;->h(LP2/d;Ljava/util/concurrent/CountDownLatch;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic g(Lcom/adguard/android/management/filtering/c;LI2/g;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/management/filtering/c;->i(LI2/g;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final h(LP2/d;Ljava/util/concurrent/CountDownLatch;)V
    .locals 7

    .line 1
    instance-of v0, p1, Lcom/adguard/android/management/filtering/a$f;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lcom/adguard/android/management/filtering/a$f;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v0, v1

    .line 11
    :goto_0
    const/4 v2, 0x2

    .line 12
    const/4 v3, 0x0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    sget-object v0, Lcom/adguard/android/management/filtering/c;->h:LF2/n;

    .line 16
    .line 17
    new-instance v4, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v5, "An unexpected state \'"

    .line 23
    .line 24
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p1, "\' was received"

    .line 31
    .line 32
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-interface {v0, p1}, LF2/n;->debug(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/adguard/android/management/filtering/c;->b:Lp2/e;

    .line 46
    .line 47
    iget-object p2, p0, Lcom/adguard/android/management/filtering/c;->f:Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-static {p1, p2, v3, v2, v1}, Lp2/e$a;->b(Lp2/e;Ljava/util/List;ZILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    sget-object p1, Lcom/adguard/android/management/filtering/a$f$b;->a:Lcom/adguard/android/management/filtering/a$f$b;

    .line 54
    .line 55
    invoke-static {v0, p1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_2

    .line 60
    .line 61
    sget-object p1, Lcom/adguard/android/management/filtering/c;->h:LF2/n;

    .line 62
    .line 63
    const-string p2, "SafeBrowsing BD update is in progress"

    .line 64
    .line 65
    invoke-interface {p1, p2}, LF2/n;->debug(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    instance-of p1, v0, Lcom/adguard/android/management/filtering/a$f$a;

    .line 70
    .line 71
    if-eqz p1, :cond_5

    .line 72
    .line 73
    sget-object p1, Lcom/adguard/android/management/filtering/c;->h:LF2/n;

    .line 74
    .line 75
    check-cast v0, Lcom/adguard/android/management/filtering/a$f$a;

    .line 76
    .line 77
    invoke-virtual {v0}, Lcom/adguard/android/management/filtering/a$f$a;->a()Lcom/adguard/android/management/filtering/a$e;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    new-instance v5, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    const-string v6, "SafeBrowsing BD update finished with state: \'"

    .line 87
    .line 88
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    const-string v4, "\'"

    .line 95
    .line 96
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    invoke-interface {p1, v4}, LF2/n;->debug(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0}, Lcom/adguard/android/management/filtering/a$f$a;->a()Lcom/adguard/android/management/filtering/a$e;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    sget-object v0, Lcom/adguard/android/management/filtering/a$e$a;->a:Lcom/adguard/android/management/filtering/a$e$a;

    .line 111
    .line 112
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    xor-int/lit8 p1, p1, 0x1

    .line 117
    .line 118
    if-nez p1, :cond_3

    .line 119
    .line 120
    iget-boolean p1, p0, Lcom/adguard/android/management/filtering/c;->d:Z

    .line 121
    .line 122
    if-nez p1, :cond_4

    .line 123
    .line 124
    :cond_3
    iget-object p1, p0, Lcom/adguard/android/management/filtering/c;->b:Lp2/e;

    .line 125
    .line 126
    iget-object v0, p0, Lcom/adguard/android/management/filtering/c;->f:Ljava/util/ArrayList;

    .line 127
    .line 128
    invoke-static {p1, v0, v3, v2, v1}, Lp2/e$a;->b(Lp2/e;Ljava/util/List;ZILjava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    :cond_4
    invoke-virtual {p2}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 132
    .line 133
    .line 134
    :cond_5
    return-void
.end method

.method public final i(LI2/g;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/c;->e:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/management/filtering/c$c;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0}, Lcom/adguard/android/management/filtering/c$c;-><init>(LI2/g;Lcom/adguard/android/management/filtering/c;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
