.class public final LE7/x$d$a;
.super Lkotlin/jvm/internal/r;
.source "MemberDeserializer.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE7/x$d;->a()LH7/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lw7/g<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LE7/x;

.field public final synthetic i:Ll7/n;

.field public final synthetic j:LG7/j;


# direct methods
.method public constructor <init>(LE7/x;Ll7/n;LG7/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE7/x$d$a;->e:LE7/x;

    .line 2
    .line 3
    iput-object p2, p0, LE7/x$d$a;->i:Ll7/n;

    .line 4
    .line 5
    iput-object p3, p0, LE7/x$d$a;->j:LG7/j;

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
.method public final a()Lw7/g;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lw7/g<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LE7/x$d$a;->e:LE7/x;

    .line 2
    .line 3
    invoke-static {v0}, LE7/x;->b(LE7/x;)LE7/m;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, LE7/m;->e()LR6/m;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, LE7/x;->a(LE7/x;LR6/m;)LE7/A;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LE7/x$d$a;->e:LE7/x;

    .line 19
    .line 20
    invoke-static {v1}, LE7/x;->b(LE7/x;)LE7/m;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, LE7/m;->c()LE7/k;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, LE7/k;->d()LE7/c;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-object v2, p0, LE7/x$d$a;->i:Ll7/n;

    .line 33
    .line 34
    iget-object v3, p0, LE7/x$d$a;->j:LG7/j;

    .line 35
    .line 36
    invoke-virtual {v3}, LU6/C;->getReturnType()LI7/G;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    const-string v4, "getReturnType(...)"

    .line 41
    .line 42
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v1, v0, v2, v3}, LE7/c;->j(LE7/A;Ll7/n;LI7/G;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Lw7/g;

    .line 50
    .line 51
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LE7/x$d$a;->a()Lw7/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
