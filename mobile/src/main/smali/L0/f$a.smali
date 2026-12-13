.class public final LL0/f$a;
.super Ljava/lang/Object;
.source "MobileStatusResponse.kt"

# interfaces
.implements LX3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LL0/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX3/a<",
        "LL0/f;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "LL0/f$a;",
        "LX3/a;",
        "LL0/f;",
        "<init>",
        "()V",
        "Lc4/a;",
        "view",
        "b",
        "(Lc4/a;)LL0/f;",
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
    invoke-direct {p0}, LL0/f$a;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lc4/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LL0/f$a;->b(Lc4/a;)LL0/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lc4/a;)LL0/f;
    .locals 17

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
    sget-object v1, LL0/e;->Companion:LL0/e$a;

    .line 10
    .line 11
    const-string v2, "status"

    .line 12
    .line 13
    invoke-interface {v0, v2}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, LL0/e$a;->a(Ljava/lang/String;)LL0/e;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    sget-object v1, LL0/c;->Companion:LL0/c$a;

    .line 22
    .line 23
    const-string v2, "license_status"

    .line 24
    .line 25
    invoke-interface {v0, v2}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, LL0/c$a;->a(Ljava/lang/String;)LL0/c;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    const-string v1, "license_key"

    .line 34
    .line 35
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    const-string v1, "license_key_owner"

    .line 40
    .line 41
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    sget-object v1, LL0/d;->Companion:LL0/d$a;

    .line 46
    .line 47
    const-string v2, "license_type"

    .line 48
    .line 49
    invoke-interface {v0, v2}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v1, v2}, LL0/d$a;->a(Ljava/lang/String;)LL0/d;

    .line 54
    .line 55
    .line 56
    move-result-object v8

    .line 57
    const-string v1, "license_devices_count"

    .line 58
    .line 59
    invoke-interface {v0, v1}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const/4 v2, 0x0

    .line 64
    if-eqz v1, :cond_0

    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    move v9, v1

    .line 71
    goto :goto_0

    .line 72
    :cond_0
    move v9, v2

    .line 73
    :goto_0
    const-string v1, "license_max_devices_count"

    .line 74
    .line 75
    invoke-interface {v0, v1}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    if-eqz v1, :cond_1

    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    move v10, v1

    .line 86
    goto :goto_1

    .line 87
    :cond_1
    move v10, v2

    .line 88
    :goto_1
    const-string v1, "lifetime"

    .line 89
    .line 90
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    if-eqz v1, :cond_2

    .line 95
    .line 96
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    move v11, v1

    .line 101
    goto :goto_2

    .line 102
    :cond_2
    move v11, v2

    .line 103
    :goto_2
    const-string v1, "license_trial"

    .line 104
    .line 105
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    if-eqz v1, :cond_3

    .line 110
    .line 111
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    move v12, v1

    .line 116
    goto :goto_3

    .line 117
    :cond_3
    move v12, v2

    .line 118
    :goto_3
    const-string v1, "country_code"

    .line 119
    .line 120
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v13

    .line 124
    const-string v1, "expiration_time_millis"

    .line 125
    .line 126
    invoke-interface {v0, v1}, Lc4/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    if-eqz v1, :cond_4

    .line 131
    .line 132
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 133
    .line 134
    .line 135
    move-result-wide v1

    .line 136
    new-instance v3, Ljava/util/Date;

    .line 137
    .line 138
    invoke-direct {v3, v1, v2}, Ljava/util/Date;-><init>(J)V

    .line 139
    .line 140
    .line 141
    move-object v14, v3

    .line 142
    goto :goto_4

    .line 143
    :cond_4
    const/4 v1, 0x0

    .line 144
    move-object v14, v1

    .line 145
    :goto_4
    const-string v1, "subscription"

    .line 146
    .line 147
    sget-object v2, LL0/g;->k:LL0/g$a;

    .line 148
    .line 149
    invoke-interface {v0, v1, v2}, Lc4/a;->q(Ljava/lang/String;LX3/a;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    move-object v15, v1

    .line 154
    check-cast v15, LL0/g;

    .line 155
    .line 156
    const-string v1, "ext_trial_info"

    .line 157
    .line 158
    sget-object v2, LL0/a;->j:LL0/a$a;

    .line 159
    .line 160
    invoke-interface {v0, v1, v2}, Lc4/a;->q(Ljava/lang/String;LX3/a;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    move-object/from16 v16, v0

    .line 165
    .line 166
    check-cast v16, LL0/a;

    .line 167
    .line 168
    new-instance v0, LL0/f;

    .line 169
    .line 170
    move-object v3, v0

    .line 171
    invoke-direct/range {v3 .. v16}, LL0/f;-><init>(LL0/e;LL0/c;Ljava/lang/String;Ljava/lang/String;LL0/d;IIZZLjava/lang/String;Ljava/util/Date;LL0/g;LL0/a;)V

    .line 172
    .line 173
    .line 174
    return-object v0
.end method
