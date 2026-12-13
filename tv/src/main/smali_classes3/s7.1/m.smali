.class public Ls7/m;
.super Ljava/lang/Object;
.source "LazyFieldLite.java"


# instance fields
.field public a:Ls7/d;

.field public b:Ls7/g;

.field public volatile c:Z

.field public volatile d:Ls7/q;


# virtual methods
.method public a(Ls7/q;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ls7/m;->d:Ls7/q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v0, p0, Ls7/m;->d:Ls7/q;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    :try_start_1
    iget-object v0, p0, Ls7/m;->a:Ls7/d;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-interface {p1}, Ls7/q;->e()Ls7/s;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object v0, p0, Ls7/m;->a:Ls7/d;

    .line 24
    .line 25
    iget-object v1, p0, Ls7/m;->b:Ls7/g;

    .line 26
    .line 27
    invoke-interface {p1, v0, v1}, Ls7/s;->c(Ls7/d;Ls7/g;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Ls7/q;

    .line 32
    .line 33
    iput-object p1, p0, Ls7/m;->d:Ls7/q;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    iput-object p1, p0, Ls7/m;->d:Ls7/q;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    .line 38
    :catch_0
    :goto_0
    :try_start_2
    monitor-exit p0

    .line 39
    return-void

    .line 40
    :goto_1
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 41
    throw p1
.end method

.method public b()I
    .locals 1

    .line 1
    iget-boolean v0, p0, Ls7/m;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Ls7/m;->d:Ls7/q;

    .line 6
    .line 7
    invoke-interface {v0}, Ls7/q;->c()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0

    .line 12
    :cond_0
    iget-object v0, p0, Ls7/m;->a:Ls7/d;

    .line 13
    .line 14
    invoke-virtual {v0}, Ls7/d;->size()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public c(Ls7/q;)Ls7/q;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ls7/m;->a(Ls7/q;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Ls7/m;->d:Ls7/q;

    .line 5
    .line 6
    return-object p1
.end method

.method public d(Ls7/q;)Ls7/q;
    .locals 1

    .line 1
    iget-object v0, p0, Ls7/m;->d:Ls7/q;

    .line 2
    .line 3
    iput-object p1, p0, Ls7/m;->d:Ls7/q;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Ls7/m;->a:Ls7/d;

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, Ls7/m;->c:Z

    .line 10
    .line 11
    return-object v0
.end method
