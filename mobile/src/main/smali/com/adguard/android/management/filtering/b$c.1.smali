.class public final Lcom/adguard/android/management/filtering/b$c;
.super Ljava/lang/Object;
.source "FilteringManagerImpl.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/management/filtering/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/management/filtering/b$c$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0010\t\n\u0002\u0008C\n\u0002\u0010 \n\u0002\u0008\u000b\n\u0002\u0010\"\n\u0002\u0008\u0006\u0008\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001d\u0010\u000e\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0014\u0010\u000fJ\u001d\u0010\u0015\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0015\u0010\u000fJ\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0019\u0010\u000fJ\u001d\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001b\u0010\u000fJ\u001d\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001d\u0010\u000fJ\u001d\u0010\u001e\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001e\u0010\u000fJ\u001d\u0010\u001f\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001f\u0010\u000fJ\u001d\u0010 \u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008 \u0010\u000fJ\u001d\u0010!\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008!\u0010\u000fJ\u001d\u0010\"\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\"\u0010\u000fJ\u001d\u0010#\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008#\u0010\u000fJ\u001d\u0010$\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008$\u0010\u000fJ\u001d\u0010%\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008%\u0010\u000fJ\u001d\u0010&\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008&\u0010\u000fJ\u001d\u0010\'\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\'\u0010\u0012J\u001d\u0010)\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020(\u00a2\u0006\u0004\u0008)\u0010*J\u001d\u0010+\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008+\u0010\u000fJ\u001d\u0010,\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010\u00a2\u0006\u0004\u0008,\u0010\u0012J\u001d\u0010-\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010\u00a2\u0006\u0004\u0008-\u0010\u0012J\u001d\u0010.\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008.\u0010\u000fJ\u001d\u0010/\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008/\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u00102R\u001c\u00106\u001a\n 4*\u0004\u0018\u000103038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u00105R\u0014\u00108\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u00107R\u0017\u0010<\u001a\u00020(8\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u00109\u001a\u0004\u0008:\u0010;R\u0011\u0010?\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008=\u0010>R\u0011\u0010A\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008@\u0010>R\u0011\u0010C\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008B\u0010>R\u0011\u0010G\u001a\u00020D8F\u00a2\u0006\u0006\u001a\u0004\u0008E\u0010FR\u0011\u0010I\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008H\u0010>R\u0011\u0010K\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008J\u0010>R\u0011\u0010M\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008L\u0010>R\u0011\u0010P\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\u0008N\u0010OR\u0011\u0010R\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008Q\u0010>R\u0011\u0010T\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\u0008S\u0010OR\u0011\u0010V\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008U\u0010>R\u0011\u0010Y\u001a\u00020\u00168F\u00a2\u0006\u0006\u001a\u0004\u0008W\u0010XR\u0011\u0010[\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008Z\u0010>R\u0011\u0010]\u001a\u00020\u00168F\u00a2\u0006\u0006\u001a\u0004\u0008\\\u0010XR\u0011\u0010_\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008^\u0010>R\u0011\u0010a\u001a\u00020\u00168F\u00a2\u0006\u0006\u001a\u0004\u0008`\u0010XR\u0011\u0010c\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008b\u0010>R\u0011\u0010e\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008d\u0010>R\u0011\u0010g\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008f\u0010>R\u0011\u0010i\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008h\u0010>R\u0011\u0010k\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008j\u0010>R\u0011\u0010m\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008l\u0010>R\u0011\u0010o\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008n\u0010>R\u0011\u0010q\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008p\u0010>R\u0011\u0010s\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\u0008r\u0010OR\u0011\u0010u\u001a\u00020(8F\u00a2\u0006\u0006\u001a\u0004\u0008t\u0010;R\u0011\u0010w\u001a\u00020(8F\u00a2\u0006\u0006\u001a\u0004\u0008v\u0010;R\u0011\u0010y\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008x\u0010>R\u0011\u0010{\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\u0008z\u0010OR\u0011\u0010}\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\u0008|\u0010OR\u0011\u0010\u007f\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008~\u0010>R\u0013\u0010\u0081\u0001\u001a\u00020\u000c8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0080\u0001\u0010>R\u0013\u0010\u0083\u0001\u001a\u00020\u000c8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0082\u0001\u0010>R\u0013\u0010\u0085\u0001\u001a\u00020\u000c8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0084\u0001\u0010>R\u0013\u0010\u0087\u0001\u001a\u00020\u000c8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0086\u0001\u0010>R\u001b\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00160\u0088\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u0089\u0001\u0010\u008a\u0001R\u001b\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020\u00160\u0088\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u008c\u0001\u0010\u008a\u0001R\u0013\u0010\u008f\u0001\u001a\u00020\u000c8F\u00a2\u0006\u0007\u001a\u0005\u0008\u008e\u0001\u0010>R\u0013\u0010\u0091\u0001\u001a\u00020\u00168F\u00a2\u0006\u0007\u001a\u0005\u0008\u0090\u0001\u0010XR\u0013\u0010\u0093\u0001\u001a\u00020\u00168F\u00a2\u0006\u0007\u001a\u0005\u0008\u0092\u0001\u0010XR\u001b\u0010\u0097\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100\u0094\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u0095\u0001\u0010\u0096\u0001R\u0013\u0010\u0099\u0001\u001a\u00020\u000c8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0098\u0001\u0010>\u00a8\u0006\u009a\u0001"
    }
    d2 = {
        "Lcom/adguard/android/management/filtering/b$c;",
        "",
        "Landroid/content/Context;",
        "context",
        "LF5/f;",
        "localization",
        "Lm3/e;",
        "bus",
        "<init>",
        "(Landroid/content/Context;LF5/f;Lm3/e;)V",
        "Lcom/adguard/android/management/filtering/StealthModeLevel;",
        "stealthModeLevel",
        "",
        "customValue",
        "n0",
        "(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z",
        "",
        "l",
        "(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I",
        "r0",
        "o0",
        "g0",
        "",
        "i",
        "(Lcom/adguard/android/management/filtering/StealthModeLevel;Ljava/lang/String;)Ljava/lang/String;",
        "d0",
        "g",
        "e0",
        "h",
        "a",
        "b",
        "c",
        "k",
        "j",
        "m0",
        "l0",
        "p0",
        "f0",
        "d",
        "e",
        "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
        "f",
        "(Lcom/adguard/android/management/filtering/StealthModeLevel;Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
        "i0",
        "j0",
        "q0",
        "h0",
        "k0",
        "Landroid/content/Context;",
        "LF5/f;",
        "Lm3/e;",
        "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;",
        "kotlin.jvm.PlatformType",
        "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;",
        "defaultSettings",
        "Lcom/adguard/android/management/filtering/StealthModeLevel;",
        "defaultStealthModeLevel",
        "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
        "c0",
        "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
        "undecodableClientHelloSplitStrategy",
        "m",
        "()Z",
        "defaultAdBlockingEnabled",
        "r",
        "defaultAnnoyancesBlockingEnabled",
        "v",
        "defaultBrowsingSecurityEnabled",
        "",
        "w",
        "()J",
        "defaultBrowsingSecurityRecommendedUpdateTime",
        "Q",
        "defaultLanguageSpecificAdBlockingEnabled",
        "X",
        "defaultStealthModeEnabled",
        "T",
        "defaultSelfDestructingFirstPartyCookie",
        "G",
        "()I",
        "defaultFirstPartyCookiesTtlMin",
        "U",
        "defaultSelfDestructingThirdPartyCookie",
        "Y",
        "defaultThirdPartyCookiesTtlMin",
        "L",
        "defaultHideUserAgent",
        "B",
        "()Ljava/lang/String;",
        "defaultCustomUserAgent",
        "I",
        "defaultHideIpAddress",
        "H",
        "defaultHiddenIp",
        "J",
        "defaultHideRefererFromThirdParties",
        "A",
        "defaultCustomReferer",
        "s",
        "defaultBlockLocation",
        "t",
        "defaultBlockPushApi",
        "u",
        "defaultBlockWebRtc",
        "D",
        "defaultDisableThirdPartyRequestsAuthorization",
        "C",
        "defaultDisableCacheForThirdPartyRequests",
        "S",
        "defaultRemoveXClientDataHeader",
        "R",
        "defaultProtectFromDpi",
        "x",
        "defaultClientHelloSplitFragmentEnabled",
        "y",
        "defaultClientHelloSplitFragmentSize",
        "z",
        "defaultClientHelloSplitStrategy",
        "b0",
        "disabledClientHelloSplitStrategy",
        "N",
        "defaultHttpSplitFragmentEnabled",
        "O",
        "defaultHttpSplitFragmentSize",
        "W",
        "defaultSplitDelayMs",
        "M",
        "defaultHttpSpaceJuggling",
        "P",
        "defaultIncreaseFirstPacketSize",
        "V",
        "defaultSendDoNotTrackSignals",
        "K",
        "defaultHideSearchQuery",
        "Z",
        "defaultUserFiltersEnabled",
        "",
        "n",
        "()Ljava/util/List;",
        "defaultAllUserRules",
        "F",
        "defaultDisabledUserRules",
        "o",
        "defaultAllowListEnabled",
        "p",
        "defaultAllowListRules",
        "E",
        "defaultDisabledAllowListRules",
        "",
        "q",
        "()Ljava/util/Set;",
        "defaultAnnoyanceFilterIdsWithConsentReceived",
        "a0",
        "defaultWriteHar",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LF5/f;

.field public final c:Lm3/e;

.field public final d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

.field public final e:Lcom/adguard/android/management/filtering/StealthModeLevel;

.field public final f:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;


# direct methods
.method public constructor <init>(Landroid/content/Context;LF5/f;Lm3/e;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "localization"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "bus"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/adguard/android/management/filtering/b$c;->a:Landroid/content/Context;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/adguard/android/management/filtering/b$c;->b:LF5/f;

    .line 22
    .line 23
    iput-object p3, p0, Lcom/adguard/android/management/filtering/b$c;->c:Lm3/e;

    .line 24
    .line 25
    invoke-static {}, Lcom/adguard/corelibs/proxy/ProxyUtils;->getDefaultFilteringSettings()Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 30
    .line 31
    sget-object p1, Lcom/adguard/android/management/filtering/StealthModeLevel;->Standard:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 32
    .line 33
    iput-object p1, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 34
    .line 35
    sget-object p1, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;->TcpFixed:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 36
    .line 37
    iput-object p1, p0, Lcom/adguard/android/management/filtering/b$c;->f:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final A()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->h(Lcom/adguard/android/management/filtering/StealthModeLevel;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final B()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->i(Lcom/adguard/android/management/filtering/StealthModeLevel;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final C()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->j(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final D()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->k(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final E()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    return-object v0
.end method

.method public final F()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final G()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->getFirstPartyCookiesTtlMin()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->l(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final H()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->getHiddenIp()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "getHiddenIp(...)"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->g(Lcom/adguard/android/management/filtering/StealthModeLevel;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public final I()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->d0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final J()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->e0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final K()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->f0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final L()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->g0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final M()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->isHttpSpaceJugglingEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->h0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final N()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->i0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final O()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->getDefaultHttpSplitFragmentSize()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->j0(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final P()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->isIncreaseFirstPacketSizeEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->k0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final Q()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final R()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->l0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final S()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->m0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final T()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->n0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final U()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->o0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final V()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->p0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final W()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->getDefaultSplitDelayMs()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->q0(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final X()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final Y()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->getThirdPartyCookiesTtlMin()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->r0(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final Z()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final a(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq p1, v1, :cond_2

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    if-eq p1, v1, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    move p2, v0

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 p2, 0x0

    .line 36
    :goto_0
    return p2
.end method

.method public final a0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final b(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq p1, v1, :cond_2

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    if-eq p1, v1, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    move p2, v0

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 p2, 0x0

    .line 36
    :goto_0
    return p2
.end method

.method public final b0()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;->TcpFixed:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq p1, v1, :cond_2

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    if-eq p1, v1, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    move p2, v0

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 p2, 0x0

    .line 36
    :goto_0
    return p2
.end method

.method public final c0()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->f:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq p1, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    if-eq p1, v1, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    move p2, v0

    .line 34
    :goto_0
    return p2
.end method

.method public final d0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 1

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    if-eq p1, v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    const/4 p2, 0x0

    .line 34
    :goto_0
    return p2
.end method

.method public final e(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I
    .locals 2

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq p1, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    if-eq p1, v1, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    move p2, v0

    .line 34
    :goto_0
    return p2
.end method

.method public final e0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq p1, v1, :cond_2

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    if-eq p1, v1, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    move p2, v0

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 p2, 0x0

    .line 36
    :goto_0
    return p2
.end method

.method public final f(Lcom/adguard/android/management/filtering/StealthModeLevel;Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;
    .locals 1

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "customValue"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    aget p1, v0, p1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    if-eq p1, v0, :cond_1

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    if-eq p1, v0, :cond_1

    .line 24
    .line 25
    const/4 v0, 0x3

    .line 26
    if-eq p1, v0, :cond_1

    .line 27
    .line 28
    const/4 v0, 0x4

    .line 29
    if-ne p1, v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance p1, Le7/l;

    .line 33
    .line 34
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_1
    sget-object p1, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;->Companion:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy$Companion;

    .line 39
    .line 40
    iget-object p2, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 41
    .line 42
    invoke-virtual {p2}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->getDefaultChSplitStrategy()Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    const-string v0, "getDefaultChSplitStrategy(...)"

    .line 47
    .line 48
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p2}, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy$Companion;->toClientHelloSplitStrategy(Lcom/adguard/corelibs/proxy/SplitStrategy;)Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    :goto_0
    return-object p2
.end method

.method public final f0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq p1, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    if-eq p1, v1, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    move p2, v0

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 p2, 0x0

    .line 36
    :goto_0
    return p2
.end method

.method public final g(Lcom/adguard/android/management/filtering/StealthModeLevel;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "customValue"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    aget p1, v0, p1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    if-eq p1, v0, :cond_1

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    if-eq p1, v0, :cond_1

    .line 24
    .line 25
    const/4 v0, 0x3

    .line 26
    if-eq p1, v0, :cond_1

    .line 27
    .line 28
    const/4 v0, 0x4

    .line 29
    if-ne p1, v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance p1, Le7/l;

    .line 33
    .line 34
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_1
    iget-object p1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->getHiddenIp()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    const-string p1, "getHiddenIp(...)"

    .line 45
    .line 46
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    :goto_0
    return-object p2
.end method

.method public final g0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq p1, v1, :cond_2

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    if-eq p1, v1, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    move p2, v0

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 p2, 0x0

    .line 36
    :goto_0
    return p2
.end method

.method public final h(Lcom/adguard/android/management/filtering/StealthModeLevel;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "customValue"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    aget p1, v0, p1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    if-eq p1, v0, :cond_1

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    if-eq p1, v0, :cond_1

    .line 24
    .line 25
    const/4 v0, 0x3

    .line 26
    if-eq p1, v0, :cond_1

    .line 27
    .line 28
    const/4 v0, 0x4

    .line 29
    if-ne p1, v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance p1, Le7/l;

    .line 33
    .line 34
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_1
    const-string p2, ""

    .line 39
    .line 40
    :goto_0
    return-object p2
.end method

.method public final h0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 1

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    if-eq p1, v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    const/4 p2, 0x0

    .line 34
    :goto_0
    return p2
.end method

.method public final i(Lcom/adguard/android/management/filtering/StealthModeLevel;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "customValue"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    aget p1, v0, p1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    if-eq p1, v0, :cond_1

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    if-eq p1, v0, :cond_1

    .line 24
    .line 25
    const/4 v0, 0x3

    .line 26
    if-eq p1, v0, :cond_1

    .line 27
    .line 28
    const/4 v0, 0x4

    .line 29
    if-ne p1, v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance p1, Le7/l;

    .line 33
    .line 34
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_1
    const-string p2, ""

    .line 39
    .line 40
    :goto_0
    return-object p2
.end method

.method public final i0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq p1, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    if-eq p1, v1, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    move p2, v0

    .line 34
    :goto_0
    return p2
.end method

.method public final j(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 1

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    if-eq p1, v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    const/4 p2, 0x0

    .line 34
    :goto_0
    return p2
.end method

.method public final j0(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I
    .locals 2

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq p1, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    if-eq p1, v1, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    move p2, v0

    .line 34
    :goto_0
    return p2
.end method

.method public final k(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 1

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    if-eq p1, v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    const/4 p2, 0x0

    .line 34
    :goto_0
    return p2
.end method

.method public final k0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 1

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    if-eq p1, v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    const/4 p2, 0x0

    .line 34
    :goto_0
    return p2
.end method

.method public final l(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I
    .locals 1

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    if-eq p1, v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    iget-object p1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->getFirstPartyCookiesTtlMin()I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    :goto_0
    return p2
.end method

.method public final l0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 1

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    if-eq p1, v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    const/4 p2, 0x0

    .line 34
    :goto_0
    return p2
.end method

.method public final m()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final m0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq p1, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    if-eq p1, v1, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    move p2, v0

    .line 34
    :goto_0
    return p2
.end method

.method public final n()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final n0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 1

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    if-eq p1, v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    const/4 p2, 0x0

    .line 34
    :goto_0
    return p2
.end method

.method public final o()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final o0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq p1, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    if-eq p1, v1, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    move p2, v0

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 p2, 0x0

    .line 36
    :goto_0
    return p2
.end method

.method public final p()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    return-object v0
.end method

.method public final p0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq p1, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    if-eq p1, v1, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    move p2, v0

    .line 34
    :goto_0
    return p2
.end method

.method public final q()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/V;->d()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final q0(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I
    .locals 1

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    if-eq p1, v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    iget-object p1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->getDefaultSplitDelayMs()I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    :goto_0
    return p2
.end method

.method public final r()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final r0(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I
    .locals 1

    .line 1
    const-string v0, "stealthModeLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    if-eq p1, v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    iget-object p1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->getThirdPartyCookiesTtlMin()I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    :goto_0
    return p2
.end method

.method public final s()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->a(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final t()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->b(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final u()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->c(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final v()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final w()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public final x()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->d(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final y()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->getDefaultChSplitFragmentSize()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->e(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final z()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;->Companion:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy$Companion;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->getDefaultChSplitStrategy()Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "getDefaultChSplitStrategy(...)"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy$Companion;->toClientHelloSplitStrategy(Lcom/adguard/corelibs/proxy/SplitStrategy;)Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method
