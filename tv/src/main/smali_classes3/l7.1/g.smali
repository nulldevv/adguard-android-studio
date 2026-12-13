.class public final Ll7/g;
.super Ls7/i$d;
.source "ProtoBuf.java"

# interfaces
.implements Ls7/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll7/g$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls7/i$d<",
        "Ll7/g;",
        ">;",
        "Ls7/r;"
    }
.end annotation


# static fields
.field public static final o:Ll7/g;

.field public static p:Ls7/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls7/s<",
            "Ll7/g;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final j:Ls7/d;

.field public k:I

.field public l:I

.field public m:B

.field public n:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ll7/g$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ll7/g$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ll7/g;->p:Ls7/s;

    .line 7
    .line 8
    new-instance v0, Ll7/g;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Ll7/g;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Ll7/g;->o:Ll7/g;

    .line 15
    .line 16
    invoke-direct {v0}, Ll7/g;->H()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Ls7/e;Ls7/g;)V
    .locals 6

    .line 11
    invoke-direct {p0}, Ls7/i$d;-><init>()V

    const/4 v0, -0x1

    .line 12
    iput-byte v0, p0, Ll7/g;->m:B

    .line 13
    iput v0, p0, Ll7/g;->n:I

    .line 14
    invoke-direct {p0}, Ll7/g;->H()V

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
    if-nez v3, :cond_3

    .line 17
    :try_start_0
    invoke-virtual {p1}, Ls7/e;->K()I

    move-result v4

    if-eqz v4, :cond_1

    const/16 v5, 0x8

    if-eq v4, v5, :cond_2

    .line 18
    invoke-virtual {p0, p1, v2, p2, v4}, Ls7/i$d;->p(Ls7/e;Ls7/f;Ls7/g;I)Z

    move-result v4

    if-nez v4, :cond_0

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
    iget v4, p0, Ll7/g;->k:I

    or-int/2addr v4, v1

    iput v4, p0, Ll7/g;->k:I

    .line 20
    invoke-virtual {p1}, Ls7/e;->s()I

    move-result v4

    iput v4, p0, Ll7/g;->l:I
    :try_end_0
    .catch Ls7/k; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 21
    :goto_1
    :try_start_1
    new-instance p2, Ls7/k;

    .line 22
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ls7/k;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Ls7/k;->i(Ls7/q;)Ls7/k;

    move-result-object p1

    throw p1

    .line 23
    :goto_2
    invoke-virtual {p1, p0}, Ls7/k;->i(Ls7/q;)Ls7/k;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    :goto_3
    :try_start_2
    invoke-virtual {v2}, Ls7/f;->I()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 25
    :catch_2
    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p2

    iput-object p2, p0, Ll7/g;->j:Ls7/d;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p2

    iput-object p2, p0, Ll7/g;->j:Ls7/d;

    .line 26
    throw p1

    .line 27
    :goto_4
    invoke-virtual {p0}, Ls7/i$d;->l()V

    .line 28
    throw p1

    .line 29
    :cond_3
    :try_start_3
    invoke-virtual {v2}, Ls7/f;->I()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 30
    :catch_3
    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p1

    iput-object p1, p0, Ll7/g;->j:Ls7/d;

    goto :goto_5

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p2

    iput-object p2, p0, Ll7/g;->j:Ls7/d;

    .line 31
    throw p1

    .line 32
    :goto_5
    invoke-virtual {p0}, Ls7/i$d;->l()V

    return-void
.end method

.method public synthetic constructor <init>(Ls7/e;Ls7/g;Ll7/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ll7/g;-><init>(Ls7/e;Ls7/g;)V

    return-void
.end method

.method public constructor <init>(Ls7/i$c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls7/i$c<",
            "Ll7/g;",
            "*>;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1}, Ls7/i$d;-><init>(Ls7/i$c;)V

    const/4 v0, -0x1

    .line 4
    iput-byte v0, p0, Ll7/g;->m:B

    .line 5
    iput v0, p0, Ll7/g;->n:I

    .line 6
    invoke-virtual {p1}, Ls7/i$b;->k()Ls7/d;

    move-result-object p1

    iput-object p1, p0, Ll7/g;->j:Ls7/d;

    return-void
.end method

.method public synthetic constructor <init>(Ls7/i$c;Ll7/a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Ll7/g;-><init>(Ls7/i$c;)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 7
    invoke-direct {p0}, Ls7/i$d;-><init>()V

    const/4 p1, -0x1

    .line 8
    iput-byte p1, p0, Ll7/g;->m:B

    .line 9
    iput p1, p0, Ll7/g;->n:I

    .line 10
    sget-object p1, Ls7/d;->e:Ls7/d;

    iput-object p1, p0, Ll7/g;->j:Ls7/d;

    return-void
.end method

.method public static synthetic A(Ll7/g;I)I
    .locals 0

    .line 1
    iput p1, p0, Ll7/g;->l:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic B(Ll7/g;I)I
    .locals 0

    .line 1
    iput p1, p0, Ll7/g;->k:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic C(Ll7/g;)Ls7/d;
    .locals 0

    .line 1
    iget-object p0, p0, Ll7/g;->j:Ls7/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static D()Ll7/g;
    .locals 1

    .line 1
    sget-object v0, Ll7/g;->o:Ll7/g;

    .line 2
    .line 3
    return-object v0
.end method

.method private H()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Ll7/g;->l:I

    .line 3
    .line 4
    return-void
.end method

.method public static I()Ll7/g$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/g$b;->s()Ll7/g$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static J(Ll7/g;)Ll7/g$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/g;->I()Ll7/g$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ll7/g$b;->y(Ll7/g;)Ll7/g$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method


# virtual methods
.method public E()Ll7/g;
    .locals 1

    .line 1
    sget-object v0, Ll7/g;->o:Ll7/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public F()I
    .locals 1

    .line 1
    iget v0, p0, Ll7/g;->l:I

    .line 2
    .line 3
    return v0
.end method

.method public G()Z
    .locals 2

    .line 1
    iget v0, p0, Ll7/g;->k:I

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

.method public K()Ll7/g$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/g;->I()Ll7/g$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public L()Ll7/g$b;
    .locals 1

    .line 1
    invoke-static {p0}, Ll7/g;->J(Ll7/g;)Ll7/g$b;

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
    invoke-virtual {p0}, Ll7/g;->E()Ll7/g;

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
    invoke-virtual {p0}, Ll7/g;->L()Ll7/g$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c()I
    .locals 2

    .line 1
    iget v0, p0, Ll7/g;->n:I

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
    iget v0, p0, Ll7/g;->k:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    iget v0, p0, Ll7/g;->l:I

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
    invoke-virtual {p0}, Ls7/i$d;->t()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    add-int/2addr v0, v1

    .line 26
    iget-object v1, p0, Ll7/g;->j:Ls7/d;

    .line 27
    .line 28
    invoke-virtual {v1}, Ls7/d;->size()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    add-int/2addr v0, v1

    .line 33
    iput v0, p0, Ll7/g;->n:I

    .line 34
    .line 35
    return v0
.end method

.method public bridge synthetic d()Ls7/q$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll7/g;->K()Ll7/g$b;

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
            "Ll7/g;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ll7/g;->p:Ls7/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(Ls7/f;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Ll7/g;->c()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ls7/i$d;->y()Ls7/i$d$a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget v1, p0, Ll7/g;->k:I

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    and-int/2addr v1, v2

    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    iget v1, p0, Ll7/g;->l:I

    .line 15
    .line 16
    invoke-virtual {p1, v2, v1}, Ls7/f;->a0(II)V

    .line 17
    .line 18
    .line 19
    :cond_0
    const/16 v1, 0xc8

    .line 20
    .line 21
    invoke-virtual {v0, v1, p1}, Ls7/i$d$a;->a(ILs7/f;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Ll7/g;->j:Ls7/d;

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Ls7/f;->i0(Ls7/d;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final isInitialized()Z
    .locals 3

    .line 1
    iget-byte v0, p0, Ll7/g;->m:B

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
    invoke-virtual {p0}, Ls7/i$d;->s()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_2

    .line 16
    .line 17
    iput-byte v2, p0, Ll7/g;->m:B

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iput-byte v1, p0, Ll7/g;->m:B

    .line 21
    .line 22
    return v1
.end method
