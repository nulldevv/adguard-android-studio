.class public final Lo2/N;
.super Ljava/lang/Object;
.source "LowLevelSettingsCatalog.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0008\u0003\u0008\u00c2\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000c\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\u000bR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "Lo2/N;",
        "",
        "<init>",
        "()V",
        "Lo2/K0;",
        "id",
        "Lo2/Z;",
        "b",
        "(Lo2/K0;)Lo2/Z;",
        "",
        "c",
        "(Lo2/K0;)I",
        "a",
        "",
        "Ljava/util/Map;",
        "texts",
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
.field public static final a:Lo2/N;

.field public static final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lo2/K0;",
            "Lo2/Z;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 49

    new-instance v0, Lo2/N;

    invoke-direct {v0}, Lo2/N;-><init>()V

    sput-object v0, Lo2/N;->a:Lo2/N;

    .line 1
    sget-object v0, Lo2/K0;->LowLevelDnsUseSystemDnsResolver:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 2
    sget v2, Le/l;->po:I

    .line 3
    sget v3, Le/l;->no:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 4
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v4

    .line 5
    sget-object v0, Lo2/K0;->LowLevelDnsFallbackUpstreams:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 6
    sget v2, Le/l;->Xn:I

    .line 7
    sget v3, Le/l;->Tn:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 8
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v5

    .line 9
    sget-object v0, Lo2/K0;->LowLevelDnsFallbackDomains:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 10
    sget v2, Le/l;->Vn:I

    .line 11
    sget v3, Le/l;->Un:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 12
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v6

    .line 13
    sget-object v0, Lo2/K0;->LowLevelDnsDetectSearchDomains:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 14
    sget v2, Le/l;->Kn:I

    .line 15
    sget v3, Le/l;->Jn:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 16
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v7

    .line 17
    sget-object v0, Lo2/K0;->LowLevelDnsBootstrapUpstreams:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 18
    sget v2, Le/l;->Gn:I

    .line 19
    sget v3, Le/l;->Fn:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 20
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v8

    .line 21
    sget-object v0, Lo2/K0;->LowLevelDnsAdBlockRulesBlockingMode:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 22
    sget v2, Le/l;->sn:I

    .line 23
    sget v3, Le/l;->rn:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 24
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v9

    .line 25
    sget-object v0, Lo2/K0;->LowLevelDnsHostsRulesBlockingMode:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 26
    sget v2, Le/l;->fo:I

    .line 27
    sget v3, Le/l;->eo:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 28
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v10

    .line 29
    sget-object v0, Lo2/K0;->LowLevelDnsRequestTimeout:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 30
    sget v2, Le/l;->ko:I

    .line 31
    sget v3, Le/l;->io:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 32
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v11

    .line 33
    sget-object v0, Lo2/K0;->LowLevelDnsBlockedResponseTtl:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 34
    sget v2, Le/l;->wn:I

    .line 35
    sget v3, Le/l;->vn:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 36
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v12

    .line 37
    sget-object v0, Lo2/K0;->LowLevelDnsCacheSize:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 38
    sget v2, Le/l;->In:I

    .line 39
    sget v3, Le/l;->Hn:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 40
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v13

    .line 41
    sget-object v0, Lo2/K0;->LowLevelDnsBlockEch:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 42
    sget v2, Le/l;->un:I

    .line 43
    sget v3, Le/l;->tn:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 44
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v14

    .line 45
    sget-object v0, Lo2/K0;->LowLevelDnsTryHttp3ForDoH:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 46
    sget v2, Le/l;->mo:I

    .line 47
    sget v3, Le/l;->lo:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 48
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v15

    .line 49
    sget-object v0, Lo2/K0;->LowLevelDnsServfailOnUpstreamsFailure:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 50
    sget v2, Le/l;->On:I

    .line 51
    sget v3, Le/l;->Nn:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 52
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v16

    .line 53
    sget-object v0, Lo2/K0;->LowLevelDnsFallbackForNonFallbackDomains:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 54
    sget v2, Le/l;->Mn:I

    .line 55
    sget v3, Le/l;->Ln:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 56
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v17

    .line 57
    sget-object v0, Lo2/K0;->LowLevelDnsUpstreamsValidation:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 58
    sget v2, Le/l;->Qn:I

    .line 59
    sget v3, Le/l;->Pn:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 60
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v18

    .line 61
    sget-object v0, Lo2/K0;->LowLevelDnsFilterSecureDns:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 62
    sget v2, Le/l;->secureDnsTitle:I

    .line 63
    sget v3, Le/l;->ao:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 64
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v19

    .line 65
    sget-object v0, Lo2/K0;->LowLevelDnsPostQuantumCryptography:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 66
    sget v2, Le/l;->Pp:I

    .line 67
    sget v3, Le/l;->Op:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 68
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v20

    .line 69
    sget-object v0, Lo2/K0;->LowLevelFilteringHarCapture:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 70
    sget v2, Le/l;->kp:I

    .line 71
    sget v3, Le/l;->ip:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 72
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v21

    .line 73
    sget-object v0, Lo2/K0;->LowLevelHttpsEnableEch:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 74
    sget v2, Le/l;->ro:I

    .line 75
    sget v3, Le/l;->qo:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 76
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v22

    .line 77
    sget-object v0, Lo2/K0;->LowLevelHttpsOcspCheck:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 78
    sget v2, Le/l;->to:I

    .line 79
    sget v3, Le/l;->so:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 80
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v23

    .line 81
    sget-object v0, Lo2/K0;->LowLevelHttpsHttp3Filtering:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 82
    sget v2, Le/l;->fp:I

    .line 83
    sget v3, Le/l;->ep:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 84
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v24

    .line 85
    sget-object v0, Lo2/K0;->LowLevelProxyFilterDnsRequests:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 86
    sget v2, Le/l;->Zn:I

    .line 87
    sget v3, Le/l;->Yn:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 88
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v25

    .line 89
    sget-object v0, Lo2/K0;->LowLevelProtectionPortRanges:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 90
    sget v2, Le/l;->Sp:I

    .line 91
    sget v3, Le/l;->Rp:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 92
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v26

    .line 93
    sget-object v0, Lo2/K0;->LowLevelProtectionRemovedHtmlLog:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 94
    sget v2, Le/l;->Xp:I

    .line 95
    sget v3, Le/l;->Wp:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 96
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v27

    .line 97
    sget-object v0, Lo2/K0;->LowLevelProtectionScriptletsDebugging:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 98
    sget v2, Le/l;->Hm:I

    .line 99
    sget v3, Le/l;->Gm:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 100
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v28

    .line 101
    sget-object v0, Lo2/K0;->LowLevelProtectionExcludedApps:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 102
    sget v2, Le/l;->Jo:I

    .line 103
    sget v3, Le/l;->Io:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 104
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v29

    .line 105
    sget-object v0, Lo2/K0;->LowLevelProtectionBypassQuicPackages:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 106
    sget v2, Le/l;->Sm:I

    .line 107
    sget v3, Le/l;->Rm:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 108
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v30

    .line 109
    sget-object v0, Lo2/K0;->LowLevelProtectionReconfigureAutoProxy:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 110
    sget v2, Le/l;->Up:I

    .line 111
    sget v3, Le/l;->Tp:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 112
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v31

    .line 113
    sget-object v0, Lo2/K0;->LowLevelProtectionIpv6Filtering:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 114
    sget v2, Le/l;->yp:I

    .line 115
    sget v3, Le/l;->xp:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 116
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v32

    .line 117
    sget-object v0, Lo2/K0;->LowLevelProtectionExcludedIpv4Routes:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 118
    sget v2, Le/l;->qp:I

    .line 119
    sget v3, Le/l;->pp:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 120
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v33

    .line 121
    sget-object v0, Lo2/K0;->LowLevelProtectionExcludedIpv6Routes:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 122
    sget v2, Le/l;->Ap:I

    .line 123
    sget v3, Le/l;->zp:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 124
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v34

    .line 125
    sget-object v0, Lo2/K0;->LowLevelProtectionTcpKeepAlive:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 126
    sget v2, Le/l;->Ep:I

    const/4 v3, 0x0

    .line 127
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v35

    .line 128
    sget-object v0, Lo2/K0;->LowLevelVpnRevocationRecoveryDelay:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 129
    sget v2, Le/l;->oq:I

    .line 130
    sget v36, Le/l;->nq:I

    invoke-static/range {v36 .. v36}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 131
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v36

    .line 132
    sget-object v0, Lo2/K0;->LowLevelVpnRevocationRecoveryRescheduleDelay:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 133
    sget v2, Le/l;->qq:I

    .line 134
    sget v3, Le/l;->pq:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 135
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v37

    .line 136
    sget-object v0, Lo2/K0;->LowLevelVpnMtu:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 137
    sget v2, Le/l;->mq:I

    .line 138
    sget v3, Le/l;->kq:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 139
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v38

    .line 140
    sget-object v0, Lo2/K0;->LowLevelVpnWritePcap:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 141
    sget v2, Le/l;->sq:I

    .line 142
    sget v3, Le/l;->rq:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 143
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v39

    .line 144
    sget-object v0, Lo2/K0;->LowLevelVpnIncludeGateway:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 145
    sget v2, Le/l;->mp:I

    .line 146
    sget v3, Le/l;->lp:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 147
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v40

    .line 148
    sget-object v0, Lo2/K0;->LowLevelVpnIpv4Address:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 149
    sget v2, Le/l;->op:I

    .line 150
    sget v3, Le/l;->np:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 151
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v41

    .line 152
    sget-object v0, Lo2/K0;->LowLevelVpnForceIpv4DefaultRoute:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 153
    sget v2, Le/l;->up:I

    .line 154
    sget v3, Le/l;->tp:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 155
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v42

    .line 156
    sget-object v0, Lo2/K0;->LowLevelVpnForceIpv4ComplexRoute:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 157
    sget v2, Le/l;->sp:I

    .line 158
    sget v3, Le/l;->rp:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 159
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v43

    .line 160
    sget-object v0, Lo2/K0;->LowLevelVpnIpv6Address:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 161
    sget v2, Le/l;->wp:I

    .line 162
    sget v3, Le/l;->vp:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 163
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v44

    .line 164
    sget-object v0, Lo2/K0;->LowLevelMiscDeveloperTools:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 165
    sget v2, Le/l;->tq:I

    const/4 v3, 0x0

    .line 166
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v45

    .line 167
    sget-object v0, Lo2/K0;->LowLevelMiscSimplifiedUiMode:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 168
    sget v2, Le/l;->cq:I

    .line 169
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v46

    .line 170
    sget-object v0, Lo2/K0;->LowLevelMiscSamsungPayDetection:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 171
    sget v2, Le/l;->Fo:I

    .line 172
    sget v3, Le/l;->vo:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 173
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v47

    .line 174
    sget-object v0, Lo2/K0;->LowLevelMiscExportDatabase:Lo2/K0;

    new-instance v1, Lo2/Z;

    .line 175
    sget v2, Le/l;->Ro:I

    .line 176
    sget v3, Le/l;->Qo:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 177
    invoke-direct {v1, v2, v3}, Lo2/Z;-><init>(ILjava/lang/Integer;)V

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v48

    filled-new-array/range {v4 .. v48}, [Le7/n;

    move-result-object v0

    .line 178
    invoke-static {v0}, Lf7/L;->k([Le7/n;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, Lo2/N;->b:Ljava/util/Map;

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


# virtual methods
.method public final a(Lo2/K0;)I
    .locals 2
    .annotation build Landroidx/annotation/StringRes;
    .end annotation

    .line 1
    const-string v0, "id"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lo2/N;->b(Lo2/K0;)Lo2/Z;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lo2/Z;->a()Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1

    .line 21
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v1, "The row "

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string p1, " has no description of its own"

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw v0
.end method

.method public final b(Lo2/K0;)Lo2/Z;
    .locals 1

    .line 1
    const-string v0, "id"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lo2/N;->b:Ljava/util/Map;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lf7/L;->i(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lo2/Z;

    .line 13
    .line 14
    return-object p1
.end method

.method public final c(Lo2/K0;)I
    .locals 1
    .annotation build Landroidx/annotation/StringRes;
    .end annotation

    .line 1
    const-string v0, "id"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lo2/N;->b(Lo2/K0;)Lo2/Z;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Lo2/Z;->b()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method
