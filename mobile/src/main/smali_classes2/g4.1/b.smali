.class public final Lg4/b;
.super Lg4/c;
.source "UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B!\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0011\u0010\r\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000cJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\n0\u001d2\u0006\u0010\u001c\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010&\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u0019\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010(\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008*\u0010+\u00a8\u0006,"
    }
    d2 = {
        "Lg4/b;",
        "Lg4/c;",
        "Lq4/a;",
        "adapter",
        "Lf4/a;",
        "bootstrapper",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Lq4/a;Lf4/a;Lm3/N;)V",
        "Ll4/e;",
        "b",
        "()Ll4/e;",
        "d",
        "Landroid/net/Uri;",
        "uri",
        "Ljava/io/OutputStream;",
        "u",
        "(Landroid/net/Uri;)Ljava/io/OutputStream;",
        "Ljava/io/InputStream;",
        "c",
        "(Landroid/net/Uri;)Ljava/io/InputStream;",
        "url",
        "n",
        "(Ll4/e;)Ljava/io/InputStream;",
        "",
        "e",
        "(Landroid/net/Uri;)Ljava/lang/String;",
        "directory",
        "",
        "r",
        "(Ll4/e;)Ljava/util/List;",
        "",
        "q",
        "(Ll4/e;)J",
        "",
        "l",
        "(Landroid/net/Uri;)Z",
        "i",
        "(Ll4/e;)Z",
        "path",
        "Ll4/a;",
        "v",
        "(Ljava/lang/String;)Ll4/a;",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>(Lq4/a;Lf4/a;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "adapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bootstrapper"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "threading"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1, p2, p3}, Lg4/c;-><init>(Lq4/a;Lf4/a;Lm3/N;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public b()Ll4/e;
    .locals 1

    .line 1
    new-instance v0, Lg4/b$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lg4/b$a;-><init>(Lg4/b;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lg4/c;->y(Lt7/a;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ll4/e;

    .line 11
    .line 12
    return-object v0
.end method

.method public c(Landroid/net/Uri;)Ljava/io/InputStream;
    .locals 1

    .line 1
    const-string v0, "uri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lg4/b$f;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lg4/b$f;-><init>(Lg4/b;Landroid/net/Uri;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lg4/c;->y(Lt7/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/io/InputStream;

    .line 16
    .line 17
    return-object p1
.end method

.method public d()Ll4/e;
    .locals 1

    .line 1
    new-instance v0, Lg4/b$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lg4/b$b;-><init>(Lg4/b;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lg4/c;->y(Lt7/a;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ll4/e;

    .line 11
    .line 12
    return-object v0
.end method

.method public e(Landroid/net/Uri;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "uri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lg4/b$d;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lg4/b$d;-><init>(Lg4/b;Landroid/net/Uri;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lg4/c;->y(Lt7/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/String;

    .line 16
    .line 17
    return-object p1
.end method

.method public i(Ll4/e;)Z
    .locals 1

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lg4/b$i;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lg4/b$i;-><init>(Lg4/b;Ll4/e;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lg4/c;->y(Lt7/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public l(Landroid/net/Uri;)Z
    .locals 1

    .line 1
    const-string v0, "uri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lg4/b$k;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lg4/b$k;-><init>(Lg4/b;Landroid/net/Uri;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lg4/c;->y(Lt7/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public n(Ll4/e;)Ljava/io/InputStream;
    .locals 1

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lg4/b$g;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lg4/b$g;-><init>(Lg4/b;Ll4/e;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lg4/c;->y(Lt7/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/io/InputStream;

    .line 16
    .line 17
    return-object p1
.end method

.method public q(Ll4/e;)J
    .locals 2

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lg4/b$e;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lg4/b$e;-><init>(Lg4/b;Ll4/e;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lg4/c;->y(Lt7/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    return-wide v0
.end method

.method public r(Ll4/e;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ll4/e;",
            ")",
            "Ljava/util/List<",
            "Ll4/e;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "directory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lg4/b$j;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lg4/b$j;-><init>(Lg4/b;Ll4/e;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lg4/c;->y(Lt7/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/util/List;

    .line 16
    .line 17
    return-object p1
.end method

.method public u(Landroid/net/Uri;)Ljava/io/OutputStream;
    .locals 1

    .line 1
    const-string v0, "uri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lg4/b$h;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lg4/b$h;-><init>(Lg4/b;Landroid/net/Uri;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lg4/c;->y(Lt7/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/io/OutputStream;

    .line 16
    .line 17
    return-object p1
.end method

.method public v(Ljava/lang/String;)Ll4/a;
    .locals 1

    .line 1
    const-string v0, "path"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lg4/b$c;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lg4/b$c;-><init>(Lg4/b;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lg4/c;->y(Lt7/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ll4/a;

    .line 16
    .line 17
    return-object p1
.end method
