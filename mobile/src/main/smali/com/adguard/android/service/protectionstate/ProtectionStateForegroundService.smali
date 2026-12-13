.class public final Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;
.super Landroid/app/Service;
.source "ProtectionStateForegroundService.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;,
        Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;,
        Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00be\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 N2\u00020\u0001:\u0002ijB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J5\u0010\r\u001a\u00020\u000c2\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u000c2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J#\u0010\u0018\u001a\u00020\u000c2\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\u0017\u001a\u00060\u0015j\u0002`\u0016H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u000c2\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ-\u0010\u001c\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ;\u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u000c0\u001e2\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u001f\u0010%\u001a\u00020\u000c2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002\u00a2\u0006\u0004\u0008%\u0010&J+\u0010(\u001a\u00020\u000c*\u00020\u001f2\u0006\u0010\'\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008(\u0010)J+\u0010*\u001a\u00020\u000c*\u00020\u001f2\u0006\u0010\'\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008*\u0010)J5\u0010+\u001a\u00020\u000c*\u00020\u001f2\u0006\u0010\'\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0002\u00a2\u0006\u0004\u0008+\u0010,J#\u0010-\u001a\u00020\u000c*\u00020\u001f2\u0006\u0010\'\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008-\u0010.J\u001b\u0010/\u001a\u00020\u000c*\u00020\u001f2\u0006\u0010\'\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008/\u00100J\u001b\u00101\u001a\u00020\u000c*\u00020\u001f2\u0006\u0010\'\u001a\u00020 H\u0002\u00a2\u0006\u0004\u00081\u00100J\u000f\u00102\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u00082\u0010\u0003J)\u00108\u001a\u0002052\u0008\u00104\u001a\u0004\u0018\u0001032\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u000205H\u0016\u00a2\u0006\u0004\u00088\u00109J\u001b\u0010;\u001a\u0004\u0018\u00010:2\u0008\u00104\u001a\u0004\u0018\u000103H\u0016\u00a2\u0006\u0004\u0008;\u0010<J\u000f\u0010=\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008=\u0010\u0003R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\u001b\u0010G\u001a\u00020B8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008C\u0010D\u001a\u0004\u0008E\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008I\u0010D\u001a\u0004\u0008J\u0010KR\u001b\u0010P\u001a\u00020M8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008*\u0010D\u001a\u0004\u0008N\u0010OR\u001b\u0010T\u001a\u00020Q8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010D\u001a\u0004\u0008R\u0010SR\u001b\u0010X\u001a\u00020U8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008R\u0010D\u001a\u0004\u0008V\u0010WR\u001b\u0010]\u001a\u00020Y8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008Z\u0010D\u001a\u0004\u0008[\u0010\\R\u001b\u0010a\u001a\u00020^8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008[\u0010D\u001a\u0004\u0008_\u0010`R\u001b\u0010d\u001a\u00020b8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008_\u0010D\u001a\u0004\u0008Z\u0010cR\u001b\u0010h\u001a\u00020e8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008E\u0010D\u001a\u0004\u0008f\u0010g\u00a8\u0006k"
    }
    d2 = {
        "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;",
        "Landroid/app/Service;",
        "<init>",
        "()V",
        "",
        "action",
        "Lcom/adguard/android/service/protectionstate/c;",
        "state",
        "Lg1/a$a;",
        "dataChanged",
        "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;",
        "proxyState",
        "Le7/E;",
        "z",
        "(Ljava/lang/String;Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V",
        "G",
        "y",
        "Lz/d;",
        "eventName",
        "C",
        "(Lz/d;)V",
        "Landroidx/core/app/NotificationCompat$Builder;",
        "Lcom/adguard/android/management/notification/NotificationBuilder;",
        "builder",
        "A",
        "(Lcom/adguard/android/service/protectionstate/c;Landroidx/core/app/NotificationCompat$Builder;)V",
        "B",
        "(Lcom/adguard/android/service/protectionstate/c;)V",
        "l",
        "(Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)Landroidx/core/app/NotificationCompat$Builder;",
        "Lkotlin/Function2;",
        "LJ4/a;",
        "Landroid/content/Context;",
        "v",
        "(Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)Lkotlin/jvm/functions/Function2;",
        "Li5/a;",
        "color",
        "D",
        "(Lcom/adguard/android/service/protectionstate/c;Li5/a;)V",
        "context",
        "H",
        "(LJ4/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V",
        "k",
        "w",
        "(LJ4/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;Lg1/a$a;)V",
        "x",
        "(LJ4/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;)V",
        "E",
        "(LJ4/a;Landroid/content/Context;)V",
        "F",
        "onCreate",
        "Landroid/content/Intent;",
        "intent",
        "",
        "flags",
        "startId",
        "onStartCommand",
        "(Landroid/content/Intent;II)I",
        "Landroid/os/IBinder;",
        "onBind",
        "(Landroid/content/Intent;)Landroid/os/IBinder;",
        "onDestroy",
        "",
        "e",
        "Z",
        "started",
        "LG0/c;",
        "i",
        "Le7/g;",
        "q",
        "()LG0/c;",
        "notificationManager",
        "LT0/g;",
        "j",
        "s",
        "()LT0/g;",
        "protectionManager",
        "LI0/d;",
        "r",
        "()LI0/d;",
        "outboundProxyManager",
        "Lx/a;",
        "m",
        "()Lx/a;",
        "distributionManager",
        "Lcom/adguard/android/service/protectionstate/b;",
        "t",
        "()Lcom/adguard/android/service/protectionstate/b;",
        "supporter",
        "LF5/f;",
        "n",
        "o",
        "()LF5/f;",
        "localization",
        "Ly2/j;",
        "p",
        "()Ly2/j;",
        "notificationIntentFactory",
        "LJ3/t;",
        "()LJ3/t;",
        "eventsManager",
        "Lm3/N;",
        "u",
        "()Lm3/N;",
        "threading",
        "a",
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


# static fields
.field public static final r:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;

.field public static final s:Le7/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Le7/g<",
            "LX3/c;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public e:Z

.field public final i:Le7/g;

.field public final j:Le7/g;

.field public final k:Le7/g;

.field public final l:Le7/g;

.field public final m:Le7/g;

.field public final n:Le7/g;

.field public final o:Le7/g;

.field public final p:Le7/g;

.field public final q:Le7/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->r:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;

    .line 8
    .line 9
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$o;

    .line 12
    .line 13
    invoke-direct {v0, v1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$o;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->s:Le7/g;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$p;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$p;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->i:Le7/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$q;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$q;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->j:Le7/g;

    .line 28
    .line 29
    new-instance v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$r;

    .line 30
    .line 31
    invoke-direct {v0, v1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$r;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->k:Le7/g;

    .line 39
    .line 40
    new-instance v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$s;

    .line 41
    .line 42
    invoke-direct {v0, v1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$s;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->l:Le7/g;

    .line 50
    .line 51
    new-instance v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$t;

    .line 52
    .line 53
    invoke-direct {v0, v1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$t;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->m:Le7/g;

    .line 61
    .line 62
    new-instance v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$u;

    .line 63
    .line 64
    invoke-direct {v0, v1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$u;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iput-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->n:Le7/g;

    .line 72
    .line 73
    new-instance v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$v;

    .line 74
    .line 75
    invoke-direct {v0, v1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$v;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iput-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->o:Le7/g;

    .line 83
    .line 84
    new-instance v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$w;

    .line 85
    .line 86
    invoke-direct {v0, v1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$w;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iput-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->p:Le7/g;

    .line 94
    .line 95
    new-instance v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$x;

    .line 96
    .line 97
    invoke-direct {v0, v1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$x;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    iput-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->q:Le7/g;

    .line 105
    .line 106
    return-void
.end method

.method public static final synthetic a(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;LJ4/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->k(LJ4/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic b(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;)Lx/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->m()Lx/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c()Le7/g;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->s:Le7/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic d(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;)Ly2/j;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->p()Ly2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;)Lcom/adguard/android/service/protectionstate/b;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->t()Lcom/adguard/android/service/protectionstate/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic f(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;LJ4/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;Lg1/a$a;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->w(LJ4/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;Lg1/a$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic g(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;LJ4/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->x(LJ4/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic h(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;Ljava/lang/String;Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->z(Ljava/lang/String;Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;Lcom/adguard/android/service/protectionstate/c;Li5/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->D(Lcom/adguard/android/service/protectionstate/c;Li5/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic j(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;LJ4/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->H(LJ4/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A(Lcom/adguard/android/service/protectionstate/c;Landroidx/core/app/NotificationCompat$Builder;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->r:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->p(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)LC3/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "Request \'process the protection state service is starting\' received, the state: "

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, p1}, LC3/a;->info(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sget-object p1, Lk3/a;->a:Lk3/a;

    .line 28
    .line 29
    invoke-virtual {p1}, Lk3/a;->j()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    const/4 v0, 0x1

    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    const/high16 p1, 0x40000000    # 2.0f

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move p1, v0

    .line 40
    :goto_0
    sget-object v1, LG0/c$c;->b:LG0/c$c;

    .line 41
    .line 42
    invoke-virtual {v1}, LS4/e;->a()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-virtual {p2}, Landroidx/core/app/NotificationCompat$Builder;->build()Landroid/app/Notification;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    const-string v2, "build(...)"

    .line 51
    .line 52
    invoke-static {p2, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0, v1, p2, p1}, Lcom/adguard/mobile/multikit/common/ui/extension/m;->a(Landroid/app/Service;ILandroid/app/Notification;I)V

    .line 56
    .line 57
    .line 58
    iput-boolean v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->e:Z

    .line 59
    .line 60
    return-void
.end method

.method public final B(Lcom/adguard/android/service/protectionstate/c;)V
    .locals 9

    .line 1
    sget-object v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->r:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->p(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)LC3/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "Request \'process the protection state service is stopping\' received"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    iget-boolean v1, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->e:Z

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroid/app/Service;->stopForeground(Z)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->q()LG0/c;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    sget-object v3, LG0/a;->Protection:LG0/a;

    .line 27
    .line 28
    sget-object v4, LG0/c$c;->b:LG0/c$c;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    sget-object v5, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$b;->a:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$b;

    .line 32
    .line 33
    invoke-virtual {p0, p1, v1, v5}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->v(Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)Lkotlin/jvm/functions/Function2;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    const/16 v7, 0x8

    .line 38
    .line 39
    const/4 v8, 0x0

    .line 40
    const/4 v6, 0x0

    .line 41
    invoke-static/range {v2 .. v8}, LS4/f$a;->c(LS4/f;LS4/c;LS4/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget-boolean p1, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->e:Z

    .line 46
    .line 47
    if-eqz p1, :cond_2

    .line 48
    .line 49
    invoke-virtual {p0, v0}, Landroid/app/Service;->stopForeground(Z)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->q()LG0/c;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    sget-object v1, LG0/c$c;->b:LG0/c$c;

    .line 57
    .line 58
    invoke-virtual {p1, v1}, LS4/b;->k(LS4/e;)V

    .line 59
    .line 60
    .line 61
    :cond_2
    :goto_0
    iput-boolean v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->e:Z

    .line 62
    .line 63
    return-void
.end method

.method public final C(Lz/d;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->n()LJ3/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LJ3/b;

    .line 6
    .line 7
    invoke-virtual {p1}, Lz/d;->getTitle()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    sget-object v2, Lz/e;->ProtectionStateNotification:Lz/e;

    .line 12
    .line 13
    invoke-virtual {v2}, Lz/e;->getTitle()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-direct {v1, p1, v2}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v0, v1}, LJ3/t;->c(LJ3/b;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final D(Lcom/adguard/android/service/protectionstate/c;Li5/a;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$i;->e:Lcom/adguard/android/service/protectionstate/c$i;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, "getApplicationContext(...)"

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$c;->e:Lcom/adguard/android/service/protectionstate/c$c;

    .line 13
    .line 14
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    instance-of v0, p1, Lcom/adguard/android/service/protectionstate/c$e;

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    :goto_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    sget v0, Le/b;->l:I

    .line 33
    .line 34
    invoke-static {p1, v0}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p2, p1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$d;->e:Lcom/adguard/android/service/protectionstate/c$d;

    .line 47
    .line 48
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_3

    .line 53
    .line 54
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    sget v0, Le/b;->h:I

    .line 62
    .line 63
    invoke-static {p1, v0}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p2, p1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    sget-object p1, Lk3/a;->a:Lk3/a;

    .line 76
    .line 77
    invoke-virtual {p1}, Lk3/a;->h()Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-eqz p1, :cond_4

    .line 82
    .line 83
    invoke-virtual {p2}, LC5/b;->d()V

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_4
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    sget v0, Le/b;->k:I

    .line 95
    .line 96
    invoke-static {p1, v0}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p2, p1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :goto_1
    return-void
.end method

.method public final E(LJ4/a;Landroid/content/Context;)V
    .locals 2

    .line 1
    sget-object v0, LK4/c;->Service:LK4/c;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$m;

    .line 4
    .line 5
    invoke-direct {v1, p2, p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$m;-><init>(Landroid/content/Context;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, LJ4/a;->e(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final F(LJ4/a;Landroid/content/Context;)V
    .locals 2

    .line 1
    sget-object v0, LK4/c;->Service:LK4/c;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$n;

    .line 4
    .line 5
    invoke-direct {v1, p2, p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$n;-><init>(Landroid/content/Context;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, LJ4/a;->e(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final G()V
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->r:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->p(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)LC3/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "A user is starting the Protection from the notification"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sget-object v0, Le7/E;->a:Le7/E;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->s()LT0/g;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x0

    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-static {v0, v1, v2, v1}, LT0/h$a;->a(LT0/h;LC5/c;ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final H(LJ4/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V
    .locals 1

    .line 1
    instance-of p4, p4, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$d;

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    sget p4, Le/l;->Wa:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget p4, Le/l;->Va:I

    .line 9
    .line 10
    :goto_0
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$h;->e:Lcom/adguard/android/service/protectionstate/c$h;

    .line 15
    .line 16
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    sget p3, Le/l;->Xa:I

    .line 23
    .line 24
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    goto/16 :goto_3

    .line 29
    .line 30
    :cond_1
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$g;->e:Lcom/adguard/android/service/protectionstate/c$g;

    .line 31
    .line 32
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    invoke-virtual {p2, p4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    goto :goto_3

    .line 43
    :cond_2
    sget-object p4, Lcom/adguard/android/service/protectionstate/c$f;->e:Lcom/adguard/android/service/protectionstate/c$f;

    .line 44
    .line 45
    invoke-static {p3, p4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p4

    .line 49
    if-eqz p4, :cond_3

    .line 50
    .line 51
    sget p3, Le/l;->Ua:I

    .line 52
    .line 53
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    goto :goto_3

    .line 58
    :cond_3
    sget-object p4, Lcom/adguard/android/service/protectionstate/c$i;->e:Lcom/adguard/android/service/protectionstate/c$i;

    .line 59
    .line 60
    invoke-static {p3, p4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result p4

    .line 64
    if-eqz p4, :cond_4

    .line 65
    .line 66
    sget p3, Le/l;->Ya:I

    .line 67
    .line 68
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    goto :goto_3

    .line 73
    :cond_4
    instance-of p4, p3, Lcom/adguard/android/service/protectionstate/c$e;

    .line 74
    .line 75
    if-eqz p4, :cond_8

    .line 76
    .line 77
    check-cast p3, Lcom/adguard/android/service/protectionstate/c$e;

    .line 78
    .line 79
    invoke-virtual {p3}, Lcom/adguard/android/service/protectionstate/c$e;->a()Lcom/adguard/android/management/protection/PauseDuration;

    .line 80
    .line 81
    .line 82
    move-result-object p3

    .line 83
    sget-object p4, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$c;->a:[I

    .line 84
    .line 85
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 86
    .line 87
    .line 88
    move-result p3

    .line 89
    aget p3, p4, p3

    .line 90
    .line 91
    const/4 p4, 0x1

    .line 92
    if-eq p3, p4, :cond_7

    .line 93
    .line 94
    const/4 p4, 0x2

    .line 95
    if-eq p3, p4, :cond_6

    .line 96
    .line 97
    const/4 p4, 0x3

    .line 98
    if-ne p3, p4, :cond_5

    .line 99
    .line 100
    sget p3, Le/l;->Ta:I

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_5
    new-instance p1, Le7/l;

    .line 104
    .line 105
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 106
    .line 107
    .line 108
    throw p1

    .line 109
    :cond_6
    sget p3, Le/l;->Ra:I

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_7
    sget p3, Le/l;->Sa:I

    .line 113
    .line 114
    :goto_1
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    goto :goto_3

    .line 119
    :cond_8
    sget-object p4, Lcom/adguard/android/service/protectionstate/c$c;->e:Lcom/adguard/android/service/protectionstate/c$c;

    .line 120
    .line 121
    invoke-static {p3, p4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result p4

    .line 125
    if-eqz p4, :cond_9

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_9
    sget-object p4, Lcom/adguard/android/service/protectionstate/c$d;->e:Lcom/adguard/android/service/protectionstate/c$d;

    .line 129
    .line 130
    invoke-static {p3, p4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result p3

    .line 134
    if-eqz p3, :cond_a

    .line 135
    .line 136
    :goto_2
    sget p3, Le/l;->Qa:I

    .line 137
    .line 138
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    :goto_3
    invoke-static {p2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p1, p2}, Li5/c;->h(Ljava/lang/CharSequence;)V

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :cond_a
    new-instance p1, Le7/l;

    .line 150
    .line 151
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 152
    .line 153
    .line 154
    throw p1
.end method

.method public final k(LJ4/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$g;->e:Lcom/adguard/android/service/protectionstate/c$g;

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    sget-object p3, LK4/c;->Service:LK4/c;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$d;

    .line 12
    .line 13
    invoke-direct {v0, p2, p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$d;-><init>(Landroid/content/Context;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p3, v0}, LJ4/a;->e(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 17
    .line 18
    .line 19
    instance-of p3, p4, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$d;

    .line 20
    .line 21
    if-eqz p3, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->E(LJ4/a;Landroid/content/Context;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    instance-of p3, p4, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$c;

    .line 28
    .line 29
    if-eqz p3, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->F(LJ4/a;Landroid/content/Context;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    instance-of p3, p4, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$a;

    .line 36
    .line 37
    if-nez p3, :cond_2

    .line 38
    .line 39
    instance-of p3, p4, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$b;

    .line 40
    .line 41
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->p()Ly2/j;

    .line 42
    .line 43
    .line 44
    move-result-object p3

    .line 45
    sget-object p4, Ly2/k;->Assistant:Ly2/k;

    .line 46
    .line 47
    invoke-interface {p3, p2, p4}, Ly2/j;->b(Landroid/content/Context;Ly2/k;)Landroid/content/Intent;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    if-eqz p3, :cond_8

    .line 52
    .line 53
    sget-object p4, LK4/c;->Activity:LK4/c;

    .line 54
    .line 55
    new-instance v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$e;

    .line 56
    .line 57
    invoke-direct {v0, p2, p3}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$e;-><init>(Landroid/content/Context;Landroid/content/Intent;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, p4, v0}, LJ4/a;->e(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    sget-object p4, Lcom/adguard/android/service/protectionstate/c$h;->e:Lcom/adguard/android/service/protectionstate/c$h;

    .line 65
    .line 66
    invoke-static {p3, p4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result p4

    .line 70
    if-eqz p4, :cond_4

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    sget-object p4, Lcom/adguard/android/service/protectionstate/c$i;->e:Lcom/adguard/android/service/protectionstate/c$i;

    .line 74
    .line 75
    invoke-static {p3, p4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result p4

    .line 79
    if-eqz p4, :cond_5

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_5
    sget-object p4, Lcom/adguard/android/service/protectionstate/c$c;->e:Lcom/adguard/android/service/protectionstate/c$c;

    .line 83
    .line 84
    invoke-static {p3, p4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result p4

    .line 88
    if-eqz p4, :cond_6

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_6
    sget-object p4, Lcom/adguard/android/service/protectionstate/c$f;->e:Lcom/adguard/android/service/protectionstate/c$f;

    .line 92
    .line 93
    invoke-static {p3, p4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result p4

    .line 97
    if-eqz p4, :cond_7

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_7
    sget-object p4, Lcom/adguard/android/service/protectionstate/c$d;->e:Lcom/adguard/android/service/protectionstate/c$d;

    .line 101
    .line 102
    invoke-static {p3, p4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result p4

    .line 106
    if-nez p4, :cond_8

    .line 107
    .line 108
    instance-of p3, p3, Lcom/adguard/android/service/protectionstate/c$e;

    .line 109
    .line 110
    if-eqz p3, :cond_8

    .line 111
    .line 112
    sget-object p3, LK4/c;->Service:LK4/c;

    .line 113
    .line 114
    new-instance p4, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$f;

    .line 115
    .line 116
    invoke-direct {p4, p2, p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$f;-><init>(Landroid/content/Context;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1, p3, p4}, LJ4/a;->e(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 120
    .line 121
    .line 122
    new-instance p4, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$g;

    .line 123
    .line 124
    invoke-direct {p4, p2, p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$g;-><init>(Landroid/content/Context;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1, p3, p4}, LJ4/a;->e(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 128
    .line 129
    .line 130
    :cond_8
    :goto_1
    return-void
.end method

.method public final l(Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)Landroidx/core/app/NotificationCompat$Builder;
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->q()LG0/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LG0/a;->Protection:LG0/a;

    .line 6
    .line 7
    sget-object v2, LG0/c$c;->b:LG0/c$c;

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->v(Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)Lkotlin/jvm/functions/Function2;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    const/16 v5, 0x8

    .line 14
    .line 15
    const/4 v6, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    invoke-static/range {v0 .. v6}, LS4/f$a;->a(LS4/f;LS4/c;LS4/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Landroidx/core/app/NotificationCompat$Builder;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final m()Lx/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->l:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lx/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final n()LJ3/t;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->p:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LJ3/t;

    .line 8
    .line 9
    return-object v0
.end method

.method public final o()LF5/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LF5/f;

    .line 8
    .line 9
    return-object v0
.end method

.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onCreate()V
    .locals 2

    .line 1
    sget-object v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->r:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->p(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)LC3/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "Foreground service is creating..."

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->q()LG0/c;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget-object v1, LG0/c$c;->b:LG0/c$c;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, LS4/b;->k(LS4/e;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->u()Lm3/N;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p2}, Lm3/N;->getBackground()Lm3/P;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    new-instance v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l;

    .line 10
    .line 11
    invoke-direct {v0, p0, p1, p3}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l;-><init>(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;Landroid/content/Intent;I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p2, v0}, Lm3/P;->d(Lt7/a;)V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    return p1
.end method

.method public final p()Ly2/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->o:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ly2/j;

    .line 8
    .line 9
    return-object v0
.end method

.method public final q()LG0/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->i:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LG0/c;

    .line 8
    .line 9
    return-object v0
.end method

.method public final r()LI0/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->k:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI0/d;

    .line 8
    .line 9
    return-object v0
.end method

.method public final s()LT0/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->j:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LT0/g;

    .line 8
    .line 9
    return-object v0
.end method

.method public final t()Lcom/adguard/android/service/protectionstate/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->m:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/adguard/android/service/protectionstate/b;

    .line 8
    .line 9
    return-object v0
.end method

.method public final u()Lm3/N;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->q:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/N;

    .line 8
    .line 9
    return-object v0
.end method

.method public final v(Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/service/protectionstate/c;",
            "Lg1/a$a;",
            "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;",
            ")",
            "Lkotlin/jvm/functions/Function2<",
            "LJ4/a;",
            "Landroid/content/Context;",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p3, p2}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$h;-><init>(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;Lg1/a$a;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final w(LJ4/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;Lg1/a$a;)V
    .locals 17

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    invoke-virtual/range {p1 .. p1}, LJ4/a;->j()Li5/c;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    sget-object v4, Lcom/adguard/android/service/protectionstate/c$h;->e:Lcom/adguard/android/service/protectionstate/c$h;

    .line 12
    .line 13
    invoke-static {v1, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    sget-object v4, Lcom/adguard/android/service/protectionstate/c$f;->e:Lcom/adguard/android/service/protectionstate/c$f;

    .line 21
    .line 22
    invoke-static {v1, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_1

    .line 27
    .line 28
    :goto_0
    sget v1, Le/l;->fb:I

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    goto/16 :goto_5

    .line 35
    .line 36
    :cond_1
    sget-object v4, Lcom/adguard/android/service/protectionstate/c$g;->e:Lcom/adguard/android/service/protectionstate/c$g;

    .line 37
    .line 38
    invoke-static {v1, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-eqz v4, :cond_7

    .line 43
    .line 44
    new-instance v1, Landroid/text/SpannableStringBuilder;

    .line 45
    .line 46
    invoke-direct {v1}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v4, "append(...)"

    .line 50
    .line 51
    const/16 v5, 0xa

    .line 52
    .line 53
    const/4 v6, 0x0

    .line 54
    if-eqz p5, :cond_4

    .line 55
    .line 56
    invoke-virtual/range {p5 .. p5}, Lg1/a$a;->d()J

    .line 57
    .line 58
    .line 59
    move-result-wide v7

    .line 60
    const-wide/16 v9, 0x0

    .line 61
    .line 62
    cmp-long v7, v7, v9

    .line 63
    .line 64
    if-eqz v7, :cond_3

    .line 65
    .line 66
    invoke-virtual/range {p5 .. p5}, Lg1/a$a;->a()J

    .line 67
    .line 68
    .line 69
    move-result-wide v7

    .line 70
    cmp-long v7, v7, v9

    .line 71
    .line 72
    if-nez v7, :cond_2

    .line 73
    .line 74
    invoke-virtual/range {p5 .. p5}, Lg1/a$a;->c()J

    .line 75
    .line 76
    .line 77
    move-result-wide v7

    .line 78
    cmp-long v7, v7, v9

    .line 79
    .line 80
    if-nez v7, :cond_2

    .line 81
    .line 82
    invoke-virtual/range {p5 .. p5}, Lg1/a$a;->b()J

    .line 83
    .line 84
    .line 85
    move-result-wide v7

    .line 86
    cmp-long v7, v7, v9

    .line 87
    .line 88
    if-eqz v7, :cond_3

    .line 89
    .line 90
    :cond_2
    move-object/from16 v7, p5

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_3
    move-object v7, v6

    .line 94
    :goto_1
    if-eqz v7, :cond_4

    .line 95
    .line 96
    sget-object v8, LZ2/a;->a:LZ2/a;

    .line 97
    .line 98
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->o()LF5/f;

    .line 99
    .line 100
    .line 101
    move-result-object v9

    .line 102
    const/4 v10, 0x2

    .line 103
    invoke-static {v8, v9, v6, v10, v6}, LZ2/a;->b(LZ2/a;LF5/f;LZ2/a$a;ILjava/lang/Object;)Ly5/b;

    .line 104
    .line 105
    .line 106
    move-result-object v11

    .line 107
    invoke-virtual {v7}, Lg1/a$a;->a()J

    .line 108
    .line 109
    .line 110
    move-result-wide v8

    .line 111
    invoke-virtual {v7}, Lg1/a$a;->c()J

    .line 112
    .line 113
    .line 114
    move-result-wide v12

    .line 115
    add-long/2addr v8, v12

    .line 116
    invoke-virtual {v7}, Lg1/a$a;->b()J

    .line 117
    .line 118
    .line 119
    move-result-wide v12

    .line 120
    add-long/2addr v12, v8

    .line 121
    const/4 v15, 0x2

    .line 122
    const/16 v16, 0x0

    .line 123
    .line 124
    const/4 v14, 0x0

    .line 125
    invoke-static/range {v11 .. v16}, Ly5/b;->b(Ly5/b;JIILjava/lang/Object;)Lx5/w;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    invoke-static {v7, v0}, Lg/q;->f(Lx5/w;Landroid/content/Context;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    new-instance v8, Lz5/a;

    .line 134
    .line 135
    invoke-direct {v8}, Lz5/a;-><init>()V

    .line 136
    .line 137
    .line 138
    invoke-virtual/range {p5 .. p5}, Lg1/a$a;->d()J

    .line 139
    .line 140
    .line 141
    move-result-wide v9

    .line 142
    const/4 v12, 0x2

    .line 143
    const/4 v13, 0x0

    .line 144
    const/4 v11, 0x0

    .line 145
    invoke-static/range {v8 .. v13}, Ly5/b;->b(Ly5/b;JIILjava/lang/Object;)Lx5/w;

    .line 146
    .line 147
    .line 148
    move-result-object v8

    .line 149
    invoke-static {v8, v0}, Lg/q;->a(Lx5/w;Landroid/content/Context;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v8

    .line 153
    invoke-static {v7, v8}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 154
    .line 155
    .line 156
    move-result-object v7

    .line 157
    if-eqz v7, :cond_4

    .line 158
    .line 159
    invoke-virtual {v7}, Le7/n;->a()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v8

    .line 163
    check-cast v8, Ljava/lang/String;

    .line 164
    .line 165
    invoke-virtual {v7}, Le7/n;->b()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v7

    .line 169
    check-cast v7, Ljava/lang/String;

    .line 170
    .line 171
    sget v9, Le/l;->hb:I

    .line 172
    .line 173
    filled-new-array {v8}, [Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v8

    .line 177
    invoke-virtual {v0, v9, v8}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v8

    .line 181
    invoke-virtual {v1, v8}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-interface {v1, v5}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 185
    .line 186
    .line 187
    move-result-object v8

    .line 188
    invoke-static {v8, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    sget v8, Le/l;->ib:I

    .line 192
    .line 193
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v7

    .line 197
    invoke-virtual {v0, v8, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v7

    .line 201
    invoke-virtual {v1, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 202
    .line 203
    .line 204
    goto :goto_2

    .line 205
    :cond_4
    sget v7, Le/l;->cb:I

    .line 206
    .line 207
    invoke-virtual {v0, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v7

    .line 211
    invoke-virtual {v1, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 212
    .line 213
    .line 214
    :goto_2
    instance-of v7, v2, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$d;

    .line 215
    .line 216
    if-eqz v7, :cond_6

    .line 217
    .line 218
    check-cast v2, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$d;

    .line 219
    .line 220
    invoke-virtual {v2}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$d;->a()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    invoke-interface {v1, v5}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 225
    .line 226
    .line 227
    move-result-object v7

    .line 228
    invoke-static {v7, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    invoke-interface {v1, v5}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 232
    .line 233
    .line 234
    move-result-object v5

    .line 235
    invoke-static {v5, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    sget v4, Le/l;->db:I

    .line 239
    .line 240
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    if-nez v4, :cond_5

    .line 245
    .line 246
    goto :goto_3

    .line 247
    :cond_5
    const/4 v5, 0x1

    .line 248
    invoke-static {v2, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    invoke-virtual {v0, v4, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    const/16 v2, 0x3f

    .line 257
    .line 258
    invoke-static {v0, v2}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 259
    .line 260
    .line 261
    move-result-object v6

    .line 262
    :goto_3
    invoke-virtual {v1, v6}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 263
    .line 264
    .line 265
    :cond_6
    const/4 v0, 0x0

    .line 266
    invoke-virtual {v1}, Landroid/text/SpannableStringBuilder;->length()I

    .line 267
    .line 268
    .line 269
    move-result v2

    .line 270
    invoke-virtual {v1, v0, v2}, Landroid/text/SpannableStringBuilder;->subSequence(II)Ljava/lang/CharSequence;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    goto :goto_5

    .line 275
    :cond_7
    instance-of v2, v1, Lcom/adguard/android/service/protectionstate/c$e;

    .line 276
    .line 277
    if-eqz v2, :cond_8

    .line 278
    .line 279
    const-string v0, ""

    .line 280
    .line 281
    goto :goto_5

    .line 282
    :cond_8
    sget-object v2, Lcom/adguard/android/service/protectionstate/c$d;->e:Lcom/adguard/android/service/protectionstate/c$d;

    .line 283
    .line 284
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    move-result v2

    .line 288
    if-eqz v2, :cond_9

    .line 289
    .line 290
    sget v1, Le/l;->eb:I

    .line 291
    .line 292
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    goto :goto_5

    .line 297
    :cond_9
    sget-object v2, Lcom/adguard/android/service/protectionstate/c$i;->e:Lcom/adguard/android/service/protectionstate/c$i;

    .line 298
    .line 299
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 300
    .line 301
    .line 302
    move-result v2

    .line 303
    if-eqz v2, :cond_a

    .line 304
    .line 305
    goto :goto_4

    .line 306
    :cond_a
    sget-object v2, Lcom/adguard/android/service/protectionstate/c$c;->e:Lcom/adguard/android/service/protectionstate/c$c;

    .line 307
    .line 308
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    move-result v1

    .line 312
    if-eqz v1, :cond_b

    .line 313
    .line 314
    :goto_4
    sget v1, Le/l;->gb:I

    .line 315
    .line 316
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    :goto_5
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 321
    .line 322
    .line 323
    invoke-virtual {v3, v0}, Li5/c;->h(Ljava/lang/CharSequence;)V

    .line 324
    .line 325
    .line 326
    return-void

    .line 327
    :cond_b
    new-instance v0, Le7/l;

    .line 328
    .line 329
    invoke-direct {v0}, Le7/l;-><init>()V

    .line 330
    .line 331
    .line 332
    throw v0
.end method

.method public final x(LJ4/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$h;->e:Lcom/adguard/android/service/protectionstate/c$h;

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$g;->e:Lcom/adguard/android/service/protectionstate/c$g;

    .line 11
    .line 12
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$f;->e:Lcom/adguard/android/service/protectionstate/c$f;

    .line 20
    .line 21
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    :goto_0
    sget-object p3, LK4/c;->Activity:LK4/c;

    .line 28
    .line 29
    new-instance v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$i;

    .line 30
    .line 31
    invoke-direct {v0, p0, p2}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$i;-><init>(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;Landroid/content/Context;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, p3, v0}, LJ4/a;->q(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 35
    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$c;->e:Lcom/adguard/android/service/protectionstate/c$c;

    .line 39
    .line 40
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_3
    instance-of v0, p3, Lcom/adguard/android/service/protectionstate/c$e;

    .line 48
    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_4
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$i;->e:Lcom/adguard/android/service/protectionstate/c$i;

    .line 53
    .line 54
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_5

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_5
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$d;->e:Lcom/adguard/android/service/protectionstate/c$d;

    .line 62
    .line 63
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result p3

    .line 67
    if-eqz p3, :cond_7

    .line 68
    .line 69
    :goto_1
    sget-object p3, Lk3/a;->a:Lk3/a;

    .line 70
    .line 71
    invoke-virtual {p3}, Lk3/a;->h()Z

    .line 72
    .line 73
    .line 74
    move-result p3

    .line 75
    if-eqz p3, :cond_6

    .line 76
    .line 77
    sget-object p3, LK4/c;->Activity:LK4/c;

    .line 78
    .line 79
    new-instance v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$j;

    .line 80
    .line 81
    invoke-direct {v0, p2}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$j;-><init>(Landroid/content/Context;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, p3, v0}, LJ4/a;->q(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 85
    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_6
    sget-object p3, LK4/c;->Service:LK4/c;

    .line 89
    .line 90
    new-instance v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$k;

    .line 91
    .line 92
    invoke-direct {v0, p2}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$k;-><init>(Landroid/content/Context;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, p3, v0}, LJ4/a;->q(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 96
    .line 97
    .line 98
    :cond_7
    :goto_2
    return-void
.end method

.method public final y()V
    .locals 2

    .line 1
    sget-object v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->r:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->p(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)LC3/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "A user is pausing the Protection from the notification"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sget-object v0, Le7/E;->a:Le7/E;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->s()LT0/g;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget-object v1, LT0/i$c$b;->a:LT0/i$c$b;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, LT0/g;->I0(LT0/i$c;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final z(Ljava/lang/String;Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->r:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->l(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p2, p3, p4}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->l(Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)Landroidx/core/app/NotificationCompat$Builder;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0, p2, p1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->A(Lcom/adguard/android/service/protectionstate/c;Landroidx/core/app/NotificationCompat$Builder;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->t()Lcom/adguard/android/service/protectionstate/b;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lcom/adguard/android/service/protectionstate/b;->l()Lcom/adguard/android/service/protectionstate/a;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1, p2}, Lcom/adguard/android/service/protectionstate/a;->a(Lcom/adguard/android/service/protectionstate/c;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_c

    .line 35
    .line 36
    sget-object p1, Lz/d;->ForegroundServiceProtectionStateTitlePausedTimer:Lz/d;

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->C(Lz/d;)V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_0

    .line 42
    .line 43
    :cond_0
    invoke-static {v0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->p(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)LC3/a;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const-string p2, "Do nothing, state is null"

    .line 48
    .line 49
    invoke-virtual {p1, p2}, LC3/a;->info(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    goto/16 :goto_0

    .line 53
    .line 54
    :cond_1
    invoke-static {v0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->m(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p3

    .line 62
    if-eqz p3, :cond_2

    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->t()Lcom/adguard/android/service/protectionstate/b;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Lcom/adguard/android/service/protectionstate/b;->l()Lcom/adguard/android/service/protectionstate/a;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, Lcom/adguard/android/service/protectionstate/a;->b()V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0, p2}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->B(Lcom/adguard/android/service/protectionstate/c;)V

    .line 76
    .line 77
    .line 78
    goto/16 :goto_0

    .line 79
    .line 80
    :cond_2
    const-string p2, "Start protection"

    .line 81
    .line 82
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    if-eqz p2, :cond_3

    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->G()V

    .line 89
    .line 90
    .line 91
    goto/16 :goto_0

    .line 92
    .line 93
    :cond_3
    const-string p2, "Pause protection"

    .line 94
    .line 95
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result p2

    .line 99
    if-eqz p2, :cond_4

    .line 100
    .line 101
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->y()V

    .line 102
    .line 103
    .line 104
    goto/16 :goto_0

    .line 105
    .line 106
    :cond_4
    const-string p2, "Enable protection now from pause"

    .line 107
    .line 108
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result p2

    .line 112
    if-eqz p2, :cond_5

    .line 113
    .line 114
    sget-object p1, Lz/d;->NotificationEnableNowClick:Lz/d;

    .line 115
    .line 116
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->C(Lz/d;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->G()V

    .line 120
    .line 121
    .line 122
    goto/16 :goto_0

    .line 123
    .line 124
    :cond_5
    const-string p2, "Disable protection from pause"

    .line 125
    .line 126
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result p2

    .line 130
    if-eqz p2, :cond_6

    .line 131
    .line 132
    sget-object p1, Lz/d;->NotificationDisableClick:Lz/d;

    .line 133
    .line 134
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->C(Lz/d;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->y()V

    .line 138
    .line 139
    .line 140
    goto/16 :goto_0

    .line 141
    .line 142
    :cond_6
    const-string p2, "Pause protection with timer"

    .line 143
    .line 144
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result p2

    .line 148
    if-eqz p2, :cond_8

    .line 149
    .line 150
    invoke-static {v0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->p(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)LC3/a;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    const-string p2, "A user is pausing the Protection with a timer from the notification"

    .line 155
    .line 156
    invoke-virtual {p1, p2}, LC3/a;->info(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    sget-object p1, Le7/E;->a:Le7/E;

    .line 160
    .line 161
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->m()Lx/a;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-interface {p1}, Lx/a;->d()Z

    .line 166
    .line 167
    .line 168
    move-result p1

    .line 169
    if-eqz p1, :cond_7

    .line 170
    .line 171
    invoke-static {v0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->p(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)LC3/a;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    const-string p2, "The pause feature is disabled by distribution settings, pausing without a timer"

    .line 176
    .line 177
    invoke-virtual {p1, p2}, LC3/a;->info(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->s()LT0/g;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    sget-object p2, LT0/i$c$b;->a:LT0/i$c$b;

    .line 185
    .line 186
    invoke-virtual {p1, p2}, LT0/g;->I0(LT0/i$c;)V

    .line 187
    .line 188
    .line 189
    goto :goto_0

    .line 190
    :cond_7
    sget-object p1, Lz/d;->NotificationPauseTimerClick:Lz/d;

    .line 191
    .line 192
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->C(Lz/d;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->s()LT0/g;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    invoke-virtual {p1}, LT0/g;->K0()V

    .line 200
    .line 201
    .line 202
    goto :goto_0

    .line 203
    :cond_8
    const-string p2, "Disable outbound proxy"

    .line 204
    .line 205
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result p2

    .line 209
    if-eqz p2, :cond_9

    .line 210
    .line 211
    invoke-static {v0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->p(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)LC3/a;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    const-string p2, "A user is disabling the outbound proxy from the notification"

    .line 216
    .line 217
    invoke-virtual {p1, p2}, LC3/a;->info(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    sget-object p1, Le7/E;->a:Le7/E;

    .line 221
    .line 222
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->r()LI0/d;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    const/4 p2, 0x0

    .line 227
    invoke-interface {p1, p2}, LI0/d;->s8(Z)V

    .line 228
    .line 229
    .line 230
    goto :goto_0

    .line 231
    :cond_9
    const-string p2, "Enable outbound proxy"

    .line 232
    .line 233
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result p2

    .line 237
    if-eqz p2, :cond_b

    .line 238
    .line 239
    invoke-static {v0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->p(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)LC3/a;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    const-string p2, "A user is enabling the outbound proxy from the notification"

    .line 244
    .line 245
    invoke-virtual {p1, p2}, LC3/a;->info(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    sget-object p1, Le7/E;->a:Le7/E;

    .line 249
    .line 250
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->r()LI0/d;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    invoke-interface {p1}, LI0/d;->h5()LI0/c;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    if-eqz p1, :cond_a

    .line 259
    .line 260
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->r()LI0/d;

    .line 261
    .line 262
    .line 263
    move-result-object p1

    .line 264
    const/4 p2, 0x1

    .line 265
    invoke-interface {p1, p2}, LI0/d;->s8(Z)V

    .line 266
    .line 267
    .line 268
    goto :goto_0

    .line 269
    :cond_a
    invoke-static {v0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->p(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)LC3/a;

    .line 270
    .line 271
    .line 272
    move-result-object p1

    .line 273
    const-string p2, "Cannot enable outbound proxy: no proxy selected"

    .line 274
    .line 275
    invoke-virtual {p1, p2}, LC3/a;->warn(Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    goto :goto_0

    .line 279
    :cond_b
    invoke-static {v0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->p(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)LC3/a;

    .line 280
    .line 281
    .line 282
    move-result-object p2

    .line 283
    new-instance p3, Ljava/lang/StringBuilder;

    .line 284
    .line 285
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 286
    .line 287
    .line 288
    const-string p4, "Do nothing, unknown action: "

    .line 289
    .line 290
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object p1

    .line 300
    invoke-virtual {p2, p1}, LC3/a;->info(Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    :cond_c
    :goto_0
    return-void
.end method
