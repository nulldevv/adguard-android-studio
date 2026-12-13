.class public final LH/h;
.super Ljava/lang/Object;
.source "HttpsFilteringManagerImpl.kt"

# interfaces
.implements LH/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH/h$c;,
        LH/h$d;,
        LH/h$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u00083\u0018\u0000 \u009b\u00012\u00020\u0001:\u00029;BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001b\u0010\u001f\u001a\u00020\u001c*\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u001b\u0010*\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0\'H\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u0011\u0010-\u001a\u0004\u0018\u00010,H\u0016\u00a2\u0006\u0004\u0008-\u0010.J\u0015\u00100\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/H\u0016\u00a2\u0006\u0004\u00080\u00101J\u0015\u00102\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/H\u0016\u00a2\u0006\u0004\u00082\u00101J\u000f\u00104\u001a\u000203H\u0016\u00a2\u0006\u0004\u00084\u00105J\u000f\u00107\u001a\u000206H\u0016\u00a2\u0006\u0004\u00087\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00089\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008=\u0010>R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008A\u0010BR\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008C\u0010DR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008G\u0010HR\u001b\u0010N\u001a\u00020I8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008J\u0010K\u001a\u0004\u0008L\u0010MR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008T\u0010UR\u0014\u0010Z\u001a\u00020W8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008X\u0010YR(\u0010`\u001a\u0004\u0018\u00010!2\u0008\u0010[\u001a\u0004\u0018\u00010!8\u0002@BX\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008\\\u0010]\"\u0004\u0008^\u0010_R$\u0010e\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\u001d8B@BX\u0082\u000e\u00a2\u0006\u000c\u001a\u0004\u0008a\u0010b\"\u0004\u0008c\u0010dR$\u0010h\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\u001d8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008f\u0010b\"\u0004\u0008g\u0010dR$\u0010n\u001a\u00020i2\u0006\u0010[\u001a\u00020i8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008j\u0010k\"\u0004\u0008l\u0010mR$\u0010q\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\u001d8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008o\u0010b\"\u0004\u0008p\u0010dR$\u0010t\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\u001d8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008r\u0010b\"\u0004\u0008s\u0010dR0\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/2\u000c\u0010[\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/8V@RX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008u\u00101\"\u0004\u0008v\u0010wR0\u0010z\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/2\u000c\u0010[\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/8V@RX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008x\u00101\"\u0004\u0008y\u0010wR0\u0010}\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/2\u000c\u0010[\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/8V@RX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008{\u00101\"\u0004\u0008|\u0010wR1\u0010\u0080\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/2\u000c\u0010[\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/8V@RX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008~\u00101\"\u0004\u0008\u007f\u0010wR3\u0010\u0083\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/2\u000c\u0010[\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/8V@RX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0081\u0001\u00101\"\u0005\u0008\u0082\u0001\u0010wR3\u0010\u0086\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/2\u000c\u0010[\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/8V@RX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0084\u0001\u00101\"\u0005\u0008\u0085\u0001\u0010wR3\u0010\u0089\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/2\u000c\u0010[\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/8V@RX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0087\u0001\u00101\"\u0005\u0008\u0088\u0001\u0010wR3\u0010\u008c\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/2\u000c\u0010[\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/8V@RX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u008a\u0001\u00101\"\u0005\u0008\u008b\u0001\u0010wR3\u0010\u008f\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/2\u000c\u0010[\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/8V@RX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u008d\u0001\u00101\"\u0005\u0008\u008e\u0001\u0010wR\u001c\u0010\u0091\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001c0/8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u0090\u0001\u00101R\'\u0010\u0094\u0001\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\u001d8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0092\u0001\u0010b\"\u0005\u0008\u0093\u0001\u0010dR\'\u0010\u0097\u0001\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\u001d8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0095\u0001\u0010b\"\u0005\u0008\u0096\u0001\u0010dR\'\u0010\u009a\u0001\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\u001d8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0098\u0001\u0010b\"\u0005\u0008\u0099\u0001\u0010d\u00a8\u0006\u009c\u0001"
    }
    d2 = {
        "LH/h;",
        "LH/g;",
        "Lt1/B;",
        "storage",
        "Ls1/a;",
        "configurations",
        "Lj0/a;",
        "processInfoProvider",
        "LD/b;",
        "permissionsProvider",
        "Lh/d;",
        "appsProvider",
        "Lt3/a;",
        "fsAdapter",
        "Lp2/e;",
        "bus",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Lt1/B;Ls1/a;Lj0/a;LD/b;Lh/d;Lt3/a;Lp2/e;Lp2/M;)V",
        "LH/d;",
        "event",
        "Lm6/E;",
        "r2",
        "(LH/d;)V",
        "Lh/d$e;",
        "q2",
        "(Lh/d$e;)V",
        "",
        "",
        "allowlist",
        "T1",
        "(Ljava/lang/String;Z)Ljava/lang/String;",
        "LH/i;",
        "s2",
        "()LH/i;",
        "LH/f;",
        "x0",
        "()LH/f;",
        "",
        "",
        "LD/a;",
        "h1",
        "()Ljava/util/Map;",
        "LH/g$c;",
        "e0",
        "()LH/g$c;",
        "",
        "U1",
        "()Ljava/util/List;",
        "V1",
        "LH/g$b;",
        "I",
        "()LH/g$b;",
        "LU/a;",
        "W1",
        "()LU/a;",
        "c",
        "Lt1/B;",
        "d",
        "Ls1/a;",
        "e",
        "Lj0/a;",
        "f",
        "LD/b;",
        "g",
        "Lh/d;",
        "h",
        "Lt3/a;",
        "i",
        "Lp2/e;",
        "j",
        "Lp2/M;",
        "LH/h$c;",
        "k",
        "Lm6/g;",
        "a2",
        "()LH/h$c;",
        "assistant",
        "LH/e;",
        "l",
        "LH/e;",
        "httpCertificateAssistant",
        "",
        "m",
        "Ljava/lang/Object;",
        "stateSync",
        "Lp2/K;",
        "n",
        "Lp2/K;",
        "singleThreadForPermissions",
        "value",
        "o",
        "LH/i;",
        "t2",
        "(LH/i;)V",
        "httpsFilteringState",
        "n2",
        "()Z",
        "setHttpsFilteringEnabledState",
        "(Z)V",
        "httpsFilteringEnabledState",
        "l2",
        "setFilterWithEvCertificate",
        "filterWithEvCertificate",
        "Lcom/adguard/android/management/https/HttpsFilteringMode;",
        "o2",
        "()Lcom/adguard/android/management/https/HttpsFilteringMode;",
        "setMode",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;)V",
        "mode",
        "Z1",
        "setAllowlistEnabled",
        "allowlistEnabled",
        "c2",
        "setBlocklistEnabled",
        "blocklistEnabled",
        "X1",
        "setAllowlist",
        "(Ljava/util/List;)V",
        "b2",
        "setBlocklist",
        "blocklist",
        "g2",
        "setDisabledBlocklistRules",
        "disabledBlocklistRules",
        "i2",
        "setExcludedSubdomainsAllowlistRules",
        "excludedSubdomainsAllowlistRules",
        "d2",
        "setDeletedAllowlistDefaultRules",
        "deletedAllowlistDefaultRules",
        "f2",
        "setDisabledAllowlistDefaultRules",
        "disabledAllowlistDefaultRules",
        "Y1",
        "setAllowlistCustomRules",
        "allowlistCustomRules",
        "e2",
        "setDisabledAllowlistCustomRules",
        "disabledAllowlistCustomRules",
        "j2",
        "setExcludedSubdomainsBlocklistRules",
        "excludedSubdomainsBlocklistRules",
        "k2",
        "filterHttpsTrafficDefaultInclusions",
        "p2",
        "setOcspCheckEnabled",
        "ocspCheckEnabled",
        "h2",
        "setEnableEch",
        "enableEch",
        "m2",
        "setHttp3FilteringEnabled",
        "http3FilteringEnabled",
        "p",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final p:LH/h$d;

.field public static final q:LF2/a;


# instance fields
.field public final c:Lt1/B;

.field public final d:Ls1/a;

.field public final e:Lj0/a;

.field public final f:LD/b;

.field public final g:Lh/d;

.field public final h:Lt3/a;

.field public final i:Lp2/e;

.field public final j:Lp2/M;

.field public final k:Lm6/g;

.field public final l:LH/e;

.field public final m:Ljava/lang/Object;

.field public final n:Lp2/K;

.field public o:LH/i;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LH/h$d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LH/h$d;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LH/h;->p:LH/h$d;

    .line 8
    .line 9
    new-instance v0, LF2/a;

    .line 10
    .line 11
    sget-object v1, LF2/q;->a:LF2/q;

    .line 12
    .line 13
    const-class v2, LH/h;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LF2/a;-><init>(LF2/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, LH/h;->q:LF2/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Lt1/B;Ls1/a;Lj0/a;LD/b;Lh/d;Lt3/a;Lp2/e;Lp2/M;)V
    .locals 6

    .line 1
    const-string/jumbo v0, "storage"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "configurations"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "processInfoProvider"

    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "permissionsProvider"

    .line 18
    .line 19
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "appsProvider"

    .line 23
    .line 24
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v0, "fsAdapter"

    .line 28
    .line 29
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v0, "bus"

    .line 33
    .line 34
    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string/jumbo v0, "threading"

    .line 38
    .line 39
    .line 40
    invoke-static {p8, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, LH/h;->c:Lt1/B;

    .line 47
    .line 48
    iput-object p2, p0, LH/h;->d:Ls1/a;

    .line 49
    .line 50
    iput-object p3, p0, LH/h;->e:Lj0/a;

    .line 51
    .line 52
    iput-object p4, p0, LH/h;->f:LD/b;

    .line 53
    .line 54
    iput-object p5, p0, LH/h;->g:Lh/d;

    .line 55
    .line 56
    iput-object p6, p0, LH/h;->h:Lt3/a;

    .line 57
    .line 58
    iput-object p7, p0, LH/h;->i:Lp2/e;

    .line 59
    .line 60
    iput-object p8, p0, LH/h;->j:Lp2/M;

    .line 61
    .line 62
    sget-object p3, LH/h$f;->e:LH/h$f;

    .line 63
    .line 64
    invoke-static {p3}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 65
    .line 66
    .line 67
    move-result-object p3

    .line 68
    iput-object p3, p0, LH/h;->k:Lm6/g;

    .line 69
    .line 70
    new-instance p3, LH/e;

    .line 71
    .line 72
    invoke-direct {p3, p1, p2}, LH/e;-><init>(Lt1/B;Ls1/a;)V

    .line 73
    .line 74
    .line 75
    iput-object p3, p0, LH/h;->l:LH/e;

    .line 76
    .line 77
    new-instance p1, Ljava/lang/Object;

    .line 78
    .line 79
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 80
    .line 81
    .line 82
    iput-object p1, p0, LH/h;->m:Ljava/lang/Object;

    .line 83
    .line 84
    const-string p1, "https-filtering-manager-permissions"

    .line 85
    .line 86
    invoke-interface {p8, p1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    iput-object p1, p0, LH/h;->n:Lp2/K;

    .line 91
    .line 92
    new-instance v5, LH/h$a;

    .line 93
    .line 94
    invoke-direct {v5, p0}, LH/h$a;-><init>(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    const-class p1, LH/d;

    .line 98
    .line 99
    invoke-static {p1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    const/4 v2, 0x0

    .line 104
    const/4 v3, 0x0

    .line 105
    const/4 v4, 0x1

    .line 106
    move-object v0, p7

    .line 107
    invoke-interface/range {v0 .. v5}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 108
    .line 109
    .line 110
    new-instance p6, LH/h$b;

    .line 111
    .line 112
    invoke-direct {p6, p0}, LH/h$b;-><init>(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    const-class p1, Lh/d$e;

    .line 116
    .line 117
    invoke-static {p1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    const/4 p3, 0x0

    .line 122
    const/4 p4, 0x0

    .line 123
    const/4 p5, 0x1

    .line 124
    move-object p1, p7

    .line 125
    invoke-interface/range {p1 .. p6}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 126
    .line 127
    .line 128
    sget-object p1, LH/h;->q:LF2/a;

    .line 129
    .line 130
    const-string p2, "HTTPS filtering manager is initialized"

    .line 131
    .line 132
    invoke-virtual {p1, p2}, LF2/a;->info(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    return-void
.end method

.method public static final synthetic O0(LH/h;)LD/b;
    .locals 0

    .line 1
    iget-object p0, p0, LH/h;->f:LD/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic R1(LH/h;Lh/d$e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LH/h;->q2(Lh/d$e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic S1(LH/h;LH/d;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LH/h;->r2(LH/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final q2(Lh/d$e;)V
    .locals 2

    .line 1
    iget-object v0, p0, LH/h;->n:Lp2/K;

    .line 2
    .line 3
    new-instance v1, LH/h$g;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LH/h$g;-><init>(LH/h;Lh/d$e;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static final synthetic z0(LH/h;)Lp2/e;
    .locals 0

    .line 1
    iget-object p0, p0, LH/h;->i:Lp2/e;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public I()LH/g$b;
    .locals 2

    .line 1
    new-instance v0, LH/g$b;

    .line 2
    .line 3
    invoke-virtual {p0}, LH/h;->s2()LH/i;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, LH/g$b;-><init>(LH/i;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public bridge synthetic P1()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LH/h;->W1()LU/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final T1(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 7

    .line 1
    const-string v0, "\""

    .line 2
    .line 3
    if-eqz p2, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, LH/h;->i2()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-interface {p2, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p2, 0x2

    .line 17
    const/4 v1, 0x0

    .line 18
    const-string v2, "$app="

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-static {p1, v2, v3, p2, v1}, LV7/o;->P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-nez p2, :cond_1

    .line 26
    .line 27
    new-instance p2, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 v5, 0x4

    .line 47
    const/4 v6, 0x0

    .line 48
    const-string v2, "$app"

    .line 49
    .line 50
    const-string v3, "\"$app"

    .line 51
    .line 52
    const/4 v4, 0x0

    .line 53
    move-object v1, p1

    .line 54
    invoke-static/range {v1 .. v6}, LV7/o;->G(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    new-instance p2, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    goto :goto_0

    .line 74
    :cond_2
    invoke-virtual {p0}, LH/h;->j2()Ljava/util/List;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-interface {p2, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    if-eqz p2, :cond_3

    .line 83
    .line 84
    new-instance p2, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    :cond_3
    :goto_0
    return-object p1
.end method

.method public U1()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LH/h;->X1()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LH/h;->Y1()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Ln6/q;->H0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0}, LH/h;->e2()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1}, Ln6/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v0, v1}, Ln6/q;->D0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0}, LH/h;->f2()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {v1}, Ln6/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v0, v1}, Ln6/q;->D0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0}, LH/h;->d2()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-static {v1}, Ln6/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-static {v0, v1}, Ln6/q;->D0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    new-instance v1, Ljava/util/ArrayList;

    .line 50
    .line 51
    const/16 v2, 0xa

    .line 52
    .line 53
    invoke-static {v0, v2}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 58
    .line 59
    .line 60
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_0

    .line 69
    .line 70
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    check-cast v2, Ljava/lang/String;

    .line 75
    .line 76
    const/4 v3, 0x1

    .line 77
    invoke-virtual {p0, v2, v3}, LH/h;->T1(Ljava/lang/String;Z)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_0
    return-object v1
.end method

.method public V1()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LH/h;->b2()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LH/h;->g2()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, Ln6/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1}, Ln6/q;->D0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Ljava/util/ArrayList;

    .line 18
    .line 19
    const/16 v2, 0xa

    .line 20
    .line 21
    invoke-static {v0, v2}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 26
    .line 27
    .line 28
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Ljava/lang/String;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    invoke-virtual {p0, v2, v3}, LH/h;->T1(Ljava/lang/String;Z)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    return-object v1
.end method

.method public W1()LU/a;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LH/h;->c:Lt1/B;

    .line 4
    .line 5
    invoke-interface {v1}, Lt1/B;->n()Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    invoke-virtual/range {p0 .. p0}, LH/h;->l2()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-virtual/range {p0 .. p0}, LH/h;->o2()Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-virtual/range {p0 .. p0}, LH/h;->Z1()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    invoke-virtual/range {p0 .. p0}, LH/h;->c2()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 34
    .line 35
    .line 36
    move-result-object v7

    .line 37
    invoke-virtual/range {p0 .. p0}, LH/h;->X1()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v8

    .line 41
    invoke-virtual/range {p0 .. p0}, LH/h;->b2()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v9

    .line 45
    invoke-virtual/range {p0 .. p0}, LH/h;->d2()Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v10

    .line 49
    invoke-virtual/range {p0 .. p0}, LH/h;->f2()Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v11

    .line 53
    invoke-virtual/range {p0 .. p0}, LH/h;->Y1()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v12

    .line 57
    invoke-virtual/range {p0 .. p0}, LH/h;->e2()Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v13

    .line 61
    invoke-virtual/range {p0 .. p0}, LH/h;->g2()Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v14

    .line 65
    invoke-virtual/range {p0 .. p0}, LH/h;->i2()Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v15

    .line 69
    invoke-virtual/range {p0 .. p0}, LH/h;->j2()Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object v16

    .line 73
    invoke-virtual/range {p0 .. p0}, LH/h;->h2()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 78
    .line 79
    .line 80
    move-result-object v17

    .line 81
    invoke-virtual/range {p0 .. p0}, LH/h;->m2()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 86
    .line 87
    .line 88
    move-result-object v18

    .line 89
    invoke-virtual/range {p0 .. p0}, LH/h;->p2()Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 94
    .line 95
    .line 96
    move-result-object v19

    .line 97
    invoke-virtual/range {p0 .. p0}, LH/h;->h1()Ljava/util/Map;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    new-instance v2, Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 115
    .line 116
    .line 117
    move-result v20

    .line 118
    if-eqz v20, :cond_1

    .line 119
    .line 120
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v20

    .line 124
    check-cast v20, LD/a;

    .line 125
    .line 126
    invoke-virtual/range {v20 .. v20}, Lo1/m;->d()Ljava/util/List;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    move-object/from16 v21, v1

    .line 131
    .line 132
    new-instance v1, Ljava/util/ArrayList;

    .line 133
    .line 134
    move-object/from16 v22, v15

    .line 135
    .line 136
    const/16 v15, 0xa

    .line 137
    .line 138
    invoke-static {v0, v15}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 139
    .line 140
    .line 141
    move-result v15

    .line 142
    invoke-direct {v1, v15}, Ljava/util/ArrayList;-><init>(I)V

    .line 143
    .line 144
    .line 145
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 150
    .line 151
    .line 152
    move-result v15

    .line 153
    if-eqz v15, :cond_0

    .line 154
    .line 155
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v15

    .line 159
    check-cast v15, Ljava/lang/String;

    .line 160
    .line 161
    move-object/from16 v23, v0

    .line 162
    .line 163
    invoke-virtual/range {v20 .. v20}, Lo1/m;->b()Ljava/lang/Boolean;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-static {v15, v0}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-interface {v1, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-object/from16 v0, v23

    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_0
    invoke-static {v2, v1}, Ln6/q;->C(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 178
    .line 179
    .line 180
    move-object/from16 v0, p0

    .line 181
    .line 182
    move-object/from16 v1, v21

    .line 183
    .line 184
    move-object/from16 v15, v22

    .line 185
    .line 186
    goto :goto_0

    .line 187
    :cond_1
    move-object/from16 v22, v15

    .line 188
    .line 189
    invoke-static {v2}, Ln6/L;->s(Ljava/lang/Iterable;)Ljava/util/Map;

    .line 190
    .line 191
    .line 192
    move-result-object v20

    .line 193
    new-instance v0, LU/a;

    .line 194
    .line 195
    move-object v2, v0

    .line 196
    invoke-direct/range {v2 .. v20}, LU/a;-><init>(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;)V

    .line 197
    .line 198
    .line 199
    return-object v0
.end method

.method public X1()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LH/h;->c:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/B;->p()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lt4/b;->a:Lt4/b;

    .line 10
    .line 11
    const-string v1, "/preset/https/ssl_allow_list.txt"

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-virtual {v0, v1, v2}, Lt4/b;->e(Ljava/lang/String;Z)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, LH/h;->a2()LH/h$c;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, LH/h$c;->a()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :cond_0
    return-object v0
.end method

.method public Y1()Ljava/util/List;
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
    iget-object v0, p0, LH/h;->c:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/B;->b()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LH/h;->a2()LH/h$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LH/h$c;->b()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public Z1()Z
    .locals 1

    .line 1
    iget-object v0, p0, LH/h;->c:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/B;->k()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, LH/h;->a2()LH/h$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LH/h$c;->c()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :goto_0
    return v0
.end method

.method public final a2()LH/h$c;
    .locals 1

    .line 1
    iget-object v0, p0, LH/h;->k:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LH/h$c;

    .line 8
    .line 9
    return-object v0
.end method

.method public b2()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LH/h;->c:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/B;->r()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lt4/b;->a:Lt4/b;

    .line 10
    .line 11
    const-string v1, "/preset/https/ssl_block_list.txt"

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-virtual {v0, v1, v2}, Lt4/b;->e(Ljava/lang/String;Z)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, LH/h;->a2()LH/h$c;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, LH/h$c;->d()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :cond_0
    return-object v0
.end method

.method public c2()Z
    .locals 1

    .line 1
    iget-object v0, p0, LH/h;->c:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/B;->l()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, LH/h;->a2()LH/h$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LH/h$c;->e()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :goto_0
    return v0
.end method

.method public d2()Ljava/util/List;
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
    iget-object v0, p0, LH/h;->c:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/B;->s()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LH/h;->a2()LH/h$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LH/h$c;->f()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public e0()LH/g$c;
    .locals 11

    .line 1
    invoke-virtual {p0}, LH/h;->s2()LH/i;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    invoke-virtual {p0}, LH/h;->o2()Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, LH/h$e;->a:[I

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    aget v0, v1, v0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    if-ne v0, v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, LH/h;->V1()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :goto_0
    move-object v3, v0

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v0, Lm6/l;

    .line 30
    .line 31
    invoke-direct {v0}, Lm6/l;-><init>()V

    .line 32
    .line 33
    .line 34
    throw v0

    .line 35
    :cond_1
    invoke-virtual {p0}, LH/h;->U1()Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    goto :goto_0

    .line 40
    :goto_1
    new-instance v10, LH/g$c;

    .line 41
    .line 42
    invoke-virtual {p0}, LH/h;->o2()Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {p0}, LH/h;->l2()Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    invoke-virtual {p0}, LH/h;->h2()Z

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    invoke-virtual {p0}, LH/h;->p2()Z

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    invoke-virtual {p0}, LH/h;->a2()LH/h$c;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v0}, LH/h$c;->k()Z

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    invoke-virtual {p0}, LH/h;->a2()LH/h$c;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, LH/h$c;->l()Z

    .line 71
    .line 72
    .line 73
    move-result v8

    .line 74
    invoke-virtual {p0}, LH/h;->m2()Z

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    move-object v0, v10

    .line 79
    invoke-direct/range {v0 .. v9}, LH/g$c;-><init>(Lcom/adguard/android/management/https/HttpsFilteringMode;LH/i;Ljava/util/List;ZZZZZZ)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v10}, LH/g$c;->h()LH/i;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0}, LH/i;->c()Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_2

    .line 91
    .line 92
    invoke-virtual {v0}, LH/i;->d()Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_2

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_2
    const/4 v10, 0x0

    .line 100
    :goto_2
    return-object v10
.end method

.method public e2()Ljava/util/List;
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
    iget-object v0, p0, LH/h;->c:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/B;->g()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LH/h;->a2()LH/h$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LH/h$c;->g()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public f2()Ljava/util/List;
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
    iget-object v0, p0, LH/h;->c:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/B;->h()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LH/h;->a2()LH/h$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LH/h$c;->h()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public g2()Ljava/util/List;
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
    iget-object v0, p0, LH/h;->c:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/B;->o()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LH/h;->a2()LH/h$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LH/h$c;->i()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public h1()Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LD/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LH/h;->n:Lp2/K;

    .line 2
    .line 3
    new-instance v1, LH/h$h;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LH/h$h;-><init>(LH/h;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0, v1}, Lp2/P;->a(Lp2/O;LB6/a;)Lp2/r;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lp2/r;->c()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/Map;

    .line 17
    .line 18
    return-object v0
.end method

.method public h2()Z
    .locals 1

    .line 1
    iget-object v0, p0, LH/h;->c:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/B;->m()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, LH/h;->a2()LH/h$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LH/h$c;->j()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :goto_0
    return v0
.end method

.method public i2()Ljava/util/List;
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
    iget-object v0, p0, LH/h;->c:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/B;->e()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LH/h;->a2()LH/h$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LH/h$c;->m()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public j2()Ljava/util/List;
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
    iget-object v0, p0, LH/h;->c:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/B;->t()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LH/h;->a2()LH/h$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LH/h$c;->n()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public k2()Ljava/util/List;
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
    iget-object v0, p0, LH/h;->f:LD/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LD/b;->l()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public l2()Z
    .locals 1

    .line 1
    iget-object v0, p0, LH/h;->c:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/B;->c()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, LH/h;->a2()LH/h$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LH/h$c;->o()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :goto_0
    return v0
.end method

.method public m2()Z
    .locals 1

    .line 1
    iget-object v0, p0, LH/h;->c:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/B;->q()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, LH/h;->a2()LH/h$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LH/h$c;->p()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :goto_0
    return v0
.end method

.method public final n2()Z
    .locals 1

    .line 1
    iget-object v0, p0, LH/h;->c:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/B;->n()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, LH/h;->a2()LH/h$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LH/h$c;->q()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :goto_0
    return v0
.end method

.method public o2()Lcom/adguard/android/management/https/HttpsFilteringMode;
    .locals 1

    .line 1
    iget-object v0, p0, LH/h;->c:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/B;->j()Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LH/h;->a2()LH/h$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LH/h$c;->r()Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public p2()Z
    .locals 1

    .line 1
    iget-object v0, p0, LH/h;->c:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/B;->u()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, LH/h;->a2()LH/h$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LH/h$c;->s()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :goto_0
    return v0
.end method

.method public final r2(LH/d;)V
    .locals 2

    .line 1
    sget-object p1, LH/h;->q:LF2/a;

    .line 2
    .line 3
    const-string v0, "HTTPS CA state may changed, let\'s reset the cache"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, LF2/a;->debug(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, LH/h;->l:LH/e;

    .line 9
    .line 10
    invoke-virtual {p1}, LH/e;->o()V

    .line 11
    .line 12
    .line 13
    new-instance p1, LH/i;

    .line 14
    .line 15
    invoke-virtual {p0}, LH/h;->n2()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget-object v1, p0, LH/h;->l:LH/e;

    .line 20
    .line 21
    invoke-virtual {v1}, LH/e;->i()LH/b;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-direct {p1, v0, v1}, LH/i;-><init>(ZLH/b;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1}, LH/h;->t2(LH/i;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public s2()LH/i;
    .locals 3

    .line 1
    new-instance v0, LH/i;

    .line 2
    .line 3
    invoke-virtual {p0}, LH/h;->n2()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object v2, p0, LH/h;->l:LH/e;

    .line 8
    .line 9
    invoke-virtual {v2}, LH/e;->i()LH/b;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-direct {v0, v1, v2}, LH/i;-><init>(ZLH/b;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, LH/h;->t2(LH/i;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public final t2(LH/i;)V
    .locals 5

    .line 1
    iget-object v0, p0, LH/h;->m:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LH/h;->o:LH/i;

    .line 5
    .line 6
    invoke-static {v1, p1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    sget-object v1, LH/h;->q:LF2/a;

    .line 13
    .line 14
    iget-object v2, p0, LH/h;->o:LH/i;

    .line 15
    .line 16
    new-instance v3, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v4, "HTTPS Filtering state changed, old: "

    .line 22
    .line 23
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v2, ", new: "

    .line 30
    .line 31
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v1, v2}, LF2/a;->info(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, LH/h;->o:LH/i;

    .line 45
    .line 46
    iget-object p1, p0, LH/h;->i:Lp2/e;

    .line 47
    .line 48
    sget-object v1, LH/j;->a:LH/j;

    .line 49
    .line 50
    const-class v2, LH/j;

    .line 51
    .line 52
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-interface {p1, v2, v1}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception p1

    .line 61
    goto :goto_1

    .line 62
    :cond_0
    :goto_0
    sget-object p1, Lm6/E;->a:Lm6/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    .line 64
    monitor-exit v0

    .line 65
    return-void

    .line 66
    :goto_1
    monitor-exit v0

    .line 67
    throw p1
.end method

.method public x0()LH/f;
    .locals 5

    .line 1
    new-instance v0, LH/f;

    .line 2
    .line 3
    invoke-virtual {p0}, LH/h;->s2()LH/i;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, LH/h;->h1()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p0}, LH/h;->k2()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    iget-object v4, p0, LH/h;->e:Lj0/a;

    .line 16
    .line 17
    invoke-direct {v0, v1, v2, v3, v4}, LH/f;-><init>(LH/i;Ljava/util/Map;Ljava/util/List;Lj0/a;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method
