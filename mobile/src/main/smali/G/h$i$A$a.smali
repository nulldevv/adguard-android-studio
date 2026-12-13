.class public final LG/h$i$A$a;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogEvents.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG/h$i$A;->a(Lc4/b;Lcom/adguard/filter/NativeFilterRule;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lc4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lc4/b;",
        "ruleView",
        "Le7/E;",
        "a",
        "(Lc4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/filter/NativeFilterRule;


# direct methods
.method public constructor <init>(Lcom/adguard/filter/NativeFilterRule;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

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
.method public final a(Lc4/b;)V
    .locals 2

    .line 1
    const-string v0, "ruleView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/adguard/filter/NativeFilterRule;->type:Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    :cond_0
    const-string v0, "INVALID_RULE"

    .line 19
    .line 20
    :cond_1
    const-string/jumbo v1, "type"

    .line 21
    .line 22
    .line 23
    invoke-interface {p1, v1, v0}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 27
    .line 28
    iget v0, v0, Lcom/adguard/filter/NativeFilterRule;->filterListId:I

    .line 29
    .line 30
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v1, "filterListId"

    .line 35
    .line 36
    invoke-interface {p1, v1, v0}, Lc4/b;->j(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 40
    .line 41
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isWhitelist:Z

    .line 42
    .line 43
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v1, "isWhitelist"

    .line 48
    .line 49
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 53
    .line 54
    iget-object v0, v0, Lcom/adguard/filter/NativeFilterRule;->ruleText:Ljava/lang/String;

    .line 55
    .line 56
    if-nez v0, :cond_2

    .line 57
    .line 58
    const-string v0, ""

    .line 59
    .line 60
    :cond_2
    const-string v1, "ruleText"

    .line 61
    .line 62
    invoke-interface {p1, v1, v0}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 66
    .line 67
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isPopup:Z

    .line 68
    .line 69
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const-string v1, "isPopup"

    .line 74
    .line 75
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 79
    .line 80
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isReplace:Z

    .line 81
    .line 82
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    const-string v1, "isReplace"

    .line 87
    .line 88
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 92
    .line 93
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isUrlTransform:Z

    .line 94
    .line 95
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    const-string v1, "isUrlTransform"

    .line 100
    .line 101
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 102
    .line 103
    .line 104
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 105
    .line 106
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isElemhide:Z

    .line 107
    .line 108
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    const-string v1, "isElemhide"

    .line 113
    .line 114
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 115
    .line 116
    .line 117
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 118
    .line 119
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isContent:Z

    .line 120
    .line 121
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    const-string v1, "isContent"

    .line 126
    .line 127
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 128
    .line 129
    .line 130
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 131
    .line 132
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isGenericHide:Z

    .line 133
    .line 134
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    const-string v1, "isGenericHide"

    .line 139
    .line 140
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 141
    .line 142
    .line 143
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 144
    .line 145
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isGenericBlock:Z

    .line 146
    .line 147
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    const-string v1, "isGenericBlock"

    .line 152
    .line 153
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 154
    .line 155
    .line 156
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 157
    .line 158
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isUrlBlock:Z

    .line 159
    .line 160
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    const-string v1, "isUrlBlock"

    .line 165
    .line 166
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 167
    .line 168
    .line 169
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 170
    .line 171
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isJsInject:Z

    .line 172
    .line 173
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    const-string v1, "isJsInject"

    .line 178
    .line 179
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 180
    .line 181
    .line 182
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 183
    .line 184
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isConnectionRule:Z

    .line 185
    .line 186
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    const-string v1, "isConnectionRule"

    .line 191
    .line 192
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 193
    .line 194
    .line 195
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 196
    .line 197
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isStealth:Z

    .line 198
    .line 199
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    const-string v1, "isStealth"

    .line 204
    .line 205
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 206
    .line 207
    .line 208
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 209
    .line 210
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isCookie:Z

    .line 211
    .line 212
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    const-string v1, "isCookie"

    .line 217
    .line 218
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 219
    .line 220
    .line 221
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 222
    .line 223
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isRedirect:Z

    .line 224
    .line 225
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    const-string v1, "isRedirect"

    .line 230
    .line 231
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 232
    .line 233
    .line 234
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 235
    .line 236
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isRemoveParam:Z

    .line 237
    .line 238
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    const-string v1, "isRemoveParam"

    .line 243
    .line 244
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 245
    .line 246
    .line 247
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 248
    .line 249
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isSpecificHide:Z

    .line 250
    .line 251
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    const-string v1, "isSpecificHide"

    .line 256
    .line 257
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 258
    .line 259
    .line 260
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 261
    .line 262
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isRemoveHeader:Z

    .line 263
    .line 264
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    const-string v1, "isRemoveHeader"

    .line 269
    .line 270
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 271
    .line 272
    .line 273
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 274
    .line 275
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isHls:Z

    .line 276
    .line 277
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    const-string v1, "isHls"

    .line 282
    .line 283
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 284
    .line 285
    .line 286
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 287
    .line 288
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isJsonprune:Z

    .line 289
    .line 290
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    const-string v1, "isJsonprune"

    .line 295
    .line 296
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 297
    .line 298
    .line 299
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 300
    .line 301
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isPermissions:Z

    .line 302
    .line 303
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    const-string v1, "isPermissions"

    .line 308
    .line 309
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 310
    .line 311
    .line 312
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 313
    .line 314
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isCsp:Z

    .line 315
    .line 316
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    const-string v1, "isCsp"

    .line 321
    .line 322
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 323
    .line 324
    .line 325
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 326
    .line 327
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isReferrerPolicy:Z

    .line 328
    .line 329
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    const-string v1, "isReferrerPolicy"

    .line 334
    .line 335
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 336
    .line 337
    .line 338
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 339
    .line 340
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isExtension:Z

    .line 341
    .line 342
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    const-string v1, "isExtension"

    .line 347
    .line 348
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 349
    .line 350
    .line 351
    iget-object v0, p0, LG/h$i$A$a;->e:Lcom/adguard/filter/NativeFilterRule;

    .line 352
    .line 353
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isXmlprune:Z

    .line 354
    .line 355
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    const-string v1, "isXmlprune"

    .line 360
    .line 361
    invoke-interface {p1, v1, v0}, Lc4/b;->o(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 362
    .line 363
    .line 364
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lc4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LG/h$i$A$a;->a(Lc4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
