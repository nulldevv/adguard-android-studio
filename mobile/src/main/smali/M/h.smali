.class public final LM/h;
.super Ljava/lang/Object;
.source "TimelinePointIdentificationAssistantImpl.kt"

# interfaces
.implements LM/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM/h$a;,
        LM/h$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J7\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J+\u0010\u001a\u001a\u00020\u00192\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u000fH\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001e\u00a8\u0006 "
    }
    d2 = {
        "LM/h;",
        "LM/g;",
        "Lr4/b;",
        "zipperFactory",
        "LX3/c;",
        "jsonSerializer",
        "<init>",
        "(Lr4/b;LX3/c;)V",
        "Ll4/c;",
        "fsAdapter",
        "Landroid/net/Uri;",
        "uri",
        "LQ/d;",
        "extension",
        "",
        "Lk0/b;",
        "terminals",
        "",
        "a",
        "(Ll4/c;Landroid/net/Uri;LQ/d;Ljava/util/List;)Ljava/lang/Integer;",
        "LN/a;",
        "manifest",
        "",
        "json",
        "terminal",
        "Le7/E;",
        "e",
        "(LN/a;Ljava/lang/String;Lk0/b;)V",
        "Lr4/b;",
        "b",
        "LX3/c;",
        "c",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final c:LM/h$a;

.field public static final d:LC3/n;


# instance fields
.field public final a:Lr4/b;

.field public final b:LX3/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LM/h$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LM/h$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LM/h;->c:LM/h$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, LM/h;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LM/h;->d:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lr4/b;LX3/c;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "zipperFactory"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "jsonSerializer"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LM/h;->a:Lr4/b;

    .line 16
    .line 17
    iput-object p2, p0, LM/h;->b:LX3/c;

    .line 18
    .line 19
    return-void
.end method

.method public static final synthetic b(LM/h;)LX3/c;
    .locals 0

    .line 1
    iget-object p0, p0, LM/h;->b:LX3/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c()LC3/n;
    .locals 1

    .line 1
    sget-object v0, LM/h;->d:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic d(LM/h;LN/a;Ljava/lang/String;Lk0/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LM/h;->e(LN/a;Ljava/lang/String;Lk0/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Ll4/c;Landroid/net/Uri;LQ/d;Ljava/util/List;)Ljava/lang/Integer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ll4/c;",
            "Landroid/net/Uri;",
            "LQ/d;",
            "Ljava/util/List<",
            "+",
            "Lk0/b;",
            ">;)",
            "Ljava/lang/Integer;"
        }
    .end annotation

    .line 1
    const-string v0, "fsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "uri"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "extension"

    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "terminals"

    .line 18
    .line 19
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    sget-object v0, LM/h$b;->a:[I

    .line 23
    .line 24
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 25
    .line 26
    .line 27
    move-result p3

    .line 28
    aget p3, v0, p3

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    if-eq p3, v0, :cond_1

    .line 32
    .line 33
    const/4 v0, 0x2

    .line 34
    if-ne p3, v0, :cond_0

    .line 35
    .line 36
    iget-object p3, p0, LM/h;->a:Lr4/b;

    .line 37
    .line 38
    invoke-interface {p3, p1}, Lr4/b;->a(Ll4/c;)Lr4/a;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    sget-object p3, LM/h;->d:LC3/n;

    .line 43
    .line 44
    new-instance v0, LM/h$d;

    .line 45
    .line 46
    invoke-direct {v0, p0, p4}, LM/h$d;-><init>(LM/h;Ljava/util/List;)V

    .line 47
    .line 48
    .line 49
    invoke-static {p1, p3, p2, v0}, Ll0/b;->a(Lr4/m;LC3/n;Landroid/net/Uri;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    check-cast p1, Ljava/lang/Integer;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_0
    new-instance p1, Le7/l;

    .line 57
    .line 58
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 59
    .line 60
    .line 61
    throw p1

    .line 62
    :cond_1
    invoke-interface {p1, p2}, Ll4/c;->c(Landroid/net/Uri;)Ljava/io/InputStream;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    const/4 p2, 0x0

    .line 67
    if-eqz p1, :cond_3

    .line 68
    .line 69
    :try_start_0
    sget-object p3, LN8/d;->b:Ljava/nio/charset/Charset;

    .line 70
    .line 71
    new-instance p4, Ljava/io/InputStreamReader;

    .line 72
    .line 73
    invoke-direct {p4, p1, p3}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 74
    .line 75
    .line 76
    invoke-static {p4}, Lq7/o;->f(Ljava/io/Reader;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    invoke-static {p1, p2}, Lq7/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    if-eqz p3, :cond_3

    .line 84
    .line 85
    iget-object p1, p0, LM/h;->b:LX3/c;

    .line 86
    .line 87
    sget-object p4, LM/h$c;->e:LM/h$c;

    .line 88
    .line 89
    invoke-interface {p1, p3, p4}, LX3/c;->a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Ljava/lang/Integer;

    .line 94
    .line 95
    if-eqz p1, :cond_2

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_2
    sget-object p1, LM/h;->d:LC3/n;

    .line 99
    .line 100
    const-string p3, "SchemeVersion not found for given json"

    .line 101
    .line 102
    invoke-interface {p1, p3}, LC3/n;->error(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :catchall_0
    move-exception p2

    .line 107
    :try_start_1
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 108
    :catchall_1
    move-exception p3

    .line 109
    invoke-static {p1, p2}, Lq7/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 110
    .line 111
    .line 112
    throw p3

    .line 113
    :cond_3
    :goto_0
    move-object p1, p2

    .line 114
    :goto_1
    return-object p1
.end method

.method public final e(LN/a;Ljava/lang/String;Lk0/b;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, LM/h;->d:LC3/n;

    .line 4
    .line 5
    new-instance p3, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v0, "Manifest V2 found but can\'t be deserialized, json:\n "

    .line 11
    .line 12
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-interface {p1, p2}, LC3/n;->warn(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    const-string p2, "Name"

    .line 27
    .line 28
    const-string v0, "Value"

    .line 29
    .line 30
    filled-new-array {p2, v0}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-static {p2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    sget-object v0, LM/h$e;->e:LM/h$e;

    .line 39
    .line 40
    new-instance v1, LM/h$f;

    .line 41
    .line 42
    invoke-direct {v1, p3, p1}, LM/h$f;-><init>(Lk0/b;LN/a;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p2, v0, v1}, LU3/f;->a(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method
