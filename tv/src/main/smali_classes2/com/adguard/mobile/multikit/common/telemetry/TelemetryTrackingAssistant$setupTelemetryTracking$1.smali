.class public final Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$setupTelemetryTracking$1;
.super Ljava/lang/Object;
.source "TelemetryTrackingAssistant.kt"

# interfaces
.implements Landroidx/lifecycle/DefaultLifecycleObserver;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "com/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$setupTelemetryTracking$1",
        "Landroidx/lifecycle/DefaultLifecycleObserver;",
        "Landroidx/lifecycle/LifecycleOwner;",
        "owner",
        "Lm6/E;",
        "onResume",
        "(Landroidx/lifecycle/LifecycleOwner;)V",
        "onDestroy",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lp2/e;

.field public final synthetic i:LM2/j;


# virtual methods
.method public onDestroy(Landroidx/lifecycle/LifecycleOwner;)V
    .locals 2

    .line 1
    const-string v0, "owner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$setupTelemetryTracking$1;->e:Lp2/e;

    .line 7
    .line 8
    new-instance v0, Lcom/adguard/mobile/multikit/common/telemetry/a$b;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$setupTelemetryTracking$1;->i:LM2/j;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v1}, Lcom/adguard/mobile/multikit/common/telemetry/a$b;-><init>(LM2/j;)V

    .line 16
    .line 17
    .line 18
    const-class v1, Lcom/adguard/mobile/multikit/common/telemetry/a$b;

    .line 19
    .line 20
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {p1, v1, v0}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public onResume(Landroidx/lifecycle/LifecycleOwner;)V
    .locals 2

    .line 1
    const-string v0, "owner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$setupTelemetryTracking$1;->e:Lp2/e;

    .line 7
    .line 8
    new-instance v0, Lcom/adguard/mobile/multikit/common/telemetry/a$b;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$setupTelemetryTracking$1;->i:LM2/j;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v1}, Lcom/adguard/mobile/multikit/common/telemetry/a$b;-><init>(LM2/j;)V

    .line 16
    .line 17
    .line 18
    const-class v1, Lcom/adguard/mobile/multikit/common/telemetry/a$b;

    .line 19
    .line 20
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {p1, v1, v0}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
