.class public interface abstract LS0/a;
.super Ljava/lang/Object;
.source "ProtectionSettingsManager.kt"

# interfaces
.implements La0/b;
.implements Lz2/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS0/a$a;,
        LS0/a$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008f\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001,J\u000f\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\tR\u001a\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0012R\u001c\u0010\u0019\u001a\u00020\u00078&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0016\u0010\t\"\u0004\u0008\u0017\u0010\u0018R\u001c\u0010\u001f\u001a\u00020\u001a8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001b\u0010\u001c\"\u0004\u0008\u001d\u0010\u001eR\u001c\u0010\"\u001a\u00020\u00078&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008 \u0010\t\"\u0004\u0008!\u0010\u0018R\u001c\u0010%\u001a\u00020\u001a8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008#\u0010\u001c\"\u0004\u0008$\u0010\u001eR\u001c\u0010+\u001a\u00020&8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\'\u0010(\"\u0004\u0008)\u0010*\u00a8\u0006-"
    }
    d2 = {
        "LS0/a;",
        "La0/b;",
        "",
        "Lz2/b;",
        "LS0/a$b;",
        "e0",
        "()LS0/a$b;",
        "",
        "S",
        "()Ljava/lang/String;",
        "certificatesCacheDir",
        "",
        "Lo1/o;",
        "j",
        "()Ljava/util/List;",
        "portRanges",
        "",
        "k0",
        "()J",
        "vpnRevocationRecoveryDelay",
        "C",
        "vpnRevocationRecoveryRescheduleDelay",
        "K",
        "setExcludedPackagesAndUids",
        "(Ljava/lang/String;)V",
        "excludedPackagesAndUids",
        "",
        "r",
        "()Z",
        "V0",
        "(Z)V",
        "lastTimeProtectionEnabled",
        "p",
        "setQuicBypassPackages",
        "quicBypassPackages",
        "v",
        "setReconfigureAutoProxyOnNetworkChange",
        "reconfigureAutoProxyOnNetworkChange",
        "Lcom/adguard/android/storage/RoutingMode;",
        "q0",
        "()Lcom/adguard/android/storage/RoutingMode;",
        "setRoutingMode",
        "(Lcom/adguard/android/storage/RoutingMode;)V",
        "routingMode",
        "b",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# virtual methods
.method public abstract C()J
.end method

.method public abstract K()Ljava/lang/String;
.end method

.method public abstract S()Ljava/lang/String;
.end method

.method public abstract V0(Z)V
.end method

.method public abstract e0()LS0/a$b;
.end method

.method public abstract j()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lo1/o;",
            ">;"
        }
    .end annotation
.end method

.method public abstract k0()J
.end method

.method public abstract p()Ljava/lang/String;
.end method

.method public abstract q0()Lcom/adguard/android/storage/RoutingMode;
.end method

.method public abstract r()Z
.end method

.method public abstract v()Z
.end method
