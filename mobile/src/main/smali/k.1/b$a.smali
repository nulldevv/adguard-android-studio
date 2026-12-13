.class public final Lk/b$a;
.super Ljava/lang/Object;
.source "RawData.kt"

# interfaces
.implements LX3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX3/a<",
        "Lk/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lk/b$a;",
        "LX3/a;",
        "Lk/b;",
        "<init>",
        "()V",
        "Lc4/a;",
        "view",
        "b",
        "(Lc4/a;)Lk/b;",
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
    invoke-direct {p0}, Lk/b$a;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lc4/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lk/b$a;->b(Lc4/a;)Lk/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lc4/a;)Lk/b;
    .locals 25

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
    const-string v1, "cb_filter_default"

    .line 10
    .line 11
    sget-object v2, Lk/b$a$f;->e:Lk/b$a$f;

    .line 12
    .line 13
    invoke-interface {v0, v1, v2}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-static {v1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    move-object v6, v1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object v6, v2

    .line 27
    :goto_0
    const-string v1, "cb_filter_custom"

    .line 28
    .line 29
    sget-object v3, Lk/b$a$b;->e:Lk/b$a$b;

    .line 30
    .line 31
    invoke-interface {v0, v1, v3}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    invoke-static {v1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    move-object v8, v1

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move-object v8, v2

    .line 44
    :goto_1
    const-string v1, "dns_filter_list"

    .line 45
    .line 46
    sget-object v3, Lk/b$a$d;->e:Lk/b$a$d;

    .line 47
    .line 48
    invoke-interface {v0, v1, v3}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    if-eqz v1, :cond_2

    .line 53
    .line 54
    invoke-static {v1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    move-object v9, v1

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    move-object v9, v2

    .line 61
    :goto_2
    const-string v1, "disabled_apps"

    .line 62
    .line 63
    sget-object v3, Lk/b$a$c;->e:Lk/b$a$c;

    .line 64
    .line 65
    invoke-interface {v0, v1, v3}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    if-eqz v1, :cond_3

    .line 70
    .line 71
    invoke-static {v1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    move-object v13, v1

    .line 76
    goto :goto_3

    .line 77
    :cond_3
    move-object v13, v2

    .line 78
    :goto_3
    const-string/jumbo v1, "user_rules"

    .line 79
    .line 80
    .line 81
    sget-object v3, Lk/b$a$g;->e:Lk/b$a$g;

    .line 82
    .line 83
    invoke-interface {v0, v1, v3}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    if-eqz v1, :cond_4

    .line 88
    .line 89
    invoke-static {v1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    move-object/from16 v16, v1

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_4
    move-object/from16 v16, v2

    .line 97
    .line 98
    :goto_4
    const-string v1, "dns_user_rules"

    .line 99
    .line 100
    sget-object v3, Lk/b$a$e;->e:Lk/b$a$e;

    .line 101
    .line 102
    invoke-interface {v0, v1, v3}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    if-eqz v1, :cond_5

    .line 107
    .line 108
    invoke-static {v1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    move-object/from16 v18, v1

    .line 113
    .line 114
    goto :goto_5

    .line 115
    :cond_5
    move-object/from16 v18, v2

    .line 116
    .line 117
    :goto_5
    const-string v1, "allowlist_rules"

    .line 118
    .line 119
    sget-object v3, Lk/b$a$a;->e:Lk/b$a$a;

    .line 120
    .line 121
    invoke-interface {v0, v1, v3}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    if-eqz v1, :cond_6

    .line 126
    .line 127
    invoke-static {v1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    :cond_6
    move-object/from16 v19, v2

    .line 132
    .line 133
    new-instance v1, Lk/b;

    .line 134
    .line 135
    move-object v3, v1

    .line 136
    const-string v2, "license"

    .line 137
    .line 138
    invoke-interface {v0, v2}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    const-string v2, "cb_filter_default_override"

    .line 143
    .line 144
    invoke-interface {v0, v2}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    const-string v2, "cb_filter_custom_override"

    .line 149
    .line 150
    invoke-interface {v0, v2}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    const-string v2, "dns_filter_list_override"

    .line 155
    .line 156
    invoke-interface {v0, v2}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 157
    .line 158
    .line 159
    move-result-object v10

    .line 160
    const-string v2, "dns_server_id"

    .line 161
    .line 162
    invoke-interface {v0, v2}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 163
    .line 164
    .line 165
    move-result-object v11

    .line 166
    const-string v2, "stealth_mode"

    .line 167
    .line 168
    invoke-interface {v0, v2}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 169
    .line 170
    .line 171
    move-result-object v12

    .line 172
    const-string v2, "browsing_security"

    .line 173
    .line 174
    invoke-interface {v0, v2}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 175
    .line 176
    .line 177
    move-result-object v14

    .line 178
    const-string/jumbo v2, "user_rules_override"

    .line 179
    .line 180
    .line 181
    invoke-interface {v0, v2}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 182
    .line 183
    .line 184
    move-result-object v15

    .line 185
    const-string v2, "dns_user_rules_override"

    .line 186
    .line 187
    invoke-interface {v0, v2}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 188
    .line 189
    .line 190
    move-result-object v17

    .line 191
    const-string v2, "disable_youtube_feature"

    .line 192
    .line 193
    invoke-interface {v0, v2}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 194
    .line 195
    .line 196
    move-result-object v20

    .line 197
    const-string v2, "disable_integration_feature"

    .line 198
    .line 199
    invoke-interface {v0, v2}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 200
    .line 201
    .line 202
    move-result-object v21

    .line 203
    const-string v2, "disable_security_related_features"

    .line 204
    .line 205
    invoke-interface {v0, v2}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 206
    .line 207
    .line 208
    move-result-object v22

    .line 209
    const-string v2, "disable_pause_protection_feature"

    .line 210
    .line 211
    invoke-interface {v0, v2}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 212
    .line 213
    .line 214
    move-result-object v23

    .line 215
    const-string v2, "simplified_ui_mode"

    .line 216
    .line 217
    invoke-interface {v0, v2}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 218
    .line 219
    .line 220
    move-result-object v24

    .line 221
    invoke-direct/range {v3 .. v24}, Lk/b;-><init>(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V

    .line 222
    .line 223
    .line 224
    return-object v1
.end method
