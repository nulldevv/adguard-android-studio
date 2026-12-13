.class public final LT0/g$n0;
.super Lkotlin/jvm/internal/r;
.source "ProtectionManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LT0/g;->Q0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lo3/i;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lo3/i;",
        "it",
        "Le7/E;",
        "a",
        "(Lo3/i;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LT0/g;


# direct methods
.method public constructor <init>(LT0/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LT0/g$n0;->e:LT0/g;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Lo3/i;)V
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, LG5/e;->n:LG5/e;

    .line 7
    .line 8
    invoke-virtual {p1}, LG5/e;->J()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-static {}, LT0/g;->v()LC3/a;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v0, "Third-party VPN network interface is still up, let\'s try the auto-recovering a little bit later"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, LC3/a;->debug(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, LT0/g$n0;->e:LT0/g;

    .line 24
    .line 25
    invoke-static {p1}, LT0/g;->y(LT0/g;)LY0/c;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {v0}, LY0/c;->h1()J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    invoke-static {p1, v0, v1}, LT0/g;->T(LT0/g;J)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    sget-object p1, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 38
    .line 39
    iget-object v0, p0, LT0/g$n0;->e:LT0/g;

    .line 40
    .line 41
    invoke-static {v0}, LT0/g;->p(LT0/g;)Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p1, v0}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->o(Landroid/content/Context;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    invoke-static {}, LT0/g;->v()LC3/a;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const-string v0, "No active third-party VPN network interface detected, let\'s recover the protection"

    .line 56
    .line 57
    invoke-virtual {p1, v0}, LC3/a;->debug(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, LT0/g$n0;->e:LT0/g;

    .line 61
    .line 62
    const/4 v0, 0x1

    .line 63
    const/4 v1, 0x0

    .line 64
    invoke-static {p1, v1, v0, v1}, LT0/h$a;->a(LT0/h;LC5/c;ILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    invoke-static {}, LT0/g;->v()LC3/a;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    const-string v0, "VPN Service cannot be prepared, looks like VPN profile has been removed"

    .line 73
    .line 74
    invoke-virtual {p1, v0}, LC3/a;->debug(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, LT0/g$n0;->e:LT0/g;

    .line 78
    .line 79
    sget-object v0, LT0/i$b;->VpnProfileRemoved:LT0/i$b;

    .line 80
    .line 81
    invoke-static {p1, v0}, LT0/g;->e(LT0/g;LT0/i$b;)V

    .line 82
    .line 83
    .line 84
    :goto_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lo3/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LT0/g$n0;->a(Lo3/i;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
