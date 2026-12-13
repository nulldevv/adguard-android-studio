.class public final Le7/h;
.super LU6/z;
.source "LazyJavaPackageFragment.kt"


# static fields
.field public static final synthetic v:[LI6/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "LI6/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final n:Lh7/u;

.field public final o:Ld7/g;

.field public final p:Lp7/e;

.field public final q:LH7/i;

.field public final r:Le7/d;

.field public final s:LH7/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH7/i<",
            "Ljava/util/List<",
            "Lq7/c;",
            ">;>;"
        }
    .end annotation
.end field

.field public final t:LS6/g;

.field public final u:LH7/i;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lkotlin/jvm/internal/B;

    .line 2
    .line 3
    const-class v1, Le7/h;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "binaryClasses"

    .line 10
    .line 11
    const-string v4, "getBinaryClasses$descriptors_jvm()Ljava/util/Map;"

    .line 12
    .line 13
    invoke-direct {v0, v2, v3, v4}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v2, Lkotlin/jvm/internal/B;

    .line 21
    .line 22
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v3, "partToFacade"

    .line 27
    .line 28
    const-string v4, "getPartToFacade()Ljava/util/HashMap;"

    .line 29
    .line 30
    invoke-direct {v2, v1, v3, v4}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v2}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const/4 v2, 0x2

    .line 38
    new-array v2, v2, [LI6/k;

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    aput-object v0, v2, v3

    .line 42
    .line 43
    const/4 v0, 0x1

    .line 44
    aput-object v1, v2, v0

    .line 45
    .line 46
    sput-object v2, Le7/h;->v:[LI6/k;

    .line 47
    .line 48
    return-void
.end method

.method public constructor <init>(Ld7/g;Lh7/u;)V
    .locals 8

    .line 1
    const-string v0, "outerContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "jPackage"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ld7/g;->d()LR6/H;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {p2}, Lh7/u;->d()Lq7/c;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {p0, v0, v1}, LU6/z;-><init>(LR6/H;Lq7/c;)V

    .line 20
    .line 21
    .line 22
    iput-object p2, p0, Le7/h;->n:Lh7/u;

    .line 23
    .line 24
    const/4 v6, 0x6

    .line 25
    const/4 v7, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    const/4 v5, 0x0

    .line 28
    move-object v2, p1

    .line 29
    move-object v3, p0

    .line 30
    invoke-static/range {v2 .. v7}, Ld7/a;->d(Ld7/g;LR6/g;Lh7/z;IILjava/lang/Object;)Ld7/g;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p0, Le7/h;->o:Ld7/g;

    .line 35
    .line 36
    invoke-virtual {p1}, Ld7/g;->a()Ld7/b;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Ld7/b;->b()Lj7/j;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1}, Lj7/j;->d()LE7/k;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, LE7/k;->g()LE7/l;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-static {p1}, LS7/c;->a(LE7/l;)Lp7/e;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iput-object p1, p0, Le7/h;->p:Lp7/e;

    .line 57
    .line 58
    invoke-virtual {v0}, Ld7/g;->e()LH7/n;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    new-instance v1, Le7/h$a;

    .line 63
    .line 64
    invoke-direct {v1, p0}, Le7/h$a;-><init>(Le7/h;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p1, v1}, LH7/n;->a(LB6/a;)LH7/i;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iput-object p1, p0, Le7/h;->q:LH7/i;

    .line 72
    .line 73
    new-instance p1, Le7/d;

    .line 74
    .line 75
    invoke-direct {p1, v0, p2, p0}, Le7/d;-><init>(Ld7/g;Lh7/u;Le7/h;)V

    .line 76
    .line 77
    .line 78
    iput-object p1, p0, Le7/h;->r:Le7/d;

    .line 79
    .line 80
    invoke-virtual {v0}, Ld7/g;->e()LH7/n;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    new-instance v1, Le7/h$c;

    .line 85
    .line 86
    invoke-direct {v1, p0}, Le7/h$c;-><init>(Le7/h;)V

    .line 87
    .line 88
    .line 89
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-interface {p1, v1, v2}, LH7/n;->f(LB6/a;Ljava/lang/Object;)LH7/i;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    iput-object p1, p0, Le7/h;->s:LH7/i;

    .line 98
    .line 99
    invoke-virtual {v0}, Ld7/g;->a()Ld7/b;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p1}, Ld7/b;->i()La7/x;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p1}, La7/x;->b()Z

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    if-eqz p1, :cond_0

    .line 112
    .line 113
    sget-object p1, LS6/g;->b:LS6/g$a;

    .line 114
    .line 115
    invoke-virtual {p1}, LS6/g$a;->b()LS6/g;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    goto :goto_0

    .line 120
    :cond_0
    invoke-static {v0, p2}, Ld7/e;->a(Ld7/g;Lh7/d;)LS6/g;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    :goto_0
    iput-object p1, p0, Le7/h;->t:LS6/g;

    .line 125
    .line 126
    invoke-virtual {v0}, Ld7/g;->e()LH7/n;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    new-instance p2, Le7/h$b;

    .line 131
    .line 132
    invoke-direct {p2, p0}, Le7/h$b;-><init>(Le7/h;)V

    .line 133
    .line 134
    .line 135
    invoke-interface {p1, p2}, LH7/n;->a(LB6/a;)LH7/i;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    iput-object p1, p0, Le7/h;->u:LH7/i;

    .line 140
    .line 141
    return-void
.end method

.method public static final synthetic G0(Le7/h;)Ld7/g;
    .locals 0

    .line 1
    iget-object p0, p0, Le7/h;->o:Ld7/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic H0(Le7/h;)Lh7/u;
    .locals 0

    .line 1
    iget-object p0, p0, Le7/h;->n:Lh7/u;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic I0(Le7/h;)Lp7/e;
    .locals 0

    .line 1
    iget-object p0, p0, Le7/h;->p:Lp7/e;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final J0(Lh7/g;)LR6/e;
    .locals 1

    .line 1
    const-string v0, "jClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Le7/h;->r:Le7/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Le7/d;->j()Le7/i;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p1}, Le7/i;->P(Lh7/g;)LR6/e;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final K0()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lj7/t;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le7/h;->q:LH7/i;

    .line 2
    .line 3
    sget-object v1, Le7/h;->v:[LI6/k;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, LH7/m;->a(LH7/i;Ljava/lang/Object;LI6/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/util/Map;

    .line 13
    .line 14
    return-object v0
.end method

.method public L0()Le7/d;
    .locals 1

    .line 1
    iget-object v0, p0, Le7/h;->r:Le7/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final M0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lq7/c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le7/h;->s:LH7/i;

    .line 2
    .line 3
    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/List;

    .line 8
    .line 9
    return-object v0
.end method

.method public getAnnotations()LS6/g;
    .locals 1

    .line 1
    iget-object v0, p0, Le7/h;->t:LS6/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSource()LR6/b0;
    .locals 1

    .line 1
    new-instance v0, Lj7/u;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lj7/u;-><init>(Le7/h;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic o()LB7/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, Le7/h;->L0()Le7/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Lazy Java package fragment: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LU6/z;->d()Lq7/c;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, " of module "

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Le7/h;->o:Ld7/g;

    .line 24
    .line 25
    invoke-virtual {v1}, Ld7/g;->a()Ld7/b;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Ld7/b;->m()LR6/H;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method
