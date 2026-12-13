.class public final Ld8/h;
.super Lk8/i;
.source "ProtoBuf.java"

# interfaces
.implements Lk8/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld8/h$b;,
        Ld8/h$c;
    }
.end annotation


# static fields
.field public static final t:Ld8/h;

.field public static u:Lk8/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk8/s<",
            "Ld8/h;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final i:Lk8/d;

.field public j:I

.field public k:I

.field public l:I

.field public m:Ld8/h$c;

.field public n:Ld8/q;

.field public o:I

.field public p:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ld8/h;",
            ">;"
        }
    .end annotation
.end field

.field public q:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ld8/h;",
            ">;"
        }
    .end annotation
.end field

.field public r:B

.field public s:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ld8/h$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ld8/h$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ld8/h;->u:Lk8/s;

    .line 7
    .line 8
    new-instance v0, Ld8/h;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Ld8/h;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Ld8/h;->t:Ld8/h;

    .line 15
    .line 16
    invoke-direct {v0}, Ld8/h;->R()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Lk8/e;Lk8/g;)V
    .locals 11

    .line 11
    invoke-direct {p0}, Lk8/i;-><init>()V

    const/4 v0, -0x1

    .line 12
    iput-byte v0, p0, Ld8/h;->r:B

    .line 13
    iput v0, p0, Ld8/h;->s:I

    .line 14
    invoke-direct {p0}, Ld8/h;->R()V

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
    const/16 v5, 0x20

    const/16 v6, 0x40

    if-nez v3, :cond_10

    .line 17
    :try_start_0
    invoke-virtual {p1}, Lk8/e;->K()I

    move-result v7

    if-eqz v7, :cond_1

    const/16 v8, 0x8

    if-eq v7, v8, :cond_d

    const/16 v9, 0x10

    if-eq v7, v9, :cond_c

    const/16 v10, 0x18

    if-eq v7, v10, :cond_a

    const/16 v10, 0x22

    if-eq v7, v10, :cond_7

    const/16 v8, 0x28

    if-eq v7, v8, :cond_6

    const/16 v8, 0x32

    if-eq v7, v8, :cond_4

    const/16 v8, 0x3a

    if-eq v7, v8, :cond_2

    .line 18
    invoke-virtual {p0, p1, v2, p2, v7}, Lk8/i;->o(Lk8/e;Lk8/f;Lk8/g;I)Z

    move-result v5

    if-nez v5, :cond_0

    :cond_1
    move v3, v1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :catch_0
    move-exception p1

    goto/16 :goto_2

    :catch_1
    move-exception p1

    goto/16 :goto_3

    :cond_2
    and-int/lit8 v7, v4, 0x40

    if-eq v7, v6, :cond_3

    .line 19
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    iput-object v7, p0, Ld8/h;->q:Ljava/util/List;

    or-int/lit8 v4, v4, 0x40

    .line 20
    :cond_3
    iget-object v7, p0, Ld8/h;->q:Ljava/util/List;

    sget-object v8, Ld8/h;->u:Lk8/s;

    invoke-virtual {p1, v8, p2}, Lk8/e;->u(Lk8/s;Lk8/g;)Lk8/q;

    move-result-object v8

    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_4
    and-int/lit8 v7, v4, 0x20

    if-eq v7, v5, :cond_5

    .line 21
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    iput-object v7, p0, Ld8/h;->p:Ljava/util/List;

    or-int/lit8 v4, v4, 0x20

    .line 22
    :cond_5
    iget-object v7, p0, Ld8/h;->p:Ljava/util/List;

    sget-object v8, Ld8/h;->u:Lk8/s;

    invoke-virtual {p1, v8, p2}, Lk8/e;->u(Lk8/s;Lk8/g;)Lk8/q;

    move-result-object v8

    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 23
    :cond_6
    iget v7, p0, Ld8/h;->j:I

    or-int/2addr v7, v9

    iput v7, p0, Ld8/h;->j:I

    .line 24
    invoke-virtual {p1}, Lk8/e;->s()I

    move-result v7

    iput v7, p0, Ld8/h;->o:I

    goto :goto_0

    .line 25
    :cond_7
    iget v7, p0, Ld8/h;->j:I

    and-int/2addr v7, v8

    if-ne v7, v8, :cond_8

    .line 26
    iget-object v7, p0, Ld8/h;->n:Ld8/q;

    invoke-virtual {v7}, Ld8/q;->B0()Ld8/q$c;

    move-result-object v7

    goto :goto_1

    :cond_8
    const/4 v7, 0x0

    .line 27
    :goto_1
    sget-object v9, Ld8/q;->C:Lk8/s;

    invoke-virtual {p1, v9, p2}, Lk8/e;->u(Lk8/s;Lk8/g;)Lk8/q;

    move-result-object v9

    check-cast v9, Ld8/q;

    iput-object v9, p0, Ld8/h;->n:Ld8/q;

    if-eqz v7, :cond_9

    .line 28
    invoke-virtual {v7, v9}, Ld8/q$c;->B(Ld8/q;)Ld8/q$c;

    .line 29
    invoke-virtual {v7}, Ld8/q$c;->u()Ld8/q;

    move-result-object v7

    iput-object v7, p0, Ld8/h;->n:Ld8/q;

    .line 30
    :cond_9
    iget v7, p0, Ld8/h;->j:I

    or-int/2addr v7, v8

    iput v7, p0, Ld8/h;->j:I

    goto/16 :goto_0

    .line 31
    :cond_a
    invoke-virtual {p1}, Lk8/e;->n()I

    move-result v8

    .line 32
    invoke-static {v8}, Ld8/h$c;->valueOf(I)Ld8/h$c;

    move-result-object v9

    if-nez v9, :cond_b

    .line 33
    invoke-virtual {v2, v7}, Lk8/f;->o0(I)V

    .line 34
    invoke-virtual {v2, v8}, Lk8/f;->o0(I)V

    goto/16 :goto_0

    .line 35
    :cond_b
    iget v7, p0, Ld8/h;->j:I

    or-int/lit8 v7, v7, 0x4

    iput v7, p0, Ld8/h;->j:I

    .line 36
    iput-object v9, p0, Ld8/h;->m:Ld8/h$c;

    goto/16 :goto_0

    .line 37
    :cond_c
    iget v7, p0, Ld8/h;->j:I

    or-int/lit8 v7, v7, 0x2

    iput v7, p0, Ld8/h;->j:I

    .line 38
    invoke-virtual {p1}, Lk8/e;->s()I

    move-result v7

    iput v7, p0, Ld8/h;->l:I

    goto/16 :goto_0

    .line 39
    :cond_d
    iget v7, p0, Ld8/h;->j:I

    or-int/2addr v7, v1

    iput v7, p0, Ld8/h;->j:I

    .line 40
    invoke-virtual {p1}, Lk8/e;->s()I

    move-result v7

    iput v7, p0, Ld8/h;->k:I
    :try_end_0
    .catch Lk8/k; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 41
    :goto_2
    :try_start_1
    new-instance p2, Lk8/k;

    .line 42
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lk8/k;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Lk8/k;->i(Lk8/q;)Lk8/k;

    move-result-object p1

    throw p1

    .line 43
    :goto_3
    invoke-virtual {p1, p0}, Lk8/k;->i(Lk8/q;)Lk8/k;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_4
    and-int/lit8 p2, v4, 0x20

    if-ne p2, v5, :cond_e

    .line 44
    iget-object p2, p0, Ld8/h;->p:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, Ld8/h;->p:Ljava/util/List;

    :cond_e
    and-int/lit8 p2, v4, 0x40

    if-ne p2, v6, :cond_f

    .line 45
    iget-object p2, p0, Ld8/h;->q:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, Ld8/h;->q:Ljava/util/List;

    .line 46
    :cond_f
    :try_start_2
    invoke-virtual {v2}, Lk8/f;->I()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 47
    :catch_2
    invoke-virtual {v0}, Lk8/d$b;->v()Lk8/d;

    move-result-object p2

    iput-object p2, p0, Ld8/h;->i:Lk8/d;

    goto :goto_5

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Lk8/d$b;->v()Lk8/d;

    move-result-object p2

    iput-object p2, p0, Ld8/h;->i:Lk8/d;

    .line 48
    throw p1

    .line 49
    :goto_5
    invoke-virtual {p0}, Lk8/i;->l()V

    .line 50
    throw p1

    :cond_10
    and-int/lit8 p1, v4, 0x20

    if-ne p1, v5, :cond_11

    .line 51
    iget-object p1, p0, Ld8/h;->p:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Ld8/h;->p:Ljava/util/List;

    :cond_11
    and-int/lit8 p1, v4, 0x40

    if-ne p1, v6, :cond_12

    .line 52
    iget-object p1, p0, Ld8/h;->q:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Ld8/h;->q:Ljava/util/List;

    .line 53
    :cond_12
    :try_start_3
    invoke-virtual {v2}, Lk8/f;->I()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 54
    :catch_3
    invoke-virtual {v0}, Lk8/d$b;->v()Lk8/d;

    move-result-object p1

    iput-object p1, p0, Ld8/h;->i:Lk8/d;

    goto :goto_6

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Lk8/d$b;->v()Lk8/d;

    move-result-object p2

    iput-object p2, p0, Ld8/h;->i:Lk8/d;

    .line 55
    throw p1

    .line 56
    :goto_6
    invoke-virtual {p0}, Lk8/i;->l()V

    return-void
.end method

.method public synthetic constructor <init>(Lk8/e;Lk8/g;Ld8/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ld8/h;-><init>(Lk8/e;Lk8/g;)V

    return-void
.end method

.method public constructor <init>(Lk8/i$b;)V
    .locals 1

    .line 3
    invoke-direct {p0, p1}, Lk8/i;-><init>(Lk8/i$b;)V

    const/4 v0, -0x1

    .line 4
    iput-byte v0, p0, Ld8/h;->r:B

    .line 5
    iput v0, p0, Ld8/h;->s:I

    .line 6
    invoke-virtual {p1}, Lk8/i$b;->k()Lk8/d;

    move-result-object p1

    iput-object p1, p0, Ld8/h;->i:Lk8/d;

    return-void
.end method

.method public synthetic constructor <init>(Lk8/i$b;Ld8/a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Ld8/h;-><init>(Lk8/i$b;)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 7
    invoke-direct {p0}, Lk8/i;-><init>()V

    const/4 p1, -0x1

    .line 8
    iput-byte p1, p0, Ld8/h;->r:B

    .line 9
    iput p1, p0, Ld8/h;->s:I

    .line 10
    sget-object p1, Lk8/d;->e:Lk8/d;

    iput-object p1, p0, Ld8/h;->i:Lk8/d;

    return-void
.end method

.method public static synthetic A(Ld8/h;I)I
    .locals 0

    .line 1
    iput p1, p0, Ld8/h;->j:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic B(Ld8/h;)Lk8/d;
    .locals 0

    .line 1
    iget-object p0, p0, Ld8/h;->i:Lk8/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static F()Ld8/h;
    .locals 1

    .line 1
    sget-object v0, Ld8/h;->t:Ld8/h;

    .line 2
    .line 3
    return-object v0
.end method

.method private R()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Ld8/h;->k:I

    .line 3
    .line 4
    iput v0, p0, Ld8/h;->l:I

    .line 5
    .line 6
    sget-object v1, Ld8/h$c;->TRUE:Ld8/h$c;

    .line 7
    .line 8
    iput-object v1, p0, Ld8/h;->m:Ld8/h$c;

    .line 9
    .line 10
    invoke-static {}, Ld8/q;->Y()Ld8/q;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iput-object v1, p0, Ld8/h;->n:Ld8/q;

    .line 15
    .line 16
    iput v0, p0, Ld8/h;->o:I

    .line 17
    .line 18
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Ld8/h;->p:Ljava/util/List;

    .line 23
    .line 24
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Ld8/h;->q:Ljava/util/List;

    .line 29
    .line 30
    return-void
.end method

.method public static S()Ld8/h$b;
    .locals 1

    .line 1
    invoke-static {}, Ld8/h$b;->n()Ld8/h$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static T(Ld8/h;)Ld8/h$b;
    .locals 1

    .line 1
    invoke-static {}, Ld8/h;->S()Ld8/h$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ld8/h$b;->v(Ld8/h;)Ld8/h$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static synthetic q(Ld8/h;I)I
    .locals 0

    .line 1
    iput p1, p0, Ld8/h;->k:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic r(Ld8/h;I)I
    .locals 0

    .line 1
    iput p1, p0, Ld8/h;->l:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic t(Ld8/h;Ld8/h$c;)Ld8/h$c;
    .locals 0

    .line 1
    iput-object p1, p0, Ld8/h;->m:Ld8/h$c;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic u(Ld8/h;Ld8/q;)Ld8/q;
    .locals 0

    .line 1
    iput-object p1, p0, Ld8/h;->n:Ld8/q;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic v(Ld8/h;I)I
    .locals 0

    .line 1
    iput p1, p0, Ld8/h;->o:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic w(Ld8/h;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Ld8/h;->p:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x(Ld8/h;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Ld8/h;->p:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic y(Ld8/h;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Ld8/h;->q:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z(Ld8/h;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Ld8/h;->q:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public C(I)Ld8/h;
    .locals 1

    .line 1
    iget-object v0, p0, Ld8/h;->p:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ld8/h;

    .line 8
    .line 9
    return-object p1
.end method

.method public D()I
    .locals 1

    .line 1
    iget-object v0, p0, Ld8/h;->p:Ljava/util/List;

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

.method public E()Ld8/h$c;
    .locals 1

    .line 1
    iget-object v0, p0, Ld8/h;->m:Ld8/h$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public G()I
    .locals 1

    .line 1
    iget v0, p0, Ld8/h;->k:I

    .line 2
    .line 3
    return v0
.end method

.method public H()Ld8/q;
    .locals 1

    .line 1
    iget-object v0, p0, Ld8/h;->n:Ld8/q;

    .line 2
    .line 3
    return-object v0
.end method

.method public I()I
    .locals 1

    .line 1
    iget v0, p0, Ld8/h;->o:I

    .line 2
    .line 3
    return v0
.end method

.method public J(I)Ld8/h;
    .locals 1

    .line 1
    iget-object v0, p0, Ld8/h;->q:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ld8/h;

    .line 8
    .line 9
    return-object p1
.end method

.method public K()I
    .locals 1

    .line 1
    iget-object v0, p0, Ld8/h;->q:Ljava/util/List;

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

.method public L()I
    .locals 1

    .line 1
    iget v0, p0, Ld8/h;->l:I

    .line 2
    .line 3
    return v0
.end method

.method public M()Z
    .locals 2

    .line 1
    iget v0, p0, Ld8/h;->j:I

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

.method public N()Z
    .locals 2

    .line 1
    iget v0, p0, Ld8/h;->j:I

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

.method public O()Z
    .locals 2

    .line 1
    iget v0, p0, Ld8/h;->j:I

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

.method public P()Z
    .locals 2

    .line 1
    iget v0, p0, Ld8/h;->j:I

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

.method public Q()Z
    .locals 2

    .line 1
    iget v0, p0, Ld8/h;->j:I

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

.method public U()Ld8/h$b;
    .locals 1

    .line 1
    invoke-static {}, Ld8/h;->S()Ld8/h$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public V()Ld8/h$b;
    .locals 1

    .line 1
    invoke-static {p0}, Ld8/h;->T(Ld8/h;)Ld8/h$b;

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
    invoke-virtual {p0}, Ld8/h;->V()Ld8/h$b;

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
    iget v0, p0, Ld8/h;->s:I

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
    iget v0, p0, Ld8/h;->j:I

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
    iget v0, p0, Ld8/h;->k:I

    .line 15
    .line 16
    invoke-static {v1, v0}, Lk8/f;->o(II)I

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
    iget v1, p0, Ld8/h;->j:I

    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    and-int/2addr v1, v3

    .line 26
    if-ne v1, v3, :cond_2

    .line 27
    .line 28
    iget v1, p0, Ld8/h;->l:I

    .line 29
    .line 30
    invoke-static {v3, v1}, Lk8/f;->o(II)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    add-int/2addr v0, v1

    .line 35
    :cond_2
    iget v1, p0, Ld8/h;->j:I

    .line 36
    .line 37
    const/4 v3, 0x4

    .line 38
    and-int/2addr v1, v3

    .line 39
    if-ne v1, v3, :cond_3

    .line 40
    .line 41
    iget-object v1, p0, Ld8/h;->m:Ld8/h$c;

    .line 42
    .line 43
    invoke-virtual {v1}, Ld8/h$c;->getNumber()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    const/4 v4, 0x3

    .line 48
    invoke-static {v4, v1}, Lk8/f;->h(II)I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    add-int/2addr v0, v1

    .line 53
    :cond_3
    iget v1, p0, Ld8/h;->j:I

    .line 54
    .line 55
    const/16 v4, 0x8

    .line 56
    .line 57
    and-int/2addr v1, v4

    .line 58
    if-ne v1, v4, :cond_4

    .line 59
    .line 60
    iget-object v1, p0, Ld8/h;->n:Ld8/q;

    .line 61
    .line 62
    invoke-static {v3, v1}, Lk8/f;->s(ILk8/q;)I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    add-int/2addr v0, v1

    .line 67
    :cond_4
    iget v1, p0, Ld8/h;->j:I

    .line 68
    .line 69
    const/16 v3, 0x10

    .line 70
    .line 71
    and-int/2addr v1, v3

    .line 72
    if-ne v1, v3, :cond_5

    .line 73
    .line 74
    const/4 v1, 0x5

    .line 75
    iget v3, p0, Ld8/h;->o:I

    .line 76
    .line 77
    invoke-static {v1, v3}, Lk8/f;->o(II)I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    add-int/2addr v0, v1

    .line 82
    :cond_5
    move v1, v2

    .line 83
    :goto_1
    iget-object v3, p0, Ld8/h;->p:Ljava/util/List;

    .line 84
    .line 85
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-ge v1, v3, :cond_6

    .line 90
    .line 91
    iget-object v3, p0, Ld8/h;->p:Ljava/util/List;

    .line 92
    .line 93
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    check-cast v3, Lk8/q;

    .line 98
    .line 99
    const/4 v4, 0x6

    .line 100
    invoke-static {v4, v3}, Lk8/f;->s(ILk8/q;)I

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    add-int/2addr v0, v3

    .line 105
    add-int/lit8 v1, v1, 0x1

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_6
    :goto_2
    iget-object v1, p0, Ld8/h;->q:Ljava/util/List;

    .line 109
    .line 110
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    if-ge v2, v1, :cond_7

    .line 115
    .line 116
    iget-object v1, p0, Ld8/h;->q:Ljava/util/List;

    .line 117
    .line 118
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    check-cast v1, Lk8/q;

    .line 123
    .line 124
    const/4 v3, 0x7

    .line 125
    invoke-static {v3, v1}, Lk8/f;->s(ILk8/q;)I

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    add-int/2addr v0, v1

    .line 130
    add-int/lit8 v2, v2, 0x1

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_7
    iget-object v1, p0, Ld8/h;->i:Lk8/d;

    .line 134
    .line 135
    invoke-virtual {v1}, Lk8/d;->size()I

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    add-int/2addr v0, v1

    .line 140
    iput v0, p0, Ld8/h;->s:I

    .line 141
    .line 142
    return v0
.end method

.method public bridge synthetic d()Lk8/q$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ld8/h;->U()Ld8/h$b;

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
            "Ld8/h;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ld8/h;->u:Lk8/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(Lk8/f;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Ld8/h;->c()I

    .line 2
    .line 3
    .line 4
    iget v0, p0, Ld8/h;->j:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget v0, p0, Ld8/h;->k:I

    .line 11
    .line 12
    invoke-virtual {p1, v1, v0}, Lk8/f;->a0(II)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget v0, p0, Ld8/h;->j:I

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    and-int/2addr v0, v1

    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    iget v0, p0, Ld8/h;->l:I

    .line 22
    .line 23
    invoke-virtual {p1, v1, v0}, Lk8/f;->a0(II)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget v0, p0, Ld8/h;->j:I

    .line 27
    .line 28
    const/4 v1, 0x4

    .line 29
    and-int/2addr v0, v1

    .line 30
    if-ne v0, v1, :cond_2

    .line 31
    .line 32
    iget-object v0, p0, Ld8/h;->m:Ld8/h$c;

    .line 33
    .line 34
    invoke-virtual {v0}, Ld8/h$c;->getNumber()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/4 v2, 0x3

    .line 39
    invoke-virtual {p1, v2, v0}, Lk8/f;->S(II)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget v0, p0, Ld8/h;->j:I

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
    iget-object v0, p0, Ld8/h;->n:Ld8/q;

    .line 50
    .line 51
    invoke-virtual {p1, v1, v0}, Lk8/f;->d0(ILk8/q;)V

    .line 52
    .line 53
    .line 54
    :cond_3
    iget v0, p0, Ld8/h;->j:I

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
    iget v1, p0, Ld8/h;->o:I

    .line 63
    .line 64
    invoke-virtual {p1, v0, v1}, Lk8/f;->a0(II)V

    .line 65
    .line 66
    .line 67
    :cond_4
    const/4 v0, 0x0

    .line 68
    move v1, v0

    .line 69
    :goto_0
    iget-object v2, p0, Ld8/h;->p:Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-ge v1, v2, :cond_5

    .line 76
    .line 77
    iget-object v2, p0, Ld8/h;->p:Ljava/util/List;

    .line 78
    .line 79
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    check-cast v2, Lk8/q;

    .line 84
    .line 85
    const/4 v3, 0x6

    .line 86
    invoke-virtual {p1, v3, v2}, Lk8/f;->d0(ILk8/q;)V

    .line 87
    .line 88
    .line 89
    add-int/lit8 v1, v1, 0x1

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_5
    :goto_1
    iget-object v1, p0, Ld8/h;->q:Ljava/util/List;

    .line 93
    .line 94
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-ge v0, v1, :cond_6

    .line 99
    .line 100
    iget-object v1, p0, Ld8/h;->q:Ljava/util/List;

    .line 101
    .line 102
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    check-cast v1, Lk8/q;

    .line 107
    .line 108
    const/4 v2, 0x7

    .line 109
    invoke-virtual {p1, v2, v1}, Lk8/f;->d0(ILk8/q;)V

    .line 110
    .line 111
    .line 112
    add-int/lit8 v0, v0, 0x1

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_6
    iget-object v0, p0, Ld8/h;->i:Lk8/d;

    .line 116
    .line 117
    invoke-virtual {p1, v0}, Lk8/f;->i0(Lk8/d;)V

    .line 118
    .line 119
    .line 120
    return-void
.end method

.method public final isInitialized()Z
    .locals 4

    .line 1
    iget-byte v0, p0, Ld8/h;->r:B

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
    invoke-virtual {p0}, Ld8/h;->O()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Ld8/h;->H()Ld8/q;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ld8/q;->isInitialized()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    iput-byte v2, p0, Ld8/h;->r:B

    .line 28
    .line 29
    return v2

    .line 30
    :cond_2
    move v0, v2

    .line 31
    :goto_0
    invoke-virtual {p0}, Ld8/h;->D()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-ge v0, v3, :cond_4

    .line 36
    .line 37
    invoke-virtual {p0, v0}, Ld8/h;->C(I)Ld8/h;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v3}, Ld8/h;->isInitialized()Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-nez v3, :cond_3

    .line 46
    .line 47
    iput-byte v2, p0, Ld8/h;->r:B

    .line 48
    .line 49
    return v2

    .line 50
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_4
    move v0, v2

    .line 54
    :goto_1
    invoke-virtual {p0}, Ld8/h;->K()I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-ge v0, v3, :cond_6

    .line 59
    .line 60
    invoke-virtual {p0, v0}, Ld8/h;->J(I)Ld8/h;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v3}, Ld8/h;->isInitialized()Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-nez v3, :cond_5

    .line 69
    .line 70
    iput-byte v2, p0, Ld8/h;->r:B

    .line 71
    .line 72
    return v2

    .line 73
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_6
    iput-byte v1, p0, Ld8/h;->r:B

    .line 77
    .line 78
    return v1
.end method
