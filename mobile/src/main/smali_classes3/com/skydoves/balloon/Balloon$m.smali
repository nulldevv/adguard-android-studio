.class public final Lcom/skydoves/balloon/Balloon$m;
.super Ljava/lang/Object;
.source "Balloon.kt"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/skydoves/balloon/Balloon;->m0(Landroid/view/View;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "run",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x4,
        0x2
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/skydoves/balloon/Balloon;

.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Lcom/skydoves/balloon/Balloon;

.field public final synthetic k:Landroid/view/View;

.field public final synthetic l:I

.field public final synthetic m:I


# direct methods
.method public constructor <init>(Lcom/skydoves/balloon/Balloon;Landroid/view/View;Lcom/skydoves/balloon/Balloon;Landroid/view/View;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/skydoves/balloon/Balloon$m;->i:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/skydoves/balloon/Balloon$m;->j:Lcom/skydoves/balloon/Balloon;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/skydoves/balloon/Balloon$m;->k:Landroid/view/View;

    .line 8
    .line 9
    iput p5, p0, Lcom/skydoves/balloon/Balloon$m;->l:I

    .line 10
    .line 11
    iput p6, p0, Lcom/skydoves/balloon/Balloon$m;->m:I

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/skydoves/balloon/Balloon;->L()Lcom/skydoves/balloon/Balloon$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/skydoves/balloon/Balloon$a;->ReadyToShow:Lcom/skydoves/balloon/Balloon$a;

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v0, v0, Lcom/skydoves/balloon/Balloon$b;->z0:Ljava/lang/String;

    .line 19
    .line 20
    if-eqz v0, :cond_3

    .line 21
    .line 22
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 23
    .line 24
    invoke-static {v1}, Lcom/skydoves/balloon/Balloon;->i(Lcom/skydoves/balloon/Balloon;)Lz6/h;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v2, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 29
    .line 30
    invoke-static {v2}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iget v2, v2, Lcom/skydoves/balloon/Balloon$b;->A0:I

    .line 35
    .line 36
    invoke-virtual {v1, v0, v2}, Lz6/h;->g(Ljava/lang/String;I)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 43
    .line 44
    invoke-static {v1}, Lcom/skydoves/balloon/Balloon;->i(Lcom/skydoves/balloon/Balloon;)Lz6/h;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v1, v0}, Lz6/h;->f(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 53
    .line 54
    invoke-static {v0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iget-object v0, v0, Lcom/skydoves/balloon/Balloon$b;->B0:Lt7/a;

    .line 59
    .line 60
    if-eqz v0, :cond_2

    .line 61
    .line 62
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Le7/E;

    .line 67
    .line 68
    :cond_2
    return-void

    .line 69
    :cond_3
    :goto_0
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 70
    .line 71
    sget-object v1, Lcom/skydoves/balloon/Balloon$a;->Shown:Lcom/skydoves/balloon/Balloon$a;

    .line 72
    .line 73
    invoke-static {v0, v1}, Lcom/skydoves/balloon/Balloon;->t(Lcom/skydoves/balloon/Balloon;Lcom/skydoves/balloon/Balloon$a;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 77
    .line 78
    invoke-static {v0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iget-wide v0, v0, Lcom/skydoves/balloon/Balloon$b;->p0:J

    .line 83
    .line 84
    const-wide/16 v2, -0x1

    .line 85
    .line 86
    cmp-long v2, v0, v2

    .line 87
    .line 88
    if-eqz v2, :cond_4

    .line 89
    .line 90
    iget-object v2, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 91
    .line 92
    invoke-virtual {v2, v0, v1}, Lcom/skydoves/balloon/Balloon;->E(J)Z

    .line 93
    .line 94
    .line 95
    :cond_4
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 96
    .line 97
    invoke-static {v0}, Lcom/skydoves/balloon/Balloon;->s(Lcom/skydoves/balloon/Balloon;)V

    .line 98
    .line 99
    .line 100
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 101
    .line 102
    invoke-static {v0}, Lcom/skydoves/balloon/Balloon;->j(Lcom/skydoves/balloon/Balloon;)LA6/a;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v0}, LA6/a;->b()Landroid/widget/FrameLayout;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    const/4 v1, 0x0

    .line 111
    invoke-virtual {v0, v1, v1}, Landroid/view/View;->measure(II)V

    .line 112
    .line 113
    .line 114
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 115
    .line 116
    invoke-static {v0}, Lcom/skydoves/balloon/Balloon;->k(Lcom/skydoves/balloon/Balloon;)Landroid/widget/PopupWindow;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 121
    .line 122
    invoke-virtual {v1}, Lcom/skydoves/balloon/Balloon;->R()I

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setWidth(I)V

    .line 127
    .line 128
    .line 129
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 130
    .line 131
    invoke-static {v0}, Lcom/skydoves/balloon/Balloon;->k(Lcom/skydoves/balloon/Balloon;)Landroid/widget/PopupWindow;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 136
    .line 137
    invoke-virtual {v1}, Lcom/skydoves/balloon/Balloon;->P()I

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setHeight(I)V

    .line 142
    .line 143
    .line 144
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 145
    .line 146
    invoke-static {v0}, Lcom/skydoves/balloon/Balloon;->j(Lcom/skydoves/balloon/Balloon;)LA6/a;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    iget-object v0, v0, LA6/a;->f:Lcom/skydoves/balloon/vectortext/VectorTextView;

    .line 151
    .line 152
    const-string v1, "this.binding.balloonText"

    .line 153
    .line 154
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 158
    .line 159
    const/4 v2, -0x1

    .line 160
    invoke-direct {v1, v2, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 164
    .line 165
    .line 166
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 167
    .line 168
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon$m;->i:Landroid/view/View;

    .line 169
    .line 170
    invoke-static {v0, v1}, Lcom/skydoves/balloon/Balloon;->q(Lcom/skydoves/balloon/Balloon;Landroid/view/View;)V

    .line 171
    .line 172
    .line 173
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 174
    .line 175
    invoke-static {v0}, Lcom/skydoves/balloon/Balloon;->r(Lcom/skydoves/balloon/Balloon;)V

    .line 176
    .line 177
    .line 178
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 179
    .line 180
    invoke-static {v0}, Lcom/skydoves/balloon/Balloon;->d(Lcom/skydoves/balloon/Balloon;)V

    .line 181
    .line 182
    .line 183
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 184
    .line 185
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon$m;->i:Landroid/view/View;

    .line 186
    .line 187
    invoke-static {v0, v1}, Lcom/skydoves/balloon/Balloon;->u(Lcom/skydoves/balloon/Balloon;Landroid/view/View;)V

    .line 188
    .line 189
    .line 190
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 191
    .line 192
    invoke-static {v0}, Lcom/skydoves/balloon/Balloon;->c(Lcom/skydoves/balloon/Balloon;)V

    .line 193
    .line 194
    .line 195
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 196
    .line 197
    invoke-static {v0}, Lcom/skydoves/balloon/Balloon;->v(Lcom/skydoves/balloon/Balloon;)V

    .line 198
    .line 199
    .line 200
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$m;->j:Lcom/skydoves/balloon/Balloon;

    .line 201
    .line 202
    invoke-static {v0}, Lcom/skydoves/balloon/Balloon;->k(Lcom/skydoves/balloon/Balloon;)Landroid/widget/PopupWindow;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon$m;->k:Landroid/view/View;

    .line 207
    .line 208
    iget-object v2, p0, Lcom/skydoves/balloon/Balloon$m;->j:Lcom/skydoves/balloon/Balloon;

    .line 209
    .line 210
    invoke-static {v2}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    iget v2, v2, Lcom/skydoves/balloon/Balloon$b;->D0:I

    .line 215
    .line 216
    iget-object v3, p0, Lcom/skydoves/balloon/Balloon$m;->k:Landroid/view/View;

    .line 217
    .line 218
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    .line 219
    .line 220
    .line 221
    move-result v3

    .line 222
    div-int/lit8 v3, v3, 0x2

    .line 223
    .line 224
    iget-object v4, p0, Lcom/skydoves/balloon/Balloon$m;->j:Lcom/skydoves/balloon/Balloon;

    .line 225
    .line 226
    invoke-virtual {v4}, Lcom/skydoves/balloon/Balloon;->R()I

    .line 227
    .line 228
    .line 229
    move-result v4

    .line 230
    div-int/lit8 v4, v4, 0x2

    .line 231
    .line 232
    sub-int/2addr v3, v4

    .line 233
    iget v4, p0, Lcom/skydoves/balloon/Balloon$m;->l:I

    .line 234
    .line 235
    add-int/2addr v3, v4

    .line 236
    mul-int/2addr v2, v3

    .line 237
    iget v3, p0, Lcom/skydoves/balloon/Balloon$m;->m:I

    .line 238
    .line 239
    invoke-virtual {v0, v1, v2, v3}, Landroid/widget/PopupWindow;->showAsDropDown(Landroid/view/View;II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 240
    .line 241
    .line 242
    goto :goto_1

    .line 243
    :catchall_0
    :try_start_1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$m;->e:Lcom/skydoves/balloon/Balloon;

    .line 244
    .line 245
    invoke-virtual {v0}, Lcom/skydoves/balloon/Balloon;->D()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 246
    .line 247
    .line 248
    :catchall_1
    :goto_1
    return-void
.end method
