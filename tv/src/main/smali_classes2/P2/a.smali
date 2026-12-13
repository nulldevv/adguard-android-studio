.class public abstract LP2/a;
.super Ljava/lang/Object;
.source "BaseUpdatableModule.kt"

# interfaces
.implements LP2/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP2/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008&\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0019\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007B\u0019\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0006\u0010\nJ1\u0010\u0011\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r0\u000b2\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000fH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J1\u0010\u0014\u001a\u00020\r2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r0\u000b2\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000fH\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001b"
    }
    d2 = {
        "LP2/a;",
        "LP2/b;",
        "",
        "name",
        "Lr2/f;",
        "keeper",
        "<init>",
        "(Ljava/lang/String;Lr2/f;)V",
        "Lp2/M;",
        "threading",
        "(Ljava/lang/String;Lp2/M;)V",
        "Lkotlin/Function1;",
        "LP2/d;",
        "Lm6/E;",
        "stateListener",
        "Lkotlin/Function0;",
        "finish",
        "z0",
        "(Lkotlin/jvm/functions/Function1;LB6/a;)V",
        "progressListener",
        "U1",
        "c",
        "Ljava/lang/String;",
        "d",
        "Lr2/f;",
        "e",
        "a",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LP2/a$a;

.field public static final f:LF2/n;


# instance fields
.field public final c:Ljava/lang/String;

.field public final d:Lr2/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LP2/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LP2/a$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LP2/a;->e:LP2/a$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, LP2/a;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LP2/a;->f:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lp2/M;)V
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threading"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v0, Lr2/f;

    invoke-direct {v0, p2}, Lr2/f;-><init>(Lp2/M;)V

    invoke-direct {p0, p1, v0}, LP2/a;-><init>(Ljava/lang/String;Lr2/f;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lr2/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LP2/a;->c:Ljava/lang/String;

    .line 3
    iput-object p2, p0, LP2/a;->d:Lr2/f;

    return-void
.end method

.method public static final synthetic R1()LP2/a$a;
    .locals 1

    .line 1
    sget-object v0, LP2/a;->e:LP2/a$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic S1()LF2/n;
    .locals 1

    .line 1
    sget-object v0, LP2/a;->f:LF2/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic T1(LP2/a;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LP2/a;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final U1(Lkotlin/jvm/functions/Function1;LB6/a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LP2/d;",
            "Lm6/E;",
            ">;",
            "LB6/a<",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LP2/a;->d:Lr2/f;

    .line 2
    .line 3
    iget-object v1, p0, LP2/a;->c:Ljava/lang/String;

    .line 4
    .line 5
    new-instance v2, Lkotlin/jvm/internal/J;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    invoke-direct {v2, v3}, Lkotlin/jvm/internal/J;-><init>(I)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0}, LP2/b;->O0()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    new-instance v4, Ljava/util/ArrayList;

    .line 16
    .line 17
    const/16 v5, 0xa

    .line 18
    .line 19
    invoke-static {v3, v5}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_0

    .line 35
    .line 36
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    check-cast v5, LB6/a;

    .line 41
    .line 42
    new-instance v6, LP2/a$b;

    .line 43
    .line 44
    invoke-direct {v6, v5, p1, p2, p0}, LP2/a$b;-><init>(LB6/a;Lkotlin/jvm/functions/Function1;LB6/a;LP2/a;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v6}, Lr2/j;->a(Lkotlin/jvm/functions/Function1;)Lr2/h;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    const/4 p1, 0x0

    .line 56
    new-array p1, p1, [Lr2/h;

    .line 57
    .line 58
    invoke-interface {v4, p1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {v2, p1}, Lkotlin/jvm/internal/J;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    new-instance p1, LP2/a$c;

    .line 66
    .line 67
    invoke-direct {p1, p2}, LP2/a$c;-><init>(LB6/a;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p1}, Lr2/j;->b(Lkotlin/jvm/functions/Function1;)Lr2/h;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {v2, p1}, Lkotlin/jvm/internal/J;->a(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2}, Lkotlin/jvm/internal/J;->c()I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    new-array p1, p1, [Lr2/h;

    .line 82
    .line 83
    invoke-virtual {v2, p1}, Lkotlin/jvm/internal/J;->d([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, [Lr2/h;

    .line 88
    .line 89
    invoke-virtual {v0, v1, p1}, Lr2/f;->f(Ljava/lang/String;[Lr2/h;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public z0(Lkotlin/jvm/functions/Function1;LB6/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LP2/d;",
            "Lm6/E;",
            ">;",
            "LB6/a<",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "stateListener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "finish"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lp2/j;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-direct {v0, v1}, Lp2/j;-><init>(I)V

    .line 15
    .line 16
    .line 17
    new-instance v1, LP2/a$d;

    .line 18
    .line 19
    invoke-direct {v1, p2, v0}, LP2/a$d;-><init>(LB6/a;Lp2/j;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1, v1}, LP2/a;->U1(Lkotlin/jvm/functions/Function1;LB6/a;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lp2/j;->a()V

    .line 26
    .line 27
    .line 28
    return-void
.end method
