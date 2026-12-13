.class public final Ll7/m;
.super Ls7/i$d;
.source "ProtoBuf.java"

# interfaces
.implements Ls7/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll7/m$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls7/i$d<",
        "Ll7/m;",
        ">;",
        "Ls7/r;"
    }
.end annotation


# static fields
.field public static final r:Ll7/m;

.field public static s:Ls7/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls7/s<",
            "Ll7/m;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final j:Ls7/d;

.field public k:I

.field public l:Ll7/p;

.field public m:Ll7/o;

.field public n:Ll7/l;

.field public o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ll7/c;",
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
    new-instance v0, Ll7/m$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ll7/m$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ll7/m;->s:Ls7/s;

    .line 7
    .line 8
    new-instance v0, Ll7/m;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Ll7/m;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Ll7/m;->r:Ll7/m;

    .line 15
    .line 16
    invoke-direct {v0}, Ll7/m;->S()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Ls7/e;Ls7/g;)V
    .locals 9

    .line 11
    invoke-direct {p0}, Ls7/i$d;-><init>()V

    const/4 v0, -0x1

    .line 12
    iput-byte v0, p0, Ll7/m;->p:B

    .line 13
    iput v0, p0, Ll7/m;->q:I

    .line 14
    invoke-direct {p0}, Ll7/m;->S()V

    .line 15
    invoke-static {}, Ls7/d;->r()Ls7/d$b;

    move-result-object v0

    const/4 v1, 0x1

    .line 16
    invoke-static {v0, v1}, Ls7/f;->J(Ljava/io/OutputStream;I)Ls7/f;

    move-result-object v2

    const/4 v3, 0x0

    move v4, v3

    :cond_0
    :goto_0
    const/16 v5, 0x8

    if-nez v3, :cond_e

    .line 17
    :try_start_0
    invoke-virtual {p1}, Ls7/e;->K()I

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
    invoke-virtual {p0, p1, v2, p2, v6}, Ls7/i$d;->p(Ls7/e;Ls7/f;Ls7/g;I)Z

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

    iput-object v6, p0, Ll7/m;->o:Ljava/util/List;

    move v4, v5

    .line 20
    :cond_3
    iget-object v6, p0, Ll7/m;->o:Ljava/util/List;

    sget-object v7, Ll7/c;->S:Ls7/s;

    invoke-virtual {p1, v7, p2}, Ls7/e;->u(Ls7/s;Ls7/g;)Ls7/q;

    move-result-object v7

    invoke-interface {v6, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 21
    :cond_4
    iget v6, p0, Ll7/m;->k:I

    const/4 v7, 0x4

    and-int/2addr v6, v7

    if-ne v6, v7, :cond_5

    .line 22
    iget-object v6, p0, Ll7/m;->n:Ll7/l;

    invoke-virtual {v6}, Ll7/l;->f0()Ll7/l$b;

    move-result-object v8

    .line 23
    :cond_5
    sget-object v6, Ll7/l;->t:Ls7/s;

    invoke-virtual {p1, v6, p2}, Ls7/e;->u(Ls7/s;Ls7/g;)Ls7/q;

    move-result-object v6

    check-cast v6, Ll7/l;

    iput-object v6, p0, Ll7/m;->n:Ll7/l;

    if-eqz v8, :cond_6

    .line 24
    invoke-virtual {v8, v6}, Ll7/l$b;->B(Ll7/l;)Ll7/l$b;

    .line 25
    invoke-virtual {v8}, Ll7/l$b;->u()Ll7/l;

    move-result-object v6

    iput-object v6, p0, Ll7/m;->n:Ll7/l;

    .line 26
    :cond_6
    iget v6, p0, Ll7/m;->k:I

    or-int/2addr v6, v7

    iput v6, p0, Ll7/m;->k:I

    goto :goto_0

    .line 27
    :cond_7
    iget v6, p0, Ll7/m;->k:I

    const/4 v7, 0x2

    and-int/2addr v6, v7

    if-ne v6, v7, :cond_8

    .line 28
    iget-object v6, p0, Ll7/m;->m:Ll7/o;

    invoke-virtual {v6}, Ll7/o;->B()Ll7/o$b;

    move-result-object v8

    .line 29
    :cond_8
    sget-object v6, Ll7/o;->n:Ls7/s;

    invoke-virtual {p1, v6, p2}, Ls7/e;->u(Ls7/s;Ls7/g;)Ls7/q;

    move-result-object v6

    check-cast v6, Ll7/o;

    iput-object v6, p0, Ll7/m;->m:Ll7/o;

    if-eqz v8, :cond_9

    .line 30
    invoke-virtual {v8, v6}, Ll7/o$b;->u(Ll7/o;)Ll7/o$b;

    .line 31
    invoke-virtual {v8}, Ll7/o$b;->p()Ll7/o;

    move-result-object v6

    iput-object v6, p0, Ll7/m;->m:Ll7/o;

    .line 32
    :cond_9
    iget v6, p0, Ll7/m;->k:I

    or-int/2addr v6, v7

    iput v6, p0, Ll7/m;->k:I

    goto/16 :goto_0

    .line 33
    :cond_a
    iget v6, p0, Ll7/m;->k:I

    and-int/2addr v6, v1

    if-ne v6, v1, :cond_b

    .line 34
    iget-object v6, p0, Ll7/m;->l:Ll7/p;

    invoke-virtual {v6}, Ll7/p;->B()Ll7/p$b;

    move-result-object v8

    .line 35
    :cond_b
    sget-object v6, Ll7/p;->n:Ls7/s;

    invoke-virtual {p1, v6, p2}, Ls7/e;->u(Ls7/s;Ls7/g;)Ls7/q;

    move-result-object v6

    check-cast v6, Ll7/p;

    iput-object v6, p0, Ll7/m;->l:Ll7/p;

    if-eqz v8, :cond_c

    .line 36
    invoke-virtual {v8, v6}, Ll7/p$b;->u(Ll7/p;)Ll7/p$b;

    .line 37
    invoke-virtual {v8}, Ll7/p$b;->p()Ll7/p;

    move-result-object v6

    iput-object v6, p0, Ll7/m;->l:Ll7/p;

    .line 38
    :cond_c
    iget v6, p0, Ll7/m;->k:I

    or-int/2addr v6, v1

    iput v6, p0, Ll7/m;->k:I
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

    :goto_3
    and-int/lit8 p2, v4, 0x8

    if-ne p2, v5, :cond_d

    .line 42
    iget-object p2, p0, Ll7/m;->o:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, Ll7/m;->o:Ljava/util/List;

    .line 43
    :cond_d
    :try_start_2
    invoke-virtual {v2}, Ls7/f;->I()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 44
    :catch_2
    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p2

    iput-object p2, p0, Ll7/m;->j:Ls7/d;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p2

    iput-object p2, p0, Ll7/m;->j:Ls7/d;

    .line 45
    throw p1

    .line 46
    :goto_4
    invoke-virtual {p0}, Ls7/i$d;->l()V

    .line 47
    throw p1

    :cond_e
    and-int/lit8 p1, v4, 0x8

    if-ne p1, v5, :cond_f

    .line 48
    iget-object p1, p0, Ll7/m;->o:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Ll7/m;->o:Ljava/util/List;

    .line 49
    :cond_f
    :try_start_3
    invoke-virtual {v2}, Ls7/f;->I()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 50
    :catch_3
    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p1

    iput-object p1, p0, Ll7/m;->j:Ls7/d;

    goto :goto_5

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p2

    iput-object p2, p0, Ll7/m;->j:Ls7/d;

    .line 51
    throw p1

    .line 52
    :goto_5
    invoke-virtual {p0}, Ls7/i$d;->l()V

    return-void
.end method

.method public synthetic constructor <init>(Ls7/e;Ls7/g;Ll7/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ll7/m;-><init>(Ls7/e;Ls7/g;)V

    return-void
.end method

.method public constructor <init>(Ls7/i$c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls7/i$c<",
            "Ll7/m;",
            "*>;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1}, Ls7/i$d;-><init>(Ls7/i$c;)V

    const/4 v0, -0x1

    .line 4
    iput-byte v0, p0, Ll7/m;->p:B

    .line 5
    iput v0, p0, Ll7/m;->q:I

    .line 6
    invoke-virtual {p1}, Ls7/i$b;->k()Ls7/d;

    move-result-object p1

    iput-object p1, p0, Ll7/m;->j:Ls7/d;

    return-void
.end method

.method public synthetic constructor <init>(Ls7/i$c;Ll7/a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Ll7/m;-><init>(Ls7/i$c;)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 7
    invoke-direct {p0}, Ls7/i$d;-><init>()V

    const/4 p1, -0x1

    .line 8
    iput-byte p1, p0, Ll7/m;->p:B

    .line 9
    iput p1, p0, Ll7/m;->q:I

    .line 10
    sget-object p1, Ls7/d;->e:Ls7/d;

    iput-object p1, p0, Ll7/m;->j:Ls7/d;

    return-void
.end method

.method public static synthetic A(Ll7/m;Ll7/p;)Ll7/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ll7/m;->l:Ll7/p;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic B(Ll7/m;Ll7/o;)Ll7/o;
    .locals 0

    .line 1
    iput-object p1, p0, Ll7/m;->m:Ll7/o;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic C(Ll7/m;Ll7/l;)Ll7/l;
    .locals 0

    .line 1
    iput-object p1, p0, Ll7/m;->n:Ll7/l;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic D(Ll7/m;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Ll7/m;->o:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic E(Ll7/m;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Ll7/m;->o:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic F(Ll7/m;I)I
    .locals 0

    .line 1
    iput p1, p0, Ll7/m;->k:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic G(Ll7/m;)Ls7/d;
    .locals 0

    .line 1
    iget-object p0, p0, Ll7/m;->j:Ls7/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static K()Ll7/m;
    .locals 1

    .line 1
    sget-object v0, Ll7/m;->r:Ll7/m;

    .line 2
    .line 3
    return-object v0
.end method

.method private S()V
    .locals 1

    .line 1
    invoke-static {}, Ll7/p;->u()Ll7/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Ll7/m;->l:Ll7/p;

    .line 6
    .line 7
    invoke-static {}, Ll7/o;->u()Ll7/o;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Ll7/m;->m:Ll7/o;

    .line 12
    .line 13
    invoke-static {}, Ll7/l;->K()Ll7/l;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Ll7/m;->n:Ll7/l;

    .line 18
    .line 19
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Ll7/m;->o:Ljava/util/List;

    .line 24
    .line 25
    return-void
.end method

.method public static T()Ll7/m$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/m$b;->s()Ll7/m$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static U(Ll7/m;)Ll7/m$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/m;->T()Ll7/m$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ll7/m$b;->z(Ll7/m;)Ll7/m$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static X(Ljava/io/InputStream;Ls7/g;)Ll7/m;
    .locals 1

    .line 1
    sget-object v0, Ll7/m;->s:Ls7/s;

    .line 2
    .line 3
    invoke-interface {v0, p0, p1}, Ls7/s;->a(Ljava/io/InputStream;Ls7/g;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ll7/m;

    .line 8
    .line 9
    return-object p0
.end method


# virtual methods
.method public H(I)Ll7/c;
    .locals 1

    .line 1
    iget-object v0, p0, Ll7/m;->o:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ll7/c;

    .line 8
    .line 9
    return-object p1
.end method

.method public I()I
    .locals 1

    .line 1
    iget-object v0, p0, Ll7/m;->o:Ljava/util/List;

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
            "Ll7/c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ll7/m;->o:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public L()Ll7/m;
    .locals 1

    .line 1
    sget-object v0, Ll7/m;->r:Ll7/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public M()Ll7/l;
    .locals 1

    .line 1
    iget-object v0, p0, Ll7/m;->n:Ll7/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public N()Ll7/o;
    .locals 1

    .line 1
    iget-object v0, p0, Ll7/m;->m:Ll7/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public O()Ll7/p;
    .locals 1

    .line 1
    iget-object v0, p0, Ll7/m;->l:Ll7/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public P()Z
    .locals 2

    .line 1
    iget v0, p0, Ll7/m;->k:I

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
    iget v0, p0, Ll7/m;->k:I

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
    iget v0, p0, Ll7/m;->k:I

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

.method public V()Ll7/m$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/m;->T()Ll7/m$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public Y()Ll7/m$b;
    .locals 1

    .line 1
    invoke-static {p0}, Ll7/m;->U(Ll7/m;)Ll7/m$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic a()Ls7/q;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll7/m;->L()Ll7/m;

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
    invoke-virtual {p0}, Ll7/m;->Y()Ll7/m$b;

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
    iget v0, p0, Ll7/m;->q:I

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
    iget v0, p0, Ll7/m;->k:I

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
    iget-object v0, p0, Ll7/m;->l:Ll7/p;

    .line 15
    .line 16
    invoke-static {v1, v0}, Ls7/f;->s(ILs7/q;)I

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
    iget v1, p0, Ll7/m;->k:I

    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    and-int/2addr v1, v3

    .line 26
    if-ne v1, v3, :cond_2

    .line 27
    .line 28
    iget-object v1, p0, Ll7/m;->m:Ll7/o;

    .line 29
    .line 30
    invoke-static {v3, v1}, Ls7/f;->s(ILs7/q;)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    add-int/2addr v0, v1

    .line 35
    :cond_2
    iget v1, p0, Ll7/m;->k:I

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
    iget-object v4, p0, Ll7/m;->n:Ll7/l;

    .line 43
    .line 44
    invoke-static {v1, v4}, Ls7/f;->s(ILs7/q;)I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    add-int/2addr v0, v1

    .line 49
    :cond_3
    :goto_1
    iget-object v1, p0, Ll7/m;->o:Ljava/util/List;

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
    iget-object v1, p0, Ll7/m;->o:Ljava/util/List;

    .line 58
    .line 59
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, Ls7/q;

    .line 64
    .line 65
    invoke-static {v3, v1}, Ls7/f;->s(ILs7/q;)I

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
    invoke-virtual {p0}, Ls7/i$d;->t()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    add-int/2addr v0, v1

    .line 78
    iget-object v1, p0, Ll7/m;->j:Ls7/d;

    .line 79
    .line 80
    invoke-virtual {v1}, Ls7/d;->size()I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    add-int/2addr v0, v1

    .line 85
    iput v0, p0, Ll7/m;->q:I

    .line 86
    .line 87
    return v0
.end method

.method public bridge synthetic d()Ls7/q$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll7/m;->V()Ll7/m$b;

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
            "Ll7/m;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ll7/m;->s:Ls7/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(Ls7/f;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Ll7/m;->c()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ls7/i$d;->y()Ls7/i$d$a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget v1, p0, Ll7/m;->k:I

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    and-int/2addr v1, v2

    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Ll7/m;->l:Ll7/p;

    .line 15
    .line 16
    invoke-virtual {p1, v2, v1}, Ls7/f;->d0(ILs7/q;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget v1, p0, Ll7/m;->k:I

    .line 20
    .line 21
    const/4 v2, 0x2

    .line 22
    and-int/2addr v1, v2

    .line 23
    if-ne v1, v2, :cond_1

    .line 24
    .line 25
    iget-object v1, p0, Ll7/m;->m:Ll7/o;

    .line 26
    .line 27
    invoke-virtual {p1, v2, v1}, Ls7/f;->d0(ILs7/q;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget v1, p0, Ll7/m;->k:I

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
    iget-object v3, p0, Ll7/m;->n:Ll7/l;

    .line 38
    .line 39
    invoke-virtual {p1, v1, v3}, Ls7/f;->d0(ILs7/q;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    const/4 v1, 0x0

    .line 43
    :goto_0
    iget-object v3, p0, Ll7/m;->o:Ljava/util/List;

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
    iget-object v3, p0, Ll7/m;->o:Ljava/util/List;

    .line 52
    .line 53
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, Ls7/q;

    .line 58
    .line 59
    invoke-virtual {p1, v2, v3}, Ls7/f;->d0(ILs7/q;)V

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
    invoke-virtual {v0, v1, p1}, Ls7/i$d$a;->a(ILs7/f;)V

    .line 68
    .line 69
    .line 70
    iget-object v0, p0, Ll7/m;->j:Ls7/d;

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Ls7/f;->i0(Ls7/d;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public final isInitialized()Z
    .locals 4

    .line 1
    iget-byte v0, p0, Ll7/m;->p:B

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
    invoke-virtual {p0}, Ll7/m;->Q()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Ll7/m;->N()Ll7/o;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ll7/o;->isInitialized()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    iput-byte v2, p0, Ll7/m;->p:B

    .line 28
    .line 29
    return v2

    .line 30
    :cond_2
    invoke-virtual {p0}, Ll7/m;->P()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    invoke-virtual {p0}, Ll7/m;->M()Ll7/l;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Ll7/l;->isInitialized()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_3

    .line 45
    .line 46
    iput-byte v2, p0, Ll7/m;->p:B

    .line 47
    .line 48
    return v2

    .line 49
    :cond_3
    move v0, v2

    .line 50
    :goto_0
    invoke-virtual {p0}, Ll7/m;->I()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-ge v0, v3, :cond_5

    .line 55
    .line 56
    invoke-virtual {p0, v0}, Ll7/m;->H(I)Ll7/c;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {v3}, Ll7/c;->isInitialized()Z

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    if-nez v3, :cond_4

    .line 65
    .line 66
    iput-byte v2, p0, Ll7/m;->p:B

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
    invoke-virtual {p0}, Ls7/i$d;->s()Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-nez v0, :cond_6

    .line 77
    .line 78
    iput-byte v2, p0, Ll7/m;->p:B

    .line 79
    .line 80
    return v2

    .line 81
    :cond_6
    iput-byte v1, p0, Ll7/m;->p:B

    .line 82
    .line 83
    return v1
.end method
