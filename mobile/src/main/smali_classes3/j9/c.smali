.class public Lj9/c;
.super Ljava/lang/Object;
.source "HttpConnection.java"

# interfaces
.implements Li9/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lj9/c$c;,
        Lj9/c$d;,
        Lj9/c$b;
    }
.end annotation


# instance fields
.field public a:Li9/a$d;

.field public b:Li9/a$e;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lj9/c$c;

    .line 5
    .line 6
    invoke-direct {v0}, Lj9/c$c;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lj9/c;->a:Li9/a$d;

    .line 10
    .line 11
    new-instance v0, Lj9/c$d;

    .line 12
    .line 13
    invoke-direct {v0}, Lj9/c$d;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lj9/c;->b:Li9/a$e;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic c(Li9/a$d;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lj9/c;->j(Li9/a$d;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic d(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lj9/c;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static e(Ljava/lang/String;)Li9/a;
    .locals 1

    .line 1
    new-instance v0, Lj9/c;

    .line 2
    .line 3
    invoke-direct {v0}, Lj9/c;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, p0}, Li9/a;->b(Ljava/lang/String;)Li9/a;

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static f(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    const-string v0, "\""

    .line 6
    .line 7
    const-string v1, "%22"

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static g(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    :try_start_0
    new-instance v0, Ljava/net/URL;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lj9/c;->h(Ljava/net/URL;)Ljava/net/URL;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/net/URL;->toExternalForm()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    :catch_0
    return-object p0
.end method

.method public static h(Ljava/net/URL;)Ljava/net/URL;
    .locals 3

    .line 1
    :try_start_0
    invoke-virtual {p0}, Ljava/net/URL;->toExternalForm()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, " "

    .line 6
    .line 7
    const-string v2, "%20"

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Ljava/net/URI;

    .line 14
    .line 15
    invoke-direct {v1, v0}, Ljava/net/URI;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance v0, Ljava/net/URL;

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/net/URI;->toASCIIString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-direct {v0, v1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/net/URISyntaxException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    return-object v0

    .line 28
    :catch_0
    return-object p0
.end method

.method public static j(Li9/a$d;)Z
    .locals 1

    .line 1
    invoke-interface {p0}, Li9/a$d;->data()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Li9/a$b;

    .line 20
    .line 21
    invoke-interface {v0}, Li9/a$b;->b()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_1
    const/4 p0, 0x0

    .line 30
    return p0
.end method


# virtual methods
.method public a(Ljava/lang/String;)Li9/a;
    .locals 2

    .line 1
    const-string v0, "User agent must not be null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lj9/d;->k(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lj9/c;->a:Li9/a$d;

    .line 7
    .line 8
    const-string v1, "User-Agent"

    .line 9
    .line 10
    invoke-interface {v0, v1, p1}, Li9/a$a;->d(Ljava/lang/String;Ljava/lang/String;)Li9/a$a;

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public b(Ljava/lang/String;)Li9/a;
    .locals 4

    .line 1
    const-string v0, "Must supply a valid URL"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lj9/d;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lj9/c;->a:Li9/a$d;

    .line 7
    .line 8
    new-instance v1, Ljava/net/URL;

    .line 9
    .line 10
    invoke-static {p1}, Lj9/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-direct {v1, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v0, v1}, Li9/a$a;->w(Ljava/net/URL;)Li9/a$a;
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    return-object p0

    .line 21
    :catch_0
    move-exception v0

    .line 22
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 23
    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v3, "Malformed URL: "

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-direct {v1, p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    throw v1
.end method

.method public get()Ll9/f;
    .locals 2

    .line 1
    iget-object v0, p0, Lj9/c;->a:Li9/a$d;

    .line 2
    .line 3
    sget-object v1, Li9/a$c;->GET:Li9/a$c;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Li9/a$a;->c(Li9/a$c;)Li9/a$a;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lj9/c;->i()Li9/a$e;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lj9/c;->b:Li9/a$e;

    .line 12
    .line 13
    invoke-interface {v0}, Li9/a$e;->q()Ll9/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public i()Li9/a$e;
    .locals 1

    .line 1
    iget-object v0, p0, Lj9/c;->a:Li9/a$d;

    .line 2
    .line 3
    invoke-static {v0}, Lj9/c$d;->I(Li9/a$d;)Lj9/c$d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lj9/c;->b:Li9/a$e;

    .line 8
    .line 9
    return-object v0
.end method
