.class public final Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;
.super Lkotlin/jvm/internal/r;
.source "StatisticsFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LV2/m$d;LV2/m$e;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/o<",
        "LN4/e0$a;",
        "Lcom/adguard/android/ui/view/ConstructTTS;",
        "LN4/P$b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0008\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n\u00a2\u0006\u0004\u0008\u0008\u0010\t"
    }
    d2 = {
        "LN4/e0$a;",
        "LN4/e0;",
        "Lcom/adguard/android/ui/view/ConstructTTS;",
        "view",
        "LN4/P$b;",
        "LN4/P;",
        "assistant",
        "Le7/E;",
        "a",
        "(LN4/e0$a;Lcom/adguard/android/ui/view/ConstructTTS;LN4/P$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LV2/m$e;

.field public final synthetic i:Lcom/adguard/android/storage/DatePeriod;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

.field public final synthetic k:LV2/m$d;

.field public final synthetic l:LC5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic m:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LF2/f;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LV2/m$e;Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LV2/m$d;LC5/a;LC5/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV2/m$e;",
            "Lcom/adguard/android/storage/DatePeriod;",
            "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;",
            "LV2/m$d;",
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "LC5/b<",
            "LF2/f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->e:LV2/m$e;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->i:Lcom/adguard/android/storage/DatePeriod;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->j:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->k:LV2/m$d;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->l:LC5/a;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->m:LC5/b;

    .line 12
    .line 13
    const/4 p1, 0x3

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a(LN4/e0$a;Lcom/adguard/android/ui/view/ConstructTTS;LN4/P$b;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v8, p2

    .line 4
    .line 5
    const-string v1, "$this$null"

    .line 6
    .line 7
    move-object/from16 v7, p1

    .line 8
    .line 9
    invoke-static {v7, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "view"

    .line 13
    .line 14
    invoke-static {v8, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v1, "assistant"

    .line 18
    .line 19
    move-object/from16 v6, p3

    .line 20
    .line 21
    invoke-static {v6, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->e:LV2/m$e;

    .line 25
    .line 26
    invoke-virtual {v1}, LV2/m$e;->b()Lz7/k;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->i:Lcom/adguard/android/storage/DatePeriod;

    .line 31
    .line 32
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->j:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 33
    .line 34
    invoke-static {v3}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->E(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)LF5/f;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-static {v1, v2, v3}, Lm2/a;->b(Lz7/k;Lcom/adguard/android/storage/DatePeriod;LF5/f;)Le7/n;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    sget-object v2, LF2/f;->Start:LF2/f;

    .line 43
    .line 44
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$e;

    .line 45
    .line 46
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->j:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 47
    .line 48
    sget v5, Le/b;->y:I

    .line 49
    .line 50
    iget-object v9, v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->e:LV2/m$e;

    .line 51
    .line 52
    invoke-virtual {v9}, LV2/m$e;->a()Ljava/util/Collection;

    .line 53
    .line 54
    .line 55
    move-result-object v9

    .line 56
    invoke-direct {v3, v4, v5, v9, v1}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$e;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;ILjava/util/Collection;Le7/n;)V

    .line 57
    .line 58
    .line 59
    invoke-static {v2, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    sget-object v3, LF2/f;->End:LF2/f;

    .line 64
    .line 65
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$e;

    .line 66
    .line 67
    iget-object v5, v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->j:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 68
    .line 69
    sget v9, Le/b;->z:I

    .line 70
    .line 71
    iget-object v10, v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->e:LV2/m$e;

    .line 72
    .line 73
    invoke-virtual {v10}, LV2/m$e;->c()Ljava/util/Collection;

    .line 74
    .line 75
    .line 76
    move-result-object v10

    .line 77
    invoke-direct {v4, v5, v9, v10, v1}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$e;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;ILjava/util/Collection;Le7/n;)V

    .line 78
    .line 79
    .line 80
    invoke-static {v3, v4}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    filled-new-array {v2, v1}, [Le7/n;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-static {v1}, Lf7/L;->k([Le7/n;)Ljava/util/Map;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    sget-object v1, LZ2/a;->a:LZ2/a;

    .line 93
    .line 94
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->j:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 95
    .line 96
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->E(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)LF5/f;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    const/4 v4, 0x0

    .line 101
    const/4 v5, 0x2

    .line 102
    invoke-static {v1, v2, v4, v5, v4}, LZ2/a;->b(LZ2/a;LF5/f;LZ2/a$a;ILjava/lang/Object;)Ly5/b;

    .line 103
    .line 104
    .line 105
    move-result-object v9

    .line 106
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->k:LV2/m$d;

    .line 107
    .line 108
    invoke-virtual {v2}, LV2/m$d;->a()J

    .line 109
    .line 110
    .line 111
    move-result-wide v10

    .line 112
    const/4 v13, 0x2

    .line 113
    const/4 v14, 0x0

    .line 114
    const/4 v12, 0x0

    .line 115
    invoke-static/range {v9 .. v14}, Ly5/b;->b(Ly5/b;JIILjava/lang/Object;)Lx5/w;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 120
    .line 121
    .line 122
    move-result-object v9

    .line 123
    const-string v10, "getContext(...)"

    .line 124
    .line 125
    invoke-static {v9, v10}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-static {v2, v9}, Lg/q;->b(Lx5/w;Landroid/content/Context;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-virtual {v8, v2}, Lcom/adguard/android/ui/view/ConstructTTS;->setStartTitle(Ljava/lang/CharSequence;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    sget v9, Le/l;->MA:I

    .line 140
    .line 141
    invoke-virtual {v2, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    const-string v9, "getString(...)"

    .line 146
    .line 147
    invoke-static {v2, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v8, v2}, Lcom/adguard/android/ui/view/ConstructTTS;->setStartSummary(Ljava/lang/CharSequence;)V

    .line 151
    .line 152
    .line 153
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->j:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 154
    .line 155
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->E(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)LF5/f;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    invoke-static {v1, v2, v4, v5, v4}, LZ2/a;->b(LZ2/a;LF5/f;LZ2/a$a;ILjava/lang/Object;)Ly5/b;

    .line 160
    .line 161
    .line 162
    move-result-object v11

    .line 163
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->k:LV2/m$d;

    .line 164
    .line 165
    invoke-virtual {v1}, LV2/m$d;->b()J

    .line 166
    .line 167
    .line 168
    move-result-wide v12

    .line 169
    const/4 v15, 0x2

    .line 170
    const/16 v16, 0x0

    .line 171
    .line 172
    const/4 v14, 0x0

    .line 173
    invoke-static/range {v11 .. v16}, Ly5/b;->b(Ly5/b;JIILjava/lang/Object;)Lx5/w;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    invoke-static {v2, v10}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    invoke-static {v1, v2}, Lg/q;->b(Lx5/w;Landroid/content/Context;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-virtual {v8, v1}, Lcom/adguard/android/ui/view/ConstructTTS;->setEndTitle(Ljava/lang/CharSequence;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    sget v2, Le/l;->NA:I

    .line 196
    .line 197
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    invoke-static {v1, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v8, v1}, Lcom/adguard/android/ui/view/ConstructTTS;->setEndSummary(Ljava/lang/CharSequence;)V

    .line 205
    .line 206
    .line 207
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->j:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 208
    .line 209
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->l:LC5/a;

    .line 210
    .line 211
    iget-object v5, v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->m:LC5/b;

    .line 212
    .line 213
    move-object/from16 v2, p2

    .line 214
    .line 215
    invoke-static/range {v1 .. v7}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->K(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/view/ConstructTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V

    .line 216
    .line 217
    .line 218
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->k:LV2/m$d;

    .line 219
    .line 220
    invoke-virtual {v1}, LV2/m$d;->a()J

    .line 221
    .line 222
    .line 223
    move-result-wide v1

    .line 224
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->k:LV2/m$d;

    .line 225
    .line 226
    invoke-virtual {v3}, LV2/m$d;->b()J

    .line 227
    .line 228
    .line 229
    move-result-wide v3

    .line 230
    invoke-virtual {v8, v1, v2, v3, v4}, Lcom/adguard/android/ui/view/ConstructTTS;->y(JJ)V

    .line 231
    .line 232
    .line 233
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/e0$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/android/ui/view/ConstructTTS;

    .line 4
    .line 5
    check-cast p3, LN4/P$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j$a;->a(LN4/e0$a;Lcom/adguard/android/ui/view/ConstructTTS;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
