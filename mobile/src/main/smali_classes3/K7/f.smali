.class public final LK7/f;
.super Ljava/lang/Object;
.source "annotationUtil.kt"


# static fields
.field public static final a:Li8/f;

.field public static final b:Li8/f;

.field public static final c:Li8/f;

.field public static final d:Li8/f;

.field public static final e:Li8/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "message"

    .line 2
    .line 3
    invoke-static {v0}, Li8/f;->j(Ljava/lang/String;)Li8/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "identifier(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, LK7/f;->a:Li8/f;

    .line 13
    .line 14
    const-string v0, "replaceWith"

    .line 15
    .line 16
    invoke-static {v0}, Li8/f;->j(Ljava/lang/String;)Li8/f;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, LK7/f;->b:Li8/f;

    .line 24
    .line 25
    const-string v0, "level"

    .line 26
    .line 27
    invoke-static {v0}, Li8/f;->j(Ljava/lang/String;)Li8/f;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    sput-object v0, LK7/f;->c:Li8/f;

    .line 35
    .line 36
    const-string v0, "expression"

    .line 37
    .line 38
    invoke-static {v0}, Li8/f;->j(Ljava/lang/String;)Li8/f;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sput-object v0, LK7/f;->d:Li8/f;

    .line 46
    .line 47
    const-string v0, "imports"

    .line 48
    .line 49
    invoke-static {v0}, Li8/f;->j(Ljava/lang/String;)Li8/f;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    sput-object v0, LK7/f;->e:Li8/f;

    .line 57
    .line 58
    return-void
.end method

.method public static final a(LG7/h;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)LK7/c;
    .locals 8

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "message"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "replaceWith"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "level"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, LK7/j;

    .line 22
    .line 23
    sget-object v3, LG7/k$a;->B:Li8/c;

    .line 24
    .line 25
    sget-object v1, LK7/f;->d:Li8/f;

    .line 26
    .line 27
    new-instance v2, Lo8/v;

    .line 28
    .line 29
    invoke-direct {v2, p2}, Lo8/v;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v1, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    sget-object v1, LK7/f;->e:Li8/f;

    .line 37
    .line 38
    new-instance v2, Lo8/b;

    .line 39
    .line 40
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    new-instance v5, LK7/f$a;

    .line 45
    .line 46
    invoke-direct {v5, p0}, LK7/f$a;-><init>(LG7/h;)V

    .line 47
    .line 48
    .line 49
    invoke-direct {v2, v4, v5}, Lo8/b;-><init>(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v1, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    filled-new-array {p2, v1}, [Le7/n;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-static {p2}, Lf7/L;->k([Le7/n;)Ljava/util/Map;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    const/16 v6, 0x8

    .line 65
    .line 66
    const/4 v7, 0x0

    .line 67
    const/4 v5, 0x0

    .line 68
    move-object v1, v0

    .line 69
    move-object v2, p0

    .line 70
    invoke-direct/range {v1 .. v7}, LK7/j;-><init>(LG7/h;Li8/c;Ljava/util/Map;ZILkotlin/jvm/internal/h;)V

    .line 71
    .line 72
    .line 73
    new-instance p2, LK7/j;

    .line 74
    .line 75
    sget-object v1, LG7/k$a;->y:Li8/c;

    .line 76
    .line 77
    sget-object v2, LK7/f;->a:Li8/f;

    .line 78
    .line 79
    new-instance v3, Lo8/v;

    .line 80
    .line 81
    invoke-direct {v3, p1}, Lo8/v;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-static {v2, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    sget-object v2, LK7/f;->b:Li8/f;

    .line 89
    .line 90
    new-instance v3, Lo8/a;

    .line 91
    .line 92
    invoke-direct {v3, v0}, Lo8/a;-><init>(LK7/c;)V

    .line 93
    .line 94
    .line 95
    invoke-static {v2, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    sget-object v2, LK7/f;->c:Li8/f;

    .line 100
    .line 101
    new-instance v3, Lo8/j;

    .line 102
    .line 103
    sget-object v4, LG7/k$a;->A:Li8/c;

    .line 104
    .line 105
    invoke-static {v4}, Li8/b;->m(Li8/c;)Li8/b;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    const-string v5, "topLevel(...)"

    .line 110
    .line 111
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-static {p3}, Li8/f;->j(Ljava/lang/String;)Li8/f;

    .line 115
    .line 116
    .line 117
    move-result-object p3

    .line 118
    const-string v5, "identifier(...)"

    .line 119
    .line 120
    invoke-static {p3, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-direct {v3, v4, p3}, Lo8/j;-><init>(Li8/b;Li8/f;)V

    .line 124
    .line 125
    .line 126
    invoke-static {v2, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 127
    .line 128
    .line 129
    move-result-object p3

    .line 130
    filled-new-array {p1, v0, p3}, [Le7/n;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-static {p1}, Lf7/L;->k([Le7/n;)Ljava/util/Map;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-direct {p2, p0, v1, p1, p4}, LK7/j;-><init>(LG7/h;Li8/c;Ljava/util/Map;Z)V

    .line 139
    .line 140
    .line 141
    return-object p2
.end method

.method public static synthetic b(LG7/h;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)LK7/c;
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    const-string p2, ""

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x4

    .line 8
    .line 9
    if-eqz p6, :cond_1

    .line 10
    .line 11
    const-string p3, "WARNING"

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p5, p5, 0x8

    .line 14
    .line 15
    if-eqz p5, :cond_2

    .line 16
    .line 17
    const/4 p4, 0x0

    .line 18
    :cond_2
    invoke-static {p0, p1, p2, p3, p4}, LK7/f;->a(LG7/h;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)LK7/c;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
