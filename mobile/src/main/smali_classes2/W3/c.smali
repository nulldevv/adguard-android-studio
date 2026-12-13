.class public abstract LW3/c;
.super Ljava/lang/Object;
.source "CommonRespawnConfigurator.kt"

# interfaces
.implements LW3/e;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008&\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000cJ\u000f\u0010\u000f\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u000cJ\u000f\u0010\u0010\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u000cJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$\u00a2\u0006\u0004\u0008 \u0010!J\u001f\u0010#\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$\u00a2\u0006\u0004\u0008#\u0010$J\u001f\u0010&\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$\u00a2\u0006\u0004\u0008&\u0010\'J\u000f\u0010)\u001a\u00020(H$\u00a2\u0006\u0004\u0008)\u0010*J\u001f\u0010,\u001a\u00020+2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$\u00a2\u0006\u0004\u0008,\u0010-J\u001f\u0010/\u001a\u00020.2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$\u00a2\u0006\u0004\u0008/\u00100J\u000f\u00102\u001a\u000201H$\u00a2\u0006\u0004\u00082\u00103J\u000f\u00104\u001a\u00020\nH$\u00a2\u0006\u0004\u00084\u0010\u000cJ\u001f\u00106\u001a\u0002052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$\u00a2\u0006\u0004\u00086\u00107J\u001f\u00109\u001a\u0002082\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$\u00a2\u0006\u0004\u00089\u0010:J\u001f\u0010<\u001a\u00020;2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H$\u00a2\u0006\u0004\u0008<\u0010=R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010>\u001a\u0004\u0008?\u0010@R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010A\u001a\u0004\u0008B\u0010CR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010DR\u001a\u0010F\u001a\u00020\u00028\u0004X\u0084D\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010>\u001a\u0004\u0008E\u0010@\u00a8\u0006G"
    }
    d2 = {
        "LW3/c;",
        "LW3/e;",
        "",
        "name",
        "Lv3/g;",
        "requisite",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Ljava/lang/String;Lv3/g;Lm3/N;)V",
        "Le7/E;",
        "b",
        "()V",
        "c",
        "d",
        "e",
        "a",
        "Lv3/e;",
        "bundle",
        "Ll4/c;",
        "j",
        "(Lv3/e;Lv3/g;)Ll4/c;",
        "Lp4/d;",
        "s",
        "(Lv3/e;Lv3/g;)Lp4/d;",
        "Lq4/a;",
        "t",
        "(Lv3/e;Lv3/g;)Lq4/a;",
        "Lp4/a;",
        "n",
        "(Lv3/e;Lv3/g;)Lp4/a;",
        "Ln4/g;",
        "o",
        "(Lv3/e;Lv3/g;)Ln4/g;",
        "Ln4/j;",
        "q",
        "(Lv3/e;Lv3/g;)Ln4/j;",
        "Lo4/b;",
        "r",
        "(Lv3/e;Lv3/g;)Lo4/b;",
        "LF5/d;",
        "m",
        "()LF5/d;",
        "Ln4/h;",
        "p",
        "(Lv3/e;Lv3/g;)Ln4/h;",
        "Lm4/a;",
        "l",
        "(Lv3/e;Lv3/g;)Lm4/a;",
        "LC3/f;",
        "k",
        "()LC3/f;",
        "w",
        "LJ3/s;",
        "g",
        "(Lv3/e;Lv3/g;)LJ3/s;",
        "LJ3/v;",
        "h",
        "(Lv3/e;Lv3/g;)LJ3/v;",
        "LJ3/x;",
        "i",
        "(Lv3/e;Lv3/g;)LJ3/x;",
        "Ljava/lang/String;",
        "getName",
        "()Ljava/lang/String;",
        "Lv3/g;",
        "u",
        "()Lv3/g;",
        "Lm3/N;",
        "v",
        "_bootScopeName",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lv3/g;

.field public final c:Lm3/N;

.field public final d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lv3/g;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "requisite"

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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LW3/c;->a:Ljava/lang/String;

    .line 20
    .line 21
    iput-object p2, p0, LW3/c;->b:Lv3/g;

    .line 22
    .line 23
    iput-object p3, p0, LW3/c;->c:Lm3/N;

    .line 24
    .line 25
    invoke-static {}, Ll3/e;->a()V

    .line 26
    .line 27
    .line 28
    const-string p1, "boot"

    .line 29
    .line 30
    iput-object p1, p0, LW3/c;->d:Ljava/lang/String;

    .line 31
    .line 32
    return-void
.end method

.method public static final synthetic f(LW3/c;)Lm3/N;
    .locals 0

    .line 1
    iget-object p0, p0, LW3/c;->c:Lm3/N;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a()V
    .locals 0

    .line 1
    return-void
.end method

.method public b()V
    .locals 8

    .line 1
    sget-object v7, Lv3/d;->a:Lv3/d;

    .line 2
    .line 3
    invoke-virtual {p0}, LW3/c;->u()Lv3/g;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v4, LW3/c$a;

    .line 8
    .line 9
    invoke-direct {v4, p0}, LW3/c$a;-><init>(LW3/c;)V

    .line 10
    .line 11
    .line 12
    const/4 v5, 0x2

    .line 13
    const/4 v6, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x1

    .line 16
    move-object v0, v7

    .line 17
    invoke-static/range {v0 .. v6}, Lv3/d;->h(Lv3/d;Lv3/g;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    const-class v0, Lm3/N;

    .line 21
    .line 22
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v7, v0, v1}, Lv3/d;->f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, LW3/c;->c:Lm3/N;

    .line 32
    .line 33
    if-ne v0, v1, :cond_0

    .line 34
    .line 35
    invoke-virtual {p0}, LW3/c;->u()Lv3/g;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object v1, p0, LW3/c;->d:Ljava/lang/String;

    .line 40
    .line 41
    new-instance v2, LW3/c$b;

    .line 42
    .line 43
    invoke-direct {v2, p0}, LW3/c$b;-><init>(LW3/c;)V

    .line 44
    .line 45
    .line 46
    const/4 v3, 0x1

    .line 47
    invoke-virtual {v7, v0, v1, v3, v2}, Lv3/d;->g(Lv3/g;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string v1, "Boot DI has a different Threading instance: keep one Threading through respawn"

    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw v0
.end method

.method public c()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LW3/c;->w()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 5
    .line 6
    const-class v1, LC3/o;

    .line 7
    .line 8
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-virtual {v0, v1, v2}, Lv3/d;->f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, LC3/o;

    .line 18
    .line 19
    invoke-virtual {v0}, LC3/o;->a()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public d()V
    .locals 7

    .line 1
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 2
    .line 3
    invoke-virtual {p0}, LW3/c;->u()Lv3/g;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v4, LW3/c$c;

    .line 8
    .line 9
    invoke-direct {v4, p0}, LW3/c$c;-><init>(LW3/c;)V

    .line 10
    .line 11
    .line 12
    const/4 v5, 0x2

    .line 13
    const/4 v6, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-static/range {v0 .. v6}, Lv3/d;->h(Lv3/d;Lv3/g;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public e()V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract g(Lv3/e;Lv3/g;)LJ3/s;
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/c;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract h(Lv3/e;Lv3/g;)LJ3/v;
.end method

.method public abstract i(Lv3/e;Lv3/g;)LJ3/x;
.end method

.method public abstract j(Lv3/e;Lv3/g;)Ll4/c;
.end method

.method public abstract k()LC3/f;
.end method

.method public abstract l(Lv3/e;Lv3/g;)Lm4/a;
.end method

.method public abstract m()LF5/d;
.end method

.method public abstract n(Lv3/e;Lv3/g;)Lp4/a;
.end method

.method public abstract o(Lv3/e;Lv3/g;)Ln4/g;
.end method

.method public abstract p(Lv3/e;Lv3/g;)Ln4/h;
.end method

.method public abstract q(Lv3/e;Lv3/g;)Ln4/j;
.end method

.method public abstract r(Lv3/e;Lv3/g;)Lo4/b;
.end method

.method public abstract s(Lv3/e;Lv3/g;)Lp4/d;
.end method

.method public abstract t(Lv3/e;Lv3/g;)Lq4/a;
.end method

.method public u()Lv3/g;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/c;->b:Lv3/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public final v()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/c;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract w()V
.end method
