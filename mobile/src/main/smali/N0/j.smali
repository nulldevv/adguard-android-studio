.class public final LN0/j;
.super Ljava/lang/Object;
.source "PlusManagerNotificationAssistantImpl.kt"

# interfaces
.implements LN0/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN0/j$a;,
        LN0/j$b;,
        LN0/j$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010%\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u0000 p2\u00020\u0001:\u0002VYB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u00122\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 Je\u0010+\u001a\u00020\u0012\"\u0004\u0008\u0000\u0010!2\u0006\u0010\"\u001a\u00028\u00002\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#2\u0018\u0010)\u001a\u0014\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00120\'2\u0018\u0010*\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00120\'H\u0002\u00a2\u0006\u0004\u0008+\u0010,J\u0019\u00100\u001a\u00020/2\u0008\u0010.\u001a\u0004\u0018\u00010-H\u0002\u00a2\u0006\u0004\u00080\u00101J\u0019\u00104\u001a\u00020/2\u0008\u00103\u001a\u0004\u0018\u000102H\u0002\u00a2\u0006\u0004\u00084\u00105J\u0011\u00106\u001a\u0004\u0018\u00010$H\u0002\u00a2\u0006\u0004\u00086\u00107J\u001f\u0010;\u001a\u00020$2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u000208H\u0002\u00a2\u0006\u0004\u0008;\u0010<J\u0015\u0010=\u001a\u0004\u0018\u00010$*\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008=\u0010>J\u0015\u0010?\u001a\u0004\u0018\u00010$*\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008?\u0010@J-\u0010B\u001a\u00020\u0012*\u00020(2\u0006\u0010\"\u001a\u00020A2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008B\u0010CJ#\u0010D\u001a\u00020\u0012*\u00020(2\u0006\u0010\"\u001a\u00020A2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008D\u0010EJ+\u0010G\u001a\u00020\u0012*\u00020(2\u0006\u0010\"\u001a\u00020A2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010F\u001a\u00020$H\u0002\u00a2\u0006\u0004\u0008G\u0010HJ#\u0010I\u001a\u00020\u0012*\u00020(2\u0006\u0010\"\u001a\u00020-2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008I\u0010JJ#\u0010K\u001a\u00020\u0012*\u00020(2\u0006\u0010\"\u001a\u0002022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008K\u0010LJ\u001b\u0010M\u001a\u00020\u0012*\u00020(2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008M\u0010NJ\u0017\u0010Q\u001a\u00020\u00122\u0006\u0010P\u001a\u00020OH\u0002\u00a2\u0006\u0004\u0008Q\u0010RJ\u001f\u0010S\u001a\u00020\u0012*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#H\u0002\u00a2\u0006\u0004\u0008S\u0010TJ\u0017\u0010V\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020UH\u0016\u00a2\u0006\u0004\u0008V\u0010WJ\u0017\u0010Y\u001a\u00020\u00122\u0006\u0010X\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008Y\u0010ZR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008V\u0010[R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Y\u0010\\R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008]\u0010^R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008_\u0010`R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008a\u0010bR\u0014\u0010f\u001a\u00020c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008d\u0010eR0\u0010k\u001a\u001e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0gj\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%`h8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008i\u0010jR0\u0010m\u001a\u001e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0gj\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%`h8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008l\u0010jR0\u0010o\u001a\u001e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0gj\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%`h8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008n\u0010j\u00a8\u0006q"
    }
    d2 = {
        "LN0/j;",
        "LN0/i;",
        "Landroid/content/Context;",
        "context",
        "LG0/c;",
        "notificationManager",
        "Lj1/c;",
        "uiSettingsManager",
        "LJ3/t;",
        "eventsManager",
        "Ly2/j;",
        "notificationIntentFactory",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Landroid/content/Context;LG0/c;Lj1/c;LJ3/t;Ly2/j;Lm3/N;)V",
        "LL0/a;",
        "extTrialInfo",
        "Le7/E;",
        "D",
        "(LL0/a;)V",
        "LN0/k$s;",
        "plusState",
        "G",
        "(LN0/k$s;)V",
        "LN0/k$n;",
        "F",
        "(LN0/k$n;)V",
        "B",
        "()V",
        "LN0/k$j;",
        "C",
        "(LN0/k$j;)V",
        "T",
        "notification",
        "",
        "",
        "LS4/e;",
        "notificationIds",
        "Lkotlin/Function2;",
        "LJ4/a;",
        "inflater",
        "saver",
        "J",
        "(Ljava/lang/Object;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V",
        "Lz1/j;",
        "licenseExpirationNotification",
        "",
        "H",
        "(Lz1/j;)Z",
        "Lz1/r;",
        "trialExpirationNotification",
        "I",
        "(Lz1/r;)Z",
        "r",
        "()Ljava/lang/Integer;",
        "",
        "endTime",
        "startTime",
        "u",
        "(JJ)I",
        "s",
        "(LN0/k$n;)Ljava/lang/Integer;",
        "t",
        "(LN0/k$s;)Ljava/lang/Integer;",
        "Lcom/adguard/android/storage/PromoNotification;",
        "x",
        "(LJ4/a;Lcom/adguard/android/storage/PromoNotification;LL0/a;Landroid/content/Context;)V",
        "z",
        "(LJ4/a;Lcom/adguard/android/storage/PromoNotification;Landroid/content/Context;)V",
        "trialDays",
        "y",
        "(LJ4/a;Lcom/adguard/android/storage/PromoNotification;Landroid/content/Context;I)V",
        "w",
        "(LJ4/a;Lz1/j;Landroid/content/Context;)V",
        "A",
        "(LJ4/a;Lz1/r;Landroid/content/Context;)V",
        "v",
        "(LJ4/a;Landroid/content/Context;)V",
        "LN0/j$b;",
        "notificationType",
        "q",
        "(LN0/j$b;)V",
        "p",
        "(Ljava/util/Map;)V",
        "LN0/k;",
        "a",
        "(LN0/k;)V",
        "id",
        "b",
        "(I)V",
        "Landroid/content/Context;",
        "LG0/c;",
        "c",
        "Lj1/c;",
        "d",
        "LJ3/t;",
        "e",
        "Ly2/j;",
        "Lm3/L;",
        "f",
        "Lm3/L;",
        "singleThread",
        "Ljava/util/HashMap;",
        "Lkotlin/collections/HashMap;",
        "g",
        "Ljava/util/HashMap;",
        "promoNotificationIds",
        "h",
        "trialExpirationNotificationIds",
        "i",
        "licenseExpirationNotificationIds",
        "j",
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
.field public static final j:LN0/j$a;

.field public static final k:LC3/n;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LG0/c;

.field public final c:Lj1/c;

.field public final d:LJ3/t;

.field public final e:Ly2/j;

.field public final f:Lm3/L;

.field public final g:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "LS4/e;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "LS4/e;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "LS4/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LN0/j$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LN0/j$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LN0/j;->j:LN0/j$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, LN0/j;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LN0/j;->k:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LG0/c;Lj1/c;LJ3/t;Ly2/j;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "notificationManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string/jumbo v0, "uiSettingsManager"

    .line 12
    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "eventsManager"

    .line 18
    .line 19
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "notificationIntentFactory"

    .line 23
    .line 24
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v0, "threading"

    .line 28
    .line 29
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, LN0/j;->a:Landroid/content/Context;

    .line 36
    .line 37
    iput-object p2, p0, LN0/j;->b:LG0/c;

    .line 38
    .line 39
    iput-object p3, p0, LN0/j;->c:Lj1/c;

    .line 40
    .line 41
    iput-object p4, p0, LN0/j;->d:LJ3/t;

    .line 42
    .line 43
    iput-object p5, p0, LN0/j;->e:Ly2/j;

    .line 44
    .line 45
    const-string p1, "plus-manager-notification-assistant"

    .line 46
    .line 47
    invoke-interface {p6, p1}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, LN0/j;->f:Lm3/L;

    .line 52
    .line 53
    new-instance p1, Ljava/util/HashMap;

    .line 54
    .line 55
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object p1, p0, LN0/j;->g:Ljava/util/HashMap;

    .line 59
    .line 60
    new-instance p1, Ljava/util/HashMap;

    .line 61
    .line 62
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 63
    .line 64
    .line 65
    iput-object p1, p0, LN0/j;->h:Ljava/util/HashMap;

    .line 66
    .line 67
    new-instance p1, Ljava/util/HashMap;

    .line 68
    .line 69
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 70
    .line 71
    .line 72
    iput-object p1, p0, LN0/j;->i:Ljava/util/HashMap;

    .line 73
    .line 74
    return-void
.end method

.method public static synthetic E(LN0/j;LL0/a;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, LN0/j;->D(LL0/a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final synthetic c()LC3/n;
    .locals 1

    .line 1
    sget-object v0, LN0/j;->k:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic d(LN0/j;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, LN0/j;->i:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(LN0/j;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, LN0/j;->g:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(LN0/j;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, LN0/j;->h:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(LN0/j;LJ4/a;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LN0/j;->v(LJ4/a;Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic h(LN0/j;LJ4/a;Lz1/j;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LN0/j;->w(LJ4/a;Lz1/j;Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic i(LN0/j;LJ4/a;Lcom/adguard/android/storage/PromoNotification;LL0/a;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, LN0/j;->x(LJ4/a;Lcom/adguard/android/storage/PromoNotification;LL0/a;Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic j(LN0/j;LJ4/a;Lz1/r;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LN0/j;->A(LJ4/a;Lz1/r;Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic k(LN0/j;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LN0/j;->B()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic l(LN0/j;LN0/k$j;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN0/j;->C(LN0/k$j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic m(LN0/j;LL0/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN0/j;->D(LL0/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic n(LN0/j;LN0/k$n;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN0/j;->F(LN0/k$n;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic o(LN0/j;LN0/k$s;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN0/j;->G(LN0/k$s;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A(LJ4/a;Lz1/r;Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Lz1/r;->d()Lcom/adguard/android/storage/TrialExpirationPeriod;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const/4 v0, -0x1

    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    move p2, v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object v1, LN0/j$c;->c:[I

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    aget p2, v1, p2

    .line 17
    .line 18
    :goto_0
    if-eq p2, v0, :cond_5

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    if-eq p2, v0, :cond_4

    .line 22
    .line 23
    const/4 v0, 0x2

    .line 24
    if-eq p2, v0, :cond_3

    .line 25
    .line 26
    const/4 v0, 0x3

    .line 27
    if-eq p2, v0, :cond_2

    .line 28
    .line 29
    const/4 v0, 0x4

    .line 30
    if-eq p2, v0, :cond_1

    .line 31
    .line 32
    goto/16 :goto_1

    .line 33
    .line 34
    :cond_1
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    sget v0, Le/l;->rD:I

    .line 39
    .line 40
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    sget v0, Le/l;->qD:I

    .line 48
    .line 49
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 50
    .line 51
    .line 52
    iget-object p2, p0, LN0/j;->d:LJ3/t;

    .line 53
    .line 54
    new-instance v0, LJ3/b;

    .line 55
    .line 56
    sget-object v1, Lz/d;->NotificationTrialExpirationExpired:Lz/d;

    .line 57
    .line 58
    invoke-virtual {v1}, Lz/d;->getTitle()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    sget-object v2, Lz/e;->Background:Lz/e;

    .line 63
    .line 64
    invoke-virtual {v2}, Lz/e;->getTitle()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-direct {v0, v1, v2}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {p2, v0}, LJ3/t;->c(LJ3/b;)V

    .line 72
    .line 73
    .line 74
    goto/16 :goto_1

    .line 75
    .line 76
    :cond_2
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    sget v0, Le/l;->tD:I

    .line 81
    .line 82
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    sget v0, Le/l;->sD:I

    .line 90
    .line 91
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 92
    .line 93
    .line 94
    iget-object p2, p0, LN0/j;->d:LJ3/t;

    .line 95
    .line 96
    new-instance v0, LJ3/b;

    .line 97
    .line 98
    sget-object v1, Lz/d;->NotificationTrialExpirationLessThanADay:Lz/d;

    .line 99
    .line 100
    invoke-virtual {v1}, Lz/d;->getTitle()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    sget-object v2, Lz/e;->Background:Lz/e;

    .line 105
    .line 106
    invoke-virtual {v2}, Lz/e;->getTitle()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-direct {v0, v1, v2}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-interface {p2, v0}, LJ3/t;->c(LJ3/b;)V

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_3
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    sget v0, Le/l;->vD:I

    .line 122
    .line 123
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    sget v0, Le/l;->uD:I

    .line 131
    .line 132
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 133
    .line 134
    .line 135
    iget-object p2, p0, LN0/j;->d:LJ3/t;

    .line 136
    .line 137
    new-instance v0, LJ3/b;

    .line 138
    .line 139
    sget-object v1, Lz/d;->NotificationOneDayTrialExpiration:Lz/d;

    .line 140
    .line 141
    invoke-virtual {v1}, Lz/d;->getTitle()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    sget-object v2, Lz/e;->Background:Lz/e;

    .line 146
    .line 147
    invoke-virtual {v2}, Lz/e;->getTitle()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-direct {v0, v1, v2}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-interface {p2, v0}, LJ3/t;->c(LJ3/b;)V

    .line 155
    .line 156
    .line 157
    goto :goto_1

    .line 158
    :cond_4
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    sget v0, Le/l;->xD:I

    .line 163
    .line 164
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 168
    .line 169
    .line 170
    move-result-object p2

    .line 171
    sget v0, Le/l;->wD:I

    .line 172
    .line 173
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 174
    .line 175
    .line 176
    iget-object p2, p0, LN0/j;->d:LJ3/t;

    .line 177
    .line 178
    new-instance v0, LJ3/b;

    .line 179
    .line 180
    sget-object v1, Lz/d;->NotificationThreeDaysTrialExpiration:Lz/d;

    .line 181
    .line 182
    invoke-virtual {v1}, Lz/d;->getTitle()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    sget-object v2, Lz/e;->Background:Lz/e;

    .line 187
    .line 188
    invoke-virtual {v2}, Lz/e;->getTitle()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    invoke-direct {v0, v1, v2}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    invoke-interface {p2, v0}, LJ3/t;->c(LJ3/b;)V

    .line 196
    .line 197
    .line 198
    :goto_1
    sget p2, Le/e;->z:I

    .line 199
    .line 200
    invoke-virtual {p1, p2}, LJ4/a;->w(I)V

    .line 201
    .line 202
    .line 203
    iget-object p2, p0, LN0/j;->e:Ly2/j;

    .line 204
    .line 205
    sget-object v0, Ly2/k;->AboutLicense:Ly2/k;

    .line 206
    .line 207
    invoke-interface {p2, p3, v0}, Ly2/j;->b(Landroid/content/Context;Ly2/k;)Landroid/content/Intent;

    .line 208
    .line 209
    .line 210
    move-result-object p2

    .line 211
    if-eqz p2, :cond_5

    .line 212
    .line 213
    sget-object p3, LK4/c;->Activity:LK4/c;

    .line 214
    .line 215
    new-instance v0, LN0/j$h;

    .line 216
    .line 217
    invoke-direct {v0, p2}, LN0/j$h;-><init>(Landroid/content/Intent;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {p1, p3, v0}, LJ4/a;->q(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 221
    .line 222
    .line 223
    :cond_5
    return-void
.end method

.method public final B()V
    .locals 4

    .line 1
    sget-object v0, LN0/j$b;->LicenseExpiration:LN0/j$b;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LN0/j;->q(LN0/j$b;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN0/j;->c:Lj1/c;

    .line 7
    .line 8
    invoke-interface {v0}, Lj1/c;->q()Lz1/j;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, v0}, LN0/j;->H(Lz1/j;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    sget-object v0, LN0/j;->k:LC3/n;

    .line 19
    .line 20
    const-string v1, "No needs to show \'license expired\' notification because it was shown earlier than 12 hours before"

    .line 21
    .line 22
    invoke-interface {v0, v1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    sget-object v0, Lcom/adguard/android/storage/LicenseExpirationPeriod;->AlreadyExpired:Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 27
    .line 28
    iget-object v1, p0, LN0/j;->c:Lj1/c;

    .line 29
    .line 30
    invoke-interface {v1}, Lj1/c;->q()Lz1/j;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const/4 v2, 0x0

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    invoke-virtual {v1}, Lz1/j;->d()Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    move-object v1, v2

    .line 43
    :goto_0
    if-eq v1, v0, :cond_2

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    move-object v0, v2

    .line 47
    :goto_1
    if-nez v0, :cond_3

    .line 48
    .line 49
    sget-object v0, LN0/j;->k:LC3/n;

    .line 50
    .line 51
    const-string v1, "No needs to show \'license expired\' notification: it has been shown previously"

    .line 52
    .line 53
    invoke-interface {v0, v1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const/4 v0, 0x1

    .line 57
    invoke-static {p0, v2, v0, v2}, LN0/j;->E(LN0/j;LL0/a;ILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_3
    sget-object v1, LN0/j;->k:LC3/n;

    .line 62
    .line 63
    const-string v2, "Showing \'license expired\' notification"

    .line 64
    .line 65
    invoke-interface {v1, v2}, LC3/n;->debug(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    new-instance v1, Lz1/j;

    .line 69
    .line 70
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 71
    .line 72
    .line 73
    move-result-wide v2

    .line 74
    invoke-direct {v1, v0, v2, v3}, Lz1/j;-><init>(Lcom/adguard/android/storage/LicenseExpirationPeriod;J)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, LN0/j;->i:Ljava/util/HashMap;

    .line 78
    .line 79
    new-instance v2, LN0/j$i;

    .line 80
    .line 81
    invoke-direct {v2, p0, v1}, LN0/j$i;-><init>(LN0/j;Lz1/j;)V

    .line 82
    .line 83
    .line 84
    sget-object v3, LN0/j$j;->e:LN0/j$j;

    .line 85
    .line 86
    invoke-virtual {p0, v1, v0, v2, v3}, LN0/j;->J(Ljava/lang/Object;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public final C(LN0/k$j;)V
    .locals 7

    .line 1
    sget-object v0, LN0/j$b;->TrialExpiration:LN0/j$b;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LN0/j;->q(LN0/j$b;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN0/j;->c:Lj1/c;

    .line 7
    .line 8
    invoke-interface {v0}, Lj1/c;->t1()Lz1/r;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, v0}, LN0/j;->I(Lz1/r;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    sget-object p1, LN0/j;->k:LC3/n;

    .line 19
    .line 20
    const-string v0, "No needs to show \'trial expired\' notification because it was shown earlier than 12 hours before"

    .line 21
    .line 22
    invoke-interface {p1, v0}, LC3/n;->debug(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    sget-object v0, Lcom/adguard/android/storage/TrialExpirationPeriod;->AlreadyExpired:Lcom/adguard/android/storage/TrialExpirationPeriod;

    .line 27
    .line 28
    iget-object v1, p0, LN0/j;->c:Lj1/c;

    .line 29
    .line 30
    invoke-interface {v1}, Lj1/c;->t1()Lz1/r;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const/4 v2, 0x0

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    invoke-virtual {v1}, Lz1/r;->d()Lcom/adguard/android/storage/TrialExpirationPeriod;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    move-object v1, v2

    .line 43
    :goto_0
    if-eq v1, v0, :cond_2

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    move-object v0, v2

    .line 47
    :goto_1
    if-nez v0, :cond_3

    .line 48
    .line 49
    sget-object p1, LN0/j;->k:LC3/n;

    .line 50
    .line 51
    const-string v0, "No needs to show \'trial expired\' notification: it has been shown previously"

    .line 52
    .line 53
    invoke-interface {p1, v0}, LC3/n;->debug(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_3
    invoke-virtual {p1}, LN0/k$j;->a()Ljava/util/Date;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-nez p1, :cond_4

    .line 62
    .line 63
    sget-object p1, LN0/j;->k:LC3/n;

    .line 64
    .line 65
    const-string v0, "No needs to show \'trial expired\' notification: expiration date is unknown"

    .line 66
    .line 67
    invoke-interface {p1, v0}, LC3/n;->debug(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 72
    .line 73
    .line 74
    move-result-wide v3

    .line 75
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    .line 76
    .line 77
    .line 78
    move-result-wide v5

    .line 79
    invoke-virtual {p0, v3, v4, v5, v6}, LN0/j;->u(JJ)I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    const/4 v1, 0x1

    .line 84
    if-le p1, v1, :cond_5

    .line 85
    .line 86
    sget-object p1, LN0/j;->k:LC3/n;

    .line 87
    .line 88
    const-string v0, "No needs to show \'trial expired\' notification: it\'s too late"

    .line 89
    .line 90
    invoke-interface {p1, v0}, LC3/n;->debug(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-static {p0, v2, v1, v2}, LN0/j;->E(LN0/j;LL0/a;ILjava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_5
    sget-object p1, LN0/j;->k:LC3/n;

    .line 98
    .line 99
    const-string v1, "Showing \'trial expired\' notification"

    .line 100
    .line 101
    invoke-interface {p1, v1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    new-instance p1, Lz1/r;

    .line 105
    .line 106
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 107
    .line 108
    .line 109
    move-result-wide v1

    .line 110
    invoke-direct {p1, v0, v1, v2}, Lz1/r;-><init>(Lcom/adguard/android/storage/TrialExpirationPeriod;J)V

    .line 111
    .line 112
    .line 113
    iget-object v0, p0, LN0/j;->h:Ljava/util/HashMap;

    .line 114
    .line 115
    new-instance v1, LN0/j$k;

    .line 116
    .line 117
    invoke-direct {v1, p0, p1}, LN0/j$k;-><init>(LN0/j;Lz1/r;)V

    .line 118
    .line 119
    .line 120
    sget-object v2, LN0/j$l;->e:LN0/j$l;

    .line 121
    .line 122
    invoke-virtual {p0, p1, v0, v1, v2}, LN0/j;->J(Ljava/lang/Object;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V

    .line 123
    .line 124
    .line 125
    return-void
.end method

.method public final D(LL0/a;)V
    .locals 6

    .line 1
    sget-object v0, LN0/j$b;->Promo:LN0/j$b;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LN0/j;->q(LN0/j$b;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN0/j;->c:Lj1/c;

    .line 7
    .line 8
    invoke-interface {v0}, Lj1/c;->d3()Lz1/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, LN0/j;->c:Lj1/c;

    .line 15
    .line 16
    new-instance v1, Lz1/b;

    .line 17
    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    invoke-direct {v1, v2, v3}, Lz1/b;-><init>(J)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v1}, Lj1/c;->u1(Lz1/b;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object v0, p0, LN0/j;->c:Lj1/c;

    .line 29
    .line 30
    invoke-interface {v0}, Lj1/c;->d3()Lz1/b;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0}, Lz1/b;->a()J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const-wide/16 v0, 0x0

    .line 42
    .line 43
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 44
    .line 45
    .line 46
    move-result-wide v2

    .line 47
    invoke-virtual {p0, v2, v3, v0, v1}, LN0/j;->u(JJ)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    const/16 v1, 0xe

    .line 52
    .line 53
    if-lt v0, v1, :cond_2

    .line 54
    .line 55
    new-instance p1, Lz1/b;

    .line 56
    .line 57
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 58
    .line 59
    .line 60
    move-result-wide v0

    .line 61
    invoke-direct {p1, v0, v1}, Lz1/b;-><init>(J)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, LN0/j;->g:Ljava/util/HashMap;

    .line 65
    .line 66
    new-instance v1, LN0/j$m;

    .line 67
    .line 68
    invoke-direct {v1, p0}, LN0/j$m;-><init>(LN0/j;)V

    .line 69
    .line 70
    .line 71
    sget-object v2, LN0/j$n;->e:LN0/j$n;

    .line 72
    .line 73
    invoke-virtual {p0, p1, v0, v1, v2}, LN0/j;->J(Ljava/lang/Object;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V

    .line 74
    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_2
    invoke-virtual {p0}, LN0/j;->r()Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iget-object v1, p0, LN0/j;->c:Lj1/c;

    .line 82
    .line 83
    invoke-interface {v1}, Lj1/c;->M()Lcom/adguard/android/storage/PromoNotification;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    if-eqz v1, :cond_3

    .line 88
    .line 89
    invoke-virtual {v1}, Lcom/adguard/android/storage/PromoNotification;->getDaysAfterInstallation()I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    goto :goto_1

    .line 94
    :cond_3
    const/4 v1, 0x0

    .line 95
    :goto_1
    if-eqz v0, :cond_5

    .line 96
    .line 97
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    sget-object v3, Lcom/adguard/android/storage/PromoNotification;->Companion:Lcom/adguard/android/storage/PromoNotification$Companion;

    .line 102
    .line 103
    const/4 v4, 0x2

    .line 104
    const/4 v5, 0x0

    .line 105
    invoke-static {v3, v2, v5, v4, v5}, Lx5/e$a;->ofOrNull$default(Lx5/e$a;ILjava/lang/String;ILjava/lang/Object;)Lx5/e;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    check-cast v2, Lcom/adguard/android/storage/PromoNotification;

    .line 110
    .line 111
    if-eqz v2, :cond_5

    .line 112
    .line 113
    invoke-virtual {v2}, Lcom/adguard/android/storage/PromoNotification;->getDaysAfterInstallation()I

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    if-ge v1, v3, :cond_4

    .line 118
    .line 119
    move-object v5, v2

    .line 120
    :cond_4
    if-eqz v5, :cond_5

    .line 121
    .line 122
    sget-object v1, LN0/j;->k:LC3/n;

    .line 123
    .line 124
    new-instance v2, Ljava/lang/StringBuilder;

    .line 125
    .line 126
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 127
    .line 128
    .line 129
    const-string v3, "Showing \'promo\' notification since "

    .line 130
    .line 131
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    const-string v0, " days after installation"

    .line 138
    .line 139
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-interface {v1, v0}, LC3/n;->debug(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    iget-object v0, p0, LN0/j;->g:Ljava/util/HashMap;

    .line 150
    .line 151
    new-instance v1, LN0/j$o;

    .line 152
    .line 153
    invoke-direct {v1, p0, v5, p1}, LN0/j$o;-><init>(LN0/j;Lcom/adguard/android/storage/PromoNotification;LL0/a;)V

    .line 154
    .line 155
    .line 156
    sget-object p1, LN0/j$p;->e:LN0/j$p;

    .line 157
    .line 158
    invoke-virtual {p0, v5, v0, v1, p1}, LN0/j;->J(Ljava/lang/Object;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V

    .line 159
    .line 160
    .line 161
    :goto_2
    return-void

    .line 162
    :cond_5
    sget-object p1, LN0/j;->k:LC3/n;

    .line 163
    .line 164
    new-instance v2, Ljava/lang/StringBuilder;

    .line 165
    .line 166
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 167
    .line 168
    .line 169
    const-string v3, "No needs to show \'promo\' notification: days after installation="

    .line 170
    .line 171
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    const-string v0, ", the last shown notification days="

    .line 178
    .line 179
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-interface {p1, v0}, LC3/n;->debug(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    return-void
.end method

.method public final F(LN0/k$n;)V
    .locals 5

    .line 1
    sget-object v0, LN0/j$b;->LicenseExpiration:LN0/j$b;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LN0/j;->q(LN0/j$b;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN0/j;->c:Lj1/c;

    .line 7
    .line 8
    invoke-interface {v0}, Lj1/c;->q()Lz1/j;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, v0}, LN0/j;->H(Lz1/j;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    sget-object p1, LN0/j;->k:LC3/n;

    .line 19
    .line 20
    const-string v0, "No needs to show \'license expiration\' notification because it was shown earlier than 12 hours before"

    .line 21
    .line 22
    invoke-interface {p1, v0}, LC3/n;->debug(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-object v0, p0, LN0/j;->c:Lj1/c;

    .line 27
    .line 28
    invoke-interface {v0}, Lj1/c;->d3()Lz1/b;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const/4 v1, 0x0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, LN0/j;->c:Lj1/c;

    .line 36
    .line 37
    invoke-interface {v0, v1}, Lj1/c;->u1(Lz1/b;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    invoke-virtual {p0, p1}, LN0/j;->s(LN0/k$n;)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_5

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    sget-object v4, Lcom/adguard/android/storage/LicenseExpirationPeriod;->TwoWeeksBeforeLicenseExpiration:Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 55
    .line 56
    invoke-virtual {v4}, Lcom/adguard/android/storage/LicenseExpirationPeriod;->getCode()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-gt v3, v4, :cond_2

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    move-object v0, v1

    .line 64
    :goto_0
    if-eqz v0, :cond_4

    .line 65
    .line 66
    sget-object p1, Lcom/adguard/android/storage/LicenseExpirationPeriod;->Companion:Lcom/adguard/android/storage/LicenseExpirationPeriod$Companion;

    .line 67
    .line 68
    const/4 v0, 0x2

    .line 69
    invoke-static {p1, v2, v1, v0, v1}, Lx5/e$a;->ofOrNull$default(Lx5/e$a;ILjava/lang/String;ILjava/lang/Object;)Lx5/e;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 74
    .line 75
    if-nez p1, :cond_3

    .line 76
    .line 77
    sget-object p1, LN0/j;->k:LC3/n;

    .line 78
    .line 79
    new-instance v0, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    const-string v1, "No needs to show \'license expiration\' notification: no license expiration period found for "

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string v1, " days before expiration"

    .line 93
    .line 94
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-interface {p1, v0}, LC3/n;->debug(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_3
    sget-object v0, LN0/j;->k:LC3/n;

    .line 106
    .line 107
    new-instance v1, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 110
    .line 111
    .line 112
    const-string v3, "Showing \'license expiration\' notification "

    .line 113
    .line 114
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string v2, " days before the license expires"

    .line 121
    .line 122
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-interface {v0, v1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    new-instance v0, Lz1/j;

    .line 133
    .line 134
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 135
    .line 136
    .line 137
    move-result-wide v1

    .line 138
    invoke-direct {v0, p1, v1, v2}, Lz1/j;-><init>(Lcom/adguard/android/storage/LicenseExpirationPeriod;J)V

    .line 139
    .line 140
    .line 141
    iget-object p1, p0, LN0/j;->i:Ljava/util/HashMap;

    .line 142
    .line 143
    new-instance v1, LN0/j$s;

    .line 144
    .line 145
    invoke-direct {v1, p0, v0}, LN0/j$s;-><init>(LN0/j;Lz1/j;)V

    .line 146
    .line 147
    .line 148
    sget-object v2, LN0/j$t;->e:LN0/j$t;

    .line 149
    .line 150
    invoke-virtual {p0, v0, p1, v1, v2}, LN0/j;->J(Ljava/lang/Object;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :cond_4
    sget-object v0, LN0/j;->k:LC3/n;

    .line 155
    .line 156
    invoke-virtual {p0, p1}, LN0/j;->s(LN0/k$n;)Ljava/lang/Integer;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    new-instance v2, Ljava/lang/StringBuilder;

    .line 161
    .line 162
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 163
    .line 164
    .line 165
    const-string v3, "No needs to show \'license expiration\' notification: it\'s too early, days before expiration="

    .line 166
    .line 167
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    invoke-interface {v0, p1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    iget-object p1, p0, LN0/j;->c:Lj1/c;

    .line 181
    .line 182
    invoke-interface {p1, v1}, Lj1/c;->z2(Lz1/j;)V

    .line 183
    .line 184
    .line 185
    return-void

    .line 186
    :cond_5
    sget-object p1, LN0/j;->k:LC3/n;

    .line 187
    .line 188
    const-string v0, "No needs to show \'license expiration\' notification: license is lifetime"

    .line 189
    .line 190
    invoke-interface {p1, v0}, LC3/n;->debug(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    iget-object p1, p0, LN0/j;->c:Lj1/c;

    .line 194
    .line 195
    invoke-interface {p1, v1}, Lj1/c;->z2(Lz1/j;)V

    .line 196
    .line 197
    .line 198
    return-void
.end method

.method public final G(LN0/k$s;)V
    .locals 4

    .line 1
    sget-object v0, LN0/j$b;->TrialExpiration:LN0/j$b;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LN0/j;->q(LN0/j$b;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN0/j;->c:Lj1/c;

    .line 7
    .line 8
    invoke-interface {v0}, Lj1/c;->t1()Lz1/r;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, v0}, LN0/j;->I(Lz1/r;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    sget-object p1, LN0/j;->k:LC3/n;

    .line 19
    .line 20
    const-string v0, "No needs to show \'trial expiration\' notification because it was shown earlier than 12 hours before"

    .line 21
    .line 22
    invoke-interface {p1, v0}, LC3/n;->debug(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-object v0, p0, LN0/j;->c:Lj1/c;

    .line 27
    .line 28
    invoke-interface {v0}, Lj1/c;->d3()Lz1/b;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const/4 v1, 0x0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, LN0/j;->c:Lj1/c;

    .line 36
    .line 37
    invoke-interface {v0, v1}, Lj1/c;->u1(Lz1/b;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    invoke-virtual {p0, p1}, LN0/j;->t(LN0/k$s;)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_4

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    sget-object v3, Lcom/adguard/android/storage/TrialExpirationPeriod;->ThreeDaysBeforeExpiration:Lcom/adguard/android/storage/TrialExpirationPeriod;

    .line 51
    .line 52
    invoke-virtual {v3}, Lcom/adguard/android/storage/TrialExpirationPeriod;->getCode()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-gt v2, v3, :cond_2

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    move-object v0, v1

    .line 60
    :goto_0
    if-eqz v0, :cond_4

    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    sget-object v0, Lcom/adguard/android/storage/TrialExpirationPeriod;->Companion:Lcom/adguard/android/storage/TrialExpirationPeriod$Companion;

    .line 67
    .line 68
    const/4 v2, 0x2

    .line 69
    invoke-static {v0, p1, v1, v2, v1}, Lx5/e$a;->ofOrNull$default(Lx5/e$a;ILjava/lang/String;ILjava/lang/Object;)Lx5/e;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Lcom/adguard/android/storage/TrialExpirationPeriod;

    .line 74
    .line 75
    if-nez v0, :cond_3

    .line 76
    .line 77
    sget-object v0, LN0/j;->k:LC3/n;

    .line 78
    .line 79
    new-instance v1, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    const-string v2, "No needs to show \'trial expiration\' notification: no trial expiration period found for "

    .line 85
    .line 86
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string p1, " days before expiration"

    .line 93
    .line 94
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-interface {v0, p1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_3
    sget-object v1, LN0/j;->k:LC3/n;

    .line 106
    .line 107
    new-instance v2, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 110
    .line 111
    .line 112
    const-string v3, "Showing \'trial expiration\' notification "

    .line 113
    .line 114
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string p1, " days before the trial expires"

    .line 121
    .line 122
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-interface {v1, p1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    new-instance p1, Lz1/r;

    .line 133
    .line 134
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 135
    .line 136
    .line 137
    move-result-wide v1

    .line 138
    invoke-direct {p1, v0, v1, v2}, Lz1/r;-><init>(Lcom/adguard/android/storage/TrialExpirationPeriod;J)V

    .line 139
    .line 140
    .line 141
    iget-object v0, p0, LN0/j;->h:Ljava/util/HashMap;

    .line 142
    .line 143
    new-instance v1, LN0/j$u;

    .line 144
    .line 145
    invoke-direct {v1, p0, p1}, LN0/j$u;-><init>(LN0/j;Lz1/r;)V

    .line 146
    .line 147
    .line 148
    sget-object v2, LN0/j$v;->e:LN0/j$v;

    .line 149
    .line 150
    invoke-virtual {p0, p1, v0, v1, v2}, LN0/j;->J(Ljava/lang/Object;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :cond_4
    sget-object v0, LN0/j;->k:LC3/n;

    .line 155
    .line 156
    invoke-virtual {p0, p1}, LN0/j;->t(LN0/k$s;)Ljava/lang/Integer;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    new-instance v1, Ljava/lang/StringBuilder;

    .line 161
    .line 162
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 163
    .line 164
    .line 165
    const-string v2, "No needs to show \'trial expiration\' notification: it\'s too early, days before expiration="

    .line 166
    .line 167
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    invoke-interface {v0, p1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    return-void
.end method

.method public final H(Lz1/j;)Z
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lz1/j;->c()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-wide/16 v2, 0x0

    .line 13
    .line 14
    :goto_0
    sub-long/2addr v0, v2

    .line 15
    const-wide/32 v2, 0x2932e00

    .line 16
    .line 17
    .line 18
    cmp-long p1, v0, v2

    .line 19
    .line 20
    if-lez p1, :cond_1

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const/4 p1, 0x0

    .line 25
    :goto_1
    return p1
.end method

.method public final I(Lz1/r;)Z
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lz1/r;->c()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-wide/16 v2, 0x0

    .line 13
    .line 14
    :goto_0
    sub-long/2addr v0, v2

    .line 15
    const-wide/32 v2, 0x2932e00

    .line 16
    .line 17
    .line 18
    cmp-long p1, v0, v2

    .line 19
    .line 20
    if-lez p1, :cond_1

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const/4 p1, 0x0

    .line 25
    :goto_1
    return p1
.end method

.method public final J(Ljava/lang/Object;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LS4/e;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "LJ4/a;",
            "-",
            "Landroid/content/Context;",
            "Le7/E;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lj1/c;",
            "-TT;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LN0/j;->b:LG0/c;

    .line 2
    .line 3
    sget-object v1, LG0/a;->License:LG0/a;

    .line 4
    .line 5
    new-instance v2, LN0/j$w;

    .line 6
    .line 7
    invoke-direct {v2, p3}, LN0/j$w;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 8
    .line 9
    .line 10
    const/4 v4, 0x4

    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-static/range {v0 .. v5}, LS4/f$a;->b(LS4/f;LS4/c;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LS4/e;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    invoke-virtual {p3}, LS4/e;->a()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {p2, v0, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    iget-object p2, p0, LN0/j;->c:Lj1/c;

    .line 29
    .line 30
    invoke-interface {p4, p2, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public a(LN0/k;)V
    .locals 2

    .line 1
    const-string v0, "plusState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN0/j;->f:Lm3/L;

    .line 7
    .line 8
    new-instance v1, LN0/j$r;

    .line 9
    .line 10
    invoke-direct {v1, p1, p0}, LN0/j$r;-><init>(LN0/k;LN0/j;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public b(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LN0/j;->f:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LN0/j$q;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LN0/j$q;-><init>(LN0/j;I)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final p(Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LS4/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/util/Map$Entry;

    .line 20
    .line 21
    iget-object v2, p0, LN0/j;->b:LG0/c;

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, LS4/e;

    .line 28
    .line 29
    invoke-virtual {v2, v1}, LS4/b;->k(LS4/e;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final q(LN0/j$b;)V
    .locals 1

    .line 1
    sget-object v0, LN0/j$c;->d:[I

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
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p0, LN0/j;->h:Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, LN0/j;->p(Ljava/util/Map;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, LN0/j;->g:Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, LN0/j;->p(Ljava/util/Map;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iget-object p1, p0, LN0/j;->i:Ljava/util/HashMap;

    .line 28
    .line 29
    invoke-virtual {p0, p1}, LN0/j;->p(Ljava/util/Map;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, LN0/j;->g:Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, LN0/j;->p(Ljava/util/Map;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void
.end method

.method public final r()Ljava/lang/Integer;
    .locals 4

    .line 1
    sget-object v0, LT3/c;->a:LT3/c;

    .line 2
    .line 3
    iget-object v1, p0, LN0/j;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LT3/c;->e(Landroid/content/Context;)Landroid/content/pm/PackageInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-wide v0, v0, Landroid/content/pm/PackageInfo;->firstInstallTime:J

    .line 12
    .line 13
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    invoke-virtual {p0, v2, v3, v0, v1}, LN0/j;->u(JJ)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    return-object v0
.end method

.method public final s(LN0/k$n;)Ljava/lang/Integer;
    .locals 4

    .line 1
    invoke-virtual {p1}, LN0/k$n;->b()LN0/k$l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, LN0/k$l$d;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    instance-of v1, v0, LN0/k$l$a;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    instance-of v1, v0, LN0/k$l$b;

    .line 16
    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    :goto_0
    const/4 p1, 0x0

    .line 20
    return-object p1

    .line 21
    :cond_2
    instance-of v0, v0, LN0/k$l$c;

    .line 22
    .line 23
    if-eqz v0, :cond_3

    .line 24
    .line 25
    invoke-virtual {p1}, LN0/k$n;->b()LN0/k$l;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, LN0/k$l$c;

    .line 30
    .line 31
    invoke-virtual {p1}, LN0/k$l$c;->a()Ljava/util/Date;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 40
    .line 41
    .line 42
    move-result-wide v2

    .line 43
    invoke-virtual {p0, v0, v1, v2, v3}, LN0/j;->u(JJ)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    return-object p1

    .line 52
    :cond_3
    new-instance p1, Le7/l;

    .line 53
    .line 54
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 55
    .line 56
    .line 57
    throw p1
.end method

.method public final t(LN0/k$s;)Ljava/lang/Integer;
    .locals 4

    .line 1
    invoke-virtual {p1}, LN0/k$s;->a()Ljava/util/Date;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    invoke-virtual {p0, v0, v1, v2, v3}, LN0/j;->u(JJ)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    return-object p1
.end method

.method public final u(JJ)I
    .locals 1

    .line 1
    sget-object v0, LL5/g;->a:LL5/g;

    .line 2
    .line 3
    invoke-virtual {v0, p3, p4}, LL5/g;->a(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p3

    .line 7
    invoke-virtual {v0, p1, p2}, LL5/g;->a(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide p1

    .line 11
    sub-long/2addr p1, p3

    .line 12
    long-to-double p1, p1

    .line 13
    const-wide p3, 0x4194997000000000L    # 8.64E7

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    div-double/2addr p1, p3

    .line 19
    invoke-static {p1, p2}, Lv7/a;->c(D)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1
.end method

.method public final v(LJ4/a;Landroid/content/Context;)V
    .locals 7

    .line 1
    new-instance v0, Le7/s;

    .line 2
    .line 3
    sget v1, Le/l;->j4:I

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget v2, Le/l;->i4:I

    .line 10
    .line 11
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    sget-object v3, Lz/d;->CallToBuyNotificationOne:Lz/d;

    .line 16
    .line 17
    invoke-direct {v0, v1, v2, v3}, Le7/s;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    new-instance v1, Le7/s;

    .line 21
    .line 22
    sget v2, Le/l;->n4:I

    .line 23
    .line 24
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    sget v3, Le/l;->m4:I

    .line 29
    .line 30
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    sget-object v4, Lz/d;->CallToBuyNotificationTwo:Lz/d;

    .line 35
    .line 36
    invoke-direct {v1, v2, v3, v4}, Le7/s;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    new-instance v2, Le7/s;

    .line 40
    .line 41
    sget v3, Le/l;->l4:I

    .line 42
    .line 43
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    sget v4, Le/l;->k4:I

    .line 48
    .line 49
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    sget-object v5, Lz/d;->CallToBuyNotificationThree:Lz/d;

    .line 54
    .line 55
    invoke-direct {v2, v3, v4, v5}, Le7/s;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    new-instance v3, Le7/s;

    .line 59
    .line 60
    sget v4, Le/l;->h4:I

    .line 61
    .line 62
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    sget v5, Le/l;->g4:I

    .line 67
    .line 68
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    sget-object v6, Lz/d;->CallToBuyNotificationFour:Lz/d;

    .line 73
    .line 74
    invoke-direct {v3, v4, v5, v6}, Le7/s;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    filled-new-array {v0, v1, v2, v3}, [Le7/s;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-static {v0}, Lf7/q;->f(Ljava/lang/Iterable;)Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {v0}, Lf7/q;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Le7/s;

    .line 94
    .line 95
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v0}, Le7/s;->d()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    check-cast v2, Ljava/lang/Number;

    .line 104
    .line 105
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    invoke-virtual {v1, v2}, Li5/c;->g(I)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {v0}, Le7/s;->e()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    check-cast v2, Ljava/lang/Number;

    .line 121
    .line 122
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    invoke-virtual {v1, v2}, Li5/c;->g(I)V

    .line 127
    .line 128
    .line 129
    iget-object v1, p0, LN0/j;->d:LJ3/t;

    .line 130
    .line 131
    new-instance v2, LJ3/b;

    .line 132
    .line 133
    invoke-virtual {v0}, Le7/s;->f()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    check-cast v0, Lz/d;

    .line 138
    .line 139
    invoke-virtual {v0}, Lz/d;->getTitle()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    sget-object v3, Lz/e;->Background:Lz/e;

    .line 144
    .line 145
    invoke-virtual {v3}, Lz/e;->getTitle()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    invoke-direct {v2, v0, v3}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    invoke-interface {v1, v2}, LJ3/t;->c(LJ3/b;)V

    .line 153
    .line 154
    .line 155
    sget v0, Le/e;->z:I

    .line 156
    .line 157
    invoke-virtual {p1, v0}, LJ4/a;->w(I)V

    .line 158
    .line 159
    .line 160
    iget-object v0, p0, LN0/j;->e:Ly2/j;

    .line 161
    .line 162
    sget-object v1, Ly2/k;->CallToBuy:Ly2/k;

    .line 163
    .line 164
    invoke-interface {v0, p2, v1}, Ly2/j;->b(Landroid/content/Context;Ly2/k;)Landroid/content/Intent;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    if-eqz p2, :cond_0

    .line 169
    .line 170
    sget-object v0, LK4/c;->Activity:LK4/c;

    .line 171
    .line 172
    new-instance v1, LN0/j$d;

    .line 173
    .line 174
    invoke-direct {v1, p2}, LN0/j$d;-><init>(Landroid/content/Intent;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p1, v0, v1}, LJ4/a;->q(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 178
    .line 179
    .line 180
    :cond_0
    return-void
.end method

.method public final w(LJ4/a;Lz1/j;Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Lz1/j;->d()Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const/4 v0, -0x1

    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    move p2, v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object v1, LN0/j$c;->b:[I

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    aget p2, v1, p2

    .line 17
    .line 18
    :goto_0
    if-eq p2, v0, :cond_5

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    if-eq p2, v0, :cond_4

    .line 22
    .line 23
    const/4 v0, 0x2

    .line 24
    if-eq p2, v0, :cond_3

    .line 25
    .line 26
    const/4 v0, 0x3

    .line 27
    if-eq p2, v0, :cond_2

    .line 28
    .line 29
    const/4 v0, 0x4

    .line 30
    if-eq p2, v0, :cond_1

    .line 31
    .line 32
    goto/16 :goto_1

    .line 33
    .line 34
    :cond_1
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    sget v0, Le/l;->Df:I

    .line 39
    .line 40
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    sget v0, Le/l;->Cf:I

    .line 48
    .line 49
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 50
    .line 51
    .line 52
    iget-object p2, p0, LN0/j;->d:LJ3/t;

    .line 53
    .line 54
    new-instance v0, LJ3/b;

    .line 55
    .line 56
    sget-object v1, Lz/d;->NotificationExpiredLicenseExpiration:Lz/d;

    .line 57
    .line 58
    invoke-virtual {v1}, Lz/d;->getTitle()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    sget-object v2, Lz/e;->Background:Lz/e;

    .line 63
    .line 64
    invoke-virtual {v2}, Lz/e;->getTitle()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-direct {v0, v1, v2}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {p2, v0}, LJ3/t;->c(LJ3/b;)V

    .line 72
    .line 73
    .line 74
    goto/16 :goto_1

    .line 75
    .line 76
    :cond_2
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    sget v0, Le/l;->Ff:I

    .line 81
    .line 82
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    sget v0, Le/l;->Ef:I

    .line 90
    .line 91
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 92
    .line 93
    .line 94
    iget-object p2, p0, LN0/j;->d:LJ3/t;

    .line 95
    .line 96
    new-instance v0, LJ3/b;

    .line 97
    .line 98
    sget-object v1, Lz/d;->NotificationLicenseExpirationLessThanADay:Lz/d;

    .line 99
    .line 100
    invoke-virtual {v1}, Lz/d;->getTitle()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    sget-object v2, Lz/e;->Background:Lz/e;

    .line 105
    .line 106
    invoke-virtual {v2}, Lz/e;->getTitle()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-direct {v0, v1, v2}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-interface {p2, v0}, LJ3/t;->c(LJ3/b;)V

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_3
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    sget v0, Le/l;->Hf:I

    .line 122
    .line 123
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    sget v0, Le/l;->Gf:I

    .line 131
    .line 132
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 133
    .line 134
    .line 135
    iget-object p2, p0, LN0/j;->d:LJ3/t;

    .line 136
    .line 137
    new-instance v0, LJ3/b;

    .line 138
    .line 139
    sget-object v1, Lz/d;->NotificationLicenseExpirationOneDayTitle:Lz/d;

    .line 140
    .line 141
    invoke-virtual {v1}, Lz/d;->getTitle()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    sget-object v2, Lz/e;->Background:Lz/e;

    .line 146
    .line 147
    invoke-virtual {v2}, Lz/e;->getTitle()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-direct {v0, v1, v2}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-interface {p2, v0}, LJ3/t;->c(LJ3/b;)V

    .line 155
    .line 156
    .line 157
    goto :goto_1

    .line 158
    :cond_4
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    sget v0, Le/l;->Jf:I

    .line 163
    .line 164
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 168
    .line 169
    .line 170
    move-result-object p2

    .line 171
    sget v0, Le/l;->If:I

    .line 172
    .line 173
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 174
    .line 175
    .line 176
    iget-object p2, p0, LN0/j;->d:LJ3/t;

    .line 177
    .line 178
    new-instance v0, LJ3/b;

    .line 179
    .line 180
    sget-object v1, Lz/d;->NotificationLicenseExpirationTwoWeeks:Lz/d;

    .line 181
    .line 182
    invoke-virtual {v1}, Lz/d;->getTitle()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    sget-object v2, Lz/e;->Background:Lz/e;

    .line 187
    .line 188
    invoke-virtual {v2}, Lz/e;->getTitle()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    invoke-direct {v0, v1, v2}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    invoke-interface {p2, v0}, LJ3/t;->c(LJ3/b;)V

    .line 196
    .line 197
    .line 198
    :goto_1
    sget p2, Le/e;->z:I

    .line 199
    .line 200
    invoke-virtual {p1, p2}, LJ4/a;->w(I)V

    .line 201
    .line 202
    .line 203
    iget-object p2, p0, LN0/j;->e:Ly2/j;

    .line 204
    .line 205
    sget-object v0, Ly2/k;->AboutLicense:Ly2/k;

    .line 206
    .line 207
    invoke-interface {p2, p3, v0}, Ly2/j;->b(Landroid/content/Context;Ly2/k;)Landroid/content/Intent;

    .line 208
    .line 209
    .line 210
    move-result-object p2

    .line 211
    if-eqz p2, :cond_5

    .line 212
    .line 213
    sget-object p3, LK4/c;->Activity:LK4/c;

    .line 214
    .line 215
    new-instance v0, LN0/j$e;

    .line 216
    .line 217
    invoke-direct {v0, p2}, LN0/j$e;-><init>(Landroid/content/Intent;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {p1, p3, v0}, LJ4/a;->q(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 221
    .line 222
    .line 223
    :cond_5
    return-void
.end method

.method public final x(LJ4/a;Lcom/adguard/android/storage/PromoNotification;LL0/a;Landroid/content/Context;)V
    .locals 3

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    invoke-virtual {p3}, LL0/a;->a()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    const/4 v1, 0x0

    .line 16
    if-eqz p3, :cond_1

    .line 17
    .line 18
    invoke-virtual {p3}, LL0/a;->b()Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    if-eqz p3, :cond_1

    .line 23
    .line 24
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-lez v2, :cond_1

    .line 29
    .line 30
    move-object v1, p3

    .line 31
    :cond_1
    if-eqz v0, :cond_2

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 36
    .line 37
    .line 38
    move-result p3

    .line 39
    invoke-virtual {p0, p1, p2, p4, p3}, LN0/j;->y(LJ4/a;Lcom/adguard/android/storage/PromoNotification;Landroid/content/Context;I)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_2
    invoke-virtual {p0, p1, p2, p4}, LN0/j;->z(LJ4/a;Lcom/adguard/android/storage/PromoNotification;Landroid/content/Context;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final y(LJ4/a;Lcom/adguard/android/storage/PromoNotification;Landroid/content/Context;I)V
    .locals 3

    .line 1
    sget v0, Le/e;->z:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, LJ4/a;->w(I)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN0/j;->e:Ly2/j;

    .line 7
    .line 8
    sget-object v1, Ly2/k;->Promo:Ly2/k;

    .line 9
    .line 10
    invoke-interface {v0, p3, v1}, Ly2/j;->b(Landroid/content/Context;Ly2/k;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    sget-object v1, LK4/c;->Activity:LK4/c;

    .line 17
    .line 18
    new-instance v2, LN0/j$f;

    .line 19
    .line 20
    invoke-direct {v2, v0}, LN0/j$f;-><init>(Landroid/content/Intent;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v1, v2}, LJ4/a;->q(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    sget-object v0, LN0/j$c;->a:[I

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    aget p2, v0, p2

    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    if-eq p2, v0, :cond_5

    .line 36
    .line 37
    const/4 v0, 0x2

    .line 38
    const-string v1, "getString(...)"

    .line 39
    .line 40
    if-eq p2, v0, :cond_4

    .line 41
    .line 42
    const/4 v0, 0x3

    .line 43
    if-eq p2, v0, :cond_3

    .line 44
    .line 45
    const/4 v0, 0x4

    .line 46
    if-eq p2, v0, :cond_2

    .line 47
    .line 48
    const/4 v0, 0x5

    .line 49
    if-eq p2, v0, :cond_1

    .line 50
    .line 51
    goto/16 :goto_0

    .line 52
    .line 53
    :cond_1
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    sget v0, Le/l;->nt:I

    .line 58
    .line 59
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    sget p2, Le/l;->mt:I

    .line 67
    .line 68
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object p4

    .line 72
    filled-new-array {p4}, [Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p4

    .line 76
    invoke-virtual {p3, p2, p4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-static {p2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, p2}, Li5/c;->h(Ljava/lang/CharSequence;)V

    .line 84
    .line 85
    .line 86
    iget-object p1, p0, LN0/j;->d:LJ3/t;

    .line 87
    .line 88
    new-instance p2, LJ3/b;

    .line 89
    .line 90
    sget-object p3, Lz/d;->NotificationTrialAvailableTenDays:Lz/d;

    .line 91
    .line 92
    invoke-virtual {p3}, Lz/d;->getTitle()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p3

    .line 96
    sget-object p4, Lz/e;->Background:Lz/e;

    .line 97
    .line 98
    invoke-virtual {p4}, Lz/e;->getTitle()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p4

    .line 102
    invoke-direct {p2, p3, p4}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-interface {p1, p2}, LJ3/t;->c(LJ3/b;)V

    .line 106
    .line 107
    .line 108
    goto/16 :goto_0

    .line 109
    .line 110
    :cond_2
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    sget v0, Le/l;->ht:I

    .line 115
    .line 116
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    sget p2, Le/l;->gt:I

    .line 124
    .line 125
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 126
    .line 127
    .line 128
    move-result-object p4

    .line 129
    filled-new-array {p4}, [Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p4

    .line 133
    invoke-virtual {p3, p2, p4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    invoke-static {p2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1, p2}, Li5/c;->h(Ljava/lang/CharSequence;)V

    .line 141
    .line 142
    .line 143
    iget-object p1, p0, LN0/j;->d:LJ3/t;

    .line 144
    .line 145
    new-instance p2, LJ3/b;

    .line 146
    .line 147
    sget-object p3, Lz/d;->NotificationTrialAvailableEightDays:Lz/d;

    .line 148
    .line 149
    invoke-virtual {p3}, Lz/d;->getTitle()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p3

    .line 153
    sget-object p4, Lz/e;->Background:Lz/e;

    .line 154
    .line 155
    invoke-virtual {p4}, Lz/e;->getTitle()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p4

    .line 159
    invoke-direct {p2, p3, p4}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-interface {p1, p2}, LJ3/t;->c(LJ3/b;)V

    .line 163
    .line 164
    .line 165
    goto/16 :goto_0

    .line 166
    .line 167
    :cond_3
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 168
    .line 169
    .line 170
    move-result-object p2

    .line 171
    sget v0, Le/l;->kt:I

    .line 172
    .line 173
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    sget p2, Le/l;->jt:I

    .line 181
    .line 182
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 183
    .line 184
    .line 185
    move-result-object p4

    .line 186
    filled-new-array {p4}, [Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object p4

    .line 190
    invoke-virtual {p3, p2, p4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object p2

    .line 194
    invoke-static {p2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p1, p2}, Li5/c;->h(Ljava/lang/CharSequence;)V

    .line 198
    .line 199
    .line 200
    iget-object p1, p0, LN0/j;->d:LJ3/t;

    .line 201
    .line 202
    new-instance p2, LJ3/b;

    .line 203
    .line 204
    sget-object p3, Lz/d;->NotificationTrialAvailableFiveDays:Lz/d;

    .line 205
    .line 206
    invoke-virtual {p3}, Lz/d;->getTitle()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object p3

    .line 210
    sget-object p4, Lz/e;->Background:Lz/e;

    .line 211
    .line 212
    invoke-virtual {p4}, Lz/e;->getTitle()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object p4

    .line 216
    invoke-direct {p2, p3, p4}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    invoke-interface {p1, p2}, LJ3/t;->c(LJ3/b;)V

    .line 220
    .line 221
    .line 222
    goto :goto_0

    .line 223
    :cond_4
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 224
    .line 225
    .line 226
    move-result-object p2

    .line 227
    sget v0, Le/l;->pt:I

    .line 228
    .line 229
    invoke-virtual {p2, v0}, Li5/c;->g(I)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    sget p2, Le/l;->ot:I

    .line 237
    .line 238
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 239
    .line 240
    .line 241
    move-result-object p4

    .line 242
    filled-new-array {p4}, [Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object p4

    .line 246
    invoke-virtual {p3, p2, p4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p2

    .line 250
    invoke-static {p2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {p1, p2}, Li5/c;->h(Ljava/lang/CharSequence;)V

    .line 254
    .line 255
    .line 256
    iget-object p1, p0, LN0/j;->d:LJ3/t;

    .line 257
    .line 258
    new-instance p2, LJ3/b;

    .line 259
    .line 260
    sget-object p3, Lz/d;->NotificationTrialAvailableTwoDays:Lz/d;

    .line 261
    .line 262
    invoke-virtual {p3}, Lz/d;->getTitle()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object p3

    .line 266
    sget-object p4, Lz/e;->Background:Lz/e;

    .line 267
    .line 268
    invoke-virtual {p4}, Lz/e;->getTitle()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object p4

    .line 272
    invoke-direct {p2, p3, p4}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    invoke-interface {p1, p2}, LJ3/t;->c(LJ3/b;)V

    .line 276
    .line 277
    .line 278
    goto :goto_0

    .line 279
    :cond_5
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 280
    .line 281
    .line 282
    move-result-object p2

    .line 283
    sget v0, Le/j;->j:I

    .line 284
    .line 285
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    const/4 v2, 0x0

    .line 294
    invoke-static {p3, v0, p4, v2, v1}, Ly3/k;->c(Landroid/content/Context;III[Ljava/lang/Object;)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object p3

    .line 298
    invoke-virtual {p2, p3}, Li5/c;->h(Ljava/lang/CharSequence;)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 302
    .line 303
    .line 304
    move-result-object p1

    .line 305
    sget p2, Le/l;->lt:I

    .line 306
    .line 307
    invoke-virtual {p1, p2}, Li5/c;->g(I)V

    .line 308
    .line 309
    .line 310
    iget-object p1, p0, LN0/j;->d:LJ3/t;

    .line 311
    .line 312
    new-instance p2, LJ3/b;

    .line 313
    .line 314
    sget-object p3, Lz/d;->NotificationTrialAvailableOneDay:Lz/d;

    .line 315
    .line 316
    invoke-virtual {p3}, Lz/d;->getTitle()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object p3

    .line 320
    sget-object p4, Lz/e;->Background:Lz/e;

    .line 321
    .line 322
    invoke-virtual {p4}, Lz/e;->getTitle()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object p4

    .line 326
    invoke-direct {p2, p3, p4}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    invoke-interface {p1, p2}, LJ3/t;->c(LJ3/b;)V

    .line 330
    .line 331
    .line 332
    :goto_0
    return-void
.end method

.method public final z(LJ4/a;Lcom/adguard/android/storage/PromoNotification;Landroid/content/Context;)V
    .locals 2

    .line 1
    sget v0, Le/e;->z:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, LJ4/a;->w(I)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN0/j;->e:Ly2/j;

    .line 7
    .line 8
    sget-object v1, Ly2/k;->Promo:Ly2/k;

    .line 9
    .line 10
    invoke-interface {v0, p3, v1}, Ly2/j;->b(Landroid/content/Context;Ly2/k;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    if-eqz p3, :cond_0

    .line 15
    .line 16
    sget-object v0, LK4/c;->Activity:LK4/c;

    .line 17
    .line 18
    new-instance v1, LN0/j$g;

    .line 19
    .line 20
    invoke-direct {v1, p3}, LN0/j$g;-><init>(Landroid/content/Intent;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0, v1}, LJ4/a;->q(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    sget-object p3, LN0/j$c;->a:[I

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    aget p2, p3, p2

    .line 33
    .line 34
    const/4 p3, 0x1

    .line 35
    if-eq p2, p3, :cond_5

    .line 36
    .line 37
    const/4 p3, 0x2

    .line 38
    if-eq p2, p3, :cond_4

    .line 39
    .line 40
    const/4 p3, 0x3

    .line 41
    if-eq p2, p3, :cond_3

    .line 42
    .line 43
    const/4 p3, 0x4

    .line 44
    if-eq p2, p3, :cond_2

    .line 45
    .line 46
    const/4 p3, 0x5

    .line 47
    if-eq p2, p3, :cond_1

    .line 48
    .line 49
    goto/16 :goto_0

    .line 50
    .line 51
    :cond_1
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    sget p3, Le/l;->xt:I

    .line 56
    .line 57
    invoke-virtual {p2, p3}, Li5/c;->g(I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    sget p2, Le/l;->wt:I

    .line 65
    .line 66
    invoke-virtual {p1, p2}, Li5/c;->g(I)V

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, LN0/j;->d:LJ3/t;

    .line 70
    .line 71
    new-instance p2, LJ3/b;

    .line 72
    .line 73
    sget-object p3, Lz/d;->NotificationTrialUnavailableTenDays:Lz/d;

    .line 74
    .line 75
    invoke-virtual {p3}, Lz/d;->getTitle()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p3

    .line 79
    sget-object v0, Lz/e;->Background:Lz/e;

    .line 80
    .line 81
    invoke-virtual {v0}, Lz/e;->getTitle()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-direct {p2, p3, v0}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-interface {p1, p2}, LJ3/t;->c(LJ3/b;)V

    .line 89
    .line 90
    .line 91
    goto/16 :goto_0

    .line 92
    .line 93
    :cond_2
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    sget p3, Le/l;->rt:I

    .line 98
    .line 99
    invoke-virtual {p2, p3}, Li5/c;->g(I)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    sget p2, Le/l;->qt:I

    .line 107
    .line 108
    invoke-virtual {p1, p2}, Li5/c;->g(I)V

    .line 109
    .line 110
    .line 111
    iget-object p1, p0, LN0/j;->d:LJ3/t;

    .line 112
    .line 113
    new-instance p2, LJ3/b;

    .line 114
    .line 115
    sget-object p3, Lz/d;->NotificationTrialUnavailableEightDays:Lz/d;

    .line 116
    .line 117
    invoke-virtual {p3}, Lz/d;->getTitle()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p3

    .line 121
    sget-object v0, Lz/e;->Background:Lz/e;

    .line 122
    .line 123
    invoke-virtual {v0}, Lz/e;->getTitle()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-direct {p2, p3, v0}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-interface {p1, p2}, LJ3/t;->c(LJ3/b;)V

    .line 131
    .line 132
    .line 133
    goto/16 :goto_0

    .line 134
    .line 135
    :cond_3
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    sget p3, Le/l;->tt:I

    .line 140
    .line 141
    invoke-virtual {p2, p3}, Li5/c;->g(I)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    sget p2, Le/l;->st:I

    .line 149
    .line 150
    invoke-virtual {p1, p2}, Li5/c;->g(I)V

    .line 151
    .line 152
    .line 153
    iget-object p1, p0, LN0/j;->d:LJ3/t;

    .line 154
    .line 155
    new-instance p2, LJ3/b;

    .line 156
    .line 157
    sget-object p3, Lz/d;->NotificationTrialUnavailableFiveDays:Lz/d;

    .line 158
    .line 159
    invoke-virtual {p3}, Lz/d;->getTitle()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p3

    .line 163
    sget-object v0, Lz/e;->Background:Lz/e;

    .line 164
    .line 165
    invoke-virtual {v0}, Lz/e;->getTitle()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-direct {p2, p3, v0}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-interface {p1, p2}, LJ3/t;->c(LJ3/b;)V

    .line 173
    .line 174
    .line 175
    goto :goto_0

    .line 176
    :cond_4
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 177
    .line 178
    .line 179
    move-result-object p2

    .line 180
    sget p3, Le/l;->zt:I

    .line 181
    .line 182
    invoke-virtual {p2, p3}, Li5/c;->g(I)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    sget p2, Le/l;->yt:I

    .line 190
    .line 191
    invoke-virtual {p1, p2}, Li5/c;->g(I)V

    .line 192
    .line 193
    .line 194
    iget-object p1, p0, LN0/j;->d:LJ3/t;

    .line 195
    .line 196
    new-instance p2, LJ3/b;

    .line 197
    .line 198
    sget-object p3, Lz/d;->NotificationTrialUnavailableTwoDays:Lz/d;

    .line 199
    .line 200
    invoke-virtual {p3}, Lz/d;->getTitle()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p3

    .line 204
    sget-object v0, Lz/e;->Background:Lz/e;

    .line 205
    .line 206
    invoke-virtual {v0}, Lz/e;->getTitle()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-direct {p2, p3, v0}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    invoke-interface {p1, p2}, LJ3/t;->c(LJ3/b;)V

    .line 214
    .line 215
    .line 216
    goto :goto_0

    .line 217
    :cond_5
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 218
    .line 219
    .line 220
    move-result-object p2

    .line 221
    sget p3, Le/l;->vt:I

    .line 222
    .line 223
    invoke-virtual {p2, p3}, Li5/c;->g(I)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 227
    .line 228
    .line 229
    move-result-object p1

    .line 230
    sget p2, Le/l;->ut:I

    .line 231
    .line 232
    invoke-virtual {p1, p2}, Li5/c;->g(I)V

    .line 233
    .line 234
    .line 235
    iget-object p1, p0, LN0/j;->d:LJ3/t;

    .line 236
    .line 237
    new-instance p2, LJ3/b;

    .line 238
    .line 239
    sget-object p3, Lz/d;->NotificationTrialUnavailableOneDay:Lz/d;

    .line 240
    .line 241
    invoke-virtual {p3}, Lz/d;->getTitle()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p3

    .line 245
    sget-object v0, Lz/e;->Background:Lz/e;

    .line 246
    .line 247
    invoke-virtual {v0}, Lz/e;->getTitle()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    invoke-direct {p2, p3, v0}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    invoke-interface {p1, p2}, LJ3/t;->c(LJ3/b;)V

    .line 255
    .line 256
    .line 257
    :goto_0
    return-void
.end method
