.class public final Lw/a;
.super Ljava/lang/Object;
.source "DeviceManager.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw/a$a;,
        Lw/a$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001:\u0002\u0005\u0007B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\r\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u000b\u001a\u0004\u0008\u0005\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "Lw/a;",
        "",
        "<init>",
        "()V",
        "Lw/a$b;",
        "a",
        "Lw/a$b;",
        "b",
        "()Lw/a$b;",
        "deviceBrand",
        "Lw/a$a;",
        "Lw/a$a;",
        "()Lw/a$a;",
        "androidVersion",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lw/a$b;

.field public final b:Lw/a$a;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 5
    .line 6
    const-string v1, "BRAND"

    .line 7
    .line 8
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string/jumbo v1, "toLowerCase(...)"

    .line 18
    .line 19
    .line 20
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    sparse-switch v1, :sswitch_data_0

    .line 28
    .line 29
    .line 30
    goto/16 :goto_0

    .line 31
    .line 32
    :sswitch_0
    const-string v1, "samsung"

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_0

    .line 39
    .line 40
    goto/16 :goto_0

    .line 41
    .line 42
    :cond_0
    sget-object v0, Lw/a$b;->Samsung:Lw/a$b;

    .line 43
    .line 44
    goto/16 :goto_1

    .line 45
    .line 46
    :sswitch_1
    const-string v1, "redmi"

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_6

    .line 53
    .line 54
    goto/16 :goto_0

    .line 55
    .line 56
    :sswitch_2
    const-string v1, "honor"

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_1

    .line 63
    .line 64
    goto/16 :goto_0

    .line 65
    .line 66
    :cond_1
    sget-object v0, Lw/a$b;->Honor:Lw/a$b;

    .line 67
    .line 68
    goto/16 :goto_1

    .line 69
    .line 70
    :sswitch_3
    const-string/jumbo v1, "vivo"

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_2

    .line 78
    .line 79
    goto/16 :goto_0

    .line 80
    .line 81
    :cond_2
    sget-object v0, Lw/a$b;->Vivo:Lw/a$b;

    .line 82
    .line 83
    goto/16 :goto_1

    .line 84
    .line 85
    :sswitch_4
    const-string v1, "sony"

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-nez v0, :cond_3

    .line 92
    .line 93
    goto/16 :goto_0

    .line 94
    .line 95
    :cond_3
    sget-object v0, Lw/a$b;->Sony:Lw/a$b;

    .line 96
    .line 97
    goto/16 :goto_1

    .line 98
    .line 99
    :sswitch_5
    const-string v1, "poco"

    .line 100
    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-nez v0, :cond_6

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :sswitch_6
    const-string v1, "oppo"

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-nez v0, :cond_4

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_4
    sget-object v0, Lw/a$b;->Oppo:Lw/a$b;

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :sswitch_7
    const-string v1, "motorola"

    .line 121
    .line 122
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-nez v0, :cond_5

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_5
    sget-object v0, Lw/a$b;->Motorola:Lw/a$b;

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :sswitch_8
    const-string/jumbo v1, "xiaomi"

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-nez v0, :cond_6

    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_6
    sget-object v0, Lw/a$b;->Xiaomi:Lw/a$b;

    .line 143
    .line 144
    goto :goto_1

    .line 145
    :sswitch_9
    const-string v1, "realme"

    .line 146
    .line 147
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-nez v0, :cond_7

    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_7
    sget-object v0, Lw/a$b;->Realme:Lw/a$b;

    .line 155
    .line 156
    goto :goto_1

    .line 157
    :sswitch_a
    const-string v1, "huawei"

    .line 158
    .line 159
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-nez v0, :cond_8

    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_8
    sget-object v0, Lw/a$b;->Huawei:Lw/a$b;

    .line 167
    .line 168
    goto :goto_1

    .line 169
    :sswitch_b
    const-string v1, "google"

    .line 170
    .line 171
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    if-nez v0, :cond_9

    .line 176
    .line 177
    goto :goto_0

    .line 178
    :cond_9
    sget-object v0, Lw/a$b;->Google:Lw/a$b;

    .line 179
    .line 180
    goto :goto_1

    .line 181
    :sswitch_c
    const-string v1, "oneplus"

    .line 182
    .line 183
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-nez v0, :cond_a

    .line 188
    .line 189
    :goto_0
    sget-object v0, Lw/a$b;->Other:Lw/a$b;

    .line 190
    .line 191
    goto :goto_1

    .line 192
    :cond_a
    sget-object v0, Lw/a$b;->OnePlus:Lw/a$b;

    .line 193
    .line 194
    :goto_1
    iput-object v0, p0, Lw/a;->a:Lw/a$b;

    .line 195
    .line 196
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 197
    .line 198
    packed-switch v0, :pswitch_data_0

    .line 199
    .line 200
    .line 201
    sget-object v0, Lw/a$a;->Other:Lw/a$a;

    .line 202
    .line 203
    goto :goto_2

    .line 204
    :pswitch_0
    sget-object v0, Lw/a$a;->Android_15:Lw/a$a;

    .line 205
    .line 206
    goto :goto_2

    .line 207
    :pswitch_1
    sget-object v0, Lw/a$a;->Android_14:Lw/a$a;

    .line 208
    .line 209
    goto :goto_2

    .line 210
    :pswitch_2
    sget-object v0, Lw/a$a;->Android_13:Lw/a$a;

    .line 211
    .line 212
    goto :goto_2

    .line 213
    :pswitch_3
    sget-object v0, Lw/a$a;->Android_12:Lw/a$a;

    .line 214
    .line 215
    goto :goto_2

    .line 216
    :pswitch_4
    sget-object v0, Lw/a$a;->Android_11:Lw/a$a;

    .line 217
    .line 218
    goto :goto_2

    .line 219
    :pswitch_5
    sget-object v0, Lw/a$a;->Android_10:Lw/a$a;

    .line 220
    .line 221
    goto :goto_2

    .line 222
    :pswitch_6
    sget-object v0, Lw/a$a;->Android_9:Lw/a$a;

    .line 223
    .line 224
    :goto_2
    iput-object v0, p0, Lw/a;->b:Lw/a$a;

    .line 225
    .line 226
    return-void

    .line 227
    :sswitch_data_0
    .sparse-switch
        -0x4eb36700 -> :sswitch_c
        -0x49eca1c7 -> :sswitch_b
        -0x47e95e19 -> :sswitch_a
        -0x37ba884a -> :sswitch_9
        -0x2d450b45 -> :sswitch_8
        -0x9085a71 -> :sswitch_7
        0x3427a0 -> :sswitch_6
        0x3496ab -> :sswitch_5
        0x35f527 -> :sswitch_4
        0x373cac -> :sswitch_3
        0x5edac6a -> :sswitch_2
        0x675e5ed -> :sswitch_1
        0x6f28bffa -> :sswitch_0
    .end sparse-switch

    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    :pswitch_data_0
    .packed-switch 0x1c
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a()Lw/a$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lw/a;->b:Lw/a$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Lw/a$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lw/a;->a:Lw/a$b;

    .line 2
    .line 3
    return-object v0
.end method
