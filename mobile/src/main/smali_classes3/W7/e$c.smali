.class public final LW7/e$c;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaAnnotationDescriptor.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW7/e;-><init>(LV7/g;LZ7/a;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LA8/O;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LW7/e;


# direct methods
.method public constructor <init>(LW7/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW7/e$c;->e:LW7/e;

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
.method public final a()LA8/O;
    .locals 7

    .line 1
    iget-object v0, p0, LW7/e$c;->e:LW7/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LW7/e;->d()Li8/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, LC8/j;->NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION:LC8/j;

    .line 10
    .line 11
    iget-object v1, p0, LW7/e$c;->e:LW7/e;

    .line 12
    .line 13
    invoke-static {v1}, LW7/e;->e(LW7/e;)LZ7/a;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    filled-new-array {v1}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {v0, v1}, LC8/k;->d(LC8/j;[Ljava/lang/String;)LC8/h;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0

    .line 30
    :cond_0
    sget-object v1, LI7/d;->a:LI7/d;

    .line 31
    .line 32
    iget-object v2, p0, LW7/e$c;->e:LW7/e;

    .line 33
    .line 34
    invoke-static {v2}, LW7/e;->c(LW7/e;)LV7/g;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, LV7/g;->d()LJ7/H;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-interface {v2}, LJ7/H;->o()LG7/h;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    const/4 v5, 0x4

    .line 47
    const/4 v6, 0x0

    .line 48
    const/4 v4, 0x0

    .line 49
    move-object v2, v0

    .line 50
    invoke-static/range {v1 .. v6}, LI7/d;->f(LI7/d;Li8/c;LG7/h;Ljava/lang/Integer;ILjava/lang/Object;)LJ7/e;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    if-nez v1, :cond_2

    .line 55
    .line 56
    iget-object v1, p0, LW7/e$c;->e:LW7/e;

    .line 57
    .line 58
    invoke-static {v1}, LW7/e;->e(LW7/e;)LZ7/a;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-interface {v1}, LZ7/a;->a()LZ7/g;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    if-eqz v1, :cond_1

    .line 67
    .line 68
    iget-object v2, p0, LW7/e$c;->e:LW7/e;

    .line 69
    .line 70
    invoke-static {v2}, LW7/e;->c(LW7/e;)LV7/g;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v2}, LV7/g;->a()LV7/b;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v2}, LV7/b;->n()LV7/i;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-interface {v2, v1}, LV7/i;->a(LZ7/g;)LJ7/e;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    goto :goto_0

    .line 87
    :cond_1
    const/4 v1, 0x0

    .line 88
    :goto_0
    if-nez v1, :cond_2

    .line 89
    .line 90
    iget-object v1, p0, LW7/e$c;->e:LW7/e;

    .line 91
    .line 92
    invoke-static {v1, v0}, LW7/e;->b(LW7/e;Li8/c;)LJ7/e;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    :cond_2
    invoke-interface {v1}, LJ7/e;->r()LA8/O;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW7/e$c;->a()LA8/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
