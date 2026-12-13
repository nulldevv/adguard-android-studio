.class public abstract Le9/r;
.super Ljava/lang/Object;
.source "Node.java"


# instance fields
.field public a:Le9/r;

.field public b:Le9/r;

.field public c:Le9/r;

.field public d:Le9/r;

.field public e:Le9/r;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Le9/r;->a:Le9/r;

    .line 6
    .line 7
    iput-object v0, p0, Le9/r;->b:Le9/r;

    .line 8
    .line 9
    iput-object v0, p0, Le9/r;->c:Le9/r;

    .line 10
    .line 11
    iput-object v0, p0, Le9/r;->d:Le9/r;

    .line 12
    .line 13
    iput-object v0, p0, Le9/r;->e:Le9/r;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public abstract a(Le9/y;)V
.end method

.method public b(Le9/r;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Le9/r;->l()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, p0}, Le9/r;->j(Le9/r;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Le9/r;->c:Le9/r;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iput-object p1, v0, Le9/r;->e:Le9/r;

    .line 12
    .line 13
    iput-object v0, p1, Le9/r;->d:Le9/r;

    .line 14
    .line 15
    iput-object p1, p0, Le9/r;->c:Le9/r;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iput-object p1, p0, Le9/r;->b:Le9/r;

    .line 19
    .line 20
    iput-object p1, p0, Le9/r;->c:Le9/r;

    .line 21
    .line 22
    :goto_0
    return-void
.end method

.method public c()Le9/r;
    .locals 1

    .line 1
    iget-object v0, p0, Le9/r;->b:Le9/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Le9/r;
    .locals 1

    .line 1
    iget-object v0, p0, Le9/r;->c:Le9/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Le9/r;
    .locals 1

    .line 1
    iget-object v0, p0, Le9/r;->e:Le9/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Le9/r;
    .locals 1

    .line 1
    iget-object v0, p0, Le9/r;->a:Le9/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()Le9/r;
    .locals 1

    .line 1
    iget-object v0, p0, Le9/r;->d:Le9/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(Le9/r;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Le9/r;->l()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Le9/r;->e:Le9/r;

    .line 5
    .line 6
    iput-object v0, p1, Le9/r;->e:Le9/r;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iput-object p1, v0, Le9/r;->d:Le9/r;

    .line 11
    .line 12
    :cond_0
    iput-object p0, p1, Le9/r;->d:Le9/r;

    .line 13
    .line 14
    iput-object p1, p0, Le9/r;->e:Le9/r;

    .line 15
    .line 16
    iget-object v0, p0, Le9/r;->a:Le9/r;

    .line 17
    .line 18
    iput-object v0, p1, Le9/r;->a:Le9/r;

    .line 19
    .line 20
    iget-object v1, p1, Le9/r;->e:Le9/r;

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    iput-object p1, v0, Le9/r;->c:Le9/r;

    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public i(Le9/r;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Le9/r;->l()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Le9/r;->d:Le9/r;

    .line 5
    .line 6
    iput-object v0, p1, Le9/r;->d:Le9/r;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iput-object p1, v0, Le9/r;->e:Le9/r;

    .line 11
    .line 12
    :cond_0
    iput-object p0, p1, Le9/r;->e:Le9/r;

    .line 13
    .line 14
    iput-object p1, p0, Le9/r;->d:Le9/r;

    .line 15
    .line 16
    iget-object v0, p0, Le9/r;->a:Le9/r;

    .line 17
    .line 18
    iput-object v0, p1, Le9/r;->a:Le9/r;

    .line 19
    .line 20
    iget-object v1, p1, Le9/r;->d:Le9/r;

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    iput-object p1, v0, Le9/r;->b:Le9/r;

    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public j(Le9/r;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le9/r;->a:Le9/r;

    .line 2
    .line 3
    return-void
.end method

.method public k()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    return-object v0
.end method

.method public l()V
    .locals 3

    .line 1
    iget-object v0, p0, Le9/r;->d:Le9/r;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Le9/r;->e:Le9/r;

    .line 6
    .line 7
    iput-object v1, v0, Le9/r;->e:Le9/r;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p0, Le9/r;->a:Le9/r;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    iget-object v2, p0, Le9/r;->e:Le9/r;

    .line 15
    .line 16
    iput-object v2, v1, Le9/r;->b:Le9/r;

    .line 17
    .line 18
    :cond_1
    :goto_0
    iget-object v1, p0, Le9/r;->e:Le9/r;

    .line 19
    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    iput-object v0, v1, Le9/r;->d:Le9/r;

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_2
    iget-object v1, p0, Le9/r;->a:Le9/r;

    .line 26
    .line 27
    if-eqz v1, :cond_3

    .line 28
    .line 29
    iput-object v0, v1, Le9/r;->c:Le9/r;

    .line 30
    .line 31
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 32
    iput-object v0, p0, Le9/r;->a:Le9/r;

    .line 33
    .line 34
    iput-object v0, p0, Le9/r;->e:Le9/r;

    .line 35
    .line 36
    iput-object v0, p0, Le9/r;->d:Le9/r;

    .line 37
    .line 38
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, "{"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Le9/r;->k()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v1, "}"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    return-object v0
.end method
