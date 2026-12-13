.class public final Ll7/q$b$b;
.super Ls7/i$b;
.source "ProtoBuf.java"

# interfaces
.implements Ls7/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll7/q$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls7/i$b<",
        "Ll7/q$b;",
        "Ll7/q$b$b;",
        ">;",
        "Ls7/r;"
    }
.end annotation


# instance fields
.field public i:I

.field public j:Ll7/q$b$c;

.field public k:Ll7/q;

.field public l:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ls7/i$b;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ll7/q$b$c;->INV:Ll7/q$b$c;

    .line 5
    .line 6
    iput-object v0, p0, Ll7/q$b$b;->j:Ll7/q$b$c;

    .line 7
    .line 8
    invoke-static {}, Ll7/q;->Y()Ll7/q;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Ll7/q$b$b;->k:Ll7/q;

    .line 13
    .line 14
    invoke-direct {p0}, Ll7/q$b$b;->s()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic n()Ll7/q$b$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/q$b$b;->r()Ll7/q$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static r()Ll7/q$b$b;
    .locals 1

    .line 1
    new-instance v0, Ll7/q$b$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ll7/q$b$b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private s()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public bridge synthetic W(Ls7/e;Ls7/g;)Ls7/q$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Ll7/q$b$b;->u(Ls7/e;Ls7/g;)Ll7/q$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic build()Ls7/q;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll7/q$b$b;->o()Ll7/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll7/q$b$b;->q()Ll7/q$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic g()Ls7/a$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll7/q$b$b;->q()Ll7/q$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic h(Ls7/e;Ls7/g;)Ls7/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Ll7/q$b$b;->u(Ls7/e;Ls7/g;)Ll7/q$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic j()Ls7/i$b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll7/q$b$b;->q()Ll7/q$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic l(Ls7/i;)Ls7/i$b;
    .locals 0

    .line 1
    check-cast p1, Ll7/q$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ll7/q$b$b;->t(Ll7/q$b;)Ll7/q$b$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public o()Ll7/q$b;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ll7/q$b$b;->p()Ll7/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ll7/q$b;->isInitialized()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-static {v0}, Ls7/a$a;->i(Ls7/q;)Ls7/w;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    throw v0
.end method

.method public p()Ll7/q$b;
    .locals 5

    .line 1
    new-instance v0, Ll7/q$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Ll7/q$b;-><init>(Ls7/i$b;Ll7/a;)V

    .line 5
    .line 6
    .line 7
    iget v1, p0, Ll7/q$b$b;->i:I

    .line 8
    .line 9
    and-int/lit8 v2, v1, 0x1

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    if-ne v2, v3, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v3, 0x0

    .line 16
    :goto_0
    iget-object v2, p0, Ll7/q$b$b;->j:Ll7/q$b$c;

    .line 17
    .line 18
    invoke-static {v0, v2}, Ll7/q$b;->r(Ll7/q$b;Ll7/q$b$c;)Ll7/q$b$c;

    .line 19
    .line 20
    .line 21
    and-int/lit8 v2, v1, 0x2

    .line 22
    .line 23
    const/4 v4, 0x2

    .line 24
    if-ne v2, v4, :cond_1

    .line 25
    .line 26
    or-int/lit8 v3, v3, 0x2

    .line 27
    .line 28
    :cond_1
    iget-object v2, p0, Ll7/q$b$b;->k:Ll7/q;

    .line 29
    .line 30
    invoke-static {v0, v2}, Ll7/q$b;->s(Ll7/q$b;Ll7/q;)Ll7/q;

    .line 31
    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    and-int/2addr v1, v2

    .line 35
    if-ne v1, v2, :cond_2

    .line 36
    .line 37
    or-int/lit8 v3, v3, 0x4

    .line 38
    .line 39
    :cond_2
    iget v1, p0, Ll7/q$b$b;->l:I

    .line 40
    .line 41
    invoke-static {v0, v1}, Ll7/q$b;->t(Ll7/q$b;I)I

    .line 42
    .line 43
    .line 44
    invoke-static {v0, v3}, Ll7/q$b;->u(Ll7/q$b;I)I

    .line 45
    .line 46
    .line 47
    return-object v0
.end method

.method public q()Ll7/q$b$b;
    .locals 2

    .line 1
    invoke-static {}, Ll7/q$b$b;->r()Ll7/q$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Ll7/q$b$b;->p()Ll7/q$b;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ll7/q$b$b;->t(Ll7/q$b;)Ll7/q$b$b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public t(Ll7/q$b;)Ll7/q$b$b;
    .locals 1

    .line 1
    invoke-static {}, Ll7/q$b;->w()Ll7/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-virtual {p1}, Ll7/q$b;->A()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, Ll7/q$b;->x()Ll7/q$b$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0, v0}, Ll7/q$b$b;->w(Ll7/q$b$c;)Ll7/q$b$b;

    .line 19
    .line 20
    .line 21
    :cond_1
    invoke-virtual {p1}, Ll7/q$b;->B()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p1}, Ll7/q$b;->y()Ll7/q;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p0, v0}, Ll7/q$b$b;->v(Ll7/q;)Ll7/q$b$b;

    .line 32
    .line 33
    .line 34
    :cond_2
    invoke-virtual {p1}, Ll7/q$b;->C()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    invoke-virtual {p1}, Ll7/q$b;->z()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-virtual {p0, v0}, Ll7/q$b$b;->x(I)Ll7/q$b$b;

    .line 45
    .line 46
    .line 47
    :cond_3
    invoke-virtual {p0}, Ls7/i$b;->k()Ls7/d;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {p1}, Ll7/q$b;->v(Ll7/q$b;)Ls7/d;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {v0, p1}, Ls7/d;->b(Ls7/d;)Ls7/d;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p0, p1}, Ls7/i$b;->m(Ls7/d;)Ls7/i$b;

    .line 60
    .line 61
    .line 62
    return-object p0
.end method

.method public u(Ls7/e;Ls7/g;)Ll7/q$b$b;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Ll7/q$b;->q:Ls7/s;

    .line 3
    .line 4
    invoke-interface {v1, p1, p2}, Ls7/s;->b(Ls7/e;Ls7/g;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Ll7/q$b;
    :try_end_0
    .catch Ls7/k; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Ll7/q$b$b;->t(Ll7/q$b;)Ll7/q$b$b;

    .line 13
    .line 14
    .line 15
    :cond_0
    return-object p0

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception p1

    .line 19
    :try_start_1
    invoke-virtual {p1}, Ls7/k;->a()Ls7/q;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Ll7/q$b;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    .line 25
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 26
    :catchall_1
    move-exception p1

    .line 27
    move-object v0, p2

    .line 28
    :goto_0
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Ll7/q$b$b;->t(Ll7/q$b;)Ll7/q$b$b;

    .line 31
    .line 32
    .line 33
    :cond_1
    throw p1
.end method

.method public v(Ll7/q;)Ll7/q$b$b;
    .locals 3

    .line 1
    iget v0, p0, Ll7/q$b$b;->i:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Ll7/q$b$b;->k:Ll7/q;

    .line 8
    .line 9
    invoke-static {}, Ll7/q;->Y()Ll7/q;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-eq v0, v2, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Ll7/q$b$b;->k:Ll7/q;

    .line 16
    .line 17
    invoke-static {v0}, Ll7/q;->z0(Ll7/q;)Ll7/q$c;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p1}, Ll7/q$c;->B(Ll7/q;)Ll7/q$c;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Ll7/q$c;->u()Ll7/q;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Ll7/q$b$b;->k:Ll7/q;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iput-object p1, p0, Ll7/q$b$b;->k:Ll7/q;

    .line 33
    .line 34
    :goto_0
    iget p1, p0, Ll7/q$b$b;->i:I

    .line 35
    .line 36
    or-int/2addr p1, v1

    .line 37
    iput p1, p0, Ll7/q$b$b;->i:I

    .line 38
    .line 39
    return-object p0
.end method

.method public w(Ll7/q$b$c;)Ll7/q$b$b;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Ll7/q$b$b;->i:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    iput v0, p0, Ll7/q$b$b;->i:I

    .line 9
    .line 10
    iput-object p1, p0, Ll7/q$b$b;->j:Ll7/q$b$c;

    .line 11
    .line 12
    return-object p0
.end method

.method public x(I)Ll7/q$b$b;
    .locals 1

    .line 1
    iget v0, p0, Ll7/q$b$b;->i:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x4

    .line 4
    .line 5
    iput v0, p0, Ll7/q$b$b;->i:I

    .line 6
    .line 7
    iput p1, p0, Ll7/q$b$b;->l:I

    .line 8
    .line 9
    return-object p0
.end method
