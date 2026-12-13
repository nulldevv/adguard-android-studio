.class public final Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$a;
.super Ljava/lang/Object;
.source "TelemetryTrackingAssistant.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$a;",
        "",
        "<init>",
        "()V",
        "LC3/n;",
        "b",
        "LC3/n;",
        "LOG",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final synthetic a:Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$a;

.field public static final b:LC3/n;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$a;->a:Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$a;

    .line 7
    .line 8
    sget-object v0, LC3/q;->a:LC3/q;

    .line 9
    .line 10
    const-class v1, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;

    .line 11
    .line 12
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$a;->b:LC3/n;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic a()LC3/n;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$a;->b:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method
