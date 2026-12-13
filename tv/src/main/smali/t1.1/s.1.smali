.class public final Lt1/s;
.super Ljava/lang/Object;
.source "FilteringSettingsStorageImpl.kt"

# interfaces
.implements Lt1/r;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0013\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u0008\n\u0002\u0008\u0010\n\u0002\u0010\u000e\n\u0002\u0008@\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007R.\u0010\u0010\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u000fR.\u0010\u0013\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010\u000b\u001a\u0004\u0008\u0011\u0010\r\"\u0004\u0008\u0012\u0010\u000fR.\u0010\u0017\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010\u000b\u001a\u0004\u0008\u0015\u0010\r\"\u0004\u0008\u0016\u0010\u000fR.\u0010\u001b\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010\u000b\u001a\u0004\u0008\u0019\u0010\r\"\u0004\u0008\u001a\u0010\u000fR.\u0010\"\u001a\u0004\u0018\u00010\u001c2\u0008\u0010\t\u001a\u0004\u0018\u00010\u001c8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 \"\u0004\u0008\u0014\u0010!R\u001a\u0010(\u001a\u00020#8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'R.\u0010+\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010\u000b\u001a\u0004\u0008)\u0010\r\"\u0004\u0008*\u0010\u000fR.\u0010/\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008,\u0010\u000b\u001a\u0004\u0008-\u0010\r\"\u0004\u0008.\u0010\u000fR.\u00107\u001a\u0004\u0018\u0001002\u0008\u0010\t\u001a\u0004\u0018\u0001008V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00081\u00102\u001a\u0004\u00083\u00104\"\u0004\u00085\u00106R.\u0010:\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00088\u0010\u000b\u001a\u0004\u0008\u001d\u0010\r\"\u0004\u00089\u0010\u000fR.\u0010=\u001a\u0004\u0018\u0001002\u0008\u0010\t\u001a\u0004\u0018\u0001008V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008;\u00102\u001a\u0004\u0008$\u00104\"\u0004\u0008<\u00106R.\u0010@\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008&\u0010\u000b\u001a\u0004\u0008>\u0010\r\"\u0004\u0008?\u0010\u000fR.\u0010G\u001a\u0004\u0018\u00010A2\u0008\u0010\t\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008-\u0010B\u001a\u0004\u0008C\u0010D\"\u0004\u0008E\u0010FR.\u0010J\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008H\u0010\u000b\u001a\u0004\u0008\u0006\u0010\r\"\u0004\u0008I\u0010\u000fR.\u0010N\u001a\u0004\u0018\u00010A2\u0008\u0010\t\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008K\u0010B\u001a\u0004\u0008L\u0010D\"\u0004\u0008M\u0010FR.\u0010Q\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0019\u0010\u000b\u001a\u0004\u0008O\u0010\r\"\u0004\u0008P\u0010\u000fR.\u0010S\u001a\u0004\u0018\u00010A2\u0008\u0010\t\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00083\u0010B\u001a\u0004\u00088\u0010D\"\u0004\u0008R\u0010FR.\u0010V\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008*\u0010\u000b\u001a\u0004\u0008T\u0010\r\"\u0004\u0008U\u0010\u000fR.\u0010Z\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008W\u0010\u000b\u001a\u0004\u0008X\u0010\r\"\u0004\u0008Y\u0010\u000fR.\u0010\\\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010\u000b\u001a\u0004\u0008\u0018\u0010\r\"\u0004\u0008[\u0010\u000fR.\u0010_\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008]\u0010\u000b\u001a\u0004\u00081\u0010\r\"\u0004\u0008^\u0010\u000fR.\u0010c\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008`\u0010\u000b\u001a\u0004\u0008a\u0010\r\"\u0004\u0008b\u0010\u000fR.\u0010g\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008d\u0010\u000b\u001a\u0004\u0008e\u0010\r\"\u0004\u0008f\u0010\u000fR.\u0010i\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008T\u0010\u000b\u001a\u0004\u0008W\u0010\r\"\u0004\u0008h\u0010\u000fR.\u0010l\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008j\u0010\u000b\u001a\u0004\u0008K\u0010\r\"\u0004\u0008k\u0010\u000fR.\u0010o\u001a\u0004\u0018\u0001002\u0008\u0010\t\u001a\u0004\u0018\u0001008V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008m\u00102\u001a\u0004\u0008H\u00104\"\u0004\u0008n\u00106R.\u0010r\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008p\u0010\u000b\u001a\u0004\u0008,\u0010\r\"\u0004\u0008q\u0010\u000fR.\u0010t\u001a\u0004\u0018\u0001002\u0008\u0010\t\u001a\u0004\u0018\u0001008V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008X\u00102\u001a\u0004\u0008d\u00104\"\u0004\u0008s\u00106R.\u0010v\u001a\u0004\u0018\u0001002\u0008\u0010\t\u001a\u0004\u0018\u0001008V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008L\u00102\u001a\u0004\u0008`\u00104\"\u0004\u0008u\u00106R.\u0010y\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008w\u0010\u000b\u001a\u0004\u0008;\u0010\r\"\u0004\u0008x\u0010\u000fR.\u0010|\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008e\u0010\u000b\u001a\u0004\u0008z\u0010\r\"\u0004\u0008{\u0010\u000fR.\u0010~\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008z\u0010\u000b\u001a\u0004\u0008m\u0010\r\"\u0004\u0008}\u0010\u000fR/\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008>\u0010\u000b\u001a\u0004\u0008\n\u0010\r\"\u0004\u0008\u007f\u0010\u000fR/\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010\u000b\u001a\u0004\u0008w\u0010\r\"\u0004\u0008j\u0010\u000fR.\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0082\u00012\t\u0010\t\u001a\u0005\u0018\u00010\u0082\u00018V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008]\u0010\u0083\u0001\"\u0006\u0008\u0084\u0001\u0010\u0085\u0001R$\u0010\u0089\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0082\u0001\u0012\u0004\u0012\u0002000\u0087\u00018VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008p\u0010\u0088\u0001\u00a8\u0006\u008a\u0001"
    }
    d2 = {
        "Lt1/s;",
        "Lt1/r;",
        "Lr3/b;",
        "prefsAdapter",
        "<init>",
        "(Lr3/b;)V",
        "a",
        "Lr3/b;",
        "",
        "value",
        "b",
        "Ljava/lang/Boolean;",
        "u",
        "()Ljava/lang/Boolean;",
        "h",
        "(Ljava/lang/Boolean;)V",
        "adBlockingEnabled",
        "c",
        "setAnnoyancesBlockingEnabled",
        "annoyancesBlockingEnabled",
        "d",
        "m0",
        "I",
        "browsingSecurityEnabled",
        "e",
        "q",
        "setLanguageSpecificAdBlockingEnabled",
        "languageSpecificAdBlockingEnabled",
        "",
        "f",
        "Ljava/lang/Long;",
        "g0",
        "()Ljava/lang/Long;",
        "(Ljava/lang/Long;)V",
        "browsingSecurityRecommendedUpdateTime",
        "Lcom/adguard/android/storage/FilteringQuality;",
        "g",
        "Lcom/adguard/android/storage/FilteringQuality;",
        "m",
        "()Lcom/adguard/android/storage/FilteringQuality;",
        "filteringQuality",
        "b0",
        "s",
        "stealthModeEnabled",
        "i",
        "n",
        "setSelfDestructingFirstPartyCookie",
        "selfDestructingFirstPartyCookie",
        "",
        "j",
        "Ljava/lang/Integer;",
        "r",
        "()Ljava/lang/Integer;",
        "setFirstPartyCookieValue",
        "(Ljava/lang/Integer;)V",
        "firstPartyCookieValue",
        "k",
        "setSelfDestructingThirdPartyCookie",
        "selfDestructingThirdPartyCookie",
        "l",
        "setThirdPartyCookieValue",
        "thirdPartyCookieValue",
        "H",
        "setHideUserAgent",
        "hideUserAgent",
        "",
        "Ljava/lang/String;",
        "J",
        "()Ljava/lang/String;",
        "setCustomUserAgent",
        "(Ljava/lang/String;)V",
        "customUserAgent",
        "o",
        "setHideIpAddress",
        "hideIpAddress",
        "p",
        "D",
        "setCustomIpAddress",
        "customIpAddress",
        "K",
        "setHideRefererFromThirdParties",
        "hideRefererFromThirdParties",
        "setCustomReferer",
        "customReferer",
        "y",
        "setBlockLocation",
        "blockLocation",
        "t",
        "C",
        "setBlockPushApi",
        "blockPushApi",
        "setBlockWebRtc",
        "blockWebRtc",
        "v",
        "setDisableThirdPartyRequestsAuthorization",
        "disableThirdPartyRequestsAuthorization",
        "w",
        "L",
        "setDisableCacheForThirdPartyRequests",
        "disableCacheForThirdPartyRequests",
        "x",
        "F",
        "setRemoveXClientDataHeader",
        "removeXClientDataHeader",
        "setProtectFromDpi",
        "protectFromDpi",
        "z",
        "setHttpSplitFragmentEnabled",
        "httpSplitFragmentEnabled",
        "A",
        "setHttpSplitFragmentSize",
        "httpSplitFragmentSize",
        "B",
        "setClientHelloSplitFragmentEnabled",
        "clientHelloSplitFragmentEnabled",
        "setClientHelloSplitFragmentSize",
        "clientHelloSplitFragmentSize",
        "setSplitDelayMs",
        "splitDelayMs",
        "E",
        "setHttpSpaceJuggling",
        "httpSpaceJuggling",
        "G",
        "setIncreaseFirstPacketSize",
        "increaseFirstPacketSize",
        "setSendDoNotTrackSignals",
        "sendDoNotTrackSignals",
        "setHideSearchQuery",
        "hideSearchQuery",
        "writeHar",
        "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
        "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
        "setClientHelloSplitStrategy",
        "(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V",
        "clientHelloSplitStrategy",
        "Lh3/a;",
        "()Lh3/a;",
        "storedClientHelloSplitStrategy",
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
.field public A:Ljava/lang/Integer;

.field public B:Ljava/lang/Boolean;

.field public C:Ljava/lang/Integer;

.field public D:Ljava/lang/Integer;

.field public E:Ljava/lang/Boolean;

.field public F:Ljava/lang/Boolean;

.field public G:Ljava/lang/Boolean;

.field public H:Ljava/lang/Boolean;

.field public I:Ljava/lang/Boolean;

.field public final a:Lr3/b;

.field public b:Ljava/lang/Boolean;

.field public c:Ljava/lang/Boolean;

.field public d:Ljava/lang/Boolean;

.field public e:Ljava/lang/Boolean;

.field public f:Ljava/lang/Long;

.field public final g:Lcom/adguard/android/storage/FilteringQuality;

.field public h:Ljava/lang/Boolean;

.field public i:Ljava/lang/Boolean;

.field public j:Ljava/lang/Integer;

.field public k:Ljava/lang/Boolean;

.field public l:Ljava/lang/Integer;

.field public m:Ljava/lang/Boolean;

.field public n:Ljava/lang/String;

.field public o:Ljava/lang/Boolean;

.field public p:Ljava/lang/String;

.field public q:Ljava/lang/Boolean;

.field public r:Ljava/lang/String;

.field public s:Ljava/lang/Boolean;

.field public t:Ljava/lang/Boolean;

.field public u:Ljava/lang/Boolean;

.field public v:Ljava/lang/Boolean;

.field public w:Ljava/lang/Boolean;

.field public x:Ljava/lang/Boolean;

.field public y:Ljava/lang/Boolean;

.field public z:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(Lr3/b;)V
    .locals 1

    .line 1
    const-string v0, "prefsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lt1/s;->a:Lr3/b;

    .line 10
    .line 11
    sget-object p1, Lcom/adguard/android/storage/FilteringQuality;->Full:Lcom/adguard/android/storage/FilteringQuality;

    .line 12
    .line 13
    iput-object p1, p0, Lt1/s;->g:Lcom/adguard/android/storage/FilteringQuality;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public A()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->SendDoNotTrackSignals:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->G:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public B()Lh3/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lh3/a<",
            "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->ClientHelloSplitStrategy:Lo1/p;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;->Companion:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy$Companion;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->k(Lh3/c;Lt4/e$a;)Lh3/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public C()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->BlockPushApi:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->t:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public D()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->CustomIpAddress:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->p:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->c(Lh3/c;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public E()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->WriteHAR:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->I:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public F()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->RemoveXClientDataHeader:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->x:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public G()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->IncreaseFirstPacketSize:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->F:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public H()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->HideUserAgent:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->m:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public I(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->BrowsingSecurityEnabled:Lo1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lr3/b;->q(Lh3/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public J()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->CustomUserAgent:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->n:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->c(Lh3/c;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public K()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->HideRefererFromThirdParties:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->q:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public L()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DisableCacheForThirdPartyRequests:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->w:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public a()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->HideIpAddress:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->o:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public b()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->HideSearchQuery:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->H:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public b0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->StealthModeEnabled:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->h:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public c()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->AnnoyancesEnabled:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->c:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public d(Ljava/lang/Long;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->BrowsingSecurityRecommendedUpdateTime:Lo1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lr3/b;->g(Lh3/c;Ljava/lang/Long;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public e()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->BlockWebRtc:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->u:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public f()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->SelfDestructingThirdPartyCookie:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->k:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public g()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->ThirdPartyCookieValue:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->l:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->p(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public g0()Ljava/lang/Long;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->BrowsingSecurityRecommendedUpdateTime:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->f:Ljava/lang/Long;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->e(Lh3/c;Ljava/lang/Long;)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public h(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->AdBlockingEnabled:Lo1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lr3/b;->q(Lh3/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public i()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->ClientHelloSplitFragmentEnabled:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->B:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public j()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DisableThirdPartyRequestsAuthorization:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->v:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public k()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->CustomReferer:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->r:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->c(Lh3/c;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public l()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->HttpSpaceJuggling:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->E:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public m()Lcom/adguard/android/storage/FilteringQuality;
    .locals 1

    .line 1
    iget-object v0, p0, Lt1/s;->g:Lcom/adguard/android/storage/FilteringQuality;

    .line 2
    .line 3
    return-object v0
.end method

.method public m0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->BrowsingSecurityEnabled:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->d:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public n()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->SelfDestructingFirstPartyCookie:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->i:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public o()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->HttpSplitFragmentSize:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->A:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->p(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public p()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->HttpSplitFragmentEnabled:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->z:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public q()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->LanguageSpecificAdBlockingEnabled:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->e:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public r()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->FirstPartyCookieValue:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->j:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->p(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public s(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->StealthModeEnabled:Lo1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lr3/b;->q(Lh3/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public t()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->ProtectFromDpi:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->y:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public u()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->AdBlockingEnabled:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->b:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public v()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lt1/s;->B()Lh3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lh3/a;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 10
    .line 11
    return-object v0
.end method

.method public w()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->SplitDelayMs:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->D:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->p(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public x()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->ClientHelloSplitFragmentSize:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->C:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->p(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public y()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->BlockLocation:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/s;->s:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public z(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lt1/s;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->WriteHAR:Lo1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lr3/b;->q(Lh3/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
