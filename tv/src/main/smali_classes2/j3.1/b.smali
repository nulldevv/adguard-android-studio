.class public final Lj3/b;
.super Lj3/c;
.source "UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B!\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0011\u0010\r\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000cJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\n0\u001d2\u0006\u0010\u001c\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008$\u0010%\u00a8\u0006&"
    }
    d2 = {
        "Lj3/b;",
        "Lj3/c;",
        "Lt3/a;",
        "adapter",
        "Li3/a;",
        "bootstrapper",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Lt3/a;Li3/a;Lp2/M;)V",
        "Lo3/c;",
        "b",
        "()Lo3/c;",
        "e",
        "Landroid/net/Uri;",
        "uri",
        "Ljava/io/OutputStream;",
        "s",
        "(Landroid/net/Uri;)Ljava/io/OutputStream;",
        "Ljava/io/InputStream;",
        "d",
        "(Landroid/net/Uri;)Ljava/io/InputStream;",
        "url",
        "h",
        "(Lo3/c;)Ljava/io/InputStream;",
        "",
        "f",
        "(Landroid/net/Uri;)Ljava/lang/String;",
        "directory",
        "",
        "c",
        "(Lo3/c;)Ljava/util/List;",
        "",
        "k",
        "(Lo3/c;)J",
        "",
        "t",
        "(Lo3/c;)Z",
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
.method public constructor <init>(Lt3/a;Li3/a;Lp2/M;)V
    .locals 1

    .line 1
    const-string v0, "adapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bootstrapper"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "threading"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1, p2, p3}, Lj3/c;-><init>(Lt3/a;Li3/a;Lp2/M;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public b()Lo3/c;
    .locals 1

    .line 1
    new-instance v0, Lj3/b$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lj3/b$a;-><init>(Lj3/b;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lj3/c;->w(LB6/a;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lo3/c;

    .line 11
    .line 12
    return-object v0
.end method

.method public c(Lo3/c;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo3/c;",
            ")",
            "Ljava/util/List<",
            "Lo3/c;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "directory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lj3/b$i;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lj3/b$i;-><init>(Lj3/b;Lo3/c;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lj3/c;->w(LB6/a;)Ljava/lang/Object;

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

.method public d(Landroid/net/Uri;)Ljava/io/InputStream;
    .locals 1

    .line 1
    const-string v0, "uri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lj3/b$e;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lj3/b$e;-><init>(Lj3/b;Landroid/net/Uri;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lj3/c;->w(LB6/a;)Ljava/lang/Object;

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

.method public e()Lo3/c;
    .locals 1

    .line 1
    new-instance v0, Lj3/b$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lj3/b$b;-><init>(Lj3/b;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lj3/c;->w(LB6/a;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lo3/c;

    .line 11
    .line 12
    return-object v0
.end method

.method public f(Landroid/net/Uri;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "uri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lj3/b$c;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lj3/b$c;-><init>(Lj3/b;Landroid/net/Uri;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lj3/c;->w(LB6/a;)Ljava/lang/Object;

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

.method public h(Lo3/c;)Ljava/io/InputStream;
    .locals 1

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lj3/b$f;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lj3/b$f;-><init>(Lj3/b;Lo3/c;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lj3/c;->w(LB6/a;)Ljava/lang/Object;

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

.method public k(Lo3/c;)J
    .locals 2

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lj3/b$d;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lj3/b$d;-><init>(Lj3/b;Lo3/c;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lj3/c;->w(LB6/a;)Ljava/lang/Object;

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

.method public s(Landroid/net/Uri;)Ljava/io/OutputStream;
    .locals 1

    .line 1
    const-string v0, "uri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lj3/b$g;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lj3/b$g;-><init>(Lj3/b;Landroid/net/Uri;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lj3/c;->w(LB6/a;)Ljava/lang/Object;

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

.method public t(Lo3/c;)Z
    .locals 1

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lj3/b$h;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lj3/b$h;-><init>(Lj3/b;Lo3/c;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lj3/c;->w(LB6/a;)Ljava/lang/Object;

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
