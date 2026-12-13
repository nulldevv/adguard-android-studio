.class public final Lu/a;
.super Ljava/lang/Object;
.source "DeviceManager.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lu/a$a;,
        Lu/a$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001:\u0002\u0005\u000bB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\u000f\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "Lu/a;",
        "",
        "<init>",
        "()V",
        "Lu/a$b;",
        "a",
        "Lu/a$b;",
        "getDeviceBrand",
        "()Lu/a$b;",
        "deviceBrand",
        "Lu/a$a;",
        "b",
        "Lu/a$a;",
        "getAndroidVersion",
        "()Lu/a$a;",
        "androidVersion",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lu/a$b;

.field public final b:Lu/a$a;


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
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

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
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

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
    sget-object v0, Lu/a$b;->Samsung:Lu/a$b;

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
    sget-object v0, Lu/a$b;->Honor:Lu/a$b;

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
    sget-object v0, Lu/a$b;->Vivo:Lu/a$b;

    .line 82
    .line 83
    goto/16 :goto_1

    .line 84
    .line 85
    :sswitch_4
    const-string/jumbo v1, "sony"

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-nez v0, :cond_3

    .line 93
    .line 94
    goto/16 :goto_0

    .line 95
    .line 96
    :cond_3
    sget-object v0, Lu/a$b;->Sony:Lu/a$b;

    .line 97
    .line 98
    goto/16 :goto_1

    .line 99
    .line 100
    :sswitch_5
    const-string v1, "poco"

    .line 101
    .line 102
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-nez v0, :cond_6

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :sswitch_6
    const-string v1, "oppo"

    .line 110
    .line 111
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-nez v0, :cond_4

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_4
    sget-object v0, Lu/a$b;->Oppo:Lu/a$b;

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :sswitch_7
    const-string v1, "motorola"

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-nez v0, :cond_5

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_5
    sget-object v0, Lu/a$b;->Motorola:Lu/a$b;

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :sswitch_8
    const-string/jumbo v1, "xiaomi"

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-nez v0, :cond_6

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_6
    sget-object v0, Lu/a$b;->Xiaomi:Lu/a$b;

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :sswitch_9
    const-string v1, "realme"

    .line 147
    .line 148
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-nez v0, :cond_7

    .line 153
    .line 154
    goto :goto_0

    .line 155
    :cond_7
    sget-object v0, Lu/a$b;->Realme:Lu/a$b;

    .line 156
    .line 157
    goto :goto_1

    .line 158
    :sswitch_a
    const-string v1, "huawei"

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    if-nez v0, :cond_8

    .line 165
    .line 166
    goto :goto_0

    .line 167
    :cond_8
    sget-object v0, Lu/a$b;->Huawei:Lu/a$b;

    .line 168
    .line 169
    goto :goto_1

    .line 170
    :sswitch_b
    const-string v1, "google"

    .line 171
    .line 172
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    if-nez v0, :cond_9

    .line 177
    .line 178
    goto :goto_0

    .line 179
    :cond_9
    sget-object v0, Lu/a$b;->Google:Lu/a$b;

    .line 180
    .line 181
    goto :goto_1

    .line 182
    :sswitch_c
    const-string v1, "oneplus"

    .line 183
    .line 184
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    if-nez v0, :cond_a

    .line 189
    .line 190
    :goto_0
    sget-object v0, Lu/a$b;->Other:Lu/a$b;

    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_a
    sget-object v0, Lu/a$b;->OnePlus:Lu/a$b;

    .line 194
    .line 195
    :goto_1
    iput-object v0, p0, Lu/a;->a:Lu/a$b;

    .line 196
    .line 197
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 198
    .line 199
    packed-switch v0, :pswitch_data_0

    .line 200
    .line 201
    .line 202
    sget-object v0, Lu/a$a;->Other:Lu/a$a;

    .line 203
    .line 204
    goto :goto_2

    .line 205
    :pswitch_0
    sget-object v0, Lu/a$a;->Android_15:Lu/a$a;

    .line 206
    .line 207
    goto :goto_2

    .line 208
    :pswitch_1
    sget-object v0, Lu/a$a;->Android_14:Lu/a$a;

    .line 209
    .line 210
    goto :goto_2

    .line 211
    :pswitch_2
    sget-object v0, Lu/a$a;->Android_13:Lu/a$a;

    .line 212
    .line 213
    goto :goto_2

    .line 214
    :pswitch_3
    sget-object v0, Lu/a$a;->Android_12:Lu/a$a;

    .line 215
    .line 216
    goto :goto_2

    .line 217
    :pswitch_4
    sget-object v0, Lu/a$a;->Android_11:Lu/a$a;

    .line 218
    .line 219
    goto :goto_2

    .line 220
    :pswitch_5
    sget-object v0, Lu/a$a;->Android_10:Lu/a$a;

    .line 221
    .line 222
    goto :goto_2

    .line 223
    :pswitch_6
    sget-object v0, Lu/a$a;->Android_9:Lu/a$a;

    .line 224
    .line 225
    :goto_2
    iput-object v0, p0, Lu/a;->b:Lu/a$a;

    .line 226
    .line 227
    return-void

    .line 228
    nop

    .line 229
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
