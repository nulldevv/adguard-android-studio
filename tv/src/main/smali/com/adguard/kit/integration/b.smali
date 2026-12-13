.class public final Lcom/adguard/kit/integration/b;
.super Ljava/lang/Object;
.source "MegazordConnection.kt"

# interfaces
.implements Landroid/content/ServiceConnection;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/kit/integration/b$a;,
        Lcom/adguard/kit/integration/b$b;,
        Lcom/adguard/kit/integration/b$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0015\u0018\u0000 42\u00020\u0001:\u0003#%\'B?\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fB/\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u000e\u0010\u0012J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J#\u0010\u001b\u001a\u00020\u001a2\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u001a2\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0013H\u0002\u00a2\u0006\u0004\u0008\u001f\u0010\u0015J\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0002\u00a2\u0006\u0004\u0008!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010&R\u001a\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010*R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010*R\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u00102\u00a8\u00065"
    }
    d2 = {
        "Lcom/adguard/kit/integration/b;",
        "Landroid/content/ServiceConnection;",
        "Landroid/content/Context;",
        "context",
        "Lp2/e;",
        "bus",
        "Lkotlin/Function0;",
        "Lcom/adguard/kit/integration/c;",
        "createListener",
        "Lp2/K;",
        "singleThreadToProvide",
        "singleThreadToConfigure",
        "Lp2/O;",
        "background",
        "<init>",
        "(Landroid/content/Context;Lp2/e;LB6/a;Lp2/K;Lp2/K;Lp2/O;)V",
        "Lp2/M;",
        "threading",
        "(Landroid/content/Context;Lp2/e;LB6/a;Lp2/M;)V",
        "Lcom/adguard/kit/integration/Megazord;",
        "m",
        "()Lcom/adguard/kit/integration/Megazord;",
        "Landroid/content/ComponentName;",
        "name",
        "Landroid/os/IBinder;",
        "service",
        "Lm6/E;",
        "onServiceConnected",
        "(Landroid/content/ComponentName;Landroid/os/IBinder;)V",
        "onServiceDisconnected",
        "(Landroid/content/ComponentName;)V",
        "l",
        "",
        "k",
        "()Ljava/lang/Boolean;",
        "a",
        "Landroid/content/Context;",
        "b",
        "Lp2/e;",
        "c",
        "LB6/a;",
        "d",
        "Lp2/K;",
        "e",
        "f",
        "Lp2/O;",
        "g",
        "Lcom/adguard/kit/integration/Megazord;",
        "megazord",
        "h",
        "Lcom/adguard/kit/integration/c;",
        "listener",
        "i",
        "android_apps_integration_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final i:Lcom/adguard/kit/integration/b$b;

.field public static final j:LF2/a;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lp2/e;

.field public final c:LB6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB6/a<",
            "Lcom/adguard/kit/integration/c;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lp2/K;

.field public final e:Lp2/K;

.field public final f:Lp2/O;

.field public g:Lcom/adguard/kit/integration/Megazord;

.field public h:Lcom/adguard/kit/integration/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/kit/integration/b$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/kit/integration/b$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/kit/integration/b;->i:Lcom/adguard/kit/integration/b$b;

    .line 8
    .line 9
    new-instance v0, LF2/a;

    .line 10
    .line 11
    sget-object v1, LF2/q;->a:LF2/q;

    .line 12
    .line 13
    const-class v2, Lcom/adguard/kit/integration/b;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LF2/a;-><init>(LF2/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/adguard/kit/integration/b;->j:LF2/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lp2/e;LB6/a;Lp2/K;Lp2/K;Lp2/O;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lp2/e;",
            "LB6/a<",
            "+",
            "Lcom/adguard/kit/integration/c;",
            ">;",
            "Lp2/K;",
            "Lp2/K;",
            "Lp2/O;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/adguard/kit/integration/b;->a:Landroid/content/Context;

    .line 3
    iput-object p2, p0, Lcom/adguard/kit/integration/b;->b:Lp2/e;

    .line 4
    iput-object p3, p0, Lcom/adguard/kit/integration/b;->c:LB6/a;

    .line 5
    iput-object p4, p0, Lcom/adguard/kit/integration/b;->d:Lp2/K;

    .line 6
    iput-object p5, p0, Lcom/adguard/kit/integration/b;->e:Lp2/K;

    .line 7
    iput-object p6, p0, Lcom/adguard/kit/integration/b;->f:Lp2/O;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lp2/e;LB6/a;Lp2/M;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lp2/e;",
            "LB6/a<",
            "+",
            "Lcom/adguard/kit/integration/c;",
            ">;",
            "Lp2/M;",
            ")V"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bus"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "createListener"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "threading"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    const-string v0, "megazord-connection-provide"

    invoke-interface {p4, v0}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    move-result-object v5

    .line 9
    const-string v0, "megazord-connection-configure"

    invoke-interface {p4, v0}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    move-result-object v6

    .line 10
    invoke-interface {p4}, Lp2/M;->getBackground()Lp2/O;

    move-result-object v7

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    .line 11
    invoke-direct/range {v1 .. v7}, Lcom/adguard/kit/integration/b;-><init>(Landroid/content/Context;Lp2/e;LB6/a;Lp2/K;Lp2/K;Lp2/O;)V

    return-void
.end method

.method public static final synthetic a(Lcom/adguard/kit/integration/b;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/kit/integration/b;->k()Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Lcom/adguard/kit/integration/b;)Lp2/O;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/kit/integration/b;->f:Lp2/O;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(Lcom/adguard/kit/integration/b;)Lp2/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/kit/integration/b;->b:Lp2/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(Lcom/adguard/kit/integration/b;)LB6/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/kit/integration/b;->c:LB6/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e()LF2/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/kit/integration/b;->j:LF2/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic f(Lcom/adguard/kit/integration/b;)Lcom/adguard/kit/integration/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/kit/integration/b;->h:Lcom/adguard/kit/integration/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(Lcom/adguard/kit/integration/b;)Lcom/adguard/kit/integration/Megazord;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/kit/integration/b;->g:Lcom/adguard/kit/integration/Megazord;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h(Lcom/adguard/kit/integration/b;)Lcom/adguard/kit/integration/Megazord;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/kit/integration/b;->l()Lcom/adguard/kit/integration/Megazord;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic i(Lcom/adguard/kit/integration/b;Lcom/adguard/kit/integration/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/kit/integration/b;->h:Lcom/adguard/kit/integration/c;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic j(Lcom/adguard/kit/integration/b;Lcom/adguard/kit/integration/Megazord;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/kit/integration/b;->g:Lcom/adguard/kit/integration/Megazord;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final k()Ljava/lang/Boolean;
    .locals 5

    .line 1
    sget-object v0, Lcom/adguard/kit/integration/b;->j:LF2/a;

    .line 2
    .line 3
    :try_start_0
    new-instance v1, Landroid/content/Intent;

    .line 4
    .line 5
    const-class v2, Lcom/adguard/kit/integration/Megazord;

    .line 6
    .line 7
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-interface {v2}, Lkotlin/reflect/KClass;->b()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance v2, Landroid/content/ComponentName;

    .line 19
    .line 20
    const-string v3, "com.adguard.vpn"

    .line 21
    .line 22
    const-string v4, "com.adguard.vpn.service.megazord.MegazordService"

    .line 23
    .line 24
    invoke-direct {v2, v3, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const-string v2, "setComponent(...)"

    .line 32
    .line 33
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, Lcom/adguard/kit/integration/b;->a:Landroid/content/Context;

    .line 37
    .line 38
    const/4 v3, 0x1

    .line 39
    invoke-virtual {v2, v1, p0, v3}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 44
    .line 45
    .line 46
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception v1

    .line 49
    const-string v2, "The error occurred while binding a connection to Megazord"

    .line 50
    .line 51
    invoke-interface {v0, v2, v1}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    const/4 v0, 0x0

    .line 55
    :goto_0
    return-object v0
.end method

.method public final l()Lcom/adguard/kit/integration/Megazord;
    .locals 2

    .line 1
    sget-object v0, Lcom/adguard/kit/integration/b;->j:LF2/a;

    .line 2
    .line 3
    const-string v1, "Request \'provide actual megazord synchronously\' received"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LF2/a;->info(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/adguard/kit/integration/b;->e:Lp2/K;

    .line 9
    .line 10
    new-instance v1, Lcom/adguard/kit/integration/b$f;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/adguard/kit/integration/b$f;-><init>(Lcom/adguard/kit/integration/b;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1}, Lp2/u;->a(Lp2/K;LB6/a;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ly4/b;

    .line 20
    .line 21
    invoke-virtual {v0}, Ly4/b;->a()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/adguard/kit/integration/Megazord;

    .line 26
    .line 27
    return-object v0
.end method

.method public final m()Lcom/adguard/kit/integration/Megazord;
    .locals 2

    .line 1
    sget-object v0, Lcom/adguard/kit/integration/b;->j:LF2/a;

    .line 2
    .line 3
    const-string v1, "Request \'provide Megazord synchronously\' received"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LF2/a;->info(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/adguard/kit/integration/b;->d:Lp2/K;

    .line 9
    .line 10
    new-instance v1, Lcom/adguard/kit/integration/b$g;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/adguard/kit/integration/b$g;-><init>(Lcom/adguard/kit/integration/b;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1}, Lp2/u;->a(Lp2/K;LB6/a;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ly4/b;

    .line 20
    .line 21
    invoke-virtual {v0}, Ly4/b;->a()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/adguard/kit/integration/Megazord;

    .line 26
    .line 27
    return-object v0
.end method

.method public onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/adguard/kit/integration/b;->j:LF2/a;

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v3, "Request \'react to service connected\' received, name: "

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string p1, "; service is null: "

    .line 22
    .line 23
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v0, p1}, LF2/a;->info(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/adguard/kit/integration/b;->e:Lp2/K;

    .line 37
    .line 38
    new-instance v0, Lcom/adguard/kit/integration/b$d;

    .line 39
    .line 40
    invoke-direct {v0, p2, p0}, Lcom/adguard/kit/integration/b$d;-><init>(Landroid/os/IBinder;Lcom/adguard/kit/integration/b;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p1, v0}, Lp2/O;->a(LB6/a;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/kit/integration/b;->j:LF2/a;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Request \'react to service disconnected\' received, name: "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v0, p1}, LF2/a;->info(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/adguard/kit/integration/b;->e:Lp2/K;

    .line 24
    .line 25
    new-instance v0, Lcom/adguard/kit/integration/b$e;

    .line 26
    .line 27
    invoke-direct {v0, p0}, Lcom/adguard/kit/integration/b$e;-><init>(Lcom/adguard/kit/integration/b;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p1, v0}, Lp2/O;->a(LB6/a;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
