.class public final Ld8/m;
.super Lk8/i$d;
.source "ProtoBuf.java"

# interfaces
.implements Lk8/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld8/m$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lk8/i$d<",
        "Ld8/m;",
        ">;",
        "Lk8/r;"
    }
.end annotation


# static fields
.field public static final r:Ld8/m;

.field public static s:Lk8/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk8/s<",
            "Ld8/m;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final j:Lk8/d;

.field public k:I

.field public l:Ld8/p;

.field public m:Ld8/o;

.field public n:Ld8/l;

.field public o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ld8/c;",
            ">;"
        }
    .end annotation
.end field

.field public p:B

.field public q:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ld8/m$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ld8/m$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ld8/m;->s:Lk8/s;

    .line 7
    .line 8
    new-instance v0, Ld8/m;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Ld8/m;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Ld8/m;->r:Ld8/m;

    .line 15
    .line 16
    invoke-direct {v0}, Ld8/m;->S()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Lk8/e;Lk8/g;)V
    .locals 9

    .line 11
    invoke-direct {p0}, Lk8/i$d;-><init>()V

    const/4 v0, -0x1

    .line 12
    iput-byte v0, p0, Ld8/m;->p:B

    .line 13
    iput v0, p0, Ld8/m;->q:I

    .line 14
    invoke-direct {p0}, Ld8/m;->S()V

    .line 15
    invoke-static {}, Lk8/d;->r()Lk8/d$b;

    move-result-object v0

    const/4 v1, 0x1

    .line 16
    invoke-static {v0, v1}, Lk8/f;->J(Ljava/io/OutputStream;I)Lk8/f;

    move-result-object v2

    const/4 v3, 0x0

    move v4, v3

    :cond_0
    :goto_0
    const/16 v5, 0x8

    if-nez v3, :cond_e

    .line 17
    :try_start_0
    invoke-virtual {p1}, Lk8/e;->K()I

    move-result v6

    if-eqz v6, :cond_1

    const/16 v7, 0xa

    const/4 v8, 0x0

    if-eq v6, v7, :cond_a

    const/16 v7, 0x12

    if-eq v6, v7, :cond_7

    const/16 v7, 0x1a

    if-eq v6, v7, :cond_4

    const/16 v7, 0x22

    if-eq v6, v7, :cond_2

    .line 18
    invoke-virtual {p0, p1, v2, p2, v6}, Lk8/i$d;->o(Lk8/e;Lk8/f;Lk8/g;I)Z

    move-result v5

    if-nez v5, :cond_0

    :cond_1
    move v3, v1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    :catch_0
    move-exception p1

    goto/16 :goto_1

    :catch_1
    move-exception p1

    goto/16 :goto_2

    :cond_2
    and-int/lit8 v6, v4, 0x8

    if-eq v6, v5, :cond_3

    .line 19
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    iput-object v6, p0, Ld8/m;->o:Ljava/util/List;

    move v4, v5

    .line 20
    :cond_3
    iget-object v6, p0, Ld8/m;->o:Ljava/util/List;

    sget-object v7, Ld8/c;->S:Lk8/s;

    invoke-virtual {p1, v7, p2}, Lk8/e;->u(Lk8/s;Lk8/g;)Lk8/q;

    move-result-object v7

    invoke-interface {v6, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 21
    :cond_4
    iget v6, p0, Ld8/m;->k:I

    const/4 v7, 0x4

    and-int/2addr v6, v7

    if-ne v6, v7, :cond_5

    .line 22
    iget-object v6, p0, Ld8/m;->n:Ld8/l;

    invoke-virtual {v6}, Ld8/l;->f0()Ld8/l$b;

    move-result-object v8

    .line 23
    :cond_5
    sget-object v6, Ld8/l;->t:Lk8/s;

    invoke-virtual {p1, v6, p2}, Lk8/e;->u(Lk8/s;Lk8/g;)Lk8/q;

    move-result-object v6

    check-cast v6, Ld8/l;

    iput-object v6, p0, Ld8/m;->n:Ld8/l;

    if-eqz v8, :cond_6

    .line 24
    invoke-virtual {v8, v6}, Ld8/l$b;->B(Ld8/l;)Ld8/l$b;

    .line 25
    invoke-virtual {v8}, Ld8/l$b;->u()Ld8/l;

    move-result-object v6

    iput-object v6, p0, Ld8/m;->n:Ld8/l;

    .line 26
    :cond_6
    iget v6, p0, Ld8/m;->k:I

    or-int/2addr v6, v7

    iput v6, p0, Ld8/m;->k:I

    goto :goto_0

    .line 27
    :cond_7
    iget v6, p0, Ld8/m;->k:I

    const/4 v7, 0x2

    and-int/2addr v6, v7

    if-ne v6, v7, :cond_8

    .line 28
    iget-object v6, p0, Ld8/m;->m:Ld8/o;

    invoke-virtual {v6}, Ld8/o;->B()Ld8/o$b;

    move-result-object v8

    .line 29
    :cond_8
    sget-object v6, Ld8/o;->n:Lk8/s;

    invoke-virtual {p1, v6, p2}, Lk8/e;->u(Lk8/s;Lk8/g;)Lk8/q;

    move-result-object v6

    check-cast v6, Ld8/o;

    iput-object v6, p0, Ld8/m;->m:Ld8/o;

    if-eqz v8, :cond_9

    .line 30
    invoke-virtual {v8, v6}, Ld8/o$b;->u(Ld8/o;)Ld8/o$b;

    .line 31
    invoke-virtual {v8}, Ld8/o$b;->p()Ld8/o;

    move-result-object v6

    iput-object v6, p0, Ld8/m;->m:Ld8/o;

    .line 32
    :cond_9
    iget v6, p0, Ld8/m;->k:I

    or-int/2addr v6, v7

    iput v6, p0, Ld8/m;->k:I

    goto/16 :goto_0

    .line 33
    :cond_a
    iget v6, p0, Ld8/m;->k:I

    and-int/2addr v6, v1

    if-ne v6, v1, :cond_b

    .line 34
    iget-object v6, p0, Ld8/m;->l:Ld8/p;

    invoke-virtual {v6}, Ld8/p;->B()Ld8/p$b;

    move-result-object v8

    .line 35
    :cond_b
    sget-object v6, Ld8/p;->n:Lk8/s;

    invoke-virtual {p1, v6, p2}, Lk8/e;->u(Lk8/s;Lk8/g;)Lk8/q;

    move-result-object v6

    check-cast v6, Ld8/p;

    iput-object v6, p0, Ld8/m;->l:Ld8/p;

    if-eqz v8, :cond_c

    .line 36
    invoke-virtual {v8, v6}, Ld8/p$b;->u(Ld8/p;)Ld8/p$b;

    .line 37
    invoke-virtual {v8}, Ld8/p$b;->p()Ld8/p;

    move-result-object v6

    iput-object v6, p0, Ld8/m;->l:Ld8/p;

    .line 38
    :cond_c
    iget v6, p0, Ld8/m;->k:I

    or-int/2addr v6, v1

    iput v6, p0, Ld8/m;->k:I
    :try_end_0
    .catch Lk8/k; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 39
    :goto_1
    :try_start_1
    new-instance p2, Lk8/k;

    .line 40
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lk8/k;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Lk8/k;->i(Lk8/q;)Lk8/k;

    move-result-object p1

    throw p1

    .line 41
    :goto_2
    invoke-virtual {p1, p0}, Lk8/k;->i(Lk8/q;)Lk8/k;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_3
    and-int/lit8 p2, v4, 0x8

    if-ne p2, v5, :cond_d

    .line 42
    iget-object p2, p0, Ld8/m;->o:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, Ld8/m;->o:Ljava/util/List;

    .line 43
    :cond_d
    :try_start_2
    invoke-virtual {v2}, Lk8/f;->I()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 44
    :catch_2
    invoke-virtual {v0}, Lk8/d$b;->v()Lk8/d;

    move-result-object p2

    iput-object p2, p0, Ld8/m;->j:Lk8/d;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Lk8/d$b;->v()Lk8/d;

    move-result-object p2

    iput-object p2, p0, Ld8/m;->j:Lk8/d;

    .line 45
    throw p1

    .line 46
    :goto_4
    invoke-virtual {p0}, Lk8/i$d;->l()V

    .line 47
    throw p1

    :cond_e
    and-int/lit8 p1, v4, 0x8

    if-ne p1, v5, :cond_f

    .line 48
    iget-object p1, p0, Ld8/m;->o:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Ld8/m;->o:Ljava/util/List;

    .line 49
    :cond_f
    :try_start_3
    invoke-virtual {v2}, Lk8/f;->I()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 50
    :catch_3
    invoke-virtual {v0}, Lk8/d$b;->v()Lk8/d;

    move-result-object p1

    iput-object p1, p0, Ld8/m;->j:Lk8/d;

    goto :goto_5

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Lk8/d$b;->v()Lk8/d;

    move-result-object p2

    iput-object p2, p0, Ld8/m;->j:Lk8/d;

    .line 51
    throw p1

    .line 52
    :goto_5
    invoke-virtual {p0}, Lk8/i$d;->l()V

    return-void
.end method

.method public synthetic constructor <init>(Lk8/e;Lk8/g;Ld8/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ld8/m;-><init>(Lk8/e;Lk8/g;)V

    return-void
.end method

.method public constructor <init>(Lk8/i$c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/i$c<",
            "Ld8/m;",
            "*>;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1}, Lk8/i$d;-><init>(Lk8/i$c;)V

    const/4 v0, -0x1

    .line 4
    iput-byte v0, p0, Ld8/m;->p:B

    .line 5
    iput v0, p0, Ld8/m;->q:I

    .line 6
    invoke-virtual {p1}, Lk8/i$b;->k()Lk8/d;

    move-result-object p1

    iput-object p1, p0, Ld8/m;->j:Lk8/d;

    return-void
.end method

.method public synthetic constructor <init>(Lk8/i$c;Ld8/a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Ld8/m;-><init>(Lk8/i$c;)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 7
    invoke-direct {p0}, Lk8/i$d;-><init>()V

    const/4 p1, -0x1

    .line 8
    iput-byte p1, p0, Ld8/m;->p:B

    .line 9
    iput p1, p0, Ld8/m;->q:I

    .line 10
    sget-object p1, Lk8/d;->e:Lk8/d;

    iput-object p1, p0, Ld8/m;->j:Lk8/d;

    return-void
.end method

.method public static synthetic A(Ld8/m;Ld8/p;)Ld8/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ld8/m;->l:Ld8/p;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic B(Ld8/m;Ld8/o;)Ld8/o;
    .locals 0

    .line 1
    iput-object p1, p0, Ld8/m;->m:Ld8/o;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic C(Ld8/m;Ld8/l;)Ld8/l;
    .locals 0

    .line 1
    iput-object p1, p0, Ld8/m;->n:Ld8/l;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic D(Ld8/m;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Ld8/m;->o:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic E(Ld8/m;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Ld8/m;->o:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic F(Ld8/m;I)I
    .locals 0

    .line 1
    iput p1, p0, Ld8/m;->k:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic G(Ld8/m;)Lk8/d;
    .locals 0

    .line 1
    iget-object p0, p0, Ld8/m;->j:Lk8/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static K()Ld8/m;
    .locals 1

    .line 1
    sget-object v0, Ld8/m;->r:Ld8/m;

    .line 2
    .line 3
    return-object v0
.end method

.method private S()V
    .locals 1

    .line 1
    invoke-static {}, Ld8/p;->u()Ld8/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Ld8/m;->l:Ld8/p;

    .line 6
    .line 7
    invoke-static {}, Ld8/o;->u()Ld8/o;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Ld8/m;->m:Ld8/o;

    .line 12
    .line 13
    invoke-static {}, Ld8/l;->K()Ld8/l;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Ld8/m;->n:Ld8/l;

    .line 18
    .line 19
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Ld8/m;->o:Ljava/util/List;

    .line 24
    .line 25
    return-void
.end method

.method public static T()Ld8/m$b;
    .locals 1

    .line 1
    invoke-static {}, Ld8/m$b;->s()Ld8/m$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static U(Ld8/m;)Ld8/m$b;
    .locals 1

    .line 1
    invoke-static {}, Ld8/m;->T()Ld8/m$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ld8/m$b;->z(Ld8/m;)Ld8/m$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static W(Ljava/io/InputStream;Lk8/g;)Ld8/m;
    .locals 1

    .line 1
    sget-object v0, Ld8/m;->s:Lk8/s;

    .line 2
    .line 3
    invoke-interface {v0, p0, p1}, Lk8/s;->c(Ljava/io/InputStream;Lk8/g;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ld8/m;

    .line 8
    .line 9
    return-object p0
.end method


# virtual methods
.method public H(I)Ld8/c;
    .locals 1

    .line 1
    iget-object v0, p0, Ld8/m;->o:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ld8/c;

    .line 8
    .line 9
    return-object p1
.end method

.method public I()I
    .locals 1

    .line 1
    iget-object v0, p0, Ld8/m;->o:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public J()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ld8/c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ld8/m;->o:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public L()Ld8/m;
    .locals 1

    .line 1
    sget-object v0, Ld8/m;->r:Ld8/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public M()Ld8/l;
    .locals 1

    .line 1
    iget-object v0, p0, Ld8/m;->n:Ld8/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public N()Ld8/o;
    .locals 1

    .line 1
    iget-object v0, p0, Ld8/m;->m:Ld8/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public O()Ld8/p;
    .locals 1

    .line 1
    iget-object v0, p0, Ld8/m;->l:Ld8/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public P()Z
    .locals 2

    .line 1
    iget v0, p0, Ld8/m;->k:I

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

.method public Q()Z
    .locals 2

    .line 1
    iget v0, p0, Ld8/m;->k:I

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

.method public R()Z
    .locals 2

    .line 1
    iget v0, p0, Ld8/m;->k:I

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

.method public V()Ld8/m$b;
    .locals 1

    .line 1
    invoke-static {}, Ld8/m;->T()Ld8/m$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public Y()Ld8/m$b;
    .locals 1

    .line 1
    invoke-static {p0}, Ld8/m;->U(Ld8/m;)Ld8/m$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic a()Lk8/q;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ld8/m;->L()Ld8/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic b()Lk8/q$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ld8/m;->Y()Ld8/m$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c()I
    .locals 5

    .line 1
    iget v0, p0, Ld8/m;->q:I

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
    iget v0, p0, Ld8/m;->k:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Ld8/m;->l:Ld8/p;

    .line 15
    .line 16
    invoke-static {v1, v0}, Lk8/f;->s(ILk8/q;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    move v0, v2

    .line 22
    :goto_0
    iget v1, p0, Ld8/m;->k:I

    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    and-int/2addr v1, v3

    .line 26
    if-ne v1, v3, :cond_2

    .line 27
    .line 28
    iget-object v1, p0, Ld8/m;->m:Ld8/o;

    .line 29
    .line 30
    invoke-static {v3, v1}, Lk8/f;->s(ILk8/q;)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    add-int/2addr v0, v1

    .line 35
    :cond_2
    iget v1, p0, Ld8/m;->k:I

    .line 36
    .line 37
    const/4 v3, 0x4

    .line 38
    and-int/2addr v1, v3

    .line 39
    if-ne v1, v3, :cond_3

    .line 40
    .line 41
    const/4 v1, 0x3

    .line 42
    iget-object v4, p0, Ld8/m;->n:Ld8/l;

    .line 43
    .line 44
    invoke-static {v1, v4}, Lk8/f;->s(ILk8/q;)I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    add-int/2addr v0, v1

    .line 49
    :cond_3
    :goto_1
    iget-object v1, p0, Ld8/m;->o:Ljava/util/List;

    .line 50
    .line 51
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-ge v2, v1, :cond_4

    .line 56
    .line 57
    iget-object v1, p0, Ld8/m;->o:Ljava/util/List;

    .line 58
    .line 59
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, Lk8/q;

    .line 64
    .line 65
    invoke-static {v3, v1}, Lk8/f;->s(ILk8/q;)I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    add-int/2addr v0, v1

    .line 70
    add-int/lit8 v2, v2, 0x1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    invoke-virtual {p0}, Lk8/i$d;->t()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    add-int/2addr v0, v1

    .line 78
    iget-object v1, p0, Ld8/m;->j:Lk8/d;

    .line 79
    .line 80
    invoke-virtual {v1}, Lk8/d;->size()I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    add-int/2addr v0, v1

    .line 85
    iput v0, p0, Ld8/m;->q:I

    .line 86
    .line 87
    return v0
.end method

.method public bridge synthetic d()Lk8/q$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ld8/m;->V()Ld8/m$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public e()Lk8/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lk8/s<",
            "Ld8/m;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ld8/m;->s:Lk8/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(Lk8/f;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Ld8/m;->c()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lk8/i$d;->y()Lk8/i$d$a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget v1, p0, Ld8/m;->k:I

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    and-int/2addr v1, v2

    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Ld8/m;->l:Ld8/p;

    .line 15
    .line 16
    invoke-virtual {p1, v2, v1}, Lk8/f;->d0(ILk8/q;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget v1, p0, Ld8/m;->k:I

    .line 20
    .line 21
    const/4 v2, 0x2

    .line 22
    and-int/2addr v1, v2

    .line 23
    if-ne v1, v2, :cond_1

    .line 24
    .line 25
    iget-object v1, p0, Ld8/m;->m:Ld8/o;

    .line 26
    .line 27
    invoke-virtual {p1, v2, v1}, Lk8/f;->d0(ILk8/q;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget v1, p0, Ld8/m;->k:I

    .line 31
    .line 32
    const/4 v2, 0x4

    .line 33
    and-int/2addr v1, v2

    .line 34
    if-ne v1, v2, :cond_2

    .line 35
    .line 36
    const/4 v1, 0x3

    .line 37
    iget-object v3, p0, Ld8/m;->n:Ld8/l;

    .line 38
    .line 39
    invoke-virtual {p1, v1, v3}, Lk8/f;->d0(ILk8/q;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    const/4 v1, 0x0

    .line 43
    :goto_0
    iget-object v3, p0, Ld8/m;->o:Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-ge v1, v3, :cond_3

    .line 50
    .line 51
    iget-object v3, p0, Ld8/m;->o:Ljava/util/List;

    .line 52
    .line 53
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, Lk8/q;

    .line 58
    .line 59
    invoke-virtual {p1, v2, v3}, Lk8/f;->d0(ILk8/q;)V

    .line 60
    .line 61
    .line 62
    add-int/lit8 v1, v1, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    const/16 v1, 0xc8

    .line 66
    .line 67
    invoke-virtual {v0, v1, p1}, Lk8/i$d$a;->a(ILk8/f;)V

    .line 68
    .line 69
    .line 70
    iget-object v0, p0, Ld8/m;->j:Lk8/d;

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Lk8/f;->i0(Lk8/d;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public final isInitialized()Z
    .locals 4

    .line 1
    iget-byte v0, p0, Ld8/m;->p:B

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
    const/4 v2, 0x0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    invoke-virtual {p0}, Ld8/m;->Q()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Ld8/m;->N()Ld8/o;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ld8/o;->isInitialized()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    iput-byte v2, p0, Ld8/m;->p:B

    .line 28
    .line 29
    return v2

    .line 30
    :cond_2
    invoke-virtual {p0}, Ld8/m;->P()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    invoke-virtual {p0}, Ld8/m;->M()Ld8/l;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Ld8/l;->isInitialized()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_3

    .line 45
    .line 46
    iput-byte v2, p0, Ld8/m;->p:B

    .line 47
    .line 48
    return v2

    .line 49
    :cond_3
    move v0, v2

    .line 50
    :goto_0
    invoke-virtual {p0}, Ld8/m;->I()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-ge v0, v3, :cond_5

    .line 55
    .line 56
    invoke-virtual {p0, v0}, Ld8/m;->H(I)Ld8/c;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {v3}, Ld8/c;->isInitialized()Z

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    if-nez v3, :cond_4

    .line 65
    .line 66
    iput-byte v2, p0, Ld8/m;->p:B

    .line 67
    .line 68
    return v2

    .line 69
    :cond_4
    add-int/lit8 v0, v0, 0x1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_5
    invoke-virtual {p0}, Lk8/i$d;->r()Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-nez v0, :cond_6

    .line 77
    .line 78
    iput-byte v2, p0, Ld8/m;->p:B

    .line 79
    .line 80
    return v2

    .line 81
    :cond_6
    iput-byte v1, p0, Ld8/m;->p:B

    .line 82
    .line 83
    return v1
.end method
