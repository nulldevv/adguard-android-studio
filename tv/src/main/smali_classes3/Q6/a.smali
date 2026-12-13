.class public final LQ6/a;
.super LB7/e;
.source "CloneableClassScope.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LQ6/a$a;
    }
.end annotation


# static fields
.field public static final e:LQ6/a$a;

.field public static final f:Lq7/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LQ6/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LQ6/a$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LQ6/a;->e:LQ6/a$a;

    .line 8
    .line 9
    const-string v0, "clone"

    .line 10
    .line 11
    invoke-static {v0}, Lq7/f;->j(Ljava/lang/String;)Lq7/f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "identifier(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sput-object v0, LQ6/a;->f:Lq7/f;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>(LH7/n;LR6/e;)V
    .locals 1

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "containingClass"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, LB7/e;-><init>(LH7/n;LR6/e;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static final synthetic m()Lq7/f;
    .locals 1

    .line 1
    sget-object v0, LQ6/a;->f:Lq7/f;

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
            "LR6/y;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LB7/e;->l()LR6/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LS6/g;->b:LS6/g$a;

    .line 6
    .line 7
    invoke-virtual {v1}, LS6/g$a;->b()LS6/g;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, LQ6/a;->f:Lq7/f;

    .line 12
    .line 13
    sget-object v3, LR6/b$a;->DECLARATION:LR6/b$a;

    .line 14
    .line 15
    sget-object v4, LR6/b0;->a:LR6/b0;

    .line 16
    .line 17
    invoke-static {v0, v1, v2, v3, v4}, LU6/G;->i1(LR6/m;LS6/g;Lq7/f;LR6/b$a;LR6/b0;)LU6/G;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0}, LB7/e;->l()LR6/e;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v1}, LR6/e;->F0()LR6/Y;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v8

    .line 33
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v9

    .line 37
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v10

    .line 41
    invoke-virtual {p0}, LB7/e;->l()LR6/e;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-static {v1}, Ly7/c;->j(LR6/m;)LO6/h;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1}, LO6/h;->i()LI7/O;

    .line 50
    .line 51
    .line 52
    move-result-object v11

    .line 53
    sget-object v12, LR6/E;->OPEN:LR6/E;

    .line 54
    .line 55
    sget-object v13, LR6/t;->c:LR6/u;

    .line 56
    .line 57
    const/4 v6, 0x0

    .line 58
    move-object v5, v0

    .line 59
    invoke-virtual/range {v5 .. v13}, LU6/G;->k1(LR6/Y;LR6/Y;Ljava/util/List;Ljava/util/List;Ljava/util/List;LI7/G;LR6/E;LR6/u;)LU6/G;

    .line 60
    .line 61
    .line 62
    invoke-static {v0}, Ln6/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    return-object v0
.end method
