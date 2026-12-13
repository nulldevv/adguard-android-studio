.class public final LE1/s;
.super Ljava/lang/Object;
.source "FilteringSettingsStorageImpl.kt"

# interfaces
.implements LE1/r;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0014\n\u0002\u0010\t\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0010\u0008\n\u0002\u0008\u0013\n\u0002\u0010\u000e\n\u0002\u0008U\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007R.\u0010\u0010\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u000fR.\u0010\u0014\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010\u000b\u001a\u0004\u0008\u0012\u0010\r\"\u0004\u0008\u0013\u0010\u000fR.\u0010\u0018\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0015\u0010\u000b\u001a\u0004\u0008\u0016\u0010\r\"\u0004\u0008\u0017\u0010\u000fR.\u0010\u001c\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0019\u0010\u000b\u001a\u0004\u0008\u001a\u0010\r\"\u0004\u0008\u001b\u0010\u000fR.\u0010$\u001a\u0004\u0018\u00010\u001d2\u0008\u0010\t\u001a\u0004\u0018\u00010\u001d8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008 \u0010!\"\u0004\u0008\"\u0010#R\u001a\u0010*\u001a\u00020%8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008&\u0010\'\u001a\u0004\u0008(\u0010)R.\u0010.\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008+\u0010\u000b\u001a\u0004\u0008,\u0010\r\"\u0004\u0008-\u0010\u000fR.\u00102\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008/\u0010\u000b\u001a\u0004\u00080\u0010\r\"\u0004\u00081\u0010\u000fR.\u0010:\u001a\u0004\u0018\u0001032\u0008\u0010\t\u001a\u0004\u0018\u0001038V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00084\u00105\u001a\u0004\u00086\u00107\"\u0004\u00088\u00109R.\u0010>\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008;\u0010\u000b\u001a\u0004\u0008<\u0010\r\"\u0004\u0008=\u0010\u000fR.\u0010B\u001a\u0004\u0018\u0001032\u0008\u0010\t\u001a\u0004\u0018\u0001038V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008?\u00105\u001a\u0004\u0008@\u00107\"\u0004\u0008A\u00109R.\u0010F\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008C\u0010\u000b\u001a\u0004\u0008D\u0010\r\"\u0004\u0008E\u0010\u000fR.\u0010N\u001a\u0004\u0018\u00010G2\u0008\u0010\t\u001a\u0004\u0018\u00010G8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008H\u0010I\u001a\u0004\u0008J\u0010K\"\u0004\u0008L\u0010MR.\u0010Q\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008O\u0010\u000b\u001a\u0004\u0008+\u0010\r\"\u0004\u0008P\u0010\u000fR.\u0010U\u001a\u0004\u0018\u00010G2\u0008\u0010\t\u001a\u0004\u0018\u00010G8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008R\u0010I\u001a\u0004\u0008S\u0010K\"\u0004\u0008T\u0010MR.\u0010Y\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008V\u0010\u000b\u001a\u0004\u0008W\u0010\r\"\u0004\u0008X\u0010\u000fR.\u0010]\u001a\u0004\u0018\u00010G2\u0008\u0010\t\u001a\u0004\u0018\u00010G8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008Z\u0010I\u001a\u0004\u0008[\u0010K\"\u0004\u0008\\\u0010MR.\u0010a\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008^\u0010\u000b\u001a\u0004\u0008_\u0010\r\"\u0004\u0008`\u0010\u000fR.\u0010e\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008b\u0010\u000b\u001a\u0004\u0008c\u0010\r\"\u0004\u0008d\u0010\u000fR.\u0010h\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u000b\u001a\u0004\u0008f\u0010\r\"\u0004\u0008g\u0010\u000fR.\u0010l\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008i\u0010\u000b\u001a\u0004\u0008j\u0010\r\"\u0004\u0008k\u0010\u000fR.\u0010p\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008m\u0010\u000b\u001a\u0004\u0008n\u0010\r\"\u0004\u0008o\u0010\u000fR.\u0010t\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008q\u0010\u000b\u001a\u0004\u0008r\u0010\r\"\u0004\u0008s\u0010\u000fR.\u0010x\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008u\u0010\u000b\u001a\u0004\u0008v\u0010\r\"\u0004\u0008w\u0010\u000fR.\u0010|\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008y\u0010\u000b\u001a\u0004\u0008z\u0010\r\"\u0004\u0008{\u0010\u000fR.\u0010\u007f\u001a\u0004\u0018\u0001032\u0008\u0010\t\u001a\u0004\u0018\u0001038V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008f\u00105\u001a\u0004\u0008}\u00107\"\u0004\u0008~\u00109R2\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0015\n\u0005\u0008\u0080\u0001\u0010\u000b\u001a\u0005\u0008\u0081\u0001\u0010\r\"\u0005\u0008\u0082\u0001\u0010\u000fR1\u0010\u0086\u0001\u001a\u0004\u0018\u0001032\u0008\u0010\t\u001a\u0004\u0018\u0001038V@VX\u0096\u000e\u00a2\u0006\u0014\n\u0004\u0008<\u00105\u001a\u0005\u0008\u0084\u0001\u00107\"\u0005\u0008\u0085\u0001\u00109R2\u0010\u008a\u0001\u001a\u0004\u0018\u0001032\u0008\u0010\t\u001a\u0004\u0018\u0001038V@VX\u0096\u000e\u00a2\u0006\u0015\n\u0005\u0008\u0087\u0001\u00105\u001a\u0005\u0008\u0088\u0001\u00107\"\u0005\u0008\u0089\u0001\u00109R2\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0015\n\u0005\u0008\u008b\u0001\u0010\u000b\u001a\u0005\u0008\u008c\u0001\u0010\r\"\u0005\u0008\u008d\u0001\u0010\u000fR2\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0015\n\u0005\u0008\u008f\u0001\u0010\u000b\u001a\u0005\u0008\u0090\u0001\u0010\r\"\u0005\u0008\u0091\u0001\u0010\u000fR2\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0015\n\u0005\u0008\u0093\u0001\u0010\u000b\u001a\u0005\u0008\u0094\u0001\u0010\r\"\u0005\u0008\u0095\u0001\u0010\u000fR0\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0013\n\u0004\u0008@\u0010\u000b\u001a\u0004\u0008O\u0010\r\"\u0005\u0008\u0097\u0001\u0010\u000fR2\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0015\n\u0005\u0008\u0099\u0001\u0010\u000b\u001a\u0005\u0008\u009a\u0001\u0010\r\"\u0005\u0008\u009b\u0001\u0010\u000fR/\u0010\u00a2\u0001\u001a\u0005\u0018\u00010\u009d\u00012\t\u0010\t\u001a\u0005\u0018\u00010\u009d\u00018V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u009e\u0001\u0010\u009f\u0001\"\u0006\u0008\u00a0\u0001\u0010\u00a1\u0001R%\u0010\u00a6\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u009d\u0001\u0012\u0004\u0012\u0002030\u00a3\u00018VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00a4\u0001\u0010\u00a5\u0001\u00a8\u0006\u00a7\u0001"
    }
    d2 = {
        "LE1/s;",
        "LE1/r;",
        "Lo4/b;",
        "prefsAdapter",
        "<init>",
        "(Lo4/b;)V",
        "a",
        "Lo4/b;",
        "",
        "value",
        "b",
        "Ljava/lang/Boolean;",
        "p0",
        "()Ljava/lang/Boolean;",
        "L3",
        "(Ljava/lang/Boolean;)V",
        "adBlockingEnabled",
        "c",
        "u",
        "c4",
        "annoyancesBlockingEnabled",
        "d",
        "j3",
        "i4",
        "browsingSecurityEnabled",
        "e",
        "T0",
        "T3",
        "languageSpecificAdBlockingEnabled",
        "",
        "f",
        "Ljava/lang/Long;",
        "Z2",
        "()Ljava/lang/Long;",
        "I3",
        "(Ljava/lang/Long;)V",
        "browsingSecurityRecommendedUpdateTime",
        "Lcom/adguard/android/storage/FilteringQuality;",
        "g",
        "Lcom/adguard/android/storage/FilteringQuality;",
        "G0",
        "()Lcom/adguard/android/storage/FilteringQuality;",
        "filteringQuality",
        "h",
        "I2",
        "V3",
        "stealthModeEnabled",
        "i",
        "O0",
        "o4",
        "selfDestructingFirstPartyCookie",
        "",
        "j",
        "Ljava/lang/Integer;",
        "X0",
        "()Ljava/lang/Integer;",
        "X3",
        "(Ljava/lang/Integer;)V",
        "firstPartyCookieValue",
        "k",
        "C",
        "P3",
        "selfDestructingThirdPartyCookie",
        "l",
        "H",
        "h4",
        "thirdPartyCookieValue",
        "m",
        "V2",
        "W3",
        "hideUserAgent",
        "",
        "n",
        "Ljava/lang/String;",
        "t3",
        "()Ljava/lang/String;",
        "K3",
        "(Ljava/lang/String;)V",
        "customUserAgent",
        "o",
        "d4",
        "hideIpAddress",
        "p",
        "t2",
        "e4",
        "customIpAddress",
        "q",
        "A3",
        "k4",
        "hideRefererFromThirdParties",
        "r",
        "k0",
        "a3",
        "customReferer",
        "s",
        "y1",
        "n4",
        "blockLocation",
        "t",
        "m2",
        "H3",
        "blockPushApi",
        "A",
        "M3",
        "blockWebRtc",
        "v",
        "i0",
        "j4",
        "disableThirdPartyRequestsAuthorization",
        "w",
        "G3",
        "l4",
        "disableCacheForThirdPartyRequests",
        "x",
        "B2",
        "a4",
        "removeXClientDataHeader",
        "y",
        "g1",
        "S3",
        "protectFromDpi",
        "z",
        "S0",
        "N3",
        "httpSplitFragmentEnabled",
        "Q0",
        "Q3",
        "httpSplitFragmentSize",
        "B",
        "b0",
        "R3",
        "clientHelloSplitFragmentEnabled",
        "p1",
        "J3",
        "clientHelloSplitFragmentSize",
        "D",
        "n1",
        "O3",
        "splitDelayMs",
        "E",
        "x0",
        "m4",
        "httpSpaceJuggling",
        "F",
        "H2",
        "f4",
        "increaseFirstPacketSize",
        "G",
        "H1",
        "g4",
        "sendDoNotTrackSignals",
        "U3",
        "hideSearchQuery",
        "I",
        "k1",
        "Y3",
        "writeHar",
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
.field public A:Ljava/lang/Integer;

.field public B:Ljava/lang/Boolean;

.field public C:Ljava/lang/Integer;

.field public D:Ljava/lang/Integer;

.field public E:Ljava/lang/Boolean;

.field public F:Ljava/lang/Boolean;

.field public G:Ljava/lang/Boolean;

.field public H:Ljava/lang/Boolean;

.field public I:Ljava/lang/Boolean;

.field public final a:Lo4/b;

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
.method public constructor <init>(Lo4/b;)V
    .locals 1

    .line 1
    const-string v0, "prefsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LE1/s;->a:Lo4/b;

    .line 10
    .line 11
    sget-object p1, Lcom/adguard/android/storage/FilteringQuality;->Full:Lcom/adguard/android/storage/FilteringQuality;

    .line 12
    .line 13
    iput-object p1, p0, LE1/s;->g:Lcom/adguard/android/storage/FilteringQuality;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public A()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->BlockWebRtc:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->u:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public A3()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->HideRefererFromThirdParties:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->q:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public B2()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->RemoveXClientDataHeader:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->x:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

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
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->SelfDestructingThirdPartyCookie:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->k:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public G0()Lcom/adguard/android/storage/FilteringQuality;
    .locals 1

    .line 1
    iget-object v0, p0, LE1/s;->g:Lcom/adguard/android/storage/FilteringQuality;

    .line 2
    .line 3
    return-object v0
.end method

.method public G3()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DisableCacheForThirdPartyRequests:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->w:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public H()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ThirdPartyCookieValue:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->l:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->h(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public H1()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->SendDoNotTrackSignals:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->G:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public H2()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->IncreaseFirstPacketSize:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->F:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public H3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->BlockPushApi:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public I2()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->StealthModeEnabled:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->h:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public I3(Ljava/lang/Long;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->BrowsingSecurityRecommendedUpdateTime:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->b(Le4/c;Ljava/lang/Long;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public J3(Ljava/lang/Integer;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ClientHelloSplitFragmentSize:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->t(Le4/c;Ljava/lang/Integer;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public K3(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->CustomUserAgent:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->j(Le4/c;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public L3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->AdBlockingEnabled:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public M3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->BlockWebRtc:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public N3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->HttpSplitFragmentEnabled:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public O0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->SelfDestructingFirstPartyCookie:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->i:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public O3(Ljava/lang/Integer;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->SplitDelayMs:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->t(Le4/c;Ljava/lang/Integer;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public P3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->SelfDestructingThirdPartyCookie:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public Q0()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->HttpSplitFragmentSize:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->A:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->h(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public Q3(Ljava/lang/Integer;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->HttpSplitFragmentSize:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->t(Le4/c;Ljava/lang/Integer;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public R3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ClientHelloSplitFragmentEnabled:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public S0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->HttpSplitFragmentEnabled:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->z:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public S3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ProtectFromDpi:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public T0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->LanguageSpecificAdBlockingEnabled:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->e:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public T3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->LanguageSpecificAdBlockingEnabled:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public U3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->HideSearchQuery:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public V2()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->HideUserAgent:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->m:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public V3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->StealthModeEnabled:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public W3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->HideUserAgent:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public X0()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FirstPartyCookieValue:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->j:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->h(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public X3(Ljava/lang/Integer;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FirstPartyCookieValue:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->t(Le4/c;Ljava/lang/Integer;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public Y3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->WriteHAR:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public Z2()Ljava/lang/Long;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->BrowsingSecurityRecommendedUpdateTime:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->f:Ljava/lang/Long;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->g(Le4/c;Ljava/lang/Long;)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public Z3()Le4/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Le4/a<",
            "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ClientHelloSplitStrategy:Lz1/p;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;->Companion:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy$Companion;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->q(Le4/c;Lx5/e$a;)Le4/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public a3(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->CustomReferer:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->j(Le4/c;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public a4(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->RemoveXClientDataHeader:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public b0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ClientHelloSplitFragmentEnabled:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->B:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public b4(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ClientHelloSplitStrategy:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->d(Le4/c;Lx5/e;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public c4(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->AnnoyancesEnabled:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public d4(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->HideIpAddress:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public e4(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->CustomIpAddress:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->j(Le4/c;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public f4(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->IncreaseFirstPacketSize:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public g1()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ProtectFromDpi:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->y:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public g4(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->SendDoNotTrackSignals:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public h()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->HideIpAddress:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->o:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public h4(Ljava/lang/Integer;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ThirdPartyCookieValue:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->t(Le4/c;Ljava/lang/Integer;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public i0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DisableThirdPartyRequestsAuthorization:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->v:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public i4(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->BrowsingSecurityEnabled:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public j3()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->BrowsingSecurityEnabled:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->d:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public j4(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DisableThirdPartyRequestsAuthorization:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public k0()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->CustomReferer:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->r:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->n(Le4/c;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public k1()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->WriteHAR:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->I:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public k4(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->HideRefererFromThirdParties:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public l4(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DisableCacheForThirdPartyRequests:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public m1()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;
    .locals 1

    .line 1
    invoke-virtual {p0}, LE1/s;->Z3()Le4/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Le4/a;->a()Ljava/lang/Object;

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

.method public m2()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->BlockPushApi:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->t:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public m4(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->HttpSpaceJuggling:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public n1()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->SplitDelayMs:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->D:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->h(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public n4(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->BlockLocation:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public o()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->HideSearchQuery:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->H:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public o4(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->SelfDestructingFirstPartyCookie:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public p0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->AdBlockingEnabled:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->b:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public p1()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ClientHelloSplitFragmentSize:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->C:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->h(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public t2()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->CustomIpAddress:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->p:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->n(Le4/c;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public t3()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->CustomUserAgent:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->n:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->n(Le4/c;Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->AnnoyancesEnabled:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->c:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public x0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->HttpSpaceJuggling:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->E:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public y1()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/s;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->BlockLocation:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/s;->s:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
