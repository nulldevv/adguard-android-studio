.class public final Le0/a$a;
.super Ljava/lang/Object;
.source "ProtectionSettingsImpExData.kt"

# interfaces
.implements LX3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX3/a<",
        "Le0/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Le0/a$a;",
        "LX3/a;",
        "Le0/a;",
        "<init>",
        "()V",
        "c",
        "()Le0/a;",
        "Lc4/a;",
        "view",
        "b",
        "(Lc4/a;)Le0/a;",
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
    invoke-direct {p0}, Le0/a$a;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lc4/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Le0/a$a;->b(Lc4/a;)Le0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lc4/a;)Le0/a;
    .locals 20

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string/jumbo v1, "view"

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, LL/c;->PortRanges:LL/c;

    .line 10
    .line 11
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sget-object v2, Le0/a$a$a;->e:Le0/a$a$a;

    .line 16
    .line 17
    invoke-interface {v0, v1, v2}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-static {v1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    move-object v4, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v4, 0x0

    .line 30
    :goto_0
    sget-object v1, LL/c;->RemovedHtmlLogEnabled:LL/c;

    .line 31
    .line 32
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    sget-object v1, LL/c;->ScriptletsDebuggingEnabled:LL/c;

    .line 41
    .line 42
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    sget-object v1, LL/c;->ExcludedPackagesAndUids:LL/c;

    .line 51
    .line 52
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    sget-object v1, LL/c;->ExcludedIPv4Routes:LL/c;

    .line 61
    .line 62
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v8

    .line 70
    sget-object v1, LL/c;->ExcludedIPv6Routes:LL/c;

    .line 71
    .line 72
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v9

    .line 80
    sget-object v1, LL/c;->IPv6FilteringEnabled:LL/c;

    .line 81
    .line 82
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 87
    .line 88
    .line 89
    move-result-object v10

    .line 90
    sget-object v1, LL/c;->ReconfigureAutoProxyOnNetworkChange:LL/c;

    .line 91
    .line 92
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 97
    .line 98
    .line 99
    move-result-object v11

    .line 100
    sget-object v1, LL/c;->ProxyPort:LL/c;

    .line 101
    .line 102
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-interface {v0, v1}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object v12

    .line 110
    sget-object v1, LL/c;->RoutingMode:LL/c;

    .line 111
    .line 112
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    if-eqz v1, :cond_3

    .line 121
    .line 122
    invoke-static {}, Lcom/adguard/android/storage/RoutingMode;->values()[Lcom/adguard/android/storage/RoutingMode;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    array-length v13, v3

    .line 127
    const/4 v14, 0x0

    .line 128
    :goto_1
    if-ge v14, v13, :cond_2

    .line 129
    .line 130
    aget-object v15, v3, v14

    .line 131
    .line 132
    invoke-virtual {v15}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-static {v2, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    if-eqz v2, :cond_1

    .line 141
    .line 142
    move-object v2, v15

    .line 143
    goto :goto_2

    .line 144
    :cond_1
    add-int/lit8 v14, v14, 0x1

    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_2
    const/4 v2, 0x0

    .line 148
    :goto_2
    move-object v13, v2

    .line 149
    goto :goto_3

    .line 150
    :cond_3
    const/4 v13, 0x0

    .line 151
    :goto_3
    sget-object v1, LL/c;->VpnRevocationRecoveryDelay:LL/c;

    .line 152
    .line 153
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-interface {v0, v1}, Lc4/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 158
    .line 159
    .line 160
    move-result-object v14

    .line 161
    sget-object v1, LL/c;->VpnRevocationRecoveryRescheduleDelay:LL/c;

    .line 162
    .line 163
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-interface {v0, v1}, Lc4/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 168
    .line 169
    .line 170
    move-result-object v15

    .line 171
    sget-object v1, LL/c;->QuicBypassPackages:LL/c;

    .line 172
    .line 173
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v16

    .line 181
    sget-object v1, LL/c;->TcpKeepAliveProbes:LL/c;

    .line 182
    .line 183
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 188
    .line 189
    .line 190
    move-result-object v17

    .line 191
    sget-object v1, LL/c;->TcpKeepAliveIdleTimeSeconds:LL/c;

    .line 192
    .line 193
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-interface {v0, v1}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 198
    .line 199
    .line 200
    move-result-object v18

    .line 201
    sget-object v1, LL/c;->TcpKeepAliveTimeoutSeconds:LL/c;

    .line 202
    .line 203
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-interface {v0, v1}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 208
    .line 209
    .line 210
    move-result-object v19

    .line 211
    new-instance v0, Le0/a;

    .line 212
    .line 213
    move-object v3, v0

    .line 214
    invoke-direct/range {v3 .. v19}, Le0/a;-><init>(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/adguard/android/storage/RoutingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 215
    .line 216
    .line 217
    return-object v0
.end method

.method public final c()Le0/a;
    .locals 18

    .line 1
    new-instance v17, Le0/a;

    .line 2
    .line 3
    move-object/from16 v0, v17

    .line 4
    .line 5
    const/4 v15, 0x0

    .line 6
    const/16 v16, 0x0

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v6, 0x0

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v8, 0x0

    .line 16
    const/4 v9, 0x0

    .line 17
    const/4 v10, 0x0

    .line 18
    const/4 v11, 0x0

    .line 19
    const/4 v12, 0x0

    .line 20
    const/4 v13, 0x0

    .line 21
    const/4 v14, 0x0

    .line 22
    invoke-direct/range {v0 .. v16}, Le0/a;-><init>(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/adguard/android/storage/RoutingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 23
    .line 24
    .line 25
    return-object v17
.end method
