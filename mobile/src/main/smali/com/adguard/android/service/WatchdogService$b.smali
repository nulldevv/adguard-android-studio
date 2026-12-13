.class public final Lcom/adguard/android/service/WatchdogService$b;
.super Ld4/a;
.source "WatchdogService.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/service/WatchdogService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ld4/a<",
        "Lcom/adguard/android/service/WatchdogService;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0001\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0000X\u0081T\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u0012\u0004\u0008\u0015\u0010\u0004\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/adguard/android/service/WatchdogService$b;",
        "Ld4/a;",
        "Lcom/adguard/android/service/WatchdogService;",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "Le7/E;",
        "k",
        "(Landroid/content/Context;)V",
        "",
        "isProcessRestarted",
        "watchdogEnabled",
        "isProtectionStoppedOrPaused",
        "wasProtectionEnabled",
        "Lcom/adguard/android/service/WatchdogService$c;",
        "o",
        "(ZZZZ)Lcom/adguard/android/service/WatchdogService$c;",
        "",
        "ACTION_CHECK_ALIVE",
        "Ljava/lang/String;",
        "getACTION_CHECK_ALIVE$base_mobileRelease$annotations",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    const-class v0, Lcom/adguard/android/service/WatchdogService;

    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v0

    invoke-direct {p0, v0}, Ld4/a;-><init>(Lkotlin/reflect/KClass;)V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/service/WatchdogService$b;-><init>()V

    return-void
.end method

.method public static final synthetic l(Lcom/adguard/android/service/WatchdogService$b;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ld4/a;->a()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic m(Lcom/adguard/android/service/WatchdogService$b;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ld4/a;->b()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic n(Lcom/adguard/android/service/WatchdogService$b;)LC3/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ld4/a;->d()LC3/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public k(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ld4/a;->b()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, p1, v0}, Ld4/a;->g(Landroid/content/Context;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final o(ZZZZ)Lcom/adguard/android/service/WatchdogService$c;
    .locals 0
    .annotation build Landroidx/annotation/VisibleForTesting;
        otherwise = 0x2
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    if-nez p3, :cond_0

    .line 6
    .line 7
    sget-object p1, Lcom/adguard/android/service/WatchdogService$c;->ResetAlarm:Lcom/adguard/android/service/WatchdogService$c;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    if-nez p1, :cond_1

    .line 11
    .line 12
    sget-object p1, Lcom/adguard/android/service/WatchdogService$c;->StopWatch:Lcom/adguard/android/service/WatchdogService$c;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    if-eqz p2, :cond_2

    .line 16
    .line 17
    if-eqz p4, :cond_2

    .line 18
    .line 19
    sget-object p1, Lcom/adguard/android/service/WatchdogService$c;->RestoreProtection:Lcom/adguard/android/service/WatchdogService$c;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    sget-object p1, Lcom/adguard/android/service/WatchdogService$c;->DoNotRestore:Lcom/adguard/android/service/WatchdogService$c;

    .line 23
    .line 24
    :goto_0
    return-object p1
.end method
