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
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0019\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\t\n\u0002\u0008C\n\u0002\u0010 \n\u0002\u0008\u000e\u0008\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001d\u0010\u000e\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0014\u0010\u000fJ\u001d\u0010\u0015\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0015\u0010\u000fJ\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0019\u0010\u000fJ\u001d\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001b\u0010\u000fJ\u001d\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001d\u0010\u000fJ\u001d\u0010\u001e\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001e\u0010\u000fJ\u001d\u0010\u001f\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001f\u0010\u000fJ\u001d\u0010 \u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008 \u0010\u000fJ\u001d\u0010!\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008!\u0010\u000fJ\u001d\u0010\"\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\"\u0010\u000fJ\u001d\u0010#\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008#\u0010\u000fJ\u001d\u0010$\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008$\u0010\u000fJ\u001d\u0010%\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008%\u0010\u000fJ\u001d\u0010&\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008&\u0010\u000fJ\u001d\u0010\'\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\'\u0010\u0012J\u001d\u0010(\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008(\u0010\u000fJ\u001d\u0010)\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010\u00a2\u0006\u0004\u0008)\u0010\u0012J\u001d\u0010*\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010\u00a2\u0006\u0004\u0008*\u0010\u0012J\u001d\u0010+\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008+\u0010\u000fJ\u001d\u0010,\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008,\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010/R\u001c\u00103\u001a\n 1*\u0004\u0018\u000100008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u00102R\u0014\u00105\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u00104R\u0017\u0010:\u001a\u0002068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u00107\u001a\u0004\u00088\u00109R\u0011\u0010=\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008;\u0010<R\u0011\u0010?\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008>\u0010<R\u0011\u0010A\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008@\u0010<R\u0011\u0010E\u001a\u00020B8F\u00a2\u0006\u0006\u001a\u0004\u0008C\u0010DR\u0011\u0010G\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008F\u0010<R\u0011\u0010I\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008H\u0010<R\u0011\u0010K\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008J\u0010<R\u0011\u0010N\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\u0008L\u0010MR\u0011\u0010P\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008O\u0010<R\u0011\u0010R\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\u0008Q\u0010MR\u0011\u0010T\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008S\u0010<R\u0011\u0010W\u001a\u00020\u00168F\u00a2\u0006\u0006\u001a\u0004\u0008U\u0010VR\u0011\u0010Y\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008X\u0010<R\u0011\u0010[\u001a\u00020\u00168F\u00a2\u0006\u0006\u001a\u0004\u0008Z\u0010VR\u0011\u0010]\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008\\\u0010<R\u0011\u0010_\u001a\u00020\u00168F\u00a2\u0006\u0006\u001a\u0004\u0008^\u0010VR\u0011\u0010a\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008`\u0010<R\u0011\u0010c\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008b\u0010<R\u0011\u0010e\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008d\u0010<R\u0011\u0010g\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008f\u0010<R\u0011\u0010i\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008h\u0010<R\u0011\u0010k\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008j\u0010<R\u0011\u0010m\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008l\u0010<R\u0011\u0010o\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008n\u0010<R\u0011\u0010q\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\u0008p\u0010MR\u0011\u0010s\u001a\u0002068F\u00a2\u0006\u0006\u001a\u0004\u0008r\u00109R\u0011\u0010u\u001a\u0002068F\u00a2\u0006\u0006\u001a\u0004\u0008t\u00109R\u0011\u0010w\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008v\u0010<R\u0011\u0010y\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\u0008x\u0010MR\u0011\u0010{\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\u0008z\u0010MR\u0011\u0010}\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008|\u0010<R\u0011\u0010\u007f\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008~\u0010<R\u0013\u0010\u0081\u0001\u001a\u00020\u000c8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0080\u0001\u0010<R\u0013\u0010\u0083\u0001\u001a\u00020\u000c8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0082\u0001\u0010<R\u0013\u0010\u0085\u0001\u001a\u00020\u000c8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0084\u0001\u0010<R\u001b\u0010\u0089\u0001\u001a\t\u0012\u0004\u0012\u00020\u00160\u0086\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u0087\u0001\u0010\u0088\u0001R\u001b\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00160\u0086\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u008a\u0001\u0010\u0088\u0001R\u0013\u0010\u008d\u0001\u001a\u00020\u000c8F\u00a2\u0006\u0007\u001a\u0005\u0008\u008c\u0001\u0010<R\u0013\u0010\u008f\u0001\u001a\u00020\u00168F\u00a2\u0006\u0007\u001a\u0005\u0008\u008e\u0001\u0010VR\u0013\u0010\u0091\u0001\u001a\u00020\u00168F\u00a2\u0006\u0007\u001a\u0005\u0008\u0090\u0001\u0010VR\u0013\u0010\u0093\u0001\u001a\u00020\u000c8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0092\u0001\u0010<\u00a8\u0006\u0094\u0001"
    }
    d2 = {
        "Lcom/adguard/android/management/filtering/b$c;",
        "",
        "Landroid/content/Context;",
        "context",
        "LB4/f;",
        "localization",
        "Lp2/e;",
        "bus",
        "<init>",
        "(Landroid/content/Context;LB4/f;Lp2/e;)V",
        "Lcom/adguard/android/management/filtering/StealthModeLevel;",
        "stealthModeLevel",
        "",
        "customValue",
        "l0",
        "(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z",
        "",
        "k",
        "(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I",
        "p0",
        "m0",
        "e0",
        "",
        "h",
        "(Lcom/adguard/android/management/filtering/StealthModeLevel;Ljava/lang/String;)Ljava/lang/String;",
        "b0",
        "f",
        "c0",
        "g",
        "a",
        "b",
        "c",
        "j",
        "i",
        "k0",
        "j0",
        "n0",
        "d0",
        "d",
        "e",
        "g0",
        "h0",
        "o0",
        "f0",
        "i0",
        "Landroid/content/Context;",
        "LB4/f;",
        "Lp2/e;",
        "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;",
        "kotlin.jvm.PlatformType",
        "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;",
        "defaultSettings",
        "Lcom/adguard/android/management/filtering/StealthModeLevel;",
        "defaultStealthModeLevel",
        "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
        "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
        "a0",
        "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
        "undecodableClientHelloSplitStrategy",
        "l",
        "()Z",
        "defaultAdBlockingEnabled",
        "p",
        "defaultAnnoyancesBlockingEnabled",
        "t",
        "defaultBrowsingSecurityEnabled",
        "",
        "u",
        "()J",
        "defaultBrowsingSecurityRecommendedUpdateTime",
        "O",
        "defaultLanguageSpecificAdBlockingEnabled",
        "V",
        "defaultStealthModeEnabled",
        "R",
        "defaultSelfDestructingFirstPartyCookie",
        "E",
        "()I",
        "defaultFirstPartyCookiesTtlMin",
        "S",
        "defaultSelfDestructingThirdPartyCookie",
        "W",
        "defaultThirdPartyCookiesTtlMin",
        "J",
        "defaultHideUserAgent",
        "z",
        "()Ljava/lang/String;",
        "defaultCustomUserAgent",
        "G",
        "defaultHideIpAddress",
        "F",
        "defaultHiddenIp",
        "H",
        "defaultHideRefererFromThirdParties",
        "y",
        "defaultCustomReferer",
        "q",
        "defaultBlockLocation",
        "r",
        "defaultBlockPushApi",
        "s",
        "defaultBlockWebRtc",
        "B",
        "defaultDisableThirdPartyRequestsAuthorization",
        "A",
        "defaultDisableCacheForThirdPartyRequests",
        "Q",
        "defaultRemoveXClientDataHeader",
        "P",
        "defaultProtectFromDpi",
        "v",
        "defaultClientHelloSplitFragmentEnabled",
        "w",
        "defaultClientHelloSplitFragmentSize",
        "x",
        "defaultClientHelloSplitStrategy",
        "Z",
        "disabledClientHelloSplitStrategy",
        "L",
        "defaultHttpSplitFragmentEnabled",
        "M",
        "defaultHttpSplitFragmentSize",
        "U",
        "defaultSplitDelayMs",
        "K",
        "defaultHttpSpaceJuggling",
        "N",
        "defaultIncreaseFirstPacketSize",
        "T",
        "defaultSendDoNotTrackSignals",
        "I",
        "defaultHideSearchQuery",
        "X",
        "defaultUserFiltersEnabled",
        "",
        "m",
        "()Ljava/util/List;",
        "defaultAllUserRules",
        "D",
        "defaultDisabledUserRules",
        "n",
        "defaultAllowListEnabled",
        "o",
        "defaultAllowListRules",
        "C",
        "defaultDisabledAllowListRules",
        "Y",
        "defaultWriteHar",
        "base_tvRelease"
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

.field public final b:LB4/f;

.field public final c:Lp2/e;

.field public final d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

.field public final e:Lcom/adguard/android/management/filtering/StealthModeLevel;

.field public final f:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;


# direct methods
.method public constructor <init>(Landroid/content/Context;LB4/f;Lp2/e;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "localization"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "bus"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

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
    iput-object p2, p0, Lcom/adguard/android/management/filtering/b$c;->b:LB4/f;

    .line 22
    .line 23
    iput-object p3, p0, Lcom/adguard/android/management/filtering/b$c;->c:Lp2/e;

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
.method public final A()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->i(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final B()Z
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

.method public final C()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    return-object v0
.end method

.method public final D()Ljava/util/List;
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
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final E()I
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
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->k(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final F()Ljava/lang/String;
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
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->f(Lcom/adguard/android/management/filtering/StealthModeLevel;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public final G()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->b0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final H()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->c0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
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
    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->isHttpSpaceJugglingEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->f0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final L()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->g0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final M()I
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
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->h0(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I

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
    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->isIncreaseFirstPacketSizeEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->i0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final O()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final P()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->j0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final Q()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->k0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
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

.method public final U()I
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
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->o0(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final V()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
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
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->getThirdPartyCookiesTtlMin()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->p0(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I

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
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final Y()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final Z()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;->TcpFixed:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 2
    .line 3
    return-object v0
.end method

.method public final a(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_2

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq p1, v1, :cond_2

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    if-eq p1, v1, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    move p2, v0

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 p2, 0x0

    .line 37
    :goto_0
    return p2
.end method

.method public final a0()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->f:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_2

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq p1, v1, :cond_2

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    if-eq p1, v1, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    move p2, v0

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 p2, 0x0

    .line 37
    :goto_0
    return p2
.end method

.method public final b0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 1

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x2

    .line 19
    if-eq p1, v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x3

    .line 22
    if-eq p1, v0, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    const/4 p2, 0x0

    .line 35
    :goto_0
    return p2
.end method

.method public final c(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_2

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq p1, v1, :cond_2

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    if-eq p1, v1, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    move p2, v0

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 p2, 0x0

    .line 37
    :goto_0
    return p2
.end method

.method public final c0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_2

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq p1, v1, :cond_2

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    if-eq p1, v1, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    move p2, v0

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 p2, 0x0

    .line 37
    :goto_0
    return p2
.end method

.method public final d(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq p1, v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    if-eq p1, v1, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    move p2, v0

    .line 35
    :goto_0
    return p2
.end method

.method public final d0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_2

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq p1, v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    if-eq p1, v1, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    move p2, v0

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 p2, 0x0

    .line 37
    :goto_0
    return p2
.end method

.method public final e(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I
    .locals 2

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq p1, v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    if-eq p1, v1, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    move p2, v0

    .line 35
    :goto_0
    return p2
.end method

.method public final e0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_2

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq p1, v1, :cond_2

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    if-eq p1, v1, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    move p2, v0

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 p2, 0x0

    .line 37
    :goto_0
    return p2
.end method

.method public final f(Lcom/adguard/android/management/filtering/StealthModeLevel;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "customValue"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    aget p1, v0, p1

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    if-eq p1, v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x2

    .line 24
    if-eq p1, v0, :cond_1

    .line 25
    .line 26
    const/4 v0, 0x3

    .line 27
    if-eq p1, v0, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x4

    .line 30
    if-ne p1, v0, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance p1, Lm6/l;

    .line 34
    .line 35
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 36
    .line 37
    .line 38
    throw p1

    .line 39
    :cond_1
    iget-object p1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->getHiddenIp()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    const-string p1, "getHiddenIp(...)"

    .line 46
    .line 47
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    return-object p2
.end method

.method public final f0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 1

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x2

    .line 19
    if-eq p1, v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x3

    .line 22
    if-eq p1, v0, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    const/4 p2, 0x0

    .line 35
    :goto_0
    return p2
.end method

.method public final g(Lcom/adguard/android/management/filtering/StealthModeLevel;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "customValue"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    aget p1, v0, p1

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    if-eq p1, v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x2

    .line 24
    if-eq p1, v0, :cond_1

    .line 25
    .line 26
    const/4 v0, 0x3

    .line 27
    if-eq p1, v0, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x4

    .line 30
    if-ne p1, v0, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance p1, Lm6/l;

    .line 34
    .line 35
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 36
    .line 37
    .line 38
    throw p1

    .line 39
    :cond_1
    const-string p2, ""

    .line 40
    .line 41
    :goto_0
    return-object p2
.end method

.method public final g0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq p1, v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    if-eq p1, v1, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    move p2, v0

    .line 35
    :goto_0
    return p2
.end method

.method public final h(Lcom/adguard/android/management/filtering/StealthModeLevel;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "customValue"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    aget p1, v0, p1

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    if-eq p1, v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x2

    .line 24
    if-eq p1, v0, :cond_1

    .line 25
    .line 26
    const/4 v0, 0x3

    .line 27
    if-eq p1, v0, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x4

    .line 30
    if-ne p1, v0, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance p1, Lm6/l;

    .line 34
    .line 35
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 36
    .line 37
    .line 38
    throw p1

    .line 39
    :cond_1
    const-string p2, ""

    .line 40
    .line 41
    :goto_0
    return-object p2
.end method

.method public final h0(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I
    .locals 2

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq p1, v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    if-eq p1, v1, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    move p2, v0

    .line 35
    :goto_0
    return p2
.end method

.method public final i(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 1

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x2

    .line 19
    if-eq p1, v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x3

    .line 22
    if-eq p1, v0, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    const/4 p2, 0x0

    .line 35
    :goto_0
    return p2
.end method

.method public final i0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 1

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x2

    .line 19
    if-eq p1, v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x3

    .line 22
    if-eq p1, v0, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    const/4 p2, 0x0

    .line 35
    :goto_0
    return p2
.end method

.method public final j(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 1

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x2

    .line 19
    if-eq p1, v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x3

    .line 22
    if-eq p1, v0, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    const/4 p2, 0x0

    .line 35
    :goto_0
    return p2
.end method

.method public final j0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 1

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x2

    .line 19
    if-eq p1, v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x3

    .line 22
    if-eq p1, v0, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    const/4 p2, 0x0

    .line 35
    :goto_0
    return p2
.end method

.method public final k(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I
    .locals 1

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x2

    .line 19
    if-eq p1, v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x3

    .line 22
    if-eq p1, v0, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    iget-object p1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->getFirstPartyCookiesTtlMin()I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    :goto_0
    return p2
.end method

.method public final k0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq p1, v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    if-eq p1, v1, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    move p2, v0

    .line 35
    :goto_0
    return p2
.end method

.method public final l()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final l0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 1

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x2

    .line 19
    if-eq p1, v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x3

    .line 22
    if-eq p1, v0, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    const/4 p2, 0x0

    .line 35
    :goto_0
    return p2
.end method

.method public final m()Ljava/util/List;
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
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final m0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_2

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq p1, v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    if-eq p1, v1, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    move p2, v0

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 p2, 0x0

    .line 37
    :goto_0
    return p2
.end method

.method public final n()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final n0(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z
    .locals 2

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq p1, v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    if-eq p1, v1, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    move p2, v0

    .line 35
    :goto_0
    return p2
.end method

.method public final o()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    return-object v0
.end method

.method public final o0(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I
    .locals 1

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x2

    .line 19
    if-eq p1, v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x3

    .line 22
    if-eq p1, v0, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    iget-object p1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->getDefaultSplitDelayMs()I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    :goto_0
    return p2
.end method

.method public final p()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final p0(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I
    .locals 1

    .line 1
    const-string/jumbo v0, "stealthModeLevel"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/adguard/android/management/filtering/b$c$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v0, p1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x2

    .line 19
    if-eq p1, v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x3

    .line 22
    if-eq p1, v0, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Lm6/l;

    .line 29
    .line 30
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    iget-object p1, p0, Lcom/adguard/android/management/filtering/b$c;->d:Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;->getThirdPartyCookiesTtlMin()I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    :goto_0
    return p2
.end method

.method public final q()Z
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

.method public final r()Z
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

.method public final s()Z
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

.method public final t()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final u()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public final v()Z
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

.method public final w()I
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

.method public final x()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;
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
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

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

.method public final y()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$c;->e:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/management/filtering/b$c;->g(Lcom/adguard/android/management/filtering/StealthModeLevel;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final z()Ljava/lang/String;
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
