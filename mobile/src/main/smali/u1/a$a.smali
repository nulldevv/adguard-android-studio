.class public final Lu1/a$a;
.super Ljava/lang/Object;
.source "CloseSystemDialogsReceiver.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lu1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lu1/a$a$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\r\u0010#R\u0016\u0010\'\u001a\u00020%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010&\u00a8\u0006("
    }
    d2 = {
        "Lu1/a$a;",
        "",
        "Landroid/content/Context;",
        "context",
        "LZ0/a;",
        "samsungPayManager",
        "Lm3/e;",
        "bus",
        "<init>",
        "(Landroid/content/Context;LZ0/a;Lm3/e;)V",
        "LT0/i;",
        "info",
        "Le7/E;",
        "e",
        "(LT0/i;)V",
        "Le4/b;",
        "event",
        "f",
        "(Le4/b;)V",
        "Lu1/d$b;",
        "d",
        "(Lu1/d$b;)V",
        "h",
        "()V",
        "i",
        "g",
        "a",
        "Landroid/content/Context;",
        "b",
        "LZ0/a;",
        "c",
        "Lm3/e;",
        "Ljava/lang/Object;",
        "receiverSync",
        "Lu1/a;",
        "Lu1/a;",
        "closeSystemDialogsReceiver",
        "",
        "Z",
        "protectionStarted",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LZ0/a;

.field public final c:Lm3/e;

.field public final d:Ljava/lang/Object;

.field public e:Lu1/a;

.field public f:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;LZ0/a;Lm3/e;)V
    .locals 6

    .line 1
    const-string v2, "context"

    .line 2
    .line 3
    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v2, "samsungPayManager"

    .line 7
    .line 8
    invoke-static {p2, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v2, "bus"

    .line 12
    .line 13
    invoke-static {p3, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lu1/a$a;->a:Landroid/content/Context;

    .line 20
    .line 21
    iput-object p2, p0, Lu1/a$a;->b:LZ0/a;

    .line 22
    .line 23
    iput-object p3, p0, Lu1/a$a;->c:Lm3/e;

    .line 24
    .line 25
    new-instance v5, Lu1/a$a$a;

    .line 26
    .line 27
    invoke-direct {v5, p0}, Lu1/a$a$a;-><init>(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    const-class v0, LT0/i;

    .line 31
    .line 32
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const/4 v2, 0x0

    .line 37
    const/4 v3, 0x0

    .line 38
    const/4 v4, 0x1

    .line 39
    move-object v0, p3

    .line 40
    invoke-interface/range {v0 .. v5}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 41
    .line 42
    .line 43
    new-instance v5, Lu1/a$a$b;

    .line 44
    .line 45
    invoke-direct {v5, p0}, Lu1/a$a$b;-><init>(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    const-class v0, Le4/b;

    .line 49
    .line 50
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    move-object v0, p3

    .line 55
    invoke-interface/range {v0 .. v5}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 56
    .line 57
    .line 58
    new-instance v5, Lu1/a$a$c;

    .line 59
    .line 60
    invoke-direct {v5, p0}, Lu1/a$a$c;-><init>(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    const-class v0, Lu1/d$b;

    .line 64
    .line 65
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    move-object v0, p3

    .line 70
    invoke-interface/range {v0 .. v5}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 71
    .line 72
    .line 73
    new-instance v0, Ljava/lang/Object;

    .line 74
    .line 75
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 76
    .line 77
    .line 78
    iput-object v0, p0, Lu1/a$a;->d:Ljava/lang/Object;

    .line 79
    .line 80
    return-void
.end method

.method public static final synthetic a(Lu1/a$a;Lu1/d$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lu1/a$a;->d(Lu1/d$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic b(Lu1/a$a;LT0/i;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lu1/a$a;->e(LT0/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic c(Lu1/a$a;Le4/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lu1/a$a;->f(Le4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final d(Lu1/d$b;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lu1/d$b;->a()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "android.intent.action.PACKAGE_ADDED"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lu1/d$b;->a()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "android.intent.action.PACKAGE_FULLY_REMOVED"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    sget-object v0, LZ0/a;->a:LZ0/a$a;

    .line 27
    .line 28
    invoke-virtual {v0}, LZ0/a$a;->a()Ljava/util/Set;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p1}, Lu1/d$b;->c()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_1

    .line 41
    .line 42
    return-void

    .line 43
    :cond_1
    iget-object p1, p0, Lu1/a$a;->d:Ljava/lang/Object;

    .line 44
    .line 45
    monitor-enter p1

    .line 46
    :try_start_0
    invoke-virtual {p0}, Lu1/a$a;->h()V

    .line 47
    .line 48
    .line 49
    sget-object v0, Le7/E;->a:Le7/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    monitor-exit p1

    .line 52
    return-void

    .line 53
    :catchall_0
    move-exception v0

    .line 54
    monitor-exit p1

    .line 55
    throw v0
.end method

.method public final e(LT0/i;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lu1/a$a;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p1}, LT0/i;->f()LT0/i$d;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    sget-object v1, Lu1/a$a$d;->a:[I

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    aget p1, v1, p1

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    if-eq p1, v1, :cond_1

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    if-eq p1, v2, :cond_2

    .line 21
    .line 22
    const/4 v1, 0x3

    .line 23
    if-eq p1, v1, :cond_3

    .line 24
    .line 25
    const/4 v1, 0x4

    .line 26
    if-eq p1, v1, :cond_3

    .line 27
    .line 28
    const/4 v1, 0x5

    .line 29
    if-ne p1, v1, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance p1, Le7/l;

    .line 33
    .line 34
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 v1, 0x0

    .line 41
    :cond_2
    iput-boolean v1, p0, Lu1/a$a;->f:Z

    .line 42
    .line 43
    invoke-virtual {p0}, Lu1/a$a;->h()V

    .line 44
    .line 45
    .line 46
    :cond_3
    :goto_0
    sget-object p1, Le7/E;->a:Le7/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    monitor-exit v0

    .line 49
    return-void

    .line 50
    :goto_1
    monitor-exit v0

    .line 51
    throw p1
.end method

.method public final f(Le4/b;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Le4/b;->a()Le4/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    instance-of v0, p1, Lz1/p;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p1, Lz1/p;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    sget-object v0, Lz1/p;->EnableSamsungPayDetection:Lz1/p;

    .line 14
    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    iget-object p1, p0, Lu1/a$a;->d:Ljava/lang/Object;

    .line 19
    .line 20
    monitor-enter p1

    .line 21
    :try_start_0
    invoke-virtual {p0}, Lu1/a$a;->h()V

    .line 22
    .line 23
    .line 24
    sget-object v0, Le7/E;->a:Le7/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    monitor-exit p1

    .line 27
    return-void

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    monitor-exit p1

    .line 30
    throw v0
.end method

.method public final g()V
    .locals 4

    .line 1
    iget-object v0, p0, Lu1/a$a;->e:Lu1/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lu1/a;->a()LC3/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "CloseSystemDialogsReceiver has been registered earlier"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lu1/a$a;->a:Landroid/content/Context;

    .line 16
    .line 17
    new-instance v1, Lu1/a;

    .line 18
    .line 19
    iget-object v2, p0, Lu1/a$a;->c:Lm3/e;

    .line 20
    .line 21
    invoke-direct {v1, v2}, Lu1/a;-><init>(Lm3/e;)V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, Lu1/a$a;->e:Lu1/a;

    .line 25
    .line 26
    new-instance v2, Landroid/content/IntentFilter;

    .line 27
    .line 28
    invoke-direct {v2}, Landroid/content/IntentFilter;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v3, "android.intent.action.CLOSE_SYSTEM_DIALOGS"

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    sget-object v3, Le7/E;->a:Le7/E;

    .line 37
    .line 38
    const/4 v3, 0x1

    .line 39
    invoke-static {v0, v1, v2, v3}, Ly3/i;->a(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Z)V

    .line 40
    .line 41
    .line 42
    invoke-static {}, Lu1/a;->a()LC3/a;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-string v1, "CloseSystemDialogsReceiver has been registered"

    .line 47
    .line 48
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final h()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lu1/a$a;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lu1/a$a;->b:LZ0/a;

    .line 6
    .line 7
    invoke-interface {v0}, LZ0/a;->B0()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lu1/a$a;->b:LZ0/a;

    .line 14
    .line 15
    invoke-interface {v0}, LZ0/a;->Y7()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lu1/a$a;->g()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p0}, Lu1/a$a;->i()V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public final i()V
    .locals 2

    .line 1
    iget-object v0, p0, Lu1/a$a;->e:Lu1/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lu1/a;->a()LC3/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "CloseSystemDialogsReceiver has been unregistered earlier"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v1, p0, Lu1/a$a;->a:Landroid/content/Context;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, Lu1/a$a;->e:Lu1/a;

    .line 22
    .line 23
    invoke-static {}, Lu1/a;->a()LC3/a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "CloseSystemDialogsReceiver has been unregistered"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
