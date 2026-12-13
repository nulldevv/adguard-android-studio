.class public final Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity;
.super LC1/g;
.source "SdnsSchemeSortingActivity.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0003R\u001b\u0010\r\u001a\u00020\u00088BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\u000b\u0010\u000cR\u001b\u0010\u0012\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\n\u001a\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity;",
        "LC1/g;",
        "<init>",
        "()V",
        "Lm6/E;",
        "J",
        "F",
        "I",
        "LU0/a;",
        "v",
        "Lm6/g;",
        "H",
        "()LU0/a;",
        "settingsManager",
        "LQ1/f;",
        "w",
        "G",
        "()LQ1/f;",
        "deepLinkHandler",
        "x",
        "a",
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
.field public static final x:Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity$a;

.field public static final y:LF2/a;


# instance fields
.field public final v:Lm6/g;

.field public final w:Lm6/g;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity;->x:Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity$a;

    .line 8
    .line 9
    new-instance v0, LF2/a;

    .line 10
    .line 11
    sget-object v1, LF2/q;->a:LF2/q;

    .line 12
    .line 13
    const-class v2, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity;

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
    sput-object v0, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity;->y:LF2/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const-string v0, "sdns-scheme-routing-activity"

    .line 2
    .line 3
    invoke-direct {p0, v0}, LC1/g;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ly2/d;->a:Ly2/d;

    .line 7
    .line 8
    new-instance v0, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity$b;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity$b;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity;->v:Lm6/g;

    .line 19
    .line 20
    new-instance v0, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity$c;

    .line 21
    .line 22
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity$c;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity;->w:Lm6/g;

    .line 30
    .line 31
    return-void
.end method

.method private final G()LQ1/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity;->w:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LQ1/f;

    .line 8
    .line 9
    return-object v0
.end method

.method private final H()LU0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity;->v:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LU0/a;

    .line 8
    .line 9
    return-object v0
.end method

.method private final J()V
    .locals 11

    .line 1
    sget-object v0, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity;->y:LF2/a;

    .line 2
    .line 3
    const-string v1, "Onboarding don\'t shown, navigate to splash activity"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LF2/a;->warn(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v2, Lc4/f;->a:Lc4/f;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 15
    .line 16
    .line 17
    move-result-object v7

    .line 18
    const/16 v9, 0x8

    .line 19
    .line 20
    const/4 v10, 0x0

    .line 21
    const-class v4, Lcom/adguard/android/ui/activity/SplashActivity;

    .line 22
    .line 23
    const/4 v5, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    const/high16 v8, 0x4000000

    .line 26
    .line 27
    move-object v3, p0

    .line 28
    invoke-static/range {v2 .. v10}, Lc4/f;->i(Lc4/f;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public F()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity;->I()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final I()V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object v4

    .line 9
    if-nez v4, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-direct {p0}, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity;->H()LU0/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, LU0/a;->e1()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    invoke-direct {p0}, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity;->J()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    invoke-virtual {v4}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string/jumbo v1, "toString(...)"

    .line 31
    .line 32
    .line 33
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v1, "sdns://"

    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    invoke-static {v0, v1, v2}, LV7/o;->I(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    invoke-direct {p0}, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity;->G()LQ1/f;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    new-instance v3, LQ1/c$d;

    .line 50
    .line 51
    invoke-direct {v3, v0}, LQ1/c$d;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const/high16 v5, 0x4000000

    .line 55
    .line 56
    sget-object v6, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity;->y:LF2/a;

    .line 57
    .line 58
    move-object v2, p0

    .line 59
    invoke-static/range {v1 .. v6}, LQ1/e;->a(LQ1/f;Landroid/content/Context;LQ1/c;Landroid/net/Uri;ILF2/n;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    sget-object v1, Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity;->y:LF2/a;

    .line 64
    .line 65
    new-instance v2, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string v3, "Unknown data type received via intent: "

    .line 71
    .line 72
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v1, v0}, LF2/a;->warn(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    :goto_0
    return-void
.end method
