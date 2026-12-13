.class public final LF0/f$a;
.super Ljava/lang/Object;
.source "MobileStatusResponse.kt"

# interfaces
.implements La3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF0/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "La3/a<",
        "LF0/f;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "LF0/f$a;",
        "La3/a;",
        "LF0/f;",
        "<init>",
        "()V",
        "Lf3/a;",
        "view",
        "b",
        "(Lf3/a;)LF0/f;",
        "base_tvRelease"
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
    invoke-direct {p0}, LF0/f$a;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lf3/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF0/f$a;->b(Lf3/a;)LF0/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lf3/a;)LF0/f;
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string/jumbo v1, "view"

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, LF0/e;->Companion:LF0/e$a;

    .line 10
    .line 11
    const-string/jumbo v2, "status"

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v2}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v1, v2}, LF0/e$a;->a(Ljava/lang/String;)LF0/e;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    sget-object v1, LF0/c;->Companion:LF0/c$a;

    .line 23
    .line 24
    const-string v2, "license_status"

    .line 25
    .line 26
    invoke-interface {v0, v2}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, LF0/c$a;->a(Ljava/lang/String;)LF0/c;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    const-string v1, "license_key"

    .line 35
    .line 36
    invoke-interface {v0, v1}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    const-string v1, "license_key_owner"

    .line 41
    .line 42
    invoke-interface {v0, v1}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v7

    .line 46
    sget-object v1, LF0/d;->Companion:LF0/d$a;

    .line 47
    .line 48
    const-string v2, "license_type"

    .line 49
    .line 50
    invoke-interface {v0, v2}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v1, v2}, LF0/d$a;->a(Ljava/lang/String;)LF0/d;

    .line 55
    .line 56
    .line 57
    move-result-object v8

    .line 58
    const-string v1, "license_devices_count"

    .line 59
    .line 60
    invoke-interface {v0, v1}, Lf3/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    const/4 v2, 0x0

    .line 65
    if-eqz v1, :cond_0

    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    move v9, v1

    .line 72
    goto :goto_0

    .line 73
    :cond_0
    move v9, v2

    .line 74
    :goto_0
    const-string v1, "license_max_devices_count"

    .line 75
    .line 76
    invoke-interface {v0, v1}, Lf3/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    if-eqz v1, :cond_1

    .line 81
    .line 82
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    move v10, v1

    .line 87
    goto :goto_1

    .line 88
    :cond_1
    move v10, v2

    .line 89
    :goto_1
    const-string v1, "lifetime"

    .line 90
    .line 91
    invoke-interface {v0, v1}, Lf3/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    if-eqz v1, :cond_2

    .line 96
    .line 97
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    move v11, v1

    .line 102
    goto :goto_2

    .line 103
    :cond_2
    move v11, v2

    .line 104
    :goto_2
    const-string v1, "license_trial"

    .line 105
    .line 106
    invoke-interface {v0, v1}, Lf3/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    if-eqz v1, :cond_3

    .line 111
    .line 112
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    move v12, v1

    .line 117
    goto :goto_3

    .line 118
    :cond_3
    move v12, v2

    .line 119
    :goto_3
    const-string v1, "country_code"

    .line 120
    .line 121
    invoke-interface {v0, v1}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v13

    .line 125
    const-string v1, "expiration_time_millis"

    .line 126
    .line 127
    invoke-interface {v0, v1}, Lf3/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    if-eqz v1, :cond_4

    .line 132
    .line 133
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 134
    .line 135
    .line 136
    move-result-wide v1

    .line 137
    new-instance v3, Ljava/util/Date;

    .line 138
    .line 139
    invoke-direct {v3, v1, v2}, Ljava/util/Date;-><init>(J)V

    .line 140
    .line 141
    .line 142
    move-object v14, v3

    .line 143
    goto :goto_4

    .line 144
    :cond_4
    const/4 v1, 0x0

    .line 145
    move-object v14, v1

    .line 146
    :goto_4
    const-string/jumbo v1, "subscription"

    .line 147
    .line 148
    .line 149
    sget-object v2, LF0/g;->k:LF0/g$a;

    .line 150
    .line 151
    invoke-interface {v0, v1, v2}, Lf3/a;->p(Ljava/lang/String;La3/a;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    move-object v15, v1

    .line 156
    check-cast v15, LF0/g;

    .line 157
    .line 158
    const-string v1, "ext_trial_info"

    .line 159
    .line 160
    sget-object v2, LF0/a;->j:LF0/a$a;

    .line 161
    .line 162
    invoke-interface {v0, v1, v2}, Lf3/a;->p(Ljava/lang/String;La3/a;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    move-object/from16 v16, v0

    .line 167
    .line 168
    check-cast v16, LF0/a;

    .line 169
    .line 170
    new-instance v0, LF0/f;

    .line 171
    .line 172
    move-object v3, v0

    .line 173
    invoke-direct/range {v3 .. v16}, LF0/f;-><init>(LF0/e;LF0/c;Ljava/lang/String;Ljava/lang/String;LF0/d;IIZZLjava/lang/String;Ljava/util/Date;LF0/g;LF0/a;)V

    .line 174
    .line 175
    .line 176
    return-object v0
.end method
