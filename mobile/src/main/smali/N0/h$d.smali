.class public final LN0/h$d;
.super Lkotlin/jvm/internal/r;
.source "PlusManagerBackendSupporterImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN0/h;->q(Ljava/lang/String;)LL0/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LQ3/h;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LQ3/h;",
        "Le7/E;",
        "a",
        "(LQ3/h;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LN0/h;

.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Ljava/lang/Void;

.field public final synthetic l:Ljava/lang/Void;


# direct methods
.method public constructor <init>(LN0/h;ILjava/lang/String;Ljava/lang/Void;Ljava/lang/Void;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN0/h$d;->e:LN0/h;

    .line 2
    .line 3
    iput p2, p0, LN0/h$d;->i:I

    .line 4
    .line 5
    iput-object p3, p0, LN0/h$d;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, LN0/h$d;->k:Ljava/lang/Void;

    .line 8
    .line 9
    iput-object p5, p0, LN0/h$d;->l:Ljava/lang/Void;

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
.method public final a(LQ3/h;)V
    .locals 3

    .line 1
    const-string v0, "$this$post"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN0/h$d;->e:LN0/h;

    .line 7
    .line 8
    invoke-static {v0}, LN0/h;->e(LN0/h;)LD1/h;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, LD1/h;->Y()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1, v0}, LQ3/h;->e(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget v0, p0, LN0/h$d;->i:I

    .line 20
    .line 21
    invoke-virtual {p1, v0}, LQ3/h;->i(I)V

    .line 22
    .line 23
    .line 24
    iget v0, p0, LN0/h$d;->i:I

    .line 25
    .line 26
    invoke-virtual {p1, v0}, LQ3/h;->c(I)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, LN0/h$d;->e:LN0/h;

    .line 30
    .line 31
    invoke-static {v0}, LN0/h;->g(LN0/h;)La1/a;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-interface {v0}, La1/a;->I4()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-string v1, "app_id"

    .line 40
    .line 41
    invoke-virtual {p1, v1, v0}, LQ3/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sget-object v0, LT3/c;->a:LT3/c;

    .line 45
    .line 46
    iget-object v1, p0, LN0/h$d;->e:LN0/h;

    .line 47
    .line 48
    invoke-static {v1}, LN0/h;->d(LN0/h;)Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, LT3/c;->e(Landroid/content/Context;)Landroid/content/pm/PackageInfo;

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
    invoke-virtual {p1, v2, v0}, LQ3/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const-string v0, "license_key"

    .line 69
    .line 70
    iget-object v2, p0, LN0/h$d;->j:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {p1, v0, v2}, LQ3/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    iget-object v0, p0, LN0/h$d;->e:LN0/h;

    .line 76
    .line 77
    invoke-static {v0}, LN0/h;->f(LN0/h;)LF5/f;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0}, LF5/f;->a()LF5/e;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, LF5/e;->c()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const-string v2, "locale"

    .line 90
    .line 91
    invoke-virtual {p1, v2, v0}, LQ3/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, LN0/h$d;->k:Ljava/lang/Void;

    .line 95
    .line 96
    check-cast v0, Ljava/lang/String;

    .line 97
    .line 98
    const-string v2, "purchase_token"

    .line 99
    .line 100
    invoke-virtual {p1, v2, v0}, LQ3/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, LN0/h$d;->l:Ljava/lang/Void;

    .line 104
    .line 105
    check-cast v0, Ljava/lang/String;

    .line 106
    .line 107
    const-string v2, "store_name"

    .line 108
    .line 109
    invoke-virtual {p1, v2, v0}, LQ3/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    iget-object v0, p0, LN0/h$d;->e:LN0/h;

    .line 113
    .line 114
    invoke-static {v0}, LN0/h;->g(LN0/h;)La1/a;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-interface {v0}, La1/a;->jb()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    const-string/jumbo v2, "webmaster_id"

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, v2, v0}, LQ3/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    iget-object v0, p0, LN0/h$d;->e:LN0/h;

    .line 129
    .line 130
    invoke-static {v0}, LN0/h;->g(LN0/h;)La1/a;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-interface {v0}, La1/a;->Z1()Ljava/lang/Integer;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    if-eqz v0, :cond_1

    .line 139
    .line 140
    invoke-virtual {v0}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    :cond_1
    const-string v0, "coupon_id"

    .line 145
    .line 146
    invoke-virtual {p1, v0, v1}, LQ3/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    sget-object v0, LY2/a;->a:LY2/a;

    .line 150
    .line 151
    invoke-virtual {v0}, LY2/a;->a()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    const-string v1, "device_name"

    .line 156
    .line 157
    invoke-virtual {p1, v1, v0}, LQ3/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    iget-object v0, p0, LN0/h$d;->e:LN0/h;

    .line 161
    .line 162
    invoke-static {v0}, LN0/h;->g(LN0/h;)La1/a;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-interface {v0}, La1/a;->N()Z

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    invoke-static {v0}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    const-string v1, "send_tech_interaction_data"

    .line 175
    .line 176
    invoke-virtual {p1, v1, v0}, LQ3/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    iget-object v0, p0, LN0/h$d;->e:LN0/h;

    .line 180
    .line 181
    invoke-static {v0}, LN0/h;->g(LN0/h;)La1/a;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-interface {v0}, La1/a;->f()Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    invoke-static {v0}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    const-string v1, "send_crash_reports"

    .line 194
    .line 195
    invoke-virtual {p1, v1, v0}, LQ3/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    iget-object v0, p0, LN0/h$d;->e:LN0/h;

    .line 199
    .line 200
    invoke-static {v0}, LN0/h;->c(LN0/h;)LN0/a;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-interface {v0}, LN0/a;->isEnabled()Ljava/lang/Boolean;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    if-eqz v0, :cond_2

    .line 209
    .line 210
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    const-string v1, "active_protection_enabled"

    .line 215
    .line 216
    invoke-static {v0}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    invoke-virtual {p1, v1, v0}, LQ3/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    :cond_2
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LQ3/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN0/h$d;->a(LQ3/h;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
