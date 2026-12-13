.class public final Lo4/m$a;
.super Ljava/lang/Object;
.source "SwitchTextIconSyncWrapper.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo4/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0099\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0008\u0001\u0010\t\u001a\u00020\u00082\u0008\u0008\u0001\u0010\n\u001a\u00020\u00082\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u000e0\r2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u000e0\r2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0006\u0012\u0004\u0018\u00010\u00130\r2\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u0015\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001b"
    }
    d2 = {
        "Lo4/m$a;",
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
        "",
        "initialText",
        "Lkotlin/Function1;",
        "Lm6/E;",
        "textSetter",
        "Landroid/graphics/drawable/Drawable;",
        "initialIcon",
        "iconSetter",
        "Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;",
        "findViewById",
        "Lkotlin/Function0;",
        "",
        "getParentEnabled",
        "Lo4/m;",
        "a",
        "(Landroid/content/Context;Landroid/util/AttributeSet;IILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;)Lo4/m;",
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
    invoke-direct {p0}, Lo4/m$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Landroid/util/AttributeSet;IILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;)Lo4/m;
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
            "Ljava/lang/CharSequence;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/CharSequence;",
            "Lm6/E;",
            ">;",
            "Landroid/graphics/drawable/Drawable;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/graphics/drawable/Drawable;",
            "Lm6/E;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;",
            ">;",
            "LB6/a<",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lo4/m;"
        }
    .end annotation

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "textSetter"

    .line 9
    .line 10
    move-object/from16 v14, p6

    .line 11
    .line 12
    invoke-static {v14, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "iconSetter"

    .line 16
    .line 17
    move-object/from16 v15, p8

    .line 18
    .line 19
    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "findViewById"

    .line 23
    .line 24
    move-object/from16 v13, p9

    .line 25
    .line 26
    invoke-static {v13, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v0, "getParentEnabled"

    .line 30
    .line 31
    move-object/from16 v12, p10

    .line 32
    .line 33
    invoke-static {v12, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    sget-object v3, Ll2/i;->q:[I

    .line 37
    .line 38
    const-string v0, "Checkable"

    .line 39
    .line 40
    invoke-static {v3, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    new-instance v6, Lo4/m$a$e;

    .line 44
    .line 45
    const/4 v0, 0x0

    .line 46
    invoke-direct {v6, v0}, Lo4/m$a$e;-><init>(Z)V

    .line 47
    .line 48
    .line 49
    move-object/from16 v1, p1

    .line 50
    .line 51
    move-object/from16 v2, p2

    .line 52
    .line 53
    move/from16 v4, p3

    .line 54
    .line 55
    move/from16 v5, p4

    .line 56
    .line 57
    invoke-static/range {v1 .. v6}, LB2/j;->c(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Ljava/lang/Boolean;

    .line 62
    .line 63
    if-eqz v1, :cond_0

    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    :cond_0
    move v9, v0

    .line 70
    new-instance v11, Lkotlin/jvm/internal/F;

    .line 71
    .line 72
    invoke-direct {v11}, Lkotlin/jvm/internal/F;-><init>()V

    .line 73
    .line 74
    .line 75
    new-instance v0, Lkotlin/jvm/internal/F;

    .line 76
    .line 77
    invoke-direct {v0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 78
    .line 79
    .line 80
    sget-object v3, Ll2/i;->F5:[I

    .line 81
    .line 82
    const-string v1, "SyncTextForCheckableViews"

    .line 83
    .line 84
    invoke-static {v3, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    new-instance v6, Lo4/m$a$a;

    .line 88
    .line 89
    invoke-direct {v6, v11, v0}, Lo4/m$a$a;-><init>(Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;)V

    .line 90
    .line 91
    .line 92
    move-object/from16 v1, p1

    .line 93
    .line 94
    move-object/from16 v2, p2

    .line 95
    .line 96
    move/from16 v4, p3

    .line 97
    .line 98
    move/from16 v5, p4

    .line 99
    .line 100
    invoke-static/range {v1 .. v6}, LB2/j;->c(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    new-instance v10, Lkotlin/jvm/internal/F;

    .line 104
    .line 105
    invoke-direct {v10}, Lkotlin/jvm/internal/F;-><init>()V

    .line 106
    .line 107
    .line 108
    new-instance v8, Lkotlin/jvm/internal/F;

    .line 109
    .line 110
    invoke-direct {v8}, Lkotlin/jvm/internal/F;-><init>()V

    .line 111
    .line 112
    .line 113
    sget-object v3, Ll2/i;->C5:[I

    .line 114
    .line 115
    const-string v1, "SyncIconForCheckableViews"

    .line 116
    .line 117
    invoke-static {v3, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    new-instance v6, Lo4/m$a$b;

    .line 121
    .line 122
    invoke-direct {v6, v10, v8}, Lo4/m$a$b;-><init>(Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;)V

    .line 123
    .line 124
    .line 125
    move-object/from16 v1, p1

    .line 126
    .line 127
    invoke-static/range {v1 .. v6}, LB2/j;->c(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    new-instance v6, Lkotlin/jvm/internal/F;

    .line 131
    .line 132
    invoke-direct {v6}, Lkotlin/jvm/internal/F;-><init>()V

    .line 133
    .line 134
    .line 135
    sget-object v3, Ll2/i;->d1:[I

    .line 136
    .line 137
    const-string v5, "EndSwitch"

    .line 138
    .line 139
    invoke-static {v3, v5}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    new-instance v4, Lo4/m$a$c;

    .line 143
    .line 144
    invoke-direct {v4, v6}, Lo4/m$a$c;-><init>(Lkotlin/jvm/internal/F;)V

    .line 145
    .line 146
    .line 147
    move-object/from16 v16, v4

    .line 148
    .line 149
    move/from16 v4, p3

    .line 150
    .line 151
    move-object v7, v5

    .line 152
    move/from16 v5, p4

    .line 153
    .line 154
    move-object/from16 v17, v6

    .line 155
    .line 156
    move-object/from16 v6, v16

    .line 157
    .line 158
    invoke-static/range {v1 .. v6}, LB2/j;->c(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    sget-object v1, Ll2/i;->d1:[I

    .line 162
    .line 163
    invoke-static {v1, v7}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    new-instance v2, Lo4/m$a$d;

    .line 167
    .line 168
    move-object v3, v8

    .line 169
    move-object v8, v2

    .line 170
    move-object v4, v10

    .line 171
    move-object/from16 v10, v17

    .line 172
    .line 173
    move-object v12, v0

    .line 174
    move-object/from16 v13, p5

    .line 175
    .line 176
    move-object/from16 v14, p6

    .line 177
    .line 178
    move-object v15, v4

    .line 179
    move-object/from16 v16, v3

    .line 180
    .line 181
    move-object/from16 v17, p7

    .line 182
    .line 183
    move-object/from16 v18, p8

    .line 184
    .line 185
    move-object/from16 v19, p9

    .line 186
    .line 187
    move-object/from16 v20, p10

    .line 188
    .line 189
    invoke-direct/range {v8 .. v20}, Lo4/m$a$d;-><init>(ZLkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;)V

    .line 190
    .line 191
    .line 192
    move-object/from16 p5, p1

    .line 193
    .line 194
    move-object/from16 p6, p2

    .line 195
    .line 196
    move-object/from16 p7, v1

    .line 197
    .line 198
    move/from16 p8, p3

    .line 199
    .line 200
    move/from16 p9, p4

    .line 201
    .line 202
    move-object/from16 p10, v2

    .line 203
    .line 204
    invoke-static/range {p5 .. p10}, LB2/j;->c(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    check-cast v0, Lo4/m;

    .line 209
    .line 210
    return-object v0
.end method
