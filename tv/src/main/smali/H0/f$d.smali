.class public final LH0/f$d;
.super Lkotlin/jvm/internal/r;
.source "PlusManagerBackendSupporterImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH0/f;->q(Ljava/lang/String;)LF0/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LT2/h;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LT2/h;",
        "Lm6/E;",
        "a",
        "(LT2/h;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LH0/f;

.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Ljava/lang/Void;

.field public final synthetic l:Ljava/lang/Void;


# direct methods
.method public constructor <init>(LH0/f;ILjava/lang/String;Ljava/lang/Void;Ljava/lang/Void;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH0/f$d;->e:LH0/f;

    .line 2
    .line 3
    iput p2, p0, LH0/f$d;->i:I

    .line 4
    .line 5
    iput-object p3, p0, LH0/f$d;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, LH0/f$d;->k:Ljava/lang/Void;

    .line 8
    .line 9
    iput-object p5, p0, LH0/f$d;->l:Ljava/lang/Void;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(LT2/h;)V
    .locals 3

    .line 1
    const-string v0, "$this$post"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LH0/f$d;->e:LH0/f;

    .line 7
    .line 8
    invoke-static {v0}, LH0/f;->e(LH0/f;)Ls1/h;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ls1/h;->C()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1, v0}, LT2/h;->e(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget v0, p0, LH0/f$d;->i:I

    .line 20
    .line 21
    invoke-virtual {p1, v0}, LT2/h;->i(I)V

    .line 22
    .line 23
    .line 24
    iget v0, p0, LH0/f$d;->i:I

    .line 25
    .line 26
    invoke-virtual {p1, v0}, LT2/h;->c(I)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, LH0/f$d;->e:LH0/f;

    .line 30
    .line 31
    invoke-static {v0}, LH0/f;->g(LH0/f;)LU0/a;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-interface {v0}, LU0/a;->A0()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-string v1, "app_id"

    .line 40
    .line 41
    invoke-virtual {p1, v1, v0}, LT2/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sget-object v0, LW2/c;->a:LW2/c;

    .line 45
    .line 46
    iget-object v1, p0, LH0/f$d;->e:LH0/f;

    .line 47
    .line 48
    invoke-static {v1}, LH0/f;->d(LH0/f;)Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, LW2/c;->e(Landroid/content/Context;)Landroid/content/pm/PackageInfo;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const/4 v1, 0x0

    .line 57
    if-eqz v0, :cond_0

    .line 58
    .line 59
    iget-object v0, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    move-object v0, v1

    .line 63
    :goto_0
    const-string v2, "app_version"

    .line 64
    .line 65
    invoke-virtual {p1, v2, v0}, LT2/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const-string v0, "license_key"

    .line 69
    .line 70
    iget-object v2, p0, LH0/f$d;->j:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {p1, v0, v2}, LT2/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    iget-object v0, p0, LH0/f$d;->e:LH0/f;

    .line 76
    .line 77
    invoke-static {v0}, LH0/f;->f(LH0/f;)LB4/f;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0}, LB4/f;->a()LB4/e;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, LB4/e;->c()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const-string v2, "locale"

    .line 90
    .line 91
    invoke-virtual {p1, v2, v0}, LT2/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, LH0/f$d;->k:Ljava/lang/Void;

    .line 95
    .line 96
    check-cast v0, Ljava/lang/String;

    .line 97
    .line 98
    const-string v2, "purchase_token"

    .line 99
    .line 100
    invoke-virtual {p1, v2, v0}, LT2/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, LH0/f$d;->l:Ljava/lang/Void;

    .line 104
    .line 105
    check-cast v0, Ljava/lang/String;

    .line 106
    .line 107
    const-string/jumbo v2, "store_name"

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1, v2, v0}, LT2/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    iget-object v0, p0, LH0/f$d;->e:LH0/f;

    .line 114
    .line 115
    invoke-static {v0}, LH0/f;->g(LH0/f;)LU0/a;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-interface {v0}, LU0/a;->N1()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    const-string/jumbo v2, "webmaster_id"

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1, v2, v0}, LT2/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    iget-object v0, p0, LH0/f$d;->e:LH0/f;

    .line 130
    .line 131
    invoke-static {v0}, LH0/f;->g(LH0/f;)LU0/a;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-interface {v0}, LU0/a;->P()Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    if-eqz v0, :cond_1

    .line 140
    .line 141
    invoke-virtual {v0}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    :cond_1
    const-string v0, "coupon_id"

    .line 146
    .line 147
    invoke-virtual {p1, v0, v1}, LT2/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    sget-object v0, Ld2/a;->a:Ld2/a;

    .line 151
    .line 152
    invoke-virtual {v0}, Ld2/a;->a()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    const-string v1, "device_name"

    .line 157
    .line 158
    invoke-virtual {p1, v1, v0}, LT2/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    iget-object v0, p0, LH0/f$d;->e:LH0/f;

    .line 162
    .line 163
    invoke-static {v0}, LH0/f;->g(LH0/f;)LU0/a;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-interface {v0}, LU0/a;->m()Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    invoke-static {v0}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    const-string v1, "send_tech_interaction_data"

    .line 176
    .line 177
    invoke-virtual {p1, v1, v0}, LT2/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    iget-object v0, p0, LH0/f$d;->e:LH0/f;

    .line 181
    .line 182
    invoke-static {v0}, LH0/f;->g(LH0/f;)LU0/a;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    invoke-interface {v0}, LU0/a;->f()Z

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    invoke-static {v0}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    const-string v1, "send_crash_reports"

    .line 195
    .line 196
    invoke-virtual {p1, v1, v0}, LT2/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    iget-object v0, p0, LH0/f$d;->e:LH0/f;

    .line 200
    .line 201
    invoke-static {v0}, LH0/f;->c(LH0/f;)LH0/a;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-interface {v0}, LH0/a;->isEnabled()Ljava/lang/Boolean;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    if-eqz v0, :cond_2

    .line 210
    .line 211
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    const-string v1, "active_protection_enabled"

    .line 216
    .line 217
    invoke-static {v0}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-virtual {p1, v1, v0}, LT2/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    :cond_2
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LT2/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LH0/f$d;->a(LT2/h;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
