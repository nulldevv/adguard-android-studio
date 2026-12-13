.class public interface abstract Lt1/r;
.super Ljava/lang/Object;
.source "FilteringSettingsStorage.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000b\n\u0002\u0010\t\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0008\n\u0002\u0008\u000e\n\u0002\u0010\u000e\n\u0002\u0008,\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u001c\u0008f\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0003\u0010\u0004\"\u0004\u0008\u0005\u0010\u0006R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0008\u0010\u0004\"\u0004\u0008\t\u0010\u0006R\u001e\u0010\r\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000b\u0010\u0004\"\u0004\u0008\u000c\u0010\u0006R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000e8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000f\u0010\u0010\"\u0004\u0008\u0011\u0010\u0012R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0014\u0010\u0004\"\u0004\u0008\u0015\u0010\u0006R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0019R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001b\u0010\u0004\"\u0004\u0008\u001c\u0010\u0006R\u001e\u0010 \u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001e\u0010\u0004\"\u0004\u0008\u001f\u0010\u0006R\u001e\u0010&\u001a\u0004\u0018\u00010!8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\"\u0010#\"\u0004\u0008$\u0010%R\u001e\u0010)\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\'\u0010\u0004\"\u0004\u0008(\u0010\u0006R\u001e\u0010,\u001a\u0004\u0018\u00010!8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008*\u0010#\"\u0004\u0008+\u0010%R\u001e\u0010/\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008-\u0010\u0004\"\u0004\u0008.\u0010\u0006R\u001e\u00105\u001a\u0004\u0018\u0001008&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00081\u00102\"\u0004\u00083\u00104R\u001e\u00108\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00086\u0010\u0004\"\u0004\u00087\u0010\u0006R\u001e\u0010;\u001a\u0004\u0018\u0001008&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00089\u00102\"\u0004\u0008:\u00104R\u001e\u0010>\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008<\u0010\u0004\"\u0004\u0008=\u0010\u0006R\u001e\u0010A\u001a\u0004\u0018\u0001008&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008?\u00102\"\u0004\u0008@\u00104R\u001e\u0010D\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008B\u0010\u0004\"\u0004\u0008C\u0010\u0006R\u001e\u0010G\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008E\u0010\u0004\"\u0004\u0008F\u0010\u0006R\u001e\u0010J\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008H\u0010\u0004\"\u0004\u0008I\u0010\u0006R\u001e\u0010M\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008K\u0010\u0004\"\u0004\u0008L\u0010\u0006R\u001e\u0010P\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008N\u0010\u0004\"\u0004\u0008O\u0010\u0006R\u001e\u0010S\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008Q\u0010\u0004\"\u0004\u0008R\u0010\u0006R\u001e\u0010V\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008T\u0010\u0004\"\u0004\u0008U\u0010\u0006R\u001e\u0010Y\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008W\u0010\u0004\"\u0004\u0008X\u0010\u0006R\u001e\u0010\\\u001a\u0004\u0018\u00010!8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008Z\u0010#\"\u0004\u0008[\u0010%R\u001e\u0010b\u001a\u0004\u0018\u00010]8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008^\u0010_\"\u0004\u0008`\u0010aR \u0010f\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020!0c8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008d\u0010eR\u001e\u0010i\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008g\u0010\u0004\"\u0004\u0008h\u0010\u0006R\u001e\u0010l\u001a\u0004\u0018\u00010!8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008j\u0010#\"\u0004\u0008k\u0010%R\u001e\u0010o\u001a\u0004\u0018\u00010!8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008m\u0010#\"\u0004\u0008n\u0010%R\u001e\u0010r\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008p\u0010\u0004\"\u0004\u0008q\u0010\u0006R\u001e\u0010u\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008s\u0010\u0004\"\u0004\u0008t\u0010\u0006R\u001e\u0010x\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008v\u0010\u0004\"\u0004\u0008w\u0010\u0006R\u001e\u0010{\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008y\u0010\u0004\"\u0004\u0008z\u0010\u0006R\u001e\u0010~\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008|\u0010\u0004\"\u0004\u0008}\u0010\u0006\u00a8\u0006\u007f"
    }
    d2 = {
        "Lt1/r;",
        "",
        "",
        "u",
        "()Ljava/lang/Boolean;",
        "h",
        "(Ljava/lang/Boolean;)V",
        "adBlockingEnabled",
        "c",
        "setAnnoyancesBlockingEnabled",
        "annoyancesBlockingEnabled",
        "m0",
        "I",
        "browsingSecurityEnabled",
        "",
        "g0",
        "()Ljava/lang/Long;",
        "d",
        "(Ljava/lang/Long;)V",
        "browsingSecurityRecommendedUpdateTime",
        "q",
        "setLanguageSpecificAdBlockingEnabled",
        "languageSpecificAdBlockingEnabled",
        "Lcom/adguard/android/storage/FilteringQuality;",
        "m",
        "()Lcom/adguard/android/storage/FilteringQuality;",
        "filteringQuality",
        "b0",
        "s",
        "stealthModeEnabled",
        "n",
        "setSelfDestructingFirstPartyCookie",
        "selfDestructingFirstPartyCookie",
        "",
        "r",
        "()Ljava/lang/Integer;",
        "setFirstPartyCookieValue",
        "(Ljava/lang/Integer;)V",
        "firstPartyCookieValue",
        "f",
        "setSelfDestructingThirdPartyCookie",
        "selfDestructingThirdPartyCookie",
        "g",
        "setThirdPartyCookieValue",
        "thirdPartyCookieValue",
        "H",
        "setHideUserAgent",
        "hideUserAgent",
        "",
        "J",
        "()Ljava/lang/String;",
        "setCustomUserAgent",
        "(Ljava/lang/String;)V",
        "customUserAgent",
        "a",
        "setHideIpAddress",
        "hideIpAddress",
        "D",
        "setCustomIpAddress",
        "customIpAddress",
        "K",
        "setHideRefererFromThirdParties",
        "hideRefererFromThirdParties",
        "k",
        "setCustomReferer",
        "customReferer",
        "y",
        "setBlockLocation",
        "blockLocation",
        "C",
        "setBlockPushApi",
        "blockPushApi",
        "e",
        "setBlockWebRtc",
        "blockWebRtc",
        "j",
        "setDisableThirdPartyRequestsAuthorization",
        "disableThirdPartyRequestsAuthorization",
        "L",
        "setDisableCacheForThirdPartyRequests",
        "disableCacheForThirdPartyRequests",
        "F",
        "setRemoveXClientDataHeader",
        "removeXClientDataHeader",
        "t",
        "setProtectFromDpi",
        "protectFromDpi",
        "i",
        "setClientHelloSplitFragmentEnabled",
        "clientHelloSplitFragmentEnabled",
        "x",
        "setClientHelloSplitFragmentSize",
        "clientHelloSplitFragmentSize",
        "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
        "v",
        "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
        "setClientHelloSplitStrategy",
        "(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V",
        "clientHelloSplitStrategy",
        "Lh3/a;",
        "B",
        "()Lh3/a;",
        "storedClientHelloSplitStrategy",
        "p",
        "setHttpSplitFragmentEnabled",
        "httpSplitFragmentEnabled",
        "o",
        "setHttpSplitFragmentSize",
        "httpSplitFragmentSize",
        "w",
        "setSplitDelayMs",
        "splitDelayMs",
        "l",
        "setHttpSpaceJuggling",
        "httpSpaceJuggling",
        "G",
        "setIncreaseFirstPacketSize",
        "increaseFirstPacketSize",
        "A",
        "setSendDoNotTrackSignals",
        "sendDoNotTrackSignals",
        "b",
        "setHideSearchQuery",
        "hideSearchQuery",
        "E",
        "z",
        "writeHar",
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
.method public abstract A()Ljava/lang/Boolean;
.end method

.method public abstract B()Lh3/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lh3/a<",
            "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end method

.method public abstract C()Ljava/lang/Boolean;
.end method

.method public abstract D()Ljava/lang/String;
.end method

.method public abstract E()Ljava/lang/Boolean;
.end method

.method public abstract F()Ljava/lang/Boolean;
.end method

.method public abstract G()Ljava/lang/Boolean;
.end method

.method public abstract H()Ljava/lang/Boolean;
.end method

.method public abstract I(Ljava/lang/Boolean;)V
.end method

.method public abstract J()Ljava/lang/String;
.end method

.method public abstract K()Ljava/lang/Boolean;
.end method

.method public abstract L()Ljava/lang/Boolean;
.end method

.method public abstract a()Ljava/lang/Boolean;
.end method

.method public abstract b()Ljava/lang/Boolean;
.end method

.method public abstract b0()Ljava/lang/Boolean;
.end method

.method public abstract c()Ljava/lang/Boolean;
.end method

.method public abstract d(Ljava/lang/Long;)V
.end method

.method public abstract e()Ljava/lang/Boolean;
.end method

.method public abstract f()Ljava/lang/Boolean;
.end method

.method public abstract g()Ljava/lang/Integer;
.end method

.method public abstract g0()Ljava/lang/Long;
.end method

.method public abstract h(Ljava/lang/Boolean;)V
.end method

.method public abstract i()Ljava/lang/Boolean;
.end method

.method public abstract j()Ljava/lang/Boolean;
.end method

.method public abstract k()Ljava/lang/String;
.end method

.method public abstract l()Ljava/lang/Boolean;
.end method

.method public abstract m()Lcom/adguard/android/storage/FilteringQuality;
.end method

.method public abstract m0()Ljava/lang/Boolean;
.end method

.method public abstract n()Ljava/lang/Boolean;
.end method

.method public abstract o()Ljava/lang/Integer;
.end method

.method public abstract p()Ljava/lang/Boolean;
.end method

.method public abstract q()Ljava/lang/Boolean;
.end method

.method public abstract r()Ljava/lang/Integer;
.end method

.method public abstract s(Ljava/lang/Boolean;)V
.end method

.method public abstract t()Ljava/lang/Boolean;
.end method

.method public abstract u()Ljava/lang/Boolean;
.end method

.method public abstract v()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;
.end method

.method public abstract w()Ljava/lang/Integer;
.end method

.method public abstract x()Ljava/lang/Integer;
.end method

.method public abstract y()Ljava/lang/Boolean;
.end method

.method public abstract z(Ljava/lang/Boolean;)V
.end method
