.class public final LP6/b;
.super LU6/a;
.source "FunctionClassDescriptor.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/b$a;,
        LP6/b$b;
    }
.end annotation


# static fields
.field public static final u:LP6/b$a;

.field public static final v:Lq7/b;

.field public static final w:Lq7/b;


# instance fields
.field public final m:LH7/n;

.field public final n:LR6/L;

.field public final o:LP6/f;

.field public final p:I

.field public final q:LP6/b$b;

.field public final r:LP6/d;

.field public final s:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LR6/g0;",
            ">;"
        }
    .end annotation
.end field

.field public final t:LP6/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LP6/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LP6/b$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LP6/b;->u:LP6/b$a;

    .line 8
    .line 9
    new-instance v0, Lq7/b;

    .line 10
    .line 11
    sget-object v1, LO6/k;->y:Lq7/c;

    .line 12
    .line 13
    const-string v2, "Function"

    .line 14
    .line 15
    invoke-static {v2}, Lq7/f;->j(Ljava/lang/String;)Lq7/f;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-direct {v0, v1, v2}, Lq7/b;-><init>(Lq7/c;Lq7/f;)V

    .line 20
    .line 21
    .line 22
    sput-object v0, LP6/b;->v:Lq7/b;

    .line 23
    .line 24
    new-instance v0, Lq7/b;

    .line 25
    .line 26
    sget-object v1, LO6/k;->v:Lq7/c;

    .line 27
    .line 28
    const-string v2, "KFunction"

    .line 29
    .line 30
    invoke-static {v2}, Lq7/f;->j(Ljava/lang/String;)Lq7/f;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-direct {v0, v1, v2}, Lq7/b;-><init>(Lq7/c;Lq7/f;)V

    .line 35
    .line 36
    .line 37
    sput-object v0, LP6/b;->w:Lq7/b;

    .line 38
    .line 39
    return-void
.end method

.method public constructor <init>(LH7/n;LR6/L;LP6/f;I)V
    .locals 3

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "containingDeclaration"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "functionTypeKind"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p3, p4}, LP6/f;->c(I)Lq7/f;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-direct {p0, p1, v0}, LU6/a;-><init>(LH7/n;Lq7/f;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LP6/b;->m:LH7/n;

    .line 24
    .line 25
    iput-object p2, p0, LP6/b;->n:LR6/L;

    .line 26
    .line 27
    iput-object p3, p0, LP6/b;->o:LP6/f;

    .line 28
    .line 29
    iput p4, p0, LP6/b;->p:I

    .line 30
    .line 31
    new-instance p2, LP6/b$b;

    .line 32
    .line 33
    invoke-direct {p2, p0}, LP6/b$b;-><init>(LP6/b;)V

    .line 34
    .line 35
    .line 36
    iput-object p2, p0, LP6/b;->q:LP6/b$b;

    .line 37
    .line 38
    new-instance p2, LP6/d;

    .line 39
    .line 40
    invoke-direct {p2, p1, p0}, LP6/d;-><init>(LH7/n;LP6/b;)V

    .line 41
    .line 42
    .line 43
    iput-object p2, p0, LP6/b;->r:LP6/d;

    .line 44
    .line 45
    new-instance p1, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance p2, LH6/h;

    .line 51
    .line 52
    const/4 p3, 0x1

    .line 53
    invoke-direct {p2, p3, p4}, LH6/h;-><init>(II)V

    .line 54
    .line 55
    .line 56
    new-instance p3, Ljava/util/ArrayList;

    .line 57
    .line 58
    const/16 p4, 0xa

    .line 59
    .line 60
    invoke-static {p2, p4}, Ln6/q;->x(Ljava/lang/Iterable;I)I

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
    check-cast p4, Ln6/I;

    .line 79
    .line 80
    invoke-virtual {p4}, Ln6/I;->nextInt()I

    .line 81
    .line 82
    .line 83
    move-result p4

    .line 84
    sget-object v0, LI7/x0;->IN_VARIANCE:LI7/x0;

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
    invoke-static {p1, p0, v0, p4}, LP6/b;->H0(Ljava/util/ArrayList;LP6/b;LI7/x0;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    sget-object p4, Lm6/E;->a:Lm6/E;

    .line 107
    .line 108
    invoke-interface {p3, p4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_0
    sget-object p2, LI7/x0;->OUT_VARIANCE:LI7/x0;

    .line 113
    .line 114
    const-string p3, "R"

    .line 115
    .line 116
    invoke-static {p1, p0, p2, p3}, LP6/b;->H0(Ljava/util/ArrayList;LP6/b;LI7/x0;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-static {p1}, Ln6/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    iput-object p1, p0, LP6/b;->s:Ljava/util/List;

    .line 124
    .line 125
    sget-object p1, LP6/c;->Companion:LP6/c$a;

    .line 126
    .line 127
    iget-object p2, p0, LP6/b;->o:LP6/f;

    .line 128
    .line 129
    invoke-virtual {p1, p2}, LP6/c$a;->a(LP6/f;)LP6/c;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    iput-object p1, p0, LP6/b;->t:LP6/c;

    .line 134
    .line 135
    return-void
.end method

.method public static final H0(Ljava/util/ArrayList;LP6/b;LI7/x0;Ljava/lang/String;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "LR6/g0;",
            ">;",
            "LP6/b;",
            "LI7/x0;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object v0, LS6/g;->b:LS6/g$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LS6/g$a;->b()LS6/g;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    invoke-static {p3}, Lq7/f;->j(Ljava/lang/String;)Lq7/f;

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
    iget-object v7, p1, LP6/b;->m:LH7/n;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    move-object v1, p1

    .line 19
    move-object v4, p2

    .line 20
    invoke-static/range {v1 .. v7}, LU6/K;->O0(LR6/m;LS6/g;ZLI7/x0;Lq7/f;ILH7/n;)LR6/g0;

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

.method public static final synthetic I0(LP6/b;)LR6/L;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/b;->n:LR6/L;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic J0()Lq7/b;
    .locals 1

    .line 1
    sget-object v0, LP6/b;->v:Lq7/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic K0()Lq7/b;
    .locals 1

    .line 1
    sget-object v0, LP6/b;->w:Lq7/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic L0(LP6/b;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/b;->s:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic M0(LP6/b;)LH7/n;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/b;->m:LH7/n;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public C0()Z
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

.method public G()Z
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

.method public final N0()I
    .locals 1

    .line 1
    iget v0, p0, LP6/b;->p:I

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic O()LR6/d;
    .locals 1

    .line 1
    invoke-virtual {p0}, LP6/b;->V0()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LR6/d;

    .line 6
    .line 7
    return-object v0
.end method

.method public O0()Ljava/lang/Void;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public bridge synthetic P()LB7/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LP6/b;->T0()LB7/h$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public P0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/d;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public Q0()LR6/L;
    .locals 1

    .line 1
    iget-object v0, p0, LP6/b;->n:LR6/L;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic R()LR6/e;
    .locals 1

    .line 1
    invoke-virtual {p0}, LP6/b;->O0()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LR6/e;

    .line 6
    .line 7
    return-object v0
.end method

.method public final R0()LP6/f;
    .locals 1

    .line 1
    iget-object v0, p0, LP6/b;->o:LP6/f;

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
            "LR6/e;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public T0()LB7/h$b;
    .locals 1

    .line 1
    sget-object v0, LB7/h$b;->b:LB7/h$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public U0(LJ7/g;)LP6/d;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LP6/b;->r:LP6/d;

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

.method public bridge synthetic b()LR6/m;
    .locals 1

    .line 1
    invoke-virtual {p0}, LP6/b;->Q0()LR6/L;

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
    invoke-virtual {p0}, LP6/b;->P0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getAnnotations()LS6/g;
    .locals 1

    .line 1
    sget-object v0, LS6/g;->b:LS6/g$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LS6/g$a;->b()LS6/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSource()LR6/b0;
    .locals 2

    .line 1
    sget-object v0, LR6/b0;->a:LR6/b0;

    .line 2
    .line 3
    const-string v1, "NO_SOURCE"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public getVisibility()LR6/u;
    .locals 2

    .line 1
    sget-object v0, LR6/t;->e:LR6/u;

    .line 2
    .line 3
    const-string v1, "PUBLIC"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public h()LI7/h0;
    .locals 1

    .line 1
    iget-object v0, p0, LP6/b;->q:LP6/b$b;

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

.method public j()LR6/f;
    .locals 1

    .line 1
    sget-object v0, LR6/f;->INTERFACE:LR6/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()LR6/E;
    .locals 1

    .line 1
    sget-object v0, LR6/E;->ABSTRACT:LR6/E;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic l()Ljava/util/Collection;
    .locals 1

    .line 1
    invoke-virtual {p0}, LP6/b;->S0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic n0(LJ7/g;)LB7/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/b;->U0(LJ7/g;)LP6/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public t()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/g0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LP6/b;->s:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, LU6/a;->getName()Lq7/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lq7/f;->e()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "asString(...)"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public v()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public x0()LR6/i0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LR6/i0<",
            "LI7/O;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public z()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
