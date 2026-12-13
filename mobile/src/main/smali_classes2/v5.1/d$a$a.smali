.class public final Lv5/d$a$a;
.super Lkotlin/jvm/internal/r;
.source "EditWrapper.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv5/d$a;->a(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)Lv5/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroid/content/res/TypedArray;",
        "Lv5/d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroid/content/res/TypedArray;",
        "Lv5/d;",
        "a",
        "(Landroid/content/res/TypedArray;)Lv5/d;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroid/content/Context;

.field public final synthetic i:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Integer;",
            "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;",
            "Le7/E;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;",
            ">;",
            "Lt7/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lv5/d$a$a;->e:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lv5/d$a$a;->i:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    iput-object p3, p0, Lv5/d$a$a;->j:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    iput-object p4, p0, Lv5/d$a$a;->k:Lt7/a;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/res/TypedArray;)Lv5/d;
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    const-string v1, "$this$useStyledAttributes"

    .line 6
    .line 7
    invoke-static {v8, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v9, v0, Lv5/d$a$a;->e:Landroid/content/Context;

    .line 11
    .line 12
    sget v1, Li3/j;->F0:I

    .line 13
    .line 14
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v10

    .line 18
    sget v1, Li3/j;->K0:I

    .line 19
    .line 20
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v11

    .line 24
    sget v1, Li3/j;->I0:I

    .line 25
    .line 26
    const/4 v12, 0x0

    .line 27
    invoke-virtual {v8, v1, v12}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 28
    .line 29
    .line 30
    move-result v13

    .line 31
    sget v1, Li3/j;->J0:I

    .line 32
    .line 33
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v14

    .line 37
    sget v1, Li3/j;->H0:I

    .line 38
    .line 39
    const/4 v15, 0x1

    .line 40
    invoke-virtual {v8, v1, v15}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 41
    .line 42
    .line 43
    move-result v16

    .line 44
    sget v1, Li3/j;->G0:I

    .line 45
    .line 46
    invoke-virtual {v8, v1, v15}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 47
    .line 48
    .line 49
    move-result v17

    .line 50
    sget v1, Li3/j;->T0:I

    .line 51
    .line 52
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 53
    .line 54
    .line 55
    move-result-object v18

    .line 56
    sget v2, Li3/j;->Y0:I

    .line 57
    .line 58
    iget-object v3, v0, Lv5/d$a$a;->e:Landroid/content/Context;

    .line 59
    .line 60
    sget v4, Li3/b;->f0:I

    .line 61
    .line 62
    const/16 v6, 0x8

    .line 63
    .line 64
    const/4 v7, 0x0

    .line 65
    const/4 v5, 0x0

    .line 66
    move-object/from16 v1, p1

    .line 67
    .line 68
    invoke-static/range {v1 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/o;->c(Landroid/content/res/TypedArray;ILandroid/content/Context;IIILjava/lang/Object;)F

    .line 69
    .line 70
    .line 71
    move-result v19

    .line 72
    sget v1, Li3/j;->V0:I

    .line 73
    .line 74
    invoke-virtual {v8, v1, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 75
    .line 76
    .line 77
    move-result v20

    .line 78
    sget v1, Li3/j;->U0:I

    .line 79
    .line 80
    invoke-virtual {v8, v1, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 81
    .line 82
    .line 83
    move-result v26

    .line 84
    sget v1, Li3/j;->Z0:I

    .line 85
    .line 86
    invoke-virtual {v8, v1, v15}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 87
    .line 88
    .line 89
    move-result v15

    .line 90
    sget v1, Li3/j;->S0:I

    .line 91
    .line 92
    invoke-virtual {v8, v1, v12}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 93
    .line 94
    .line 95
    move-result v27

    .line 96
    sget v1, Li3/j;->P0:I

    .line 97
    .line 98
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 99
    .line 100
    .line 101
    move-result-object v28

    .line 102
    sget v1, Li3/j;->O0:I

    .line 103
    .line 104
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 105
    .line 106
    .line 107
    move-result-object v29

    .line 108
    sget v1, Li3/j;->N0:I

    .line 109
    .line 110
    invoke-virtual {v8, v1, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 111
    .line 112
    .line 113
    move-result v30

    .line 114
    sget v1, Li3/j;->Q0:I

    .line 115
    .line 116
    invoke-virtual {v8, v1, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 117
    .line 118
    .line 119
    move-result v31

    .line 120
    sget v1, Li3/j;->W0:I

    .line 121
    .line 122
    invoke-virtual {v8, v1, v12}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    if-lez v2, :cond_0

    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_0
    const/4 v1, 0x0

    .line 138
    :goto_0
    if-eqz v1, :cond_1

    .line 139
    .line 140
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    :goto_1
    move/from16 v32, v1

    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_1
    const v1, 0x7fffffff

    .line 148
    .line 149
    .line 150
    goto :goto_1

    .line 151
    :goto_2
    sget v1, Li3/j;->X0:I

    .line 152
    .line 153
    invoke-virtual {v8, v1, v12}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 154
    .line 155
    .line 156
    move-result v21

    .line 157
    sget v1, Li3/j;->R0:I

    .line 158
    .line 159
    invoke-virtual {v8, v1, v12}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 160
    .line 161
    .line 162
    move-result v22

    .line 163
    iget-object v1, v0, Lv5/d$a$a;->i:Lkotlin/jvm/functions/Function1;

    .line 164
    .line 165
    move-object/from16 v23, v1

    .line 166
    .line 167
    iget-object v1, v0, Lv5/d$a$a;->j:Lkotlin/jvm/functions/Function1;

    .line 168
    .line 169
    move-object/from16 v24, v1

    .line 170
    .line 171
    iget-object v1, v0, Lv5/d$a$a;->k:Lt7/a;

    .line 172
    .line 173
    move-object/from16 v25, v1

    .line 174
    .line 175
    new-instance v33, Lv5/d;

    .line 176
    .line 177
    move-object/from16 v1, v33

    .line 178
    .line 179
    move-object/from16 v2, p1

    .line 180
    .line 181
    move-object v3, v9

    .line 182
    move-object v4, v10

    .line 183
    move-object v5, v11

    .line 184
    move v6, v13

    .line 185
    move-object v7, v14

    .line 186
    move/from16 v8, v16

    .line 187
    .line 188
    move/from16 v9, v17

    .line 189
    .line 190
    move-object/from16 v10, v18

    .line 191
    .line 192
    move/from16 v11, v19

    .line 193
    .line 194
    move/from16 v12, v20

    .line 195
    .line 196
    move/from16 v13, v26

    .line 197
    .line 198
    move v14, v15

    .line 199
    move/from16 v15, v27

    .line 200
    .line 201
    move-object/from16 v16, v28

    .line 202
    .line 203
    move-object/from16 v17, v29

    .line 204
    .line 205
    move/from16 v18, v30

    .line 206
    .line 207
    move/from16 v19, v31

    .line 208
    .line 209
    move/from16 v20, v32

    .line 210
    .line 211
    invoke-direct/range {v1 .. v25}, Lv5/d;-><init>(Landroid/content/res/TypedArray;Landroid/content/Context;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/lang/CharSequence;IZLandroid/content/res/ColorStateList;FIIIZLandroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;IIIIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)V

    .line 212
    .line 213
    .line 214
    return-object v33
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/content/res/TypedArray;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lv5/d$a$a;->a(Landroid/content/res/TypedArray;)Lv5/d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
