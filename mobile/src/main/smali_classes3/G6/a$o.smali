.class public LG6/a$o;
.super Ljava/lang/Object;
.source "CorePlugin.java"

# interfaces
.implements LF6/l$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG6/a;->y(LF6/l$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LF6/l$c<",
        "Le9/q;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(LF6/l;Le9/r;)V
    .locals 0
    .param p1    # LF6/l;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Le9/r;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    check-cast p2, Le9/q;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LG6/a$o;->b(LF6/l;Le9/q;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(LF6/l;Le9/q;)V
    .locals 6
    .param p1    # LF6/l;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Le9/q;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    invoke-interface {p1}, LF6/l;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-interface {p1, p2}, LF6/l;->E(Le9/r;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p2}, Le9/a;->m()Le9/a;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    instance-of v2, v1, Le9/s;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    check-cast v1, Le9/s;

    .line 17
    .line 18
    invoke-virtual {v1}, Le9/s;->q()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    sget-object v3, LG6/b;->a:LF6/o;

    .line 23
    .line 24
    invoke-interface {p1}, LF6/l;->A()LF6/q;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    sget-object v5, LG6/b$a;->ORDERED:LG6/b$a;

    .line 29
    .line 30
    invoke-virtual {v3, v4, v5}, LF6/o;->d(LF6/q;Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    sget-object v3, LG6/b;->c:LF6/o;

    .line 34
    .line 35
    invoke-interface {p1}, LF6/l;->A()LF6/q;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v3, v4, v2}, LF6/o;->d(LF6/q;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Le9/s;->q()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    add-int/lit8 v2, v2, 0x1

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Le9/s;->s(I)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    sget-object v1, LG6/b;->a:LF6/o;

    .line 57
    .line 58
    invoke-interface {p1}, LF6/l;->A()LF6/q;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    sget-object v3, LG6/b$a;->BULLET:LG6/b$a;

    .line 63
    .line 64
    invoke-virtual {v1, v2, v3}, LF6/o;->d(LF6/q;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    sget-object v1, LG6/b;->b:LF6/o;

    .line 68
    .line 69
    invoke-interface {p1}, LF6/l;->A()LF6/q;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-static {p2}, LG6/a;->k(Le9/r;)I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-virtual {v1, v2, v3}, LF6/o;->d(LF6/q;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    :goto_0
    invoke-interface {p1, p2, v0}, LF6/l;->z(Le9/r;I)V

    .line 85
    .line 86
    .line 87
    invoke-interface {p1, p2}, LF6/l;->x(Le9/r;)Z

    .line 88
    .line 89
    .line 90
    move-result p2

    .line 91
    if-eqz p2, :cond_1

    .line 92
    .line 93
    invoke-interface {p1}, LF6/l;->t()V

    .line 94
    .line 95
    .line 96
    :cond_1
    return-void
.end method
