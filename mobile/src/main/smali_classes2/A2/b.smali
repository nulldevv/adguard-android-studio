.class public final LA2/b;
.super Ljava/lang/Object;
.source "TransitiveWarningHandler.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R&\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\u0008\u0012\u0004\u0012\u00020\u0019`\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "LA2/b;",
        "",
        "Landroid/view/View;",
        "rootView",
        "",
        "LA2/a;",
        "warnings",
        "<init>",
        "(Landroid/view/View;Ljava/util/List;)V",
        "",
        "c",
        "()Z",
        "Le7/E;",
        "b",
        "()V",
        "a",
        "Landroid/view/View;",
        "Ljava/util/List;",
        "Lb5/a;",
        "Lb5/a;",
        "snackBar",
        "d",
        "LA2/a;",
        "currentShownWarning",
        "Ljava/util/ArrayList;",
        "",
        "Lkotlin/collections/ArrayList;",
        "e",
        "Ljava/util/ArrayList;",
        "showWarningBundleHashCodes",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Landroid/view/View;

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LA2/a;",
            ">;"
        }
    .end annotation
.end field

.field public c:Lb5/a;

.field public d:LA2/a;

.field public e:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/view/View;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Ljava/util/List<",
            "LA2/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "rootView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "warnings"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LA2/b;->a:Landroid/view/View;

    .line 15
    .line 16
    iput-object p2, p0, LA2/b;->b:Ljava/util/List;

    .line 17
    .line 18
    new-instance p1, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LA2/b;->e:Ljava/util/ArrayList;

    .line 24
    .line 25
    return-void
.end method

.method public static final synthetic a(LA2/b;LA2/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA2/b;->d:LA2/a;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, LA2/b;->d:LA2/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, LA2/b;->d:LA2/a;

    .line 8
    .line 9
    iget-object v0, p0, LA2/b;->c:Lb5/a;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Lb5/c;->c(Z)V

    .line 15
    .line 16
    .line 17
    :cond_1
    return-void
.end method

.method public final c()Z
    .locals 8

    .line 1
    iget-object v0, p0, LA2/b;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    move-object v3, v1

    .line 19
    check-cast v3, LA2/a;

    .line 20
    .line 21
    invoke-virtual {v3}, LA2/a;->j()Lt7/a;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-interface {v4}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    check-cast v4, Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    invoke-virtual {v3}, LA2/a;->h()Ljava/lang/CharSequence;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    if-eqz v3, :cond_0

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    move-object v1, v2

    .line 45
    :goto_0
    check-cast v1, LA2/a;

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    if-nez v1, :cond_2

    .line 49
    .line 50
    invoke-virtual {p0}, LA2/b;->b()V

    .line 51
    .line 52
    .line 53
    return v0

    .line 54
    :cond_2
    invoke-virtual {v1}, LA2/a;->d()Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    const/4 v4, 0x1

    .line 59
    if-eqz v3, :cond_3

    .line 60
    .line 61
    iget-object v3, p0, LA2/b;->e:Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-virtual {v1}, LA2/a;->hashCode()I

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_3

    .line 76
    .line 77
    return v4

    .line 78
    :cond_3
    iget-object v3, p0, LA2/b;->d:LA2/a;

    .line 79
    .line 80
    invoke-static {v3, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    if-eqz v3, :cond_4

    .line 85
    .line 86
    return v4

    .line 87
    :cond_4
    new-instance v3, La5/h;

    .line 88
    .line 89
    iget-object v5, p0, LA2/b;->a:Landroid/view/View;

    .line 90
    .line 91
    invoke-direct {v3, v5}, La5/h;-><init>(Landroid/view/View;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1}, LA2/a;->h()Ljava/lang/CharSequence;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    new-instance v6, LA2/b$a;

    .line 99
    .line 100
    invoke-direct {v6, p0, v1}, LA2/b$a;-><init>(LA2/b;LA2/a;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3, v5, v6}, La5/b;->u(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)La5/b;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    move-object v5, v3

    .line 108
    check-cast v5, La5/h;

    .line 109
    .line 110
    invoke-virtual {v1}, LA2/a;->e()Ljava/lang/CharSequence;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    if-eqz v6, :cond_5

    .line 115
    .line 116
    invoke-virtual {v1}, LA2/a;->g()Lkotlin/jvm/functions/Function1;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    if-eqz v6, :cond_5

    .line 121
    .line 122
    invoke-virtual {v1}, LA2/a;->e()Ljava/lang/CharSequence;

    .line 123
    .line 124
    .line 125
    move-result-object v6

    .line 126
    new-instance v7, LA2/b$b;

    .line 127
    .line 128
    invoke-direct {v7, p0, v1}, LA2/b$b;-><init>(LA2/b;LA2/a;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v5, v6, v7}, La5/e;->E(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)La5/e;

    .line 132
    .line 133
    .line 134
    :cond_5
    check-cast v3, La5/j;

    .line 135
    .line 136
    invoke-virtual {v1}, LA2/a;->i()I

    .line 137
    .line 138
    .line 139
    move-result v5

    .line 140
    const/4 v6, 0x2

    .line 141
    invoke-static {v3, v5, v0, v6, v2}, La5/j$a;->b(La5/j;IZILjava/lang/Object;)La5/j;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    check-cast v0, La5/h;

    .line 146
    .line 147
    invoke-virtual {v1}, LA2/a;->b()Lt7/a;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v0, v4, v2}, La5/e;->F(ZLt7/a;)La5/e;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    check-cast v0, La5/h;

    .line 156
    .line 157
    invoke-virtual {v1}, LA2/a;->a()I

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    invoke-virtual {v0, v2}, La5/b;->k(I)La5/b;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    check-cast v0, La5/h;

    .line 166
    .line 167
    invoke-virtual {v0}, La5/b;->j()Lb5/c;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    check-cast v0, Lb5/a;

    .line 172
    .line 173
    iput-object v0, p0, LA2/b;->c:Lb5/a;

    .line 174
    .line 175
    iput-object v1, p0, LA2/b;->d:LA2/a;

    .line 176
    .line 177
    iget-object v0, p0, LA2/b;->e:Ljava/util/ArrayList;

    .line 178
    .line 179
    invoke-virtual {v1}, LA2/a;->hashCode()I

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    invoke-virtual {v1}, LA2/a;->c()Lt7/a;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    if-eqz v0, :cond_6

    .line 195
    .line 196
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    :cond_6
    iget-object v0, p0, LA2/b;->c:Lb5/a;

    .line 200
    .line 201
    if-eqz v0, :cond_7

    .line 202
    .line 203
    invoke-virtual {v0, v4}, Lb5/c;->c(Z)V

    .line 204
    .line 205
    .line 206
    :cond_7
    return v4
.end method
