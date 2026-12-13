.class public final LF/w$a$a;
.super Lkotlin/jvm/internal/r;
.source "FirewallStrategies.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF/w$a;->d(Lf3/a;)LF/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lf3/a;",
        "LF/w;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lf3/a;",
        "view",
        "LF/w;",
        "a",
        "(Lf3/a;)LF/w;"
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


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF/w$a$a;->e:Ljava/lang/String;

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
.method public final a(Lf3/a;)LF/w;
    .locals 2

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "networkType"

    .line 8
    .line 9
    invoke-interface {p1, v0}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    sget-object v0, LF/w;->k:LF/w$a;

    .line 16
    .line 17
    sget-object v1, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->None:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 18
    .line 19
    invoke-static {v0, p1, v1}, LF/w$a;->b(LF/w$a;Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 24
    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    :cond_0
    sget-object p1, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->None:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 28
    .line 29
    :cond_1
    iget-object v0, p0, LF/w$a$a;->e:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    sparse-switch v1, :sswitch_data_0

    .line 36
    .line 37
    .line 38
    goto/16 :goto_0

    .line 39
    .line 40
    :sswitch_0
    const-string v1, "blockedGloballyOnCellularWhenScreenTurnedOff"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    goto/16 :goto_0

    .line 49
    .line 50
    :cond_2
    new-instance v0, LF/q;

    .line 51
    .line 52
    invoke-direct {v0, p1}, LF/q;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_1

    .line 56
    .line 57
    :sswitch_1
    const-string v1, "blockedByAppRuleOnWifi"

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-nez v0, :cond_3

    .line 64
    .line 65
    goto/16 :goto_0

    .line 66
    .line 67
    :cond_3
    new-instance v0, LF/n;

    .line 68
    .line 69
    invoke-direct {v0, p1}, LF/n;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    .line 70
    .line 71
    .line 72
    goto/16 :goto_1

    .line 73
    .line 74
    :sswitch_2
    const-string v1, "blockedByAppRuleOnWifiWhenScreenTurnedOff"

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-nez v0, :cond_4

    .line 81
    .line 82
    goto/16 :goto_0

    .line 83
    .line 84
    :cond_4
    new-instance v0, LF/o;

    .line 85
    .line 86
    invoke-direct {v0, p1}, LF/o;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    .line 87
    .line 88
    .line 89
    goto/16 :goto_1

    .line 90
    .line 91
    :sswitch_3
    const-string v1, "blockedGloballyOnWifiWhenScreenTurnedOff"

    .line 92
    .line 93
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-nez v0, :cond_5

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_5
    new-instance v0, LF/t;

    .line 101
    .line 102
    invoke-direct {v0, p1}, LF/t;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :sswitch_4
    const-string v1, "blockedByAppRuleOnCellular"

    .line 107
    .line 108
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-nez v0, :cond_6

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_6
    new-instance v0, LF/k;

    .line 116
    .line 117
    invoke-direct {v0, p1}, LF/k;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :sswitch_5
    const-string v1, "blockedGloballyOnRoaming"

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-nez v0, :cond_7

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_7
    new-instance v0, LF/r;

    .line 131
    .line 132
    invoke-direct {v0, p1}, LF/r;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    .line 133
    .line 134
    .line 135
    goto :goto_1

    .line 136
    :sswitch_6
    const-string v1, "blockedGloballyOnWifi"

    .line 137
    .line 138
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-nez v0, :cond_8

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_8
    new-instance v0, LF/s;

    .line 146
    .line 147
    invoke-direct {v0, p1}, LF/s;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    .line 148
    .line 149
    .line 150
    goto :goto_1

    .line 151
    :sswitch_7
    const-string v1, "blockedByAppRuleOnCellularWhenScreenTurnedOff"

    .line 152
    .line 153
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-nez v0, :cond_9

    .line 158
    .line 159
    goto :goto_0

    .line 160
    :cond_9
    new-instance v0, LF/l;

    .line 161
    .line 162
    invoke-direct {v0, p1}, LF/l;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    .line 163
    .line 164
    .line 165
    goto :goto_1

    .line 166
    :sswitch_8
    const-string v1, "blockedGloballyOnCellular"

    .line 167
    .line 168
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-nez v0, :cond_a

    .line 173
    .line 174
    goto :goto_0

    .line 175
    :cond_a
    new-instance v0, LF/p;

    .line 176
    .line 177
    invoke-direct {v0, p1}, LF/p;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    .line 178
    .line 179
    .line 180
    goto :goto_1

    .line 181
    :sswitch_9
    const-string v1, "blockedByAppRuleOnRoaming"

    .line 182
    .line 183
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-nez v0, :cond_b

    .line 188
    .line 189
    :goto_0
    new-instance v0, LF/s;

    .line 190
    .line 191
    invoke-direct {v0, p1}, LF/s;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    .line 192
    .line 193
    .line 194
    goto :goto_1

    .line 195
    :cond_b
    new-instance v0, LF/m;

    .line 196
    .line 197
    invoke-direct {v0, p1}, LF/m;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    .line 198
    .line 199
    .line 200
    :goto_1
    return-object v0

    .line 201
    :sswitch_data_0
    .sparse-switch
        -0x7d24cd80 -> :sswitch_9
        -0x6d49c3fb -> :sswitch_8
        -0x604a1096 -> :sswitch_7
        -0x5db868d0 -> :sswitch_6
        -0x557245e2 -> :sswitch_5
        -0x3be8301d -> :sswitch_4
        -0x2987bd03 -> :sswitch_3
        -0xa2348a1 -> :sswitch_2
        0x1fd9ca0e -> :sswitch_1
        0x6a467c08 -> :sswitch_0
    .end sparse-switch
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lf3/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LF/w$a$a;->a(Lf3/a;)LF/w;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
