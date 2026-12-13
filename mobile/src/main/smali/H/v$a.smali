.class public final LH/v$a;
.super Ljava/lang/Object;
.source "FirewallStrategies.kt"

# interfaces
.implements LX3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX3/a<",
        "LH/v;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0006\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ/\u0010\u0011\u001a\u00028\u0000\"\u000e\u0008\u0000\u0010\u000e*\u0008\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "LH/v$a;",
        "LX3/a;",
        "LH/v;",
        "<init>",
        "()V",
        "Lc4/a;",
        "view",
        "d",
        "(Lc4/a;)LH/v;",
        "strategy",
        "",
        "f",
        "(LH/v;)Ljava/lang/String;",
        "",
        "E",
        "name",
        "default",
        "e",
        "(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, LH/v$a;-><init>()V

    return-void
.end method

.method public static final synthetic b(LH/v$a;Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LH/v$a;->e(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(LH/v$a;LH/v;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LH/v$a;->f(LH/v;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public bridge synthetic a(Lc4/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LH/v$a;->d(Lc4/a;)LH/v;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public d(Lc4/a;)LH/v;
    .locals 2

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p1}, Lc4/a;->i()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    invoke-static {v0}, Lf7/q;->n0(Ljava/util/List;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/lang/String;

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, LH/v$a$a;

    .line 23
    .line 24
    invoke-direct {v1, v0}, LH/v$a$a;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p1, v0, v1}, Lc4/a;->k(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, LH/v;

    .line 32
    .line 33
    if-nez p1, :cond_1

    .line 34
    .line 35
    new-instance p1, LH/i;

    .line 36
    .line 37
    sget-object v0, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->None:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 38
    .line 39
    invoke-direct {p1, v0}, LH/i;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-object p1

    .line 43
    :cond_2
    :goto_0
    new-instance p1, LH/i;

    .line 44
    .line 45
    sget-object v0, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->None:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 46
    .line 47
    invoke-direct {p1, v0}, LH/i;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    .line 48
    .line 49
    .line 50
    return-object p1
.end method

.method public final e(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Enum<",
            "TE;>;>(",
            "Ljava/lang/String;",
            "TE;)TE;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "null cannot be cast to non-null type java.lang.Class<E of com.adguard.android.management.firewall.FirewallAllowingStrategy.Companion.parseEnumOrDefault>"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :try_start_0
    invoke-static {v0, p1}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    move-object p2, p1

    .line 18
    :catch_0
    return-object p2
.end method

.method public final f(LH/v;)Ljava/lang/String;
    .locals 1

    .line 1
    instance-of v0, p1, LH/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string p1, "allowedGloballyOnWifi"

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    instance-of v0, p1, LH/j;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    const-string p1, "allowedGloballyOnWifiWhenScreenIsOff"

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    instance-of v0, p1, LH/f;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    const-string p1, "allowedGloballyOnCellular"

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    instance-of v0, p1, LH/g;

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    const-string p1, "allowedGloballyOnCellularWhenScreenIsOff"

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_3
    instance-of v0, p1, LH/d;

    .line 30
    .line 31
    if-eqz v0, :cond_4

    .line 32
    .line 33
    const-string p1, "allowedByAppRuleOnWifi"

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_4
    instance-of v0, p1, LH/e;

    .line 37
    .line 38
    if-eqz v0, :cond_5

    .line 39
    .line 40
    const-string p1, "allowedByAppRuleOnWifiWhenScreenIsOff"

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_5
    instance-of v0, p1, LH/a;

    .line 44
    .line 45
    if-eqz v0, :cond_6

    .line 46
    .line 47
    const-string p1, "allowedByAppRuleOnCellular"

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_6
    instance-of v0, p1, LH/b;

    .line 51
    .line 52
    if-eqz v0, :cond_7

    .line 53
    .line 54
    const-string p1, "allowedByAppRuleOnCellularWhenScreenIsOff"

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_7
    instance-of v0, p1, LH/c;

    .line 58
    .line 59
    if-eqz v0, :cond_8

    .line 60
    .line 61
    const-string p1, "allowedByAppRuleOnRoaming"

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_8
    instance-of p1, p1, LH/h;

    .line 65
    .line 66
    if-eqz p1, :cond_9

    .line 67
    .line 68
    const-string p1, "allowedGloballyOnRoaming"

    .line 69
    .line 70
    :goto_0
    return-object p1

    .line 71
    :cond_9
    new-instance p1, Le7/l;

    .line 72
    .line 73
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 74
    .line 75
    .line 76
    throw p1
.end method
