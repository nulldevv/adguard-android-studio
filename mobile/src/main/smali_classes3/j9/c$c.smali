.class public Lj9/c$c;
.super Lj9/c$b;
.source "HttpConnection.java"

# interfaces
.implements Li9/a$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lj9/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lj9/c$b<",
        "Li9/a$d;",
        ">;",
        "Li9/a$d;"
    }
.end annotation


# instance fields
.field public e:Ljava/net/Proxy;

.field public f:I

.field public g:I

.field public h:Z

.field public i:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Li9/a$b;",
            ">;"
        }
    .end annotation
.end field

.field public j:Ljava/lang/String;

.field public k:Z

.field public l:Z

.field public m:Lorg/jsoup/parser/g;

.field public n:Z

.field public o:Ljava/lang/String;

.field public p:Ljavax/net/ssl/SSLSocketFactory;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lj9/c$b;-><init>(Lj9/c$a;)V

    .line 3
    .line 4
    .line 5
    iput-object v0, p0, Lj9/c$c;->j:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lj9/c$c;->k:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Lj9/c$c;->l:Z

    .line 11
    .line 12
    iput-boolean v0, p0, Lj9/c$c;->n:Z

    .line 13
    .line 14
    const-string v0, "UTF-8"

    .line 15
    .line 16
    iput-object v0, p0, Lj9/c$c;->o:Ljava/lang/String;

    .line 17
    .line 18
    const/16 v0, 0x7530

    .line 19
    .line 20
    iput v0, p0, Lj9/c$c;->f:I

    .line 21
    .line 22
    const/high16 v0, 0x200000

    .line 23
    .line 24
    iput v0, p0, Lj9/c$c;->g:I

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p0, Lj9/c$c;->h:Z

    .line 28
    .line 29
    new-instance v0, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lj9/c$c;->i:Ljava/util/Collection;

    .line 35
    .line 36
    sget-object v0, Li9/a$c;->GET:Li9/a$c;

    .line 37
    .line 38
    iput-object v0, p0, Lj9/c$b;->b:Li9/a$c;

    .line 39
    .line 40
    const-string v0, "Accept-Encoding"

    .line 41
    .line 42
    const-string v1, "gzip"

    .line 43
    .line 44
    invoke-virtual {p0, v0, v1}, Lj9/c$c;->x(Ljava/lang/String;Ljava/lang/String;)Li9/a$a;

    .line 45
    .line 46
    .line 47
    const-string v0, "User-Agent"

    .line 48
    .line 49
    const-string v1, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/79.0.3945.130 Safari/537.36"

    .line 50
    .line 51
    invoke-virtual {p0, v0, v1}, Lj9/c$c;->x(Ljava/lang/String;Ljava/lang/String;)Li9/a$a;

    .line 52
    .line 53
    .line 54
    invoke-static {}, Lorg/jsoup/parser/g;->b()Lorg/jsoup/parser/g;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, p0, Lj9/c$c;->m:Lorg/jsoup/parser/g;

    .line 59
    .line 60
    return-void
.end method

.method public static synthetic F(Lj9/c$c;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lj9/c$c;->n:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public bridge synthetic C(Ljava/lang/String;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lj9/c$b;->C(Ljava/lang/String;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public G(Lorg/jsoup/parser/g;)Lj9/c$c;
    .locals 0

    .line 1
    iput-object p1, p0, Lj9/c$c;->m:Lorg/jsoup/parser/g;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lj9/c$c;->n:Z

    .line 5
    .line 6
    return-object p0
.end method

.method public a()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lj9/c$c;->k:Z

    .line 2
    .line 3
    return v0
.end method

.method public b()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lj9/c$c;->o:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic c(Li9/a$c;)Li9/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lj9/c$b;->c(Li9/a$c;)Li9/a$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic d(Ljava/lang/String;Ljava/lang/String;)Li9/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lj9/c$b;->d(Ljava/lang/String;Ljava/lang/String;)Li9/a$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public data()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Li9/a$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lj9/c$c;->i:Ljava/util/Collection;

    .line 2
    .line 3
    return-object v0
.end method

.method public e(Ljava/lang/String;)Li9/a$d;
    .locals 0

    .line 1
    iput-object p1, p0, Lj9/c$c;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic f(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lj9/c$b;->f(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public g()I
    .locals 1

    .line 1
    iget v0, p0, Lj9/c$c;->f:I

    .line 2
    .line 3
    return v0
.end method

.method public h()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lj9/c$c;->l:Z

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic i()Ljava/net/URL;
    .locals 1

    .line 1
    invoke-super {p0}, Lj9/c$b;->i()Ljava/net/URL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic j()Li9/a$c;
    .locals 1

    .line 1
    invoke-super {p0}, Lj9/c$b;->j()Li9/a$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public k()Ljavax/net/ssl/SSLSocketFactory;
    .locals 1

    .line 1
    iget-object v0, p0, Lj9/c$c;->p:Ljavax/net/ssl/SSLSocketFactory;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic l(Ljava/lang/String;Ljava/lang/String;)Li9/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lj9/c$b;->l(Ljava/lang/String;Ljava/lang/String;)Li9/a$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public m()Ljava/net/Proxy;
    .locals 1

    .line 1
    iget-object v0, p0, Lj9/c$c;->e:Ljava/net/Proxy;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic n()Ljava/util/Map;
    .locals 1

    .line 1
    invoke-super {p0}, Lj9/c$b;->n()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic o()Ljava/util/Map;
    .locals 1

    .line 1
    invoke-super {p0}, Lj9/c$b;->o()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public p()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lj9/c$c;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public parser()Lorg/jsoup/parser/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lj9/c$c;->m:Lorg/jsoup/parser/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic r(Ljava/lang/String;)Li9/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lj9/c$b;->r(Ljava/lang/String;)Li9/a$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic s(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lj9/c$b;->s(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public t()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lj9/c$c;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public u()I
    .locals 1

    .line 1
    iget v0, p0, Lj9/c$c;->g:I

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic v(Lorg/jsoup/parser/g;)Li9/a$d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lj9/c$c;->G(Lorg/jsoup/parser/g;)Lj9/c$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic w(Ljava/net/URL;)Li9/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lj9/c$b;->w(Ljava/net/URL;)Li9/a$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic x(Ljava/lang/String;Ljava/lang/String;)Li9/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lj9/c$b;->x(Ljava/lang/String;Ljava/lang/String;)Li9/a$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
