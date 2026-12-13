.class public final Lb2/v$d;
.super Lkotlin/jvm/internal/r;
.source "TvDnsProtectionViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/v;->f(Ljava/lang/String;)Ljava/lang/String;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb2/v$d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ly4/b<",
        "Ljava/lang/String;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Ly4/b;",
        "",
        "a",
        "()Ly4/b;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:Lb2/v;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lb2/v;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/v$d;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/v$d;->i:Lb2/v;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()Ly4/b;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly4/b<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lb2/v;->c()LF2/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lb2/v$d;->e:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, Lb2/v$d;->i:Lb2/v;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    :try_start_0
    invoke-static {v1}, Lcom/adguard/dnslibs/proxy/DnsStamp;->parse(Ljava/lang/String;)Lcom/adguard/dnslibs/proxy/DnsStamp;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    if-eqz v4, :cond_0

    .line 15
    .line 16
    invoke-virtual {v4}, Lcom/adguard/dnslibs/proxy/DnsStamp;->getProto()Lcom/adguard/dnslibs/proxy/DnsStamp$ProtoType;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v2

    .line 22
    goto/16 :goto_3

    .line 23
    .line 24
    :cond_0
    move-object v5, v3

    .line 25
    :goto_0
    if-nez v5, :cond_1

    .line 26
    .line 27
    const/4 v5, -0x1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    sget-object v6, Lb2/v$d$a;->a:[I

    .line 30
    .line 31
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    aget v5, v6, v5

    .line 36
    .line 37
    :goto_1
    const/4 v6, 0x1

    .line 38
    if-eq v5, v6, :cond_5

    .line 39
    .line 40
    const/4 v6, 0x2

    .line 41
    if-eq v5, v6, :cond_6

    .line 42
    .line 43
    const/4 v6, 0x3

    .line 44
    if-eq v5, v6, :cond_4

    .line 45
    .line 46
    const/4 v6, 0x4

    .line 47
    if-eq v5, v6, :cond_3

    .line 48
    .line 49
    const/4 v6, 0x5

    .line 50
    if-ne v5, v6, :cond_2

    .line 51
    .line 52
    const-string v5, "quic://"

    .line 53
    .line 54
    invoke-virtual {v4}, Lcom/adguard/dnslibs/proxy/DnsStamp;->getProviderName()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-static {v2, v5, v4}, Lb2/v;->a(Lb2/v;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    goto :goto_2

    .line 63
    :cond_2
    new-instance v4, Ljava/lang/IllegalArgumentException;

    .line 64
    .line 65
    new-instance v5, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string v6, "Invalid proto type "

    .line 71
    .line 72
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-direct {v4, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw v4

    .line 86
    :cond_3
    const-string/jumbo v5, "tls://"

    .line 87
    .line 88
    .line 89
    invoke-virtual {v4}, Lcom/adguard/dnslibs/proxy/DnsStamp;->getProviderName()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    invoke-static {v2, v5, v4}, Lb2/v;->a(Lb2/v;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    goto :goto_2

    .line 98
    :cond_4
    const-string v5, "https://"

    .line 99
    .line 100
    invoke-virtual {v4}, Lcom/adguard/dnslibs/proxy/DnsStamp;->getProviderName()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    invoke-virtual {v4}, Lcom/adguard/dnslibs/proxy/DnsStamp;->getPath()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    new-instance v7, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    invoke-static {v2, v5, v4}, Lb2/v;->a(Lb2/v;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    goto :goto_2

    .line 128
    :cond_5
    invoke-virtual {v4}, Lcom/adguard/dnslibs/proxy/DnsStamp;->getServerAddr()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 132
    :cond_6
    :goto_2
    move-object v3, v1

    .line 133
    goto :goto_4

    .line 134
    :goto_3
    new-instance v4, Ljava/lang/StringBuilder;

    .line 135
    .line 136
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 137
    .line 138
    .line 139
    const-string v5, "Failed to parse SDNS stamp "

    .line 140
    .line 141
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    invoke-interface {v0, v1, v2}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 152
    .line 153
    .line 154
    :goto_4
    new-instance v0, Ly4/b;

    .line 155
    .line 156
    invoke-direct {v0, v3}, Ly4/b;-><init>(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb2/v$d;->a()Ly4/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
