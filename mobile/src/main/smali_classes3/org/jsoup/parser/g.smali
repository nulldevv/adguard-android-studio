.class public Lorg/jsoup/parser/g;
.super Ljava/lang/Object;
.source "Parser.java"


# instance fields
.field public a:Lorg/jsoup/parser/m;

.field public b:Lorg/jsoup/parser/e;

.field public c:Lorg/jsoup/parser/f;


# direct methods
.method public constructor <init>(Lorg/jsoup/parser/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lorg/jsoup/parser/g;->a:Lorg/jsoup/parser/m;

    .line 5
    .line 6
    invoke-virtual {p1}, Lorg/jsoup/parser/m;->b()Lorg/jsoup/parser/f;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lorg/jsoup/parser/g;->c:Lorg/jsoup/parser/f;

    .line 11
    .line 12
    invoke-static {}, Lorg/jsoup/parser/e;->b()Lorg/jsoup/parser/e;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lorg/jsoup/parser/g;->b:Lorg/jsoup/parser/e;

    .line 17
    .line 18
    return-void
.end method

.method public static b()Lorg/jsoup/parser/g;
    .locals 2

    .line 1
    new-instance v0, Lorg/jsoup/parser/g;

    .line 2
    .line 3
    new-instance v1, Lorg/jsoup/parser/b;

    .line 4
    .line 5
    invoke-direct {v1}, Lorg/jsoup/parser/b;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Lorg/jsoup/parser/g;-><init>(Lorg/jsoup/parser/m;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static f()Lorg/jsoup/parser/g;
    .locals 2

    .line 1
    new-instance v0, Lorg/jsoup/parser/g;

    .line 2
    .line 3
    new-instance v1, Lorg/jsoup/parser/n;

    .line 4
    .line 5
    invoke-direct {v1}, Lorg/jsoup/parser/n;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Lorg/jsoup/parser/g;-><init>(Lorg/jsoup/parser/m;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method


# virtual methods
.method public a()Lorg/jsoup/parser/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/jsoup/parser/g;->b:Lorg/jsoup/parser/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public c(Ljava/io/Reader;Ljava/lang/String;)Ll9/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/jsoup/parser/g;->a:Lorg/jsoup/parser/m;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p0}, Lorg/jsoup/parser/m;->e(Ljava/io/Reader;Ljava/lang/String;Lorg/jsoup/parser/g;)Ll9/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public d(Ljava/lang/String;Ljava/lang/String;)Ll9/f;
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/jsoup/parser/g;->a:Lorg/jsoup/parser/m;

    .line 2
    .line 3
    new-instance v1, Ljava/io/StringReader;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1, p2, p0}, Lorg/jsoup/parser/m;->e(Ljava/io/Reader;Ljava/lang/String;Lorg/jsoup/parser/g;)Ll9/f;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public e()Lorg/jsoup/parser/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/jsoup/parser/g;->c:Lorg/jsoup/parser/f;

    .line 2
    .line 3
    return-object v0
.end method
