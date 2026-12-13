.class public final LG/k$a;
.super Ljava/lang/Object;
.source "FilteringLogEventFilter.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG/k$a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000c\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u000c\u0010\u000bJ\u001b\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "LG/k$a;",
        "",
        "<init>",
        "()V",
        "LG/h;",
        "event",
        "LG/e;",
        "a",
        "(LG/h;)LG/e;",
        "",
        "b",
        "(LG/h;)Ljava/lang/String;",
        "c",
        "",
        "Ld3/a;",
        "d",
        "(LG/h;)Ljava/util/Set;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, LG/k$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LG/h;)LG/e;
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LG/h$k;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    sget-object p1, LG/e;->DNS:LG/e;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    instance-of v0, p1, LG/h$o;

    .line 14
    .line 15
    if-eqz v0, :cond_4

    .line 16
    .line 17
    check-cast p1, LG/h$o;

    .line 18
    .line 19
    invoke-virtual {p1}, LG/h$o;->b()LG/p;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, LG/p;->z()LG/q;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    sget-object v0, LG/k$a$a;->a:[I

    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    aget p1, v0, p1

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    if-eq p1, v0, :cond_3

    .line 37
    .line 38
    const/4 v0, 0x2

    .line 39
    if-eq p1, v0, :cond_2

    .line 40
    .line 41
    const/4 v0, 0x3

    .line 42
    if-ne p1, v0, :cond_1

    .line 43
    .line 44
    sget-object p1, LG/e;->Connection:LG/e;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    new-instance p1, Le7/l;

    .line 48
    .line 49
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 50
    .line 51
    .line 52
    throw p1

    .line 53
    :cond_2
    sget-object p1, LG/e;->HttpsTunnel:LG/e;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    sget-object p1, LG/e;->WebRequest:LG/e;

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_4
    instance-of v0, p1, LG/h$d;

    .line 60
    .line 61
    if-eqz v0, :cond_5

    .line 62
    .line 63
    sget-object p1, LG/e;->WebRequest:LG/e;

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_5
    instance-of v0, p1, LG/h$s;

    .line 67
    .line 68
    if-eqz v0, :cond_6

    .line 69
    .line 70
    sget-object p1, LG/e;->WebRequest:LG/e;

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_6
    instance-of v0, p1, LG/h$f;

    .line 74
    .line 75
    if-eqz v0, :cond_7

    .line 76
    .line 77
    sget-object p1, LG/e;->Connection:LG/e;

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_7
    instance-of v0, p1, LG/h$c;

    .line 81
    .line 82
    if-eqz v0, :cond_8

    .line 83
    .line 84
    sget-object p1, LG/e;->Firewall:LG/e;

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_8
    instance-of v0, p1, LG/h$h;

    .line 88
    .line 89
    if-eqz v0, :cond_9

    .line 90
    .line 91
    sget-object p1, LG/e;->Connection:LG/e;

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_9
    instance-of v0, p1, LG/h$r;

    .line 95
    .line 96
    if-eqz v0, :cond_a

    .line 97
    .line 98
    sget-object p1, LG/e;->RemovedHtmlElement:LG/e;

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_a
    instance-of p1, p1, LG/h$n;

    .line 102
    .line 103
    if-eqz p1, :cond_b

    .line 104
    .line 105
    sget-object p1, LG/e;->CookieModified:LG/e;

    .line 106
    .line 107
    :goto_0
    return-object p1

    .line 108
    :cond_b
    new-instance p1, Le7/l;

    .line 109
    .line 110
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 111
    .line 112
    .line 113
    throw p1
.end method

.method public final b(LG/h;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LG/h$c;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p1, LG/h$c;

    .line 11
    .line 12
    invoke-virtual {p1}, LG/h$c;->f()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    instance-of v0, p1, LG/h$d;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    check-cast p1, LG/h$d;

    .line 22
    .line 23
    invoke-virtual {p1}, LG/h$d;->f()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    instance-of v0, p1, LG/h$f;

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    check-cast p1, LG/h$f;

    .line 33
    .line 34
    invoke-virtual {p1}, LG/h$f;->e()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    instance-of v0, p1, LG/h$h;

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    check-cast p1, LG/h$h;

    .line 44
    .line 45
    invoke-virtual {p1}, LG/h$h;->e()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    goto :goto_0

    .line 50
    :cond_3
    instance-of v0, p1, LG/h$s;

    .line 51
    .line 52
    if-eqz v0, :cond_4

    .line 53
    .line 54
    check-cast p1, LG/h$s;

    .line 55
    .line 56
    invoke-virtual {p1}, LG/h$s;->f()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    goto :goto_0

    .line 61
    :cond_4
    instance-of v0, p1, LG/h$o;

    .line 62
    .line 63
    if-eqz v0, :cond_5

    .line 64
    .line 65
    check-cast p1, LG/h$o;

    .line 66
    .line 67
    invoke-virtual {p1}, LG/h$o;->b()LG/p;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, LG/p;->m()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    goto :goto_0

    .line 76
    :cond_5
    instance-of v0, p1, LG/h$r;

    .line 77
    .line 78
    if-eqz v0, :cond_6

    .line 79
    .line 80
    check-cast p1, LG/h$r;

    .line 81
    .line 82
    invoke-virtual {p1}, LG/h$r;->g()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    goto :goto_0

    .line 87
    :cond_6
    instance-of v0, p1, LG/h$n;

    .line 88
    .line 89
    if-eqz v0, :cond_7

    .line 90
    .line 91
    check-cast p1, LG/h$n;

    .line 92
    .line 93
    invoke-virtual {p1}, LG/h$n;->j()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    goto :goto_0

    .line 98
    :cond_7
    instance-of v0, p1, LG/h$k;

    .line 99
    .line 100
    if-eqz v0, :cond_8

    .line 101
    .line 102
    check-cast p1, LG/h$k;

    .line 103
    .line 104
    invoke-virtual {p1}, LG/h$k;->b()LG/a;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p1}, LG/a;->e()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    :goto_0
    return-object p1

    .line 113
    :cond_8
    new-instance p1, Le7/l;

    .line 114
    .line 115
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 116
    .line 117
    .line 118
    throw p1
.end method

.method public final c(LG/h;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LG/h$c;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p1, LG/h$c;

    .line 11
    .line 12
    invoke-virtual {p1}, LG/h$c;->g()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_8

    .line 17
    .line 18
    invoke-virtual {p1}, LG/h$c;->c()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto/16 :goto_0

    .line 23
    .line 24
    :cond_0
    instance-of v0, p1, LG/h$d;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    check-cast p1, LG/h$d;

    .line 29
    .line 30
    invoke-virtual {p1}, LG/h$d;->h()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-nez v0, :cond_8

    .line 35
    .line 36
    invoke-virtual {p1}, LG/h$d;->d()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    goto/16 :goto_0

    .line 41
    .line 42
    :cond_1
    instance-of v0, p1, LG/h$f;

    .line 43
    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    check-cast p1, LG/h$f;

    .line 47
    .line 48
    invoke-virtual {p1}, LG/h$f;->f()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-nez v0, :cond_8

    .line 53
    .line 54
    invoke-virtual {p1}, LG/h$f;->c()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    goto/16 :goto_0

    .line 59
    .line 60
    :cond_2
    instance-of v0, p1, LG/h$h;

    .line 61
    .line 62
    if-eqz v0, :cond_3

    .line 63
    .line 64
    check-cast p1, LG/h$h;

    .line 65
    .line 66
    invoke-virtual {p1}, LG/h$h;->g()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-nez v0, :cond_8

    .line 71
    .line 72
    invoke-virtual {p1}, LG/h$h;->c()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    goto :goto_0

    .line 77
    :cond_3
    instance-of v0, p1, LG/h$s;

    .line 78
    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    check-cast p1, LG/h$s;

    .line 82
    .line 83
    invoke-virtual {p1}, LG/h$s;->h()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    if-nez v0, :cond_8

    .line 88
    .line 89
    invoke-virtual {p1}, LG/h$s;->d()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    goto :goto_0

    .line 94
    :cond_4
    instance-of v0, p1, LG/h$o;

    .line 95
    .line 96
    if-eqz v0, :cond_5

    .line 97
    .line 98
    check-cast p1, LG/h$o;

    .line 99
    .line 100
    invoke-virtual {p1}, LG/h$o;->b()LG/p;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {v0}, LG/p;->s()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    if-nez v0, :cond_8

    .line 109
    .line 110
    invoke-virtual {p1}, LG/h$o;->b()LG/p;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-virtual {p1}, LG/p;->g()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    goto :goto_0

    .line 119
    :cond_5
    instance-of v0, p1, LG/h$r;

    .line 120
    .line 121
    if-eqz v0, :cond_6

    .line 122
    .line 123
    check-cast p1, LG/h$r;

    .line 124
    .line 125
    invoke-virtual {p1}, LG/h$r;->i()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    if-nez v0, :cond_8

    .line 130
    .line 131
    invoke-virtual {p1}, LG/h$r;->d()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    goto :goto_0

    .line 136
    :cond_6
    instance-of v0, p1, LG/h$n;

    .line 137
    .line 138
    if-eqz v0, :cond_7

    .line 139
    .line 140
    check-cast p1, LG/h$n;

    .line 141
    .line 142
    invoke-virtual {p1}, LG/h$n;->l()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    if-nez v0, :cond_8

    .line 147
    .line 148
    invoke-virtual {p1}, LG/h$n;->e()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    goto :goto_0

    .line 153
    :cond_7
    instance-of v0, p1, LG/h$k;

    .line 154
    .line 155
    if-eqz v0, :cond_9

    .line 156
    .line 157
    check-cast p1, LG/h$k;

    .line 158
    .line 159
    invoke-virtual {p1}, LG/h$k;->b()LG/a;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {v0}, LG/a;->h()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    if-nez v0, :cond_8

    .line 168
    .line 169
    invoke-virtual {p1}, LG/h$k;->b()LG/a;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-virtual {p1}, LG/a;->b()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    :cond_8
    :goto_0
    return-object v0

    .line 178
    :cond_9
    new-instance p1, Le7/l;

    .line 179
    .line 180
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 181
    .line 182
    .line 183
    throw p1
.end method

.method public final d(LG/h;)Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG/h;",
            ")",
            "Ljava/util/Set<",
            "Ld3/a;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LG/h$o;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    check-cast p1, LG/h$o;

    .line 12
    .line 13
    invoke-virtual {p1}, LG/h$o;->b()LG/p;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, LG/p;->t()Ljava/util/EnumSet;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object p1, v1

    .line 23
    :goto_0
    if-eqz p1, :cond_2

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    xor-int/lit8 v0, v0, 0x1

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    move-object v1, p1

    .line 34
    :cond_1
    if-eqz v1, :cond_2

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    sget-object p1, Ld3/a;->OTHER:Ld3/a;

    .line 38
    .line 39
    invoke-static {p1}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-string p1, "of(...)"

    .line 44
    .line 45
    invoke-static {v1, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    :goto_1
    return-object v1
.end method
