.class public final LV0/a;
.super Ljava/lang/Object;
.source "DnsProxyCreator.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003JW\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\r*\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J-\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ9\u0010%\u001a\u0008\u0012\u0004\u0012\u00020$0\u001b2\u0006\u0010\u001f\u001a\u00020\t2\u000c\u0010!\u001a\u0008\u0012\u0004\u0012\u00020 0\u001b2\u000c\u0010#\u001a\u0008\u0012\u0004\u0012\u00020 0\"H\u0002\u00a2\u0006\u0004\u0008%\u0010&J\u001d\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020 0\u001b2\u0006\u0010\u001f\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\'\u0010(J)\u0010+\u001a\u0004\u0018\u00010*2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u000c\u0010)\u001a\u0008\u0012\u0004\u0012\u00020 0\u001bH\u0002\u00a2\u0006\u0004\u0008+\u0010,J=\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010-\u001a\u00020\r2\u000c\u0010.\u001a\u0008\u0012\u0004\u0012\u00020 0\u001b2\u000c\u0010#\u001a\u0008\u0012\u0004\u0012\u00020 0\"H\u0002\u00a2\u0006\u0004\u00080\u00101JC\u00103\u001a\u0008\u0012\u0004\u0012\u00020$0\u001b2\u000c\u00102\u001a\u0008\u0012\u0004\u0012\u00020 0\u001b2\u0010\u0008\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001b2\u000c\u0010#\u001a\u0008\u0012\u0004\u0012\u00020 0\"H\u0002\u00a2\u0006\u0004\u00083\u00104J\u0019\u00105\u001a\u00020\r*\u0008\u0012\u0004\u0012\u00020 0\u001bH\u0002\u00a2\u0006\u0004\u00085\u00106J\u001f\u00107\u001a\u0008\u0012\u0004\u0012\u00020 0\u001b*\u0008\u0012\u0004\u0012\u00020 0\u001bH\u0002\u00a2\u0006\u0004\u00087\u00108J=\u0010<\u001a\u0008\u0012\u0004\u0012\u00020 0\u001b*\u0008\u0012\u0004\u0012\u00020 0\u001b2\u0006\u00109\u001a\u00020\r2\u0006\u0010:\u001a\u00020\r2\u000c\u0010;\u001a\u0008\u0012\u0004\u0012\u00020 0\u001bH\u0002\u00a2\u0006\u0004\u0008<\u0010=J\u0015\u0010?\u001a\u0004\u0018\u00010>*\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008?\u0010@R\u0014\u0010C\u001a\u00020A8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u0010B\u00a8\u0006D"
    }
    d2 = {
        "LV0/a;",
        "",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "",
        "port",
        "blockEchListenerPort",
        "Ly/c$e;",
        "paramsFromDnsFiltering",
        "LI0/c;",
        "outboundProxyConfig",
        "",
        "activeIPv6InterfaceExist",
        "LG/n;",
        "filteringLogManager",
        "Lc1/n;",
        "statisticsManager",
        "Lcom/adguard/android/storage/RoutingMode;",
        "routingMode",
        "Lcom/adguard/dnslibs/proxy/DnsProxy;",
        "c",
        "(Landroid/content/Context;IILy/c$e;LI0/c;ZLG/n;Lc1/n;Lcom/adguard/android/storage/RoutingMode;)Lcom/adguard/dnslibs/proxy/DnsProxy;",
        "m",
        "(LI0/c;)Z",
        "blockEch",
        "",
        "Lcom/adguard/dnslibs/proxy/ListenerSettings;",
        "g",
        "(IIZ)Ljava/util/List;",
        "params",
        "",
        "fallbackUpstreams",
        "Landroid/util/SparseArray;",
        "ids",
        "Lcom/adguard/dnslibs/proxy/UpstreamSettings;",
        "f",
        "(Ly/c$e;Ljava/util/List;Landroid/util/SparseArray;)Ljava/util/List;",
        "e",
        "(Ly/c$e;)Ljava/util/List;",
        "bootstrap",
        "Lcom/adguard/dnslibs/proxy/OutboundProxySettings;",
        "h",
        "(LI0/c;Ljava/util/List;)Lcom/adguard/dnslibs/proxy/OutboundProxySettings;",
        "needSetUpDns64",
        "upstreamsForDNS64",
        "Lcom/adguard/dnslibs/proxy/Dns64Settings;",
        "b",
        "(Ly/c$e;ZLjava/util/List;Landroid/util/SparseArray;)Lcom/adguard/dnslibs/proxy/Dns64Settings;",
        "upstreams",
        "i",
        "(Ljava/util/List;Ljava/util/List;Landroid/util/SparseArray;)Ljava/util/List;",
        "a",
        "(Ljava/util/List;)Z",
        "k",
        "(Ljava/util/List;)Ljava/util/List;",
        "activeIpv6InterfaceExist",
        "ipv6FilteringEnabled",
        "defaultIPv4Upstreams",
        "n",
        "(Ljava/util/List;ZZLjava/util/List;)Ljava/util/List;",
        "Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;",
        "l",
        "(LI0/c;)Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;",
        "LC3/n;",
        "LC3/n;",
        "log",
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
.field public static final a:LV0/a;

.field public static final b:LC3/n;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LV0/a;

    .line 2
    .line 3
    invoke-direct {v0}, LV0/a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LV0/a;->a:LV0/a;

    .line 7
    .line 8
    sget-object v0, LC3/q;->a:LC3/q;

    .line 9
    .line 10
    const-class v1, LV0/a;

    .line 11
    .line 12
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, LV0/a;->b:LC3/n;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final d(ZLy/c$e;Ljava/util/List;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ly/c$e;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ly/c$e;->y()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    :cond_0
    return-object p2
.end method

.method public static synthetic j(LV0/a;Ljava/util/List;Ljava/util/List;Landroid/util/SparseArray;ILjava/lang/Object;)Ljava/util/List;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, LV0/a;->i(Ljava/util/List;Ljava/util/List;Landroid/util/SparseArray;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method


# virtual methods
.method public final a(Ljava/util/List;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    move-object v3, v0

    .line 18
    check-cast v3, Ljava/lang/String;

    .line 19
    .line 20
    sget-object v4, LG5/e;->n:LG5/e;

    .line 21
    .line 22
    const/4 v5, 0x2

    .line 23
    invoke-static {v4, v3, v2, v5, v1}, LG5/f;->f(LG5/f;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    move-object v1, v0

    .line 30
    :cond_1
    if-nez v1, :cond_2

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    :cond_2
    return v2
.end method

.method public final b(Ly/c$e;ZLjava/util/List;Landroid/util/SparseArray;)Lcom/adguard/dnslibs/proxy/Dns64Settings;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly/c$e;",
            "Z",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/util/SparseArray<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/adguard/dnslibs/proxy/Dns64Settings;"
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    new-instance p2, Lcom/adguard/dnslibs/proxy/Dns64Settings;

    .line 6
    .line 7
    invoke-direct {p2}, Lcom/adguard/dnslibs/proxy/Dns64Settings;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object v0, LV0/a;->a:LV0/a;

    .line 11
    .line 12
    const/4 v4, 0x2

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    move-object v1, p3

    .line 16
    move-object v3, p4

    .line 17
    invoke-static/range {v0 .. v5}, LV0/a;->j(LV0/a;Ljava/util/List;Ljava/util/List;Landroid/util/SparseArray;ILjava/lang/Object;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    invoke-virtual {p2, p3}, Lcom/adguard/dnslibs/proxy/Dns64Settings;->setUpstreams(Ljava/util/List;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Ly/c$e;->E()J

    .line 25
    .line 26
    .line 27
    move-result-wide p3

    .line 28
    invoke-virtual {p2, p3, p4}, Lcom/adguard/dnslibs/proxy/Dns64Settings;->setWaitTimeMs(J)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Ly/c$e;->x()J

    .line 32
    .line 33
    .line 34
    move-result-wide p3

    .line 35
    invoke-virtual {p2, p3, p4}, Lcom/adguard/dnslibs/proxy/Dns64Settings;->setMaxTries(J)V

    .line 36
    .line 37
    .line 38
    return-object p2
.end method

.method public final c(Landroid/content/Context;IILy/c$e;LI0/c;ZLG/n;Lc1/n;Lcom/adguard/android/storage/RoutingMode;)Lcom/adguard/dnslibs/proxy/DnsProxy;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    move/from16 v4, p6

    .line 10
    .line 11
    move-object/from16 v5, p7

    .line 12
    .line 13
    move-object/from16 v6, p8

    .line 14
    .line 15
    move-object/from16 v7, p9

    .line 16
    .line 17
    const-string v8, "context"

    .line 18
    .line 19
    invoke-static {v1, v8}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v8, "paramsFromDnsFiltering"

    .line 23
    .line 24
    invoke-static {v2, v8}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v8, "filteringLogManager"

    .line 28
    .line 29
    invoke-static {v5, v8}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v8, "statisticsManager"

    .line 33
    .line 34
    invoke-static {v6, v8}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string v8, "routingMode"

    .line 38
    .line 39
    invoke-static {v7, v8}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    new-instance v8, Landroid/util/SparseArray;

    .line 43
    .line 44
    invoke-direct {v8}, Landroid/util/SparseArray;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v3}, LV0/a;->m(LI0/c;)Z

    .line 48
    .line 49
    .line 50
    move-result v9

    .line 51
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->j()Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v10

    .line 55
    invoke-virtual {v0, v10}, LV0/a;->k(Ljava/util/List;)Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v10

    .line 59
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->B()Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v11

    .line 63
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->A()Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v12

    .line 67
    sget-object v13, Lcom/adguard/android/storage/RoutingMode;->LocalVpn:Lcom/adguard/android/storage/RoutingMode;

    .line 68
    .line 69
    if-ne v7, v13, :cond_0

    .line 70
    .line 71
    move-object v12, v11

    .line 72
    :cond_0
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->D()Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    if-eqz v7, :cond_2

    .line 77
    .line 78
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    if-eqz v7, :cond_1

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_1
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->D()Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    goto :goto_1

    .line 90
    :cond_2
    :goto_0
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->b()Z

    .line 91
    .line 92
    .line 93
    move-result v7

    .line 94
    if-eqz v7, :cond_3

    .line 95
    .line 96
    invoke-static {v9, v2, v11}, LV0/a;->d(ZLy/c$e;Ljava/util/List;)Ljava/util/List;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    goto :goto_1

    .line 101
    :cond_3
    move-object v7, v11

    .line 102
    :goto_1
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->F()Z

    .line 103
    .line 104
    .line 105
    move-result v13

    .line 106
    invoke-virtual {v0, v7, v4, v13, v10}, LV0/a;->n(Ljava/util/List;ZZLjava/util/List;)Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->s()Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object v13

    .line 114
    if-eqz v13, :cond_5

    .line 115
    .line 116
    invoke-interface {v13}, Ljava/util/Collection;->isEmpty()Z

    .line 117
    .line 118
    .line 119
    move-result v13

    .line 120
    if-eqz v13, :cond_4

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_4
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->s()Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object v11

    .line 127
    goto :goto_3

    .line 128
    :cond_5
    :goto_2
    invoke-static {v9, v2, v11}, LV0/a;->d(ZLy/c$e;Ljava/util/List;)Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object v11

    .line 132
    :goto_3
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->F()Z

    .line 133
    .line 134
    .line 135
    move-result v13

    .line 136
    invoke-virtual {v0, v11, v4, v13, v10}, LV0/a;->n(Ljava/util/List;ZZLjava/util/List;)Ljava/util/List;

    .line 137
    .line 138
    .line 139
    move-result-object v11

    .line 140
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->g()Ljava/util/List;

    .line 141
    .line 142
    .line 143
    move-result-object v13

    .line 144
    if-eqz v13, :cond_7

    .line 145
    .line 146
    invoke-interface {v13}, Ljava/util/Collection;->isEmpty()Z

    .line 147
    .line 148
    .line 149
    move-result v13

    .line 150
    if-eqz v13, :cond_6

    .line 151
    .line 152
    goto :goto_4

    .line 153
    :cond_6
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->g()Ljava/util/List;

    .line 154
    .line 155
    .line 156
    move-result-object v13

    .line 157
    goto :goto_5

    .line 158
    :cond_7
    :goto_4
    invoke-static {v9, v2, v12}, LV0/a;->d(ZLy/c$e;Ljava/util/List;)Ljava/util/List;

    .line 159
    .line 160
    .line 161
    move-result-object v13

    .line 162
    :goto_5
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->F()Z

    .line 163
    .line 164
    .line 165
    move-result v14

    .line 166
    invoke-virtual {v0, v13, v4, v14, v10}, LV0/a;->n(Ljava/util/List;ZZLjava/util/List;)Ljava/util/List;

    .line 167
    .line 168
    .line 169
    move-result-object v10

    .line 170
    invoke-static {v9, v2, v12}, LV0/a;->d(ZLy/c$e;Ljava/util/List;)Ljava/util/List;

    .line 171
    .line 172
    .line 173
    move-result-object v9

    .line 174
    invoke-virtual {v0, v9}, LV0/a;->a(Ljava/util/List;)Z

    .line 175
    .line 176
    .line 177
    move-result v12

    .line 178
    const/16 v20, 0x0

    .line 179
    .line 180
    if-nez v12, :cond_a

    .line 181
    .line 182
    instance-of v12, v9, Ljava/util/Collection;

    .line 183
    .line 184
    if-eqz v12, :cond_8

    .line 185
    .line 186
    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    .line 187
    .line 188
    .line 189
    move-result v12

    .line 190
    if-eqz v12, :cond_8

    .line 191
    .line 192
    goto :goto_6

    .line 193
    :cond_8
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 194
    .line 195
    .line 196
    move-result-object v12

    .line 197
    :cond_9
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 198
    .line 199
    .line 200
    move-result v14

    .line 201
    if-eqz v14, :cond_a

    .line 202
    .line 203
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v14

    .line 207
    check-cast v14, Ljava/lang/String;

    .line 208
    .line 209
    const-string v15, "system://"

    .line 210
    .line 211
    invoke-static {v14, v15}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v14

    .line 215
    if-nez v14, :cond_9

    .line 216
    .line 217
    move/from16 v12, v20

    .line 218
    .line 219
    goto :goto_7

    .line 220
    :cond_a
    :goto_6
    const/4 v12, 0x1

    .line 221
    :goto_7
    const-string v14, "Name"

    .line 222
    .line 223
    const-string v15, "Value"

    .line 224
    .line 225
    filled-new-array {v14, v15}, [Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v14

    .line 229
    invoke-static {v14}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 230
    .line 231
    .line 232
    move-result-object v15

    .line 233
    new-instance v14, LV0/a$a;

    .line 234
    .line 235
    sget-object v13, LV0/a;->b:LC3/n;

    .line 236
    .line 237
    invoke-direct {v14, v13}, LV0/a$a;-><init>(Ljava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    new-instance v13, LV0/a$b;

    .line 241
    .line 242
    move-object v0, v14

    .line 243
    move-object v14, v13

    .line 244
    move-object v1, v15

    .line 245
    move-object v15, v7

    .line 246
    move-object/from16 v16, v11

    .line 247
    .line 248
    move-object/from16 v17, v10

    .line 249
    .line 250
    move-object/from16 v18, v9

    .line 251
    .line 252
    move/from16 v19, v12

    .line 253
    .line 254
    invoke-direct/range {v14 .. v19}, LV0/a$b;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V

    .line 255
    .line 256
    .line 257
    invoke-static {v1, v0, v13}, LU3/f;->a(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 258
    .line 259
    .line 260
    new-instance v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;

    .line 261
    .line 262
    invoke-direct {v0}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;-><init>()V

    .line 263
    .line 264
    .line 265
    sget-object v1, LV0/a;->a:LV0/a;

    .line 266
    .line 267
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->c()Z

    .line 268
    .line 269
    .line 270
    move-result v13

    .line 271
    move/from16 v14, p2

    .line 272
    .line 273
    move/from16 v15, p3

    .line 274
    .line 275
    invoke-virtual {v1, v14, v15, v13}, LV0/a;->g(IIZ)Ljava/util/List;

    .line 276
    .line 277
    .line 278
    move-result-object v13

    .line 279
    invoke-virtual {v0, v13}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setListeners(Ljava/util/List;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v1, v7, v10, v8}, LV0/a;->i(Ljava/util/List;Ljava/util/List;Landroid/util/SparseArray;)Ljava/util/List;

    .line 283
    .line 284
    .line 285
    move-result-object v7

    .line 286
    invoke-virtual {v0, v7}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setUpstreams(Ljava/util/List;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v1, v2, v11, v8}, LV0/a;->f(Ly/c$e;Ljava/util/List;Landroid/util/SparseArray;)Ljava/util/List;

    .line 290
    .line 291
    .line 292
    move-result-object v7

    .line 293
    invoke-virtual {v0, v7}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setFallbacks(Ljava/util/List;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v1, v2, v12, v9, v8}, LV0/a;->b(Ly/c$e;ZLjava/util/List;Landroid/util/SparseArray;)Lcom/adguard/dnslibs/proxy/Dns64Settings;

    .line 297
    .line 298
    .line 299
    move-result-object v7

    .line 300
    invoke-virtual {v0, v7}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setDns64(Lcom/adguard/dnslibs/proxy/Dns64Settings;)V

    .line 301
    .line 302
    .line 303
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->t()Ljava/util/List;

    .line 304
    .line 305
    .line 306
    move-result-object v7

    .line 307
    invoke-virtual {v0, v7}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setFilterParams(Ljava/util/List;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->a()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 311
    .line 312
    .line 313
    move-result-object v7

    .line 314
    invoke-virtual {v0, v7}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setAdblockRulesBlockingMode(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->w()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 318
    .line 319
    .line 320
    move-result-object v7

    .line 321
    invoke-virtual {v0, v7}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setHostsRulesBlockingMode(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v1, v2}, LV0/a;->e(Ly/c$e;)Ljava/util/List;

    .line 325
    .line 326
    .line 327
    move-result-object v7

    .line 328
    invoke-virtual {v0, v7}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setFallbackDomains(Ljava/util/List;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->k()Z

    .line 332
    .line 333
    .line 334
    move-result v7

    .line 335
    invoke-virtual {v0, v7}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setDetectSearchDomains(Z)V

    .line 336
    .line 337
    .line 338
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->e()Z

    .line 339
    .line 340
    .line 341
    move-result v7

    .line 342
    invoke-virtual {v0, v7}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setBlockIpv6(Z)V

    .line 343
    .line 344
    .line 345
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->F()Z

    .line 346
    .line 347
    .line 348
    move-result v7

    .line 349
    if-eqz v7, :cond_b

    .line 350
    .line 351
    if-eqz v4, :cond_b

    .line 352
    .line 353
    const/4 v13, 0x1

    .line 354
    goto :goto_8

    .line 355
    :cond_b
    move/from16 v13, v20

    .line 356
    .line 357
    :goto_8
    invoke-virtual {v0, v13}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setIpv6Available(Z)V

    .line 358
    .line 359
    .line 360
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->f()J

    .line 361
    .line 362
    .line 363
    move-result-wide v11

    .line 364
    invoke-virtual {v0, v11, v12}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setBlockedResponseTtlSecs(J)V

    .line 365
    .line 366
    .line 367
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->h()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v4

    .line 371
    invoke-virtual {v0, v4}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setCustomBlockingIpv4(Ljava/lang/String;)V

    .line 372
    .line 373
    .line 374
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->i()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v4

    .line 378
    invoke-virtual {v0, v4}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setCustomBlockingIpv6(Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->l()J

    .line 382
    .line 383
    .line 384
    move-result-wide v11

    .line 385
    invoke-virtual {v0, v11, v12}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setDnsCacheSize(J)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v1, v3, v10}, LV0/a;->h(LI0/c;Ljava/util/List;)Lcom/adguard/dnslibs/proxy/OutboundProxySettings;

    .line 389
    .line 390
    .line 391
    move-result-object v1

    .line 392
    invoke-virtual {v0, v1}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setOutboundProxy(Lcom/adguard/dnslibs/proxy/OutboundProxySettings;)V

    .line 393
    .line 394
    .line 395
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->c()Z

    .line 396
    .line 397
    .line 398
    move-result v1

    .line 399
    invoke-virtual {v0, v1}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setBlockEch(Z)V

    .line 400
    .line 401
    .line 402
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->C()Z

    .line 403
    .line 404
    .line 405
    move-result v1

    .line 406
    invoke-virtual {v0, v1}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setEnableHttp3(Z)V

    .line 407
    .line 408
    .line 409
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->p()Z

    .line 410
    .line 411
    .line 412
    move-result v1

    .line 413
    invoke-virtual {v0, v1}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setEnableServfailOnUpstreamsFailure(Z)V

    .line 414
    .line 415
    .line 416
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->m()Z

    .line 417
    .line 418
    .line 419
    move-result v1

    .line 420
    invoke-virtual {v0, v1}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setEnableFallbackOnUpstreamsFailure(Z)V

    .line 421
    .line 422
    .line 423
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->n()Z

    .line 424
    .line 425
    .line 426
    move-result v1

    .line 427
    invoke-virtual {v0, v1}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setEnableParallelUpstreamQueries(Z)V

    .line 428
    .line 429
    .line 430
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->z()J

    .line 431
    .line 432
    .line 433
    move-result-wide v3

    .line 434
    invoke-virtual {v0, v3, v4}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setUpstreamTimeoutMs(J)V

    .line 435
    .line 436
    .line 437
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->o()Z

    .line 438
    .line 439
    .line 440
    move-result v1

    .line 441
    invoke-virtual {v0, v1}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setEnablePostQuantumCryptography(Z)V

    .line 442
    .line 443
    .line 444
    invoke-virtual/range {p4 .. p4}, Ly/c$e;->d()Z

    .line 445
    .line 446
    .line 447
    move-result v1

    .line 448
    invoke-virtual {v0, v1}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->setBlockH3Alpn(Z)V

    .line 449
    .line 450
    .line 451
    new-instance v1, Lcom/adguard/dnslibs/proxy/DnsProxy;

    .line 452
    .line 453
    new-instance v2, LV0/b;

    .line 454
    .line 455
    invoke-direct {v2, v8, v5, v6}, LV0/b;-><init>(Landroid/util/SparseArray;LG/n;Lc1/n;)V

    .line 456
    .line 457
    .line 458
    move-object/from16 v3, p1

    .line 459
    .line 460
    invoke-direct {v1, v3, v0, v2}, Lcom/adguard/dnslibs/proxy/DnsProxy;-><init>(Landroid/content/Context;Lcom/adguard/dnslibs/proxy/DnsProxySettings;Lcom/adguard/dnslibs/proxy/DnsProxyEvents;)V

    .line 461
    .line 462
    .line 463
    return-object v1
.end method

.method public final e(Ly/c$e;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly/c$e;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ly/c$e;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p1}, Ly/c$e;->r()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    return-object p1
.end method

.method public final f(Ly/c$e;Ljava/util/List;Landroid/util/SparseArray;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly/c$e;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/util/SparseArray<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/UpstreamSettings;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ly/c$e;->q()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    const/4 v4, 0x2

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-object v1, p2

    .line 17
    move-object v3, p3

    .line 18
    invoke-static/range {v0 .. v5}, LV0/a;->j(LV0/a;Ljava/util/List;Ljava/util/List;Landroid/util/SparseArray;ILjava/lang/Object;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final g(IIZ)Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIZ)",
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/ListenerSettings;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/dnslibs/proxy/ListenerSettings;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/adguard/dnslibs/proxy/ListenerSettings;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;->TCP:Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setProtocol(Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;)V

    .line 9
    .line 10
    .line 11
    const-string v2, "127.0.0.1"

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setAddress(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setPort(I)V

    .line 17
    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-virtual {v0, v3}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setPersistent(Z)V

    .line 21
    .line 22
    .line 23
    const-wide/32 v4, 0x5265c00

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v4, v5}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setIdleTimeoutMs(J)V

    .line 27
    .line 28
    .line 29
    sget-object v6, Le7/E;->a:Le7/E;

    .line 30
    .line 31
    new-instance v6, Lcom/adguard/dnslibs/proxy/ListenerSettings;

    .line 32
    .line 33
    invoke-direct {v6}, Lcom/adguard/dnslibs/proxy/ListenerSettings;-><init>()V

    .line 34
    .line 35
    .line 36
    sget-object v7, Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;->UDP:Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;

    .line 37
    .line 38
    invoke-virtual {v6, v7}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setProtocol(Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v6, v2}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setAddress(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v6, p1}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setPort(I)V

    .line 45
    .line 46
    .line 47
    new-instance v8, Lcom/adguard/dnslibs/proxy/ListenerSettings;

    .line 48
    .line 49
    invoke-direct {v8}, Lcom/adguard/dnslibs/proxy/ListenerSettings;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v8, v1}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setProtocol(Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;)V

    .line 53
    .line 54
    .line 55
    const-string v9, "::1"

    .line 56
    .line 57
    invoke-virtual {v8, v9}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setAddress(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v8, p1}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setPort(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v8, v3}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setPersistent(Z)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v8, v4, v5}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setIdleTimeoutMs(J)V

    .line 67
    .line 68
    .line 69
    new-instance v10, Lcom/adguard/dnslibs/proxy/ListenerSettings;

    .line 70
    .line 71
    invoke-direct {v10}, Lcom/adguard/dnslibs/proxy/ListenerSettings;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v10, v7}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setProtocol(Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v10, v9}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setAddress(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v10, p1}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setPort(I)V

    .line 81
    .line 82
    .line 83
    new-instance p1, Lcom/adguard/dnslibs/proxy/ListenerSettings;

    .line 84
    .line 85
    invoke-direct {p1}, Lcom/adguard/dnslibs/proxy/ListenerSettings;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v1}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setProtocol(Lcom/adguard/dnslibs/proxy/ListenerSettings$Protocol;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, v2}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setAddress(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, p2}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setPort(I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, v3}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setPersistent(Z)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1, v4, v5}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setIdleTimeoutMs(J)V

    .line 101
    .line 102
    .line 103
    new-instance p2, Lcom/adguard/dnslibs/proxy/ProxySettingsOverrides;

    .line 104
    .line 105
    invoke-direct {p2}, Lcom/adguard/dnslibs/proxy/ProxySettingsOverrides;-><init>()V

    .line 106
    .line 107
    .line 108
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 109
    .line 110
    invoke-virtual {p2, v1}, Lcom/adguard/dnslibs/proxy/ProxySettingsOverrides;->setBlockEch(Ljava/lang/Boolean;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1, p2}, Lcom/adguard/dnslibs/proxy/ListenerSettings;->setSettingsOverrides(Lcom/adguard/dnslibs/proxy/ProxySettingsOverrides;)V

    .line 114
    .line 115
    .line 116
    if-eqz p3, :cond_0

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_0
    const/4 p1, 0x0

    .line 120
    :goto_0
    filled-new-array {v0, v6, v8, v10, p1}, [Lcom/adguard/dnslibs/proxy/ListenerSettings;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-static {p1}, Lf7/q;->r([Ljava/lang/Object;)Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1
.end method

.method public final h(LI0/c;Ljava/util/List;)Lcom/adguard/dnslibs/proxy/OutboundProxySettings;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI0/c;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/adguard/dnslibs/proxy/OutboundProxySettings;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-virtual {p1}, LI0/c;->h()LI0/c$a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, LI0/c$a;->f()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_1
    invoke-virtual {p0, p1}, LV0/a;->l(LI0/c;)Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    if-nez v3, :cond_2

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_2
    invoke-virtual {p1}, LI0/c;->h()LI0/c$a;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, LI0/c$a;->h()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-virtual {p1}, LI0/c;->h()LI0/c$a;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, LI0/c$a;->j()I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    new-instance v1, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$AuthInfo;

    .line 40
    .line 41
    invoke-virtual {p1}, LI0/c;->h()LI0/c$a;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v2}, LI0/c$a;->m()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {p1}, LI0/c;->h()LI0/c$a;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    invoke-virtual {v6}, LI0/c$a;->g()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    invoke-direct {v1, v2, v6}, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$AuthInfo;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1}, LI0/c;->h()LI0/c$a;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v2}, LI0/c$a;->m()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-lez v2, :cond_3

    .line 73
    .line 74
    invoke-virtual {p1}, LI0/c;->h()LI0/c$a;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v2}, LI0/c$a;->g()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    if-lez v2, :cond_3

    .line 87
    .line 88
    move-object v7, v1

    .line 89
    goto :goto_0

    .line 90
    :cond_3
    move-object v7, v0

    .line 91
    :goto_0
    invoke-virtual {p1}, LI0/c;->h()LI0/c$a;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p1}, LI0/c$a;->k()Z

    .line 96
    .line 97
    .line 98
    move-result v8

    .line 99
    new-instance p1, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;

    .line 100
    .line 101
    move-object v2, p1

    .line 102
    move-object v6, p2

    .line 103
    invoke-direct/range {v2 .. v8}, Lcom/adguard/dnslibs/proxy/OutboundProxySettings;-><init>(Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;Ljava/lang/String;ILjava/util/List;Lcom/adguard/dnslibs/proxy/OutboundProxySettings$AuthInfo;Z)V

    .line 104
    .line 105
    .line 106
    return-object p1
.end method

.method public final i(Ljava/util/List;Ljava/util/List;Landroid/util/SparseArray;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/util/SparseArray<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/UpstreamSettings;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p3}, Landroid/util/SparseArray;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    const/16 v2, 0xa

    .line 8
    .line 9
    invoke-static {p1, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Ljava/lang/String;

    .line 31
    .line 32
    new-instance v3, Lcom/adguard/dnslibs/proxy/UpstreamSettings;

    .line 33
    .line 34
    add-int/lit8 v0, v0, 0x1

    .line 35
    .line 36
    const/4 v4, 0x0

    .line 37
    invoke-direct {v3, v2, p2, v4, v0}, Lcom/adguard/dnslibs/proxy/UpstreamSettings;-><init>(Ljava/lang/String;Ljava/util/List;[BI)V

    .line 38
    .line 39
    .line 40
    sget-object v4, LV0/a;->b:LC3/n;

    .line 41
    .line 42
    invoke-virtual {v3}, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->getId()I

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    new-instance v6, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v7, "Upstream "

    .line 52
    .line 53
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v7, " has been added to UpstreamSettings with id "

    .line 60
    .line 61
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-interface {v4, v5}, LC3/n;->debug(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3}, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->getId()I

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    invoke-virtual {p3, v4, v2}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_0
    return-object v1
.end method

.method public final k(Ljava/util/List;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    move-object v2, v1

    .line 21
    check-cast v2, Ljava/lang/String;

    .line 22
    .line 23
    sget-object v3, LG5/e;->n:LG5/e;

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v6, 0x0

    .line 28
    invoke-static {v3, v2, v6, v4, v5}, LG5/f;->f(LG5/f;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return-object v0
.end method

.method public final l(LI0/c;)Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;
    .locals 3

    .line 1
    invoke-virtual {p1}, LI0/c;->h()LI0/c$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LI0/c$a;->i()Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/adguard/corelibs/network/OutboundProxyMode;->DIRECT:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p1}, LI0/c;->h()LI0/c$a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, LI0/c$a;->i()Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget-object v1, Lcom/adguard/corelibs/network/OutboundProxyMode;->HTTPS_CONNECT:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 24
    .line 25
    if-ne v0, v1, :cond_1

    .line 26
    .line 27
    sget-object v2, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;->HTTPS_CONNECT:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {p1}, LI0/c;->h()LI0/c$a;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, LI0/c$a;->i()Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sget-object v1, Lcom/adguard/corelibs/network/OutboundProxyMode;->HTTP_CONNECT:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 39
    .line 40
    if-ne v0, v1, :cond_2

    .line 41
    .line 42
    sget-object v2, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;->HTTP_CONNECT:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-virtual {p1}, LI0/c;->h()LI0/c$a;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0}, LI0/c$a;->i()Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sget-object v1, Lcom/adguard/corelibs/network/OutboundProxyMode;->SOCKS4:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 54
    .line 55
    if-ne v0, v1, :cond_3

    .line 56
    .line 57
    sget-object v2, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;->SOCKS4:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    invoke-virtual {p1}, LI0/c;->h()LI0/c$a;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, LI0/c$a;->i()Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    sget-object v1, Lcom/adguard/corelibs/network/OutboundProxyMode;->SOCKS5:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 69
    .line 70
    if-ne v0, v1, :cond_4

    .line 71
    .line 72
    invoke-virtual {p1}, LI0/c;->h()LI0/c$a;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0}, LI0/c$a;->l()Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-nez v0, :cond_4

    .line 81
    .line 82
    sget-object v2, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;->SOCKS5:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_4
    invoke-virtual {p1}, LI0/c;->h()LI0/c$a;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, LI0/c$a;->i()Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    if-ne v0, v1, :cond_5

    .line 94
    .line 95
    invoke-virtual {p1}, LI0/c;->h()LI0/c$a;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p1}, LI0/c$a;->l()Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_5

    .line 104
    .line 105
    sget-object v2, Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;->SOCKS5_UDP:Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;

    .line 106
    .line 107
    :cond_5
    :goto_0
    return-object v2
.end method

.method public final m(LI0/c;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p1}, LI0/c;->h()LI0/c$a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, LI0/c$a;->i()Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sget-object v2, Lcom/adguard/corelibs/network/OutboundProxyMode;->SOCKS5:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 14
    .line 15
    if-eq v1, v2, :cond_1

    .line 16
    .line 17
    return v0

    .line 18
    :cond_1
    invoke-virtual {p1}, LI0/c;->h()LI0/c$a;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, LI0/c$a;->l()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    invoke-virtual {p1}, LI0/c;->h()LI0/c$a;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, LI0/c$a;->f()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    :cond_2
    return v0
.end method

.method public final n(Ljava/util/List;ZZLjava/util/List;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;ZZ",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Ljava/util/Collection;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/lang/String;

    .line 27
    .line 28
    sget-object v2, LG5/e;->n:LG5/e;

    .line 29
    .line 30
    const/4 v3, 0x2

    .line 31
    const/4 v4, 0x0

    .line 32
    const/4 v5, 0x0

    .line 33
    invoke-static {v2, v1, v5, v3, v4}, LG5/f;->l(LG5/f;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    :goto_0
    if-eqz p3, :cond_4

    .line 41
    .line 42
    if-nez p2, :cond_3

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_3
    :goto_1
    return-object p1

    .line 46
    :cond_4
    :goto_2
    return-object p4
.end method
