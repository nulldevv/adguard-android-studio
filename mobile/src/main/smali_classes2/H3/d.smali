.class public LH3/d;
.super Ljava/lang/Object;
.source "DnsServersManager.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH3/d$a;,
        LH3/d$b;,
        LH3/d$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010$\n\u0002\u0008\u0005\u0008\u0016\u0018\u0000 O2\u00020\u0001:\u0003@BEB\'\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\u0008\t\u0010\nB!\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\t\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00072\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J)\u0010\u0016\u001a\u00020\u00142\u0018\u0010\u0015\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0004\u0012\u00020\u00140\u0011H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J1\u0010\u001e\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0019\u001a\u00020\u00182\u000c\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u001a2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0007\u00a2\u0006\u0004\u0008 \u0010!J\r\u0010\"\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\"\u0010!J9\u0010%\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0019\u001a\u00020\u00182\u000c\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u001a2\u0008\u0008\u0002\u0010$\u001a\u00020#2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u00a2\u0006\u0004\u0008%\u0010&J/\u0010\'\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0019\u001a\u00020\u00182\u000c\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u001a2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u00a2\u0006\u0004\u0008\'\u0010\u001fJ-\u0010*\u001a\u00020\u00142\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0019\u001a\u00020\u00182\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001a\u00a2\u0006\u0004\u0008*\u0010+J\u0015\u0010,\u001a\u00020\u00142\u0006\u0010)\u001a\u00020(\u00a2\u0006\u0004\u0008,\u0010-J%\u00101\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\u00132\u0006\u0010/\u001a\u00020(2\u0006\u00100\u001a\u00020#\u00a2\u0006\u0004\u00081\u00102J\u0017\u00103\u001a\u00020\u00142\u0008\u0010.\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u00083\u00104J\u001d\u00105\u001a\u0004\u0018\u00010\u001c2\u000c\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u001a\u00a2\u0006\u0004\u00085\u00106J\u001f\u0010;\u001a\u0004\u0018\u00010:2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u0007\u00a2\u0006\u0004\u0008;\u0010<J\u001b\u0010>\u001a\u00020\u00142\u000c\u0010=\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u001a\u00a2\u0006\u0004\u0008>\u0010?R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008B\u0010CR\u001a\u0010G\u001a\u0008\u0012\u0004\u0012\u00020\u00070D8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR\u001a\u0010J\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u001a8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008H\u0010IR \u0010N\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u001c0K8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008L\u0010M\u00a8\u0006P"
    }
    d2 = {
        "LH3/d;",
        "",
        "LH3/f;",
        "storage",
        "LH3/g;",
        "validator",
        "Lu3/a;",
        "LH3/d$c;",
        "baseDataModel",
        "<init>",
        "(LH3/f;LH3/g;Lu3/a;)V",
        "Lm3/N;",
        "threading",
        "(LH3/f;LH3/g;Lm3/N;)V",
        "existingData",
        "h",
        "(LH3/d$c;)LH3/d$c;",
        "Lkotlin/Function1;",
        "",
        "LI3/b;",
        "Le7/E;",
        "block",
        "t",
        "(Lkotlin/jvm/functions/Function1;)V",
        "",
        "name",
        "",
        "upstreams",
        "LI3/c;",
        "type",
        "i",
        "(Ljava/lang/String;Ljava/util/List;LI3/c;)LI3/b;",
        "k",
        "()LH3/d$c;",
        "j",
        "",
        "selectServer",
        "f",
        "(Ljava/lang/String;Ljava/util/List;ZLI3/c;)LI3/b;",
        "e",
        "",
        "serverId",
        "s",
        "(ILjava/lang/String;Ljava/util/List;)V",
        "p",
        "(I)V",
        "server",
        "idx",
        "selected",
        "g",
        "(LI3/b;IZ)V",
        "r",
        "(LI3/b;)V",
        "m",
        "(Ljava/util/List;)LI3/c;",
        "LI3/a;",
        "provider",
        "data",
        "LI3/e;",
        "l",
        "(LI3/a;LH3/d$c;)LI3/e;",
        "newServers",
        "q",
        "(Ljava/util/List;)V",
        "a",
        "LH3/f;",
        "b",
        "LH3/g;",
        "Lu3/d;",
        "c",
        "Lu3/d;",
        "dataModel",
        "n",
        "()Ljava/util/List;",
        "storageCustomServersOrDefault",
        "",
        "o",
        "()Ljava/util/Map;",
        "storagePreferredServersByUserOrDefault",
        "d",
        "dns_servers_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final d:LH3/d$a;

.field public static final e:LC3/n;


# instance fields
.field public final a:LH3/f;

.field public final b:LH3/g;

.field public final c:Lu3/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lu3/d<",
            "LH3/d$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LH3/d$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LH3/d$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LH3/d;->d:LH3/d$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, LH3/d;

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
    sput-object v0, LH3/d;->e:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(LH3/f;LH3/g;Lm3/N;)V
    .locals 2

    const-string v0, "storage"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "validator"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threading"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v0, Lu3/a;

    const-string v1, "data-model-calculate-dns-servers-manager"

    invoke-interface {p3, v1}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    move-result-object p3

    const-string v1, "dns-servers-manager"

    invoke-direct {v0, v1, p3}, Lu3/a;-><init>(Ljava/lang/String;Lm3/L;)V

    .line 6
    invoke-direct {p0, p1, p2, v0}, LH3/d;-><init>(LH3/f;LH3/g;Lu3/a;)V

    return-void
.end method

.method public constructor <init>(LH3/f;LH3/g;Lu3/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LH3/f;",
            "LH3/g;",
            "Lu3/a<",
            "LH3/d$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LH3/d;->a:LH3/f;

    .line 3
    iput-object p2, p0, LH3/d;->b:LH3/g;

    .line 4
    new-instance p1, LH3/d$f;

    invoke-direct {p1, p0}, LH3/d$f;-><init>(Ljava/lang/Object;)V

    invoke-static {p3, p1}, Lx3/i;->b(Lu3/d;Lkotlin/jvm/functions/Function1;)Lu3/d;

    move-result-object p1

    iput-object p1, p0, LH3/d;->c:Lu3/d;

    return-void
.end method

.method public static final synthetic a(LH3/d;LH3/d$c;)LH3/d$c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LH3/d;->h(LH3/d$c;)LH3/d$c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(LH3/d;)LH3/f;
    .locals 0

    .line 1
    iget-object p0, p0, LH3/d;->a:LH3/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(LH3/d;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, LH3/d;->n()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d(LH3/d;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LH3/d;->t(Lkotlin/jvm/functions/Function1;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final e(Ljava/lang/String;Ljava/util/List;LI3/c;)LI3/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "LI3/c;",
            ")",
            "LI3/b;"
        }
    .end annotation

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "upstreams"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {p0, p1, p2, v0, p3}, LH3/d;->f(Ljava/lang/String;Ljava/util/List;ZLI3/c;)LI3/b;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final f(Ljava/lang/String;Ljava/util/List;ZLI3/c;)LI3/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z",
            "LI3/c;",
            ")",
            "LI3/b;"
        }
    .end annotation

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "upstreams"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2, p4}, LH3/d;->i(Ljava/lang/String;Ljava/util/List;LI3/c;)LI3/b;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    return-object p1

    .line 19
    :cond_0
    iget-object p2, p0, LH3/d;->c:Lu3/d;

    .line 20
    .line 21
    new-instance p4, LH3/d$d;

    .line 22
    .line 23
    invoke-direct {p4, p1, p0, p3}, LH3/d$d;-><init>(LI3/b;LH3/d;Z)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p2, p4}, Lu3/d;->a(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    return-object p1
.end method

.method public final g(LI3/b;IZ)V
    .locals 2

    .line 1
    const-string v0, "server"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LH3/d;->c:Lu3/d;

    .line 7
    .line 8
    new-instance v1, LH3/d$e;

    .line 9
    .line 10
    invoke-direct {v1, p2, p1, p0, p3}, LH3/d$e;-><init>(ILI3/b;LH3/d;Z)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lu3/d;->a(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final h(LH3/d$c;)LH3/d$c;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    invoke-virtual/range {p1 .. p1}, LH3/d$c;->a()Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    :goto_0
    move-object v8, v1

    .line 13
    goto :goto_2

    .line 14
    :cond_1
    :goto_1
    iget-object v1, v0, LH3/d;->a:LH3/f;

    .line 15
    .line 16
    invoke-interface {v1}, LH3/f;->z3()Ljava/util/Set;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    goto :goto_0

    .line 21
    :goto_2
    if-eqz p1, :cond_2

    .line 22
    .line 23
    invoke-virtual/range {p1 .. p1}, LH3/d$c;->f()LI3/a;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v1}, Lf7/q;->q(Ljava/lang/Object;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual/range {p1 .. p1}, LH3/d$c;->d()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-static {v1, v2}, Lf7/q;->H0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-nez v1, :cond_3

    .line 40
    .line 41
    :cond_2
    iget-object v1, v0, LH3/d;->a:LH3/f;

    .line 42
    .line 43
    invoke-interface {v1}, LH3/f;->u3()Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    :cond_3
    new-instance v2, Ljava/util/ArrayList;

    .line 48
    .line 49
    const/16 v3, 0xa

    .line 50
    .line 51
    invoke-static {v1, v3}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 56
    .line 57
    .line 58
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-eqz v3, :cond_6

    .line 67
    .line 68
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    move-object v9, v3

    .line 73
    check-cast v9, LI3/a;

    .line 74
    .line 75
    invoke-virtual {v9}, LI3/a;->g()Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    new-instance v12, Ljava/util/ArrayList;

    .line 80
    .line 81
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    :cond_4
    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    if-eqz v4, :cond_5

    .line 93
    .line 94
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    move-object v5, v4

    .line 99
    check-cast v5, LI3/e;

    .line 100
    .line 101
    invoke-virtual {v5}, LI3/b;->c()LI3/c;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    invoke-interface {v8, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    if-eqz v5, :cond_4

    .line 110
    .line 111
    invoke-interface {v12, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_5
    const/16 v16, 0x3b

    .line 116
    .line 117
    const/16 v17, 0x0

    .line 118
    .line 119
    const/4 v10, 0x0

    .line 120
    const/4 v11, 0x0

    .line 121
    const/4 v13, 0x0

    .line 122
    const/4 v14, 0x0

    .line 123
    const/4 v15, 0x0

    .line 124
    invoke-static/range {v9 .. v17}, LI3/a;->b(LI3/a;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;ILjava/lang/Object;)LI3/a;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_6
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    :cond_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 137
    .line 138
    .line 139
    move-result v3

    .line 140
    const/16 v4, 0x2710

    .line 141
    .line 142
    const/4 v5, 0x0

    .line 143
    if-eqz v3, :cond_8

    .line 144
    .line 145
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    move-object v6, v3

    .line 150
    check-cast v6, LI3/a;

    .line 151
    .line 152
    invoke-virtual {v6}, LI3/a;->d()I

    .line 153
    .line 154
    .line 155
    move-result v6

    .line 156
    if-ne v6, v4, :cond_7

    .line 157
    .line 158
    goto :goto_5

    .line 159
    :cond_8
    move-object v3, v5

    .line 160
    :goto_5
    move-object v1, v3

    .line 161
    check-cast v1, LI3/a;

    .line 162
    .line 163
    new-instance v3, Ljava/util/ArrayList;

    .line 164
    .line 165
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 166
    .line 167
    .line 168
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    :cond_9
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 173
    .line 174
    .line 175
    move-result v6

    .line 176
    if-eqz v6, :cond_a

    .line 177
    .line 178
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v6

    .line 182
    move-object v7, v6

    .line 183
    check-cast v7, LI3/a;

    .line 184
    .line 185
    invoke-virtual {v7}, LI3/a;->d()I

    .line 186
    .line 187
    .line 188
    move-result v7

    .line 189
    if-eq v7, v4, :cond_9

    .line 190
    .line 191
    invoke-interface {v3, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    goto :goto_6

    .line 195
    :cond_a
    if-eqz p1, :cond_c

    .line 196
    .line 197
    invoke-virtual/range {p1 .. p1}, LH3/d$c;->b()Ljava/util/List;

    .line 198
    .line 199
    .line 200
    move-result-object v2

    .line 201
    if-nez v2, :cond_b

    .line 202
    .line 203
    goto :goto_8

    .line 204
    :cond_b
    :goto_7
    move-object v6, v2

    .line 205
    goto :goto_9

    .line 206
    :cond_c
    :goto_8
    invoke-virtual/range {p0 .. p0}, LH3/d;->n()Ljava/util/List;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    invoke-static {v2}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    goto :goto_7

    .line 215
    :goto_9
    if-eqz p1, :cond_d

    .line 216
    .line 217
    invoke-virtual/range {p1 .. p1}, LH3/d$c;->e()LI3/b;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    if-eqz v2, :cond_d

    .line 222
    .line 223
    invoke-virtual {v2}, LI3/b;->a()I

    .line 224
    .line 225
    .line 226
    move-result v2

    .line 227
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    goto :goto_a

    .line 232
    :cond_d
    iget-object v2, v0, LH3/d;->a:LH3/f;

    .line 233
    .line 234
    invoke-interface {v2}, LH3/f;->y3()Ljava/lang/Integer;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    :goto_a
    if-eqz p1, :cond_f

    .line 239
    .line 240
    invoke-virtual/range {p1 .. p1}, LH3/d$c;->c()Ljava/util/Map;

    .line 241
    .line 242
    .line 243
    move-result-object v4

    .line 244
    if-nez v4, :cond_e

    .line 245
    .line 246
    goto :goto_c

    .line 247
    :cond_e
    :goto_b
    move-object v7, v4

    .line 248
    goto :goto_d

    .line 249
    :cond_f
    :goto_c
    invoke-virtual/range {p0 .. p0}, LH3/d;->o()Ljava/util/Map;

    .line 250
    .line 251
    .line 252
    move-result-object v4

    .line 253
    goto :goto_b

    .line 254
    :goto_d
    if-eqz p1, :cond_11

    .line 255
    .line 256
    invoke-virtual/range {p1 .. p1}, LH3/d$c;->e()LI3/b;

    .line 257
    .line 258
    .line 259
    move-result-object v4

    .line 260
    if-nez v4, :cond_10

    .line 261
    .line 262
    goto :goto_e

    .line 263
    :cond_10
    move-object v9, v4

    .line 264
    goto :goto_11

    .line 265
    :cond_11
    :goto_e
    if-eqz v2, :cond_17

    .line 266
    .line 267
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 268
    .line 269
    .line 270
    move-result v2

    .line 271
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 272
    .line 273
    .line 274
    move-result-object v4

    .line 275
    :cond_12
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 276
    .line 277
    .line 278
    move-result v9

    .line 279
    if-eqz v9, :cond_13

    .line 280
    .line 281
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v9

    .line 285
    move-object v10, v9

    .line 286
    check-cast v10, LI3/b;

    .line 287
    .line 288
    invoke-virtual {v10}, LI3/b;->a()I

    .line 289
    .line 290
    .line 291
    move-result v10

    .line 292
    if-ne v10, v2, :cond_12

    .line 293
    .line 294
    goto :goto_f

    .line 295
    :cond_13
    move-object v9, v5

    .line 296
    :goto_f
    check-cast v9, LI3/b;

    .line 297
    .line 298
    if-nez v9, :cond_18

    .line 299
    .line 300
    new-instance v4, Ljava/util/ArrayList;

    .line 301
    .line 302
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 303
    .line 304
    .line 305
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 306
    .line 307
    .line 308
    move-result-object v9

    .line 309
    :goto_10
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 310
    .line 311
    .line 312
    move-result v10

    .line 313
    if-eqz v10, :cond_14

    .line 314
    .line 315
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v10

    .line 319
    check-cast v10, LI3/a;

    .line 320
    .line 321
    invoke-virtual {v10}, LI3/a;->g()Ljava/util/List;

    .line 322
    .line 323
    .line 324
    move-result-object v10

    .line 325
    invoke-static {v4, v10}, Lf7/q;->C(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 326
    .line 327
    .line 328
    goto :goto_10

    .line 329
    :cond_14
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 330
    .line 331
    .line 332
    move-result-object v4

    .line 333
    :cond_15
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 334
    .line 335
    .line 336
    move-result v9

    .line 337
    if-eqz v9, :cond_16

    .line 338
    .line 339
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v9

    .line 343
    move-object v10, v9

    .line 344
    check-cast v10, LI3/e;

    .line 345
    .line 346
    invoke-virtual {v10}, LI3/b;->a()I

    .line 347
    .line 348
    .line 349
    move-result v10

    .line 350
    if-ne v10, v2, :cond_15

    .line 351
    .line 352
    move-object v5, v9

    .line 353
    :cond_16
    move-object v9, v5

    .line 354
    check-cast v9, LI3/b;

    .line 355
    .line 356
    goto :goto_11

    .line 357
    :cond_17
    move-object v9, v5

    .line 358
    :cond_18
    :goto_11
    new-instance v10, LH3/d$c;

    .line 359
    .line 360
    move-object v2, v10

    .line 361
    move-object v4, v1

    .line 362
    move-object v5, v6

    .line 363
    move-object v6, v9

    .line 364
    invoke-direct/range {v2 .. v8}, LH3/d$c;-><init>(Ljava/util/List;LI3/a;Ljava/util/List;LI3/b;Ljava/util/Map;Ljava/util/Set;)V

    .line 365
    .line 366
    .line 367
    return-object v10
.end method

.method public final i(Ljava/lang/String;Ljava/util/List;LI3/c;)LI3/b;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "LI3/c;",
            ")",
            "LI3/b;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_3

    .line 7
    .line 8
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    if-nez p3, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, p2}, LH3/d;->m(Ljava/util/List;)LI3/c;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    if-nez p3, :cond_1

    .line 22
    .line 23
    sget-object p1, LH3/d;->e:LC3/n;

    .line 24
    .line 25
    new-instance p3, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v0, "Failed to find available proto type for upstreams "

    .line 31
    .line 32
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string p2, " - type not supported in current configuration"

    .line 39
    .line 40
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-interface {p1, p2}, LC3/n;->debug(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-object v1

    .line 51
    :cond_1
    sget-object v0, Lx5/l;->a:Lx5/l;

    .line 52
    .line 53
    invoke-virtual {p0}, LH3/d;->n()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    new-instance v2, Ljava/util/ArrayList;

    .line 58
    .line 59
    const/16 v3, 0xa

    .line 60
    .line 61
    invoke-static {v1, v3}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 66
    .line 67
    .line 68
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-eqz v3, :cond_2

    .line 77
    .line 78
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    check-cast v3, LI3/b;

    .line 83
    .line 84
    invoke-virtual {v3}, LI3/b;->a()I

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_2
    const/16 v1, 0x3e8

    .line 97
    .line 98
    invoke-virtual {v0, v2, v1}, Lx5/l;->a(Ljava/util/List;I)I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    new-instance v1, LI3/b;

    .line 103
    .line 104
    invoke-direct {v1, p2, p1, v0, p3}, LI3/b;-><init>(Ljava/util/List;Ljava/lang/String;ILI3/c;)V

    .line 105
    .line 106
    .line 107
    return-object v1

    .line 108
    :cond_3
    :goto_1
    sget-object p3, LH3/d;->e:LC3/n;

    .line 109
    .line 110
    new-instance v0, Ljava/lang/StringBuilder;

    .line 111
    .line 112
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 113
    .line 114
    .line 115
    const-string v2, "Failed to create DNS server with name "

    .line 116
    .line 117
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string p1, " and upstreams "

    .line 124
    .line 125
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-interface {p3, p1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    return-object v1
.end method

.method public final j()LH3/d$c;
    .locals 2

    .line 1
    iget-object v0, p0, LH3/d;->c:Lu3/d;

    .line 2
    .line 3
    new-instance v1, LH3/d$g;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LH3/d$g;-><init>(LH3/d;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lu3/d;->d(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, LH3/d$c;

    .line 13
    .line 14
    return-object v0
.end method

.method public final k()LH3/d$c;
    .locals 2

    .line 1
    iget-object v0, p0, LH3/d;->c:Lu3/d;

    .line 2
    .line 3
    new-instance v1, LH3/d$h;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LH3/d$h;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lu3/d;->c(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, LH3/d$c;

    .line 13
    .line 14
    return-object v0
.end method

.method public final l(LI3/a;LH3/d$c;)LI3/e;
    .locals 4

    .line 1
    const-string v0, "provider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "data"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, LH3/d$c;->c()Ljava/util/Map;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1}, LI3/a;->d()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, LI3/c;

    .line 28
    .line 29
    invoke-virtual {p2}, LH3/d$c;->a()Ljava/util/Set;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p1}, LI3/a;->g()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-instance v1, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    move-object v3, v2

    .line 57
    check-cast v3, LI3/e;

    .line 58
    .line 59
    invoke-virtual {v3}, LI3/b;->c()LI3/c;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-interface {p2, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-eqz v3, :cond_0

    .line 68
    .line 69
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    const/4 p1, 0x0

    .line 74
    if-eqz v0, :cond_5

    .line 75
    .line 76
    invoke-interface {p2, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result p2

    .line 80
    if-eqz p2, :cond_4

    .line 81
    .line 82
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    :cond_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_3

    .line 91
    .line 92
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    move-object v3, v2

    .line 97
    check-cast v3, LI3/e;

    .line 98
    .line 99
    invoke-virtual {v3}, LI3/b;->c()LI3/c;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    if-ne v3, v0, :cond_2

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_3
    move-object v2, p1

    .line 107
    :goto_1
    check-cast v2, LI3/e;

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_4
    move-object v2, p1

    .line 111
    :goto_2
    if-nez v2, :cond_10

    .line 112
    .line 113
    :cond_5
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    :cond_6
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-eqz v0, :cond_7

    .line 122
    .line 123
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    move-object v2, v0

    .line 128
    check-cast v2, LI3/e;

    .line 129
    .line 130
    invoke-virtual {v2}, LI3/b;->c()LI3/c;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    sget-object v3, LI3/c;->DoH:LI3/c;

    .line 135
    .line 136
    if-ne v2, v3, :cond_6

    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_7
    move-object v0, p1

    .line 140
    :goto_3
    move-object v2, v0

    .line 141
    check-cast v2, LI3/e;

    .line 142
    .line 143
    if-nez v2, :cond_10

    .line 144
    .line 145
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    :cond_8
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    if-eqz v0, :cond_9

    .line 154
    .line 155
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    move-object v2, v0

    .line 160
    check-cast v2, LI3/e;

    .line 161
    .line 162
    invoke-virtual {v2}, LI3/b;->c()LI3/c;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    sget-object v3, LI3/c;->DoT:LI3/c;

    .line 167
    .line 168
    if-ne v2, v3, :cond_8

    .line 169
    .line 170
    goto :goto_4

    .line 171
    :cond_9
    move-object v0, p1

    .line 172
    :goto_4
    move-object v2, v0

    .line 173
    check-cast v2, LI3/e;

    .line 174
    .line 175
    if-nez v2, :cond_10

    .line 176
    .line 177
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 178
    .line 179
    .line 180
    move-result-object p2

    .line 181
    :cond_a
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    if-eqz v0, :cond_b

    .line 186
    .line 187
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    move-object v2, v0

    .line 192
    check-cast v2, LI3/e;

    .line 193
    .line 194
    invoke-virtual {v2}, LI3/b;->c()LI3/c;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    sget-object v3, LI3/c;->DoQ:LI3/c;

    .line 199
    .line 200
    if-ne v2, v3, :cond_a

    .line 201
    .line 202
    goto :goto_5

    .line 203
    :cond_b
    move-object v0, p1

    .line 204
    :goto_5
    move-object v2, v0

    .line 205
    check-cast v2, LI3/e;

    .line 206
    .line 207
    if-nez v2, :cond_10

    .line 208
    .line 209
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 210
    .line 211
    .line 212
    move-result-object p2

    .line 213
    :cond_c
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    if-eqz v0, :cond_d

    .line 218
    .line 219
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    move-object v2, v0

    .line 224
    check-cast v2, LI3/e;

    .line 225
    .line 226
    invoke-virtual {v2}, LI3/b;->c()LI3/c;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    sget-object v3, LI3/c;->Encrypted:LI3/c;

    .line 231
    .line 232
    if-ne v2, v3, :cond_c

    .line 233
    .line 234
    goto :goto_6

    .line 235
    :cond_d
    move-object v0, p1

    .line 236
    :goto_6
    move-object v2, v0

    .line 237
    check-cast v2, LI3/e;

    .line 238
    .line 239
    if-nez v2, :cond_10

    .line 240
    .line 241
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 242
    .line 243
    .line 244
    move-result-object p2

    .line 245
    :cond_e
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 246
    .line 247
    .line 248
    move-result v0

    .line 249
    if-eqz v0, :cond_f

    .line 250
    .line 251
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    move-object v2, v0

    .line 256
    check-cast v2, LI3/e;

    .line 257
    .line 258
    invoke-virtual {v2}, LI3/b;->c()LI3/c;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    sget-object v3, LI3/c;->Regular:LI3/c;

    .line 263
    .line 264
    if-ne v2, v3, :cond_e

    .line 265
    .line 266
    move-object p1, v0

    .line 267
    :cond_f
    move-object v2, p1

    .line 268
    check-cast v2, LI3/e;

    .line 269
    .line 270
    if-nez v2, :cond_10

    .line 271
    .line 272
    invoke-static {v1}, Lf7/q;->n0(Ljava/util/List;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    move-object v2, p1

    .line 277
    check-cast v2, LI3/e;

    .line 278
    .line 279
    :cond_10
    return-object v2
.end method

.method public final m(Ljava/util/List;)LI3/c;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "LI3/c;"
        }
    .end annotation

    .line 1
    const-string v0, "upstreams"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 v0, 0x0

    .line 11
    move-object v1, v0

    .line 12
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_8

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Ljava/lang/String;

    .line 23
    .line 24
    const-string v3, "https://"

    .line 25
    .line 26
    const/4 v4, 0x1

    .line 27
    invoke-static {v2, v3, v4}, LN8/o;->I(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    sget-object v2, LI3/c;->DoH:LI3/c;

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    const-string v3, "h3://"

    .line 37
    .line 38
    invoke-static {v2, v3, v4}, LN8/o;->I(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    sget-object v2, LI3/c;->DoH:LI3/c;

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const-string v3, "tls://"

    .line 48
    .line 49
    invoke-static {v2, v3, v4}, LN8/o;->I(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_2

    .line 54
    .line 55
    sget-object v2, LI3/c;->DoT:LI3/c;

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    const-string v3, "sdns://"

    .line 59
    .line 60
    invoke-static {v2, v3, v4}, LN8/o;->I(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    if-eqz v3, :cond_3

    .line 65
    .line 66
    sget-object v2, LI3/c;->Encrypted:LI3/c;

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    const-string v3, "quic://"

    .line 70
    .line 71
    invoke-static {v2, v3, v4}, LN8/o;->I(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_4

    .line 76
    .line 77
    sget-object v2, LI3/c;->DoQ:LI3/c;

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_4
    const-string v3, "udp://"

    .line 81
    .line 82
    invoke-static {v2, v3, v4}, LN8/o;->I(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-eqz v3, :cond_5

    .line 87
    .line 88
    sget-object v2, LI3/c;->Regular:LI3/c;

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_5
    sget-object v3, LG5/e;->n:LG5/e;

    .line 92
    .line 93
    const/4 v4, 0x0

    .line 94
    const/4 v5, 0x2

    .line 95
    invoke-static {v3, v2, v4, v5, v0}, LG5/f;->d(LG5/f;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    if-eqz v2, :cond_6

    .line 100
    .line 101
    sget-object v2, LI3/c;->Regular:LI3/c;

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_6
    move-object v2, v0

    .line 105
    :goto_1
    if-eqz v1, :cond_7

    .line 106
    .line 107
    if-eq v1, v2, :cond_7

    .line 108
    .line 109
    sget-object p1, LI3/c;->Multitypes:LI3/c;

    .line 110
    .line 111
    return-object p1

    .line 112
    :cond_7
    move-object v1, v2

    .line 113
    goto :goto_0

    .line 114
    :cond_8
    return-object v1
.end method

.method public final n()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LI3/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LH3/d;->a:LH3/f;

    .line 2
    .line 3
    invoke-interface {v0}, LH3/f;->N1()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, LH3/d$b;->a:LH3/d$b;

    .line 10
    .line 11
    invoke-virtual {v0}, LH3/d$b;->a()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public final o()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LI3/c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LH3/d;->a:LH3/f;

    .line 2
    .line 3
    invoke-interface {v0}, LH3/f;->w3()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, LH3/d$b;->a:LH3/d$b;

    .line 10
    .line 11
    invoke-virtual {v0}, LH3/d$b;->b()Ljava/util/Map;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public final p(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LH3/d;->c:Lu3/d;

    .line 2
    .line 3
    new-instance v1, LH3/d$i;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LH3/d$i;-><init>(LH3/d;I)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lu3/d;->a(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final q(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LI3/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "newServers"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LH3/d;->c:Lu3/d;

    .line 7
    .line 8
    new-instance v1, LH3/d$j;

    .line 9
    .line 10
    invoke-direct {v1, p1, p0}, LH3/d$j;-><init>(Ljava/util/List;LH3/d;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lu3/d;->a(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final r(LI3/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, LH3/d;->c:Lu3/d;

    .line 2
    .line 3
    new-instance v1, LH3/d$k;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LH3/d$k;-><init>(LH3/d;LI3/b;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lu3/d;->a(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final s(ILjava/lang/String;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LH3/d;->c:Lu3/d;

    .line 7
    .line 8
    new-instance v1, LH3/d$l;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1, p2, p3}, LH3/d$l;-><init>(LH3/d;ILjava/lang/String;Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lu3/d;->a(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final t(Lkotlin/jvm/functions/Function1;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "LI3/b;",
            ">;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LH3/d;->a:LH3/f;

    .line 2
    .line 3
    invoke-virtual {p0}, LH3/d;->n()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v1}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {p1, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, LH3/f;->x3(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
