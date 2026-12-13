.class public final Lx8/O;
.super Ljava/lang/Object;
.source "Lookup.java"


# static fields
.field public static A:Ljava/util/Map;

.field public static B:I

.field public static final C:[Lx8/j0;

.field public static synthetic D:Ljava/lang/Class;

.field public static y:Lx8/y0;

.field public static z:[Lx8/j0;


# instance fields
.field public a:Lx8/y0;

.field public b:[Lx8/j0;

.field public c:Lx8/j;

.field public d:Z

.field public e:I

.field public f:Lx8/j0;

.field public g:I

.field public h:I

.field public i:Z

.field public j:I

.field public k:Z

.field public l:Z

.field public m:Z

.field public n:Ljava/util/List;

.field public o:[Lx8/v0;

.field public p:I

.field public q:Ljava/lang/String;

.field public r:Z

.field public s:Z

.field public t:Ljava/lang/String;

.field public u:Z

.field public v:Z

.field public w:Z

.field public x:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Lx8/j0;

    .line 3
    .line 4
    sput-object v0, Lx8/O;->C:[Lx8/j0;

    .line 5
    .line 6
    invoke-static {}, Lx8/O;->h()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lx8/j0;I)V
    .locals 1

    const/4 v0, 0x1

    .line 18
    invoke-direct {p0, p1, p2, v0}, Lx8/O;-><init>(Lx8/j0;II)V

    return-void
.end method

.method public constructor <init>(Lx8/j0;II)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {p2}, Lx8/X0;->a(I)V

    .line 3
    invoke-static {p3}, Lx8/o;->a(I)V

    .line 4
    invoke-static {p2}, Lx8/X0;->c(I)Z

    move-result v0

    if-nez v0, :cond_1

    const/16 v0, 0xff

    if-ne p2, v0, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Cannot query for meta-types other than ANY"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 6
    :cond_1
    :goto_0
    iput-object p1, p0, Lx8/O;->f:Lx8/j0;

    .line 7
    iput p2, p0, Lx8/O;->g:I

    .line 8
    iput p3, p0, Lx8/O;->h:I

    .line 9
    sget-object p1, Lx8/O;->D:Ljava/lang/Class;

    if-nez p1, :cond_2

    const-string p1, "org.xbill.DNS.Lookup"

    invoke-static {p1}, Lx8/O;->a(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    sput-object p1, Lx8/O;->D:Ljava/lang/Class;

    :cond_2
    monitor-enter p1

    .line 10
    :try_start_0
    invoke-static {}, Lx8/O;->d()Lx8/y0;

    move-result-object p2

    iput-object p2, p0, Lx8/O;->a:Lx8/y0;

    .line 11
    invoke-static {}, Lx8/O;->e()[Lx8/j0;

    move-result-object p2

    iput-object p2, p0, Lx8/O;->b:[Lx8/j0;

    .line 12
    invoke-static {p3}, Lx8/O;->c(I)Lx8/j;

    move-result-object p2

    iput-object p2, p0, Lx8/O;->c:Lx8/j;

    .line 13
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 p1, 0x3

    .line 14
    iput p1, p0, Lx8/O;->e:I

    .line 15
    const-string p1, "verbose"

    invoke-static {p1}, Lx8/n0;->a(Ljava/lang/String;)Z

    move-result p1

    iput-boolean p1, p0, Lx8/O;->i:Z

    const/4 p1, -0x1

    .line 16
    iput p1, p0, Lx8/O;->p:I

    return-void

    :catchall_0
    move-exception p2

    .line 17
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p2
.end method

.method public static synthetic a(Ljava/lang/String;)Ljava/lang/Class;
    .locals 1

    .line 1
    :try_start_0
    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    move-exception p0

    .line 7
    new-instance v0, Ljava/lang/NoClassDefFoundError;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/NoClassDefFoundError;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    throw p0
.end method

.method public static declared-synchronized c(I)Lx8/j;
    .locals 3

    .line 1
    const-class v0, Lx8/O;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {p0}, Lx8/o;->a(I)V

    .line 5
    .line 6
    .line 7
    sget-object v1, Lx8/O;->A:Ljava/util/Map;

    .line 8
    .line 9
    invoke-static {p0}, Lx8/Y;->j(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lx8/j;

    .line 18
    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    new-instance v1, Lx8/j;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lx8/j;-><init>(I)V

    .line 24
    .line 25
    .line 26
    sget-object v2, Lx8/O;->A:Ljava/util/Map;

    .line 27
    .line 28
    invoke-static {p0}, Lx8/Y;->j(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-interface {v2, p0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception p0

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    :goto_0
    monitor-exit v0

    .line 39
    return-object v1

    .line 40
    :goto_1
    monitor-exit v0

    .line 41
    throw p0
.end method

.method public static declared-synchronized d()Lx8/y0;
    .locals 2

    .line 1
    const-class v0, Lx8/O;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lx8/O;->y:Lx8/y0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return-object v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    monitor-exit v0

    .line 10
    throw v1
.end method

.method public static declared-synchronized e()[Lx8/j0;
    .locals 2

    .line 1
    const-class v0, Lx8/O;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lx8/O;->z:[Lx8/j0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return-object v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    monitor-exit v0

    .line 10
    throw v1
.end method

.method public static declared-synchronized h()V
    .locals 3

    .line 1
    const-class v0, Lx8/O;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    new-instance v1, Lx8/y;

    .line 5
    .line 6
    invoke-direct {v1}, Lx8/y;-><init>()V

    .line 7
    .line 8
    .line 9
    sput-object v1, Lx8/O;->y:Lx8/y0;
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    :try_start_1
    invoke-static {}, Lx8/z0;->p()Lx8/z0;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lx8/z0;->t()[Lx8/j0;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sput-object v1, Lx8/O;->z:[Lx8/j0;

    .line 20
    .line 21
    new-instance v1, Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 24
    .line 25
    .line 26
    sput-object v1, Lx8/O;->A:Ljava/util/Map;

    .line 27
    .line 28
    invoke-static {}, Lx8/z0;->p()Lx8/z0;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1}, Lx8/z0;->q()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    sput v1, Lx8/O;->B:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    .line 38
    monitor-exit v0

    .line 39
    return-void

    .line 40
    :catchall_0
    move-exception v1

    .line 41
    goto :goto_0

    .line 42
    :catch_0
    :try_start_2
    new-instance v1, Ljava/lang/RuntimeException;

    .line 43
    .line 44
    const-string v2, "Failed to initialize resolver"

    .line 45
    .line 46
    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 50
    :goto_0
    monitor-exit v0

    .line 51
    throw v1
.end method

.method public static declared-synchronized l(Lx8/y0;)V
    .locals 1

    .line 1
    const-class v0, Lx8/O;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sput-object p0, Lx8/O;->y:Lx8/y0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p0

    .line 9
    monitor-exit v0

    .line 10
    throw p0
.end method

.method public static declared-synchronized m([Ljava/lang/String;)V
    .locals 5

    .line 1
    const-class v0, Lx8/O;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    :try_start_0
    sput-object p0, Lx8/O;->z:[Lx8/j0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    monitor-exit v0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p0

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    :try_start_1
    array-length v1, p0

    .line 14
    new-array v1, v1, [Lx8/j0;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    :goto_0
    array-length v3, p0

    .line 18
    if-ge v2, v3, :cond_1

    .line 19
    .line 20
    aget-object v3, p0, v2

    .line 21
    .line 22
    sget-object v4, Lx8/j0;->m:Lx8/j0;

    .line 23
    .line 24
    invoke-static {v3, v4}, Lx8/j0;->o(Ljava/lang/String;Lx8/j0;)Lx8/j0;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    aput-object v3, v1, v2

    .line 29
    .line 30
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    sput-object v1, Lx8/O;->z:[Lx8/j0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    .line 35
    monitor-exit v0

    .line 36
    return-void

    .line 37
    :goto_1
    monitor-exit v0

    .line 38
    throw p0
.end method


# virtual methods
.method public final b(Lx8/j0;Lx8/j0;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lx8/O;->k:Z

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput-boolean v1, p0, Lx8/O;->s:Z

    .line 6
    .line 7
    iput-boolean v1, p0, Lx8/O;->u:Z

    .line 8
    .line 9
    iput-boolean v1, p0, Lx8/O;->v:Z

    .line 10
    .line 11
    iput-boolean v1, p0, Lx8/O;->r:Z

    .line 12
    .line 13
    iput-boolean v1, p0, Lx8/O;->x:Z

    .line 14
    .line 15
    iget v1, p0, Lx8/O;->j:I

    .line 16
    .line 17
    add-int/2addr v1, v0

    .line 18
    iput v1, p0, Lx8/O;->j:I

    .line 19
    .line 20
    const/4 v2, 0x6

    .line 21
    if-ge v1, v2, :cond_2

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Lx8/j0;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Lx8/O;->n:Ljava/util/List;

    .line 31
    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    new-instance v0, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lx8/O;->n:Ljava/util/List;

    .line 40
    .line 41
    :cond_1
    iget-object v0, p0, Lx8/O;->n:Ljava/util/List;

    .line 42
    .line 43
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, p1}, Lx8/O;->f(Lx8/j0;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    :goto_0
    iput v0, p0, Lx8/O;->p:I

    .line 51
    .line 52
    const-string p1, "CNAME loop"

    .line 53
    .line 54
    iput-object p1, p0, Lx8/O;->q:Ljava/lang/String;

    .line 55
    .line 56
    iput-boolean v0, p0, Lx8/O;->l:Z

    .line 57
    .line 58
    return-void
.end method

.method public final f(Lx8/j0;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lx8/O;->c:Lx8/j;

    .line 2
    .line 3
    iget v1, p0, Lx8/O;->g:I

    .line 4
    .line 5
    iget v2, p0, Lx8/O;->e:I

    .line 6
    .line 7
    invoke-virtual {v0, p1, v1, v2}, Lx8/j;->m(Lx8/j0;II)Lx8/K0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-boolean v1, p0, Lx8/O;->i:Z

    .line 12
    .line 13
    const-string v2, " "

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    sget-object v1, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 18
    .line 19
    new-instance v3, Ljava/lang/StringBuffer;

    .line 20
    .line 21
    invoke-direct {v3}, Ljava/lang/StringBuffer;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v4, "lookup "

    .line 25
    .line 26
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v3, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 33
    .line 34
    .line 35
    iget v4, p0, Lx8/O;->g:I

    .line 36
    .line 37
    invoke-static {v4}, Lx8/X0;->d(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v1, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    :cond_0
    invoke-virtual {p0, p1, v0}, Lx8/O;->g(Lx8/j0;Lx8/K0;)V

    .line 55
    .line 56
    .line 57
    iget-boolean v0, p0, Lx8/O;->l:Z

    .line 58
    .line 59
    if-nez v0, :cond_7

    .line 60
    .line 61
    iget-boolean v0, p0, Lx8/O;->m:Z

    .line 62
    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    goto/16 :goto_0

    .line 66
    .line 67
    :cond_1
    iget v0, p0, Lx8/O;->g:I

    .line 68
    .line 69
    iget v1, p0, Lx8/O;->h:I

    .line 70
    .line 71
    invoke-static {p1, v0, v1}, Lx8/v0;->t(Lx8/j0;II)Lx8/v0;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-static {v0}, Lx8/X;->k(Lx8/v0;)Lx8/X;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const/4 v1, 0x1

    .line 80
    :try_start_0
    iget-object v3, p0, Lx8/O;->a:Lx8/y0;

    .line 81
    .line 82
    invoke-interface {v3, v0}, Lx8/y0;->b(Lx8/X;)Lx8/X;

    .line 83
    .line 84
    .line 85
    move-result-object v3
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 86
    invoke-virtual {v3}, Lx8/X;->b()Lx8/E;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-virtual {v4}, Lx8/E;->g()I

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-eqz v4, :cond_2

    .line 95
    .line 96
    const/4 v5, 0x3

    .line 97
    if-eq v4, v5, :cond_2

    .line 98
    .line 99
    iput-boolean v1, p0, Lx8/O;->s:Z

    .line 100
    .line 101
    invoke-static {v4}, Lx8/u0;->b(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    iput-object p1, p0, Lx8/O;->t:Ljava/lang/String;

    .line 106
    .line 107
    return-void

    .line 108
    :cond_2
    invoke-virtual {v0}, Lx8/X;->d()Lx8/v0;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {v3}, Lx8/X;->d()Lx8/v0;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    invoke-virtual {v0, v4}, Lx8/v0;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-nez v0, :cond_3

    .line 121
    .line 122
    iput-boolean v1, p0, Lx8/O;->s:Z

    .line 123
    .line 124
    const-string p1, "response does not match query"

    .line 125
    .line 126
    iput-object p1, p0, Lx8/O;->t:Ljava/lang/String;

    .line 127
    .line 128
    return-void

    .line 129
    :cond_3
    iget-object v0, p0, Lx8/O;->c:Lx8/j;

    .line 130
    .line 131
    invoke-virtual {v0, v3}, Lx8/j;->c(Lx8/X;)Lx8/K0;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    if-nez v0, :cond_4

    .line 136
    .line 137
    iget-object v0, p0, Lx8/O;->c:Lx8/j;

    .line 138
    .line 139
    iget v1, p0, Lx8/O;->g:I

    .line 140
    .line 141
    iget v3, p0, Lx8/O;->e:I

    .line 142
    .line 143
    invoke-virtual {v0, p1, v1, v3}, Lx8/j;->m(Lx8/j0;II)Lx8/K0;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    :cond_4
    iget-boolean v1, p0, Lx8/O;->i:Z

    .line 148
    .line 149
    if-eqz v1, :cond_5

    .line 150
    .line 151
    sget-object v1, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 152
    .line 153
    new-instance v3, Ljava/lang/StringBuffer;

    .line 154
    .line 155
    invoke-direct {v3}, Ljava/lang/StringBuffer;-><init>()V

    .line 156
    .line 157
    .line 158
    const-string v4, "queried "

    .line 159
    .line 160
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v3, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 167
    .line 168
    .line 169
    iget v2, p0, Lx8/O;->g:I

    .line 170
    .line 171
    invoke-static {v2}, Lx8/X0;->d(I)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    :cond_5
    invoke-virtual {p0, p1, v0}, Lx8/O;->g(Lx8/j0;Lx8/K0;)V

    .line 189
    .line 190
    .line 191
    return-void

    .line 192
    :catch_0
    move-exception p1

    .line 193
    instance-of p1, p1, Ljava/io/InterruptedIOException;

    .line 194
    .line 195
    if-eqz p1, :cond_6

    .line 196
    .line 197
    iput-boolean v1, p0, Lx8/O;->v:Z

    .line 198
    .line 199
    goto :goto_0

    .line 200
    :cond_6
    iput-boolean v1, p0, Lx8/O;->u:Z

    .line 201
    .line 202
    :cond_7
    :goto_0
    return-void
.end method

.method public final g(Lx8/j0;Lx8/K0;)V
    .locals 5

    .line 1
    invoke-virtual {p2}, Lx8/K0;->j()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    invoke-virtual {p2}, Lx8/K0;->b()[Lx8/s0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    new-instance p2, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    move v2, v0

    .line 19
    :goto_0
    array-length v3, p1

    .line 20
    if-ge v2, v3, :cond_1

    .line 21
    .line 22
    aget-object v3, p1, v2

    .line 23
    .line 24
    invoke-virtual {v3}, Lx8/s0;->j()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_0

    .line 33
    .line 34
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-interface {p2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iput v0, p0, Lx8/O;->p:I

    .line 46
    .line 47
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    new-array p1, p1, [Lx8/v0;

    .line 52
    .line 53
    invoke-interface {p2, p1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, [Lx8/v0;

    .line 58
    .line 59
    iput-object p1, p0, Lx8/O;->o:[Lx8/v0;

    .line 60
    .line 61
    iput-boolean v1, p0, Lx8/O;->l:Z

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_2
    invoke-virtual {p2}, Lx8/K0;->h()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_3

    .line 69
    .line 70
    iput-boolean v1, p0, Lx8/O;->r:Z

    .line 71
    .line 72
    iput-boolean v1, p0, Lx8/O;->m:Z

    .line 73
    .line 74
    iget p1, p0, Lx8/O;->j:I

    .line 75
    .line 76
    if-lez p1, :cond_7

    .line 77
    .line 78
    const/4 p1, 0x3

    .line 79
    iput p1, p0, Lx8/O;->p:I

    .line 80
    .line 81
    iput-boolean v1, p0, Lx8/O;->l:Z

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_3
    invoke-virtual {p2}, Lx8/K0;->i()Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_4

    .line 89
    .line 90
    const/4 p1, 0x4

    .line 91
    iput p1, p0, Lx8/O;->p:I

    .line 92
    .line 93
    const/4 p1, 0x0

    .line 94
    iput-object p1, p0, Lx8/O;->o:[Lx8/v0;

    .line 95
    .line 96
    iput-boolean v1, p0, Lx8/O;->l:Z

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_4
    invoke-virtual {p2}, Lx8/K0;->e()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_5

    .line 104
    .line 105
    invoke-virtual {p2}, Lx8/K0;->c()Lx8/i;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    invoke-virtual {p2}, Lx8/i;->J()Lx8/j0;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-virtual {p0, p2, p1}, Lx8/O;->b(Lx8/j0;Lx8/j0;)V

    .line 114
    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_5
    invoke-virtual {p2}, Lx8/K0;->f()Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-eqz v0, :cond_6

    .line 122
    .line 123
    invoke-virtual {p2}, Lx8/K0;->d()Lx8/r;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    :try_start_0
    invoke-virtual {p1, p2}, Lx8/j0;->m(Lx8/r;)Lx8/j0;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    invoke-virtual {p0, p2, p1}, Lx8/O;->b(Lx8/j0;Lx8/j0;)V
    :try_end_0
    .catch Lx8/k0; {:try_start_0 .. :try_end_0} :catch_0

    .line 132
    .line 133
    .line 134
    goto :goto_2

    .line 135
    :catch_0
    iput v1, p0, Lx8/O;->p:I

    .line 136
    .line 137
    const-string p1, "Invalid DNAME target"

    .line 138
    .line 139
    iput-object p1, p0, Lx8/O;->q:Ljava/lang/String;

    .line 140
    .line 141
    iput-boolean v1, p0, Lx8/O;->l:Z

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_6
    invoke-virtual {p2}, Lx8/K0;->g()Z

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    if-eqz p1, :cond_7

    .line 149
    .line 150
    iput-boolean v1, p0, Lx8/O;->x:Z

    .line 151
    .line 152
    :cond_7
    :goto_2
    return-void
.end method

.method public final i()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lx8/O;->j:I

    .line 3
    .line 4
    iput-boolean v0, p0, Lx8/O;->k:Z

    .line 5
    .line 6
    iput-boolean v0, p0, Lx8/O;->l:Z

    .line 7
    .line 8
    iput-boolean v0, p0, Lx8/O;->m:Z

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput-object v1, p0, Lx8/O;->n:Ljava/util/List;

    .line 12
    .line 13
    iput-object v1, p0, Lx8/O;->o:[Lx8/v0;

    .line 14
    .line 15
    const/4 v2, -0x1

    .line 16
    iput v2, p0, Lx8/O;->p:I

    .line 17
    .line 18
    iput-object v1, p0, Lx8/O;->q:Ljava/lang/String;

    .line 19
    .line 20
    iput-boolean v0, p0, Lx8/O;->r:Z

    .line 21
    .line 22
    iput-boolean v0, p0, Lx8/O;->s:Z

    .line 23
    .line 24
    iput-object v1, p0, Lx8/O;->t:Ljava/lang/String;

    .line 25
    .line 26
    iput-boolean v0, p0, Lx8/O;->u:Z

    .line 27
    .line 28
    iput-boolean v0, p0, Lx8/O;->v:Z

    .line 29
    .line 30
    iput-boolean v0, p0, Lx8/O;->w:Z

    .line 31
    .line 32
    iput-boolean v0, p0, Lx8/O;->x:Z

    .line 33
    .line 34
    iget-boolean v0, p0, Lx8/O;->d:Z

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    iget-object v0, p0, Lx8/O;->c:Lx8/j;

    .line 39
    .line 40
    invoke-virtual {v0}, Lx8/j;->g()V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
.end method

.method public final j(Lx8/j0;Lx8/j0;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lx8/O;->m:Z

    .line 3
    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    :try_start_0
    invoke-static {p1, p2}, Lx8/j0;->i(Lx8/j0;Lx8/j0;)Lx8/j0;

    .line 8
    .line 9
    .line 10
    move-result-object p1
    :try_end_0
    .catch Lx8/k0; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    :goto_0
    invoke-virtual {p0, p1}, Lx8/O;->f(Lx8/j0;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catch_0
    const/4 p1, 0x1

    .line 16
    iput-boolean p1, p0, Lx8/O;->w:Z

    .line 17
    .line 18
    return-void
.end method

.method public k()[Lx8/v0;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lx8/O;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lx8/O;->i()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lx8/O;->f:Lx8/j0;

    .line 9
    .line 10
    invoke-virtual {v0}, Lx8/j0;->q()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lx8/O;->f:Lx8/j0;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {p0, v0, v1}, Lx8/O;->j(Lx8/j0;Lx8/j0;)V

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    iget-object v0, p0, Lx8/O;->b:[Lx8/j0;

    .line 24
    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    iget-object v0, p0, Lx8/O;->f:Lx8/j0;

    .line 28
    .line 29
    sget-object v1, Lx8/j0;->m:Lx8/j0;

    .line 30
    .line 31
    invoke-virtual {p0, v0, v1}, Lx8/O;->j(Lx8/j0;Lx8/j0;)V

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    iget-object v0, p0, Lx8/O;->f:Lx8/j0;

    .line 36
    .line 37
    invoke-virtual {v0}, Lx8/j0;->r()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    sget v1, Lx8/O;->B:I

    .line 42
    .line 43
    if-le v0, v1, :cond_3

    .line 44
    .line 45
    iget-object v0, p0, Lx8/O;->f:Lx8/j0;

    .line 46
    .line 47
    sget-object v1, Lx8/j0;->m:Lx8/j0;

    .line 48
    .line 49
    invoke-virtual {p0, v0, v1}, Lx8/O;->j(Lx8/j0;Lx8/j0;)V

    .line 50
    .line 51
    .line 52
    :cond_3
    iget-boolean v0, p0, Lx8/O;->l:Z

    .line 53
    .line 54
    if-eqz v0, :cond_4

    .line 55
    .line 56
    iget-object v0, p0, Lx8/O;->o:[Lx8/v0;

    .line 57
    .line 58
    return-object v0

    .line 59
    :cond_4
    const/4 v0, 0x0

    .line 60
    :goto_0
    iget-object v1, p0, Lx8/O;->b:[Lx8/j0;

    .line 61
    .line 62
    array-length v2, v1

    .line 63
    if-ge v0, v2, :cond_7

    .line 64
    .line 65
    iget-object v2, p0, Lx8/O;->f:Lx8/j0;

    .line 66
    .line 67
    aget-object v1, v1, v0

    .line 68
    .line 69
    invoke-virtual {p0, v2, v1}, Lx8/O;->j(Lx8/j0;Lx8/j0;)V

    .line 70
    .line 71
    .line 72
    iget-boolean v1, p0, Lx8/O;->l:Z

    .line 73
    .line 74
    if-eqz v1, :cond_5

    .line 75
    .line 76
    iget-object v0, p0, Lx8/O;->o:[Lx8/v0;

    .line 77
    .line 78
    return-object v0

    .line 79
    :cond_5
    iget-boolean v1, p0, Lx8/O;->k:Z

    .line 80
    .line 81
    if-eqz v1, :cond_6

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_6
    add-int/lit8 v0, v0, 0x1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_7
    :goto_1
    iget-boolean v0, p0, Lx8/O;->l:Z

    .line 88
    .line 89
    if-nez v0, :cond_d

    .line 90
    .line 91
    iget-boolean v0, p0, Lx8/O;->s:Z

    .line 92
    .line 93
    const/4 v1, 0x2

    .line 94
    const/4 v2, 0x1

    .line 95
    if-eqz v0, :cond_8

    .line 96
    .line 97
    iput v1, p0, Lx8/O;->p:I

    .line 98
    .line 99
    iget-object v0, p0, Lx8/O;->t:Ljava/lang/String;

    .line 100
    .line 101
    iput-object v0, p0, Lx8/O;->q:Ljava/lang/String;

    .line 102
    .line 103
    iput-boolean v2, p0, Lx8/O;->l:Z

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_8
    iget-boolean v0, p0, Lx8/O;->v:Z

    .line 107
    .line 108
    if-eqz v0, :cond_9

    .line 109
    .line 110
    iput v1, p0, Lx8/O;->p:I

    .line 111
    .line 112
    const-string v0, "timed out"

    .line 113
    .line 114
    iput-object v0, p0, Lx8/O;->q:Ljava/lang/String;

    .line 115
    .line 116
    iput-boolean v2, p0, Lx8/O;->l:Z

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_9
    iget-boolean v0, p0, Lx8/O;->u:Z

    .line 120
    .line 121
    if-eqz v0, :cond_a

    .line 122
    .line 123
    iput v1, p0, Lx8/O;->p:I

    .line 124
    .line 125
    const-string v0, "network error"

    .line 126
    .line 127
    iput-object v0, p0, Lx8/O;->q:Ljava/lang/String;

    .line 128
    .line 129
    iput-boolean v2, p0, Lx8/O;->l:Z

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_a
    iget-boolean v0, p0, Lx8/O;->r:Z

    .line 133
    .line 134
    if-eqz v0, :cond_b

    .line 135
    .line 136
    const/4 v0, 0x3

    .line 137
    iput v0, p0, Lx8/O;->p:I

    .line 138
    .line 139
    iput-boolean v2, p0, Lx8/O;->l:Z

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_b
    iget-boolean v0, p0, Lx8/O;->x:Z

    .line 143
    .line 144
    if-eqz v0, :cond_c

    .line 145
    .line 146
    iput v2, p0, Lx8/O;->p:I

    .line 147
    .line 148
    const-string v0, "referral"

    .line 149
    .line 150
    iput-object v0, p0, Lx8/O;->q:Ljava/lang/String;

    .line 151
    .line 152
    iput-boolean v2, p0, Lx8/O;->l:Z

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_c
    iget-boolean v0, p0, Lx8/O;->w:Z

    .line 156
    .line 157
    if-eqz v0, :cond_d

    .line 158
    .line 159
    iput v2, p0, Lx8/O;->p:I

    .line 160
    .line 161
    const-string v0, "name too long"

    .line 162
    .line 163
    iput-object v0, p0, Lx8/O;->q:Ljava/lang/String;

    .line 164
    .line 165
    iput-boolean v2, p0, Lx8/O;->l:Z

    .line 166
    .line 167
    :cond_d
    :goto_2
    iget-object v0, p0, Lx8/O;->o:[Lx8/v0;

    .line 168
    .line 169
    return-object v0
.end method
