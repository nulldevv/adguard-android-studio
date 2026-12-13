.class public final Ly2/e;
.super Ljava/lang/Object;
.source "DeepLinkDispatcher.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u001aA\u0010\u000c\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\r\"\u0018\u0010\u0011\u001a\u00020\u000e*\u00020\u00038BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Ly2/f;",
        "Landroid/content/Context;",
        "context",
        "Ly2/c;",
        "action",
        "Landroid/net/Uri;",
        "sourceUri",
        "",
        "flags",
        "LC3/n;",
        "log",
        "Le7/E;",
        "a",
        "(Ly2/f;Landroid/content/Context;Ly2/c;Landroid/net/Uri;ILC3/n;)V",
        "",
        "c",
        "(Ly2/c;)Ljava/lang/String;",
        "logName",
        "base_mobileRelease"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public static final a(Ly2/f;Landroid/content/Context;Ly2/c;Landroid/net/Uri;ILC3/n;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "action"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "log"

    .line 17
    .line 18
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p0, p1, p2, p3, p4}, Ly2/f;->a(Landroid/content/Context;Ly2/c;Landroid/net/Uri;I)Ly2/g;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    sget-object p1, Ly2/g$a;->a:Ly2/g$a;

    .line 26
    .line 27
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-nez p1, :cond_0

    .line 32
    .line 33
    sget-object p1, Ly2/g$b;->a:Ly2/g$b;

    .line 34
    .line 35
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_0

    .line 40
    .line 41
    invoke-static {p2}, Ly2/e;->c(Ly2/c;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    new-instance p1, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string p2, "Deep-link action is unsupported by the current product flavor: "

    .line 51
    .line 52
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-interface {p5, p0}, LC3/n;->warn(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :cond_0
    return-void
.end method

.method public static synthetic b(Ly2/f;Landroid/content/Context;Ly2/c;Landroid/net/Uri;ILC3/n;ILjava/lang/Object;)V
    .locals 6

    .line 1
    and-int/lit8 p7, p6, 0x4

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    move-object v3, p3

    .line 7
    and-int/lit8 p3, p6, 0x8

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    const/high16 p4, 0x20000

    .line 12
    .line 13
    :cond_1
    move v4, p4

    .line 14
    move-object v0, p0

    .line 15
    move-object v1, p1

    .line 16
    move-object v2, p2

    .line 17
    move-object v5, p5

    .line 18
    invoke-static/range {v0 .. v5}, Ly2/e;->a(Ly2/f;Landroid/content/Context;Ly2/c;Landroid/net/Uri;ILC3/n;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static final c(Ly2/c;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Ly2/c$i;->a:Ly2/c$i;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-string p0, "open_apps_management"

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v0, Ly2/c$j;->a:Ly2/c$j;

    .line 13
    .line 14
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    const-string p0, "open_apps_operating_through_proxy"

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    instance-of v0, p0, Ly2/c$c;

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    const-string p0, "add_dns_server"

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    instance-of v0, p0, Ly2/c$d;

    .line 31
    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    const-string p0, "add_dns_server_stamp"

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_3
    instance-of v0, p0, Ly2/c$b;

    .line 38
    .line 39
    if-eqz v0, :cond_4

    .line 40
    .line 41
    const-string p0, "add_custom_filter"

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_4
    instance-of v0, p0, Ly2/c$f;

    .line 45
    .line 46
    if-eqz v0, :cond_5

    .line 47
    .line 48
    const-string p0, "apply_settings"

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_5
    sget-object v0, Ly2/c$l;->a:Ly2/c$l;

    .line 52
    .line 53
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_6

    .line 58
    .line 59
    const-string p0, "open_license"

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_6
    instance-of v0, p0, Ly2/c$a;

    .line 63
    .line 64
    if-eqz v0, :cond_7

    .line 65
    .line 66
    const-string p0, "activate_license"

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_7
    instance-of v0, p0, Ly2/c$g;

    .line 70
    .line 71
    if-eqz v0, :cond_8

    .line 72
    .line 73
    const-string p0, "check_activation"

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_8
    sget-object v0, Ly2/c$k;->a:Ly2/c$k;

    .line 77
    .line 78
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_9

    .line 83
    .line 84
    const-string p0, "open_firewall_quick_actions"

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_9
    instance-of v0, p0, Ly2/c$e;

    .line 88
    .line 89
    if-eqz v0, :cond_a

    .line 90
    .line 91
    const-string p0, "add_extension"

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_a
    instance-of p0, p0, Ly2/c$h;

    .line 95
    .line 96
    if-eqz p0, :cond_b

    .line 97
    .line 98
    const-string p0, "import_settings"

    .line 99
    .line 100
    :goto_0
    return-object p0

    .line 101
    :cond_b
    new-instance p0, Le7/l;

    .line 102
    .line 103
    invoke-direct {p0}, Le7/l;-><init>()V

    .line 104
    .line 105
    .line 106
    throw p0
.end method
