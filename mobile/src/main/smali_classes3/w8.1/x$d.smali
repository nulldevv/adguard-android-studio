.class public final Lw8/x$d;
.super Lkotlin/jvm/internal/r;
.source "MemberDeserializer.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw8/x;->l(Ld8/n;)LJ7/V;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lz8/j<",
        "+",
        "Lo8/g<",
        "*>;>;>;"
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
    iput-object p1, p0, Lw8/x$d;->e:Lw8/x;

    .line 2
    .line 3
    iput-object p2, p0, Lw8/x$d;->i:Ld8/n;

    .line 4
    .line 5
    iput-object p3, p0, Lw8/x$d;->j:Ly8/j;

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
.method public final a()Lz8/j;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz8/j<",
            "Lo8/g<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw8/x$d;->e:Lw8/x;

    .line 2
    .line 3
    invoke-static {v0}, Lw8/x;->b(Lw8/x;)Lw8/m;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lw8/m;->h()Lz8/n;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lw8/x$d$a;

    .line 12
    .line 13
    iget-object v2, p0, Lw8/x$d;->e:Lw8/x;

    .line 14
    .line 15
    iget-object v3, p0, Lw8/x$d;->i:Ld8/n;

    .line 16
    .line 17
    iget-object v4, p0, Lw8/x$d;->j:Ly8/j;

    .line 18
    .line 19
    invoke-direct {v1, v2, v3, v4}, Lw8/x$d$a;-><init>(Lw8/x;Ld8/n;Ly8/j;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, v1}, Lz8/n;->a(Lt7/a;)Lz8/j;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw8/x$d;->a()Lz8/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
