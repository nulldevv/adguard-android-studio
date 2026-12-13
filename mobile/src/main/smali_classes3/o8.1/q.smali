.class public final Lo8/q;
.super Lo8/g;
.source "constantValues.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo8/q$a;,
        Lo8/q$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo8/g<",
        "Lo8/q$b;",
        ">;"
    }
.end annotation


# static fields
.field public static final b:Lo8/q$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lo8/q$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lo8/q$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lo8/q;->b:Lo8/q$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Li8/b;I)V
    .locals 1

    const-string v0, "classId"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Lo8/f;

    invoke-direct {v0, p1, p2}, Lo8/f;-><init>(Li8/b;I)V

    invoke-direct {p0, v0}, Lo8/q;-><init>(Lo8/f;)V

    return-void
.end method

.method public constructor <init>(Lo8/f;)V
    .locals 1

    const-string v0, "value"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lo8/q$b$b;

    invoke-direct {v0, p1}, Lo8/q$b$b;-><init>(Lo8/f;)V

    invoke-direct {p0, v0}, Lo8/q;-><init>(Lo8/q$b;)V

    return-void
.end method

.method public constructor <init>(Lo8/q$b;)V
    .locals 1

    const-string v0, "value"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Lo8/g;-><init>(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public a(LJ7/H;)LA8/G;
    .locals 3

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LA8/d0;->i:LA8/d0$a;

    .line 7
    .line 8
    invoke-virtual {v0}, LA8/d0$a;->i()LA8/d0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {p1}, LJ7/H;->o()LG7/h;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, LG7/h;->E()LJ7/e;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v2, "getKClass(...)"

    .line 21
    .line 22
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance v2, LA8/n0;

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lo8/q;->c(LJ7/H;)LA8/G;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-direct {v2, p1}, LA8/n0;-><init>(LA8/G;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {v0, v1, p1}, LA8/H;->g(LA8/d0;LJ7/e;Ljava/util/List;)LA8/O;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1
.end method

.method public final c(LJ7/H;)LA8/G;
    .locals 5

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lo8/g;->b()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lo8/q$b;

    .line 11
    .line 12
    instance-of v1, v0, Lo8/q$b$a;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lo8/g;->b()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lo8/q$b$a;

    .line 21
    .line 22
    invoke-virtual {p1}, Lo8/q$b$a;->a()LA8/G;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_0
    instance-of v0, v0, Lo8/q$b$b;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    invoke-virtual {p0}, Lo8/g;->b()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lo8/q$b$b;

    .line 36
    .line 37
    invoke-virtual {v0}, Lo8/q$b$b;->c()Lo8/f;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Lo8/f;->a()Li8/b;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0}, Lo8/f;->b()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    invoke-static {p1, v1}, LJ7/x;->a(LJ7/H;Li8/b;)LJ7/e;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    if-nez v2, :cond_1

    .line 54
    .line 55
    sget-object p1, LC8/j;->UNRESOLVED_KCLASS_CONSTANT_VALUE:LC8/j;

    .line 56
    .line 57
    invoke-virtual {v1}, Li8/b;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    const-string v2, "toString(...)"

    .line 62
    .line 63
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    filled-new-array {v1, v0}, [Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-static {p1, v0}, LC8/k;->d(LC8/j;[Ljava/lang/String;)LC8/h;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    return-object p1

    .line 79
    :cond_1
    invoke-interface {v2}, LJ7/e;->r()LA8/O;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    const-string v2, "getDefaultType(...)"

    .line 84
    .line 85
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-static {v1}, LF8/a;->y(LA8/G;)LA8/G;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    const/4 v2, 0x0

    .line 93
    :goto_0
    if-ge v2, v0, :cond_2

    .line 94
    .line 95
    invoke-interface {p1}, LJ7/H;->o()LG7/h;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    sget-object v4, LA8/x0;->INVARIANT:LA8/x0;

    .line 100
    .line 101
    invoke-virtual {v3, v4, v1}, LG7/h;->l(LA8/x0;LA8/G;)LA8/O;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    const-string v3, "getArrayType(...)"

    .line 106
    .line 107
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    add-int/lit8 v2, v2, 0x1

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_2
    return-object v1

    .line 114
    :cond_3
    new-instance p1, Le7/l;

    .line 115
    .line 116
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 117
    .line 118
    .line 119
    throw p1
.end method
