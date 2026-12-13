.class public final LB3/u;
.super LB3/n;
.source "SingleChoiceDialogInflater.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LB3/n<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\t\u0018\u00002\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J;\u0010\u000f\u001a\u00020\u000c2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000bH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J7\u0010\u0015\u001a\u00020\u000c\"\u0004\u0008\u0000\u0010\u0011*\u0008\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\u00020\u00138\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001c"
    }
    d2 = {
        "LB3/u;",
        "LB3/n;",
        "",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(Landroid/content/Context;)V",
        "Landroid/view/ViewGroup;",
        "rootView",
        "Lz3/b;",
        "dialogInterface",
        "Lkotlin/Function0;",
        "Lm6/E;",
        "dismissWithAnimation",
        "dismissImmediately",
        "o",
        "(Landroid/view/ViewGroup;Lz3/b;LB6/a;LB6/a;)V",
        "T",
        "LB3/s;",
        "",
        "containerId",
        "q",
        "(LB3/s;Landroid/view/ViewGroup;ILz3/b;)V",
        "j",
        "I",
        "f",
        "()I",
        "layoutId",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final j:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lz3/e;->SingleChoice:Lz3/e;

    .line 7
    .line 8
    invoke-direct {p0, v0, p1}, LB3/n;-><init>(Lz3/e;Landroid/content/Context;)V

    .line 9
    .line 10
    .line 11
    sget p1, Ll2/f;->h:I

    .line 12
    .line 13
    iput p1, p0, LB3/u;->j:I

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public f()I
    .locals 1

    .line 1
    iget v0, p0, LB3/u;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public o(Landroid/view/ViewGroup;Lz3/b;LB6/a;LB6/a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/ViewGroup;",
            "Lz3/b;",
            "LB6/a<",
            "Lm6/E;",
            ">;",
            "LB6/a<",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "rootView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dialogInterface"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "dismissWithAnimation"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "dismissImmediately"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, LB3/n;->c()Ljava/util/ArrayList;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_4

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, LB3/w;

    .line 40
    .line 41
    invoke-virtual {v1}, LB3/w;->b()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_0

    .line 54
    .line 55
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    check-cast v3, LB3/x;

    .line 60
    .line 61
    instance-of v4, v3, LB3/v;

    .line 62
    .line 63
    if-eqz v4, :cond_1

    .line 64
    .line 65
    check-cast v3, LB3/v;

    .line 66
    .line 67
    invoke-virtual {v1}, LB3/w;->a()I

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    invoke-virtual {p0, v3, p1, v4}, LB3/n;->n(LB3/v;Landroid/view/ViewGroup;I)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    instance-of v4, v3, LB3/q;

    .line 76
    .line 77
    if-eqz v4, :cond_2

    .line 78
    .line 79
    check-cast v3, LB3/q;

    .line 80
    .line 81
    invoke-virtual {v1}, LB3/w;->a()I

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    invoke-virtual {p0, v3, p1, v4, p2}, LB3/n;->m(LB3/q;Landroid/view/ViewGroup;ILz3/b;)V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    instance-of v4, v3, LB3/s;

    .line 90
    .line 91
    if-eqz v4, :cond_3

    .line 92
    .line 93
    check-cast v3, LB3/s;

    .line 94
    .line 95
    invoke-virtual {v1}, LB3/w;->a()I

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    invoke-virtual {p0, v3, p1, v4, p2}, LB3/u;->q(LB3/s;Landroid/view/ViewGroup;ILz3/b;)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_3
    invoke-static {}, LB3/n;->e()LF2/a;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    invoke-virtual {v3}, LB3/x;->b()LB3/x$a;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    new-instance v5, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    const-string v6, "Unknown element type "

    .line 117
    .line 118
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-virtual {v4, v3}, LF2/a;->warn(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_4
    invoke-static {p1}, Lz3/h;->m(Landroid/view/ViewGroup;)V

    .line 133
    .line 134
    .line 135
    invoke-static {p1, p4}, Lz3/h;->c(Landroid/view/ViewGroup;LB6/a;)V

    .line 136
    .line 137
    .line 138
    sget p2, Ll2/e;->x:I

    .line 139
    .line 140
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 141
    .line 142
    .line 143
    move-result-object p2

    .line 144
    const-string p4, "findViewById(...)"

    .line 145
    .line 146
    invoke-static {p2, p4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    check-cast p2, Landroid/view/ViewGroup;

    .line 150
    .line 151
    invoke-virtual {p0}, LB3/n;->l()Z

    .line 152
    .line 153
    .line 154
    move-result p4

    .line 155
    invoke-static {p2, p4}, Lz3/h;->k(Landroid/view/ViewGroup;Z)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    instance-of p2, p1, Landroid/view/ViewGroup;

    .line 163
    .line 164
    if-eqz p2, :cond_5

    .line 165
    .line 166
    check-cast p1, Landroid/view/ViewGroup;

    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_5
    const/4 p1, 0x0

    .line 170
    :goto_1
    if-eqz p1, :cond_6

    .line 171
    .line 172
    invoke-virtual {p0}, LB3/n;->b()Z

    .line 173
    .line 174
    .line 175
    move-result p2

    .line 176
    invoke-static {p1, p2, p3}, Lz3/h;->i(Landroid/view/ViewGroup;ZLB6/a;)V

    .line 177
    .line 178
    .line 179
    :cond_6
    return-void
.end method

.method public final q(LB3/s;Landroid/view/ViewGroup;ILz3/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LB3/s<",
            "TT;>;",
            "Landroid/view/ViewGroup;",
            "I",
            "Lz3/b;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, LB3/u$b;

    .line 2
    .line 3
    invoke-direct {v0, p2}, LB3/u$b;-><init>(Landroid/view/ViewGroup;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p2, p3, v0}, Lz3/h;->f(Landroid/view/ViewGroup;ILB6/a;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    const/4 p3, 0x0

    .line 13
    invoke-virtual {p2, p3}, Landroidx/recyclerview/widget/RecyclerView;->setClipToPadding(Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2, p3}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, LB3/x;->a()I

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    invoke-static {p2, p3}, Lz3/h;->g(Landroid/view/View;I)V

    .line 24
    .line 25
    .line 26
    new-instance p3, LB3/u$a;

    .line 27
    .line 28
    invoke-direct {p3, p1, p4}, LB3/u$a;-><init>(LB3/s;Lz3/b;)V

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x2

    .line 32
    const/4 p4, 0x0

    .line 33
    invoke-static {p2, p4, p3, p1, p4}, LL3/l;->b(Landroidx/recyclerview/widget/RecyclerView;LL3/q;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LL3/o;

    .line 34
    .line 35
    .line 36
    return-void
.end method
