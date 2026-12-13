.class public final Ll7/t;
.super Ls7/i;
.source "ProtoBuf.java"

# interfaces
.implements Ls7/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll7/t$b;
    }
.end annotation


# static fields
.field public static final o:Ll7/t;

.field public static p:Ls7/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls7/s<",
            "Ll7/t;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final i:Ls7/d;

.field public j:I

.field public k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ll7/q;",
            ">;"
        }
    .end annotation
.end field

.field public l:I

.field public m:B

.field public n:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ll7/t$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ll7/t$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ll7/t;->p:Ls7/s;

    .line 7
    .line 8
    new-instance v0, Ll7/t;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Ll7/t;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Ll7/t;->o:Ll7/t;

    .line 15
    .line 16
    invoke-direct {v0}, Ll7/t;->C()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Ls7/e;Ls7/g;)V
    .locals 7

    .line 11
    invoke-direct {p0}, Ls7/i;-><init>()V

    const/4 v0, -0x1

    .line 12
    iput-byte v0, p0, Ll7/t;->m:B

    .line 13
    iput v0, p0, Ll7/t;->n:I

    .line 14
    invoke-direct {p0}, Ll7/t;->C()V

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
    if-nez v3, :cond_6

    .line 17
    :try_start_0
    invoke-virtual {p1}, Ls7/e;->K()I

    move-result v5

    if-eqz v5, :cond_1

    const/16 v6, 0xa

    if-eq v5, v6, :cond_3

    const/16 v6, 0x10

    if-eq v5, v6, :cond_2

    .line 18
    invoke-virtual {p0, p1, v2, p2, v5}, Ls7/i;->p(Ls7/e;Ls7/f;Ls7/g;I)Z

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
    iget v5, p0, Ll7/t;->j:I

    or-int/2addr v5, v1

    iput v5, p0, Ll7/t;->j:I

    .line 20
    invoke-virtual {p1}, Ls7/e;->s()I

    move-result v5

    iput v5, p0, Ll7/t;->l:I

    goto :goto_0

    :cond_3
    and-int/lit8 v5, v4, 0x1

    if-eq v5, v1, :cond_4

    .line 21
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    iput-object v5, p0, Ll7/t;->k:Ljava/util/List;

    move v4, v1

    .line 22
    :cond_4
    iget-object v5, p0, Ll7/t;->k:Ljava/util/List;

    sget-object v6, Ll7/q;->C:Ls7/s;

    invoke-virtual {p1, v6, p2}, Ls7/e;->u(Ls7/s;Ls7/g;)Ls7/q;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ls7/k; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 23
    :goto_1
    :try_start_1
    new-instance p2, Ls7/k;

    .line 24
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ls7/k;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Ls7/k;->i(Ls7/q;)Ls7/k;

    move-result-object p1

    throw p1

    .line 25
    :goto_2
    invoke-virtual {p1, p0}, Ls7/k;->i(Ls7/q;)Ls7/k;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_3
    and-int/lit8 p2, v4, 0x1

    if-ne p2, v1, :cond_5

    .line 26
    iget-object p2, p0, Ll7/t;->k:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, Ll7/t;->k:Ljava/util/List;

    .line 27
    :cond_5
    :try_start_2
    invoke-virtual {v2}, Ls7/f;->I()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 28
    :catch_2
    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p2

    iput-object p2, p0, Ll7/t;->i:Ls7/d;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p2

    iput-object p2, p0, Ll7/t;->i:Ls7/d;

    .line 29
    throw p1

    .line 30
    :goto_4
    invoke-virtual {p0}, Ls7/i;->l()V

    .line 31
    throw p1

    :cond_6
    and-int/lit8 p1, v4, 0x1

    if-ne p1, v1, :cond_7

    .line 32
    iget-object p1, p0, Ll7/t;->k:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Ll7/t;->k:Ljava/util/List;

    .line 33
    :cond_7
    :try_start_3
    invoke-virtual {v2}, Ls7/f;->I()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 34
    :catch_3
    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p1

    iput-object p1, p0, Ll7/t;->i:Ls7/d;

    goto :goto_5

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p2

    iput-object p2, p0, Ll7/t;->i:Ls7/d;

    .line 35
    throw p1

    .line 36
    :goto_5
    invoke-virtual {p0}, Ls7/i;->l()V

    return-void
.end method

.method public synthetic constructor <init>(Ls7/e;Ls7/g;Ll7/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ll7/t;-><init>(Ls7/e;Ls7/g;)V

    return-void
.end method

.method public constructor <init>(Ls7/i$b;)V
    .locals 1

    .line 3
    invoke-direct {p0, p1}, Ls7/i;-><init>(Ls7/i$b;)V

    const/4 v0, -0x1

    .line 4
    iput-byte v0, p0, Ll7/t;->m:B

    .line 5
    iput v0, p0, Ll7/t;->n:I

    .line 6
    invoke-virtual {p1}, Ls7/i$b;->k()Ls7/d;

    move-result-object p1

    iput-object p1, p0, Ll7/t;->i:Ls7/d;

    return-void
.end method

.method public synthetic constructor <init>(Ls7/i$b;Ll7/a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Ll7/t;-><init>(Ls7/i$b;)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 7
    invoke-direct {p0}, Ls7/i;-><init>()V

    const/4 p1, -0x1

    .line 8
    iput-byte p1, p0, Ll7/t;->m:B

    .line 9
    iput p1, p0, Ll7/t;->n:I

    .line 10
    sget-object p1, Ls7/d;->e:Ls7/d;

    iput-object p1, p0, Ll7/t;->i:Ls7/d;

    return-void
.end method

.method private C()V
    .locals 1

    .line 1
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Ll7/t;->k:Ljava/util/List;

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    iput v0, p0, Ll7/t;->l:I

    .line 9
    .line 10
    return-void
.end method

.method public static D()Ll7/t$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/t$b;->n()Ll7/t$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static E(Ll7/t;)Ll7/t$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/t;->D()Ll7/t$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ll7/t$b;->u(Ll7/t;)Ll7/t$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static synthetic r(Ll7/t;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Ll7/t;->k:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic s(Ll7/t;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Ll7/t;->k:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic t(Ll7/t;I)I
    .locals 0

    .line 1
    iput p1, p0, Ll7/t;->l:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic u(Ll7/t;I)I
    .locals 0

    .line 1
    iput p1, p0, Ll7/t;->j:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic v(Ll7/t;)Ls7/d;
    .locals 0

    .line 1
    iget-object p0, p0, Ll7/t;->i:Ls7/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static w()Ll7/t;
    .locals 1

    .line 1
    sget-object v0, Ll7/t;->o:Ll7/t;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public A()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ll7/q;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ll7/t;->k:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public B()Z
    .locals 2

    .line 1
    iget v0, p0, Ll7/t;->j:I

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

.method public F()Ll7/t$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/t;->D()Ll7/t$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public G()Ll7/t$b;
    .locals 1

    .line 1
    invoke-static {p0}, Ll7/t;->E(Ll7/t;)Ll7/t$b;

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
    invoke-virtual {p0}, Ll7/t;->G()Ll7/t$b;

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
    iget v0, p0, Ll7/t;->n:I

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
    iget-object v2, p0, Ll7/t;->k:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x1

    .line 16
    if-ge v0, v2, :cond_1

    .line 17
    .line 18
    iget-object v2, p0, Ll7/t;->k:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Ls7/q;

    .line 25
    .line 26
    invoke-static {v3, v2}, Ls7/f;->s(ILs7/q;)I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    add-int/2addr v1, v2

    .line 31
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget v0, p0, Ll7/t;->j:I

    .line 35
    .line 36
    and-int/2addr v0, v3

    .line 37
    if-ne v0, v3, :cond_2

    .line 38
    .line 39
    const/4 v0, 0x2

    .line 40
    iget v2, p0, Ll7/t;->l:I

    .line 41
    .line 42
    invoke-static {v0, v2}, Ls7/f;->o(II)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    add-int/2addr v1, v0

    .line 47
    :cond_2
    iget-object v0, p0, Ll7/t;->i:Ls7/d;

    .line 48
    .line 49
    invoke-virtual {v0}, Ls7/d;->size()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    add-int/2addr v1, v0

    .line 54
    iput v1, p0, Ll7/t;->n:I

    .line 55
    .line 56
    return v1
.end method

.method public bridge synthetic d()Ls7/q$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll7/t;->F()Ll7/t$b;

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
            "Ll7/t;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ll7/t;->p:Ls7/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(Ls7/f;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Ll7/t;->c()I

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :goto_0
    iget-object v1, p0, Ll7/t;->k:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    if-ge v0, v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Ll7/t;->k:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Ls7/q;

    .line 21
    .line 22
    invoke-virtual {p1, v2, v1}, Ls7/f;->d0(ILs7/q;)V

    .line 23
    .line 24
    .line 25
    add-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget v0, p0, Ll7/t;->j:I

    .line 29
    .line 30
    and-int/2addr v0, v2

    .line 31
    if-ne v0, v2, :cond_1

    .line 32
    .line 33
    const/4 v0, 0x2

    .line 34
    iget v1, p0, Ll7/t;->l:I

    .line 35
    .line 36
    invoke-virtual {p1, v0, v1}, Ls7/f;->a0(II)V

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-object v0, p0, Ll7/t;->i:Ls7/d;

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Ls7/f;->i0(Ls7/d;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final isInitialized()Z
    .locals 4

    .line 1
    iget-byte v0, p0, Ll7/t;->m:B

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
    move v0, v2

    .line 12
    :goto_0
    invoke-virtual {p0}, Ll7/t;->z()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-ge v0, v3, :cond_3

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Ll7/t;->y(I)Ll7/q;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v3}, Ll7/q;->isInitialized()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-nez v3, :cond_2

    .line 27
    .line 28
    iput-byte v2, p0, Ll7/t;->m:B

    .line 29
    .line 30
    return v2

    .line 31
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_3
    iput-byte v1, p0, Ll7/t;->m:B

    .line 35
    .line 36
    return v1
.end method

.method public x()I
    .locals 1

    .line 1
    iget v0, p0, Ll7/t;->l:I

    .line 2
    .line 3
    return v0
.end method

.method public y(I)Ll7/q;
    .locals 1

    .line 1
    iget-object v0, p0, Ll7/t;->k:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ll7/q;

    .line 8
    .line 9
    return-object p1
.end method

.method public z()I
    .locals 1

    .line 1
    iget-object v0, p0, Ll7/t;->k:Ljava/util/List;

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
