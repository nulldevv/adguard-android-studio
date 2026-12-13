.class public final Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;
.super Ljava/lang/Object;
.source "TvHomeFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ3\u0010\u0012\u001a\u00020\u0008*\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000c2\u0006\u0010\u0011\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0014R\u0014\u0010\u001a\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u0014R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001d\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;",
        "",
        "Landroid/view/View;",
        "view",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;Landroid/view/View;)V",
        "Lb2/w$c;",
        "configuration",
        "Lm6/E;",
        "a",
        "(Lb2/w$c;)V",
        "Landroidx/cardview/widget/CardView;",
        "",
        "nameStatistic",
        "",
        "valueStatistic",
        "color",
        "drawable",
        "b",
        "(Landroidx/cardview/widget/CardView;ILjava/lang/String;II)V",
        "Landroidx/cardview/widget/CardView;",
        "totalRequests",
        "adsBlocked",
        "c",
        "trackersBlocked",
        "d",
        "dataSaved",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "e",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "progress",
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
.field public final a:Landroidx/cardview/widget/CardView;

.field public final b:Landroidx/cardview/widget/CardView;

.field public final c:Landroidx/cardview/widget/CardView;

.field public final d:Landroidx/cardview/widget/CardView;

.field public e:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic f:Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;Landroid/view/View;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->f:Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    sget p1, Le/e;->H1:I

    .line 13
    .line 14
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v0, "findViewById(...)"

    .line 19
    .line 20
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    check-cast p1, Landroidx/cardview/widget/CardView;

    .line 24
    .line 25
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->a:Landroidx/cardview/widget/CardView;

    .line 26
    .line 27
    sget p1, Le/e;->z:I

    .line 28
    .line 29
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    check-cast p1, Landroidx/cardview/widget/CardView;

    .line 37
    .line 38
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->b:Landroidx/cardview/widget/CardView;

    .line 39
    .line 40
    sget p1, Le/e;->I1:I

    .line 41
    .line 42
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    check-cast p1, Landroidx/cardview/widget/CardView;

    .line 50
    .line 51
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->c:Landroidx/cardview/widget/CardView;

    .line 52
    .line 53
    sget p1, Le/e;->h0:I

    .line 54
    .line 55
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    check-cast p1, Landroidx/cardview/widget/CardView;

    .line 63
    .line 64
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->d:Landroidx/cardview/widget/CardView;

    .line 65
    .line 66
    sget p1, Le/e;->e1:I

    .line 67
    .line 68
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 76
    .line 77
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->e:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 78
    .line 79
    return-void
.end method


# virtual methods
.method public final a(Lb2/w$c;)V
    .locals 19

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    const/4 v7, 0x0

    .line 4
    const/4 v8, 0x1

    .line 5
    const-string v0, "configuration"

    .line 6
    .line 7
    move-object/from16 v9, p1

    .line 8
    .line 9
    invoke-static {v9, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, v6, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->f:Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v10

    .line 18
    if-nez v10, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v1, v6, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->a:Landroidx/cardview/widget/CardView;

    .line 22
    .line 23
    sget v2, Le/j;->v3:I

    .line 24
    .line 25
    sget-object v11, Le2/a;->a:Le2/a;

    .line 26
    .line 27
    iget-object v0, v6, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->f:Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;->n(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;)LB4/f;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sget-object v12, Le2/a$a;->SinceMillions:Le2/a$a;

    .line 34
    .line 35
    invoke-virtual {v11, v0, v12}, Le2/a;->a(LB4/f;Le2/a$a;)Lu4/b;

    .line 36
    .line 37
    .line 38
    move-result-object v13

    .line 39
    invoke-virtual/range {p1 .. p1}, Lb2/w$c;->c()J

    .line 40
    .line 41
    .line 42
    move-result-wide v14

    .line 43
    const/16 v17, 0x2

    .line 44
    .line 45
    const/16 v18, 0x0

    .line 46
    .line 47
    const/16 v16, 0x0

    .line 48
    .line 49
    invoke-static/range {v13 .. v18}, Lu4/b;->b(Lu4/b;JIILjava/lang/Object;)Lt4/v;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {v0, v10}, Lg/i;->b(Lt4/v;Landroid/content/Context;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    sget v4, Le/b;->m:I

    .line 58
    .line 59
    sget v5, Le/d;->r:I

    .line 60
    .line 61
    move-object/from16 v0, p0

    .line 62
    .line 63
    invoke-virtual/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->b(Landroidx/cardview/widget/CardView;ILjava/lang/String;II)V

    .line 64
    .line 65
    .line 66
    iget-object v1, v6, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->b:Landroidx/cardview/widget/CardView;

    .line 67
    .line 68
    sget v2, Le/j;->t3:I

    .line 69
    .line 70
    iget-object v0, v6, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->f:Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;

    .line 71
    .line 72
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;->n(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;)LB4/f;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v11, v0, v12}, Le2/a;->a(LB4/f;Le2/a$a;)Lu4/b;

    .line 77
    .line 78
    .line 79
    move-result-object v13

    .line 80
    invoke-virtual/range {p1 .. p1}, Lb2/w$c;->a()J

    .line 81
    .line 82
    .line 83
    move-result-wide v14

    .line 84
    invoke-static/range {v13 .. v18}, Lu4/b;->b(Lu4/b;JIILjava/lang/Object;)Lt4/v;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-static {v0, v10}, Lg/i;->b(Lt4/v;Landroid/content/Context;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    sget v4, Le/b;->l:I

    .line 93
    .line 94
    sget v5, Le/d;->n:I

    .line 95
    .line 96
    move-object/from16 v0, p0

    .line 97
    .line 98
    invoke-virtual/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->b(Landroidx/cardview/widget/CardView;ILjava/lang/String;II)V

    .line 99
    .line 100
    .line 101
    iget-object v1, v6, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->c:Landroidx/cardview/widget/CardView;

    .line 102
    .line 103
    sget v2, Le/j;->w3:I

    .line 104
    .line 105
    iget-object v0, v6, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->f:Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;

    .line 106
    .line 107
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;->n(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;)LB4/f;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v11, v0, v12}, Le2/a;->a(LB4/f;Le2/a$a;)Lu4/b;

    .line 112
    .line 113
    .line 114
    move-result-object v13

    .line 115
    invoke-virtual/range {p1 .. p1}, Lb2/w$c;->d()J

    .line 116
    .line 117
    .line 118
    move-result-wide v14

    .line 119
    invoke-static/range {v13 .. v18}, Lu4/b;->b(Lu4/b;JIILjava/lang/Object;)Lt4/v;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-static {v0, v10}, Lg/i;->b(Lt4/v;Landroid/content/Context;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    sget v4, Le/b;->n:I

    .line 128
    .line 129
    sget v5, Le/d;->s:I

    .line 130
    .line 131
    move-object/from16 v0, p0

    .line 132
    .line 133
    invoke-virtual/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->b(Landroidx/cardview/widget/CardView;ILjava/lang/String;II)V

    .line 134
    .line 135
    .line 136
    iget-object v1, v6, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->d:Landroidx/cardview/widget/CardView;

    .line 137
    .line 138
    sget v2, Le/j;->u3:I

    .line 139
    .line 140
    new-instance v11, Lv4/a;

    .line 141
    .line 142
    invoke-direct {v11}, Lv4/a;-><init>()V

    .line 143
    .line 144
    .line 145
    invoke-virtual/range {p1 .. p1}, Lb2/w$c;->b()J

    .line 146
    .line 147
    .line 148
    move-result-wide v12

    .line 149
    const/4 v15, 0x2

    .line 150
    const/16 v16, 0x0

    .line 151
    .line 152
    const/4 v14, 0x0

    .line 153
    invoke-static/range {v11 .. v16}, Lu4/b;->b(Lu4/b;JIILjava/lang/Object;)Lt4/v;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-static {v0, v10}, Lg/i;->d(Lt4/v;Landroid/content/Context;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    sget v4, Le/b;->j:I

    .line 162
    .line 163
    sget v5, Le/d;->j:I

    .line 164
    .line 165
    move-object/from16 v0, p0

    .line 166
    .line 167
    invoke-virtual/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->b(Landroidx/cardview/widget/CardView;ILjava/lang/String;II)V

    .line 168
    .line 169
    .line 170
    sget-object v9, Ld4/a;->a:Ld4/a;

    .line 171
    .line 172
    iget-object v0, v6, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->e:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 173
    .line 174
    new-array v10, v8, [Landroid/view/View;

    .line 175
    .line 176
    aput-object v0, v10, v7

    .line 177
    .line 178
    iget-object v0, v6, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->a:Landroidx/cardview/widget/CardView;

    .line 179
    .line 180
    iget-object v1, v6, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->b:Landroidx/cardview/widget/CardView;

    .line 181
    .line 182
    iget-object v2, v6, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->c:Landroidx/cardview/widget/CardView;

    .line 183
    .line 184
    iget-object v3, v6, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->d:Landroidx/cardview/widget/CardView;

    .line 185
    .line 186
    const/4 v4, 0x4

    .line 187
    new-array v12, v4, [Landroid/view/View;

    .line 188
    .line 189
    aput-object v0, v12, v7

    .line 190
    .line 191
    aput-object v1, v12, v8

    .line 192
    .line 193
    const/4 v0, 0x2

    .line 194
    aput-object v2, v12, v0

    .line 195
    .line 196
    const/4 v0, 0x3

    .line 197
    aput-object v3, v12, v0

    .line 198
    .line 199
    const/16 v15, 0x1a

    .line 200
    .line 201
    const/4 v11, 0x0

    .line 202
    const/4 v13, 0x0

    .line 203
    const/4 v14, 0x0

    .line 204
    invoke-static/range {v9 .. v16}, Ld4/a;->p(Ld4/a;[Landroid/view/View;Z[Landroid/view/View;ZLB6/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 205
    .line 206
    .line 207
    return-void
.end method

.method public final b(Landroidx/cardview/widget/CardView;ILjava/lang/String;II)V
    .locals 6

    .line 1
    sget v0, Le/e;->b0:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/widget/TextView;

    .line 8
    .line 9
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    const-string v1, "getContext(...)"

    .line 17
    .line 18
    invoke-static {p3, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p3, p4}, LB2/c;->a(Landroid/content/Context;I)I

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 26
    .line 27
    .line 28
    sget p3, Le/e;->w1:I

    .line 29
    .line 30
    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p3

    .line 34
    check-cast p3, Landroid/widget/TextView;

    .line 35
    .line 36
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;->f:Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;

    .line 37
    .line 38
    const/4 p4, 0x0

    .line 39
    new-array v2, p4, [Ljava/lang/Object;

    .line 40
    .line 41
    const/4 v4, 0x4

    .line 42
    const/4 v5, 0x0

    .line 43
    const/4 v3, 0x0

    .line 44
    move v1, p2

    .line 45
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/f;->f(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 50
    .line 51
    .line 52
    sget p2, Le/e;->D0:I

    .line 53
    .line 54
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    check-cast p2, Landroid/widget/ImageView;

    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-static {p1, p5}, Landroidx/core/content/ContextCompat;->getDrawable(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method
