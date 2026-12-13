.class public final LE0/b$e;
.super Lkotlin/jvm/internal/r;
.source "PlusManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE0/b;->B0()LH0/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LH0/i;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LH0/i;",
        "a",
        "()LH0/i;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LE0/b;


# direct methods
.method public constructor <init>(LE0/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE0/b$e;->e:LE0/b;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()LH0/i;
    .locals 4

    .line 1
    iget-object v0, p0, LE0/b$e;->e:LE0/b;

    .line 2
    .line 3
    invoke-static {v0}, LE0/b;->z0(LE0/b;)LH0/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LH0/e;->b()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, LE0/b$e;->e:LE0/b;

    .line 14
    .line 15
    invoke-static {v1}, LE0/b;->O0(LE0/b;)Lp2/e;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sget-object v2, LE0/a$c;->a:LE0/a$c;

    .line 20
    .line 21
    const-class v3, LE0/a$c;

    .line 22
    .line 23
    invoke-static {v3}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-interface {v1, v3, v2}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    if-eqz v0, :cond_2

    .line 31
    .line 32
    iget-object v1, p0, LE0/b$e;->e:LE0/b;

    .line 33
    .line 34
    invoke-static {v1}, LE0/b;->S1(LE0/b;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget-object v2, p0, LE0/b$e;->e:LE0/b;

    .line 39
    .line 40
    monitor-enter v1

    .line 41
    :try_start_0
    invoke-static {v2}, LE0/b;->R1(LE0/b;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_1

    .line 54
    .line 55
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    check-cast v3, LE0/a$d;

    .line 60
    .line 61
    invoke-interface {v3}, LE0/a$d;->z0()V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :catchall_0
    move-exception v0

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    sget-object v2, Lm6/E;->a:Lm6/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    .line 69
    monitor-exit v1

    .line 70
    goto :goto_2

    .line 71
    :goto_1
    monitor-exit v1

    .line 72
    throw v0

    .line 73
    :cond_2
    :goto_2
    iget-object v1, p0, LE0/b$e;->e:LE0/b;

    .line 74
    .line 75
    if-eqz v0, :cond_3

    .line 76
    .line 77
    sget-object v0, LE0/a$a$b$a;->a:LE0/a$a$b$a;

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_3
    sget-object v0, LE0/a$a$a;->a:LE0/a$a$a;

    .line 81
    .line 82
    :goto_3
    const/4 v2, 0x2

    .line 83
    const/4 v3, 0x0

    .line 84
    invoke-static {v1, v0, v3, v2, v3}, LE0/b;->Z1(LE0/b;LE0/a$a;LE0/a$e;ILjava/lang/Object;)LH0/i;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LE0/b$e;->a()LH0/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
