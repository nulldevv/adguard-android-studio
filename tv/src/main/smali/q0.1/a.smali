.class public final Lq0/a;
.super Lq3/a;
.source "Adaptation_N87.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0014\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lq0/a;",
        "Lq3/a;",
        "Lq3/g;",
        "adapterFactory",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(Lq3/g;Landroid/content/Context;)V",
        "Lq3/b;",
        "a",
        "()Lq3/b;",
        "d",
        "Landroid/content/Context;",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final d:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lq3/g;Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "adapterFactory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Lq3/a;-><init>(Lq3/g;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lq0/a;->d:Landroid/content/Context;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public a()Lq3/b;
    .locals 3

    .line 1
    new-instance v0, Lr3/c$a;

    .line 2
    .line 3
    const-string v1, "base"

    .line 4
    .line 5
    iget-object v2, p0, Lq0/a;->d:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lr3/c$a;-><init>(Ljava/lang/String;Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lq3/a;->c()Lq3/g;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {v1, v0}, Lq3/g;->a(Lr3/c;)Lr3/b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lh3/d;

    .line 19
    .line 20
    const-string v2, "firewall_notification_rules"

    .line 21
    .line 22
    invoke-direct {v1, v2}, Lh3/d;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v1}, Lr3/b;->b(Lh3/c;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_0

    .line 30
    .line 31
    new-instance v0, Lq3/b$c;

    .line 32
    .line 33
    const-string v1, "Firewall notification rules haven\'t been removed"

    .line 34
    .line 35
    invoke-direct {v0, v1}, Lq3/b$c;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_0
    const/4 v2, 0x0

    .line 40
    invoke-interface {v0, v1, v2}, Lr3/b;->n(Lh3/c;Ljava/lang/Integer;)V

    .line 41
    .line 42
    .line 43
    sget-object v0, Lq3/b$a;->a:Lq3/b$a;

    .line 44
    .line 45
    return-object v0
.end method
