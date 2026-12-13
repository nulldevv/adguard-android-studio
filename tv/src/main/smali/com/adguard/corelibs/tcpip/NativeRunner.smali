.class Lcom/adguard/corelibs/tcpip/NativeRunner;
.super Ljava/lang/Object;
.source "NativeRunner.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/corelibs/tcpip/NativeRunner$RunningSelector;,
        Lcom/adguard/corelibs/tcpip/NativeRunner$NativeRunnable;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static run(Lcom/adguard/corelibs/tcpip/NativeRunner$NativeRunnable;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/corelibs/tcpip/NativeRunner$RunningSelector;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/adguard/corelibs/tcpip/NativeRunner$RunningSelector;-><init>(Lcom/adguard/corelibs/tcpip/NativeRunner$NativeRunnable;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/adguard/corelibs/tcpip/NativeRunner$RunningSelector;->select()I

    .line 7
    .line 8
    .line 9
    return-void
.end method
