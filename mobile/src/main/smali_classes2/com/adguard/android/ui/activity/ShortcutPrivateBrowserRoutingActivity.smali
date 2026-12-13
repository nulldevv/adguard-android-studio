.class public final Lcom/adguard/android/ui/activity/ShortcutPrivateBrowserRoutingActivity;
.super LN1/t;
.source "ShortcutPrivateBrowserRoutingActivity.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0003R\u001a\u0010\u000b\u001a\u00020\u00068\u0014X\u0094\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/adguard/android/ui/activity/ShortcutPrivateBrowserRoutingActivity;",
        "LN1/t;",
        "<init>",
        "()V",
        "Le7/E;",
        "N",
        "LC2/g;",
        "v",
        "LC2/g;",
        "O",
        "()LC2/g;",
        "symbioticConfiguration",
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
.field public final v:LC2/g;


# direct methods
.method public constructor <init>()V
    .locals 7

    .line 1
    const-string v0, "shortcut-private-browser-routing-activity"

    .line 2
    .line 3
    invoke-direct {p0, v0}, LN1/t;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LC2/g;

    .line 7
    .line 8
    const/4 v5, 0x6

    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    move-object v1, v0

    .line 14
    invoke-direct/range {v1 .. v6}, LC2/g;-><init>(ZZZILkotlin/jvm/internal/h;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/adguard/android/ui/activity/ShortcutPrivateBrowserRoutingActivity;->v:LC2/g;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public bridge synthetic G()LT4/f;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/ShortcutPrivateBrowserRoutingActivity;->O()LC2/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public N()V
    .locals 9

    .line 1
    sget-object v0, Lg5/k;->a:Lg5/k;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    move-object v3, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object v3, v2

    .line 17
    :goto_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    move-object v5, v1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move-object v5, v2

    .line 34
    :goto_1
    const/16 v7, 0x20

    .line 35
    .line 36
    const/4 v8, 0x0

    .line 37
    const-class v2, Lcom/adguard/android/ui/activity/ShortcutPrivateBrowserActivity;

    .line 38
    .line 39
    const/4 v6, 0x0

    .line 40
    move-object v1, p0

    .line 41
    invoke-static/range {v0 .. v8}, Lg5/k;->x(Lg5/k;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/app/Activity;->finishAndRemoveTask()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public O()LC2/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/ShortcutPrivateBrowserRoutingActivity;->v:LC2/g;

    .line 2
    .line 3
    return-object v0
.end method
