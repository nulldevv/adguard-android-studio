.class public final Lw8/x$e$a;
.super Lkotlin/jvm/internal/r;
.source "MemberDeserializer.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw8/x$e;->a()Lz8/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lo8/g<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lw8/x;

.field public final synthetic i:Ld8/n;

.field public final synthetic j:Ly8/j;


# direct methods
.method public constructor <init>(Lw8/x;Ld8/n;Ly8/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw8/x$e$a;->e:Lw8/x;

    .line 2
    .line 3
    iput-object p2, p0, Lw8/x$e$a;->i:Ld8/n;

    .line 4
    .line 5
    iput-object p3, p0, Lw8/x$e$a;->j:Ly8/j;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lo8/g;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lo8/g<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw8/x$e$a;->e:Lw8/x;

    .line 2
    .line 3
    invoke-static {v0}, Lw8/x;->b(Lw8/x;)Lw8/m;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lw8/m;->e()LJ7/m;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Lw8/x;->a(Lw8/x;LJ7/m;)Lw8/A;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lw8/x$e$a;->e:Lw8/x;

    .line 19
    .line 20
    invoke-static {v1}, Lw8/x;->b(Lw8/x;)Lw8/m;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Lw8/m;->c()Lw8/k;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Lw8/k;->d()Lw8/c;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-object v2, p0, Lw8/x$e$a;->i:Ld8/n;

    .line 33
    .line 34
    iget-object v3, p0, Lw8/x$e$a;->j:Ly8/j;

    .line 35
    .line 36
    invoke-virtual {v3}, LM7/C;->getReturnType()LA8/G;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    const-string v4, "getReturnType(...)"

    .line 41
    .line 42
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v1, v0, v2, v3}, Lw8/c;->c(Lw8/A;Ld8/n;LA8/G;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Lo8/g;

    .line 50
    .line 51
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw8/x$e$a;->a()Lo8/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
