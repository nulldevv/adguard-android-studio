.class public final LP/b$b;
.super Lkotlin/jvm/internal/r;
.source "TempDatabaseAdapter.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP/b;-><init>(Ll4/c;Le4/f;Lm3/N;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lh4/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lh4/b;",
        "a",
        "()Lh4/b;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LP/b;


# direct methods
.method public constructor <init>(LP/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP/b$b;->e:LP/b;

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
.method public final a()Lh4/b;
    .locals 5

    .line 1
    iget-object v0, p0, LP/b$b;->e:LP/b;

    .line 2
    .line 3
    invoke-static {v0}, LP/b;->f(LP/b;)Ll4/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ll4/c;->s()Ll4/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "databases"

    .line 12
    .line 13
    invoke-interface {v0, v1}, Ll4/e;->b(Ljava/lang/String;)Ll4/e;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "impex_virtual.db"

    .line 18
    .line 19
    invoke-interface {v0, v1}, Ll4/e;->b(Ljava/lang/String;)Ll4/e;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Lh4/c;

    .line 24
    .line 25
    invoke-direct {v1, v0}, Lh4/c;-><init>(Ll4/e;)V

    .line 26
    .line 27
    .line 28
    new-instance v0, Lh4/b;

    .line 29
    .line 30
    iget-object v2, p0, LP/b$b;->e:LP/b;

    .line 31
    .line 32
    invoke-static {v2}, LP/b;->f(LP/b;)Ll4/c;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iget-object v3, p0, LP/b$b;->e:LP/b;

    .line 37
    .line 38
    invoke-static {v3}, LP/b;->i(LP/b;)Le4/f;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    iget-object v4, p0, LP/b$b;->e:LP/b;

    .line 43
    .line 44
    invoke-static {v4}, LP/b;->n(LP/b;)Lm3/N;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    invoke-direct {v0, v1, v2, v3, v4}, Lh4/b;-><init>(Lh4/c;Ll4/c;Le4/f;Lm3/N;)V

    .line 49
    .line 50
    .line 51
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LP/b$b;->a()Lh4/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
