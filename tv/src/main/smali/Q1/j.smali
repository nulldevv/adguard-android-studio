.class public final LQ1/j;
.super Ljava/lang/Object;
.source "TvDeepLinkHandler.kt"

# interfaces
.implements LQ1/f;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J1\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "LQ1/j;",
        "LQ1/f;",
        "Lp2/e;",
        "bus",
        "LQ1/d;",
        "launcher",
        "<init>",
        "(Lp2/e;LQ1/d;)V",
        "Landroid/content/Context;",
        "context",
        "LQ1/c;",
        "action",
        "Landroid/net/Uri;",
        "sourceUri",
        "",
        "flags",
        "LQ1/g;",
        "a",
        "(Landroid/content/Context;LQ1/c;Landroid/net/Uri;I)LQ1/g;",
        "Lp2/e;",
        "b",
        "LQ1/d;",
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
.field public final a:Lp2/e;

.field public final b:LQ1/d;


# direct methods
.method public constructor <init>(Lp2/e;LQ1/d;)V
    .locals 1

    const-string v0, "bus"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "launcher"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LQ1/j;->a:Lp2/e;

    .line 3
    iput-object p2, p0, LQ1/j;->b:LQ1/d;

    return-void
.end method

.method public synthetic constructor <init>(Lp2/e;LQ1/d;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 4
    sget-object p2, LQ1/b;->a:LQ1/b;

    .line 5
    :cond_0
    invoke-direct {p0, p1, p2}, LQ1/j;-><init>(Lp2/e;LQ1/d;)V

    return-void
.end method

.method public static final synthetic b(LQ1/j;)LQ1/d;
    .locals 0

    .line 1
    iget-object p0, p0, LQ1/j;->b:LQ1/d;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a(Landroid/content/Context;LQ1/c;Landroid/net/Uri;I)LQ1/g;
    .locals 8

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "action"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of v0, p2, LQ1/c$c;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, LQ1/j;->a:Lp2/e;

    .line 16
    .line 17
    new-instance v1, LF1/a;

    .line 18
    .line 19
    check-cast p2, LQ1/c$c;

    .line 20
    .line 21
    invoke-virtual {p2}, LQ1/c$c;->a()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {p2}, LQ1/c$c;->b()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-direct {v1, v2, p2}, LF1/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-class p2, LF1/a;

    .line 33
    .line 34
    invoke-static {p2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-interface {v0, p2, v1}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-static {p0}, LQ1/j;->b(LQ1/j;)LQ1/d;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const-class v4, Lcom/adguard/android/ui/activity/tv/TvMainActivity;

    .line 46
    .line 47
    const-string v5, "navigate to tv dns servers"

    .line 48
    .line 49
    move-object v3, p1

    .line 50
    move-object v6, p3

    .line 51
    move v7, p4

    .line 52
    invoke-interface/range {v2 .. v7}, LQ1/d;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 53
    .line 54
    .line 55
    sget-object p1, LQ1/g$a;->a:LQ1/g$a;

    .line 56
    .line 57
    goto/16 :goto_1

    .line 58
    .line 59
    :cond_0
    instance-of v0, p2, LQ1/c$d;

    .line 60
    .line 61
    if-eqz v0, :cond_1

    .line 62
    .line 63
    iget-object v0, p0, LQ1/j;->a:Lp2/e;

    .line 64
    .line 65
    new-instance v1, LF1/b;

    .line 66
    .line 67
    check-cast p2, LQ1/c$d;

    .line 68
    .line 69
    invoke-virtual {p2}, LQ1/c$d;->a()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-direct {v1, p2}, LF1/b;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    const-class p2, LF1/b;

    .line 77
    .line 78
    invoke-static {p2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-interface {v0, p2, v1}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-static {p0}, LQ1/j;->b(LQ1/j;)LQ1/d;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    const-class v4, Lcom/adguard/android/ui/activity/tv/TvMainActivity;

    .line 90
    .line 91
    const-string v5, "navigate to tv dns servers"

    .line 92
    .line 93
    move-object v3, p1

    .line 94
    move-object v6, p3

    .line 95
    move v7, p4

    .line 96
    invoke-interface/range {v2 .. v7}, LQ1/d;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 97
    .line 98
    .line 99
    sget-object p1, LQ1/g$a;->a:LQ1/g$a;

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_1
    sget-object v0, LQ1/c$l;->a:LQ1/c$l;

    .line 103
    .line 104
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-eqz v0, :cond_2

    .line 109
    .line 110
    invoke-static {p0}, LQ1/j;->b(LQ1/j;)LQ1/d;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    const-class v3, Lcom/adguard/android/ui/activity/tv/TvMainActivity;

    .line 115
    .line 116
    const-string v4, "navigate to tv about license"

    .line 117
    .line 118
    move-object v2, p1

    .line 119
    move-object v5, p3

    .line 120
    move v6, p4

    .line 121
    invoke-interface/range {v1 .. v6}, LQ1/d;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 122
    .line 123
    .line 124
    sget-object p1, LQ1/g$a;->a:LQ1/g$a;

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_2
    sget-object p1, LQ1/c$i;->a:LQ1/c$i;

    .line 128
    .line 129
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    if-eqz p1, :cond_3

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_3
    sget-object p1, LQ1/c$j;->a:LQ1/c$j;

    .line 137
    .line 138
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    if-eqz p1, :cond_4

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_4
    instance-of p1, p2, LQ1/c$b;

    .line 146
    .line 147
    if-eqz p1, :cond_5

    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_5
    instance-of p1, p2, LQ1/c$f;

    .line 151
    .line 152
    if-eqz p1, :cond_6

    .line 153
    .line 154
    goto :goto_0

    .line 155
    :cond_6
    instance-of p1, p2, LQ1/c$a;

    .line 156
    .line 157
    if-eqz p1, :cond_7

    .line 158
    .line 159
    goto :goto_0

    .line 160
    :cond_7
    instance-of p1, p2, LQ1/c$g;

    .line 161
    .line 162
    if-eqz p1, :cond_8

    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_8
    sget-object p1, LQ1/c$k;->a:LQ1/c$k;

    .line 166
    .line 167
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    if-eqz p1, :cond_9

    .line 172
    .line 173
    goto :goto_0

    .line 174
    :cond_9
    instance-of p1, p2, LQ1/c$e;

    .line 175
    .line 176
    if-eqz p1, :cond_a

    .line 177
    .line 178
    goto :goto_0

    .line 179
    :cond_a
    instance-of p1, p2, LQ1/c$h;

    .line 180
    .line 181
    if-eqz p1, :cond_b

    .line 182
    .line 183
    :goto_0
    sget-object p1, LQ1/g$b;->a:LQ1/g$b;

    .line 184
    .line 185
    :goto_1
    return-object p1

    .line 186
    :cond_b
    new-instance p1, Lm6/l;

    .line 187
    .line 188
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 189
    .line 190
    .line 191
    throw p1
.end method
