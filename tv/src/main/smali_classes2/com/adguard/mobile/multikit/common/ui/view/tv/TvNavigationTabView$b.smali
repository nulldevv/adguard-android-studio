.class public final Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;
.super Lkotlin/jvm/internal/r;
.source "TvNavigationTabView.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->w(Landroid/util/AttributeSet;II)V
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
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroid/content/res/TypedArray;",
        "Lm6/E;",
        "a",
        "(Landroid/content/res/TypedArray;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/res/TypedArray;)V
    .locals 3

    .line 1
    const-string v0, "$this$useStyledAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 7
    .line 8
    sget v1, Ll2/i;->M6:I

    .line 9
    .line 10
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->c(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;)F

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->l(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;F)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 22
    .line 23
    sget v1, Ll2/i;->H6:I

    .line 24
    .line 25
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->k(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;Landroid/content/res/ColorStateList;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 33
    .line 34
    sget v1, Ll2/i;->B6:I

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->i(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 45
    .line 46
    sget v1, Ll2/i;->N6:I

    .line 47
    .line 48
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->m(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 56
    .line 57
    sget v1, Ll2/i;->C6:I

    .line 58
    .line 59
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->j(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 67
    .line 68
    sget v1, Ll2/i;->A6:I

    .line 69
    .line 70
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->h(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 78
    .line 79
    sget v1, Ll2/i;->L6:I

    .line 80
    .line 81
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->r(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 89
    .line 90
    sget v1, Ll2/i;->I6:I

    .line 91
    .line 92
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->o(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 100
    .line 101
    sget v1, Ll2/i;->K6:I

    .line 102
    .line 103
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->q(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V

    .line 108
    .line 109
    .line 110
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 111
    .line 112
    sget v1, Ll2/i;->J6:I

    .line 113
    .line 114
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->p(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V

    .line 119
    .line 120
    .line 121
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 122
    .line 123
    sget v1, Ll2/i;->H6:I

    .line 124
    .line 125
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->n(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;Landroid/content/res/ColorStateList;)V

    .line 130
    .line 131
    .line 132
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 133
    .line 134
    sget v1, Ll2/i;->G6:I

    .line 135
    .line 136
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->g(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V

    .line 141
    .line 142
    .line 143
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 144
    .line 145
    sget v1, Ll2/i;->D6:I

    .line 146
    .line 147
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->d(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V

    .line 152
    .line 153
    .line 154
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 155
    .line 156
    sget v1, Ll2/i;->F6:I

    .line 157
    .line 158
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->f(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V

    .line 163
    .line 164
    .line 165
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 166
    .line 167
    sget v1, Ll2/i;->E6:I

    .line 168
    .line 169
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 170
    .line 171
    .line 172
    move-result p1

    .line 173
    invoke-static {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->e(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V

    .line 174
    .line 175
    .line 176
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/content/res/TypedArray;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;->a(Landroid/content/res/TypedArray;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
