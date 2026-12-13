.class public final LQ1/h$a$a;
.super Lkotlin/jvm/internal/r;
.source "AssistantAppTabFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQ1/h$a;-><init>(LQ1/h;LI2/m$a;)V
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
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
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
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "view",
        "LN4/P$b;",
        "LN4/P;",
        "<anonymous parameter 1>",
        "Le7/E;",
        "b",
        "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LQ1/h;

.field public final synthetic i:LI2/m$a;


# direct methods
.method public constructor <init>(LQ1/h;LI2/m$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ1/h$a$a;->e:LQ1/h;

    .line 2
    .line 3
    iput-object p2, p0, LQ1/h$a$a;->i:LI2/m$a;

    .line 4
    .line 5
    const/4 p1, 0x3

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic a(LQ1/h;LI2/m$a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LQ1/h$a$a;->c(LQ1/h;LI2/m$a;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(LQ1/h;LI2/m$a;Landroid/view/View;)V
    .locals 2

    .line 1
    const-string p2, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "$app"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, LQ1/h;->z(LQ1/h;)LI2/m;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-virtual {p2, p1}, LI2/m;->G(LI2/m$a;)V

    .line 16
    .line 17
    .line 18
    sget p1, Le/f;->B:I

    .line 19
    .line 20
    new-instance p2, Landroid/os/Bundle;

    .line 21
    .line 22
    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "navigate strategy"

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v0, 0x0

    .line 39
    :goto_0
    invoke-virtual {p2, v1, v0}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 40
    .line 41
    .line 42
    sget-object v0, Le7/E;->a:Le7/E;

    .line 43
    .line 44
    invoke-static {p0, p1, p2}, LQ1/h;->A(LQ1/h;ILandroid/os/Bundle;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method


# virtual methods
.method public final b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V
    .locals 8

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "view"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "<anonymous parameter 1>"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, LQ1/h$a$a;->e:LQ1/h;

    .line 17
    .line 18
    invoke-static {p1}, LQ1/h;->y(LQ1/h;)Lx5/n;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object p3, p0, LQ1/h$a$a;->i:LI2/m$a;

    .line 23
    .line 24
    invoke-virtual {p3}, LI2/m$a;->c()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    invoke-virtual {p1, p3}, Lx5/n;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, LE5/b;

    .line 33
    .line 34
    const/4 p3, 0x0

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    invoke-virtual {p1}, LE5/b;->a()Landroid/graphics/drawable/Drawable;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move-object p1, p3

    .line 43
    :goto_0
    const/4 v0, 0x0

    .line 44
    const/4 v1, 0x2

    .line 45
    invoke-static {p2, p1, v0, v1, p3}, Lp5/l$a;->b(Lp5/l;Landroid/graphics/drawable/Drawable;ZILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, LQ1/h$a$a;->i:LI2/m$a;

    .line 49
    .line 50
    invoke-virtual {p1}, LI2/m$a;->a()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iget-object v2, p0, LQ1/h$a$a;->e:LQ1/h;

    .line 58
    .line 59
    iget-object p1, p0, LQ1/h$a$a;->i:LI2/m$a;

    .line 60
    .line 61
    invoke-virtual {p1}, LI2/m$a;->b()LH/w;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    instance-of v3, p1, LH/o;

    .line 66
    .line 67
    if-eqz v3, :cond_1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    instance-of v3, p1, LH/n;

    .line 71
    .line 72
    if-eqz v3, :cond_2

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_2
    instance-of v3, p1, LH/t;

    .line 76
    .line 77
    if-eqz v3, :cond_3

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_3
    instance-of v3, p1, LH/s;

    .line 81
    .line 82
    if-eqz v3, :cond_4

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_4
    instance-of v3, p1, LH/k;

    .line 86
    .line 87
    if-eqz v3, :cond_5

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_5
    instance-of v3, p1, LH/l;

    .line 91
    .line 92
    if-eqz v3, :cond_6

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_6
    instance-of v3, p1, LH/m;

    .line 96
    .line 97
    if-eqz v3, :cond_7

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_7
    instance-of v3, p1, LH/p;

    .line 101
    .line 102
    if-eqz v3, :cond_8

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_8
    instance-of v3, p1, LH/q;

    .line 106
    .line 107
    if-eqz v3, :cond_9

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_9
    instance-of v3, p1, LH/r;

    .line 111
    .line 112
    if-eqz v3, :cond_a

    .line 113
    .line 114
    :goto_1
    sget p1, Le/l;->Y2:I

    .line 115
    .line 116
    :goto_2
    move v3, p1

    .line 117
    goto :goto_3

    .line 118
    :cond_a
    if-nez p1, :cond_c

    .line 119
    .line 120
    sget p1, Le/l;->Z2:I

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :goto_3
    iget-object p1, p0, LQ1/h$a$a;->e:LQ1/h;

    .line 124
    .line 125
    iget-object v4, p0, LQ1/h$a$a;->i:LI2/m$a;

    .line 126
    .line 127
    invoke-virtual {v4}, LI2/m$a;->d()J

    .line 128
    .line 129
    .line 130
    move-result-wide v4

    .line 131
    invoke-virtual {p1, v4, v5}, LQ1/i;->x(J)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v4

    .line 139
    const/4 v6, 0x4

    .line 140
    const/4 v7, 0x0

    .line 141
    const/4 v5, 0x0

    .line 142
    invoke-static/range {v2 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    iget-object p1, p0, LQ1/h$a$a;->i:LI2/m$a;

    .line 150
    .line 151
    invoke-virtual {p1}, LI2/m$a;->b()LH/w;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    if-eqz p1, :cond_b

    .line 156
    .line 157
    sget p1, Le/b;->G:I

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_b
    sget p1, Le/b;->t:I

    .line 161
    .line 162
    :goto_4
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummaryColorByAttr(I)V

    .line 163
    .line 164
    .line 165
    sget p1, Le/e;->j0:I

    .line 166
    .line 167
    invoke-static {p2, p1, v0, v1, p3}, Lp5/d$a;->a(Lp5/d;IZILjava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    iget-object p1, p0, LQ1/h$a$a;->e:LQ1/h;

    .line 171
    .line 172
    iget-object p3, p0, LQ1/h$a$a;->i:LI2/m$a;

    .line 173
    .line 174
    new-instance v0, LQ1/g;

    .line 175
    .line 176
    invoke-direct {v0, p1, p3}, LQ1/g;-><init>(LQ1/h;LI2/m$a;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 180
    .line 181
    .line 182
    return-void

    .line 183
    :cond_c
    new-instance p1, Le7/l;

    .line 184
    .line 185
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 186
    .line 187
    .line 188
    throw p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/e0$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 4
    .line 5
    check-cast p3, LN4/P$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, LQ1/h$a$a;->b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
