.class public final LV7/h;
.super Ljava/lang/Object;
.source "resolvers.kt"

# interfaces
.implements LV7/k;


# instance fields
.field public final a:LV7/g;

.field public final b:LJ7/m;

.field public final c:I

.field public final d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "LZ7/y;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lz8/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz8/h<",
            "LZ7/y;",
            "LW7/n;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LV7/g;LJ7/m;LZ7/z;I)V
    .locals 1

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "containingDeclaration"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "typeParameterOwner"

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
    iput-object p1, p0, LV7/h;->a:LV7/g;

    .line 20
    .line 21
    iput-object p2, p0, LV7/h;->b:LJ7/m;

    .line 22
    .line 23
    iput p4, p0, LV7/h;->c:I

    .line 24
    .line 25
    invoke-interface {p3}, LZ7/z;->getTypeParameters()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-static {p2}, LK8/a;->d(Ljava/lang/Iterable;)Ljava/util/Map;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    iput-object p2, p0, LV7/h;->d:Ljava/util/Map;

    .line 34
    .line 35
    invoke-virtual {p1}, LV7/g;->e()Lz8/n;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance p2, LV7/h$a;

    .line 40
    .line 41
    invoke-direct {p2, p0}, LV7/h$a;-><init>(LV7/h;)V

    .line 42
    .line 43
    .line 44
    invoke-interface {p1, p2}, Lz8/n;->i(Lkotlin/jvm/functions/Function1;)Lz8/h;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iput-object p1, p0, LV7/h;->e:Lz8/h;

    .line 49
    .line 50
    return-void
.end method

.method public static final synthetic b(LV7/h;)LV7/g;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/h;->a:LV7/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(LV7/h;)LJ7/m;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/h;->b:LJ7/m;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(LV7/h;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/h;->d:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(LV7/h;)I
    .locals 0

    .line 1
    iget p0, p0, LV7/h;->c:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public a(LZ7/y;)LJ7/g0;
    .locals 1

    .line 1
    const-string v0, "javaTypeParameter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LV7/h;->e:Lz8/h;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, LW7/n;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v0, p0, LV7/h;->a:LV7/g;

    .line 18
    .line 19
    invoke-virtual {v0}, LV7/g;->f()LV7/k;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0, p1}, LV7/k;->a(LZ7/y;)LJ7/g0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :goto_0
    return-object v0
.end method
