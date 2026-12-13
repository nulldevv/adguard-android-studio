.class public interface abstract LE1/r;
.super Ljava/lang/Object;
.source "FilteringSettingsStorage.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000b\n\u0002\u0010\t\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0008\n\u0002\u0008\u000e\n\u0002\u0010\u000e\n\u0002\u0008,\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u001c\u0008f\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0003\u0010\u0004\"\u0004\u0008\u0005\u0010\u0006R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0008\u0010\u0004\"\u0004\u0008\t\u0010\u0006R\u001e\u0010\r\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000b\u0010\u0004\"\u0004\u0008\u000c\u0010\u0006R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000e8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000f\u0010\u0010\"\u0004\u0008\u0011\u0010\u0012R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0014\u0010\u0004\"\u0004\u0008\u0015\u0010\u0006R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0019R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001b\u0010\u0004\"\u0004\u0008\u001c\u0010\u0006R\u001e\u0010 \u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001e\u0010\u0004\"\u0004\u0008\u001f\u0010\u0006R\u001e\u0010&\u001a\u0004\u0018\u00010!8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\"\u0010#\"\u0004\u0008$\u0010%R\u001e\u0010)\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\'\u0010\u0004\"\u0004\u0008(\u0010\u0006R\u001e\u0010,\u001a\u0004\u0018\u00010!8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008*\u0010#\"\u0004\u0008+\u0010%R\u001e\u0010/\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008-\u0010\u0004\"\u0004\u0008.\u0010\u0006R\u001e\u00105\u001a\u0004\u0018\u0001008&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00081\u00102\"\u0004\u00083\u00104R\u001e\u00108\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00086\u0010\u0004\"\u0004\u00087\u0010\u0006R\u001e\u0010;\u001a\u0004\u0018\u0001008&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00089\u00102\"\u0004\u0008:\u00104R\u001e\u0010>\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008<\u0010\u0004\"\u0004\u0008=\u0010\u0006R\u001e\u0010A\u001a\u0004\u0018\u0001008&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008?\u00102\"\u0004\u0008@\u00104R\u001e\u0010D\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008B\u0010\u0004\"\u0004\u0008C\u0010\u0006R\u001e\u0010G\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008E\u0010\u0004\"\u0004\u0008F\u0010\u0006R\u001e\u0010J\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008H\u0010\u0004\"\u0004\u0008I\u0010\u0006R\u001e\u0010M\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008K\u0010\u0004\"\u0004\u0008L\u0010\u0006R\u001e\u0010P\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008N\u0010\u0004\"\u0004\u0008O\u0010\u0006R\u001e\u0010S\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008Q\u0010\u0004\"\u0004\u0008R\u0010\u0006R\u001e\u0010V\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008T\u0010\u0004\"\u0004\u0008U\u0010\u0006R\u001e\u0010Y\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008W\u0010\u0004\"\u0004\u0008X\u0010\u0006R\u001e\u0010\\\u001a\u0004\u0018\u00010!8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008Z\u0010#\"\u0004\u0008[\u0010%R\u001e\u0010b\u001a\u0004\u0018\u00010]8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008^\u0010_\"\u0004\u0008`\u0010aR \u0010f\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020!0c8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008d\u0010eR\u001e\u0010i\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008g\u0010\u0004\"\u0004\u0008h\u0010\u0006R\u001e\u0010l\u001a\u0004\u0018\u00010!8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008j\u0010#\"\u0004\u0008k\u0010%R\u001e\u0010o\u001a\u0004\u0018\u00010!8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008m\u0010#\"\u0004\u0008n\u0010%R\u001e\u0010r\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008p\u0010\u0004\"\u0004\u0008q\u0010\u0006R\u001e\u0010u\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008s\u0010\u0004\"\u0004\u0008t\u0010\u0006R\u001e\u0010x\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008v\u0010\u0004\"\u0004\u0008w\u0010\u0006R\u001e\u0010{\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008y\u0010\u0004\"\u0004\u0008z\u0010\u0006R\u001e\u0010~\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008|\u0010\u0004\"\u0004\u0008}\u0010\u0006\u00a8\u0006\u007f"
    }
    d2 = {
        "LE1/r;",
        "",
        "",
        "p0",
        "()Ljava/lang/Boolean;",
        "L3",
        "(Ljava/lang/Boolean;)V",
        "adBlockingEnabled",
        "u",
        "c4",
        "annoyancesBlockingEnabled",
        "j3",
        "i4",
        "browsingSecurityEnabled",
        "",
        "Z2",
        "()Ljava/lang/Long;",
        "I3",
        "(Ljava/lang/Long;)V",
        "browsingSecurityRecommendedUpdateTime",
        "T0",
        "T3",
        "languageSpecificAdBlockingEnabled",
        "Lcom/adguard/android/storage/FilteringQuality;",
        "G0",
        "()Lcom/adguard/android/storage/FilteringQuality;",
        "filteringQuality",
        "I2",
        "V3",
        "stealthModeEnabled",
        "O0",
        "o4",
        "selfDestructingFirstPartyCookie",
        "",
        "X0",
        "()Ljava/lang/Integer;",
        "X3",
        "(Ljava/lang/Integer;)V",
        "firstPartyCookieValue",
        "C",
        "P3",
        "selfDestructingThirdPartyCookie",
        "H",
        "h4",
        "thirdPartyCookieValue",
        "V2",
        "W3",
        "hideUserAgent",
        "",
        "t3",
        "()Ljava/lang/String;",
        "K3",
        "(Ljava/lang/String;)V",
        "customUserAgent",
        "h",
        "d4",
        "hideIpAddress",
        "t2",
        "e4",
        "customIpAddress",
        "A3",
        "k4",
        "hideRefererFromThirdParties",
        "k0",
        "a3",
        "customReferer",
        "y1",
        "n4",
        "blockLocation",
        "m2",
        "H3",
        "blockPushApi",
        "A",
        "M3",
        "blockWebRtc",
        "i0",
        "j4",
        "disableThirdPartyRequestsAuthorization",
        "G3",
        "l4",
        "disableCacheForThirdPartyRequests",
        "B2",
        "a4",
        "removeXClientDataHeader",
        "g1",
        "S3",
        "protectFromDpi",
        "b0",
        "R3",
        "clientHelloSplitFragmentEnabled",
        "p1",
        "J3",
        "clientHelloSplitFragmentSize",
        "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
        "m1",
        "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
        "b4",
        "(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V",
        "clientHelloSplitStrategy",
        "Le4/a;",
        "Z3",
        "()Le4/a;",
        "storedClientHelloSplitStrategy",
        "S0",
        "N3",
        "httpSplitFragmentEnabled",
        "Q0",
        "Q3",
        "httpSplitFragmentSize",
        "n1",
        "O3",
        "splitDelayMs",
        "x0",
        "m4",
        "httpSpaceJuggling",
        "H2",
        "f4",
        "increaseFirstPacketSize",
        "H1",
        "g4",
        "sendDoNotTrackSignals",
        "o",
        "U3",
        "hideSearchQuery",
        "k1",
        "Y3",
        "writeHar",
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
.method public abstract A()Ljava/lang/Boolean;
.end method

.method public abstract A3()Ljava/lang/Boolean;
.end method

.method public abstract B2()Ljava/lang/Boolean;
.end method

.method public abstract C()Ljava/lang/Boolean;
.end method

.method public abstract G0()Lcom/adguard/android/storage/FilteringQuality;
.end method

.method public abstract G3()Ljava/lang/Boolean;
.end method

.method public abstract H()Ljava/lang/Integer;
.end method

.method public abstract H1()Ljava/lang/Boolean;
.end method

.method public abstract H2()Ljava/lang/Boolean;
.end method

.method public abstract H3(Ljava/lang/Boolean;)V
.end method

.method public abstract I2()Ljava/lang/Boolean;
.end method

.method public abstract I3(Ljava/lang/Long;)V
.end method

.method public abstract J3(Ljava/lang/Integer;)V
.end method

.method public abstract K3(Ljava/lang/String;)V
.end method

.method public abstract L3(Ljava/lang/Boolean;)V
.end method

.method public abstract M3(Ljava/lang/Boolean;)V
.end method

.method public abstract N3(Ljava/lang/Boolean;)V
.end method

.method public abstract O0()Ljava/lang/Boolean;
.end method

.method public abstract O3(Ljava/lang/Integer;)V
.end method

.method public abstract P3(Ljava/lang/Boolean;)V
.end method

.method public abstract Q0()Ljava/lang/Integer;
.end method

.method public abstract Q3(Ljava/lang/Integer;)V
.end method

.method public abstract R3(Ljava/lang/Boolean;)V
.end method

.method public abstract S0()Ljava/lang/Boolean;
.end method

.method public abstract S3(Ljava/lang/Boolean;)V
.end method

.method public abstract T0()Ljava/lang/Boolean;
.end method

.method public abstract T3(Ljava/lang/Boolean;)V
.end method

.method public abstract U3(Ljava/lang/Boolean;)V
.end method

.method public abstract V2()Ljava/lang/Boolean;
.end method

.method public abstract V3(Ljava/lang/Boolean;)V
.end method

.method public abstract W3(Ljava/lang/Boolean;)V
.end method

.method public abstract X0()Ljava/lang/Integer;
.end method

.method public abstract X3(Ljava/lang/Integer;)V
.end method

.method public abstract Y3(Ljava/lang/Boolean;)V
.end method

.method public abstract Z2()Ljava/lang/Long;
.end method

.method public abstract Z3()Le4/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Le4/a<",
            "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end method

.method public abstract a3(Ljava/lang/String;)V
.end method

.method public abstract a4(Ljava/lang/Boolean;)V
.end method

.method public abstract b0()Ljava/lang/Boolean;
.end method

.method public abstract b4(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V
.end method

.method public abstract c4(Ljava/lang/Boolean;)V
.end method

.method public abstract d4(Ljava/lang/Boolean;)V
.end method

.method public abstract e4(Ljava/lang/String;)V
.end method

.method public abstract f4(Ljava/lang/Boolean;)V
.end method

.method public abstract g1()Ljava/lang/Boolean;
.end method

.method public abstract g4(Ljava/lang/Boolean;)V
.end method

.method public abstract h()Ljava/lang/Boolean;
.end method

.method public abstract h4(Ljava/lang/Integer;)V
.end method

.method public abstract i0()Ljava/lang/Boolean;
.end method

.method public abstract i4(Ljava/lang/Boolean;)V
.end method

.method public abstract j3()Ljava/lang/Boolean;
.end method

.method public abstract j4(Ljava/lang/Boolean;)V
.end method

.method public abstract k0()Ljava/lang/String;
.end method

.method public abstract k1()Ljava/lang/Boolean;
.end method

.method public abstract k4(Ljava/lang/Boolean;)V
.end method

.method public abstract l4(Ljava/lang/Boolean;)V
.end method

.method public abstract m1()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;
.end method

.method public abstract m2()Ljava/lang/Boolean;
.end method

.method public abstract m4(Ljava/lang/Boolean;)V
.end method

.method public abstract n1()Ljava/lang/Integer;
.end method

.method public abstract n4(Ljava/lang/Boolean;)V
.end method

.method public abstract o()Ljava/lang/Boolean;
.end method

.method public abstract o4(Ljava/lang/Boolean;)V
.end method

.method public abstract p0()Ljava/lang/Boolean;
.end method

.method public abstract p1()Ljava/lang/Integer;
.end method

.method public abstract t2()Ljava/lang/String;
.end method

.method public abstract t3()Ljava/lang/String;
.end method

.method public abstract u()Ljava/lang/Boolean;
.end method

.method public abstract x0()Ljava/lang/Boolean;
.end method

.method public abstract y1()Ljava/lang/Boolean;
.end method
