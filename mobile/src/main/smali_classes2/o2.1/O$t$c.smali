.class public final Lo2/O$t$c;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingActions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/O$t;->a(LC4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LD4/s<",
        "Ly4/b;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00020\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "T",
        "LD4/s;",
        "Ly4/b;",
        "Le7/E;",
        "b",
        "(LD4/s;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lo2/O$a;

.field public final synthetic i:LC5/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/c<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Lo2/O$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo2/O$b<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic k:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final synthetic l:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic m:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Lo2/O$a;LC5/c;Lo2/O$b;Ljava/lang/Object;Lt7/a;Landroid/app/Activity;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo2/O$a;",
            "LC5/c<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;",
            "Lo2/O$b<",
            "TT;>;TT;",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Landroid/app/Activity;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo2/O$t$c;->e:Lo2/O$a;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/O$t$c;->i:LC5/c;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/O$t$c;->j:Lo2/O$b;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/O$t$c;->k:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p5, p0, Lo2/O$t$c;->l:Lt7/a;

    .line 10
    .line 11
    iput-object p6, p0, Lo2/O$t$c;->m:Landroid/app/Activity;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic a(Lo2/O$a;LC5/c;Lo2/O$b;Ljava/lang/Object;Lt7/a;Landroid/app/Activity;Landroid/view/View;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lo2/O$t$c;->c(Lo2/O$a;LC5/c;Lo2/O$b;Ljava/lang/Object;Lt7/a;Landroid/app/Activity;Landroid/view/View;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lo2/O$a;LC5/c;Lo2/O$b;Ljava/lang/Object;Lt7/a;Landroid/app/Activity;Landroid/view/View;Ly4/b;)V
    .locals 14

    .line 1
    move-object v1, p1

    .line 2
    move-object/from16 v0, p6

    .line 3
    .line 4
    move-object/from16 v3, p7

    .line 5
    .line 6
    const-string v2, "$notes"

    .line 7
    .line 8
    move-object v4, p0

    .line 9
    invoke-static {p0, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v2, "$inputHolder"

    .line 13
    .line 14
    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v2, "$spec"

    .line 18
    .line 19
    move-object/from16 v5, p2

    .line 20
    .line 21
    invoke-static {v5, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v2, "$activity"

    .line 25
    .line 26
    move-object/from16 v6, p5

    .line 27
    .line 28
    invoke-static {v6, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v2, "view"

    .line 32
    .line 33
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v2, "dialog"

    .line 37
    .line 38
    invoke-static {v3, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    sget v2, Le/f;->F9:I

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Landroid/widget/TextView;

    .line 48
    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0}, Lo2/O$a;->d()Lkotlin/jvm/functions/Function2;

    .line 52
    .line 53
    .line 54
    move-result-object v7

    .line 55
    const/4 v8, 0x0

    .line 56
    const-string v9, "getContext(...)"

    .line 57
    .line 58
    if-eqz v7, :cond_1

    .line 59
    .line 60
    invoke-virtual {p0}, Lo2/O$a;->c()Lkotlin/jvm/functions/Function1;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    if-eqz v7, :cond_0

    .line 65
    .line 66
    invoke-virtual/range {p6 .. p6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object v10

    .line 70
    invoke-static {v10, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v7, v10}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    check-cast v7, Ljava/lang/CharSequence;

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_0
    const/4 v7, 0x0

    .line 81
    :goto_0
    invoke-virtual {v2, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Lo2/O$a;->d()Lkotlin/jvm/functions/Function2;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    invoke-interface {v4, v3, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    check-cast v4, Landroid/text/method/MovementMethod;

    .line 93
    .line 94
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v2, v8}, Landroid/view/View;->setVisibility(I)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_1
    invoke-virtual {p0}, Lo2/O$a;->b()Lkotlin/jvm/functions/Function1;

    .line 102
    .line 103
    .line 104
    move-result-object v7

    .line 105
    if-eqz v7, :cond_2

    .line 106
    .line 107
    invoke-virtual {p0}, Lo2/O$a;->b()Lkotlin/jvm/functions/Function1;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    invoke-virtual/range {p6 .. p6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    invoke-static {v7, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-interface {v4, v7}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    check-cast v4, Ljava/lang/CharSequence;

    .line 123
    .line 124
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v2, v8}, Landroid/view/View;->setVisibility(I)V

    .line 128
    .line 129
    .line 130
    :cond_2
    :goto_1
    sget v2, Le/f;->d6:I

    .line 131
    .line 132
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    move-object v7, v2

    .line 137
    check-cast v7, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 138
    .line 139
    if-eqz v7, :cond_5

    .line 140
    .line 141
    invoke-virtual {p1, v7}, LC5/c;->b(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    sget-object v2, Le7/E;->a:Le7/E;

    .line 145
    .line 146
    invoke-virtual/range {p6 .. p6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    invoke-virtual/range {p2 .. p2}, Lo2/O$b;->b()I

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    const-string v4, "getString(...)"

    .line 159
    .line 160
    invoke-static {v2, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v7, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setLabelText(Ljava/lang/CharSequence;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual/range {p2 .. p2}, Lo2/O$b;->c()Ljava/lang/Integer;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    if-eqz v2, :cond_3

    .line 171
    .line 172
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    invoke-virtual/range {p6 .. p6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    invoke-static {v0, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v7, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setHint(Ljava/lang/CharSequence;)V

    .line 188
    .line 189
    .line 190
    :cond_3
    invoke-virtual/range {p2 .. p2}, Lo2/O$b;->f()Lkotlin/jvm/functions/Function1;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    move-object/from16 v2, p3

    .line 195
    .line 196
    invoke-interface {v0, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    check-cast v0, Ljava/lang/CharSequence;

    .line 201
    .line 202
    invoke-virtual {v7, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 203
    .line 204
    .line 205
    sget-object v0, Lo2/O;->a:Lo2/O;

    .line 206
    .line 207
    invoke-virtual/range {p2 .. p2}, Lo2/O$b;->d()Lo2/O$c;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    invoke-static {v0, v7, v2}, Lo2/O;->a(Lo2/O;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lo2/O$c;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v7}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 215
    .line 216
    .line 217
    move-result-object v8

    .line 218
    if-eqz v8, :cond_4

    .line 219
    .line 220
    const/4 v12, 0x1

    .line 221
    const/4 v13, 0x0

    .line 222
    const-wide/16 v9, 0x0

    .line 223
    .line 224
    const/4 v11, 0x1

    .line 225
    invoke-static/range {v8 .. v13}, LW4/k;->g(Landroid/widget/EditText;JZILjava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    :cond_4
    new-instance v8, Lo2/O$t$c$a;

    .line 229
    .line 230
    move-object v0, v8

    .line 231
    move-object v1, p1

    .line 232
    move-object/from16 v2, p2

    .line 233
    .line 234
    move-object/from16 v3, p7

    .line 235
    .line 236
    move-object/from16 v4, p4

    .line 237
    .line 238
    move-object/from16 v5, p5

    .line 239
    .line 240
    invoke-direct/range {v0 .. v5}, Lo2/O$t$c$a;-><init>(LC5/c;Lo2/O$b;Ly4/b;Lt7/a;Landroid/app/Activity;)V

    .line 241
    .line 242
    .line 243
    invoke-static {v7, v8}, LW4/c;->b(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lt7/a;)V

    .line 244
    .line 245
    .line 246
    sget v0, Le/l;->q4:I

    .line 247
    .line 248
    invoke-virtual {v7, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setEndImageTalkback(I)V

    .line 249
    .line 250
    .line 251
    :cond_5
    return-void
.end method


# virtual methods
.method public final b(LD4/s;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD4/s<",
            "Ly4/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "$this$customView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p1, v0}, LD4/s;->c(Z)V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, Lo2/O$t$c;->e:Lo2/O$a;

    .line 11
    .line 12
    iget-object v3, p0, Lo2/O$t$c;->i:LC5/c;

    .line 13
    .line 14
    iget-object v4, p0, Lo2/O$t$c;->j:Lo2/O$b;

    .line 15
    .line 16
    iget-object v5, p0, Lo2/O$t$c;->k:Ljava/lang/Object;

    .line 17
    .line 18
    iget-object v6, p0, Lo2/O$t$c;->l:Lt7/a;

    .line 19
    .line 20
    iget-object v7, p0, Lo2/O$t$c;->m:Landroid/app/Activity;

    .line 21
    .line 22
    new-instance v0, Lo2/P;

    .line 23
    .line 24
    move-object v1, v0

    .line 25
    invoke-direct/range {v1 .. v7}, Lo2/P;-><init>(Lo2/O$a;LC5/c;Lo2/O$b;Ljava/lang/Object;Lt7/a;Landroid/app/Activity;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v0}, LD4/s;->a(LD4/i;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD4/s;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo2/O$t$c;->b(LD4/s;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
