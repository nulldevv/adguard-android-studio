.class public final Lu0/a;
.super Lq3/a;
.source "Adaptation_N91.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lu0/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0019\u00a8\u0006\u001b"
    }
    d2 = {
        "Lu0/a;",
        "Lq3/a;",
        "Lq3/g;",
        "adapterFactory",
        "Landroid/content/Context;",
        "context",
        "La3/c;",
        "jsonSerializer",
        "<init>",
        "(Lq3/g;Landroid/content/Context;La3/c;)V",
        "Lq3/b;",
        "a",
        "()Lq3/b;",
        "Lx1/b;",
        "Ly1/b;",
        "e",
        "(Lx1/b;)Ly1/b;",
        "Lx1/a;",
        "Ly1/a;",
        "f",
        "(Lx1/a;)Ly1/a;",
        "d",
        "Landroid/content/Context;",
        "La3/c;",
        "",
        "Ljava/lang/String;",
        "actualPrefFileName",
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
.field public final d:Landroid/content/Context;

.field public final e:La3/c;

.field public final f:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lq3/g;Landroid/content/Context;La3/c;)V
    .locals 1

    .line 1
    const-string v0, "adapterFactory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "jsonSerializer"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1}, Lq3/a;-><init>(Lq3/g;)V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, Lu0/a;->d:Landroid/content/Context;

    .line 20
    .line 21
    iput-object p3, p0, Lu0/a;->e:La3/c;

    .line 22
    .line 23
    const-string p1, "base"

    .line 24
    .line 25
    iput-object p1, p0, Lu0/a;->f:Ljava/lang/String;

    .line 26
    .line 27
    return-void
.end method

.method public static final synthetic d(Lu0/a;)La3/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lu0/a;->e:La3/c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a()Lq3/b;
    .locals 7

    .line 1
    invoke-virtual {p0}, Lq3/a;->c()Lq3/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lr3/c$a;

    .line 6
    .line 7
    iget-object v2, p0, Lu0/a;->f:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v3, p0, Lu0/a;->d:Landroid/content/Context;

    .line 10
    .line 11
    invoke-direct {v1, v2, v3}, Lr3/c$a;-><init>(Ljava/lang/String;Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Lq3/g;->a(Lr3/c;)Lr3/b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lh3/d;

    .line 19
    .line 20
    const-string v2, "dns_selected_server"

    .line 21
    .line 22
    invoke-direct {v1, v2}, Lh3/d;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance v3, Lu0/a$c;

    .line 26
    .line 27
    invoke-direct {v3, p0}, Lu0/a$c;-><init>(Lu0/a;)V

    .line 28
    .line 29
    .line 30
    const/4 v4, 0x0

    .line 31
    invoke-interface {v0, v1, v4, v3}, Lr3/b;->o(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Lx1/c;

    .line 36
    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    invoke-virtual {v1}, Lx1/c;->a()La3/b;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Lx1/b;

    .line 44
    .line 45
    if-eqz v1, :cond_0

    .line 46
    .line 47
    invoke-virtual {v1}, Lx1/b;->a()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    move-object v1, v4

    .line 57
    :goto_0
    if-eqz v1, :cond_1

    .line 58
    .line 59
    const/high16 v3, -0x80000000

    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-eq v5, v3, :cond_1

    .line 66
    .line 67
    new-instance v3, Lh3/d;

    .line 68
    .line 69
    const-string v5, "selected_dns_server_id"

    .line 70
    .line 71
    invoke-direct {v3, v5}, Lh3/d;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {v0, v3, v1}, Lr3/b;->n(Lh3/c;Ljava/lang/Integer;)V

    .line 75
    .line 76
    .line 77
    new-instance v1, Lh3/d;

    .line 78
    .line 79
    invoke-direct {v1, v2}, Lh3/d;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-interface {v0, v1, v4}, Lr3/b;->r(Lh3/c;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    :cond_1
    new-instance v1, Lh3/d;

    .line 86
    .line 87
    const-string v2, "dns_custom_servers"

    .line 88
    .line 89
    invoke-direct {v1, v2}, Lh3/d;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-interface {v0, v1, v4}, Lr3/b;->c(Lh3/c;Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    if-eqz v1, :cond_3

    .line 97
    .line 98
    iget-object v3, p0, Lu0/a;->e:La3/c;

    .line 99
    .line 100
    new-instance v5, Ld3/a;

    .line 101
    .line 102
    sget-object v6, Lx1/b;->n:Lx1/b$a;

    .line 103
    .line 104
    invoke-direct {v5, v6}, Ld3/a;-><init>(La3/a;)V

    .line 105
    .line 106
    .line 107
    invoke-interface {v3, v1, v5}, La3/c;->a(Ljava/lang/String;La3/a;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    check-cast v1, Ljava/util/List;

    .line 112
    .line 113
    if-eqz v1, :cond_2

    .line 114
    .line 115
    new-instance v4, Ljava/util/ArrayList;

    .line 116
    .line 117
    const/16 v3, 0xa

    .line 118
    .line 119
    invoke-static {v1, v3}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    invoke-direct {v4, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 124
    .line 125
    .line 126
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    if-eqz v3, :cond_2

    .line 135
    .line 136
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    check-cast v3, Lx1/b;

    .line 141
    .line 142
    invoke-virtual {p0, v3}, Lu0/a;->e(Lx1/b;)Ly1/b;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-interface {v4, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_2
    new-instance v1, Lh3/d;

    .line 151
    .line 152
    invoke-direct {v1, v2}, Lh3/d;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    invoke-static {v4}, LA2/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    new-instance v3, Lu0/a$b;

    .line 160
    .line 161
    invoke-direct {v3, p0}, Lu0/a$b;-><init>(Lu0/a;)V

    .line 162
    .line 163
    .line 164
    invoke-interface {v0, v1, v2, v3}, Lr3/b;->s(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 165
    .line 166
    .line 167
    :cond_3
    sget-object v0, Lq3/b$a;->a:Lq3/b$a;

    .line 168
    .line 169
    return-object v0
.end method

.method public final e(Lx1/b;)Ly1/b;
    .locals 4

    .line 1
    new-instance v0, Ly1/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Lx1/b;->a()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {p1}, Lx1/b;->b()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p1}, Lx1/b;->c()Lx1/a;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {p0, v3}, Lu0/a;->f(Lx1/a;)Ly1/a;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {p1}, Lx1/b;->d()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {v0, v1, v2, v3, p1}, Ly1/b;-><init>(ILjava/lang/String;Ly1/a;Ljava/util/List;)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public final f(Lx1/a;)Ly1/a;
    .locals 1

    .line 1
    sget-object v0, Lu0/a$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    packed-switch p1, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    new-instance p1, Lm6/l;

    .line 13
    .line 14
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :pswitch_0
    sget-object p1, Ly1/a;->Multitypes:Ly1/a;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :pswitch_1
    sget-object p1, Ly1/a;->DoQ:Ly1/a;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :pswitch_2
    sget-object p1, Ly1/a;->DoT:Ly1/a;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :pswitch_3
    sget-object p1, Ly1/a;->DoH:Ly1/a;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :pswitch_4
    sget-object p1, Ly1/a;->Encrypted:Ly1/a;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :pswitch_5
    sget-object p1, Ly1/a;->Regular:Ly1/a;

    .line 34
    .line 35
    :goto_0
    return-object p1

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
