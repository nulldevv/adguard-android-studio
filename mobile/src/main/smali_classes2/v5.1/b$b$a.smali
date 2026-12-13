.class public final Lv5/b$b$a;
.super Lkotlin/jvm/internal/r;
.source "BottomTextWrapper.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv5/b$b;->a(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)Lv5/b;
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
        "Lv5/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroid/content/res/TypedArray;",
        "Lv5/b;",
        "a",
        "(Landroid/content/res/TypedArray;)Lv5/b;"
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

.field public final synthetic i:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroid/text/TextWatcher;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Integer;",
            "Landroid/widget/TextView;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "Le7/E;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/text/TextWatcher;",
            "Le7/E;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "+",
            "Landroid/widget/TextView;",
            ">;",
            "Lt7/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lv5/b$b$a;->e:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lv5/b$b$a;->i:Lkotlin/jvm/functions/Function2;

    .line 4
    .line 5
    iput-object p3, p0, Lv5/b$b$a;->j:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    iput-object p4, p0, Lv5/b$b$a;->k:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    iput-object p5, p0, Lv5/b$b$a;->l:Lt7/a;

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
.method public final a(Landroid/content/res/TypedArray;)Lv5/b;
    .locals 23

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
    iget-object v9, v0, Lv5/b$b$a;->e:Landroid/content/Context;

    .line 11
    .line 12
    sget v1, Li3/j;->x:I

    .line 13
    .line 14
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 15
    .line 16
    .line 17
    move-result-object v10

    .line 18
    sget v1, Li3/j;->v:I

    .line 19
    .line 20
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 21
    .line 22
    .line 23
    move-result-object v11

    .line 24
    sget v2, Li3/j;->z:I

    .line 25
    .line 26
    iget-object v3, v0, Lv5/b$b$a;->e:Landroid/content/Context;

    .line 27
    .line 28
    sget v4, Li3/b;->h0:I

    .line 29
    .line 30
    const/16 v6, 0x8

    .line 31
    .line 32
    const/4 v7, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    move-object/from16 v1, p1

    .line 35
    .line 36
    invoke-static/range {v1 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/o;->c(Landroid/content/res/TypedArray;ILandroid/content/Context;IIILjava/lang/Object;)F

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    sget v1, Li3/j;->u:I

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    invoke-virtual {v8, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    sget v1, Li3/j;->t:I

    .line 48
    .line 49
    invoke-virtual {v8, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    sget v3, Li3/j;->s:I

    .line 54
    .line 55
    invoke-virtual {v8, v3, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 56
    .line 57
    .line 58
    move-result v12

    .line 59
    sget v3, Li3/j;->q:I

    .line 60
    .line 61
    invoke-virtual {v8, v3, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 62
    .line 63
    .line 64
    move-result v13

    .line 65
    sget v3, Li3/j;->A:I

    .line 66
    .line 67
    invoke-virtual {v8, v3, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 68
    .line 69
    .line 70
    move-result v14

    .line 71
    sget v3, Li3/j;->r:I

    .line 72
    .line 73
    invoke-virtual {v8, v3, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 74
    .line 75
    .line 76
    move-result v15

    .line 77
    iget-object v5, v0, Lv5/b$b$a;->i:Lkotlin/jvm/functions/Function2;

    .line 78
    .line 79
    iget-object v4, v0, Lv5/b$b$a;->j:Lkotlin/jvm/functions/Function1;

    .line 80
    .line 81
    iget-object v3, v0, Lv5/b$b$a;->k:Lkotlin/jvm/functions/Function1;

    .line 82
    .line 83
    move/from16 v16, v15

    .line 84
    .line 85
    iget-object v15, v0, Lv5/b$b$a;->l:Lt7/a;

    .line 86
    .line 87
    move-object/from16 v17, v3

    .line 88
    .line 89
    sget v3, Li3/j;->y:I

    .line 90
    .line 91
    invoke-virtual {v8, v3, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 100
    .line 101
    .line 102
    move-result v18

    .line 103
    const/16 v19, 0x0

    .line 104
    .line 105
    if-eqz v18, :cond_0

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_0
    move-object/from16 v3, v19

    .line 109
    .line 110
    :goto_0
    if-eqz v3, :cond_1

    .line 111
    .line 112
    iget-object v2, v0, Lv5/b$b$a;->e:Landroid/content/Context;

    .line 113
    .line 114
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    move-object/from16 v20, v2

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_1
    move-object/from16 v20, v19

    .line 126
    .line 127
    :goto_1
    sget v2, Li3/j;->w:I

    .line 128
    .line 129
    const/4 v3, 0x0

    .line 130
    invoke-virtual {v8, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    if-eqz v3, :cond_2

    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_2
    move-object/from16 v2, v19

    .line 146
    .line 147
    :goto_2
    if-eqz v2, :cond_3

    .line 148
    .line 149
    iget-object v3, v0, Lv5/b$b$a;->e:Landroid/content/Context;

    .line 150
    .line 151
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    invoke-virtual {v3, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    move-object/from16 v18, v2

    .line 160
    .line 161
    goto :goto_3

    .line 162
    :cond_3
    move-object/from16 v18, v19

    .line 163
    .line 164
    :goto_3
    new-instance v19, Lv5/b;

    .line 165
    .line 166
    move-object/from16 v2, v19

    .line 167
    .line 168
    move-object v3, v9

    .line 169
    move-object/from16 v21, v4

    .line 170
    .line 171
    move-object v4, v10

    .line 172
    move-object/from16 v22, v5

    .line 173
    .line 174
    move-object v5, v11

    .line 175
    move v8, v1

    .line 176
    move v9, v12

    .line 177
    move v10, v13

    .line 178
    move v11, v14

    .line 179
    move/from16 v12, v16

    .line 180
    .line 181
    move-object/from16 v13, v22

    .line 182
    .line 183
    move-object/from16 v14, v21

    .line 184
    .line 185
    move-object v1, v15

    .line 186
    move-object/from16 v15, v17

    .line 187
    .line 188
    move-object/from16 v16, v1

    .line 189
    .line 190
    move-object/from16 v17, v20

    .line 191
    .line 192
    invoke-direct/range {v2 .. v18}, Lv5/b;-><init>(Landroid/content/Context;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FIIIZIILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V

    .line 193
    .line 194
    .line 195
    return-object v19
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/content/res/TypedArray;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lv5/b$b$a;->a(Landroid/content/res/TypedArray;)Lv5/b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
