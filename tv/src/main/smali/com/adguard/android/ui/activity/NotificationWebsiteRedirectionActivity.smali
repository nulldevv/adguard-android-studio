.class public final Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity;
.super LQ3/d;
.source "NotificationWebsiteRedirectionActivity.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u001a\u0010\u000e\u001a\u00020\t8\u0014X\u0094\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity;",
        "LQ3/d;",
        "<init>",
        "()V",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Lm6/E;",
        "k",
        "(Landroid/os/Bundle;)V",
        "LR1/f;",
        "q",
        "LR1/f;",
        "B",
        "()LR1/f;",
        "symbioticConfiguration",
        "Lq/b;",
        "r",
        "Lm6/g;",
        "A",
        "()Lq/b;",
        "appConflictManager",
        "s",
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
.field public static final s:Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity$a;

.field public static final t:LF2/a;


# instance fields
.field public final q:LR1/f;

.field public final r:Lm6/g;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity;->s:Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity$a;

    .line 8
    .line 9
    new-instance v0, LF2/a;

    .line 10
    .line 11
    sget-object v1, LF2/q;->a:LF2/q;

    .line 12
    .line 13
    const-class v2, Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity;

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
    sput-object v0, Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity;->t:LF2/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>()V
    .locals 7

    .line 1
    invoke-direct {p0}, LQ3/d;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v6, LR1/f;

    .line 5
    .line 6
    const/4 v4, 0x6

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    move-object v0, v6

    .line 12
    invoke-direct/range {v0 .. v5}, LR1/f;-><init>(ZZZILkotlin/jvm/internal/h;)V

    .line 13
    .line 14
    .line 15
    iput-object v6, p0, Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity;->q:LR1/f;

    .line 16
    .line 17
    sget-object v0, Ly2/d;->a:Ly2/d;

    .line 18
    .line 19
    new-instance v0, Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity$b;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity$b;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity;->r:Lm6/g;

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final A()Lq/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity;->r:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lq/b;

    .line 8
    .line 9
    return-object v0
.end method

.method public B()LR1/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity;->q:LR1/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public k(Landroid/os/Bundle;)V
    .locals 8

    .line 1
    invoke-super {p0, p1}, LQ3/d;->k(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const-string v0, "extra_package_name"

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringArrayExtra(Ljava/lang/String;)[Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity;->A()Lq/b;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0, p1}, Lq/b;->m1([Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string/jumbo v0, "url"

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    sget-object v0, Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity;->t:LF2/a;

    .line 37
    .line 38
    new-instance v1, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v2, "Redirecting user to the website "

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, LF2/a;->debug(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    sget-object v1, Lc4/f;->a:Lc4/f;

    .line 59
    .line 60
    const/16 v6, 0xc

    .line 61
    .line 62
    const/4 v7, 0x0

    .line 63
    const/4 v4, 0x0

    .line 64
    const/4 v5, 0x0

    .line 65
    move-object v2, p0

    .line 66
    move-object v3, p1

    .line 67
    invoke-static/range {v1 .. v7}, Lc4/f;->m(Lc4/f;Landroid/content/Context;Ljava/lang/String;Landroid/view/View;ZILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    const/4 p1, 0x0

    .line 72
    :goto_0
    if-nez p1, :cond_2

    .line 73
    .line 74
    sget-object p1, Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity;->t:LF2/a;

    .line 75
    .line 76
    const-string v0, "No url passed"

    .line 77
    .line 78
    invoke-virtual {p1, v0}, LF2/a;->debug(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    :cond_2
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public bridge synthetic z()LQ3/f;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity;->B()LR1/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
