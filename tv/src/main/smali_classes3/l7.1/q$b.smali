.class public final Ll7/q$b;
.super Ls7/i;
.source "ProtoBuf.java"

# interfaces
.implements Ls7/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll7/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll7/q$b$b;,
        Ll7/q$b$c;
    }
.end annotation


# static fields
.field public static final p:Ll7/q$b;

.field public static q:Ls7/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls7/s<",
            "Ll7/q$b;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final i:Ls7/d;

.field public j:I

.field public k:Ll7/q$b$c;

.field public l:Ll7/q;

.field public m:I

.field public n:B

.field public o:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ll7/q$b$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ll7/q$b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ll7/q$b;->q:Ls7/s;

    .line 7
    .line 8
    new-instance v0, Ll7/q$b;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Ll7/q$b;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Ll7/q$b;->p:Ll7/q$b;

    .line 15
    .line 16
    invoke-direct {v0}, Ll7/q$b;->D()V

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
    iput-byte v0, p0, Ll7/q$b;->n:B

    .line 13
    iput v0, p0, Ll7/q$b;->o:I

    .line 14
    invoke-direct {p0}, Ll7/q$b;->D()V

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
    if-nez v3, :cond_8

    .line 17
    :try_start_0
    invoke-virtual {p1}, Ls7/e;->K()I

    move-result v4

    if-eqz v4, :cond_1

    const/16 v5, 0x8

    if-eq v4, v5, :cond_6

    const/16 v5, 0x12

    if-eq v4, v5, :cond_3

    const/16 v5, 0x18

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

    goto :goto_4

    :catch_0
    move-exception p1

    goto :goto_2

    :catch_1
    move-exception p1

    goto :goto_3

    .line 19
    :cond_2
    iget v4, p0, Ll7/q$b;->j:I

    or-int/lit8 v4, v4, 0x4

    iput v4, p0, Ll7/q$b;->j:I

    .line 20
    invoke-virtual {p1}, Ls7/e;->s()I

    move-result v4

    iput v4, p0, Ll7/q$b;->m:I

    goto :goto_0

    .line 21
    :cond_3
    iget v4, p0, Ll7/q$b;->j:I

    const/4 v5, 0x2

    and-int/2addr v4, v5

    if-ne v4, v5, :cond_4

    .line 22
    iget-object v4, p0, Ll7/q$b;->l:Ll7/q;

    invoke-virtual {v4}, Ll7/q;->B0()Ll7/q$c;

    move-result-object v4

    goto :goto_1

    :cond_4
    const/4 v4, 0x0

    .line 23
    :goto_1
    sget-object v6, Ll7/q;->C:Ls7/s;

    invoke-virtual {p1, v6, p2}, Ls7/e;->u(Ls7/s;Ls7/g;)Ls7/q;

    move-result-object v6

    check-cast v6, Ll7/q;

    iput-object v6, p0, Ll7/q$b;->l:Ll7/q;

    if-eqz v4, :cond_5

    .line 24
    invoke-virtual {v4, v6}, Ll7/q$c;->B(Ll7/q;)Ll7/q$c;

    .line 25
    invoke-virtual {v4}, Ll7/q$c;->u()Ll7/q;

    move-result-object v4

    iput-object v4, p0, Ll7/q$b;->l:Ll7/q;

    .line 26
    :cond_5
    iget v4, p0, Ll7/q$b;->j:I

    or-int/2addr v4, v5

    iput v4, p0, Ll7/q$b;->j:I

    goto :goto_0

    .line 27
    :cond_6
    invoke-virtual {p1}, Ls7/e;->n()I

    move-result v5

    .line 28
    invoke-static {v5}, Ll7/q$b$c;->valueOf(I)Ll7/q$b$c;

    move-result-object v6

    if-nez v6, :cond_7

    .line 29
    invoke-virtual {v2, v4}, Ls7/f;->o0(I)V

    .line 30
    invoke-virtual {v2, v5}, Ls7/f;->o0(I)V

    goto :goto_0

    .line 31
    :cond_7
    iget v4, p0, Ll7/q$b;->j:I

    or-int/2addr v4, v1

    iput v4, p0, Ll7/q$b;->j:I

    .line 32
    iput-object v6, p0, Ll7/q$b;->k:Ll7/q$b$c;
    :try_end_0
    .catch Ls7/k; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 33
    :goto_2
    :try_start_1
    new-instance p2, Ls7/k;

    .line 34
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ls7/k;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Ls7/k;->i(Ls7/q;)Ls7/k;

    move-result-object p1

    throw p1

    .line 35
    :goto_3
    invoke-virtual {p1, p0}, Ls7/k;->i(Ls7/q;)Ls7/k;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    :goto_4
    :try_start_2
    invoke-virtual {v2}, Ls7/f;->I()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 37
    :catch_2
    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p2

    iput-object p2, p0, Ll7/q$b;->i:Ls7/d;

    goto :goto_5

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p2

    iput-object p2, p0, Ll7/q$b;->i:Ls7/d;

    .line 38
    throw p1

    .line 39
    :goto_5
    invoke-virtual {p0}, Ls7/i;->l()V

    .line 40
    throw p1

    .line 41
    :cond_8
    :try_start_3
    invoke-virtual {v2}, Ls7/f;->I()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 42
    :catch_3
    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p1

    iput-object p1, p0, Ll7/q$b;->i:Ls7/d;

    goto :goto_6

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p2

    iput-object p2, p0, Ll7/q$b;->i:Ls7/d;

    .line 43
    throw p1

    .line 44
    :goto_6
    invoke-virtual {p0}, Ls7/i;->l()V

    return-void
.end method

.method public synthetic constructor <init>(Ls7/e;Ls7/g;Ll7/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ll7/q$b;-><init>(Ls7/e;Ls7/g;)V

    return-void
.end method

.method public constructor <init>(Ls7/i$b;)V
    .locals 1

    .line 3
    invoke-direct {p0, p1}, Ls7/i;-><init>(Ls7/i$b;)V

    const/4 v0, -0x1

    .line 4
    iput-byte v0, p0, Ll7/q$b;->n:B

    .line 5
    iput v0, p0, Ll7/q$b;->o:I

    .line 6
    invoke-virtual {p1}, Ls7/i$b;->k()Ls7/d;

    move-result-object p1

    iput-object p1, p0, Ll7/q$b;->i:Ls7/d;

    return-void
.end method

.method public synthetic constructor <init>(Ls7/i$b;Ll7/a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Ll7/q$b;-><init>(Ls7/i$b;)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 7
    invoke-direct {p0}, Ls7/i;-><init>()V

    const/4 p1, -0x1

    .line 8
    iput-byte p1, p0, Ll7/q$b;->n:B

    .line 9
    iput p1, p0, Ll7/q$b;->o:I

    .line 10
    sget-object p1, Ls7/d;->e:Ls7/d;

    iput-object p1, p0, Ll7/q$b;->i:Ls7/d;

    return-void
.end method

.method private D()V
    .locals 1

    .line 1
    sget-object v0, Ll7/q$b$c;->INV:Ll7/q$b$c;

    .line 2
    .line 3
    iput-object v0, p0, Ll7/q$b;->k:Ll7/q$b$c;

    .line 4
    .line 5
    invoke-static {}, Ll7/q;->Y()Ll7/q;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Ll7/q$b;->l:Ll7/q;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Ll7/q$b;->m:I

    .line 13
    .line 14
    return-void
.end method

.method public static E()Ll7/q$b$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/q$b$b;->n()Ll7/q$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static F(Ll7/q$b;)Ll7/q$b$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/q$b;->E()Ll7/q$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ll7/q$b$b;->t(Ll7/q$b;)Ll7/q$b$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static synthetic r(Ll7/q$b;Ll7/q$b$c;)Ll7/q$b$c;
    .locals 0

    .line 1
    iput-object p1, p0, Ll7/q$b;->k:Ll7/q$b$c;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic s(Ll7/q$b;Ll7/q;)Ll7/q;
    .locals 0

    .line 1
    iput-object p1, p0, Ll7/q$b;->l:Ll7/q;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic t(Ll7/q$b;I)I
    .locals 0

    .line 1
    iput p1, p0, Ll7/q$b;->m:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic u(Ll7/q$b;I)I
    .locals 0

    .line 1
    iput p1, p0, Ll7/q$b;->j:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic v(Ll7/q$b;)Ls7/d;
    .locals 0

    .line 1
    iget-object p0, p0, Ll7/q$b;->i:Ls7/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static w()Ll7/q$b;
    .locals 1

    .line 1
    sget-object v0, Ll7/q$b;->p:Ll7/q$b;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public A()Z
    .locals 2

    .line 1
    iget v0, p0, Ll7/q$b;->j:I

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

.method public B()Z
    .locals 2

    .line 1
    iget v0, p0, Ll7/q$b;->j:I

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

.method public C()Z
    .locals 2

    .line 1
    iget v0, p0, Ll7/q$b;->j:I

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

.method public G()Ll7/q$b$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/q$b;->E()Ll7/q$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public H()Ll7/q$b$b;
    .locals 1

    .line 1
    invoke-static {p0}, Ll7/q$b;->F(Ll7/q$b;)Ll7/q$b$b;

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
    invoke-virtual {p0}, Ll7/q$b;->H()Ll7/q$b$b;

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
    iget v0, p0, Ll7/q$b;->o:I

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
    iget v0, p0, Ll7/q$b;->j:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Ll7/q$b;->k:Ll7/q$b$c;

    .line 14
    .line 15
    invoke-virtual {v0}, Ll7/q$b$c;->getNumber()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-static {v1, v0}, Ls7/f;->h(II)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v0, 0x0

    .line 25
    :goto_0
    iget v1, p0, Ll7/q$b;->j:I

    .line 26
    .line 27
    const/4 v2, 0x2

    .line 28
    and-int/2addr v1, v2

    .line 29
    if-ne v1, v2, :cond_2

    .line 30
    .line 31
    iget-object v1, p0, Ll7/q$b;->l:Ll7/q;

    .line 32
    .line 33
    invoke-static {v2, v1}, Ls7/f;->s(ILs7/q;)I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    add-int/2addr v0, v1

    .line 38
    :cond_2
    iget v1, p0, Ll7/q$b;->j:I

    .line 39
    .line 40
    const/4 v2, 0x4

    .line 41
    and-int/2addr v1, v2

    .line 42
    if-ne v1, v2, :cond_3

    .line 43
    .line 44
    const/4 v1, 0x3

    .line 45
    iget v2, p0, Ll7/q$b;->m:I

    .line 46
    .line 47
    invoke-static {v1, v2}, Ls7/f;->o(II)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    add-int/2addr v0, v1

    .line 52
    :cond_3
    iget-object v1, p0, Ll7/q$b;->i:Ls7/d;

    .line 53
    .line 54
    invoke-virtual {v1}, Ls7/d;->size()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    add-int/2addr v0, v1

    .line 59
    iput v0, p0, Ll7/q$b;->o:I

    .line 60
    .line 61
    return v0
.end method

.method public bridge synthetic d()Ls7/q$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll7/q$b;->G()Ll7/q$b$b;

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
            "Ll7/q$b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ll7/q$b;->q:Ls7/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(Ls7/f;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Ll7/q$b;->c()I

    .line 2
    .line 3
    .line 4
    iget v0, p0, Ll7/q$b;->j:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Ll7/q$b;->k:Ll7/q$b$c;

    .line 11
    .line 12
    invoke-virtual {v0}, Ll7/q$b$c;->getNumber()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p1, v1, v0}, Ls7/f;->S(II)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget v0, p0, Ll7/q$b;->j:I

    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    and-int/2addr v0, v1

    .line 23
    if-ne v0, v1, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, Ll7/q$b;->l:Ll7/q;

    .line 26
    .line 27
    invoke-virtual {p1, v1, v0}, Ls7/f;->d0(ILs7/q;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget v0, p0, Ll7/q$b;->j:I

    .line 31
    .line 32
    const/4 v1, 0x4

    .line 33
    and-int/2addr v0, v1

    .line 34
    if-ne v0, v1, :cond_2

    .line 35
    .line 36
    const/4 v0, 0x3

    .line 37
    iget v1, p0, Ll7/q$b;->m:I

    .line 38
    .line 39
    invoke-virtual {p1, v0, v1}, Ls7/f;->a0(II)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget-object v0, p0, Ll7/q$b;->i:Ls7/d;

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Ls7/f;->i0(Ls7/d;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final isInitialized()Z
    .locals 3

    .line 1
    iget-byte v0, p0, Ll7/q$b;->n:B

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
    invoke-virtual {p0}, Ll7/q$b;->B()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Ll7/q$b;->y()Ll7/q;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ll7/q;->isInitialized()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    iput-byte v2, p0, Ll7/q$b;->n:B

    .line 28
    .line 29
    return v2

    .line 30
    :cond_2
    iput-byte v1, p0, Ll7/q$b;->n:B

    .line 31
    .line 32
    return v1
.end method

.method public x()Ll7/q$b$c;
    .locals 1

    .line 1
    iget-object v0, p0, Ll7/q$b;->k:Ll7/q$b$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public y()Ll7/q;
    .locals 1

    .line 1
    iget-object v0, p0, Ll7/q$b;->l:Ll7/q;

    .line 2
    .line 3
    return-object v0
.end method

.method public z()I
    .locals 1

    .line 1
    iget v0, p0, Ll7/q$b;->m:I

    .line 2
    .line 3
    return v0
.end method
