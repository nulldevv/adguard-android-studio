.class public Lcom/adguard/android/AdguardApplication;
.super Landroid/app/Application;
.source "AdguardApplication.kt"

# interfaces
.implements Landroidx/lifecycle/LifecycleEventObserver;
.implements LL3/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/AdguardApplication$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0016\u0018\u0000 \u001f2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001 B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0003\u00a2\u0006\u0004\u0008\u0007\u0010\u0005J\u000f\u0010\u0008\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\u0005J\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001e\u00a8\u0006!"
    }
    d2 = {
        "Lcom/adguard/android/AdguardApplication;",
        "Landroid/app/Application;",
        "Landroidx/lifecycle/LifecycleEventObserver;",
        "LL3/d;",
        "<init>",
        "()V",
        "Le7/E;",
        "logLastExitReason",
        "onCreate",
        "Landroidx/lifecycle/LifecycleOwner;",
        "source",
        "Landroidx/lifecycle/Lifecycle$Event;",
        "event",
        "onStateChanged",
        "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V",
        "Lm3/N;",
        "threading",
        "Lm3/N;",
        "getThreading",
        "()Lm3/N;",
        "LW3/e;",
        "respawnConfigurator",
        "LW3/e;",
        "getRespawnConfigurator",
        "()LW3/e;",
        "Lcom/adguard/mobile/multikit/common/telemetry/a;",
        "telemetryAssistant",
        "Lcom/adguard/mobile/multikit/common/telemetry/a;",
        "Lm3/L;",
        "singleThread",
        "Lm3/L;",
        "Companion",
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
.field public static final Companion:Lcom/adguard/android/AdguardApplication$a;

.field private static final LOG:LC3/a;

.field private static context:Landroid/content/Context;
    .annotation build Landroidx/annotation/Keep;
    .end annotation
.end field


# instance fields
.field private final respawnConfigurator:LW3/e;

.field private final singleThread:Lm3/L;

.field private final telemetryAssistant:Lcom/adguard/mobile/multikit/common/telemetry/a;

.field private final threading:Lm3/N;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/AdguardApplication$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/AdguardApplication$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/AdguardApplication;->Companion:Lcom/adguard/android/AdguardApplication$a;

    .line 8
    .line 9
    new-instance v0, LC3/a;

    .line 10
    .line 11
    sget-object v1, LC3/q;->a:LC3/q;

    .line 12
    .line 13
    const-class v2, Lcom/adguard/android/AdguardApplication;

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
    sput-object v0, Lcom/adguard/android/AdguardApplication;->LOG:LC3/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>()V
    .locals 8

    .line 1
    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Le/a;->a()Lm3/m;

    .line 5
    .line 6
    .line 7
    move-result-object v6

    .line 8
    iput-object v6, p0, Lcom/adguard/android/AdguardApplication;->threading:Lm3/N;

    .line 9
    .line 10
    new-instance v7, Lv1/d;

    .line 11
    .line 12
    const/4 v4, 0x4

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    move-object v0, v7

    .line 16
    move-object v1, p0

    .line 17
    move-object v2, v6

    .line 18
    invoke-direct/range {v0 .. v5}, Lv1/d;-><init>(Landroid/content/Context;Lm3/N;Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    .line 19
    .line 20
    .line 21
    iput-object v7, p0, Lcom/adguard/android/AdguardApplication;->respawnConfigurator:LW3/e;

    .line 22
    .line 23
    new-instance v0, Lcom/adguard/mobile/multikit/common/telemetry/a;

    .line 24
    .line 25
    invoke-direct {v0}, Lcom/adguard/mobile/multikit/common/telemetry/a;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/adguard/android/AdguardApplication;->telemetryAssistant:Lcom/adguard/mobile/multikit/common/telemetry/a;

    .line 29
    .line 30
    const-string v0, "adguard-application"

    .line 31
    .line 32
    invoke-interface {v6, v0}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, Lcom/adguard/android/AdguardApplication;->singleThread:Lm3/L;

    .line 37
    .line 38
    return-void
.end method

.method public static final synthetic access$getContext$cp()Landroid/content/Context;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/AdguardApplication;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getLOG$cp()LC3/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/AdguardApplication;->LOG:LC3/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getTelemetryAssistant$p(Lcom/adguard/android/AdguardApplication;)Lcom/adguard/mobile/multikit/common/telemetry/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/AdguardApplication;->telemetryAssistant:Lcom/adguard/mobile/multikit/common/telemetry/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final getContext()Landroid/content/Context;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/AdguardApplication;->Companion:Lcom/adguard/android/AdguardApplication$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/adguard/android/AdguardApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private final logLastExitReason()V
    .locals 4
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1e
    .end annotation

    .line 1
    const-class v0, Landroid/app/ActivityManager;

    .line 2
    .line 3
    invoke-static {p0, v0}, Landroidx/core/content/ContextCompat;->getSystemService(Landroid/content/Context;Ljava/lang/Class;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/app/ActivityManager;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x1

    .line 17
    invoke-static {v0, v1, v2, v3}, Landroidx/work/impl/utils/a;->a(Landroid/app/ActivityManager;Ljava/lang/String;II)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-static {v0}, Lf7/q;->n0(Ljava/util/List;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Landroidx/work/impl/utils/b;->a(Ljava/lang/Object;)Landroid/app/ApplicationExitInfo;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    sget-object v1, Lcom/adguard/android/AdguardApplication;->LOG:LC3/a;

    .line 34
    .line 35
    new-instance v2, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v3, "Information about an application process\'s last death: "

    .line 41
    .line 42
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v1, v0}, LC3/a;->info(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    sget-object v0, Lcom/adguard/android/AdguardApplication;->LOG:LC3/a;

    .line 57
    .line 58
    const-string v1, "Failed to get information about an application process\'s last death"

    .line 59
    .line 60
    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    :goto_0
    return-void
.end method


# virtual methods
.method public getRespawnConfigurator()LW3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/AdguardApplication;->respawnConfigurator:LW3/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getThreading()Lm3/N;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/AdguardApplication;->threading:Lm3/N;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWorkManagerConfiguration()Landroidx/work/Configuration;
    .locals 1

    .line 1
    invoke-static {p0}, LL3/d$b;->e(LL3/d;)Landroidx/work/Configuration;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public onCreate()V
    .locals 2

    .line 1
    sput-object p0, Lcom/adguard/android/AdguardApplication;->context:Landroid/content/Context;

    .line 2
    .line 3
    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    .line 4
    .line 5
    .line 6
    sget-object v0, LW3/f;->a:LW3/f;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/adguard/android/AdguardApplication;->getRespawnConfigurator()LW3/e;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, LW3/f;->g(LW3/e;)Lm3/s;

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/adguard/android/AdguardApplication;->telemetryAssistant:Lcom/adguard/mobile/multikit/common/telemetry/a;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/telemetry/a;->d()V

    .line 18
    .line 19
    .line 20
    sget v0, Le/m;->i:I

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Landroid/content/Context;->setTheme(I)V

    .line 23
    .line 24
    .line 25
    sget-object v0, Lk3/a;->a:Lk3/a;

    .line 26
    .line 27
    invoke-virtual {v0}, Lk3/a;->g()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    invoke-direct {p0}, Lcom/adguard/android/AdguardApplication;->logLastExitReason()V

    .line 34
    .line 35
    .line 36
    :cond_0
    sget-object v0, Landroidx/lifecycle/ProcessLifecycleOwner;->Companion:Landroidx/lifecycle/ProcessLifecycleOwner$Companion;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroidx/lifecycle/ProcessLifecycleOwner$Companion;->get()Landroidx/lifecycle/LifecycleOwner;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-interface {v0}, Landroidx/lifecycle/LifecycleOwner;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0, p0}, Landroidx/lifecycle/Lifecycle;->addObserver(Landroidx/lifecycle/LifecycleObserver;)V

    .line 47
    .line 48
    .line 49
    sget-object v0, Lcom/adguard/android/AdguardApplication;->LOG:LC3/a;

    .line 50
    .line 51
    const-string v1, "AdGuard application created."

    .line 52
    .line 53
    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public onStateChanged(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V
    .locals 1

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "event"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object p1, Landroidx/lifecycle/Lifecycle$Event;->ON_STOP:Landroidx/lifecycle/Lifecycle$Event;

    .line 12
    .line 13
    if-eq p2, p1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object p1, p0, Lcom/adguard/android/AdguardApplication;->singleThread:Lm3/L;

    .line 17
    .line 18
    new-instance p2, Lcom/adguard/android/AdguardApplication$b;

    .line 19
    .line 20
    invoke-direct {p2, p0}, Lcom/adguard/android/AdguardApplication$b;-><init>(Lcom/adguard/android/AdguardApplication;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {p1, p2}, Lm3/P;->d(Lt7/a;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
