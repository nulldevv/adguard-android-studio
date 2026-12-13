.class public final LH7/b;
.super LM7/a;
.source "FunctionClassDescriptor.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH7/b$a;,
        LH7/b$b;
    }
.end annotation


# static fields
.field public static final u:LH7/b$a;

.field public static final v:Li8/b;

.field public static final w:Li8/b;


# instance fields
.field public final m:Lz8/n;

.field public final n:LJ7/L;

.field public final o:LH7/f;

.field public final p:I

.field public final q:LH7/b$b;

.field public final r:LH7/d;

.field public final s:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LJ7/g0;",
            ">;"
        }
    .end annotation
.end field

.field public final t:LH7/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LH7/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LH7/b$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LH7/b;->u:LH7/b$a;

    .line 8
    .line 9
    new-instance v0, Li8/b;

    .line 10
    .line 11
    sget-object v1, LG7/k;->y:Li8/c;

    .line 12
    .line 13
    const-string v2, "Function"

    .line 14
    .line 15
    invoke-static {v2}, Li8/f;->j(Ljava/lang/String;)Li8/f;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-direct {v0, v1, v2}, Li8/b;-><init>(Li8/c;Li8/f;)V

    .line 20
    .line 21
    .line 22
    sput-object v0, LH7/b;->v:Li8/b;

    .line 23
    .line 24
    new-instance v0, Li8/b;

    .line 25
    .line 26
    sget-object v1, LG7/k;->v:Li8/c;

    .line 27
    .line 28
    const-string v2, "KFunction"

    .line 29
    .line 30
    invoke-static {v2}, Li8/f;->j(Ljava/lang/String;)Li8/f;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-direct {v0, v1, v2}, Li8/b;-><init>(Li8/c;Li8/f;)V

    .line 35
    .line 36
    .line 37
    sput-object v0, LH7/b;->w:Li8/b;

    .line 38
    .line 39
    return-void
.end method

.method public constructor <init>(Lz8/n;LJ7/L;LH7/f;I)V
    .locals 3

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "containingDeclaration"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "functionTypeKind"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p3, p4}, LH7/f;->c(I)Li8/f;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-direct {p0, p1, v0}, LM7/a;-><init>(Lz8/n;Li8/f;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LH7/b;->m:Lz8/n;

    .line 24
    .line 25
    iput-object p2, p0, LH7/b;->n:LJ7/L;

    .line 26
    .line 27
    iput-object p3, p0, LH7/b;->o:LH7/f;

    .line 28
    .line 29
    iput p4, p0, LH7/b;->p:I

    .line 30
    .line 31
    new-instance p2, LH7/b$b;

    .line 32
    .line 33
    invoke-direct {p2, p0}, LH7/b$b;-><init>(LH7/b;)V

    .line 34
    .line 35
    .line 36
    iput-object p2, p0, LH7/b;->q:LH7/b$b;

    .line 37
    .line 38
    new-instance p2, LH7/d;

    .line 39
    .line 40
    invoke-direct {p2, p1, p0}, LH7/d;-><init>(Lz8/n;LH7/b;)V

    .line 41
    .line 42
    .line 43
    iput-object p2, p0, LH7/b;->r:LH7/d;

    .line 44
    .line 45
    new-instance p1, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance p2, Lz7/h;

    .line 51
    .line 52
    const/4 p3, 0x1

    .line 53
    invoke-direct {p2, p3, p4}, Lz7/h;-><init>(II)V

    .line 54
    .line 55
    .line 56
    new-instance p3, Ljava/util/ArrayList;

    .line 57
    .line 58
    const/16 p4, 0xa

    .line 59
    .line 60
    invoke-static {p2, p4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 61
    .line 62
    .line 63
    move-result p4

    .line 64
    invoke-direct {p3, p4}, Ljava/util/ArrayList;-><init>(I)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result p4

    .line 75
    if-eqz p4, :cond_0

    .line 76
    .line 77
    move-object p4, p2

    .line 78
    check-cast p4, Lf7/I;

    .line 79
    .line 80
    invoke-virtual {p4}, Lf7/I;->nextInt()I

    .line 81
    .line 82
    .line 83
    move-result p4

    .line 84
    sget-object v0, LA8/x0;->IN_VARIANCE:LA8/x0;

    .line 85
    .line 86
    new-instance v1, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    const/16 v2, 0x50

    .line 92
    .line 93
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p4

    .line 103
    invoke-static {p1, p0, v0, p4}, LH7/b;->H0(Ljava/util/ArrayList;LH7/b;LA8/x0;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    sget-object p4, Le7/E;->a:Le7/E;

    .line 107
    .line 108
    invoke-interface {p3, p4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_0
    sget-object p2, LA8/x0;->OUT_VARIANCE:LA8/x0;

    .line 113
    .line 114
    const-string p3, "R"

    .line 115
    .line 116
    invoke-static {p1, p0, p2, p3}, LH7/b;->H0(Ljava/util/ArrayList;LH7/b;LA8/x0;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-static {p1}, Lf7/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    iput-object p1, p0, LH7/b;->s:Ljava/util/List;

    .line 124
    .line 125
    sget-object p1, LH7/c;->Companion:LH7/c$a;

    .line 126
    .line 127
    iget-object p2, p0, LH7/b;->o:LH7/f;

    .line 128
    .line 129
    invoke-virtual {p1, p2}, LH7/c$a;->a(LH7/f;)LH7/c;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    iput-object p1, p0, LH7/b;->t:LH7/c;

    .line 134
    .line 135
    return-void
.end method

.method public static final H0(Ljava/util/ArrayList;LH7/b;LA8/x0;Ljava/lang/String;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "LJ7/g0;",
            ">;",
            "LH7/b;",
            "LA8/x0;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object v0, LK7/g;->a:LK7/g$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LK7/g$a;->b()LK7/g;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    invoke-static {p3}, Li8/f;->j(Ljava/lang/String;)Li8/f;

    .line 8
    .line 9
    .line 10
    move-result-object v5

    .line 11
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v6

    .line 15
    iget-object v7, p1, LH7/b;->m:Lz8/n;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    move-object v1, p1

    .line 19
    move-object v4, p2

    .line 20
    invoke-static/range {v1 .. v7}, LM7/K;->O0(LJ7/m;LK7/g;ZLA8/x0;Li8/f;ILz8/n;)LJ7/g0;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public static final synthetic I0(LH7/b;)LJ7/L;
    .locals 0

    .line 1
    iget-object p0, p0, LH7/b;->n:LJ7/L;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic J0()Li8/b;
    .locals 1

    .line 1
    sget-object v0, LH7/b;->v:Li8/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic K0()Li8/b;
    .locals 1

    .line 1
    sget-object v0, LH7/b;->w:Li8/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic L0(LH7/b;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LH7/b;->s:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic M0(LH7/b;)Lz8/n;
    .locals 0

    .line 1
    iget-object p0, p0, LH7/b;->m:Lz8/n;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public B()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public E0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public I()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public J()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public K()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public bridge synthetic N()LJ7/d;
    .locals 1

    .line 1
    invoke-virtual {p0}, LH7/b;->V0()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LJ7/d;

    .line 6
    .line 7
    return-object v0
.end method

.method public final N0()I
    .locals 1

    .line 1
    iget v0, p0, LH7/b;->p:I

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic O()Lt8/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LH7/b;->T0()Lt8/h$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public O0()Ljava/lang/Void;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public P0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LJ7/d;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic Q()LJ7/e;
    .locals 1

    .line 1
    invoke-virtual {p0}, LH7/b;->O0()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LJ7/e;

    .line 6
    .line 7
    return-object v0
.end method

.method public Q0()LJ7/L;
    .locals 1

    .line 1
    iget-object v0, p0, LH7/b;->n:LJ7/L;

    .line 2
    .line 3
    return-object v0
.end method

.method public final R0()LH7/f;
    .locals 1

    .line 1
    iget-object v0, p0, LH7/b;->o:LH7/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public S0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LJ7/e;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public T0()Lt8/h$b;
    .locals 1

    .line 1
    sget-object v0, Lt8/h$b;->b:Lt8/h$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public U0(LB8/g;)LH7/d;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LH7/b;->r:LH7/d;

    .line 7
    .line 8
    return-object p1
.end method

.method public V0()Ljava/lang/Void;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public bridge synthetic b()LJ7/m;
    .locals 1

    .line 1
    invoke-virtual {p0}, LH7/b;->Q0()LJ7/L;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic g()Ljava/util/Collection;
    .locals 1

    .line 1
    invoke-virtual {p0}, LH7/b;->P0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getAnnotations()LK7/g;
    .locals 1

    .line 1
    sget-object v0, LK7/g;->a:LK7/g$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LK7/g$a;->b()LK7/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSource()LJ7/b0;
    .locals 2

    .line 1
    sget-object v0, LJ7/b0;->a:LJ7/b0;

    .line 2
    .line 3
    const-string v1, "NO_SOURCE"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public getVisibility()LJ7/u;
    .locals 2

    .line 1
    sget-object v0, LJ7/t;->e:LJ7/u;

    .line 2
    .line 3
    const-string v1, "PUBLIC"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public h()LA8/h0;
    .locals 1

    .line 1
    iget-object v0, p0, LH7/b;->q:LH7/b$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public isExternal()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public isInline()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public j()LJ7/f;
    .locals 1

    .line 1
    sget-object v0, LJ7/f;->INTERFACE:LJ7/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()LJ7/E;
    .locals 1

    .line 1
    sget-object v0, LJ7/E;->ABSTRACT:LJ7/E;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic m()Ljava/util/Collection;
    .locals 1

    .line 1
    invoke-virtual {p0}, LH7/b;->S0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public t()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LJ7/g0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LH7/b;->s:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public t0()LJ7/i0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LJ7/i0<",
            "LA8/O;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, LM7/a;->getName()Li8/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Li8/f;->d()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "asString(...)"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public bridge synthetic u0(LB8/g;)Lt8/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LH7/b;->U0(LB8/g;)LH7/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public w()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public y0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
