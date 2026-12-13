.class public final Ls0/a;
.super Ln4/a;
.source "Adaptation_N100.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls0/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u0000 \u00112\u00020\u0001:\u0001\u000bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Ls0/a;",
        "Ln4/a;",
        "Ln4/g;",
        "adapterFactory",
        "Landroid/content/Context;",
        "context",
        "LX3/c;",
        "jsonSerializer",
        "<init>",
        "(Ln4/g;Landroid/content/Context;LX3/c;)V",
        "Ln4/b;",
        "a",
        "()Ln4/b;",
        "d",
        "Landroid/content/Context;",
        "e",
        "LX3/c;",
        "f",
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
.field public static final f:Ls0/a$a;

.field public static final g:Le4/d;


# instance fields
.field public final d:Landroid/content/Context;

.field public final e:LX3/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ls0/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ls0/a$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ls0/a;->f:Ls0/a$a;

    .line 8
    .line 9
    new-instance v0, Le4/d;

    .line 10
    .line 11
    const-string v1, "hidden_home_cards"

    .line 12
    .line 13
    invoke-direct {v0, v1}, Le4/d;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Ls0/a;->g:Le4/d;

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>(Ln4/g;Landroid/content/Context;LX3/c;)V
    .locals 1

    .line 1
    const-string v0, "adapterFactory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "jsonSerializer"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1}, Ln4/a;-><init>(Ln4/g;)V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, Ls0/a;->d:Landroid/content/Context;

    .line 20
    .line 21
    iput-object p3, p0, Ls0/a;->e:LX3/c;

    .line 22
    .line 23
    return-void
.end method

.method public static final synthetic d(Ls0/a;)LX3/c;
    .locals 0

    .line 1
    iget-object p0, p0, Ls0/a;->e:LX3/c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a()Ln4/b;
    .locals 7

    .line 1
    invoke-virtual {p0}, Ln4/a;->c()Ln4/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lo4/c$a;

    .line 6
    .line 7
    const-string v2, "base"

    .line 8
    .line 9
    iget-object v3, p0, Ls0/a;->d:Landroid/content/Context;

    .line 10
    .line 11
    invoke-direct {v1, v2, v3}, Lo4/c$a;-><init>(Ljava/lang/String;Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Ln4/g;->e(Lo4/c;)Lo4/b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget-object v1, Ls0/a;->g:Le4/d;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-interface {v0, v1, v2}, Lo4/b;->n(Le4/c;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    sget-object v0, Ln4/b$a;->a:Ln4/b$a;

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_0
    iget-object v2, p0, Ls0/a;->e:LX3/c;

    .line 31
    .line 32
    sget-object v3, Ls0/a$c;->e:Ls0/a$c;

    .line 33
    .line 34
    invoke-interface {v2, v1, v3}, LX3/c;->a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Ljava/util/List;

    .line 39
    .line 40
    if-nez v1, :cond_1

    .line 41
    .line 42
    new-instance v0, Ln4/b$c;

    .line 43
    .line 44
    const-string v1, "The stored hidden home cards cannot be read"

    .line 45
    .line 46
    invoke-direct {v0, v1}, Ln4/b$c;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-object v0

    .line 50
    :cond_1
    new-instance v2, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-eqz v4, :cond_3

    .line 64
    .line 65
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    move-object v5, v4

    .line 70
    check-cast v5, Ljava/lang/Number;

    .line 71
    .line 72
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    const/4 v6, 0x5

    .line 77
    if-ne v5, v6, :cond_2

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-ne v3, v1, :cond_4

    .line 93
    .line 94
    sget-object v0, Ln4/b$a;->a:Ln4/b$a;

    .line 95
    .line 96
    return-object v0

    .line 97
    :cond_4
    sget-object v1, Ls0/a;->g:Le4/d;

    .line 98
    .line 99
    invoke-static {v2}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    new-instance v3, Ls0/a$b;

    .line 104
    .line 105
    invoke-direct {v3, p0}, Ls0/a$b;-><init>(Ls0/a;)V

    .line 106
    .line 107
    .line 108
    invoke-interface {v0, v1, v2, v3}, Lo4/b;->i(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 109
    .line 110
    .line 111
    sget-object v0, Ln4/b$a;->a:Ln4/b$a;

    .line 112
    .line 113
    return-object v0
.end method
