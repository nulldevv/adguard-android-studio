.class public final Ld8/p;
.super Lk8/i;
.source "ProtoBuf.java"

# interfaces
.implements Lk8/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld8/p$b;
    }
.end annotation


# static fields
.field public static final m:Ld8/p;

.field public static n:Lk8/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk8/s<",
            "Ld8/p;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final i:Lk8/d;

.field public j:Lk8/o;

.field public k:B

.field public l:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ld8/p$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ld8/p$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ld8/p;->n:Lk8/s;

    .line 7
    .line 8
    new-instance v0, Ld8/p;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Ld8/p;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Ld8/p;->m:Ld8/p;

    .line 15
    .line 16
    invoke-direct {v0}, Ld8/p;->x()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Lk8/e;Lk8/g;)V
    .locals 7

    .line 11
    invoke-direct {p0}, Lk8/i;-><init>()V

    const/4 v0, -0x1

    .line 12
    iput-byte v0, p0, Ld8/p;->k:B

    .line 13
    iput v0, p0, Ld8/p;->l:I

    .line 14
    invoke-direct {p0}, Ld8/p;->x()V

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
    if-nez v3, :cond_5

    .line 17
    :try_start_0
    invoke-virtual {p1}, Lk8/e;->K()I

    move-result v5

    if-eqz v5, :cond_1

    const/16 v6, 0xa

    if-eq v5, v6, :cond_2

    .line 18
    invoke-virtual {p0, p1, v2, p2, v5}, Lk8/i;->o(Lk8/e;Lk8/f;Lk8/g;I)Z

    move-result v5

    if-nez v5, :cond_0

    :cond_1
    move v3, v1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_2

    .line 19
    :cond_2
    invoke-virtual {p1}, Lk8/e;->l()Lk8/d;

    move-result-object v5

    and-int/lit8 v6, v4, 0x1

    if-eq v6, v1, :cond_3

    .line 20
    new-instance v6, Lk8/n;

    invoke-direct {v6}, Lk8/n;-><init>()V

    iput-object v6, p0, Ld8/p;->j:Lk8/o;

    move v4, v1

    .line 21
    :cond_3
    iget-object v6, p0, Ld8/p;->j:Lk8/o;

    invoke-interface {v6, v5}, Lk8/o;->l0(Lk8/d;)V
    :try_end_0
    .catch Lk8/k; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 22
    :goto_1
    :try_start_1
    new-instance p2, Lk8/k;

    .line 23
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lk8/k;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Lk8/k;->i(Lk8/q;)Lk8/k;

    move-result-object p1

    throw p1

    .line 24
    :goto_2
    invoke-virtual {p1, p0}, Lk8/k;->i(Lk8/q;)Lk8/k;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_3
    and-int/lit8 p2, v4, 0x1

    if-ne p2, v1, :cond_4

    .line 25
    iget-object p2, p0, Ld8/p;->j:Lk8/o;

    invoke-interface {p2}, Lk8/o;->n()Lk8/o;

    move-result-object p2

    iput-object p2, p0, Ld8/p;->j:Lk8/o;

    .line 26
    :cond_4
    :try_start_2
    invoke-virtual {v2}, Lk8/f;->I()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 27
    :catch_2
    invoke-virtual {v0}, Lk8/d$b;->v()Lk8/d;

    move-result-object p2

    iput-object p2, p0, Ld8/p;->i:Lk8/d;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Lk8/d$b;->v()Lk8/d;

    move-result-object p2

    iput-object p2, p0, Ld8/p;->i:Lk8/d;

    .line 28
    throw p1

    .line 29
    :goto_4
    invoke-virtual {p0}, Lk8/i;->l()V

    .line 30
    throw p1

    :cond_5
    and-int/lit8 p1, v4, 0x1

    if-ne p1, v1, :cond_6

    .line 31
    iget-object p1, p0, Ld8/p;->j:Lk8/o;

    invoke-interface {p1}, Lk8/o;->n()Lk8/o;

    move-result-object p1

    iput-object p1, p0, Ld8/p;->j:Lk8/o;

    .line 32
    :cond_6
    :try_start_3
    invoke-virtual {v2}, Lk8/f;->I()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 33
    :catch_3
    invoke-virtual {v0}, Lk8/d$b;->v()Lk8/d;

    move-result-object p1

    iput-object p1, p0, Ld8/p;->i:Lk8/d;

    goto :goto_5

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Lk8/d$b;->v()Lk8/d;

    move-result-object p2

    iput-object p2, p0, Ld8/p;->i:Lk8/d;

    .line 34
    throw p1

    .line 35
    :goto_5
    invoke-virtual {p0}, Lk8/i;->l()V

    return-void
.end method

.method public synthetic constructor <init>(Lk8/e;Lk8/g;Ld8/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ld8/p;-><init>(Lk8/e;Lk8/g;)V

    return-void
.end method

.method public constructor <init>(Lk8/i$b;)V
    .locals 1

    .line 3
    invoke-direct {p0, p1}, Lk8/i;-><init>(Lk8/i$b;)V

    const/4 v0, -0x1

    .line 4
    iput-byte v0, p0, Ld8/p;->k:B

    .line 5
    iput v0, p0, Ld8/p;->l:I

    .line 6
    invoke-virtual {p1}, Lk8/i$b;->k()Lk8/d;

    move-result-object p1

    iput-object p1, p0, Ld8/p;->i:Lk8/d;

    return-void
.end method

.method public synthetic constructor <init>(Lk8/i$b;Ld8/a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Ld8/p;-><init>(Lk8/i$b;)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 7
    invoke-direct {p0}, Lk8/i;-><init>()V

    const/4 p1, -0x1

    .line 8
    iput-byte p1, p0, Ld8/p;->k:B

    .line 9
    iput p1, p0, Ld8/p;->l:I

    .line 10
    sget-object p1, Lk8/d;->e:Lk8/d;

    iput-object p1, p0, Ld8/p;->i:Lk8/d;

    return-void
.end method

.method public static synthetic q(Ld8/p;)Lk8/o;
    .locals 0

    .line 1
    iget-object p0, p0, Ld8/p;->j:Lk8/o;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic r(Ld8/p;Lk8/o;)Lk8/o;
    .locals 0

    .line 1
    iput-object p1, p0, Ld8/p;->j:Lk8/o;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic t(Ld8/p;)Lk8/d;
    .locals 0

    .line 1
    iget-object p0, p0, Ld8/p;->i:Lk8/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static u()Ld8/p;
    .locals 1

    .line 1
    sget-object v0, Ld8/p;->m:Ld8/p;

    .line 2
    .line 3
    return-object v0
.end method

.method private x()V
    .locals 1

    .line 1
    sget-object v0, Lk8/n;->i:Lk8/o;

    .line 2
    .line 3
    iput-object v0, p0, Ld8/p;->j:Lk8/o;

    .line 4
    .line 5
    return-void
.end method

.method public static y()Ld8/p$b;
    .locals 1

    .line 1
    invoke-static {}, Ld8/p$b;->n()Ld8/p$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static z(Ld8/p;)Ld8/p$b;
    .locals 1

    .line 1
    invoke-static {}, Ld8/p;->y()Ld8/p$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ld8/p$b;->u(Ld8/p;)Ld8/p$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method


# virtual methods
.method public A()Ld8/p$b;
    .locals 1

    .line 1
    invoke-static {}, Ld8/p;->y()Ld8/p$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public B()Ld8/p$b;
    .locals 1

    .line 1
    invoke-static {p0}, Ld8/p;->z(Ld8/p;)Ld8/p$b;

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
    invoke-virtual {p0}, Ld8/p;->B()Ld8/p$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c()I
    .locals 3

    .line 1
    iget v0, p0, Ld8/p;->l:I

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
    const/4 v0, 0x0

    .line 8
    move v1, v0

    .line 9
    :goto_0
    iget-object v2, p0, Ld8/p;->j:Lk8/o;

    .line 10
    .line 11
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-ge v0, v2, :cond_1

    .line 16
    .line 17
    iget-object v2, p0, Ld8/p;->j:Lk8/o;

    .line 18
    .line 19
    invoke-interface {v2, v0}, Lk8/o;->s0(I)Lk8/d;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-static {v2}, Lk8/f;->e(Lk8/d;)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    add-int/2addr v1, v2

    .line 28
    add-int/lit8 v0, v0, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-virtual {p0}, Ld8/p;->w()Lk8/t;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    add-int/2addr v1, v0

    .line 40
    iget-object v0, p0, Ld8/p;->i:Lk8/d;

    .line 41
    .line 42
    invoke-virtual {v0}, Lk8/d;->size()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    add-int/2addr v1, v0

    .line 47
    iput v1, p0, Ld8/p;->l:I

    .line 48
    .line 49
    return v1
.end method

.method public bridge synthetic d()Lk8/q$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ld8/p;->A()Ld8/p$b;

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
            "Ld8/p;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ld8/p;->n:Lk8/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(Lk8/f;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Ld8/p;->c()I

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :goto_0
    iget-object v1, p0, Ld8/p;->j:Lk8/o;

    .line 6
    .line 7
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-ge v0, v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Ld8/p;->j:Lk8/o;

    .line 14
    .line 15
    invoke-interface {v1, v0}, Lk8/o;->s0(I)Lk8/d;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {p1, v2, v1}, Lk8/f;->O(ILk8/d;)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v0, p0, Ld8/p;->i:Lk8/d;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Lk8/f;->i0(Lk8/d;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final isInitialized()Z
    .locals 2

    .line 1
    iget-byte v0, p0, Ld8/p;->k:B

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
    iput-byte v1, p0, Ld8/p;->k:B

    .line 12
    .line 13
    return v1
.end method

.method public v(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ld8/p;->j:Lk8/o;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/String;

    .line 8
    .line 9
    return-object p1
.end method

.method public w()Lk8/t;
    .locals 1

    .line 1
    iget-object v0, p0, Ld8/p;->j:Lk8/o;

    .line 2
    .line 3
    return-object v0
.end method
