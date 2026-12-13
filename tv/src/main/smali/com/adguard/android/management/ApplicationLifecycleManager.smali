.class public final Lcom/adguard/android/management/ApplicationLifecycleManager;
.super Ljava/lang/Object;
.source "ApplicationLifecycleManager.kt"

# interfaces
.implements Landroidx/lifecycle/LifecycleObserver;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/management/ApplicationLifecycleManager$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\t\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0008H\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR*\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108F@BX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/adguard/android/management/ApplicationLifecycleManager;",
        "Landroidx/lifecycle/LifecycleObserver;",
        "Lp2/e;",
        "bus",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Lp2/e;Lp2/M;)V",
        "Lm6/E;",
        "onStop",
        "()V",
        "onStart",
        "e",
        "Lp2/e;",
        "i",
        "Lp2/M;",
        "",
        "value",
        "j",
        "Z",
        "a",
        "()Z",
        "b",
        "(Z)V",
        "foreground",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final e:Lp2/e;

.field public final i:Lp2/M;

.field public j:Z


# direct methods
.method public constructor <init>(Lp2/e;Lp2/M;)V
    .locals 1

    .line 1
    const-string v0, "bus"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "threading"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/adguard/android/management/ApplicationLifecycleManager;->e:Lp2/e;

    .line 16
    .line 17
    iput-object p2, p0, Lcom/adguard/android/management/ApplicationLifecycleManager;->i:Lp2/M;

    .line 18
    .line 19
    invoke-interface {p2}, Lp2/M;->a()Lp2/K;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    new-instance p2, Lcom/adguard/android/management/ApplicationLifecycleManager$a;

    .line 24
    .line 25
    invoke-direct {p2, p0}, Lcom/adguard/android/management/ApplicationLifecycleManager$a;-><init>(Lcom/adguard/android/management/ApplicationLifecycleManager;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p1, p2}, Lp2/L;->a(Lp2/K;LB6/a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/adguard/android/management/ApplicationLifecycleManager;->j:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    monitor-exit p0

    .line 8
    throw v0
.end method

.method public final b(Z)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-boolean p1, p0, Lcom/adguard/android/management/ApplicationLifecycleManager;->j:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/management/ApplicationLifecycleManager;->e:Lp2/e;

    .line 5
    .line 6
    new-instance v1, Lcom/adguard/android/management/ApplicationLifecycleManager$b;

    .line 7
    .line 8
    invoke-direct {v1, p1}, Lcom/adguard/android/management/ApplicationLifecycleManager$b;-><init>(Z)V

    .line 9
    .line 10
    .line 11
    const-class p1, Lcom/adguard/android/management/ApplicationLifecycleManager$b;

    .line 12
    .line 13
    invoke-static {p1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {v0, p1, v1}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    sget-object p1, Lm6/E;->a:Lm6/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    monitor-exit p0

    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    monitor-exit p0

    .line 26
    throw p1
.end method

.method public final onStart()V
    .locals 1
    .annotation runtime Landroidx/lifecycle/OnLifecycleEvent;
        value = .enum Landroidx/lifecycle/Lifecycle$Event;->ON_START:Landroidx/lifecycle/Lifecycle$Event;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/adguard/android/management/ApplicationLifecycleManager;->b(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final onStop()V
    .locals 1
    .annotation runtime Landroidx/lifecycle/OnLifecycleEvent;
        value = .enum Landroidx/lifecycle/Lifecycle$Event;->ON_STOP:Landroidx/lifecycle/Lifecycle$Event;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/adguard/android/management/ApplicationLifecycleManager;->b(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method
