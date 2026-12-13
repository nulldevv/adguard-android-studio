.class public final Lcom/adguard/android/service/AdguardTileService;
.super Landroid/service/quicksettings/TileService;
.source "AdguardTileService.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/service/AdguardTileService$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u0003J\u000f\u0010\u000c\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\u0003J\u000f\u0010\r\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0003R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/adguard/android/service/AdguardTileService;",
        "Landroid/service/quicksettings/TileService;",
        "<init>",
        "()V",
        "Landroid/content/Intent;",
        "intent",
        "Landroid/os/IBinder;",
        "onBind",
        "(Landroid/content/Intent;)Landroid/os/IBinder;",
        "Le7/E;",
        "onCreate",
        "onDestroy",
        "onTileAdded",
        "onTileRemoved",
        "onStartListening",
        "onStopListening",
        "onClick",
        "Lx1/b;",
        "e",
        "Le7/g;",
        "b",
        "()Lx1/b;",
        "coordinator",
        "i",
        "a",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final i:Lcom/adguard/android/service/AdguardTileService$a;

.field public static final j:LC3/n;


# instance fields
.field public final e:Le7/g;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/service/AdguardTileService$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/service/AdguardTileService$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/service/AdguardTileService;->i:Lcom/adguard/android/service/AdguardTileService$a;

    .line 8
    .line 9
    new-instance v0, LC3/a;

    .line 10
    .line 11
    sget-object v1, LC3/q;->a:LC3/q;

    .line 12
    .line 13
    const-class v2, Lcom/adguard/android/service/AdguardTileService;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LC3/a;-><init>(LC3/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/adguard/android/service/AdguardTileService;->j:LC3/n;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/service/quicksettings/TileService;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/service/AdguardTileService$b;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/service/AdguardTileService$b;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/service/AdguardTileService;->e:Le7/g;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/service/AdguardTileService;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/adguard/android/service/AdguardTileService;->c(Lcom/adguard/android/service/AdguardTileService;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/service/AdguardTileService;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/adguard/android/service/AdguardTileService;->b()Lx1/b;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lx1/b;->n()V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final b()Lx1/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/AdguardTileService;->e:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lx1/b;

    .line 8
    .line 9
    return-object v0
.end method

.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    .line 1
    :try_start_0
    invoke-super {p0, p1}, Landroid/service/quicksettings/TileService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;

    .line 2
    .line 3
    .line 4
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    goto :goto_0

    .line 6
    :catchall_0
    const/4 p1, 0x0

    .line 7
    :goto_0
    return-object p1
.end method

.method public onClick()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/service/quicksettings/TileService;->isLocked()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lw1/a;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lw1/a;-><init>(Lcom/adguard/android/service/AdguardTileService;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/service/quicksettings/TileService;->unlockAndRun(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/adguard/android/service/AdguardTileService;->b()Lx1/b;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lx1/b;->n()V

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method

.method public onCreate()V
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/android/service/AdguardTileService;->j:LC3/n;

    .line 2
    .line 3
    const-string v1, "Adguard tile is creating..."

    .line 4
    .line 5
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 9
    .line 10
    .line 11
    sget-object v0, LW3/f;->a:LW3/f;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v2, "getApplicationContext(...)"

    .line 18
    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v1}, LG2/c;->a(Landroid/content/Context;)LW3/e;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, LW3/f;->g(LW3/e;)Lm3/s;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/adguard/android/service/AdguardTileService;->b()Lx1/b;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, p0}, Lx1/b;->q(Lcom/adguard/android/service/AdguardTileService;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    sget-object v0, Lcom/adguard/android/service/AdguardTileService;->j:LC3/n;

    .line 2
    .line 3
    const-string v1, "Adguard tile is destroying..."

    .line 4
    .line 5
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/adguard/android/service/AdguardTileService;->b()Lx1/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lx1/b;->r()V

    .line 13
    .line 14
    .line 15
    invoke-super {p0}, Landroid/service/quicksettings/TileService;->onDestroy()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onStartListening()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/AdguardTileService;->b()Lx1/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lx1/b;->s()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onStopListening()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/AdguardTileService;->b()Lx1/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lx1/b;->t()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onTileAdded()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/AdguardTileService;->b()Lx1/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lx1/b;->u()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onTileRemoved()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/AdguardTileService;->b()Lx1/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lx1/b;->v()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
