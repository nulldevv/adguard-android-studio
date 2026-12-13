.class public final Lcom/adguard/android/ui/activity/YoutubeActivity$b;
.super Lkotlin/jvm/internal/r;
.source "YoutubeActivity.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/activity/YoutubeActivity;->m0(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Z)Lkotlin/jvm/functions/Function2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "LJ4/a;",
        "Landroid/content/Context;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LJ4/a;",
        "Landroid/content/Context;",
        "context",
        "Le7/E;",
        "a",
        "(LJ4/a;Landroid/content/Context;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Lcom/adguard/android/ui/activity/YoutubeActivity;

.field public final synthetic k:Landroid/graphics/Bitmap;

.field public final synthetic l:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/activity/YoutubeActivity;Landroid/graphics/Bitmap;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/activity/YoutubeActivity$b;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/activity/YoutubeActivity$b;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/activity/YoutubeActivity$b;->j:Lcom/adguard/android/ui/activity/YoutubeActivity;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/activity/YoutubeActivity$b;->k:Landroid/graphics/Bitmap;

    .line 8
    .line 9
    iput p5, p0, Lcom/adguard/android/ui/activity/YoutubeActivity$b;->l:I

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(LJ4/a;Landroid/content/Context;)V
    .locals 3

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget v0, Le/e;->v3:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, LJ4/a;->w(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity$b;->e:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, LJ4/a;->p()Li5/c;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1, v0}, Li5/c;->h(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity$b;->i:Ljava/lang/String;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1}, LJ4/a;->j()Li5/c;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1, v0}, Li5/c;->h(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    new-instance v0, Landroidx/media/app/NotificationCompat$MediaStyle;

    .line 39
    .line 40
    invoke-direct {v0}, Landroidx/media/app/NotificationCompat$MediaStyle;-><init>()V

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, Lcom/adguard/android/ui/activity/YoutubeActivity$b;->j:Lcom/adguard/android/ui/activity/YoutubeActivity;

    .line 44
    .line 45
    invoke-static {v1}, Lcom/adguard/android/ui/activity/YoutubeActivity;->e0(Lcom/adguard/android/ui/activity/YoutubeActivity;)Landroid/support/v4/media/session/MediaSessionCompat;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    invoke-virtual {v1}, Landroid/support/v4/media/session/MediaSessionCompat;->d()Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    goto :goto_0

    .line 56
    :cond_2
    const/4 v1, 0x0

    .line 57
    :goto_0
    invoke-virtual {v0, v1}, Landroidx/media/app/NotificationCompat$MediaStyle;->setMediaSession(Landroid/support/v4/media/session/MediaSessionCompat$Token;)Landroidx/media/app/NotificationCompat$MediaStyle;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const/4 v1, 0x0

    .line 62
    const/4 v2, 0x1

    .line 63
    filled-new-array {v1, v2}, [I

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v0, v1}, Landroidx/media/app/NotificationCompat$MediaStyle;->setShowActionsInCompactView([I)Landroidx/media/app/NotificationCompat$MediaStyle;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {p1, v0}, LJ4/a;->x(Landroidx/core/app/NotificationCompat$Style;)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity$b;->k:Landroid/graphics/Bitmap;

    .line 75
    .line 76
    invoke-virtual {p1, v0}, LJ4/a;->u(Landroid/graphics/Bitmap;)V

    .line 77
    .line 78
    .line 79
    sget-object v0, LK4/c;->Activity:LK4/c;

    .line 80
    .line 81
    new-instance v1, Lcom/adguard/android/ui/activity/YoutubeActivity$b$a;

    .line 82
    .line 83
    invoke-direct {v1, p2}, Lcom/adguard/android/ui/activity/YoutubeActivity$b$a;-><init>(Landroid/content/Context;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v0, v1}, LJ4/a;->q(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 87
    .line 88
    .line 89
    sget-object p2, LK4/c;->BroadcastReceiver:LK4/c;

    .line 90
    .line 91
    new-instance v0, Lcom/adguard/android/ui/activity/YoutubeActivity$b$b;

    .line 92
    .line 93
    iget v1, p0, Lcom/adguard/android/ui/activity/YoutubeActivity$b;->l:I

    .line 94
    .line 95
    iget-object v2, p0, Lcom/adguard/android/ui/activity/YoutubeActivity$b;->j:Lcom/adguard/android/ui/activity/YoutubeActivity;

    .line 96
    .line 97
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/activity/YoutubeActivity$b$b;-><init>(ILcom/adguard/android/ui/activity/YoutubeActivity;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1, p2, v0}, LJ4/a;->e(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 101
    .line 102
    .line 103
    new-instance v0, Lcom/adguard/android/ui/activity/YoutubeActivity$b$c;

    .line 104
    .line 105
    iget-object v1, p0, Lcom/adguard/android/ui/activity/YoutubeActivity$b;->j:Lcom/adguard/android/ui/activity/YoutubeActivity;

    .line 106
    .line 107
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/YoutubeActivity$b$c;-><init>(Lcom/adguard/android/ui/activity/YoutubeActivity;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1, p2, v0}, LJ4/a;->e(LK4/c;Lkotlin/jvm/functions/Function2;)V

    .line 111
    .line 112
    .line 113
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LJ4/a;

    .line 2
    .line 3
    check-cast p2, Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/activity/YoutubeActivity$b;->a(LJ4/a;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Le7/E;->a:Le7/E;

    .line 9
    .line 10
    return-object p1
.end method
