.class public final Lo4/b$a;
.super Ljava/lang/Object;
.source "PreferencesAdapter.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static a(Lo4/b;Le4/c;Lx5/e$a;)Lx5/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lx5/e;",
            ">(",
            "Lo4/b;",
            "Le4/c;",
            "Lx5/e$a<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "companion"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lo4/b$a$a;

    .line 12
    .line 13
    invoke-direct {v0, p2}, Lo4/b$a$a;-><init>(Lx5/e$a;)V

    .line 14
    .line 15
    .line 16
    const/4 p2, 0x0

    .line 17
    invoke-interface {p0, p1, p2, v0}, Lo4/b;->r(Le4/c;Lx5/e;Lkotlin/jvm/functions/Function1;)Lx5/e;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static b(Lo4/b;Le4/c;Lkotlin/jvm/functions/Function1;)Le4/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lx5/e;",
            ">(",
            "Lo4/b;",
            "Le4/c;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "+TT;>;)",
            "Le4/a<",
            "TT;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "converter"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, p1}, Lo4/b;->l(Le4/c;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    sget-object p0, Le4/a$a;->a:Le4/a$a;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    new-instance v0, Lkotlin/jvm/internal/G;

    .line 21
    .line 22
    invoke-direct {v0}, Lkotlin/jvm/internal/G;-><init>()V

    .line 23
    .line 24
    .line 25
    new-instance v1, Lo4/b$a$c;

    .line 26
    .line 27
    invoke-direct {v1, v0, p2}, Lo4/b$a$c;-><init>(Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;)V

    .line 28
    .line 29
    .line 30
    const/4 p2, 0x0

    .line 31
    invoke-interface {p0, p1, p2, v1}, Lo4/b;->r(Le4/c;Lx5/e;Lkotlin/jvm/functions/Function1;)Lx5/e;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-eqz p0, :cond_1

    .line 36
    .line 37
    new-instance p1, Le4/a$b;

    .line 38
    .line 39
    invoke-direct {p1, p0}, Le4/a$b;-><init>(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iget-object p0, v0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p0, Ljava/lang/Integer;

    .line 46
    .line 47
    if-eqz p0, :cond_2

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    new-instance p1, Le4/a$c;

    .line 54
    .line 55
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-direct {p1, p0}, Le4/a$c;-><init>(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    sget-object p1, Le4/a$a;->a:Le4/a$a;

    .line 64
    .line 65
    :goto_0
    return-object p1
.end method

.method public static c(Lo4/b;Le4/c;Lx5/e$a;)Le4/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lx5/e;",
            ">(",
            "Lo4/b;",
            "Le4/c;",
            "Lx5/e$a<",
            "TT;>;)",
            "Le4/a<",
            "TT;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "companion"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lo4/b$a$b;

    .line 12
    .line 13
    invoke-direct {v0, p2}, Lo4/b$a$b;-><init>(Lx5/e$a;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0, p1, v0}, Lo4/b;->k(Le4/c;Lkotlin/jvm/functions/Function1;)Le4/a;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method
