.class public final LN2/a$e;
.super Lkotlin/jvm/internal/r;
.source "ExportViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN2/a;->x(LO2/d$d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LO2/e;",
        "LO2/e;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LO2/e;",
        "state",
        "a",
        "(LO2/e;)LO2/e;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LN2/a;

.field public final synthetic i:LO2/d$d;


# direct methods
.method public constructor <init>(LN2/a;LO2/d$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN2/a$e;->e:LN2/a;

    .line 2
    .line 3
    iput-object p2, p0, LN2/a$e;->i:LO2/d$d;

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
.method public final a(LO2/e;)LO2/e;
    .locals 4

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LO2/e;->d()LO2/f;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    instance-of v0, v0, LO2/f$c;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_0
    iget-object p1, p0, LN2/a$e;->e:LN2/a;

    .line 16
    .line 17
    invoke-static {p1}, LN2/a;->n(LN2/a;)LL/q;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object v0, p0, LN2/a$e;->i:LO2/d$d;

    .line 22
    .line 23
    invoke-virtual {v0}, LO2/d$d;->a()Landroid/net/Uri;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-interface {p1, v0}, LL/q;->c(Landroid/net/Uri;)Lj0/a;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    instance-of v0, p1, Lj0/a$a;

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    check-cast p1, Lj0/a$a;

    .line 37
    .line 38
    invoke-virtual {p1}, Lj0/a$a;->b()Lj0/d;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Lj0/d;->a()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    iget-object p1, p0, LN2/a$e;->e:LN2/a;

    .line 53
    .line 54
    invoke-static {p1}, LN2/a;->n(LN2/a;)LL/q;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iget-object v0, p0, LN2/a$e;->i:LO2/d$d;

    .line 59
    .line 60
    invoke-virtual {v0}, LO2/d$d;->a()Landroid/net/Uri;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-interface {p1, v0}, LL/q;->e(Landroid/net/Uri;)V

    .line 65
    .line 66
    .line 67
    new-instance p1, LO2/e;

    .line 68
    .line 69
    sget-object v0, LO2/g;->a:LO2/g;

    .line 70
    .line 71
    invoke-direct {p1, v1, v0}, LO2/e;-><init>(LO2/b;LO2/f;)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    iget-object v0, p0, LN2/a$e;->e:LN2/a;

    .line 76
    .line 77
    invoke-virtual {p1}, Lj0/d;->b()LL/d;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {p1}, Lj0/d;->a()Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-static {v0, v1, v2}, LN2/a;->l(LN2/a;LL/d;Ljava/util/List;)Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    new-instance v1, LO2/e;

    .line 90
    .line 91
    new-instance v2, LO2/b;

    .line 92
    .line 93
    iget-object v3, p0, LN2/a$e;->i:LO2/d$d;

    .line 94
    .line 95
    invoke-virtual {v3}, LO2/d$d;->a()Landroid/net/Uri;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-direct {v2, v3, p1}, LO2/b;-><init>(Landroid/net/Uri;Lj0/d;)V

    .line 100
    .line 101
    .line 102
    new-instance p1, LO2/f$a;

    .line 103
    .line 104
    const/4 v3, 0x0

    .line 105
    invoke-direct {p1, v0, v3}, LO2/f$a;-><init>(Ljava/util/List;Z)V

    .line 106
    .line 107
    .line 108
    invoke-direct {v1, v2, p1}, LO2/e;-><init>(LO2/b;LO2/f;)V

    .line 109
    .line 110
    .line 111
    move-object p1, v1

    .line 112
    goto :goto_1

    .line 113
    :cond_2
    sget-object v0, Lj0/a$d;->b:Lj0/a$d;

    .line 114
    .line 115
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-eqz v0, :cond_3

    .line 120
    .line 121
    new-instance p1, LO2/e;

    .line 122
    .line 123
    sget-object v0, LO2/g;->a:LO2/g;

    .line 124
    .line 125
    invoke-direct {p1, v1, v0}, LO2/e;-><init>(LO2/b;LO2/f;)V

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_3
    instance-of v0, p1, Lj0/a$c;

    .line 130
    .line 131
    if-eqz v0, :cond_4

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_4
    instance-of p1, p1, Lj0/a$b;

    .line 135
    .line 136
    if-eqz p1, :cond_5

    .line 137
    .line 138
    :goto_0
    iget-object p1, p0, LN2/a$e;->e:LN2/a;

    .line 139
    .line 140
    invoke-static {p1}, LN2/a;->n(LN2/a;)LL/q;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    iget-object v0, p0, LN2/a$e;->i:LO2/d$d;

    .line 145
    .line 146
    invoke-virtual {v0}, LO2/d$d;->a()Landroid/net/Uri;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-interface {p1, v0}, LL/q;->e(Landroid/net/Uri;)V

    .line 151
    .line 152
    .line 153
    new-instance p1, LO2/e;

    .line 154
    .line 155
    sget-object v0, LO2/g;->a:LO2/g;

    .line 156
    .line 157
    invoke-direct {p1, v1, v0}, LO2/e;-><init>(LO2/b;LO2/f;)V

    .line 158
    .line 159
    .line 160
    :goto_1
    return-object p1

    .line 161
    :cond_5
    new-instance p1, Le7/l;

    .line 162
    .line 163
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 164
    .line 165
    .line 166
    throw p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LO2/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN2/a$e;->a(LO2/e;)LO2/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
