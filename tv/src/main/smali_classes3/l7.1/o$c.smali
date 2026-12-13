.class public final Ll7/o$c;
.super Ls7/i;
.source "ProtoBuf.java"

# interfaces
.implements Ls7/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll7/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll7/o$c$b;,
        Ll7/o$c$c;
    }
.end annotation


# static fields
.field public static final p:Ll7/o$c;

.field public static q:Ls7/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls7/s<",
            "Ll7/o$c;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final i:Ls7/d;

.field public j:I

.field public k:I

.field public l:I

.field public m:Ll7/o$c$c;

.field public n:B

.field public o:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ll7/o$c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ll7/o$c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ll7/o$c;->q:Ls7/s;

    .line 7
    .line 8
    new-instance v0, Ll7/o$c;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Ll7/o$c;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Ll7/o$c;->p:Ll7/o$c;

    .line 15
    .line 16
    invoke-direct {v0}, Ll7/o$c;->D()V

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
    iput-byte v0, p0, Ll7/o$c;->n:B

    .line 13
    iput v0, p0, Ll7/o$c;->o:I

    .line 14
    invoke-direct {p0}, Ll7/o$c;->D()V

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
    if-nez v3, :cond_6

    .line 17
    :try_start_0
    invoke-virtual {p1}, Ls7/e;->K()I

    move-result v4

    if-eqz v4, :cond_1

    const/16 v5, 0x8

    if-eq v4, v5, :cond_5

    const/16 v5, 0x10

    if-eq v4, v5, :cond_4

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

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_2

    .line 19
    :cond_2
    invoke-virtual {p1}, Ls7/e;->n()I

    move-result v5

    .line 20
    invoke-static {v5}, Ll7/o$c$c;->valueOf(I)Ll7/o$c$c;

    move-result-object v6

    if-nez v6, :cond_3

    .line 21
    invoke-virtual {v2, v4}, Ls7/f;->o0(I)V

    .line 22
    invoke-virtual {v2, v5}, Ls7/f;->o0(I)V

    goto :goto_0

    .line 23
    :cond_3
    iget v4, p0, Ll7/o$c;->j:I

    or-int/lit8 v4, v4, 0x4

    iput v4, p0, Ll7/o$c;->j:I

    .line 24
    iput-object v6, p0, Ll7/o$c;->m:Ll7/o$c$c;

    goto :goto_0

    .line 25
    :cond_4
    iget v4, p0, Ll7/o$c;->j:I

    or-int/lit8 v4, v4, 0x2

    iput v4, p0, Ll7/o$c;->j:I

    .line 26
    invoke-virtual {p1}, Ls7/e;->s()I

    move-result v4

    iput v4, p0, Ll7/o$c;->l:I

    goto :goto_0

    .line 27
    :cond_5
    iget v4, p0, Ll7/o$c;->j:I

    or-int/2addr v4, v1

    iput v4, p0, Ll7/o$c;->j:I

    .line 28
    invoke-virtual {p1}, Ls7/e;->s()I

    move-result v4

    iput v4, p0, Ll7/o$c;->k:I
    :try_end_0
    .catch Ls7/k; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 29
    :goto_1
    :try_start_1
    new-instance p2, Ls7/k;

    .line 30
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ls7/k;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Ls7/k;->i(Ls7/q;)Ls7/k;

    move-result-object p1

    throw p1

    .line 31
    :goto_2
    invoke-virtual {p1, p0}, Ls7/k;->i(Ls7/q;)Ls7/k;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    :goto_3
    :try_start_2
    invoke-virtual {v2}, Ls7/f;->I()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 33
    :catch_2
    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p2

    iput-object p2, p0, Ll7/o$c;->i:Ls7/d;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p2

    iput-object p2, p0, Ll7/o$c;->i:Ls7/d;

    .line 34
    throw p1

    .line 35
    :goto_4
    invoke-virtual {p0}, Ls7/i;->l()V

    .line 36
    throw p1

    .line 37
    :cond_6
    :try_start_3
    invoke-virtual {v2}, Ls7/f;->I()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 38
    :catch_3
    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p1

    iput-object p1, p0, Ll7/o$c;->i:Ls7/d;

    goto :goto_5

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Ls7/d$b;->u()Ls7/d;

    move-result-object p2

    iput-object p2, p0, Ll7/o$c;->i:Ls7/d;

    .line 39
    throw p1

    .line 40
    :goto_5
    invoke-virtual {p0}, Ls7/i;->l()V

    return-void
.end method

.method public synthetic constructor <init>(Ls7/e;Ls7/g;Ll7/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ll7/o$c;-><init>(Ls7/e;Ls7/g;)V

    return-void
.end method

.method public constructor <init>(Ls7/i$b;)V
    .locals 1

    .line 3
    invoke-direct {p0, p1}, Ls7/i;-><init>(Ls7/i$b;)V

    const/4 v0, -0x1

    .line 4
    iput-byte v0, p0, Ll7/o$c;->n:B

    .line 5
    iput v0, p0, Ll7/o$c;->o:I

    .line 6
    invoke-virtual {p1}, Ls7/i$b;->k()Ls7/d;

    move-result-object p1

    iput-object p1, p0, Ll7/o$c;->i:Ls7/d;

    return-void
.end method

.method public synthetic constructor <init>(Ls7/i$b;Ll7/a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Ll7/o$c;-><init>(Ls7/i$b;)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 7
    invoke-direct {p0}, Ls7/i;-><init>()V

    const/4 p1, -0x1

    .line 8
    iput-byte p1, p0, Ll7/o$c;->n:B

    .line 9
    iput p1, p0, Ll7/o$c;->o:I

    .line 10
    sget-object p1, Ls7/d;->e:Ls7/d;

    iput-object p1, p0, Ll7/o$c;->i:Ls7/d;

    return-void
.end method

.method private D()V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Ll7/o$c;->k:I

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Ll7/o$c;->l:I

    .line 6
    .line 7
    sget-object v0, Ll7/o$c$c;->PACKAGE:Ll7/o$c$c;

    .line 8
    .line 9
    iput-object v0, p0, Ll7/o$c;->m:Ll7/o$c$c;

    .line 10
    .line 11
    return-void
.end method

.method public static E()Ll7/o$c$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/o$c$b;->n()Ll7/o$c$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static F(Ll7/o$c;)Ll7/o$c$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/o$c;->E()Ll7/o$c$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ll7/o$c$b;->t(Ll7/o$c;)Ll7/o$c$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static synthetic r(Ll7/o$c;I)I
    .locals 0

    .line 1
    iput p1, p0, Ll7/o$c;->l:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic s(Ll7/o$c;Ll7/o$c$c;)Ll7/o$c$c;
    .locals 0

    .line 1
    iput-object p1, p0, Ll7/o$c;->m:Ll7/o$c$c;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic t(Ll7/o$c;I)I
    .locals 0

    .line 1
    iput p1, p0, Ll7/o$c;->j:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic u(Ll7/o$c;)Ls7/d;
    .locals 0

    .line 1
    iget-object p0, p0, Ll7/o$c;->i:Ls7/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic v(Ll7/o$c;I)I
    .locals 0

    .line 1
    iput p1, p0, Ll7/o$c;->k:I

    .line 2
    .line 3
    return p1
.end method

.method public static w()Ll7/o$c;
    .locals 1

    .line 1
    sget-object v0, Ll7/o$c;->p:Ll7/o$c;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public A()Z
    .locals 2

    .line 1
    iget v0, p0, Ll7/o$c;->j:I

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

.method public B()Z
    .locals 2

    .line 1
    iget v0, p0, Ll7/o$c;->j:I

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

.method public C()Z
    .locals 2

    .line 1
    iget v0, p0, Ll7/o$c;->j:I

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

.method public G()Ll7/o$c$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/o$c;->E()Ll7/o$c$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public H()Ll7/o$c$b;
    .locals 1

    .line 1
    invoke-static {p0}, Ll7/o$c;->F(Ll7/o$c;)Ll7/o$c$b;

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
    invoke-virtual {p0}, Ll7/o$c;->H()Ll7/o$c$b;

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
    iget v0, p0, Ll7/o$c;->o:I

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
    iget v0, p0, Ll7/o$c;->j:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    iget v0, p0, Ll7/o$c;->k:I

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
    iget v1, p0, Ll7/o$c;->j:I

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    and-int/2addr v1, v2

    .line 25
    if-ne v1, v2, :cond_2

    .line 26
    .line 27
    iget v1, p0, Ll7/o$c;->l:I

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
    iget v1, p0, Ll7/o$c;->j:I

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    and-int/2addr v1, v2

    .line 38
    if-ne v1, v2, :cond_3

    .line 39
    .line 40
    iget-object v1, p0, Ll7/o$c;->m:Ll7/o$c$c;

    .line 41
    .line 42
    invoke-virtual {v1}, Ll7/o$c$c;->getNumber()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const/4 v2, 0x3

    .line 47
    invoke-static {v2, v1}, Ls7/f;->h(II)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    add-int/2addr v0, v1

    .line 52
    :cond_3
    iget-object v1, p0, Ll7/o$c;->i:Ls7/d;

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
    iput v0, p0, Ll7/o$c;->o:I

    .line 60
    .line 61
    return v0
.end method

.method public bridge synthetic d()Ls7/q$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll7/o$c;->G()Ll7/o$c$b;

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
            "Ll7/o$c;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ll7/o$c;->q:Ls7/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(Ls7/f;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Ll7/o$c;->c()I

    .line 2
    .line 3
    .line 4
    iget v0, p0, Ll7/o$c;->j:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget v0, p0, Ll7/o$c;->k:I

    .line 11
    .line 12
    invoke-virtual {p1, v1, v0}, Ls7/f;->a0(II)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget v0, p0, Ll7/o$c;->j:I

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    and-int/2addr v0, v1

    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    iget v0, p0, Ll7/o$c;->l:I

    .line 22
    .line 23
    invoke-virtual {p1, v1, v0}, Ls7/f;->a0(II)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget v0, p0, Ll7/o$c;->j:I

    .line 27
    .line 28
    const/4 v1, 0x4

    .line 29
    and-int/2addr v0, v1

    .line 30
    if-ne v0, v1, :cond_2

    .line 31
    .line 32
    iget-object v0, p0, Ll7/o$c;->m:Ll7/o$c$c;

    .line 33
    .line 34
    invoke-virtual {v0}, Ll7/o$c$c;->getNumber()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/4 v1, 0x3

    .line 39
    invoke-virtual {p1, v1, v0}, Ls7/f;->S(II)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget-object v0, p0, Ll7/o$c;->i:Ls7/d;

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
    iget-byte v0, p0, Ll7/o$c;->n:B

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
    invoke-virtual {p0}, Ll7/o$c;->C()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_2

    .line 16
    .line 17
    iput-byte v2, p0, Ll7/o$c;->n:B

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iput-byte v1, p0, Ll7/o$c;->n:B

    .line 21
    .line 22
    return v1
.end method

.method public x()Ll7/o$c$c;
    .locals 1

    .line 1
    iget-object v0, p0, Ll7/o$c;->m:Ll7/o$c$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public y()I
    .locals 1

    .line 1
    iget v0, p0, Ll7/o$c;->k:I

    .line 2
    .line 3
    return v0
.end method

.method public z()I
    .locals 1

    .line 1
    iget v0, p0, Ll7/o$c;->l:I

    .line 2
    .line 3
    return v0
.end method
