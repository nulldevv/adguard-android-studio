.class public final Lo4/i$b;
.super Ljava/lang/Object;
.source "DivSwitchWrapper.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo4/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003Jy\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0008\u0001\u0010\t\u001a\u00020\u00082\u0008\u0008\u0001\u0010\n\u001a\u00020\u00082\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u000e0\r2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0006\u0012\u0004\u0018\u00010\u00100\r2\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u0012\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Lo4/i$b;",
        "",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "set",
        "",
        "defStyleAttr",
        "defStyleRes",
        "Landroid/graphics/drawable/Drawable;",
        "initialIcon",
        "Lkotlin/Function1;",
        "Lm6/E;",
        "iconSetter",
        "Landroid/view/View;",
        "findViewById",
        "Lkotlin/Function0;",
        "",
        "getParentEnabled",
        "Lo4/i;",
        "a",
        "(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;)Lo4/i;",
        "common_release"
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
    invoke-direct {p0}, Lo4/i$b;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;)Lo4/i;
    .locals 21
    .param p3    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/StyleRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/util/AttributeSet;",
            "II",
            "Landroid/graphics/drawable/Drawable;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/graphics/drawable/Drawable;",
            "Lm6/E;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "+",
            "Landroid/view/View;",
            ">;",
            "LB6/a<",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lo4/i;"
        }
    .end annotation

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "iconSetter"

    .line 9
    .line 10
    move-object/from16 v14, p6

    .line 11
    .line 12
    invoke-static {v14, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "findViewById"

    .line 16
    .line 17
    move-object/from16 v13, p7

    .line 18
    .line 19
    invoke-static {v13, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "getParentEnabled"

    .line 23
    .line 24
    move-object/from16 v12, p8

    .line 25
    .line 26
    invoke-static {v12, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    sget-object v3, Ll2/i;->q:[I

    .line 30
    .line 31
    const-string v0, "Checkable"

    .line 32
    .line 33
    invoke-static {v3, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    new-instance v6, Lo4/i$b$e;

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-direct {v6, v0}, Lo4/i$b$e;-><init>(Z)V

    .line 40
    .line 41
    .line 42
    move-object/from16 v1, p1

    .line 43
    .line 44
    move-object/from16 v2, p2

    .line 45
    .line 46
    move/from16 v4, p3

    .line 47
    .line 48
    move/from16 v5, p4

    .line 49
    .line 50
    invoke-static/range {v1 .. v6}, LB2/j;->c(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Ljava/lang/Boolean;

    .line 55
    .line 56
    if-eqz v1, :cond_0

    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    :cond_0
    new-instance v8, Lkotlin/jvm/internal/E;

    .line 63
    .line 64
    invoke-direct {v8}, Lkotlin/jvm/internal/E;-><init>()V

    .line 65
    .line 66
    .line 67
    new-instance v9, Lkotlin/jvm/internal/E;

    .line 68
    .line 69
    invoke-direct {v9}, Lkotlin/jvm/internal/E;-><init>()V

    .line 70
    .line 71
    .line 72
    new-instance v10, Lkotlin/jvm/internal/E;

    .line 73
    .line 74
    invoke-direct {v10}, Lkotlin/jvm/internal/E;-><init>()V

    .line 75
    .line 76
    .line 77
    new-instance v11, Lkotlin/jvm/internal/E;

    .line 78
    .line 79
    invoke-direct {v11}, Lkotlin/jvm/internal/E;-><init>()V

    .line 80
    .line 81
    .line 82
    new-instance v16, Lkotlin/jvm/internal/E;

    .line 83
    .line 84
    invoke-direct/range {v16 .. v16}, Lkotlin/jvm/internal/E;-><init>()V

    .line 85
    .line 86
    .line 87
    new-instance v17, Lkotlin/jvm/internal/F;

    .line 88
    .line 89
    invoke-direct/range {v17 .. v17}, Lkotlin/jvm/internal/F;-><init>()V

    .line 90
    .line 91
    .line 92
    sget-object v7, Ll2/i;->d1:[I

    .line 93
    .line 94
    const-string v1, "EndSwitch"

    .line 95
    .line 96
    invoke-static {v7, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    new-instance v18, Lo4/i$b$a;

    .line 100
    .line 101
    move-object/from16 v1, v18

    .line 102
    .line 103
    move-object v2, v8

    .line 104
    move-object v3, v9

    .line 105
    move-object v4, v10

    .line 106
    move-object v5, v11

    .line 107
    move-object/from16 v6, v16

    .line 108
    .line 109
    move-object/from16 v19, v7

    .line 110
    .line 111
    move-object/from16 v7, v17

    .line 112
    .line 113
    invoke-direct/range {v1 .. v7}, Lo4/i$b$a;-><init>(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/F;)V

    .line 114
    .line 115
    .line 116
    move-object/from16 v1, p1

    .line 117
    .line 118
    move-object/from16 v2, p2

    .line 119
    .line 120
    move-object/from16 v3, v19

    .line 121
    .line 122
    move/from16 v4, p3

    .line 123
    .line 124
    move/from16 v5, p4

    .line 125
    .line 126
    move-object/from16 v6, v18

    .line 127
    .line 128
    invoke-static/range {v1 .. v6}, LB2/j;->c(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    new-instance v7, Lkotlin/jvm/internal/F;

    .line 132
    .line 133
    invoke-direct {v7}, Lkotlin/jvm/internal/F;-><init>()V

    .line 134
    .line 135
    .line 136
    sget-object v3, Ll2/i;->X1:[I

    .line 137
    .line 138
    const-string v1, "EndWrapper"

    .line 139
    .line 140
    invoke-static {v3, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    new-instance v6, Lo4/i$b$b;

    .line 144
    .line 145
    invoke-direct {v6, v7}, Lo4/i$b$b;-><init>(Lkotlin/jvm/internal/F;)V

    .line 146
    .line 147
    .line 148
    move-object/from16 v1, p1

    .line 149
    .line 150
    invoke-static/range {v1 .. v6}, LB2/j;->c(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    new-instance v6, Lkotlin/jvm/internal/F;

    .line 154
    .line 155
    invoke-direct {v6}, Lkotlin/jvm/internal/F;-><init>()V

    .line 156
    .line 157
    .line 158
    new-instance v5, Lkotlin/jvm/internal/F;

    .line 159
    .line 160
    invoke-direct {v5}, Lkotlin/jvm/internal/F;-><init>()V

    .line 161
    .line 162
    .line 163
    sget-object v3, Ll2/i;->C5:[I

    .line 164
    .line 165
    const-string v1, "SyncIconForCheckableViews"

    .line 166
    .line 167
    invoke-static {v3, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    new-instance v4, Lo4/i$b$c;

    .line 171
    .line 172
    invoke-direct {v4, v6, v5}, Lo4/i$b$c;-><init>(Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;)V

    .line 173
    .line 174
    .line 175
    move-object/from16 v1, p1

    .line 176
    .line 177
    move-object/from16 v18, v4

    .line 178
    .line 179
    move/from16 v4, p3

    .line 180
    .line 181
    move-object/from16 v19, v5

    .line 182
    .line 183
    move/from16 v5, p4

    .line 184
    .line 185
    move-object/from16 v20, v6

    .line 186
    .line 187
    move-object/from16 v6, v18

    .line 188
    .line 189
    invoke-static/range {v1 .. v6}, LB2/j;->c(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    sget-object v6, Ll2/i;->O0:[I

    .line 193
    .line 194
    const-string v1, "EndDivLine"

    .line 195
    .line 196
    invoke-static {v6, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    new-instance v18, Lo4/i$b$d;

    .line 200
    .line 201
    move-object/from16 v1, v18

    .line 202
    .line 203
    move v2, v0

    .line 204
    move-object/from16 v3, v17

    .line 205
    .line 206
    move-object v4, v8

    .line 207
    move-object v5, v9

    .line 208
    move-object v0, v6

    .line 209
    move-object v6, v10

    .line 210
    move-object v10, v7

    .line 211
    move-object v7, v11

    .line 212
    move-object/from16 v8, v16

    .line 213
    .line 214
    move-object/from16 v9, p1

    .line 215
    .line 216
    move-object/from16 v11, v20

    .line 217
    .line 218
    move-object/from16 v12, v19

    .line 219
    .line 220
    move-object/from16 v13, p5

    .line 221
    .line 222
    move-object/from16 v14, p6

    .line 223
    .line 224
    move-object/from16 v15, p7

    .line 225
    .line 226
    move-object/from16 v16, p8

    .line 227
    .line 228
    invoke-direct/range {v1 .. v16}, Lo4/i$b$d;-><init>(ZLkotlin/jvm/internal/F;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Landroid/content/Context;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;)V

    .line 229
    .line 230
    .line 231
    move-object/from16 v1, p1

    .line 232
    .line 233
    move-object/from16 v2, p2

    .line 234
    .line 235
    move-object v3, v0

    .line 236
    move/from16 v4, p3

    .line 237
    .line 238
    move/from16 v5, p4

    .line 239
    .line 240
    move-object/from16 v6, v18

    .line 241
    .line 242
    invoke-static/range {v1 .. v6}, LB2/j;->c(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    check-cast v0, Lo4/i;

    .line 247
    .line 248
    return-object v0
.end method
