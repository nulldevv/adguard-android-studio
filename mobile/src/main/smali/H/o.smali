.class public final LH/o;
.super LH/w;
.source "FirewallStrategies.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "LH/o;",
        "LH/w;",
        "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "networkType",
        "<init>",
        "(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V",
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
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V
    .locals 3

    .line 1
    const-string v0, "networkType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "Traffic on Wi-Fi (or Bluetooth or Ethernet) during the device screen is turned off was blocked by custom rule for app"

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/16 v2, 0x8

    .line 10
    .line 11
    invoke-direct {p0, p1, v2, v0, v1}, LH/w;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ILjava/lang/String;Lkotlin/jvm/internal/h;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
