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
        "Lm3/e;",
        "bus",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Lm3/e;Lm3/N;)V",
        "Le7/E;",
        "onStop",
        "()V",
        "onStart",
        "e",
        "Lm3/e;",
        "i",
        "Lm3/N;",
        "",
        "value",
        "j",
        "Z",
        "a",
        "()Z",
        "b",
        "(Z)V",
        "foreground",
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
.field public final e:Lm3/e;

.field public final i:Lm3/N;

.field public j:Z


# direct methods
.method public constructor <init>(Lm3/e;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "bus"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "threading"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/adguard/android/management/ApplicationLifecycleManager;->e:Lm3/e;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/adguard/android/management/ApplicationLifecycleManager;->i:Lm3/N;

    .line 17
    .line 18
    invoke-interface {p2}, Lm3/N;->a()Lm3/L;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance p2, Lcom/adguard/android/management/ApplicationLifecycleManager$a;

    .line 23
    .line 24
    invoke-direct {p2, p0}, Lcom/adguard/android/management/ApplicationLifecycleManager$a;-><init>(Lcom/adguard/android/management/ApplicationLifecycleManager;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p1, p2}, Lm3/M;->a(Lm3/L;Lt7/a;)V

    .line 28
    .line 29
    .line 30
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
    iget-object v0, p0, Lcom/adguard/android/management/ApplicationLifecycleManager;->e:Lm3/e;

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
    invoke-static {p1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {v0, p1, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    sget-object p1, Le7/E;->a:Le7/E;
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
