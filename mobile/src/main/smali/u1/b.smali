.class public final Lu1/b;
.super Landroid/content/BroadcastReceiver;
.source "FirewallNotificationReceiver.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lu1/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J#\u0010\r\u001a\u00020\u000c2\u0008\u0010\t\u001a\u0004\u0018\u00010\u00082\u0008\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0016"
    }
    d2 = {
        "Lu1/b;",
        "Landroid/content/BroadcastReceiver;",
        "LH/x;",
        "firewallManager",
        "Lm3/N;",
        "threading",
        "<init>",
        "(LH/x;Lm3/N;)V",
        "Landroid/content/Context;",
        "context",
        "Landroid/content/Intent;",
        "intent",
        "Le7/E;",
        "onReceive",
        "(Landroid/content/Context;Landroid/content/Intent;)V",
        "a",
        "LH/x;",
        "Lm3/L;",
        "b",
        "Lm3/L;",
        "executor",
        "c",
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
.field public static final c:Lu1/b$a;

.field public static final d:LC3/n;


# instance fields
.field public final a:LH/x;

.field public final b:Lm3/L;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lu1/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lu1/b$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lu1/b;->c:Lu1/b$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, Lu1/b;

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
    sput-object v0, Lu1/b;->d:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(LH/x;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "firewallManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "threading"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lu1/b;->a:LH/x;

    .line 15
    .line 16
    const-string p1, "firewall-notification-receiver"

    .line 17
    .line 18
    invoke-interface {p2, p1}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lu1/b;->b:Lm3/L;

    .line 23
    .line 24
    return-void
.end method

.method public static final synthetic a(Lu1/b;)LH/x;
    .locals 0

    .line 1
    iget-object p0, p0, Lu1/b;->a:LH/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b()LC3/n;
    .locals 1

    .line 1
    sget-object v0, Lu1/b;->d:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_5

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_5

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const v1, -0x22a6ada5

    .line 17
    .line 18
    .line 19
    if-eq v0, v1, :cond_3

    .line 20
    .line 21
    const v1, 0x378507ba

    .line 22
    .line 23
    .line 24
    if-eq v0, v1, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const-string v0, "Mute app"

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    iget-object p1, p0, Lu1/b;->b:Lm3/L;

    .line 37
    .line 38
    new-instance v0, Lu1/b$c;

    .line 39
    .line 40
    invoke-direct {v0, p2, p0}, Lu1/b$c;-><init>(Landroid/content/Intent;Lu1/b;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p1, v0}, Lm3/P;->d(Lt7/a;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    const-string v0, "Allow app temporary"

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-nez p1, :cond_4

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_4
    iget-object p1, p0, Lu1/b;->b:Lm3/L;

    .line 57
    .line 58
    new-instance v0, Lu1/b$b;

    .line 59
    .line 60
    invoke-direct {v0, p2, p0}, Lu1/b$b;-><init>(Landroid/content/Intent;Lu1/b;)V

    .line 61
    .line 62
    .line 63
    invoke-interface {p1, v0}, Lm3/P;->d(Lt7/a;)V

    .line 64
    .line 65
    .line 66
    :cond_5
    :goto_0
    return-void
.end method
