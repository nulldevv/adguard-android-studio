.class public final Lx/b;
.super Ljava/lang/Object;
.source "AdGuardEventsPropertiesProvider.kt"

# interfaces
.implements LM2/u;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx/b$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J#\u0010\u0016\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u0014*\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010 R$\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"R\u0014\u0010\'\u001a\u00020$8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008%\u0010&\u00a8\u0006("
    }
    d2 = {
        "Lx/b;",
        "LM2/u;",
        "Lt4/c;",
        "buildAuthenticity",
        "Lt1/x;",
        "generalSettingsStorage",
        "Lt1/L;",
        "plusSettingsStorage",
        "Lp2/e;",
        "bus",
        "<init>",
        "(Lt4/c;Lt1/x;Lt1/L;Lp2/e;)V",
        "LM2/h;",
        "a",
        "()LM2/h;",
        "current",
        "b",
        "(LM2/h;)LM2/h;",
        "Lkotlin/Function1;",
        "LM2/i;",
        "Lm6/E;",
        "callback",
        "c",
        "(Lkotlin/jvm/functions/Function1;)V",
        "LH0/j;",
        "event",
        "f",
        "(LH0/j;)V",
        "g",
        "(LM2/h;)V",
        "Lt4/c;",
        "Lt1/x;",
        "Lt1/L;",
        "d",
        "Lkotlin/jvm/functions/Function1;",
        "recalculationCallback",
        "LH0/i;",
        "e",
        "()LH0/i;",
        "cachedPlusState",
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
.field public final a:Lt4/c;

.field public final b:Lt1/x;

.field public final c:Lt1/L;

.field public d:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LM2/i;",
            "Lm6/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lt4/c;Lt1/x;Lt1/L;Lp2/e;)V
    .locals 7

    .line 1
    const-string v0, "buildAuthenticity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "generalSettingsStorage"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "plusSettingsStorage"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "bus"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lx/b;->a:Lt4/c;

    .line 25
    .line 26
    iput-object p2, p0, Lx/b;->b:Lt1/x;

    .line 27
    .line 28
    iput-object p3, p0, Lx/b;->c:Lt1/L;

    .line 29
    .line 30
    new-instance v6, Lx/b$a;

    .line 31
    .line 32
    invoke-direct {v6, p0}, Lx/b$a;-><init>(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    const-class p1, LH0/j;

    .line 36
    .line 37
    invoke-static {p1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v4, 0x0

    .line 43
    const/4 v5, 0x1

    .line 44
    move-object v1, p4

    .line 45
    invoke-interface/range {v1 .. v6}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public static final synthetic d(Lx/b;LH0/j;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lx/b;->f(LH0/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()LM2/h;
    .locals 15

    .line 1
    new-instance v14, LM2/h;

    .line 2
    .line 3
    const/16 v12, 0x7ff

    .line 4
    .line 5
    const/4 v13, 0x0

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v8, 0x0

    .line 14
    const/4 v9, 0x0

    .line 15
    const/4 v10, 0x0

    .line 16
    const/4 v11, 0x0

    .line 17
    move-object v0, v14

    .line 18
    invoke-direct/range {v0 .. v13}, LM2/h;-><init>(Ljava/lang/Boolean;LM2/f;LM2/l;LM2/a;LM2/q;LM2/e;LM2/k;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, LM2/v;->a:LM2/v;

    .line 22
    .line 23
    iget-object v1, p0, Lx/b;->b:Lt1/x;

    .line 24
    .line 25
    invoke-interface {v1}, Lt1/x;->b()Ljava/lang/Long;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, LM2/v;->a(Ljava/lang/Long;)LM2/k;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v14, v0}, LM2/h;->j(LM2/k;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v14}, Lx/b;->g(LM2/h;)V

    .line 37
    .line 38
    .line 39
    return-object v14
.end method

.method public b(LM2/h;)LM2/h;
    .locals 2

    .line 1
    const-string v0, "current"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LM2/v;->a:LM2/v;

    .line 7
    .line 8
    iget-object v1, p0, Lx/b;->b:Lt1/x;

    .line 9
    .line 10
    invoke-interface {v1}, Lt1/x;->b()Ljava/lang/Long;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, LM2/v;->a(Ljava/lang/Long;)LM2/k;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p1, v0}, LM2/h;->j(LM2/k;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lx/b;->g(LM2/h;)V

    .line 22
    .line 23
    .line 24
    return-object p1
.end method

.method public c(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LM2/i;",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "callback"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lx/b;->d:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    return-void
.end method

.method public final e()LH0/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lx/b;->c:Lt1/L;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/L;->b()LH0/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, LH0/i$t;->e:LH0/i$t;

    .line 10
    .line 11
    :cond_0
    return-object v0
.end method

.method public final f(LH0/j;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lx/b;->d:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    sget-object v0, LM2/i;->Licensing:LM2/i;

    .line 6
    .line 7
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final g(LM2/h;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lx/b;->e()LH0/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, LH0/i$n;

    .line 6
    .line 7
    if-eqz v1, :cond_4

    .line 8
    .line 9
    check-cast v0, LH0/i$n;

    .line 10
    .line 11
    invoke-virtual {v0}, LH0/i$n;->b()LH0/i$l;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, LH0/i$l$a;->e:LH0/i$l$a;

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    sget-object v0, LM2/l;->Lifetime:LM2/l;

    .line 24
    .line 25
    goto/16 :goto_2

    .line 26
    .line 27
    :cond_0
    sget-object v1, LH0/i$l$b;->e:LH0/i$l$b;

    .line 28
    .line 29
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    instance-of v1, v0, LH0/i$l$c;

    .line 37
    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    :goto_0
    sget-object v0, LM2/l;->Other:LM2/l;

    .line 41
    .line 42
    goto/16 :goto_2

    .line 43
    .line 44
    :cond_2
    instance-of v0, v0, LH0/i$l$d;

    .line 45
    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    sget-object v0, LM2/l;->Other:LM2/l;

    .line 49
    .line 50
    goto/16 :goto_2

    .line 51
    .line 52
    :cond_3
    new-instance p1, Lm6/l;

    .line 53
    .line 54
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 55
    .line 56
    .line 57
    throw p1

    .line 58
    :cond_4
    instance-of v1, v0, LH0/i$o;

    .line 59
    .line 60
    const/4 v2, 0x2

    .line 61
    const/4 v3, 0x1

    .line 62
    if-eqz v1, :cond_7

    .line 63
    .line 64
    check-cast v0, LH0/i$o;

    .line 65
    .line 66
    invoke-virtual {v0}, LH0/i$o;->f()LH0/i$q;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    sget-object v1, Lx/b$b;->a:[I

    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    aget v0, v1, v0

    .line 77
    .line 78
    if-eq v0, v3, :cond_6

    .line 79
    .line 80
    if-ne v0, v2, :cond_5

    .line 81
    .line 82
    sget-object v0, LM2/l;->Annual:LM2/l;

    .line 83
    .line 84
    goto/16 :goto_2

    .line 85
    .line 86
    :cond_5
    new-instance p1, Lm6/l;

    .line 87
    .line 88
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 89
    .line 90
    .line 91
    throw p1

    .line 92
    :cond_6
    sget-object v0, LM2/l;->Monthly:LM2/l;

    .line 93
    .line 94
    goto/16 :goto_2

    .line 95
    .line 96
    :cond_7
    instance-of v1, v0, LH0/i$p;

    .line 97
    .line 98
    if-eqz v1, :cond_a

    .line 99
    .line 100
    check-cast v0, LH0/i$p;

    .line 101
    .line 102
    invoke-virtual {v0}, LH0/i$p;->f()LH0/i$q;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    sget-object v1, Lx/b$b;->a:[I

    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    aget v0, v1, v0

    .line 113
    .line 114
    if-eq v0, v3, :cond_9

    .line 115
    .line 116
    if-ne v0, v2, :cond_8

    .line 117
    .line 118
    sget-object v0, LM2/l;->Annual:LM2/l;

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_8
    new-instance p1, Lm6/l;

    .line 122
    .line 123
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 124
    .line 125
    .line 126
    throw p1

    .line 127
    :cond_9
    sget-object v0, LM2/l;->Monthly:LM2/l;

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_a
    sget-object v1, LH0/i$d;->e:LH0/i$d;

    .line 131
    .line 132
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-eqz v1, :cond_b

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_b
    sget-object v1, LH0/i$a;->e:LH0/i$a;

    .line 140
    .line 141
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    if-eqz v1, :cond_c

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_c
    sget-object v1, LH0/i$t;->e:LH0/i$t;

    .line 149
    .line 150
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    if-eqz v1, :cond_d

    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_d
    instance-of v1, v0, LH0/i$j;

    .line 158
    .line 159
    if-eqz v1, :cond_e

    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_e
    instance-of v1, v0, LH0/i$c;

    .line 163
    .line 164
    if-eqz v1, :cond_f

    .line 165
    .line 166
    goto :goto_1

    .line 167
    :cond_f
    instance-of v1, v0, LH0/i$k;

    .line 168
    .line 169
    if-eqz v1, :cond_10

    .line 170
    .line 171
    goto :goto_1

    .line 172
    :cond_10
    instance-of v1, v0, LH0/i$i;

    .line 173
    .line 174
    if-eqz v1, :cond_11

    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_11
    instance-of v1, v0, LH0/i$b;

    .line 178
    .line 179
    if-eqz v1, :cond_12

    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_12
    instance-of v1, v0, LH0/i$e;

    .line 183
    .line 184
    if-eqz v1, :cond_13

    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_13
    instance-of v1, v0, LH0/i$s;

    .line 188
    .line 189
    if-eqz v1, :cond_14

    .line 190
    .line 191
    goto :goto_1

    .line 192
    :cond_14
    instance-of v0, v0, LH0/i$f;

    .line 193
    .line 194
    if-eqz v0, :cond_24

    .line 195
    .line 196
    :goto_1
    sget-object v0, LM2/l;->Other:LM2/l;

    .line 197
    .line 198
    :goto_2
    invoke-virtual {p1, v0}, LM2/h;->k(LM2/l;)V

    .line 199
    .line 200
    .line 201
    iget-object v0, p0, Lx/b;->a:Lt4/c;

    .line 202
    .line 203
    invoke-interface {v0}, Lt4/c;->a()Ljava/lang/Boolean;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 208
    .line 209
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    if-nez v0, :cond_23

    .line 214
    .line 215
    invoke-virtual {p0}, Lx/b;->e()LH0/i;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    sget-object v1, LH0/i$t;->e:LH0/i$t;

    .line 220
    .line 221
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-eqz v1, :cond_15

    .line 226
    .line 227
    goto :goto_3

    .line 228
    :cond_15
    instance-of v1, v0, LH0/i$b;

    .line 229
    .line 230
    if-eqz v1, :cond_16

    .line 231
    .line 232
    goto :goto_3

    .line 233
    :cond_16
    sget-object v1, LH0/i$d;->e:LH0/i$d;

    .line 234
    .line 235
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    if-eqz v1, :cond_17

    .line 240
    .line 241
    goto :goto_3

    .line 242
    :cond_17
    sget-object v1, LH0/i$a;->e:LH0/i$a;

    .line 243
    .line 244
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v1

    .line 248
    if-eqz v1, :cond_18

    .line 249
    .line 250
    goto :goto_3

    .line 251
    :cond_18
    instance-of v1, v0, LH0/i$i;

    .line 252
    .line 253
    if-eqz v1, :cond_19

    .line 254
    .line 255
    goto :goto_3

    .line 256
    :cond_19
    instance-of v1, v0, LH0/i$j;

    .line 257
    .line 258
    if-eqz v1, :cond_1a

    .line 259
    .line 260
    goto :goto_3

    .line 261
    :cond_1a
    instance-of v1, v0, LH0/i$c;

    .line 262
    .line 263
    if-eqz v1, :cond_1b

    .line 264
    .line 265
    goto :goto_3

    .line 266
    :cond_1b
    instance-of v1, v0, LH0/i$k;

    .line 267
    .line 268
    if-eqz v1, :cond_1c

    .line 269
    .line 270
    :goto_3
    sget-object v0, LM2/f;->Free:LM2/f;

    .line 271
    .line 272
    goto :goto_6

    .line 273
    :cond_1c
    instance-of v1, v0, LH0/i$f;

    .line 274
    .line 275
    if-eqz v1, :cond_1d

    .line 276
    .line 277
    goto :goto_4

    .line 278
    :cond_1d
    instance-of v1, v0, LH0/i$s;

    .line 279
    .line 280
    if-eqz v1, :cond_1e

    .line 281
    .line 282
    :goto_4
    sget-object v0, LM2/f;->Trial:LM2/f;

    .line 283
    .line 284
    goto :goto_6

    .line 285
    :cond_1e
    instance-of v1, v0, LH0/i$n;

    .line 286
    .line 287
    if-eqz v1, :cond_1f

    .line 288
    .line 289
    goto :goto_5

    .line 290
    :cond_1f
    instance-of v1, v0, LH0/i$o;

    .line 291
    .line 292
    if-eqz v1, :cond_20

    .line 293
    .line 294
    goto :goto_5

    .line 295
    :cond_20
    instance-of v1, v0, LH0/i$p;

    .line 296
    .line 297
    if-eqz v1, :cond_21

    .line 298
    .line 299
    goto :goto_5

    .line 300
    :cond_21
    instance-of v0, v0, LH0/i$e;

    .line 301
    .line 302
    if-eqz v0, :cond_22

    .line 303
    .line 304
    :goto_5
    sget-object v0, LM2/f;->Premium:LM2/f;

    .line 305
    .line 306
    goto :goto_6

    .line 307
    :cond_22
    new-instance p1, Lm6/l;

    .line 308
    .line 309
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 310
    .line 311
    .line 312
    throw p1

    .line 313
    :cond_23
    sget-object v0, LM2/f;->Mod:LM2/f;

    .line 314
    .line 315
    :goto_6
    invoke-virtual {p1, v0}, LM2/h;->i(LM2/f;)V

    .line 316
    .line 317
    .line 318
    return-void

    .line 319
    :cond_24
    new-instance p1, Lm6/l;

    .line 320
    .line 321
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 322
    .line 323
    .line 324
    throw p1
.end method
