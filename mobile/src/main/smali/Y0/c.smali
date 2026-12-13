.class public interface abstract LY0/c;
.super Ljava/lang/Object;
.source "ProtectionSettingsManager.kt"

# interfaces
.implements Le0/c;
.implements Le0/b;
.implements Lw3/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LY0/c$a;,
        LY0/c$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\'\n\u0002\u0018\u0002\n\u0002\u0008\u0013\u0008f\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001oJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH&\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH&\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\u0018\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\u0019\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\u001a\u0010\u0013J\u000f\u0010\u001b\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\u001b\u0010\u0013J\u000f\u0010\u001c\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\u001c\u0010\u0013J\u000f\u0010\u001d\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\u001d\u0010\u0013J\u000f\u0010\u001e\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\u001e\u0010\u0013J\u000f\u0010\u001f\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\u001f\u0010\u0013J\u000f\u0010 \u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008 \u0010\u0013J\u000f\u0010!\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008!\u0010\u0013J\u000f\u0010\"\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\"\u0010\u0013J\u001d\u0010&\u001a\u00020%2\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020$0#H&\u00a2\u0006\u0004\u0008&\u0010\'J\u001d\u0010(\u001a\u00020\u00062\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020$0#H&\u00a2\u0006\u0004\u0008(\u0010)J\u001d\u0010*\u001a\u00020\u00062\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020$0#H&\u00a2\u0006\u0004\u0008*\u0010)J\u0019\u0010,\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010+H&\u00a2\u0006\u0004\u0008,\u0010-J\u0019\u0010.\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010+H&\u00a2\u0006\u0004\u0008.\u0010-R\u0014\u00101\u001a\u00020\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008/\u00100R\u0014\u00104\u001a\u00020$8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u00082\u00103R\u001a\u00108\u001a\u0008\u0012\u0004\u0012\u0002050#8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u00086\u00107R\u0014\u0010;\u001a\u00020+8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u00089\u0010:R\u0014\u0010=\u001a\u00020+8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008<\u0010:R\u001c\u0010A\u001a\u00020$8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008>\u00103\"\u0004\u0008?\u0010@R\u001c\u0010D\u001a\u00020$8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008B\u00103\"\u0004\u0008C\u0010@R\u001c\u0010G\u001a\u00020$8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008E\u00103\"\u0004\u0008F\u0010@R\u001c\u0010K\u001a\u00020\u00068&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008H\u00100\"\u0004\u0008I\u0010JR\u001c\u0010N\u001a\u00020\u00068&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008L\u00100\"\u0004\u0008M\u0010JR\u001c\u0010S\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008O\u0010P\"\u0004\u0008Q\u0010RR\u001c\u0010V\u001a\u00020$8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008T\u00103\"\u0004\u0008U\u0010@R\u001c\u0010Y\u001a\u00020\u00068&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008W\u00100\"\u0004\u0008X\u0010JR\u001c\u0010\\\u001a\u00020\u00068&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008Z\u00100\"\u0004\u0008[\u0010JR\u001c\u0010b\u001a\u00020]8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008^\u0010_\"\u0004\u0008`\u0010aR\u001c\u0010e\u001a\u00020\u00068&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008c\u00100\"\u0004\u0008d\u0010JR\u001c\u0010h\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008f\u0010P\"\u0004\u0008g\u0010RR\u001c\u0010k\u001a\u00020\u00068&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008i\u00100\"\u0004\u0008j\u0010JR\u001c\u0010n\u001a\u00020\u00048&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008l\u0010P\"\u0004\u0008m\u0010R\u00a8\u0006p"
    }
    d2 = {
        "LY0/c;",
        "Le0/c;",
        "Le0/b;",
        "Lw3/b;",
        "",
        "value",
        "",
        "q7",
        "(I)Z",
        "c7",
        "LY0/b;",
        "protectionSettingsFromLink",
        "Le7/E;",
        "ma",
        "(LY0/b;)V",
        "LY0/c$b;",
        "R2",
        "()LY0/c$b;",
        "d4",
        "()V",
        "Ra",
        "w6",
        "O4",
        "Ba",
        "x8",
        "La",
        "y5",
        "Ya",
        "X8",
        "i9",
        "U9",
        "O7",
        "F7",
        "Q9",
        "S9",
        "",
        "",
        "LY0/a;",
        "Y8",
        "(Ljava/util/List;)LY0/a;",
        "b8",
        "(Ljava/util/List;)Z",
        "na",
        "",
        "q8",
        "(Ljava/lang/Long;)Z",
        "fb",
        "s0",
        "()Z",
        "routingThroughLocalVpn",
        "f2",
        "()Ljava/lang/String;",
        "certificatesCacheDir",
        "Lz1/o;",
        "x",
        "()Ljava/util/List;",
        "portRanges",
        "h3",
        "()J",
        "vpnRevocationRecoveryDelay",
        "h1",
        "vpnRevocationRecoveryRescheduleDelay",
        "s1",
        "setExcludedIPv4Routes",
        "(Ljava/lang/String;)V",
        "excludedIPv4Routes",
        "v0",
        "setExcludedIPv6Routes",
        "excludedIPv6Routes",
        "L1",
        "b2",
        "excludedPackagesAndUids",
        "F1",
        "G9",
        "(Z)V",
        "ipv6FilteringEnabled",
        "d0",
        "I6",
        "lastTimeProtectionEnabled",
        "y0",
        "()I",
        "v4",
        "(I)V",
        "proxyPort",
        "X",
        "w0",
        "quicBypassPackages",
        "u0",
        "ra",
        "reconfigureAutoProxyOnNetworkChange",
        "Q1",
        "m8",
        "removedHtmlLogEnabled",
        "Lcom/adguard/android/storage/RoutingMode;",
        "w3",
        "()Lcom/adguard/android/storage/RoutingMode;",
        "b3",
        "(Lcom/adguard/android/storage/RoutingMode;)V",
        "routingMode",
        "T1",
        "N9",
        "scriptletsDebuggingEnabled",
        "K0",
        "setTcpKeepAliveIdleTimeSeconds",
        "tcpKeepAliveIdleTimeSeconds",
        "O",
        "T3",
        "tcpKeepAliveProbes",
        "V",
        "setTcpKeepAliveTimeoutSeconds",
        "tcpKeepAliveTimeoutSeconds",
        "b",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# virtual methods
.method public abstract Ba()V
.end method

.method public abstract F1()Z
.end method

.method public abstract F7()V
.end method

.method public abstract G9(Z)V
.end method

.method public abstract I6(Z)V
.end method

.method public abstract K0()I
.end method

.method public abstract L1()Ljava/lang/String;
.end method

.method public abstract La()V
.end method

.method public abstract N9(Z)V
.end method

.method public abstract O()Z
.end method

.method public abstract O4()V
.end method

.method public abstract O7()V
.end method

.method public abstract Q1()Z
.end method

.method public abstract Q9()V
.end method

.method public abstract R2()LY0/c$b;
.end method

.method public abstract Ra()V
.end method

.method public abstract S9()V
.end method

.method public abstract T1()Z
.end method

.method public abstract T3(Z)V
.end method

.method public abstract U9()V
.end method

.method public abstract V()I
.end method

.method public abstract X()Ljava/lang/String;
.end method

.method public abstract X8()V
.end method

.method public abstract Y8(Ljava/util/List;)LY0/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "LY0/a;"
        }
    .end annotation
.end method

.method public abstract Ya()V
.end method

.method public abstract b2(Ljava/lang/String;)V
.end method

.method public abstract b3(Lcom/adguard/android/storage/RoutingMode;)V
.end method

.method public abstract b8(Ljava/util/List;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation
.end method

.method public abstract c7(I)Z
.end method

.method public abstract d0()Z
.end method

.method public abstract d4()V
.end method

.method public abstract f2()Ljava/lang/String;
.end method

.method public abstract fb(Ljava/lang/Long;)Z
.end method

.method public abstract h1()J
.end method

.method public abstract h3()J
.end method

.method public abstract i9()V
.end method

.method public abstract m8(Z)V
.end method

.method public abstract ma(LY0/b;)V
.end method

.method public abstract na(Ljava/util/List;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation
.end method

.method public abstract q7(I)Z
.end method

.method public abstract q8(Ljava/lang/Long;)Z
.end method

.method public abstract ra(Z)V
.end method

.method public abstract s0()Z
.end method

.method public abstract s1()Ljava/lang/String;
.end method

.method public abstract u0()Z
.end method

.method public abstract v0()Ljava/lang/String;
.end method

.method public abstract v4(I)V
.end method

.method public abstract w0(Ljava/lang/String;)V
.end method

.method public abstract w3()Lcom/adguard/android/storage/RoutingMode;
.end method

.method public abstract w6()V
.end method

.method public abstract x()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lz1/o;",
            ">;"
        }
    .end annotation
.end method

.method public abstract x8()V
.end method

.method public abstract y0()I
.end method

.method public abstract y5()V
.end method
