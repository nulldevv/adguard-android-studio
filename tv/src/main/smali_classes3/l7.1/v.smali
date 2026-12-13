.class public final Ll7/v;
.super Ls7/i;
.source "ProtoBuf.java"

# interfaces
.implements Ls7/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll7/v$b;,
        Ll7/v$d;,
        Ll7/v$c;
    }
.end annotation


# static fields
.field public static final s:Ll7/v;

.field public static t:Ls7/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls7/s<",
            "Ll7/v;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final i:Ls7/d;

.field public j:I

.field public k:I

.field public l:I

.field public m:Ll7/v$c;

.field public n:I

.field public o:I

.field public p:Ll7/v$d;

.field public q:B

.field public r:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ll7/v$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ll7/v$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ll7/v;->t:Ls7/s;

    .line 7
    .line 8
    new-instance v0, Ll7/v;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Ll7/v;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Ll7/v;->s:Ll7/v;

    .line 15
    .line 16
    invoke-direct {v0}, Ll7/v;->M()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Ls7/e;Ls7/g;)V
    .locals 8

    .line 11
    invoke-direct {p0}, Ls7/i;-><init>()V

    const/4 v0, -0x1

    .line 12
    iput-byte v0, p0, Ll7/v;->q:B

    .line 13
    iput v0, p0, Ll7/v;->r:I

    .line 14
    invoke-direct {p0}, Ll7/v;->M()V

    .line 15
    invoke-static {}, Ls7/d;->r()Ls7/d$b;

    move-result-object v0

    const/4 v1, 0x1

    .line 16
    invoke-static {v0, v1}, Ls7/f;->J(Ljava/io/OutputStream;I)Ls7/f;

    move-result-object v2

    const/4 v3, 0x0

    :cond_0
    :goto_0
    if-nez v3, :cond_a

    .line 17
    :try_start_0
    invoke-virtual {p1}, Ls7/e;->K()I

    move-result v4

    if-eqz v4, :cond_1

    const/16 v5, 0x8

    if-eq v4, v5, :cond_9

    const/16 v6, 0x10

    if-eq v4, v6, :cond_8

    const/16 v7, 0x18

    if-eq v4, v7, :cond_6

    const/16 v7, 0x20

    if-eq v4, v7, :cond_5

    const/16 v5, 0x28

    if-eq v4, v5, :cond_4

    const/16 v5, 0x30

    if-eq v4, v5, :cond_2

    .line 18
    invoke-virtual {p0, p1, v2, p2, v4}, Ls7/i;->p(Ls7/e;Ls7/f;Ls7/g;I)Z

    move-result v4

    if-nez v4, :cond_0

    :cond_1
    move v3, v1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    goto/16 :goto_2

    .line 19
    :cond_2
    invoke-virtual {p1}, Ls7/e;->n()I

    move-result v5

    .line 20
    invoke-static {v5}, Ll7/v$d;->valueOf(I)Ll7/v$d;

    move-result-object v6

    if-nez v6, :cond_3

    .line 21
    invoke-virtual {v2, v4}, Ls7/f;->o0(I)V

    .line 22
    invoke-virtual {v2, v5}, Ls7/f;->o0(I)V

    goto :goto_0

    .line 23
    :cond_3
    iget v4, p0, Ll7/v;->j:I

    or-int/2addr v4, v7

    iput v4, p0, Ll7/v;->j:I

    .line 24
    iput-object v6, p0, Ll7/v;->p:Ll7/v$d;

    goto :goto_0

    .line 25
    :cond_4
    iget v4, p0, Ll7/v;->j:I

    or-int/2addr v4, v6

    iput v4, p0, Ll7/v;->j:I

    .line 26
    invoke-virtual {p1}, Ls7/e;->s()I

    move-result v4

    iput v4, p0, Ll7/v;->o:I

    goto :goto_0

    .line 27
    :cond_5
    iget v4, p0, Ll7/v;->j:I

    or-int/2addr v4, v5

    iput v4, p0, Ll7/v;->j:I

    .line 28
    invoke-virtual {p1}, Ls7/e;->s()I

    move-result v4

    iput v4, p0, Ll7/v;->n:I

    goto :goto_0

    .line 29
    :cond_6
    invoke-virtual {p1}, Ls7/e;->n()I

    move-result v5

    .line 30
    invoke-static {v5}, Ll7/v$c;->valueOf(I)Ll7/v$c;

    move-result-object v6

    if-nez v6, :cond_7

    .line 31
    invoke-virtual {v2, v4}, Ls7/f;->o0(I)V

    .line 32
    invoke-virtual {v2, v5}, Ls7/f;->o0(I)V

    goto :goto_0

    .line 33
    :cond_7
    iget v4, p0, Ll7/v;->j:I

    or-int/lit8 v4, v4, 0x4

    iput v4, p0, Ll7/v;->j:I

    .line 34
    iput-object v6, p0, Ll7/v;->m:Ll7/v$c;

    goto :goto_0

    .line 35
    :cond_8
    iget v4, p0, Ll7/v;->j:I

    or-int/lit8 v4, v4, 0x2

    iput v4, p0, Ll7/v;->j:I

    .line 36
    invoke-virtual {p1}, Ls7/e;->s()I

    move-result v4

    iput v4, p0, Ll7/v;->l:I

    goto/16 :goto_0

    .line 37
    :cond_9
    iget v4, p0, Ll7/v;->j:I

    or-int/2addr v4, v1

    iput v4, p0, Ll7/v;->j:I

    .line 38
    invoke-virtual {p1}, Ls7/e;->s()I

    move-result v4

    iput v4, p0, Ll7/v;->k:I
    :try_end_0
    .catch Ls7/k; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 39
    :goto_1
    :try_start_1
    new-instance p2, Ls7/k;

    .line 40
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ls7/k;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Ls7/k;->i(Ls7/q;)Ls7/k;

    move-result-object p1

    throw p1

    .line 41
    :goto_2
    invoke-virtual {p1, p0}, Ls7/k;->i(Ls7/q;)Ls7/k;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    :goto_3
    :try_start_2
    invoke-virtual {v2}, Ls7/f;->I()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 43
    :catch_2
    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p2

    iput-object p2, p0, Ll7/v;->i:Ls7/d;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p2

    iput-object p2, p0, Ll7/v;->i:Ls7/d;

    .line 44
    throw p1

    .line 45
    :goto_4
    invoke-virtual {p0}, Ls7/i;->l()V

    .line 46
    throw p1

    .line 47
    :cond_a
    :try_start_3
    invoke-virtual {v2}, Ls7/f;->I()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 48
    :catch_3
    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p1

    iput-object p1, p0, Ll7/v;->i:Ls7/d;

    goto :goto_5

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p2

    iput-object p2, p0, Ll7/v;->i:Ls7/d;

    .line 49
    throw p1

    .line 50
    :goto_5
    invoke-virtual {p0}, Ls7/i;->l()V

    return-void
.end method

.method public synthetic constructor <init>(Ls7/e;Ls7/g;Ll7/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ll7/v;-><init>(Ls7/e;Ls7/g;)V

    return-void
.end method

.method public constructor <init>(Ls7/i$b;)V
    .locals 1

    .line 3
    invoke-direct {p0, p1}, Ls7/i;-><init>(Ls7/i$b;)V

    const/4 v0, -0x1

    .line 4
    iput-byte v0, p0, Ll7/v;->q:B

    .line 5
    iput v0, p0, Ll7/v;->r:I

    .line 6
    invoke-virtual {p1}, Ls7/i$b;->k()Ls7/d;

    move-result-object p1

    iput-object p1, p0, Ll7/v;->i:Ls7/d;

    return-void
.end method

.method public synthetic constructor <init>(Ls7/i$b;Ll7/a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Ll7/v;-><init>(Ls7/i$b;)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 7
    invoke-direct {p0}, Ls7/i;-><init>()V

    const/4 p1, -0x1

    .line 8
    iput-byte p1, p0, Ll7/v;->q:B

    .line 9
    iput p1, p0, Ll7/v;->r:I

    .line 10
    sget-object p1, Ls7/d;->e:Ls7/d;

    iput-object p1, p0, Ll7/v;->i:Ls7/d;

    return-void
.end method

.method private M()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Ll7/v;->k:I

    .line 3
    .line 4
    iput v0, p0, Ll7/v;->l:I

    .line 5
    .line 6
    sget-object v1, Ll7/v$c;->ERROR:Ll7/v$c;

    .line 7
    .line 8
    iput-object v1, p0, Ll7/v;->m:Ll7/v$c;

    .line 9
    .line 10
    iput v0, p0, Ll7/v;->n:I

    .line 11
    .line 12
    iput v0, p0, Ll7/v;->o:I

    .line 13
    .line 14
    sget-object v0, Ll7/v$d;->LANGUAGE_VERSION:Ll7/v$d;

    .line 15
    .line 16
    iput-object v0, p0, Ll7/v;->p:Ll7/v$d;

    .line 17
    .line 18
    return-void
.end method

.method public static N()Ll7/v$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/v$b;->n()Ll7/v$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static O(Ll7/v;)Ll7/v$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/v;->N()Ll7/v$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ll7/v$b;->t(Ll7/v;)Ll7/v$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static synthetic r(Ll7/v;I)I
    .locals 0

    .line 1
    iput p1, p0, Ll7/v;->k:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic s(Ll7/v;I)I
    .locals 0

    .line 1
    iput p1, p0, Ll7/v;->l:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic t(Ll7/v;Ll7/v$c;)Ll7/v$c;
    .locals 0

    .line 1
    iput-object p1, p0, Ll7/v;->m:Ll7/v$c;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic u(Ll7/v;I)I
    .locals 0

    .line 1
    iput p1, p0, Ll7/v;->n:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic v(Ll7/v;I)I
    .locals 0

    .line 1
    iput p1, p0, Ll7/v;->o:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic w(Ll7/v;Ll7/v$d;)Ll7/v$d;
    .locals 0

    .line 1
    iput-object p1, p0, Ll7/v;->p:Ll7/v$d;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic x(Ll7/v;I)I
    .locals 0

    .line 1
    iput p1, p0, Ll7/v;->j:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic y(Ll7/v;)Ls7/d;
    .locals 0

    .line 1
    iget-object p0, p0, Ll7/v;->i:Ls7/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static z()Ll7/v;
    .locals 1

    .line 1
    sget-object v0, Ll7/v;->s:Ll7/v;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public A()I
    .locals 1

    .line 1
    iget v0, p0, Ll7/v;->n:I

    .line 2
    .line 3
    return v0
.end method

.method public B()Ll7/v$c;
    .locals 1

    .line 1
    iget-object v0, p0, Ll7/v;->m:Ll7/v$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public C()I
    .locals 1

    .line 1
    iget v0, p0, Ll7/v;->o:I

    .line 2
    .line 3
    return v0
.end method

.method public D()I
    .locals 1

    .line 1
    iget v0, p0, Ll7/v;->k:I

    .line 2
    .line 3
    return v0
.end method

.method public E()I
    .locals 1

    .line 1
    iget v0, p0, Ll7/v;->l:I

    .line 2
    .line 3
    return v0
.end method

.method public F()Ll7/v$d;
    .locals 1

    .line 1
    iget-object v0, p0, Ll7/v;->p:Ll7/v$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public G()Z
    .locals 2

    .line 1
    iget v0, p0, Ll7/v;->j:I

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public H()Z
    .locals 2

    .line 1
    iget v0, p0, Ll7/v;->j:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public I()Z
    .locals 2

    .line 1
    iget v0, p0, Ll7/v;->j:I

    .line 2
    .line 3
    const/16 v1, 0x10

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public J()Z
    .locals 2

    .line 1
    iget v0, p0, Ll7/v;->j:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    :goto_0
    return v1
.end method

.method public K()Z
    .locals 2

    .line 1
    iget v0, p0, Ll7/v;->j:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public L()Z
    .locals 2

    .line 1
    iget v0, p0, Ll7/v;->j:I

    .line 2
    .line 3
    const/16 v1, 0x20

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public P()Ll7/v$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/v;->N()Ll7/v$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public Q()Ll7/v$b;
    .locals 1

    .line 1
    invoke-static {p0}, Ll7/v;->O(Ll7/v;)Ll7/v$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic b()Ls7/q$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll7/v;->Q()Ll7/v$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c()I
    .locals 4

    .line 1
    iget v0, p0, Ll7/v;->r:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    iget v0, p0, Ll7/v;->j:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    iget v0, p0, Ll7/v;->k:I

    .line 14
    .line 15
    invoke-static {v1, v0}, Ls7/f;->o(II)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v0, 0x0

    .line 21
    :goto_0
    iget v1, p0, Ll7/v;->j:I

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    and-int/2addr v1, v2

    .line 25
    if-ne v1, v2, :cond_2

    .line 26
    .line 27
    iget v1, p0, Ll7/v;->l:I

    .line 28
    .line 29
    invoke-static {v2, v1}, Ls7/f;->o(II)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    add-int/2addr v0, v1

    .line 34
    :cond_2
    iget v1, p0, Ll7/v;->j:I

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    and-int/2addr v1, v2

    .line 38
    if-ne v1, v2, :cond_3

    .line 39
    .line 40
    iget-object v1, p0, Ll7/v;->m:Ll7/v$c;

    .line 41
    .line 42
    invoke-virtual {v1}, Ll7/v$c;->getNumber()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const/4 v3, 0x3

    .line 47
    invoke-static {v3, v1}, Ls7/f;->h(II)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    add-int/2addr v0, v1

    .line 52
    :cond_3
    iget v1, p0, Ll7/v;->j:I

    .line 53
    .line 54
    const/16 v3, 0x8

    .line 55
    .line 56
    and-int/2addr v1, v3

    .line 57
    if-ne v1, v3, :cond_4

    .line 58
    .line 59
    iget v1, p0, Ll7/v;->n:I

    .line 60
    .line 61
    invoke-static {v2, v1}, Ls7/f;->o(II)I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    add-int/2addr v0, v1

    .line 66
    :cond_4
    iget v1, p0, Ll7/v;->j:I

    .line 67
    .line 68
    const/16 v2, 0x10

    .line 69
    .line 70
    and-int/2addr v1, v2

    .line 71
    if-ne v1, v2, :cond_5

    .line 72
    .line 73
    const/4 v1, 0x5

    .line 74
    iget v2, p0, Ll7/v;->o:I

    .line 75
    .line 76
    invoke-static {v1, v2}, Ls7/f;->o(II)I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    add-int/2addr v0, v1

    .line 81
    :cond_5
    iget v1, p0, Ll7/v;->j:I

    .line 82
    .line 83
    const/16 v2, 0x20

    .line 84
    .line 85
    and-int/2addr v1, v2

    .line 86
    if-ne v1, v2, :cond_6

    .line 87
    .line 88
    iget-object v1, p0, Ll7/v;->p:Ll7/v$d;

    .line 89
    .line 90
    invoke-virtual {v1}, Ll7/v$d;->getNumber()I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    const/4 v2, 0x6

    .line 95
    invoke-static {v2, v1}, Ls7/f;->h(II)I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    add-int/2addr v0, v1

    .line 100
    :cond_6
    iget-object v1, p0, Ll7/v;->i:Ls7/d;

    .line 101
    .line 102
    invoke-virtual {v1}, Ls7/d;->size()I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    add-int/2addr v0, v1

    .line 107
    iput v0, p0, Ll7/v;->r:I

    .line 108
    .line 109
    return v0
.end method

.method public bridge synthetic d()Ls7/q$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll7/v;->P()Ll7/v$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public e()Ls7/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ls7/s<",
            "Ll7/v;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ll7/v;->t:Ls7/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(Ls7/f;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Ll7/v;->c()I

    .line 2
    .line 3
    .line 4
    iget v0, p0, Ll7/v;->j:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget v0, p0, Ll7/v;->k:I

    .line 11
    .line 12
    invoke-virtual {p1, v1, v0}, Ls7/f;->a0(II)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget v0, p0, Ll7/v;->j:I

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    and-int/2addr v0, v1

    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    iget v0, p0, Ll7/v;->l:I

    .line 22
    .line 23
    invoke-virtual {p1, v1, v0}, Ls7/f;->a0(II)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget v0, p0, Ll7/v;->j:I

    .line 27
    .line 28
    const/4 v1, 0x4

    .line 29
    and-int/2addr v0, v1

    .line 30
    if-ne v0, v1, :cond_2

    .line 31
    .line 32
    iget-object v0, p0, Ll7/v;->m:Ll7/v$c;

    .line 33
    .line 34
    invoke-virtual {v0}, Ll7/v$c;->getNumber()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/4 v2, 0x3

    .line 39
    invoke-virtual {p1, v2, v0}, Ls7/f;->S(II)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget v0, p0, Ll7/v;->j:I

    .line 43
    .line 44
    const/16 v2, 0x8

    .line 45
    .line 46
    and-int/2addr v0, v2

    .line 47
    if-ne v0, v2, :cond_3

    .line 48
    .line 49
    iget v0, p0, Ll7/v;->n:I

    .line 50
    .line 51
    invoke-virtual {p1, v1, v0}, Ls7/f;->a0(II)V

    .line 52
    .line 53
    .line 54
    :cond_3
    iget v0, p0, Ll7/v;->j:I

    .line 55
    .line 56
    const/16 v1, 0x10

    .line 57
    .line 58
    and-int/2addr v0, v1

    .line 59
    if-ne v0, v1, :cond_4

    .line 60
    .line 61
    const/4 v0, 0x5

    .line 62
    iget v1, p0, Ll7/v;->o:I

    .line 63
    .line 64
    invoke-virtual {p1, v0, v1}, Ls7/f;->a0(II)V

    .line 65
    .line 66
    .line 67
    :cond_4
    iget v0, p0, Ll7/v;->j:I

    .line 68
    .line 69
    const/16 v1, 0x20

    .line 70
    .line 71
    and-int/2addr v0, v1

    .line 72
    if-ne v0, v1, :cond_5

    .line 73
    .line 74
    iget-object v0, p0, Ll7/v;->p:Ll7/v$d;

    .line 75
    .line 76
    invoke-virtual {v0}, Ll7/v$d;->getNumber()I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    const/4 v1, 0x6

    .line 81
    invoke-virtual {p1, v1, v0}, Ls7/f;->S(II)V

    .line 82
    .line 83
    .line 84
    :cond_5
    iget-object v0, p0, Ll7/v;->i:Ls7/d;

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Ls7/f;->i0(Ls7/d;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public final isInitialized()Z
    .locals 2

    .line 1
    iget-byte v0, p0, Ll7/v;->q:B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_1
    iput-byte v1, p0, Ll7/v;->q:B

    .line 12
    .line 13
    return v1
.end method
