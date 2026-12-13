.class public final LP0/d;
.super Ljava/lang/Object;
.source "DnsProxyWrapper.kt"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP0/d$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0010\u0008\n\u0002\u0008\u0011\u0018\u0000 ?2\u00020\u0001:\u0001@BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J/\u0010\u0014\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J+\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00160\u001b\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010$R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008!\u0010%R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'R\u0016\u0010\t\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008(\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u0010+R\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\u0017\u00104\u001a\u0002008\u0006\u00a2\u0006\u000c\n\u0004\u00081\u00102\u001a\u0004\u00081\u00103R\u0017\u00106\u001a\u0002008\u0006\u00a2\u0006\u000c\n\u0004\u00085\u00102\u001a\u0004\u0008,\u00103R\u0014\u00109\u001a\u00020\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R\u0016\u0010>\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008=\u0010)\u00a8\u0006A"
    }
    d2 = {
        "LP0/d;",
        "Ljava/io/Closeable;",
        "Landroid/content/Context;",
        "context",
        "Lw/b$d;",
        "paramsFromDnsFiltering",
        "LC0/c;",
        "outboundProxyConfig",
        "",
        "activeIPv6InterfaceExist",
        "LE/l;",
        "filteringLogManager",
        "LW0/d;",
        "statisticsManager",
        "Lcom/adguard/android/storage/RoutingMode;",
        "routingMode",
        "<init>",
        "(Landroid/content/Context;Lw/b$d;LC0/c;ZLE/l;LW0/d;Lcom/adguard/android/storage/RoutingMode;)V",
        "N",
        "()Z",
        "J",
        "(Lw/b$d;LC0/c;Lcom/adguard/android/storage/RoutingMode;Z)Z",
        "Lm6/E;",
        "close",
        "()V",
        "",
        "message",
        "Lkotlin/Function1;",
        "payload",
        "",
        "u",
        "([BLkotlin/jvm/functions/Function1;)Ljava/lang/Object;",
        "Lcom/adguard/dnslibs/proxy/DnsProxy;",
        "i",
        "()Lcom/adguard/dnslibs/proxy/DnsProxy;",
        "e",
        "Landroid/content/Context;",
        "Lw/b$d;",
        "j",
        "LC0/c;",
        "k",
        "Z",
        "l",
        "LE/l;",
        "m",
        "LW0/d;",
        "n",
        "Lcom/adguard/android/storage/RoutingMode;",
        "",
        "o",
        "I",
        "()I",
        "listenPort",
        "p",
        "blockEchListenerPort",
        "q",
        "Ljava/lang/Object;",
        "sync",
        "r",
        "Lcom/adguard/dnslibs/proxy/DnsProxy;",
        "dnsProxy",
        "s",
        "started",
        "t",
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
.field public static final t:LP0/d$a;

.field public static final u:LF2/n;


# instance fields
.field public final e:Landroid/content/Context;

.field public i:Lw/b$d;

.field public j:LC0/c;

.field public k:Z

.field public final l:LE/l;

.field public final m:LW0/d;

.field public n:Lcom/adguard/android/storage/RoutingMode;

.field public final o:I

.field public final p:I

.field public final q:Ljava/lang/Object;

.field public r:Lcom/adguard/dnslibs/proxy/DnsProxy;

.field public s:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LP0/d$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LP0/d$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LP0/d;->t:LP0/d$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, LP0/d;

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
    sput-object v0, LP0/d;->u:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lw/b$d;LC0/c;ZLE/l;LW0/d;Lcom/adguard/android/storage/RoutingMode;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "paramsFromDnsFiltering"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "filteringLogManager"

    .line 12
    .line 13
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string/jumbo v0, "statisticsManager"

    .line 17
    .line 18
    .line 19
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "routingMode"

    .line 23
    .line 24
    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, LP0/d;->e:Landroid/content/Context;

    .line 31
    .line 32
    iput-object p2, p0, LP0/d;->i:Lw/b$d;

    .line 33
    .line 34
    iput-object p3, p0, LP0/d;->j:LC0/c;

    .line 35
    .line 36
    iput-boolean p4, p0, LP0/d;->k:Z

    .line 37
    .line 38
    iput-object p5, p0, LP0/d;->l:LE/l;

    .line 39
    .line 40
    iput-object p6, p0, LP0/d;->m:LW0/d;

    .line 41
    .line 42
    iput-object p7, p0, LP0/d;->n:Lcom/adguard/android/storage/RoutingMode;

    .line 43
    .line 44
    sget-object p1, LQ2/a;->a:LQ2/a;

    .line 45
    .line 46
    invoke-virtual {p1}, LQ2/a;->b()I

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    iput p2, p0, LP0/d;->o:I

    .line 51
    .line 52
    invoke-virtual {p1}, LQ2/a;->b()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    iput p1, p0, LP0/d;->p:I

    .line 57
    .line 58
    new-instance p1, Ljava/lang/Object;

    .line 59
    .line 60
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 61
    .line 62
    .line 63
    iput-object p1, p0, LP0/d;->q:Ljava/lang/Object;

    .line 64
    .line 65
    return-void
.end method

.method public static final B(Lkotlin/jvm/functions/Function1;[B)V
    .locals 1

    .line 1
    const-string v0, "$payload"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic f(Lkotlin/jvm/functions/Function1;[B)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LP0/d;->B(Lkotlin/jvm/functions/Function1;[B)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final J(Lw/b$d;LC0/c;Lcom/adguard/android/storage/RoutingMode;Z)Z
    .locals 3

    .line 1
    const-string v0, "paramsFromDnsFiltering"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "routingMode"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LP0/d;->q:Ljava/lang/Object;

    .line 12
    .line 13
    monitor-enter v0

    .line 14
    :try_start_0
    sget-object v1, LP0/d;->u:LF2/n;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    .line 16
    :try_start_1
    const-string v2, "Request \'restart a DnsProxy\' received"

    .line 17
    .line 18
    invoke-interface {v1, v2}, LF2/n;->info(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, LP0/d;->i:Lw/b$d;

    .line 22
    .line 23
    iput-object p2, p0, LP0/d;->j:LC0/c;

    .line 24
    .line 25
    iput-object p3, p0, LP0/d;->n:Lcom/adguard/android/storage/RoutingMode;

    .line 26
    .line 27
    iput-boolean p4, p0, LP0/d;->k:Z

    .line 28
    .line 29
    iget-boolean p1, p0, LP0/d;->s:Z

    .line 30
    .line 31
    const/4 p2, 0x1

    .line 32
    if-nez p1, :cond_0

    .line 33
    .line 34
    const-string p1, "DnsProxy is not started, doing nothing"

    .line 35
    .line 36
    invoke-interface {v1, p1}, LF2/n;->info(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget-object p1, p0, LP0/d;->r:Lcom/adguard/dnslibs/proxy/DnsProxy;

    .line 43
    .line 44
    if-eqz p1, :cond_1

    .line 45
    .line 46
    invoke-static {p1}, LA2/f;->a(Ljava/io/Closeable;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    const/4 p1, 0x0

    .line 50
    iput-object p1, p0, LP0/d;->r:Lcom/adguard/dnslibs/proxy/DnsProxy;

    .line 51
    .line 52
    invoke-virtual {p0}, LP0/d;->i()Lcom/adguard/dnslibs/proxy/DnsProxy;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iput-object p1, p0, LP0/d;->r:Lcom/adguard/dnslibs/proxy/DnsProxy;

    .line 57
    .line 58
    const-string p1, "DnsProxy has been restarted"

    .line 59
    .line 60
    invoke-interface {v1, p1}, LF2/n;->info(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :goto_0
    :try_start_2
    const-string p2, "Failed to restart DnsProxy"

    .line 65
    .line 66
    invoke-interface {v1, p2, p1}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 67
    .line 68
    .line 69
    const/4 p2, 0x0

    .line 70
    :goto_1
    monitor-exit v0

    .line 71
    return p2

    .line 72
    :catchall_1
    move-exception p1

    .line 73
    monitor-exit v0

    .line 74
    throw p1
.end method

.method public final N()Z
    .locals 4

    .line 1
    iget-object v0, p0, LP0/d;->q:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, LP0/d;->u:LF2/n;

    .line 5
    .line 6
    const-string v2, "Request \'start a DnsProxy\' received"

    .line 7
    .line 8
    invoke-interface {v1, v2}, LF2/n;->info(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 9
    .line 10
    .line 11
    :try_start_1
    iget-boolean v2, p0, LP0/d;->s:Z

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    const-string v2, "DnsProxy is already started, do nothing"

    .line 17
    .line 18
    invoke-interface {v1, v2}, LF2/n;->info(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    goto :goto_2

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0}, LP0/d;->i()Lcom/adguard/dnslibs/proxy/DnsProxy;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iput-object v1, p0, LP0/d;->r:Lcom/adguard/dnslibs/proxy/DnsProxy;

    .line 29
    .line 30
    iput-boolean v3, p0, LP0/d;->s:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :goto_0
    :try_start_2
    sget-object v2, LP0/d;->u:LF2/n;

    .line 34
    .line 35
    const-string v3, "Failed to start DnsProxy"

    .line 36
    .line 37
    invoke-interface {v2, v3, v1}, LF2/n;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    :goto_1
    iget-boolean v3, p0, LP0/d;->s:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 41
    .line 42
    :goto_2
    monitor-exit v0

    .line 43
    return v3

    .line 44
    :catchall_1
    move-exception v1

    .line 45
    monitor-exit v0

    .line 46
    throw v1
.end method

.method public close()V
    .locals 3

    .line 1
    iget-object v0, p0, LP0/d;->q:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, LP0/d;->u:LF2/n;

    .line 5
    .line 6
    const-string v2, "Request \'stop a DnsProxy\' received"

    .line 7
    .line 8
    invoke-interface {v1, v2}, LF2/n;->info(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-boolean v2, p0, LP0/d;->s:Z

    .line 12
    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    const-string v2, "DnsProxy is stopped already"

    .line 16
    .line 17
    invoke-interface {v1, v2}, LF2/n;->info(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    const-string v2, "Stopping DnsProxy"

    .line 24
    .line 25
    invoke-interface {v1, v2}, LF2/n;->info(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    iput-boolean v2, p0, LP0/d;->s:Z

    .line 30
    .line 31
    iget-object v2, p0, LP0/d;->r:Lcom/adguard/dnslibs/proxy/DnsProxy;

    .line 32
    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    invoke-static {v2}, LA2/f;->a(Ljava/io/Closeable;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    const/4 v2, 0x0

    .line 39
    iput-object v2, p0, LP0/d;->r:Lcom/adguard/dnslibs/proxy/DnsProxy;

    .line 40
    .line 41
    const-string v2, "DnsProxy has been stopped"

    .line 42
    .line 43
    invoke-interface {v1, v2}, LF2/n;->info(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :goto_0
    sget-object v1, Lm6/E;->a:Lm6/E;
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
    throw v1
.end method

.method public final i()Lcom/adguard/dnslibs/proxy/DnsProxy;
    .locals 10

    .line 1
    sget-object v0, LP0/a;->a:LP0/a;

    .line 2
    .line 3
    iget-object v1, p0, LP0/d;->e:Landroid/content/Context;

    .line 4
    .line 5
    iget v2, p0, LP0/d;->o:I

    .line 6
    .line 7
    iget v3, p0, LP0/d;->p:I

    .line 8
    .line 9
    iget-object v4, p0, LP0/d;->i:Lw/b$d;

    .line 10
    .line 11
    iget-object v5, p0, LP0/d;->j:LC0/c;

    .line 12
    .line 13
    iget-boolean v6, p0, LP0/d;->k:Z

    .line 14
    .line 15
    iget-object v7, p0, LP0/d;->l:LE/l;

    .line 16
    .line 17
    iget-object v8, p0, LP0/d;->m:LW0/d;

    .line 18
    .line 19
    iget-object v9, p0, LP0/d;->n:Lcom/adguard/android/storage/RoutingMode;

    .line 20
    .line 21
    invoke-virtual/range {v0 .. v9}, LP0/a;->c(Landroid/content/Context;IILw/b$d;LC0/c;ZLE/l;LW0/d;Lcom/adguard/android/storage/RoutingMode;)Lcom/adguard/dnslibs/proxy/DnsProxy;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method public final m()I
    .locals 1

    .line 1
    iget v0, p0, LP0/d;->p:I

    .line 2
    .line 3
    return v0
.end method

.method public final o()I
    .locals 1

    .line 1
    iget v0, p0, LP0/d;->o:I

    .line 2
    .line 3
    return v0
.end method

.method public final u([BLkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Lkotlin/jvm/functions/Function1<",
            "-[B",
            "Lm6/E;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const-string v0, "message"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "payload"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LP0/d;->q:Ljava/lang/Object;

    .line 12
    .line 13
    monitor-enter v0

    .line 14
    :try_start_0
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 15
    .line 16
    sget-object v2, LP0/d;->u:LF2/n;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 17
    .line 18
    :try_start_1
    iget-object v3, p0, LP0/d;->r:Lcom/adguard/dnslibs/proxy/DnsProxy;

    .line 19
    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    new-instance v4, Lcom/adguard/dnslibs/proxy/DnsMessageInfo;

    .line 23
    .line 24
    invoke-direct {v4}, Lcom/adguard/dnslibs/proxy/DnsMessageInfo;-><init>()V

    .line 25
    .line 26
    .line 27
    const/4 v5, 0x1

    .line 28
    iput-boolean v5, v4, Lcom/adguard/dnslibs/proxy/DnsMessageInfo;->transparent:Z

    .line 29
    .line 30
    sget-object v5, Lm6/E;->a:Lm6/E;

    .line 31
    .line 32
    new-instance v5, LP0/c;

    .line 33
    .line 34
    invoke-direct {v5, p2}, LP0/c;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3, p1, v4, v5}, Lcom/adguard/dnslibs/proxy/DnsProxy;->handleMessageAsync([BLcom/adguard/dnslibs/proxy/DnsMessageInfo;Ljava/util/function/Consumer;)V

    .line 38
    .line 39
    .line 40
    sget-object p1, Lm6/E;->a:Lm6/E;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    .line 42
    :goto_0
    move-object v1, p1

    .line 43
    goto :goto_2

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    const/4 p1, 0x0

    .line 47
    goto :goto_0

    .line 48
    :goto_1
    :try_start_2
    const-string p2, "Failed to handle Dns message"

    .line 49
    .line 50
    invoke-interface {v2, p2, p1}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 51
    .line 52
    .line 53
    :goto_2
    monitor-exit v0

    .line 54
    return-object v1

    .line 55
    :catchall_1
    move-exception p1

    .line 56
    monitor-exit v0

    .line 57
    throw p1
.end method
