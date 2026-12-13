.class public final LV2/l$n;
.super Lkotlin/jvm/internal/r;
.source "RecentActivityViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV2/l;->V(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LV2/l$g;",
        "LV2/l$g;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LV2/l$g;",
        "configuration",
        "a",
        "(LV2/l$g;)LV2/l$g;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:LV2/l;


# direct methods
.method public constructor <init>(Ljava/lang/String;LV2/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV2/l$n;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LV2/l$n;->i:LV2/l;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(LV2/l$g;)LV2/l$g;
    .locals 15

    .line 1
    move-object v0, p0

    .line 2
    const-string v1, "configuration"

    .line 3
    .line 4
    move-object/from16 v2, p1

    .line 5
    .line 6
    invoke-static {v2, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, v0, LV2/l$n;->e:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-static {v1}, Lr2/c;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-static {v1}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    xor-int/lit8 v4, v4, 0x1

    .line 25
    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    move-object v10, v1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move-object v10, v3

    .line 31
    :goto_0
    new-instance v1, LG/k;

    .line 32
    .line 33
    iget-object v3, v0, LV2/l$n;->i:LV2/l;

    .line 34
    .line 35
    invoke-static {v3}, LV2/l;->t(LV2/l;)LG/n;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v3}, LG/n;->T9()Ljava/util/Set;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    iget-object v3, v0, LV2/l$n;->i:LV2/l;

    .line 44
    .line 45
    invoke-static {v3}, LV2/l;->t(LV2/l;)LG/n;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v3}, LG/n;->A5()Ljava/util/Set;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    iget-object v3, v0, LV2/l$n;->i:LV2/l;

    .line 54
    .line 55
    invoke-static {v3}, LV2/l;->t(LV2/l;)LG/n;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v3}, LG/n;->S2()Ljava/util/Set;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    iget-object v3, v0, LV2/l$n;->i:LV2/l;

    .line 64
    .line 65
    invoke-static {v3}, LV2/l;->t(LV2/l;)LG/n;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v3}, LG/n;->R0()Ljava/util/Set;

    .line 70
    .line 71
    .line 72
    move-result-object v7

    .line 73
    iget-object v3, v0, LV2/l$n;->i:LV2/l;

    .line 74
    .line 75
    invoke-static {v3}, LV2/l;->t(LV2/l;)LG/n;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {v3}, LG/n;->U0()Ljava/util/Set;

    .line 80
    .line 81
    .line 82
    move-result-object v8

    .line 83
    move-object v3, v1

    .line 84
    invoke-direct/range {v3 .. v8}, LG/k;-><init>(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)V

    .line 85
    .line 86
    .line 87
    iget-object v3, v0, LV2/l$n;->i:LV2/l;

    .line 88
    .line 89
    invoke-static {v3}, LV2/l;->t(LV2/l;)LG/n;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-virtual {v3}, LG/n;->K1()Ljava/util/Set;

    .line 94
    .line 95
    .line 96
    move-result-object v9

    .line 97
    iget-object v3, v0, LV2/l$n;->i:LV2/l;

    .line 98
    .line 99
    invoke-static {v3}, LV2/l;->t(LV2/l;)LG/n;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-virtual {v3}, LG/n;->z()Z

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    iget-object v4, v0, LV2/l$n;->i:LV2/l;

    .line 108
    .line 109
    invoke-static {v4}, LV2/l;->t(LV2/l;)LG/n;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    invoke-virtual {v4}, LG/n;->C7()Z

    .line 114
    .line 115
    .line 116
    move-result v12

    .line 117
    iget-object v4, v0, LV2/l$n;->i:LV2/l;

    .line 118
    .line 119
    invoke-static {v4}, LV2/l;->y(LV2/l;)La1/a;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    invoke-interface {v4}, La1/a;->J3()Z

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    iget-object v5, v0, LV2/l$n;->i:LV2/l;

    .line 128
    .line 129
    invoke-static {v5}, LV2/l;->p(LV2/l;)LC5/a;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    invoke-virtual {v5}, LC5/a;->a()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    move-object v8, v5

    .line 138
    check-cast v8, Ljava/util/HashMap;

    .line 139
    .line 140
    iget-object v5, v0, LV2/l$n;->i:LV2/l;

    .line 141
    .line 142
    invoke-static {v5}, LV2/l;->w(LV2/l;)LC5/a;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    invoke-virtual {v5}, LC5/a;->a()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    move-object v11, v5

    .line 151
    check-cast v11, Ljava/util/HashMap;

    .line 152
    .line 153
    iget-object v5, v0, LV2/l$n;->i:LV2/l;

    .line 154
    .line 155
    invoke-static {v5}, LV2/l;->s(LV2/l;)LC5/a;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    invoke-virtual {v5}, LC5/a;->a()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    check-cast v5, Ljava/lang/Iterable;

    .line 164
    .line 165
    invoke-static {v5}, Lf7/q;->Z(Ljava/lang/Iterable;)LM8/h;

    .line 166
    .line 167
    .line 168
    move-result-object v13

    .line 169
    new-instance v14, LV2/l$n$a;

    .line 170
    .line 171
    iget-object v6, v0, LV2/l$n;->i:LV2/l;

    .line 172
    .line 173
    move-object v5, v14

    .line 174
    move-object v7, v1

    .line 175
    invoke-direct/range {v5 .. v11}, LV2/l$n$a;-><init>(LV2/l;LG/k;Ljava/util/HashMap;Ljava/util/Set;Ljava/lang/String;Ljava/util/HashMap;)V

    .line 176
    .line 177
    .line 178
    invoke-static {v13, v14}, LM8/k;->o(LM8/h;Lkotlin/jvm/functions/Function1;)LM8/h;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    iget-object v5, v0, LV2/l$n;->i:LV2/l;

    .line 183
    .line 184
    if-eqz v3, :cond_1

    .line 185
    .line 186
    invoke-static {v5, v1}, LV2/l;->n(LV2/l;LM8/h;)LM8/h;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    :cond_1
    const/16 v3, 0x2710

    .line 191
    .line 192
    invoke-static {v1, v3}, LM8/k;->C(LM8/h;I)LM8/h;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    new-instance v3, LV2/l$n$b;

    .line 197
    .line 198
    iget-object v5, v0, LV2/l$n;->i:LV2/l;

    .line 199
    .line 200
    invoke-direct {v3, v5, v4}, LV2/l$n$b;-><init>(LV2/l;Z)V

    .line 201
    .line 202
    .line 203
    invoke-static {v1, v3}, LM8/k;->y(LM8/h;Lkotlin/jvm/functions/Function1;)LM8/h;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-static {v1}, LM8/k;->F(LM8/h;)Ljava/util/List;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    const/4 v6, 0x2

    .line 212
    const/4 v7, 0x0

    .line 213
    const/4 v4, 0x0

    .line 214
    move-object/from16 v2, p1

    .line 215
    .line 216
    move v5, v12

    .line 217
    invoke-static/range {v2 .. v7}, LV2/l$g;->b(LV2/l$g;Ljava/util/List;LV2/l$h;ZILjava/lang/Object;)LV2/l$g;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    return-object v1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LV2/l$g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LV2/l$n;->a(LV2/l$g;)LV2/l$g;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
