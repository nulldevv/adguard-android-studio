.class public final LI7/a;
.super Lt8/e;
.source "CloneableClassScope.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI7/a$a;
    }
.end annotation


# static fields
.field public static final e:LI7/a$a;

.field public static final f:Li8/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LI7/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LI7/a$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LI7/a;->e:LI7/a$a;

    .line 8
    .line 9
    const-string v0, "clone"

    .line 10
    .line 11
    invoke-static {v0}, Li8/f;->j(Ljava/lang/String;)Li8/f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "identifier(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sput-object v0, LI7/a;->f:Li8/f;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>(Lz8/n;LJ7/e;)V
    .locals 1

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "containingClass"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Lt8/e;-><init>(Lz8/n;LJ7/e;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static final synthetic m()Li8/f;
    .locals 1

    .line 1
    sget-object v0, LI7/a;->f:Li8/f;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public i()Ljava/util/List;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LJ7/y;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lt8/e;->l()LJ7/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LK7/g;->a:LK7/g$a;

    .line 6
    .line 7
    invoke-virtual {v1}, LK7/g$a;->b()LK7/g;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, LI7/a;->f:Li8/f;

    .line 12
    .line 13
    sget-object v3, LJ7/b$a;->DECLARATION:LJ7/b$a;

    .line 14
    .line 15
    sget-object v4, LJ7/b0;->a:LJ7/b0;

    .line 16
    .line 17
    invoke-static {v0, v1, v2, v3, v4}, LM7/G;->i1(LJ7/m;LK7/g;Li8/f;LJ7/b$a;LJ7/b0;)LM7/G;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0}, Lt8/e;->l()LJ7/e;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v1}, LJ7/e;->F0()LJ7/Y;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v8

    .line 33
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v9

    .line 37
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v10

    .line 41
    invoke-virtual {p0}, Lt8/e;->l()LJ7/e;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-static {v1}, Lq8/c;->j(LJ7/m;)LG7/h;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1}, LG7/h;->i()LA8/O;

    .line 50
    .line 51
    .line 52
    move-result-object v11

    .line 53
    sget-object v12, LJ7/E;->OPEN:LJ7/E;

    .line 54
    .line 55
    sget-object v13, LJ7/t;->c:LJ7/u;

    .line 56
    .line 57
    const/4 v6, 0x0

    .line 58
    move-object v5, v0

    .line 59
    invoke-virtual/range {v5 .. v13}, LM7/G;->k1(LJ7/Y;LJ7/Y;Ljava/util/List;Ljava/util/List;Ljava/util/List;LA8/G;LJ7/E;LJ7/u;)LM7/G;

    .line 60
    .line 61
    .line 62
    invoke-static {v0}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    return-object v0
.end method
