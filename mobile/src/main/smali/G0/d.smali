.class public final LG0/d;
.super Ljava/lang/Object;
.source "PrivateDnsConflictNotificationPresenter.kt"

# interfaces
.implements Lw3/i;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "LG0/d;",
        "Lw3/i;",
        "LG0/c;",
        "notificationManager",
        "<init>",
        "(LG0/c;)V",
        "Lw3/c;",
        "conflict",
        "Le7/E;",
        "a",
        "(Lw3/c;)V",
        "dismiss",
        "()V",
        "LG0/c;",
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
.field public final a:LG0/c;


# direct methods
.method public constructor <init>(LG0/c;)V
    .locals 1

    .line 1
    const-string v0, "notificationManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LG0/d;->a:LG0/c;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a(Lw3/c;)V
    .locals 7

    .line 1
    const-string v0, "conflict"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lw3/c$c;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, LG0/d;->dismiss()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    instance-of v0, p1, Lw3/c$b;

    .line 15
    .line 16
    if-eqz v0, :cond_4

    .line 17
    .line 18
    check-cast p1, Lw3/c$b;

    .line 19
    .line 20
    invoke-virtual {p1}, Lw3/c$b;->b()Lw3/j;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    instance-of v0, p1, Lw3/j$c;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    sget p1, Le/l;->dt:I

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    instance-of v0, p1, Lw3/j$b;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    sget p1, Le/l;->ct:I

    .line 36
    .line 37
    :goto_0
    iget-object v0, p0, LG0/d;->a:LG0/c;

    .line 38
    .line 39
    sget-object v1, LG0/a;->Protection:LG0/a;

    .line 40
    .line 41
    sget-object v2, LG0/c$b;->b:LG0/c$b;

    .line 42
    .line 43
    new-instance v3, LG0/d$a;

    .line 44
    .line 45
    invoke-direct {v3, p1}, LG0/d$a;-><init>(I)V

    .line 46
    .line 47
    .line 48
    const/16 v5, 0x8

    .line 49
    .line 50
    const/4 v6, 0x0

    .line 51
    const/4 v4, 0x0

    .line 52
    invoke-static/range {v0 .. v6}, LS4/f$a;->c(LS4/f;LS4/c;LS4/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_2
    instance-of p1, p1, Lw3/j$a;

    .line 57
    .line 58
    if-eqz p1, :cond_3

    .line 59
    .line 60
    invoke-virtual {p0}, LG0/d;->dismiss()V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_3
    new-instance p1, Le7/l;

    .line 65
    .line 66
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 67
    .line 68
    .line 69
    throw p1

    .line 70
    :cond_4
    new-instance p1, Le7/l;

    .line 71
    .line 72
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 73
    .line 74
    .line 75
    throw p1
.end method

.method public dismiss()V
    .locals 2

    .line 1
    iget-object v0, p0, LG0/d;->a:LG0/c;

    .line 2
    .line 3
    sget-object v1, LG0/c$b;->b:LG0/c$b;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LS4/b;->k(LS4/e;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
