.class public final LC0/e;
.super Ljava/lang/Object;
.source "OutboundProxyManagerImpl.kt"

# interfaces
.implements LC0/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC0/e$d;,
        LC0/e$e;,
        LC0/e$f;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00d0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008 \u0018\u0000 \u0090\u00012\u00020\u0001:\u0003QSUBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J%\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u001d0\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010&\u001a\u00020!2\u0006\u0010%\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010*\u001a\u00020!2\u0006\u0010)\u001a\u00020(H\u0002\u00a2\u0006\u0004\u0008*\u0010+J\u0017\u0010,\u001a\u00020!2\u0006\u0010)\u001a\u00020(H\u0002\u00a2\u0006\u0004\u0008,\u0010+J\u001b\u0010.\u001a\u0004\u0018\u00010\u001d2\u0008\u0010-\u001a\u0004\u0018\u00010(H\u0002\u00a2\u0006\u0004\u0008.\u0010/J\u001b\u00102\u001a\u0004\u0018\u00010\u001d2\u0008\u00101\u001a\u0004\u0018\u000100H\u0002\u00a2\u0006\u0004\u00082\u00103J)\u00107\u001a\u00020\u001a2\u0018\u00106\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001505\u0012\u0004\u0012\u00020\u001a04H\u0002\u00a2\u0006\u0004\u00087\u00108J\u0019\u00109\u001a\u0004\u0018\u0001002\u0006\u0010)\u001a\u00020(H\u0002\u00a2\u0006\u0004\u00089\u0010:J\u0015\u0010<\u001a\u0004\u0018\u00010;*\u00020(H\u0002\u00a2\u0006\u0004\u0008<\u0010=J\u000f\u0010>\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008>\u0010?J\u001f\u0010@\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008@\u0010AJ\u0017\u0010D\u001a\u00020B2\u0006\u0010C\u001a\u00020BH\u0016\u00a2\u0006\u0004\u0008D\u0010EJ\u0019\u0010F\u001a\u0004\u0018\u00010\u001d2\u0006\u0010C\u001a\u00020BH\u0016\u00a2\u0006\u0004\u0008F\u0010GJ\u0017\u0010J\u001a\u00020I2\u0006\u0010H\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008J\u0010KJ\u000f\u0010M\u001a\u00020LH\u0016\u00a2\u0006\u0004\u0008M\u0010NR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008O\u0010PR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008S\u0010TR\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008U\u0010VR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008W\u0010XR\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Y\u0010ZR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008[\u0010\\R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008^\u0010_R\u0014\u0010d\u001a\u00020a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008b\u0010cR\u0018\u0010h\u001a\u00060eR\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008f\u0010gR\u001b\u0010n\u001a\u00020i8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008j\u0010k\u001a\u0004\u0008l\u0010mR&\u0010t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020q0p0o8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008r\u0010sR \u0010w\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020q0p8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008u\u0010vR\u0016\u0010z\u001a\u0004\u0018\u00010\u001d8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008x\u0010yR%\u0010\u0080\u0001\u001a\u00020!2\u0006\u0010{\u001a\u00020!8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008|\u0010}\"\u0004\u0008~\u0010\u007fR\'\u0010\u0083\u0001\u001a\u00020!2\u0006\u0010{\u001a\u00020!8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0081\u0001\u0010}\"\u0005\u0008\u0082\u0001\u0010\u007fR4\u0010\u0087\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001d0\u00142\u000c\u0010{\u001a\u0008\u0012\u0004\u0012\u00020\u001d0\u00148V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u0084\u0001\u0010\u0017\"\u0006\u0008\u0085\u0001\u0010\u0086\u0001R-\u0010\u008c\u0001\u001a\u0004\u0018\u00010B2\u0008\u0010{\u001a\u0004\u0018\u00010B8V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0088\u0001\u0010\u0089\u0001\"\u0006\u0008\u008a\u0001\u0010\u008b\u0001R4\u0010\u008f\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u00142\u000c\u0010{\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u00148V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u008d\u0001\u0010\u0017\"\u0006\u0008\u008e\u0001\u0010\u0086\u0001\u00a8\u0006\u0091\u0001"
    }
    d2 = {
        "LC0/e;",
        "LC0/d;",
        "Landroid/content/Context;",
        "context",
        "Lt1/J;",
        "storage",
        "Lk/b;",
        "automationManager",
        "Lh/d;",
        "appsProvider",
        "LB4/f;",
        "localization",
        "Lp2/e;",
        "bus",
        "Ln1/l;",
        "socketProtectorHolder",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Landroid/content/Context;Lt1/J;Lk/b;Lh/d;LB4/f;Lp2/e;Ln1/l;Lp2/M;)V",
        "",
        "Lo1/n;",
        "q2",
        "()Ljava/util/List;",
        "Lh/d$e;",
        "event",
        "Lm6/E;",
        "p2",
        "(Lh/d$e;)V",
        "LC0/c;",
        "outboundProxy",
        "t2",
        "(LC0/c;)Ljava/util/List;",
        "",
        "select",
        "b2",
        "(LC0/c;Z)Ljava/util/List;",
        "enable",
        "c2",
        "(Z)Z",
        "",
        "extra",
        "d2",
        "(Ljava/lang/String;)Z",
        "r2",
        "name",
        "f2",
        "(Ljava/lang/String;)LC0/c;",
        "LC0/c$a;",
        "proxySettings",
        "g2",
        "(LC0/c$a;)LC0/c;",
        "Lkotlin/Function1;",
        "",
        "block",
        "z2",
        "(Lkotlin/jvm/functions/Function1;)V",
        "n2",
        "(Ljava/lang/String;)LC0/c$a;",
        "Lcom/adguard/corelibs/network/OutboundProxyMode;",
        "y2",
        "(Ljava/lang/String;)Lcom/adguard/corelibs/network/OutboundProxyMode;",
        "J1",
        "()V",
        "u2",
        "(LC0/c;Z)V",
        "",
        "id",
        "s2",
        "(I)I",
        "m2",
        "(I)LC0/c;",
        "integrationEnabled",
        "LC0/d$b;",
        "b",
        "(Z)LC0/d$b;",
        "LX/a;",
        "e2",
        "()LX/a;",
        "c",
        "Landroid/content/Context;",
        "d",
        "Lt1/J;",
        "e",
        "Lk/b;",
        "f",
        "Lh/d;",
        "g",
        "LB4/f;",
        "h",
        "Lp2/e;",
        "i",
        "Ln1/l;",
        "LC0/b;",
        "j",
        "LC0/b;",
        "orbotSupporter",
        "Lp2/K;",
        "k",
        "Lp2/K;",
        "singleThreadForPermissions",
        "LC0/e$f;",
        "l",
        "LC0/e$f;",
        "outboundProxyAutomatableModuleAssistant",
        "LC0/e$d;",
        "m",
        "Lm6/g;",
        "i2",
        "()LC0/e$d;",
        "assistant",
        "Lm2/a;",
        "",
        "LC0/f;",
        "n",
        "Lm2/a;",
        "rulesBox",
        "j2",
        "()Ljava/util/Map;",
        "outboundProxyPermissions",
        "E0",
        "()LC0/c;",
        "selectedProxy",
        "value",
        "s",
        "()Z",
        "s1",
        "(Z)V",
        "outboundProxyEnabled",
        "h2",
        "setAllowToFilterDnsRequests",
        "allowToFilterDnsRequests",
        "l2",
        "w2",
        "(Ljava/util/List;)V",
        "proxies",
        "o2",
        "()Ljava/lang/Integer;",
        "x2",
        "(Ljava/lang/Integer;)V",
        "selectedProxyId",
        "k2",
        "v2",
        "outboundProxyPermissionsList",
        "o",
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
.field public static final o:LC0/e$e;

.field public static final p:LF2/n;


# instance fields
.field public final c:Landroid/content/Context;

.field public final d:Lt1/J;

.field public final e:Lk/b;

.field public final f:Lh/d;

.field public final g:LB4/f;

.field public final h:Lp2/e;

.field public final i:Ln1/l;

.field public final j:LC0/b;

.field public final k:Lp2/K;

.field public final l:LC0/e$f;

.field public final m:Lm6/g;

.field public final n:Lm2/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm2/a<",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LC0/f;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LC0/e$e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LC0/e$e;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LC0/e;->o:LC0/e$e;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, LC0/d;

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
    sput-object v0, LC0/e;->p:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lt1/J;Lk/b;Lh/d;LB4/f;Lp2/e;Ln1/l;Lp2/M;)V
    .locals 7

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "storage"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "automationManager"

    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "appsProvider"

    .line 18
    .line 19
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "localization"

    .line 23
    .line 24
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v0, "bus"

    .line 28
    .line 29
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string/jumbo v0, "socketProtectorHolder"

    .line 33
    .line 34
    .line 35
    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string/jumbo v0, "threading"

    .line 39
    .line 40
    .line 41
    invoke-static {p8, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, LC0/e;->c:Landroid/content/Context;

    .line 48
    .line 49
    iput-object p2, p0, LC0/e;->d:Lt1/J;

    .line 50
    .line 51
    iput-object p3, p0, LC0/e;->e:Lk/b;

    .line 52
    .line 53
    iput-object p4, p0, LC0/e;->f:Lh/d;

    .line 54
    .line 55
    iput-object p5, p0, LC0/e;->g:LB4/f;

    .line 56
    .line 57
    iput-object p6, p0, LC0/e;->h:Lp2/e;

    .line 58
    .line 59
    iput-object p7, p0, LC0/e;->i:Ln1/l;

    .line 60
    .line 61
    const-string p2, "outbound-proxy-manager-permissions"

    .line 62
    .line 63
    invoke-interface {p8, p2}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    iput-object p2, p0, LC0/e;->k:Lp2/K;

    .line 68
    .line 69
    new-instance p3, LC0/e$f;

    .line 70
    .line 71
    invoke-direct {p3, p0}, LC0/e$f;-><init>(LC0/e;)V

    .line 72
    .line 73
    .line 74
    iput-object p3, p0, LC0/e;->l:LC0/e$f;

    .line 75
    .line 76
    sget-object p4, LC0/e$g;->e:LC0/e$g;

    .line 77
    .line 78
    invoke-static {p4}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 79
    .line 80
    .line 81
    move-result-object p4

    .line 82
    iput-object p4, p0, LC0/e;->m:Lm6/g;

    .line 83
    .line 84
    new-instance p4, Lm2/a;

    .line 85
    .line 86
    sget-object v1, Lm2/b$b;->b:Lm2/b$b;

    .line 87
    .line 88
    new-instance v4, LC0/e$k;

    .line 89
    .line 90
    invoke-direct {v4, p0}, LC0/e$k;-><init>(LC0/e;)V

    .line 91
    .line 92
    .line 93
    const/4 v5, 0x6

    .line 94
    const/4 v6, 0x0

    .line 95
    const/4 v2, 0x0

    .line 96
    const/4 v3, 0x0

    .line 97
    move-object v0, p4

    .line 98
    invoke-direct/range {v0 .. v6}, Lm2/a;-><init>(Lm2/b;ZZLB6/a;ILkotlin/jvm/internal/h;)V

    .line 99
    .line 100
    .line 101
    iput-object p4, p0, LC0/e;->n:Lm2/a;

    .line 102
    .line 103
    sget-object p4, LC0/e$a;->e:LC0/e$a;

    .line 104
    .line 105
    invoke-interface {p2, p4}, Lp2/O;->a(LB6/a;)V

    .line 106
    .line 107
    .line 108
    new-instance p4, LC0/b;

    .line 109
    .line 110
    invoke-direct {p4, p1, p6}, LC0/b;-><init>(Landroid/content/Context;Lp2/e;)V

    .line 111
    .line 112
    .line 113
    iput-object p4, p0, LC0/e;->j:LC0/b;

    .line 114
    .line 115
    invoke-virtual {p3}, LC0/e$f;->b()V

    .line 116
    .line 117
    .line 118
    new-instance v5, LC0/e$b;

    .line 119
    .line 120
    invoke-direct {v5, p0}, LC0/e$b;-><init>(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    const-class p1, Lh/d$e;

    .line 124
    .line 125
    invoke-static {p1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    const/4 v4, 0x1

    .line 130
    move-object v0, p6

    .line 131
    invoke-interface/range {v0 .. v5}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 132
    .line 133
    .line 134
    sget-object p1, LC0/e$c;->e:LC0/e$c;

    .line 135
    .line 136
    invoke-interface {p2, p1}, Lp2/O;->a(LB6/a;)V

    .line 137
    .line 138
    .line 139
    return-void
.end method

.method public static final synthetic O0(LC0/e;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC0/e;->d2(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic R1(LC0/e;)Lh/d;
    .locals 0

    .line 1
    iget-object p0, p0, LC0/e;->f:Lh/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic S1(LC0/e;)Lk/b;
    .locals 0

    .line 1
    iget-object p0, p0, LC0/e;->e:Lk/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic T1(LC0/e;)Lp2/e;
    .locals 0

    .line 1
    iget-object p0, p0, LC0/e;->h:Lp2/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic U1(LC0/e;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LC0/e;->c:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic V1()LF2/n;
    .locals 1

    .line 1
    sget-object v0, LC0/e;->p:LF2/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic W1(LC0/e;)Lm2/a;
    .locals 0

    .line 1
    iget-object p0, p0, LC0/e;->n:Lm2/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic X1(LC0/e;)Lt1/J;
    .locals 0

    .line 1
    iget-object p0, p0, LC0/e;->d:Lt1/J;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic Y1(LC0/e;Lh/d$e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LC0/e;->p2(Lh/d$e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic Z1(LC0/e;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC0/e;->r2(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic a2(LC0/e;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC0/e;->z2(Lkotlin/jvm/functions/Function1;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final c2(Z)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LC0/e;->s()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    invoke-virtual {p0, p1}, LC0/e;->s1(Z)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    return p1
.end method

.method private final p2(Lh/d$e;)V
    .locals 2

    .line 1
    iget-object v0, p0, LC0/e;->k:Lp2/K;

    .line 2
    .line 3
    new-instance v1, LC0/e$h;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LC0/e$h;-><init>(LC0/e;Lh/d$e;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static final synthetic z0(LC0/e;Z)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LC0/e;->c2(Z)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public E0()LC0/c;
    .locals 1

    .line 1
    invoke-virtual {p0}, LC0/e;->o2()Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0, v0}, LC0/e;->m2(I)LC0/c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    return-object v0
.end method

.method public J1()V
    .locals 1

    .line 1
    iget-object v0, p0, LC0/e;->j:LC0/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LC0/b;->d()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic P1()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LC0/e;->e2()LX/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public b(Z)LC0/d$b;
    .locals 3

    .line 1
    invoke-virtual {p0}, LC0/e;->E0()LC0/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    new-instance v2, LC0/d$b$a;

    .line 9
    .line 10
    invoke-direct {v2, v0}, LC0/d$b$a;-><init>(LC0/c;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, LC0/e;->s()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    move-object v1, v2

    .line 22
    :cond_0
    invoke-virtual {p0}, LC0/e;->j2()Ljava/util/Map;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance v0, LC0/d$b;

    .line 27
    .line 28
    invoke-direct {v0, v1, p1}, LC0/d$b;-><init>(LC0/d$b$a;Ljava/util/Map;)V

    .line 29
    .line 30
    .line 31
    return-object v0
.end method

.method public final b2(LC0/c;Z)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC0/c;",
            "Z)",
            "Ljava/util/List<",
            "LC0/c;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LC0/e;->l2()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    goto :goto_3

    .line 18
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-nez v3, :cond_1

    .line 27
    .line 28
    :goto_0
    move-object v0, v1

    .line 29
    goto :goto_3

    .line 30
    :cond_1
    move-object v3, v1

    .line 31
    check-cast v3, LC0/c;

    .line 32
    .line 33
    invoke-virtual {v3}, LC0/c;->e()Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    move v3, v2

    .line 45
    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    move-object v5, v4

    .line 50
    check-cast v5, LC0/c;

    .line 51
    .line 52
    invoke-virtual {v5}, LC0/c;->e()Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    if-eqz v5, :cond_4

    .line 57
    .line 58
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    goto :goto_2

    .line 63
    :cond_4
    move v5, v2

    .line 64
    :goto_2
    if-ge v3, v5, :cond_5

    .line 65
    .line 66
    move-object v1, v4

    .line 67
    move v3, v5

    .line 68
    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-nez v4, :cond_3

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :goto_3
    check-cast v0, LC0/c;

    .line 76
    .line 77
    if-eqz v0, :cond_6

    .line 78
    .line 79
    invoke-virtual {v0}, LC0/c;->e()Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    if-eqz v0, :cond_6

    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    :cond_6
    add-int/lit8 v2, v2, 0x1

    .line 90
    .line 91
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {p1, v0}, LC0/c;->i(Ljava/lang/Integer;)V

    .line 96
    .line 97
    .line 98
    if-nez p2, :cond_7

    .line 99
    .line 100
    invoke-virtual {p0}, LC0/e;->o2()Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    if-nez p2, :cond_8

    .line 105
    .line 106
    :cond_7
    invoke-virtual {p1}, LC0/c;->e()Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    invoke-virtual {p0, p2}, LC0/e;->x2(Ljava/lang/Integer;)V

    .line 111
    .line 112
    .line 113
    :cond_8
    invoke-virtual {p0}, LC0/e;->l2()Ljava/util/List;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    invoke-static {p2, p1}, Ln6/q;->I0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    return-object p1
.end method

.method public final d2(Ljava/lang/String;)Z
    .locals 8

    .line 1
    invoke-virtual {p0, p1}, LC0/e;->n2(Ljava/lang/String;)LC0/c$a;

    .line 2
    .line 3
    .line 4
    move-result-object v3

    .line 5
    invoke-virtual {p0, v3}, LC0/e;->g2(LC0/c$a;)LC0/c;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, LC0/c;->e()Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_2

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0, p1}, LC0/e;->f2(Ljava/lang/String;)LC0/c;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, LC0/c;->e()Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v0, 0x0

    .line 29
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 30
    if-nez v0, :cond_4

    .line 31
    .line 32
    if-nez v3, :cond_3

    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    return p1

    .line 36
    :cond_3
    new-instance v7, LC0/c;

    .line 37
    .line 38
    invoke-virtual {v3}, LC0/c$a;->h()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    const/16 v5, 0x8

    .line 43
    .line 44
    const/4 v6, 0x0

    .line 45
    const/4 v1, 0x0

    .line 46
    const/4 v4, 0x0

    .line 47
    move-object v0, v7

    .line 48
    invoke-direct/range {v0 .. v6}, LC0/c;-><init>(Ljava/lang/Integer;Ljava/lang/String;LC0/c$a;ZILkotlin/jvm/internal/h;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v7, p1}, LC0/e;->u2(LC0/c;Z)V

    .line 52
    .line 53
    .line 54
    return p1

    .line 55
    :cond_4
    invoke-virtual {p0, v0}, LC0/e;->x2(Ljava/lang/Integer;)V

    .line 56
    .line 57
    .line 58
    return p1
.end method

.method public e2()LX/a;
    .locals 7

    .line 1
    new-instance v6, LX/a;

    .line 2
    .line 3
    invoke-virtual {p0}, LC0/e;->s()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, LC0/e;->l2()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p0}, LC0/e;->o2()Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {p0}, LC0/e;->h2()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {p0}, LC0/e;->q2()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    move-object v0, v6

    .line 32
    invoke-direct/range {v0 .. v5}, LX/a;-><init>(Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;)V

    .line 33
    .line 34
    .line 35
    return-object v6
.end method

.method public final f2(Ljava/lang/String;)LC0/c;
    .locals 3

    .line 1
    invoke-virtual {p0}, LC0/e;->l2()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    move-object v2, v1

    .line 20
    check-cast v2, LC0/c;

    .line 21
    .line 22
    invoke-virtual {v2}, LC0/c;->f()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-static {v2, p1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v1, 0x0

    .line 34
    :goto_0
    check-cast v1, LC0/c;

    .line 35
    .line 36
    return-object v1
.end method

.method public final g2(LC0/c$a;)LC0/c;
    .locals 3

    .line 1
    invoke-virtual {p0}, LC0/e;->l2()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    move-object v2, v1

    .line 20
    check-cast v2, LC0/c;

    .line 21
    .line 22
    invoke-virtual {v2}, LC0/c;->h()LC0/c$a;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-static {v2, p1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v1, 0x0

    .line 34
    :goto_0
    check-cast v1, LC0/c;

    .line 35
    .line 36
    return-object v1
.end method

.method public h2()Z
    .locals 1

    .line 1
    iget-object v0, p0, LC0/e;->d:Lt1/J;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/J;->a()Ljava/lang/Boolean;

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
    invoke-virtual {p0}, LC0/e;->i2()LC0/e$d;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LC0/e$d;->a()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :goto_0
    return v0
.end method

.method public final i2()LC0/e$d;
    .locals 1

    .line 1
    iget-object v0, p0, LC0/e;->m:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LC0/e$d;

    .line 8
    .line 9
    return-object v0
.end method

.method public final j2()Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LC0/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC0/e;->k:Lp2/K;

    .line 2
    .line 3
    new-instance v1, LC0/e$i;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LC0/e$i;-><init>(LC0/e;)V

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

.method public k2()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lo1/n;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC0/e;->d:Lt1/J;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/J;->b()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    return-object v0
.end method

.method public l2()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LC0/c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC0/e;->d:Lt1/J;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/J;->g()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LC0/e;->i2()LC0/e$d;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LC0/e$d;->c()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public m2(I)LC0/c;
    .locals 3

    .line 1
    invoke-virtual {p0}, LC0/e;->l2()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    move-object v2, v1

    .line 20
    check-cast v2, LC0/c;

    .line 21
    .line 22
    invoke-virtual {v2}, LC0/c;->e()Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-ne v2, p1, :cond_0

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    const/4 v1, 0x0

    .line 37
    :goto_1
    check-cast v1, LC0/c;

    .line 38
    .line 39
    return-object v1
.end method

.method public final n2(Ljava/lang/String;)LC0/c$a;
    .locals 14

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "?"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string/jumbo v0, "type"

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x0

    .line 30
    if-eqz v0, :cond_7

    .line 31
    .line 32
    invoke-virtual {p0, v0}, LC0/e;->y2(Ljava/lang/String;)Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    if-nez v5, :cond_0

    .line 37
    .line 38
    goto/16 :goto_5

    .line 39
    .line 40
    :cond_0
    const-string v0, "host"

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    if-nez v3, :cond_1

    .line 47
    .line 48
    return-object v1

    .line 49
    :cond_1
    const-string v0, "port"

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-eqz v0, :cond_7

    .line 56
    .line 57
    invoke-static {v0}, LV7/o;->m(Ljava/lang/String;)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    if-eqz v0, :cond_7

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    const-string/jumbo v0, "username"

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const-string v1, ""

    .line 75
    .line 76
    if-nez v0, :cond_2

    .line 77
    .line 78
    move-object v6, v1

    .line 79
    goto :goto_0

    .line 80
    :cond_2
    move-object v6, v0

    .line 81
    :goto_0
    const-string v0, "password"

    .line 82
    .line 83
    invoke-virtual {p1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    if-nez v0, :cond_3

    .line 88
    .line 89
    move-object v7, v1

    .line 90
    goto :goto_1

    .line 91
    :cond_3
    move-object v7, v0

    .line 92
    :goto_1
    const-string/jumbo v0, "udp"

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    const/4 v1, 0x0

    .line 100
    if-eqz v0, :cond_4

    .line 101
    .line 102
    invoke-static {v0}, LV7/o;->b1(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    if-eqz v0, :cond_4

    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    move v10, v0

    .line 113
    goto :goto_2

    .line 114
    :cond_4
    move v10, v1

    .line 115
    :goto_2
    const-string/jumbo v0, "trust"

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    if-eqz v0, :cond_5

    .line 123
    .line 124
    invoke-static {v0}, LV7/o;->b1(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    if-eqz v0, :cond_5

    .line 129
    .line 130
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    move v9, v0

    .line 135
    goto :goto_3

    .line 136
    :cond_5
    move v9, v1

    .line 137
    :goto_3
    const-string v0, "fakeDnsEnabled"

    .line 138
    .line 139
    invoke-virtual {p1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    if-eqz p1, :cond_6

    .line 144
    .line 145
    invoke-static {p1}, LV7/o;->b1(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    if-eqz p1, :cond_6

    .line 150
    .line 151
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    move v11, p1

    .line 156
    goto :goto_4

    .line 157
    :cond_6
    move v11, v1

    .line 158
    :goto_4
    new-instance p1, LC0/c$a;

    .line 159
    .line 160
    const/16 v12, 0x20

    .line 161
    .line 162
    const/4 v13, 0x0

    .line 163
    const/4 v8, 0x0

    .line 164
    move-object v2, p1

    .line 165
    invoke-direct/range {v2 .. v13}, LC0/c$a;-><init>(Ljava/lang/String;ILcom/adguard/corelibs/network/OutboundProxyMode;Ljava/lang/String;Ljava/lang/String;ZZZZILkotlin/jvm/internal/h;)V

    .line 166
    .line 167
    .line 168
    return-object p1

    .line 169
    :cond_7
    :goto_5
    return-object v1
.end method

.method public o2()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, LC0/e;->d:Lt1/J;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/J;->h()Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final q2()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lo1/n;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC0/e;->k:Lp2/K;

    .line 2
    .line 3
    new-instance v1, LC0/e$j;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LC0/e$j;-><init>(LC0/e;)V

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
    check-cast v0, Ly4/b;

    .line 17
    .line 18
    invoke-virtual {v0}, Ly4/b;->a()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/util/List;

    .line 23
    .line 24
    return-object v0
.end method

.method public final r2(Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LC0/e;->n2(Ljava/lang/String;)LC0/c$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LC0/e;->g2(LC0/c$a;)LC0/c;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, LC0/c;->e()Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    invoke-virtual {p0, p1}, LC0/e;->f2(Ljava/lang/String;)LC0/c;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1}, LC0/c;->e()Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 p1, 0x0

    .line 34
    :goto_0
    if-eqz p1, :cond_2

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    :goto_1
    invoke-virtual {p0, p1}, LC0/e;->s2(I)I

    .line 41
    .line 42
    .line 43
    const/4 p1, 0x1

    .line 44
    return p1

    .line 45
    :cond_2
    const/4 p1, 0x0

    .line 46
    return p1
.end method

.method public s()Z
    .locals 1

    .line 1
    iget-object v0, p0, LC0/e;->d:Lt1/J;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/J;->s()Ljava/lang/Boolean;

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
    invoke-virtual {p0}, LC0/e;->i2()LC0/e$d;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LC0/e$d;->b()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :goto_0
    return v0
.end method

.method public s1(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LC0/e;->d:Lt1/J;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lt1/J;->e(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public s2(I)I
    .locals 5

    .line 1
    invoke-virtual {p0, p1}, LC0/e;->m2(I)LC0/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eqz v0, :cond_5

    .line 7
    .line 8
    invoke-virtual {p0}, LC0/e;->o2()Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-ne v2, p1, :cond_1

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-virtual {p0, v2}, LC0/e;->x2(Ljava/lang/Integer;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_0
    invoke-virtual {p0}, LC0/e;->l2()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    const/4 v3, 0x0

    .line 34
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_4

    .line 39
    .line 40
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    check-cast v4, LC0/c;

    .line 45
    .line 46
    invoke-virtual {v4}, LC0/c;->e()Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    if-nez v4, :cond_2

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-ne v4, p1, :cond_3

    .line 58
    .line 59
    move v1, v3

    .line 60
    goto :goto_3

    .line 61
    :cond_3
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_4
    :goto_3
    invoke-virtual {p0}, LC0/e;->l2()Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-static {p1, v0}, Ln6/q;->E0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p0, p1}, LC0/e;->w2(Ljava/util/List;)V

    .line 73
    .line 74
    .line 75
    :cond_5
    return v1
.end method

.method public final t2(LC0/c;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC0/c;",
            ")",
            "Ljava/util/List<",
            "LC0/c;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LC0/e;->l2()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ln6/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_1

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, LC0/c;

    .line 25
    .line 26
    invoke-virtual {v3}, LC0/c;->e()Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {p1}, LC0/c;->e()Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_0

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 v2, -0x1

    .line 45
    :goto_1
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    const/4 v3, 0x0

    .line 54
    if-ltz v2, :cond_2

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    move-object v1, v3

    .line 58
    :goto_2
    if-eqz v1, :cond_3

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    invoke-interface {v0, v1, p1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    return-object v0

    .line 68
    :cond_3
    return-object v3
.end method

.method public u2(LC0/c;Z)V
    .locals 1

    .line 1
    const-string v0, "outboundProxy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LC0/e;->t2(LC0/c;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, LC0/e;->b2(LC0/c;Z)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    invoke-virtual {p0, v0}, LC0/e;->w2(Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public v2(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lo1/n;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LC0/e;->d:Lt1/J;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lt1/J;->d(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public w2(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LC0/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LC0/e;->d:Lt1/J;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lt1/J;->c(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public x2(Ljava/lang/Integer;)V
    .locals 1

    .line 1
    iget-object v0, p0, LC0/e;->d:Lt1/J;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt1/J;->f(Ljava/lang/Integer;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final y2(Ljava/lang/String;)Lcom/adguard/corelibs/network/OutboundProxyMode;
    .locals 1

    .line 1
    iget-object v0, p0, LC0/e;->g:LB4/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LB4/f;->a()LB4/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LB4/e;->b()LB4/c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, LB4/c;->a()Ljava/util/Locale;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const-string/jumbo v0, "toLowerCase(...)"

    .line 20
    .line 21
    .line 22
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    sparse-switch v0, :sswitch_data_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :sswitch_0
    const-string v0, "https"

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    sget-object p1, Lcom/adguard/corelibs/network/OutboundProxyMode;->HTTPS_CONNECT:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :sswitch_1
    const-string v0, "http"

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-nez p1, :cond_1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    sget-object p1, Lcom/adguard/corelibs/network/OutboundProxyMode;->HTTP_CONNECT:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :sswitch_2
    const-string/jumbo v0, "socks5"

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-nez p1, :cond_2

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    sget-object p1, Lcom/adguard/corelibs/network/OutboundProxyMode;->SOCKS5:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :sswitch_3
    const-string/jumbo v0, "socks4"

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-nez p1, :cond_3

    .line 78
    .line 79
    :goto_0
    const/4 p1, 0x0

    .line 80
    goto :goto_1

    .line 81
    :cond_3
    sget-object p1, Lcom/adguard/corelibs/network/OutboundProxyMode;->SOCKS4:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 82
    .line 83
    :goto_1
    return-object p1

    .line 84
    nop

    .line 85
    :sswitch_data_0
    .sparse-switch
        -0x3577df1b -> :sswitch_3
        -0x3577df1a -> :sswitch_2
        0x310888 -> :sswitch_1
        0x5f008eb -> :sswitch_0
    .end sparse-switch
.end method

.method public final z2(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Lo1/n;",
            ">;",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LC0/e;->k2()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ln6/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, LC0/e;->v2(Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
