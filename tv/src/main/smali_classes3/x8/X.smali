.class public Lx8/X;
.super Ljava/lang/Object;
.source "Message.java"

# interfaces
.implements Ljava/lang/Cloneable;


# static fields
.field public static n:[Lx8/v0;

.field public static o:[Lx8/s0;


# instance fields
.field public e:Lx8/E;

.field public i:[Ljava/util/List;

.field public j:I

.field public k:I

.field public l:I

.field public m:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Lx8/v0;

    .line 3
    .line 4
    sput-object v1, Lx8/X;->n:[Lx8/v0;

    .line 5
    .line 6
    new-array v0, v0, [Lx8/s0;

    .line 7
    .line 8
    sput-object v0, Lx8/X;->o:[Lx8/s0;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 5
    new-instance v0, Lx8/E;

    invoke-direct {v0}, Lx8/E;-><init>()V

    invoke-direct {p0, v0}, Lx8/X;-><init>(Lx8/E;)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 4
    new-instance v0, Lx8/E;

    invoke-direct {v0, p1}, Lx8/E;-><init>(I)V

    invoke-direct {p0, v0}, Lx8/X;-><init>(Lx8/E;)V

    return-void
.end method

.method public constructor <init>(Lx8/E;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x4

    .line 2
    new-array v0, v0, [Ljava/util/List;

    iput-object v0, p0, Lx8/X;->i:[Ljava/util/List;

    .line 3
    iput-object p1, p0, Lx8/X;->e:Lx8/E;

    return-void
.end method

.method public constructor <init>(Lx8/s;)V
    .locals 10

    .line 6
    new-instance v0, Lx8/E;

    invoke-direct {v0, p1}, Lx8/E;-><init>(Lx8/s;)V

    invoke-direct {p0, v0}, Lx8/X;-><init>(Lx8/E;)V

    .line 7
    iget-object v0, p0, Lx8/X;->e:Lx8/E;

    invoke-virtual {v0}, Lx8/E;->f()I

    move-result v0

    const/4 v1, 0x5

    const/4 v2, 0x0

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    move v0, v2

    .line 8
    :goto_0
    iget-object v1, p0, Lx8/X;->e:Lx8/E;

    const/4 v3, 0x6

    invoke-virtual {v1, v3}, Lx8/E;->c(I)Z

    move-result v1

    move v3, v2

    :goto_1
    const/4 v4, 0x4

    if-ge v3, v4, :cond_6

    .line 9
    :try_start_0
    iget-object v4, p0, Lx8/X;->e:Lx8/E;

    invoke-virtual {v4, v3}, Lx8/E;->b(I)I

    move-result v4

    if-lez v4, :cond_1

    .line 10
    iget-object v5, p0, Lx8/X;->i:[Ljava/util/List;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6, v4}, Ljava/util/ArrayList;-><init>(I)V

    aput-object v6, v5, v3

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_4

    :cond_1
    :goto_2
    move v5, v2

    :goto_3
    if-ge v5, v4, :cond_4

    .line 11
    invoke-virtual {p1}, Lx8/s;->b()I

    move-result v6

    .line 12
    invoke-static {p1, v3, v0}, Lx8/v0;->j(Lx8/s;IZ)Lx8/v0;

    move-result-object v7

    .line 13
    iget-object v8, p0, Lx8/X;->i:[Ljava/util/List;

    aget-object v8, v8, v3

    invoke-interface {v8, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const/4 v8, 0x3

    if-ne v3, v8, :cond_3

    .line 14
    invoke-virtual {v7}, Lx8/v0;->s()I

    move-result v8

    const/16 v9, 0xfa

    if-ne v8, v9, :cond_2

    .line 15
    iput v6, p0, Lx8/X;->k:I

    .line 16
    :cond_2
    invoke-virtual {v7}, Lx8/v0;->s()I

    move-result v8

    const/16 v9, 0x18

    if-ne v8, v9, :cond_3

    .line 17
    check-cast v7, Lx8/D0;

    .line 18
    invoke-virtual {v7}, Lx8/C0;->I()I

    move-result v7

    if-nez v7, :cond_3

    .line 19
    iput v6, p0, Lx8/X;->m:I
    :try_end_0
    .catch Lx8/f1; {:try_start_0 .. :try_end_0} :catch_0

    :cond_3
    add-int/lit8 v5, v5, 0x1

    goto :goto_3

    :cond_4
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :goto_4
    if-eqz v1, :cond_5

    goto :goto_5

    .line 20
    :cond_5
    throw v0

    .line 21
    :cond_6
    :goto_5
    invoke-virtual {p1}, Lx8/s;->b()I

    move-result p1

    iput p1, p0, Lx8/X;->j:I

    return-void
.end method

.method public constructor <init>([B)V
    .locals 1

    .line 22
    new-instance v0, Lx8/s;

    invoke-direct {v0, p1}, Lx8/s;-><init>([B)V

    invoke-direct {p0, v0}, Lx8/X;-><init>(Lx8/s;)V

    return-void
.end method

.method public static k(Lx8/v0;)Lx8/X;
    .locals 4

    .line 1
    new-instance v0, Lx8/X;

    .line 2
    .line 3
    invoke-direct {v0}, Lx8/X;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, v0, Lx8/X;->e:Lx8/E;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-virtual {v1, v2}, Lx8/E;->n(I)V

    .line 10
    .line 11
    .line 12
    iget-object v1, v0, Lx8/X;->e:Lx8/E;

    .line 13
    .line 14
    const/4 v3, 0x7

    .line 15
    invoke-virtual {v1, v3}, Lx8/E;->l(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p0, v2}, Lx8/X;->a(Lx8/v0;I)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public static m(Lx8/v0;Lx8/v0;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lx8/v0;->q()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Lx8/v0;->q()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lx8/v0;->l()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p1}, Lx8/v0;->l()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lx8/v0;->o()Lx8/j0;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p1}, Lx8/v0;->o()Lx8/j0;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0, p1}, Lx8/j0;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_0

    .line 34
    .line 35
    const/4 p0, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 p0, 0x0

    .line 38
    :goto_0
    return p0
.end method


# virtual methods
.method public a(Lx8/v0;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lx8/X;->i:[Ljava/util/List;

    .line 2
    .line 3
    aget-object v1, v0, p2

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    new-instance v1, Ljava/util/LinkedList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    .line 10
    .line 11
    .line 12
    aput-object v1, v0, p2

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lx8/X;->e:Lx8/E;

    .line 15
    .line 16
    invoke-virtual {v0, p2}, Lx8/E;->h(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lx8/X;->i:[Ljava/util/List;

    .line 20
    .line 21
    aget-object p2, v0, p2

    .line 22
    .line 23
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public b()Lx8/E;
    .locals 1

    .line 1
    iget-object v0, p0, Lx8/X;->e:Lx8/E;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Lx8/l0;
    .locals 4

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p0, v0}, Lx8/X;->f(I)[Lx8/v0;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    array-length v2, v0

    .line 8
    if-ge v1, v2, :cond_1

    .line 9
    .line 10
    aget-object v2, v0, v1

    .line 11
    .line 12
    instance-of v3, v2, Lx8/l0;

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    check-cast v2, Lx8/l0;

    .line 17
    .line 18
    return-object v2

    .line 19
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    return-object v0
.end method

.method public clone()Ljava/lang/Object;
    .locals 5

    .line 1
    new-instance v0, Lx8/X;

    .line 2
    .line 3
    invoke-direct {v0}, Lx8/X;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    iget-object v2, p0, Lx8/X;->i:[Ljava/util/List;

    .line 8
    .line 9
    array-length v3, v2

    .line 10
    if-ge v1, v3, :cond_1

    .line 11
    .line 12
    aget-object v2, v2, v1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    iget-object v2, v0, Lx8/X;->i:[Ljava/util/List;

    .line 17
    .line 18
    new-instance v3, Ljava/util/LinkedList;

    .line 19
    .line 20
    iget-object v4, p0, Lx8/X;->i:[Ljava/util/List;

    .line 21
    .line 22
    aget-object v4, v4, v1

    .line 23
    .line 24
    invoke-direct {v3, v4}, Ljava/util/LinkedList;-><init>(Ljava/util/Collection;)V

    .line 25
    .line 26
    .line 27
    aput-object v3, v2, v1

    .line 28
    .line 29
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-object v1, p0, Lx8/X;->e:Lx8/E;

    .line 33
    .line 34
    invoke-virtual {v1}, Lx8/E;->clone()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Lx8/E;

    .line 39
    .line 40
    iput-object v1, v0, Lx8/X;->e:Lx8/E;

    .line 41
    .line 42
    iget v1, p0, Lx8/X;->j:I

    .line 43
    .line 44
    iput v1, v0, Lx8/X;->j:I

    .line 45
    .line 46
    return-object v0
.end method

.method public d()Lx8/v0;
    .locals 3

    .line 1
    iget-object v0, p0, Lx8/X;->i:[Ljava/util/List;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lx8/v0;

    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 23
    return-object v0
.end method

.method public e()I
    .locals 2

    .line 1
    iget-object v0, p0, Lx8/X;->e:Lx8/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Lx8/E;->g()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Lx8/X;->c()Lx8/l0;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1}, Lx8/l0;->I()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    shl-int/lit8 v1, v1, 0x4

    .line 18
    .line 19
    add-int/2addr v0, v1

    .line 20
    :cond_0
    return v0
.end method

.method public f(I)[Lx8/v0;
    .locals 1

    .line 1
    iget-object v0, p0, Lx8/X;->i:[Ljava/util/List;

    .line 2
    .line 3
    aget-object p1, v0, p1

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    sget-object p1, Lx8/X;->n:[Lx8/v0;

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    new-array v0, v0, [Lx8/v0;

    .line 15
    .line 16
    invoke-interface {p1, v0}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, [Lx8/v0;

    .line 21
    .line 22
    return-object p1
.end method

.method public g(I)[Lx8/s0;
    .locals 8

    .line 1
    iget-object v0, p0, Lx8/X;->i:[Ljava/util/List;

    .line 2
    .line 3
    aget-object v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lx8/X;->o:[Lx8/s0;

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance v0, Ljava/util/LinkedList;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lx8/X;->f(I)[Lx8/v0;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    new-instance v1, Ljava/util/HashSet;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 22
    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    :goto_0
    array-length v3, p1

    .line 26
    if-ge v2, v3, :cond_3

    .line 27
    .line 28
    aget-object v3, p1, v2

    .line 29
    .line 30
    invoke-virtual {v3}, Lx8/v0;->o()Lx8/j0;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-interface {v1, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_2

    .line 39
    .line 40
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    add-int/lit8 v4, v4, -0x1

    .line 45
    .line 46
    :goto_1
    if-ltz v4, :cond_2

    .line 47
    .line 48
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    check-cast v5, Lx8/s0;

    .line 53
    .line 54
    invoke-virtual {v5}, Lx8/s0;->getType()I

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    aget-object v7, p1, v2

    .line 59
    .line 60
    invoke-virtual {v7}, Lx8/v0;->q()I

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    if-ne v6, v7, :cond_1

    .line 65
    .line 66
    invoke-virtual {v5}, Lx8/s0;->e()I

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    aget-object v7, p1, v2

    .line 71
    .line 72
    invoke-virtual {v7}, Lx8/v0;->l()I

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    if-ne v6, v7, :cond_1

    .line 77
    .line 78
    invoke-virtual {v5}, Lx8/s0;->f()Lx8/j0;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    invoke-virtual {v6, v3}, Lx8/j0;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    if-eqz v6, :cond_1

    .line 87
    .line 88
    aget-object v3, p1, v2

    .line 89
    .line 90
    invoke-virtual {v5, v3}, Lx8/s0;->c(Lx8/v0;)V

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_1
    add-int/lit8 v4, v4, -0x1

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_2
    new-instance v4, Lx8/s0;

    .line 98
    .line 99
    aget-object v5, p1, v2

    .line 100
    .line 101
    invoke-direct {v4, v5}, Lx8/s0;-><init>(Lx8/v0;)V

    .line 102
    .line 103
    .line 104
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    invoke-interface {v1, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    new-array p1, p1, [Lx8/s0;

    .line 118
    .line 119
    invoke-interface {v0, p1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    check-cast p1, [Lx8/s0;

    .line 124
    .line 125
    return-object p1
.end method

.method public h()Lx8/S0;
    .locals 4

    .line 1
    iget-object v0, p0, Lx8/X;->e:Lx8/E;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-virtual {v0, v1}, Lx8/E;->b(I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-object v2

    .line 12
    :cond_0
    iget-object v3, p0, Lx8/X;->i:[Ljava/util/List;

    .line 13
    .line 14
    aget-object v1, v3, v1

    .line 15
    .line 16
    add-int/lit8 v0, v0, -0x1

    .line 17
    .line 18
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lx8/v0;

    .line 23
    .line 24
    iget v1, v0, Lx8/v0;->i:I

    .line 25
    .line 26
    const/16 v3, 0xfa

    .line 27
    .line 28
    if-eq v1, v3, :cond_1

    .line 29
    .line 30
    return-object v2

    .line 31
    :cond_1
    check-cast v0, Lx8/S0;

    .line 32
    .line 33
    return-object v0
.end method

.method public i()Z
    .locals 3

    .line 1
    iget v0, p0, Lx8/X;->l:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    if-eq v0, v2, :cond_1

    .line 8
    .line 9
    const/4 v1, 0x4

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v2, 0x0

    .line 14
    :cond_1
    :goto_0
    return v2
.end method

.method public j()Z
    .locals 2

    .line 1
    iget v0, p0, Lx8/X;->l:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    return v1
.end method

.method public l()I
    .locals 1

    .line 1
    iget v0, p0, Lx8/X;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public n(I)Ljava/lang/String;
    .locals 6

    .line 1
    const/4 v0, 0x3

    .line 2
    if-le p1, v0, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    return-object p1

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/StringBuffer;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lx8/X;->f(I)[Lx8/v0;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    array-length v3, v1

    .line 17
    if-ge v2, v3, :cond_2

    .line 18
    .line 19
    aget-object v3, v1, v2

    .line 20
    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    new-instance v4, Ljava/lang/StringBuffer;

    .line 24
    .line 25
    invoke-direct {v4}, Ljava/lang/StringBuffer;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v5, ";;\t"

    .line 29
    .line 30
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 31
    .line 32
    .line 33
    iget-object v5, v3, Lx8/v0;->e:Lx8/j0;

    .line 34
    .line 35
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 43
    .line 44
    .line 45
    new-instance v4, Ljava/lang/StringBuffer;

    .line 46
    .line 47
    invoke-direct {v4}, Ljava/lang/StringBuffer;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string v5, ", type = "

    .line 51
    .line 52
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 53
    .line 54
    .line 55
    iget v5, v3, Lx8/v0;->i:I

    .line 56
    .line 57
    invoke-static {v5}, Lx8/X0;->d(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 69
    .line 70
    .line 71
    new-instance v4, Ljava/lang/StringBuffer;

    .line 72
    .line 73
    invoke-direct {v4}, Ljava/lang/StringBuffer;-><init>()V

    .line 74
    .line 75
    .line 76
    const-string v5, ", class = "

    .line 77
    .line 78
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 79
    .line 80
    .line 81
    iget v3, v3, Lx8/v0;->j:I

    .line 82
    .line 83
    invoke-static {v3}, Lx8/o;->b(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_1
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 99
    .line 100
    .line 101
    :goto_1
    const-string v3, "\n"

    .line 102
    .line 103
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 104
    .line 105
    .line 106
    add-int/lit8 v2, v2, 0x1

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    return-object p1
.end method

.method public final o(Lx8/u;ILx8/n;I)I
    .locals 8

    .line 1
    iget-object v0, p0, Lx8/X;->i:[Ljava/util/List;

    .line 2
    .line 3
    aget-object v0, v0, p2

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p1}, Lx8/u;->b()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    move v4, v2

    .line 16
    move-object v5, v3

    .line 17
    move v3, v4

    .line 18
    :goto_0
    if-ge v2, v0, :cond_3

    .line 19
    .line 20
    iget-object v6, p0, Lx8/X;->i:[Ljava/util/List;

    .line 21
    .line 22
    aget-object v6, v6, p2

    .line 23
    .line 24
    invoke-interface {v6, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    check-cast v6, Lx8/v0;

    .line 29
    .line 30
    const/4 v7, 0x3

    .line 31
    if-ne p2, v7, :cond_0

    .line 32
    .line 33
    instance-of v7, v6, Lx8/l0;

    .line 34
    .line 35
    if-eqz v7, :cond_0

    .line 36
    .line 37
    add-int/lit8 v3, v3, 0x1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_0
    if-eqz v5, :cond_1

    .line 41
    .line 42
    invoke-static {v6, v5}, Lx8/X;->m(Lx8/v0;Lx8/v0;)Z

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    if-nez v5, :cond_1

    .line 47
    .line 48
    invoke-virtual {p1}, Lx8/u;->b()I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    move v4, v2

    .line 53
    :cond_1
    invoke-virtual {v6, p1, p2, p3}, Lx8/v0;->D(Lx8/u;ILx8/n;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Lx8/u;->b()I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-le v5, p4, :cond_2

    .line 61
    .line 62
    invoke-virtual {p1, v1}, Lx8/u;->c(I)V

    .line 63
    .line 64
    .line 65
    sub-int/2addr v0, v4

    .line 66
    add-int/2addr v0, v3

    .line 67
    return v0

    .line 68
    :cond_2
    move-object v5, v6

    .line 69
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    return v3
.end method

.method public final p(Lx8/u;I)Z
    .locals 10

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ge p2, v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {p0}, Lx8/X;->c()Lx8/l0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v2, 0x3

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Lx8/v0;->E(I)[B

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    array-length v3, v0

    .line 19
    sub-int/2addr p2, v3

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    :goto_0
    invoke-virtual {p1}, Lx8/u;->b()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    iget-object v4, p0, Lx8/X;->e:Lx8/E;

    .line 27
    .line 28
    invoke-virtual {v4, p1}, Lx8/E;->p(Lx8/u;)V

    .line 29
    .line 30
    .line 31
    new-instance v4, Lx8/n;

    .line 32
    .line 33
    invoke-direct {v4}, Lx8/n;-><init>()V

    .line 34
    .line 35
    .line 36
    iget-object v5, p0, Lx8/X;->e:Lx8/E;

    .line 37
    .line 38
    invoke-virtual {v5}, Lx8/E;->d()I

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    move v6, v1

    .line 43
    move v7, v6

    .line 44
    :goto_1
    const/4 v8, 0x4

    .line 45
    const/4 v9, 0x1

    .line 46
    if-ge v6, v8, :cond_5

    .line 47
    .line 48
    iget-object v8, p0, Lx8/X;->i:[Ljava/util/List;

    .line 49
    .line 50
    aget-object v8, v8, v6

    .line 51
    .line 52
    if-nez v8, :cond_2

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_2
    invoke-virtual {p0, p1, v6, v4, p2}, Lx8/X;->o(Lx8/u;ILx8/n;I)I

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    if-eqz v8, :cond_3

    .line 60
    .line 61
    if-eq v6, v2, :cond_3

    .line 62
    .line 63
    const/4 p2, 0x6

    .line 64
    invoke-static {v5, p2, v9}, Lx8/E;->k(IIZ)I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    iget-object p2, p0, Lx8/X;->e:Lx8/E;

    .line 69
    .line 70
    invoke-virtual {p2, v6}, Lx8/E;->b(I)I

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    sub-int/2addr p2, v8

    .line 75
    add-int/lit8 v4, v3, 0x4

    .line 76
    .line 77
    mul-int/lit8 v8, v6, 0x2

    .line 78
    .line 79
    add-int/2addr v8, v4

    .line 80
    invoke-virtual {p1, p2, v8}, Lx8/u;->j(II)V

    .line 81
    .line 82
    .line 83
    add-int/2addr v6, v9

    .line 84
    :goto_2
    if-ge v6, v2, :cond_5

    .line 85
    .line 86
    mul-int/lit8 p2, v6, 0x2

    .line 87
    .line 88
    add-int/2addr p2, v4

    .line 89
    invoke-virtual {p1, v1, p2}, Lx8/u;->j(II)V

    .line 90
    .line 91
    .line 92
    add-int/lit8 v6, v6, 0x1

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_3
    if-ne v6, v2, :cond_4

    .line 96
    .line 97
    iget-object v7, p0, Lx8/X;->e:Lx8/E;

    .line 98
    .line 99
    invoke-virtual {v7, v6}, Lx8/E;->b(I)I

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    sub-int/2addr v7, v8

    .line 104
    :cond_4
    :goto_3
    add-int/lit8 v6, v6, 0x1

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_5
    if-eqz v0, :cond_6

    .line 108
    .line 109
    invoke-virtual {p1, v0}, Lx8/u;->f([B)V

    .line 110
    .line 111
    .line 112
    add-int/lit8 v7, v7, 0x1

    .line 113
    .line 114
    :cond_6
    iget-object p2, p0, Lx8/X;->e:Lx8/E;

    .line 115
    .line 116
    invoke-virtual {p2}, Lx8/E;->d()I

    .line 117
    .line 118
    .line 119
    move-result p2

    .line 120
    if-eq v5, p2, :cond_7

    .line 121
    .line 122
    add-int/lit8 p2, v3, 0x2

    .line 123
    .line 124
    invoke-virtual {p1, v5, p2}, Lx8/u;->j(II)V

    .line 125
    .line 126
    .line 127
    :cond_7
    iget-object p2, p0, Lx8/X;->e:Lx8/E;

    .line 128
    .line 129
    invoke-virtual {p2, v2}, Lx8/E;->b(I)I

    .line 130
    .line 131
    .line 132
    move-result p2

    .line 133
    if-eq v7, p2, :cond_8

    .line 134
    .line 135
    add-int/lit8 v3, v3, 0xa

    .line 136
    .line 137
    invoke-virtual {p1, v7, v3}, Lx8/u;->j(II)V

    .line 138
    .line 139
    .line 140
    :cond_8
    return v9
.end method

.method public q(I)[B
    .locals 1

    .line 1
    new-instance v0, Lx8/u;

    .line 2
    .line 3
    invoke-direct {v0}, Lx8/u;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, p1}, Lx8/X;->p(Lx8/u;I)Z

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lx8/u;->b()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iput p1, p0, Lx8/X;->j:I

    .line 14
    .line 15
    invoke-virtual {v0}, Lx8/u;->e()[B

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lx8/X;->c()Lx8/l0;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-string v2, "\n"

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    new-instance v1, Ljava/lang/StringBuffer;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/lang/StringBuffer;-><init>()V

    .line 17
    .line 18
    .line 19
    iget-object v3, p0, Lx8/X;->e:Lx8/E;

    .line 20
    .line 21
    invoke-virtual {p0}, Lx8/X;->e()I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    invoke-virtual {v3, v4}, Lx8/E;->o(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    new-instance v1, Ljava/lang/StringBuffer;

    .line 44
    .line 45
    invoke-direct {v1}, Ljava/lang/StringBuffer;-><init>()V

    .line 46
    .line 47
    .line 48
    iget-object v3, p0, Lx8/X;->e:Lx8/E;

    .line 49
    .line 50
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 61
    .line 62
    .line 63
    :goto_0
    invoke-virtual {p0}, Lx8/X;->i()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_2

    .line 68
    .line 69
    const-string v1, ";; TSIG "

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Lx8/X;->j()Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-eqz v1, :cond_1

    .line 79
    .line 80
    const-string v1, "ok"

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_1
    const-string v1, "invalid"

    .line 87
    .line 88
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 89
    .line 90
    .line 91
    :goto_1
    const/16 v1, 0xa

    .line 92
    .line 93
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 94
    .line 95
    .line 96
    :cond_2
    const/4 v1, 0x0

    .line 97
    :goto_2
    const/4 v3, 0x4

    .line 98
    if-ge v1, v3, :cond_4

    .line 99
    .line 100
    iget-object v3, p0, Lx8/X;->e:Lx8/E;

    .line 101
    .line 102
    invoke-virtual {v3}, Lx8/E;->f()I

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    const/4 v4, 0x5

    .line 107
    const-string v5, ":\n"

    .line 108
    .line 109
    const-string v6, ";; "

    .line 110
    .line 111
    if-eq v3, v4, :cond_3

    .line 112
    .line 113
    new-instance v3, Ljava/lang/StringBuffer;

    .line 114
    .line 115
    invoke-direct {v3}, Ljava/lang/StringBuffer;-><init>()V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 119
    .line 120
    .line 121
    invoke-static {v1}, Lx8/I0;->a(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 136
    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_3
    new-instance v3, Ljava/lang/StringBuffer;

    .line 140
    .line 141
    invoke-direct {v3}, Ljava/lang/StringBuffer;-><init>()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 145
    .line 146
    .line 147
    invoke-static {v1}, Lx8/I0;->c(I)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 162
    .line 163
    .line 164
    :goto_3
    new-instance v3, Ljava/lang/StringBuffer;

    .line 165
    .line 166
    invoke-direct {v3}, Ljava/lang/StringBuffer;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0, v1}, Lx8/X;->n(I)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 184
    .line 185
    .line 186
    add-int/lit8 v1, v1, 0x1

    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_4
    new-instance v1, Ljava/lang/StringBuffer;

    .line 190
    .line 191
    invoke-direct {v1}, Ljava/lang/StringBuffer;-><init>()V

    .line 192
    .line 193
    .line 194
    const-string v2, ";; Message size: "

    .line 195
    .line 196
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 197
    .line 198
    .line 199
    invoke-virtual {p0}, Lx8/X;->l()I

    .line 200
    .line 201
    .line 202
    move-result v2

    .line 203
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 204
    .line 205
    .line 206
    const-string v2, " bytes"

    .line 207
    .line 208
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    return-object v0
.end method
