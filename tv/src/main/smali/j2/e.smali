.class public final Lj2/e;
.super Landroid/content/BroadcastReceiver;
.source "IntegrationReceiver.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lj2/e$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u0000 \u00162\u00020\u0001:\u0001\u0012B\u0019\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007B\u0019\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0006\u0010\nJ#\u0010\u0010\u001a\u00020\u000f2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "Lj2/e;",
        "Landroid/content/BroadcastReceiver;",
        "Lp2/e;",
        "bus",
        "Lp2/K;",
        "singleThread",
        "<init>",
        "(Lp2/e;Lp2/K;)V",
        "Lp2/M;",
        "threading",
        "(Lp2/e;Lp2/M;)V",
        "Landroid/content/Context;",
        "context",
        "Landroid/content/Intent;",
        "intent",
        "Lm6/E;",
        "onReceive",
        "(Landroid/content/Context;Landroid/content/Intent;)V",
        "a",
        "Lp2/e;",
        "b",
        "Lp2/K;",
        "c",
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
.field public static final c:Lj2/e$a;

.field public static final d:LF2/a;


# instance fields
.field public final a:Lp2/e;

.field public final b:Lp2/K;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lj2/e$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lj2/e$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lj2/e;->c:Lj2/e$a;

    .line 8
    .line 9
    new-instance v0, LF2/a;

    .line 10
    .line 11
    sget-object v1, LF2/q;->a:LF2/q;

    .line 12
    .line 13
    const-class v2, Lj2/e;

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
    sput-object v0, Lj2/e;->d:LF2/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Lp2/e;Lp2/K;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    iput-object p1, p0, Lj2/e;->a:Lp2/e;

    .line 3
    iput-object p2, p0, Lj2/e;->b:Lp2/K;

    return-void
.end method

.method public constructor <init>(Lp2/e;Lp2/M;)V
    .locals 1

    const-string v0, "bus"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "threading"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "integration-sync-receiver"

    invoke-interface {p2, v0}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lj2/e;-><init>(Lp2/e;Lp2/K;)V

    return-void
.end method

.method public static final synthetic a(Lj2/e;)Lp2/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lj2/e;->a:Lp2/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b()LF2/a;
    .locals 1

    .line 1
    sget-object v0, Lj2/e;->d:LF2/a;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 3

    .line 1
    sget-object v0, Lj2/e;->d:LF2/a;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Intent received: ["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v2, "]"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, LF2/a;->info(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lj2/e;->b:Lp2/K;

    .line 29
    .line 30
    new-instance v1, Lj2/e$b;

    .line 31
    .line 32
    invoke-direct {v1, p1, p2, p0}, Lj2/e$b;-><init>(Landroid/content/Context;Landroid/content/Intent;Lj2/e;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
