.class public final Lg8/a$c;
.super Lk8/i;
.source "JvmProtoBuf.java"

# interfaces
.implements Lk8/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg8/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lg8/a$c$b;
    }
.end annotation


# static fields
.field public static final o:Lg8/a$c;

.field public static p:Lk8/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk8/s<",
            "Lg8/a$c;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final i:Lk8/d;

.field public j:I

.field public k:I

.field public l:I

.field public m:B

.field public n:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lg8/a$c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lg8/a$c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lg8/a$c;->p:Lk8/s;

    .line 7
    .line 8
    new-instance v0, Lg8/a$c;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Lg8/a$c;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lg8/a$c;->o:Lg8/a$c;

    .line 15
    .line 16
    invoke-direct {v0}, Lg8/a$c;->A()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Lk8/e;Lk8/g;)V
    .locals 6

    .line 11
    invoke-direct {p0}, Lk8/i;-><init>()V

    const/4 v0, -0x1

    .line 12
    iput-byte v0, p0, Lg8/a$c;->m:B

    .line 13
    iput v0, p0, Lg8/a$c;->n:I

    .line 14
    invoke-direct {p0}, Lg8/a$c;->A()V

    .line 15
    invoke-static {}, Lk8/d;->r()Lk8/d$b;

    move-result-object v0

    const/4 v1, 0x1

    .line 16
    invoke-static {v0, v1}, Lk8/f;->J(Ljava/io/OutputStream;I)Lk8/f;

    move-result-object v2

    const/4 v3, 0x0

    :cond_0
    :goto_0
    if-nez v3, :cond_4

    .line 17
    :try_start_0
    invoke-virtual {p1}, Lk8/e;->K()I

    move-result v4

    if-eqz v4, :cond_1

    const/16 v5, 0x8

    if-eq v4, v5, :cond_3

    const/16 v5, 0x10

    if-eq v4, v5, :cond_2

    .line 18
    invoke-virtual {p0, p1, v2, p2, v4}, Lk8/i;->o(Lk8/e;Lk8/f;Lk8/g;I)Z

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
    iget v4, p0, Lg8/a$c;->j:I

    or-int/lit8 v4, v4, 0x2

    iput v4, p0, Lg8/a$c;->j:I

    .line 20
    invoke-virtual {p1}, Lk8/e;->s()I

    move-result v4

    iput v4, p0, Lg8/a$c;->l:I

    goto :goto_0

    .line 21
    :cond_3
    iget v4, p0, Lg8/a$c;->j:I

    or-int/2addr v4, v1

    iput v4, p0, Lg8/a$c;->j:I

    .line 22
    invoke-virtual {p1}, Lk8/e;->s()I

    move-result v4

    iput v4, p0, Lg8/a$c;->k:I
    :try_end_0
    .catch Lk8/k; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 23
    :goto_1
    :try_start_1
    new-instance p2, Lk8/k;

    .line 24
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lk8/k;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Lk8/k;->i(Lk8/q;)Lk8/k;

    move-result-object p1

    throw p1

    .line 25
    :goto_2
    invoke-virtual {p1, p0}, Lk8/k;->i(Lk8/q;)Lk8/k;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    :goto_3
    :try_start_2
    invoke-virtual {v2}, Lk8/f;->I()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 27
    :catch_2
    invoke-virtual {v0}, Lk8/d$b;->v()Lk8/d;

    move-result-object p2

    iput-object p2, p0, Lg8/a$c;->i:Lk8/d;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, Lk8/d$b;->v()Lk8/d;

    move-result-object p2

    iput-object p2, p0, Lg8/a$c;->i:Lk8/d;

    .line 28
    throw p1

    .line 29
    :goto_4
    invoke-virtual {p0}, Lk8/i;->l()V

    .line 30
    throw p1

    .line 31
    :cond_4
    :try_start_3
    invoke-virtual {v2}, Lk8/f;->I()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 32
    :catch_3
    invoke-virtual {v0}, Lk8/d$b;->v()Lk8/d;

    move-result-object p1

    iput-object p1, p0, Lg8/a$c;->i:Lk8/d;

    goto :goto_5

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, Lk8/d$b;->v()Lk8/d;

    move-result-object p2

    iput-object p2, p0, Lg8/a$c;->i:Lk8/d;

    .line 33
    throw p1

    .line 34
    :goto_5
    invoke-virtual {p0}, Lk8/i;->l()V

    return-void
.end method

.method public synthetic constructor <init>(Lk8/e;Lk8/g;Lg8/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lg8/a$c;-><init>(Lk8/e;Lk8/g;)V

    return-void
.end method

.method public constructor <init>(Lk8/i$b;)V
    .locals 1

    .line 3
    invoke-direct {p0, p1}, Lk8/i;-><init>(Lk8/i$b;)V

    const/4 v0, -0x1

    .line 4
    iput-byte v0, p0, Lg8/a$c;->m:B

    .line 5
    iput v0, p0, Lg8/a$c;->n:I

    .line 6
    invoke-virtual {p1}, Lk8/i$b;->k()Lk8/d;

    move-result-object p1

    iput-object p1, p0, Lg8/a$c;->i:Lk8/d;

    return-void
.end method

.method public synthetic constructor <init>(Lk8/i$b;Lg8/a$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lg8/a$c;-><init>(Lk8/i$b;)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 7
    invoke-direct {p0}, Lk8/i;-><init>()V

    const/4 p1, -0x1

    .line 8
    iput-byte p1, p0, Lg8/a$c;->m:B

    .line 9
    iput p1, p0, Lg8/a$c;->n:I

    .line 10
    sget-object p1, Lk8/d;->e:Lk8/d;

    iput-object p1, p0, Lg8/a$c;->i:Lk8/d;

    return-void
.end method

.method private A()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lg8/a$c;->k:I

    .line 3
    .line 4
    iput v0, p0, Lg8/a$c;->l:I

    .line 5
    .line 6
    return-void
.end method

.method public static B()Lg8/a$c$b;
    .locals 1

    .line 1
    invoke-static {}, Lg8/a$c$b;->n()Lg8/a$c$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static C(Lg8/a$c;)Lg8/a$c$b;
    .locals 1

    .line 1
    invoke-static {}, Lg8/a$c;->B()Lg8/a$c$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lg8/a$c$b;->t(Lg8/a$c;)Lg8/a$c$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static synthetic q(Lg8/a$c;I)I
    .locals 0

    .line 1
    iput p1, p0, Lg8/a$c;->k:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic r(Lg8/a$c;I)I
    .locals 0

    .line 1
    iput p1, p0, Lg8/a$c;->l:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic t(Lg8/a$c;I)I
    .locals 0

    .line 1
    iput p1, p0, Lg8/a$c;->j:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic u(Lg8/a$c;)Lk8/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lg8/a$c;->i:Lk8/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static v()Lg8/a$c;
    .locals 1

    .line 1
    sget-object v0, Lg8/a$c;->o:Lg8/a$c;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public D()Lg8/a$c$b;
    .locals 1

    .line 1
    invoke-static {}, Lg8/a$c;->B()Lg8/a$c$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public E()Lg8/a$c$b;
    .locals 1

    .line 1
    invoke-static {p0}, Lg8/a$c;->C(Lg8/a$c;)Lg8/a$c$b;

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
    invoke-virtual {p0}, Lg8/a$c;->E()Lg8/a$c$b;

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
    iget v0, p0, Lg8/a$c;->n:I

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
    iget v0, p0, Lg8/a$c;->j:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    iget v0, p0, Lg8/a$c;->k:I

    .line 14
    .line 15
    invoke-static {v1, v0}, Lk8/f;->o(II)I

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
    iget v1, p0, Lg8/a$c;->j:I

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    and-int/2addr v1, v2

    .line 25
    if-ne v1, v2, :cond_2

    .line 26
    .line 27
    iget v1, p0, Lg8/a$c;->l:I

    .line 28
    .line 29
    invoke-static {v2, v1}, Lk8/f;->o(II)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    add-int/2addr v0, v1

    .line 34
    :cond_2
    iget-object v1, p0, Lg8/a$c;->i:Lk8/d;

    .line 35
    .line 36
    invoke-virtual {v1}, Lk8/d;->size()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    add-int/2addr v0, v1

    .line 41
    iput v0, p0, Lg8/a$c;->n:I

    .line 42
    .line 43
    return v0
.end method

.method public bridge synthetic d()Lk8/q$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lg8/a$c;->D()Lg8/a$c$b;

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
            "Lg8/a$c;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lg8/a$c;->p:Lk8/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(Lk8/f;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lg8/a$c;->c()I

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lg8/a$c;->j:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget v0, p0, Lg8/a$c;->k:I

    .line 11
    .line 12
    invoke-virtual {p1, v1, v0}, Lk8/f;->a0(II)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget v0, p0, Lg8/a$c;->j:I

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    and-int/2addr v0, v1

    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    iget v0, p0, Lg8/a$c;->l:I

    .line 22
    .line 23
    invoke-virtual {p1, v1, v0}, Lk8/f;->a0(II)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object v0, p0, Lg8/a$c;->i:Lk8/d;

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
    iget-byte v0, p0, Lg8/a$c;->m:B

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
    iput-byte v1, p0, Lg8/a$c;->m:B

    .line 12
    .line 13
    return v1
.end method

.method public w()I
    .locals 1

    .line 1
    iget v0, p0, Lg8/a$c;->l:I

    .line 2
    .line 3
    return v0
.end method

.method public x()I
    .locals 1

    .line 1
    iget v0, p0, Lg8/a$c;->k:I

    .line 2
    .line 3
    return v0
.end method

.method public y()Z
    .locals 2

    .line 1
    iget v0, p0, Lg8/a$c;->j:I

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

.method public z()Z
    .locals 2

    .line 1
    iget v0, p0, Lg8/a$c;->j:I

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
