.class public final Lq/c;
.super Ljava/lang/Object;
.source "ConflictCaseManagerImpl.kt"

# interfaces
.implements Lq/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq/c$c;,
        Lq/c$d;,
        Lq/c$e;,
        Lq/c$f;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00d8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0010\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0018\u0000 |2\u00020\u0001:\u0003LNPBO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ!\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008$\u0010%J\u0015\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020#0&H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J\'\u0010*\u001a\u00020\u00182\u0016\u0010)\u001a\u000c\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010#0&\"\u0004\u0018\u00010#H\u0002\u00a2\u0006\u0004\u0008*\u0010+J)\u00100\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020-2\u0008\u0010/\u001a\u0004\u0018\u00010\u001fH\u0002\u00a2\u0006\u0004\u00080\u00101J7\u00106\u001a\u0014\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0018042\u0006\u0010.\u001a\u00020-2\u000c\u00103\u001a\u0008\u0012\u0004\u0012\u00020\u001f02H\u0002\u00a2\u0006\u0004\u00086\u00107J\u0015\u00108\u001a\u0004\u0018\u00010\u001f*\u00020#H\u0002\u00a2\u0006\u0004\u00088\u00109J\u0013\u0010:\u001a\u00020\u001f*\u00020-H\u0002\u00a2\u0006\u0004\u0008:\u0010;J!\u0010=\u001a\u00020\u001f*\u00020-2\u000c\u00103\u001a\u0008\u0012\u0004\u0012\u00020\u001f0<H\u0002\u00a2\u0006\u0004\u0008=\u0010>J\u0013\u0010?\u001a\u00020\u001f*\u00020-H\u0002\u00a2\u0006\u0004\u0008?\u0010;J\u001d\u0010@\u001a\u00020\u00182\u000c\u00103\u001a\u0008\u0012\u0004\u0012\u00020\u001f0&H\u0016\u00a2\u0006\u0004\u0008@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0016\u00a2\u0006\u0004\u0008C\u0010DJ\u001d\u0010E\u001a\u0008\u0012\u0004\u0012\u00020\u001f022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008E\u0010FJ+\u0010J\u001a\u00020I2\u000c\u0010G\u001a\u0008\u0012\u0004\u0012\u00020\u001f0<2\u000c\u0010H\u001a\u0008\u0012\u0004\u0012\u00020\u001f02H\u0016\u00a2\u0006\u0004\u0008J\u0010KR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010OR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008R\u0010SR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008T\u0010UR\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008V\u0010WR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008X\u0010YR \u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020[0Z8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\\\u0010]R\u001a\u0010a\u001a\u0008\u0012\u0004\u0012\u00020\u001f0<8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008_\u0010`R\u0014\u0010e\u001a\u00020b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008c\u0010dR \u0010g\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020#0Z8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008f\u0010]R2\u0010m\u001a\u001e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020i0hj\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020i`j8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008k\u0010lR\u0014\u0010q\u001a\u00020n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008o\u0010pR\u0016\u0010u\u001a\u00020r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008s\u0010tR0\u0010{\u001a\u0008\u0012\u0004\u0012\u00020\u001f022\u000c\u0010v\u001a\u0008\u0012\u0004\u0012\u00020\u001f028B@BX\u0082\u000e\u00a2\u0006\u000c\u001a\u0004\u0008w\u0010x\"\u0004\u0008y\u0010z\u00a8\u0006}"
    }
    d2 = {
        "Lq/c;",
        "Lq/b;",
        "Landroid/content/Context;",
        "context",
        "LB0/c;",
        "notificationManager",
        "Lh/d;",
        "appsProvider",
        "Lt1/c;",
        "storage",
        "Ls1/h;",
        "links",
        "LS0/a;",
        "protectionSettingsManager",
        "LB4/f;",
        "localization",
        "Lp2/e;",
        "bus",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Landroid/content/Context;LB0/c;Lh/d;Lt1/c;Ls1/h;LS0/a;LB4/f;Lp2/e;Lp2/M;)V",
        "LE/m;",
        "event",
        "Lm6/E;",
        "r2",
        "(LE/m;)V",
        "LN0/i;",
        "stateInfo",
        "s2",
        "(LN0/i;)V",
        "",
        "browser",
        "Lcom/adguard/android/storage/RoutingMode;",
        "routingMode",
        "Lq/a;",
        "o2",
        "(Ljava/lang/String;Lcom/adguard/android/storage/RoutingMode;)Lq/a;",
        "",
        "p2",
        "()[Lq/a;",
        "case",
        "q2",
        "([Lq/a;)V",
        "caseDescription",
        "Lq/d;",
        "notificationKey",
        "packageName",
        "u2",
        "(Ljava/lang/String;Lq/d;Ljava/lang/String;)V",
        "",
        "packageNames",
        "Lkotlin/Function2;",
        "LJ3/a;",
        "g2",
        "(Lq/d;Ljava/util/Set;)Lkotlin/jvm/functions/Function2;",
        "t2",
        "(Lq/a;)Ljava/lang/String;",
        "n2",
        "(Lq/d;)Ljava/lang/String;",
        "",
        "m2",
        "(Lq/d;Ljava/util/List;)Ljava/lang/String;",
        "k2",
        "m1",
        "([Ljava/lang/String;)V",
        "LO/b;",
        "i2",
        "()LO/b;",
        "j2",
        "(Landroid/content/Context;)Ljava/util/Set;",
        "excludeCodes",
        "locales",
        "",
        "h2",
        "(Ljava/util/List;Ljava/util/Set;)Z",
        "c",
        "Landroid/content/Context;",
        "d",
        "LB0/c;",
        "e",
        "Lh/d;",
        "f",
        "Lt1/c;",
        "g",
        "Ls1/h;",
        "h",
        "LS0/a;",
        "i",
        "LB4/f;",
        "",
        "Lq/a$c;",
        "j",
        "Ljava/util/Map;",
        "preDefinedCasesForUnsupportedBrowsers",
        "k",
        "Ljava/util/List;",
        "samsungPayLanguagesCodes",
        "Lq/c$c;",
        "l",
        "Lq/c$c;",
        "assistant",
        "m",
        "preDefinedCasesForConflictApplications",
        "Ljava/util/HashMap;",
        "Lq/c$e;",
        "Lkotlin/collections/HashMap;",
        "n",
        "Ljava/util/HashMap;",
        "notificationKeysWithInfo",
        "Lp2/K;",
        "o",
        "Lp2/K;",
        "notificationsExecutor",
        "Lq/e;",
        "p",
        "Lq/e;",
        "state",
        "value",
        "l2",
        "()Ljava/util/Set;",
        "setShownNotificationUniqueIds",
        "(Ljava/util/Set;)V",
        "shownNotificationUniqueIds",
        "q",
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
.field public static final q:Lq/c$d;

.field public static final r:LF2/n;


# instance fields
.field public final c:Landroid/content/Context;

.field public final d:LB0/c;

.field public final e:Lh/d;

.field public final f:Lt1/c;

.field public final g:Ls1/h;

.field public final h:LS0/a;

.field public final i:LB4/f;

.field public final j:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lq/a$c;",
            ">;"
        }
    .end annotation
.end field

.field public final k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final l:Lq/c$c;

.field public final m:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lq/a;",
            ">;"
        }
    .end annotation
.end field

.field public n:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Lq/d;",
            "Lq/c$e;",
            ">;"
        }
    .end annotation
.end field

.field public final o:Lp2/K;

.field public p:Lq/e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lq/c$d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lq/c$d;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq/c;->q:Lq/c$d;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, Lq/b;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lq/c;->r:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LB0/c;Lh/d;Lt1/c;Ls1/h;LS0/a;LB4/f;Lp2/e;Lp2/M;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p9

    .line 18
    .line 19
    const-string v9, "context"

    .line 20
    .line 21
    invoke-static {v1, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v9, "notificationManager"

    .line 25
    .line 26
    invoke-static {v2, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v9, "appsProvider"

    .line 30
    .line 31
    invoke-static {v3, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string/jumbo v9, "storage"

    .line 35
    .line 36
    .line 37
    invoke-static {v4, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const-string v9, "links"

    .line 41
    .line 42
    invoke-static {v5, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string v9, "protectionSettingsManager"

    .line 46
    .line 47
    invoke-static {v6, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const-string v9, "localization"

    .line 51
    .line 52
    invoke-static {v7, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string v9, "bus"

    .line 56
    .line 57
    move-object/from16 v10, p8

    .line 58
    .line 59
    invoke-static {v10, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const-string/jumbo v9, "threading"

    .line 63
    .line 64
    .line 65
    invoke-static {v8, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 69
    .line 70
    .line 71
    iput-object v1, v0, Lq/c;->c:Landroid/content/Context;

    .line 72
    .line 73
    iput-object v2, v0, Lq/c;->d:LB0/c;

    .line 74
    .line 75
    iput-object v3, v0, Lq/c;->e:Lh/d;

    .line 76
    .line 77
    iput-object v4, v0, Lq/c;->f:Lt1/c;

    .line 78
    .line 79
    iput-object v5, v0, Lq/c;->g:Ls1/h;

    .line 80
    .line 81
    iput-object v6, v0, Lq/c;->h:LS0/a;

    .line 82
    .line 83
    iput-object v7, v0, Lq/c;->i:LB4/f;

    .line 84
    .line 85
    sget-object v1, Lq/f$c;->b:Lq/f$c;

    .line 86
    .line 87
    invoke-virtual {v1}, Lq/f;->a()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    new-instance v3, Lq/a$c;

    .line 92
    .line 93
    const/4 v4, 0x0

    .line 94
    const/4 v5, 0x2

    .line 95
    invoke-direct {v3, v1, v4, v5, v4}, Lq/a$c;-><init>(Lq/f;Lcom/adguard/android/storage/RoutingMode;ILkotlin/jvm/internal/h;)V

    .line 96
    .line 97
    .line 98
    invoke-static {v2, v3}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 99
    .line 100
    .line 101
    move-result-object v11

    .line 102
    sget-object v1, Lq/f$d;->b:Lq/f$d;

    .line 103
    .line 104
    invoke-virtual {v1}, Lq/f;->a()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    new-instance v3, Lq/a$c;

    .line 109
    .line 110
    invoke-direct {v3, v1, v4, v5, v4}, Lq/a$c;-><init>(Lq/f;Lcom/adguard/android/storage/RoutingMode;ILkotlin/jvm/internal/h;)V

    .line 111
    .line 112
    .line 113
    invoke-static {v2, v3}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 114
    .line 115
    .line 116
    move-result-object v12

    .line 117
    sget-object v1, Lq/f$n;->b:Lq/f$n;

    .line 118
    .line 119
    invoke-virtual {v1}, Lq/f;->a()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    new-instance v3, Lq/a$c;

    .line 124
    .line 125
    invoke-direct {v3, v1, v4, v5, v4}, Lq/a$c;-><init>(Lq/f;Lcom/adguard/android/storage/RoutingMode;ILkotlin/jvm/internal/h;)V

    .line 126
    .line 127
    .line 128
    invoke-static {v2, v3}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 129
    .line 130
    .line 131
    move-result-object v13

    .line 132
    sget-object v1, Lq/f$o;->b:Lq/f$o;

    .line 133
    .line 134
    invoke-virtual {v1}, Lq/f;->a()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    new-instance v3, Lq/a$c;

    .line 139
    .line 140
    invoke-direct {v3, v1, v4, v5, v4}, Lq/a$c;-><init>(Lq/f;Lcom/adguard/android/storage/RoutingMode;ILkotlin/jvm/internal/h;)V

    .line 141
    .line 142
    .line 143
    invoke-static {v2, v3}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 144
    .line 145
    .line 146
    move-result-object v14

    .line 147
    sget-object v1, Lq/f$l;->b:Lq/f$l;

    .line 148
    .line 149
    invoke-virtual {v1}, Lq/f;->a()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    new-instance v3, Lq/a$c;

    .line 154
    .line 155
    invoke-direct {v3, v1, v4, v5, v4}, Lq/a$c;-><init>(Lq/f;Lcom/adguard/android/storage/RoutingMode;ILkotlin/jvm/internal/h;)V

    .line 156
    .line 157
    .line 158
    invoke-static {v2, v3}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 159
    .line 160
    .line 161
    move-result-object v15

    .line 162
    sget-object v1, Lq/f$m;->b:Lq/f$m;

    .line 163
    .line 164
    invoke-virtual {v1}, Lq/f;->a()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    new-instance v3, Lq/a$c;

    .line 169
    .line 170
    invoke-direct {v3, v1, v4, v5, v4}, Lq/a$c;-><init>(Lq/f;Lcom/adguard/android/storage/RoutingMode;ILkotlin/jvm/internal/h;)V

    .line 171
    .line 172
    .line 173
    invoke-static {v2, v3}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 174
    .line 175
    .line 176
    move-result-object v16

    .line 177
    sget-object v1, Lq/f$g;->b:Lq/f$g;

    .line 178
    .line 179
    invoke-virtual {v1}, Lq/f;->a()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    new-instance v3, Lq/a$c;

    .line 184
    .line 185
    invoke-direct {v3, v1, v4, v5, v4}, Lq/a$c;-><init>(Lq/f;Lcom/adguard/android/storage/RoutingMode;ILkotlin/jvm/internal/h;)V

    .line 186
    .line 187
    .line 188
    invoke-static {v2, v3}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 189
    .line 190
    .line 191
    move-result-object v17

    .line 192
    sget-object v1, Lq/f$f;->b:Lq/f$f;

    .line 193
    .line 194
    invoke-virtual {v1}, Lq/f;->a()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    new-instance v3, Lq/a$c;

    .line 199
    .line 200
    invoke-direct {v3, v1, v4, v5, v4}, Lq/a$c;-><init>(Lq/f;Lcom/adguard/android/storage/RoutingMode;ILkotlin/jvm/internal/h;)V

    .line 201
    .line 202
    .line 203
    invoke-static {v2, v3}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 204
    .line 205
    .line 206
    move-result-object v18

    .line 207
    sget-object v1, Lq/f$a;->b:Lq/f$a;

    .line 208
    .line 209
    invoke-virtual {v1}, Lq/f;->a()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    new-instance v3, Lq/a$c;

    .line 214
    .line 215
    sget-object v4, Lcom/adguard/android/storage/RoutingMode;->ManualProxy:Lcom/adguard/android/storage/RoutingMode;

    .line 216
    .line 217
    invoke-direct {v3, v1, v4}, Lq/a$c;-><init>(Lq/f;Lcom/adguard/android/storage/RoutingMode;)V

    .line 218
    .line 219
    .line 220
    invoke-static {v2, v3}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 221
    .line 222
    .line 223
    move-result-object v19

    .line 224
    sget-object v1, Lq/f$b;->b:Lq/f$b;

    .line 225
    .line 226
    invoke-virtual {v1}, Lq/f;->a()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    new-instance v3, Lq/a$c;

    .line 231
    .line 232
    invoke-direct {v3, v1, v4}, Lq/a$c;-><init>(Lq/f;Lcom/adguard/android/storage/RoutingMode;)V

    .line 233
    .line 234
    .line 235
    invoke-static {v2, v3}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 236
    .line 237
    .line 238
    move-result-object v20

    .line 239
    filled-new-array/range {v11 .. v20}, [Lm6/n;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    invoke-static {v1}, Ln6/L;->k([Lm6/n;)Ljava/util/Map;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    iput-object v1, v0, Lq/c;->j:Ljava/util/Map;

    .line 248
    .line 249
    const-string v1, "ko"

    .line 250
    .line 251
    const-string v2, "ko-KR"

    .line 252
    .line 253
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    invoke-static {v1}, Ln6/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    iput-object v1, v0, Lq/c;->k:Ljava/util/List;

    .line 262
    .line 263
    new-instance v2, Lq/c$c;

    .line 264
    .line 265
    invoke-direct {v2}, Lq/c$c;-><init>()V

    .line 266
    .line 267
    .line 268
    iput-object v2, v0, Lq/c;->l:Lq/c$c;

    .line 269
    .line 270
    sget-object v2, Lq/f$k;->b:Lq/f$k;

    .line 271
    .line 272
    invoke-virtual {v2}, Lq/f;->a()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v3

    .line 276
    new-instance v4, Lq/a$a;

    .line 277
    .line 278
    sget-object v5, Lcom/adguard/android/storage/RoutingMode;->LocalVpn:Lcom/adguard/android/storage/RoutingMode;

    .line 279
    .line 280
    invoke-direct {v4, v2, v5}, Lq/a$a;-><init>(Lq/f;Lcom/adguard/android/storage/RoutingMode;)V

    .line 281
    .line 282
    .line 283
    invoke-static {v3, v4}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    sget-object v3, Lq/f$e;->b:Lq/f$e;

    .line 288
    .line 289
    invoke-virtual {v3}, Lq/f;->a()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v4

    .line 293
    new-instance v6, Lq/a$a;

    .line 294
    .line 295
    invoke-direct {v6, v3, v5}, Lq/a$a;-><init>(Lq/f;Lcom/adguard/android/storage/RoutingMode;)V

    .line 296
    .line 297
    .line 298
    invoke-static {v4, v6}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 299
    .line 300
    .line 301
    move-result-object v3

    .line 302
    sget-object v4, Lq/f$h;->b:Lq/f$h;

    .line 303
    .line 304
    invoke-virtual {v4}, Lq/f;->a()Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v6

    .line 308
    new-instance v7, Lq/a$b;

    .line 309
    .line 310
    invoke-direct {v7, v4, v5, v1}, Lq/a$b;-><init>(Lq/f;Lcom/adguard/android/storage/RoutingMode;Ljava/util/List;)V

    .line 311
    .line 312
    .line 313
    invoke-static {v6, v7}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 314
    .line 315
    .line 316
    move-result-object v4

    .line 317
    sget-object v6, Lq/f$j;->b:Lq/f$j;

    .line 318
    .line 319
    invoke-virtual {v6}, Lq/f;->a()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v7

    .line 323
    new-instance v9, Lq/a$b;

    .line 324
    .line 325
    invoke-direct {v9, v6, v5, v1}, Lq/a$b;-><init>(Lq/f;Lcom/adguard/android/storage/RoutingMode;Ljava/util/List;)V

    .line 326
    .line 327
    .line 328
    invoke-static {v7, v9}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 329
    .line 330
    .line 331
    move-result-object v6

    .line 332
    sget-object v7, Lq/f$i;->b:Lq/f$i;

    .line 333
    .line 334
    invoke-virtual {v7}, Lq/f;->a()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v9

    .line 338
    new-instance v11, Lq/a$b;

    .line 339
    .line 340
    invoke-direct {v11, v7, v5, v1}, Lq/a$b;-><init>(Lq/f;Lcom/adguard/android/storage/RoutingMode;Ljava/util/List;)V

    .line 341
    .line 342
    .line 343
    invoke-static {v9, v11}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 344
    .line 345
    .line 346
    move-result-object v1

    .line 347
    filled-new-array {v2, v3, v4, v6, v1}, [Lm6/n;

    .line 348
    .line 349
    .line 350
    move-result-object v1

    .line 351
    invoke-static {v1}, Ln6/L;->k([Lm6/n;)Ljava/util/Map;

    .line 352
    .line 353
    .line 354
    move-result-object v1

    .line 355
    iput-object v1, v0, Lq/c;->m:Ljava/util/Map;

    .line 356
    .line 357
    new-instance v1, Ljava/util/HashMap;

    .line 358
    .line 359
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 360
    .line 361
    .line 362
    iput-object v1, v0, Lq/c;->n:Ljava/util/HashMap;

    .line 363
    .line 364
    const-string v1, "conflict-notifications"

    .line 365
    .line 366
    invoke-interface {v8, v1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 367
    .line 368
    .line 369
    move-result-object v1

    .line 370
    iput-object v1, v0, Lq/c;->o:Lp2/K;

    .line 371
    .line 372
    sget-object v1, Lq/e;->Standby:Lq/e;

    .line 373
    .line 374
    iput-object v1, v0, Lq/c;->p:Lq/e;

    .line 375
    .line 376
    new-instance v1, Lq/c$a;

    .line 377
    .line 378
    invoke-direct {v1, v0}, Lq/c$a;-><init>(Ljava/lang/Object;)V

    .line 379
    .line 380
    .line 381
    const-class v2, LE/m;

    .line 382
    .line 383
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    const/4 v3, 0x0

    .line 388
    const/4 v4, 0x0

    .line 389
    const/4 v5, 0x1

    .line 390
    move-object/from16 p1, p8

    .line 391
    .line 392
    move-object/from16 p2, v2

    .line 393
    .line 394
    move/from16 p3, v3

    .line 395
    .line 396
    move/from16 p4, v4

    .line 397
    .line 398
    move/from16 p5, v5

    .line 399
    .line 400
    move-object/from16 p6, v1

    .line 401
    .line 402
    invoke-interface/range {p1 .. p6}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 403
    .line 404
    .line 405
    new-instance v1, Lq/c$b;

    .line 406
    .line 407
    invoke-direct {v1, v0}, Lq/c$b;-><init>(Ljava/lang/Object;)V

    .line 408
    .line 409
    .line 410
    const-class v2, LN0/i;

    .line 411
    .line 412
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 413
    .line 414
    .line 415
    move-result-object v2

    .line 416
    move-object/from16 p2, v2

    .line 417
    .line 418
    move-object/from16 p6, v1

    .line 419
    .line 420
    invoke-interface/range {p1 .. p6}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 421
    .line 422
    .line 423
    sget-object v1, Lq/c;->r:LF2/n;

    .line 424
    .line 425
    const-string v2, "Conflict Case manager is initialized"

    .line 426
    .line 427
    invoke-interface {v1, v2}, LF2/n;->info(Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    return-void
.end method

.method public static final synthetic O0()LF2/n;
    .locals 1

    .line 1
    sget-object v0, Lq/c;->r:LF2/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic R1(Lq/c;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lq/c;->n:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic S1(Lq/c;)LB0/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lq/c;->d:LB0/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic T1(Lq/c;)LS0/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lq/c;->h:LS0/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic U1(Lq/c;Lq/d;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lq/c;->k2(Lq/d;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic V1(Lq/c;)Ljava/util/Set;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lq/c;->l2()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic W1(Lq/c;)Lq/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lq/c;->p:Lq/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic X1(Lq/c;)Lt1/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lq/c;->f:Lt1/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic Y1(Lq/c;Lq/d;Ljava/util/List;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lq/c;->m2(Lq/d;Ljava/util/List;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic Z1(Lq/c;Lq/d;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lq/c;->n2(Lq/d;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic a2(Lq/c;Ljava/lang/String;Lcom/adguard/android/storage/RoutingMode;)Lq/a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lq/c;->o2(Ljava/lang/String;Lcom/adguard/android/storage/RoutingMode;)Lq/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b2(Lq/c;)[Lq/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lq/c;->p2()[Lq/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final varargs synthetic c2(Lq/c;[Lq/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lq/c;->q2([Lq/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic d2(Lq/c;LE/m;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lq/c;->r2(LE/m;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic e2(Lq/c;LN0/i;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lq/c;->s2(LN0/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic f2(Lq/c;Lq/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq/c;->p:Lq/e;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic z0(Lq/c;)Lh/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lq/c;->e:Lh/d;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public bridge synthetic P1()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lq/c;->i2()LO/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final g2(Lq/d;Ljava/util/Set;)Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq/d;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "Lkotlin/jvm/functions/Function2<",
            "LJ3/a;",
            "Landroid/content/Context;",
            "Lm6/E;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lq/c$g;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lq/c$g;-><init>(Lq/c;Lq/d;Ljava/util/Set;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public h2(Ljava/util/List;Ljava/util/Set;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "excludeCodes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "locales"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of v0, p1, Ljava/util/Collection;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_4

    .line 32
    .line 33
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Ljava/lang/String;

    .line 38
    .line 39
    instance-of v2, p2, Ljava/util/Collection;

    .line 40
    .line 41
    if-eqz v2, :cond_2

    .line 42
    .line 43
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    :cond_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_1

    .line 59
    .line 60
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    check-cast v3, Ljava/lang/String;

    .line 65
    .line 66
    const/4 v4, 0x1

    .line 67
    invoke-static {v3, v0, v4}, LV7/o;->x(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-eqz v3, :cond_3

    .line 72
    .line 73
    move v1, v4

    .line 74
    :cond_4
    :goto_1
    return v1
.end method

.method public i2()LO/b;
    .locals 2

    .line 1
    new-instance v0, LO/b;

    .line 2
    .line 3
    iget-object v1, p0, Lq/c;->f:Lt1/c;

    .line 4
    .line 5
    invoke-interface {v1}, Lt1/c;->a()Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, LO/b;-><init>(Ljava/util/Set;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public j2(Landroid/content/Context;)Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lq/c;->i:LB4/f;

    .line 7
    .line 8
    sget-object v1, Lq/c;->r:LF2/n;

    .line 9
    .line 10
    invoke-static {v0, p1, v1}, LB4/g;->a(LB4/f;Landroid/content/Context;LF2/n;)Ljava/util/Collection;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Ln6/q;->X0(Ljava/lang/Iterable;)Ljava/util/HashSet;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lq/c;->i:LB4/f;

    .line 19
    .line 20
    invoke-virtual {v1}, LB4/f;->a()LB4/e;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, LB4/e;->a()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Landroid/os/LocaleList;->isEmpty()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    xor-int/lit8 v1, v1, 0x1

    .line 48
    .line 49
    if-eqz v1, :cond_0

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/4 p1, 0x0

    .line 53
    :goto_0
    if-eqz p1, :cond_1

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-virtual {p1, v1}, Landroid/os/LocaleList;->get(I)Ljava/util/Locale;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    :cond_1
    return-object v0
.end method

.method public final k2(Lq/d;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lq/c$f;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-ne p1, v0, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Lq/c;->g:Ls1/h;

    .line 19
    .line 20
    invoke-interface {p1}, Ls1/h;->j()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance p1, Lm6/l;

    .line 26
    .line 27
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 28
    .line 29
    .line 30
    throw p1

    .line 31
    :cond_1
    iget-object p1, p0, Lq/c;->g:Ls1/h;

    .line 32
    .line 33
    invoke-interface {p1}, Ls1/h;->u()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    iget-object p1, p0, Lq/c;->g:Ls1/h;

    .line 39
    .line 40
    invoke-interface {p1}, Ls1/h;->y()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    :goto_0
    return-object p1
.end method

.method public final l2()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lq/c;->f:Lt1/c;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/c;->a()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lq/c;->l:Lq/c$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Lq/c$c;->a()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public m1([Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "packageNames"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lq/c;->o:Lp2/K;

    .line 7
    .line 8
    new-instance v1, Lq/c$j;

    .line 9
    .line 10
    invoke-direct {v1, p1, p0}, Lq/c$j;-><init>([Ljava/lang/String;Lq/c;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final m2(Lq/d;Ljava/util/List;)Ljava/lang/String;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq/d;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    sget-object v0, Lq/c$f;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-ne p1, v0, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Lq/c;->c:Landroid/content/Context;

    .line 19
    .line 20
    sget v0, Le/j;->L:I

    .line 21
    .line 22
    const/16 v8, 0x3e

    .line 23
    .line 24
    const/4 v9, 0x0

    .line 25
    const-string v2, ", "

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v5, 0x0

    .line 30
    const/4 v6, 0x0

    .line 31
    const/4 v7, 0x0

    .line 32
    move-object v1, p2

    .line 33
    invoke-static/range {v1 .. v9}, Ln6/q;->v0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p1, v0, p2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    new-instance p1, Lm6/l;

    .line 47
    .line 48
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 49
    .line 50
    .line 51
    throw p1

    .line 52
    :cond_1
    iget-object p1, p0, Lq/c;->c:Landroid/content/Context;

    .line 53
    .line 54
    sget p2, Le/j;->I:I

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    iget-object p1, p0, Lq/c;->c:Landroid/content/Context;

    .line 62
    .line 63
    sget v0, Le/j;->H:I

    .line 64
    .line 65
    const/16 v8, 0x3e

    .line 66
    .line 67
    const/4 v9, 0x0

    .line 68
    const-string v2, ", "

    .line 69
    .line 70
    const/4 v3, 0x0

    .line 71
    const/4 v4, 0x0

    .line 72
    const/4 v5, 0x0

    .line 73
    const/4 v6, 0x0

    .line 74
    const/4 v7, 0x0

    .line 75
    move-object v1, p2

    .line 76
    invoke-static/range {v1 .. v9}, Ln6/q;->v0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-virtual {p1, v0, p2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    :goto_0
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    return-object p1
.end method

.method public final n2(Lq/d;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lq/c$f;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-ne p1, v0, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Lq/c;->c:Landroid/content/Context;

    .line 19
    .line 20
    sget v0, Le/j;->M:I

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Lm6/l;

    .line 28
    .line 29
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    iget-object p1, p0, Lq/c;->c:Landroid/content/Context;

    .line 34
    .line 35
    sget v0, Le/j;->J:I

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    iget-object p1, p0, Lq/c;->c:Landroid/content/Context;

    .line 43
    .line 44
    sget v0, Le/j;->K:I

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    :goto_0
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-object p1
.end method

.method public final o2(Ljava/lang/String;Lcom/adguard/android/storage/RoutingMode;)Lq/a;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lq/c;->l2()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    sget-object p2, Lq/c;->r:LF2/n;

    .line 13
    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v2, "App conflict notification for "

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string p1, " was shown earlier"

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-interface {p2, p1}, LF2/n;->debug(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object v0, p0, Lq/c;->j:Ljava/util/Map;

    .line 41
    .line 42
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Lq/a$c;

    .line 47
    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    invoke-virtual {p1}, Lq/a$c;->c()Lcom/adguard/android/storage/RoutingMode;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    invoke-virtual {p1}, Lq/a$c;->c()Lcom/adguard/android/storage/RoutingMode;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    if-ne v0, p2, :cond_2

    .line 61
    .line 62
    :cond_1
    move-object v1, p1

    .line 63
    :cond_2
    :goto_0
    return-object v1
.end method

.method public final p2()[Lq/a;
    .locals 8

    .line 1
    iget-object v0, p0, Lq/c;->e:Lh/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lh/d;->a(Z)Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v2, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_6

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Lh/d$d;

    .line 28
    .line 29
    invoke-virtual {p0}, Lq/c;->l2()Ljava/util/Set;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v3}, Lh/d$d;->b()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    invoke-interface {v4, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    const/4 v5, 0x0

    .line 42
    if-eqz v4, :cond_1

    .line 43
    .line 44
    sget-object v4, Lq/c;->r:LF2/n;

    .line 45
    .line 46
    invoke-virtual {v3}, Lh/d$d;->b()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    new-instance v6, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v7, "App conflict notification for "

    .line 56
    .line 57
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v3, " was shown earlier"

    .line 64
    .line 65
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-interface {v4, v3}, LF2/n;->debug(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_1
    iget-object v4, p0, Lq/c;->m:Ljava/util/Map;

    .line 77
    .line 78
    invoke-virtual {v3}, Lh/d$d;->b()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    check-cast v3, Lq/a;

    .line 87
    .line 88
    instance-of v4, v3, Lq/a$a;

    .line 89
    .line 90
    if-eqz v4, :cond_2

    .line 91
    .line 92
    move-object v4, v3

    .line 93
    check-cast v4, Lq/a$a;

    .line 94
    .line 95
    invoke-virtual {v4}, Lq/a$a;->c()Lcom/adguard/android/storage/RoutingMode;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    if-eqz v6, :cond_4

    .line 100
    .line 101
    invoke-virtual {v4}, Lq/a$a;->c()Lcom/adguard/android/storage/RoutingMode;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    iget-object v6, p0, Lq/c;->h:LS0/a;

    .line 106
    .line 107
    invoke-interface {v6}, LS0/a;->q0()Lcom/adguard/android/storage/RoutingMode;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    if-ne v4, v6, :cond_5

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_2
    instance-of v4, v3, Lq/a$b;

    .line 115
    .line 116
    if-eqz v4, :cond_5

    .line 117
    .line 118
    move-object v4, v3

    .line 119
    check-cast v4, Lq/a$b;

    .line 120
    .line 121
    invoke-virtual {v4}, Lq/a$b;->d()Lcom/adguard/android/storage/RoutingMode;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    if-eqz v6, :cond_3

    .line 126
    .line 127
    invoke-virtual {v4}, Lq/a$b;->d()Lcom/adguard/android/storage/RoutingMode;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    iget-object v7, p0, Lq/c;->h:LS0/a;

    .line 132
    .line 133
    invoke-interface {v7}, LS0/a;->q0()Lcom/adguard/android/storage/RoutingMode;

    .line 134
    .line 135
    .line 136
    move-result-object v7

    .line 137
    if-ne v6, v7, :cond_5

    .line 138
    .line 139
    :cond_3
    invoke-virtual {v4}, Lq/a$b;->c()Ljava/util/List;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    iget-object v6, p0, Lq/c;->c:Landroid/content/Context;

    .line 144
    .line 145
    invoke-virtual {p0, v6}, Lq/c;->j2(Landroid/content/Context;)Ljava/util/Set;

    .line 146
    .line 147
    .line 148
    move-result-object v6

    .line 149
    invoke-virtual {p0, v4, v6}, Lq/c;->h2(Ljava/util/List;Ljava/util/Set;)Z

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    if-eqz v4, :cond_5

    .line 154
    .line 155
    :cond_4
    :goto_1
    move-object v5, v3

    .line 156
    :cond_5
    :goto_2
    if-eqz v5, :cond_0

    .line 157
    .line 158
    invoke-interface {v2, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    goto/16 :goto_0

    .line 162
    .line 163
    :cond_6
    new-array v0, v1, [Lq/a;

    .line 164
    .line 165
    invoke-interface {v2, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    check-cast v0, [Lq/a;

    .line 170
    .line 171
    return-object v0
.end method

.method public final varargs q2([Lq/a;)V
    .locals 3

    .line 1
    invoke-static {p1}, Ln6/i;->G([Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lq/a;

    .line 20
    .line 21
    invoke-virtual {v0}, Lq/a;->a()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0}, Lq/a;->b()Lq/d;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {p0, v0}, Lq/c;->t2(Lq/a;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p0, v1, v2, v0}, Lq/c;->u2(Ljava/lang/String;Lq/d;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    return-void
.end method

.method public final r2(LE/m;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lq/c;->o:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lq/c$h;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lq/c$h;-><init>(Lq/c;LE/m;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final s2(LN0/i;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lq/c;->o:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lq/c$i;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0}, Lq/c$i;-><init>(LN0/i;Lq/c;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final t2(Lq/a;)Ljava/lang/String;
    .locals 1

    .line 1
    instance-of v0, p1, Lq/a$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lq/a$c;

    .line 6
    .line 7
    invoke-virtual {p1}, Lq/a$c;->d()Lq/f;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lq/f;->a()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    instance-of v0, p1, Lq/a$a;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    check-cast p1, Lq/a$a;

    .line 21
    .line 22
    invoke-virtual {p1}, Lq/a$a;->d()Lq/f;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lq/f;->a()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    instance-of v0, p1, Lq/a$b;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    check-cast p1, Lq/a$b;

    .line 36
    .line 37
    invoke-virtual {p1}, Lq/a$b;->e()Lq/f;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Lq/f;->a()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    :goto_0
    return-object p1

    .line 46
    :cond_2
    new-instance p1, Lm6/l;

    .line 47
    .line 48
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 49
    .line 50
    .line 51
    throw p1
.end method

.method public final u2(Ljava/lang/String;Lq/d;Ljava/lang/String;)V
    .locals 7

    .line 1
    sget-object v0, Lq/c;->r:LF2/n;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "The conflict case \'"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p1, "\' is occurred, let\'s show the notification"

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-interface {v0, p1}, LF2/n;->debug(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lq/c;->n:Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Lq/c$e;

    .line 35
    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    invoke-virtual {p1}, Lq/c$e;->b()Ljava/util/Set;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-nez p1, :cond_1

    .line 43
    .line 44
    :cond_0
    new-instance p1, Ljava/util/HashSet;

    .line 45
    .line 46
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 47
    .line 48
    .line 49
    :cond_1
    if-eqz p3, :cond_2

    .line 50
    .line 51
    invoke-interface {p1, p3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    :cond_2
    invoke-virtual {p0, p2, p1}, Lq/c;->g2(Lq/d;Ljava/util/Set;)Lkotlin/jvm/functions/Function2;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    iget-object p3, p0, Lq/c;->n:Ljava/util/HashMap;

    .line 59
    .line 60
    invoke-virtual {p3, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    check-cast p3, Lq/c$e;

    .line 65
    .line 66
    if-nez p3, :cond_3

    .line 67
    .line 68
    iget-object v0, p0, Lq/c;->d:LB0/c;

    .line 69
    .line 70
    sget-object v1, LB0/a;->AppConflict:LB0/a;

    .line 71
    .line 72
    const/4 v4, 0x4

    .line 73
    const/4 v5, 0x0

    .line 74
    const/4 p3, 0x0

    .line 75
    move-object v2, v3

    .line 76
    move-object v3, p3

    .line 77
    invoke-static/range {v0 .. v5}, LP3/f$a;->b(LP3/f;LP3/c;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LP3/e;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    iget-object v0, p0, Lq/c;->n:Ljava/util/HashMap;

    .line 82
    .line 83
    new-instance v1, Lq/c$e;

    .line 84
    .line 85
    invoke-direct {v1, p3, p1}, Lq/c$e;-><init>(LP3/e;Ljava/util/Set;)V

    .line 86
    .line 87
    .line 88
    invoke-interface {v0, p2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_3
    iget-object v0, p0, Lq/c;->d:LB0/c;

    .line 93
    .line 94
    sget-object v1, LB0/a;->AppConflict:LB0/a;

    .line 95
    .line 96
    invoke-virtual {p3}, Lq/c$e;->a()LP3/e;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    const/16 v5, 0x8

    .line 101
    .line 102
    const/4 v6, 0x0

    .line 103
    const/4 v4, 0x0

    .line 104
    invoke-static/range {v0 .. v6}, LP3/f$a;->c(LP3/f;LP3/c;LP3/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :goto_0
    return-void
.end method
