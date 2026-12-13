.class public final LE7/x$e;
.super Lkotlin/jvm/internal/r;
.source "MemberDeserializer.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE7/x;->l(Ll7/n;)LR6/V;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LH7/j<",
        "+",
        "Lw7/g<",
        "*>;>;>;"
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
    iput-object p1, p0, LE7/x$e;->e:LE7/x;

    .line 2
    .line 3
    iput-object p2, p0, LE7/x$e;->i:Ll7/n;

    .line 4
    .line 5
    iput-object p3, p0, LE7/x$e;->j:LG7/j;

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
.method public final a()LH7/j;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LH7/j<",
            "Lw7/g<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LE7/x$e;->e:LE7/x;

    .line 2
    .line 3
    invoke-static {v0}, LE7/x;->b(LE7/x;)LE7/m;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LE7/m;->h()LH7/n;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, LE7/x$e$a;

    .line 12
    .line 13
    iget-object v2, p0, LE7/x$e;->e:LE7/x;

    .line 14
    .line 15
    iget-object v3, p0, LE7/x$e;->i:Ll7/n;

    .line 16
    .line 17
    iget-object v4, p0, LE7/x$e;->j:LG7/j;

    .line 18
    .line 19
    invoke-direct {v1, v2, v3, v4}, LE7/x$e$a;-><init>(LE7/x;Ll7/n;LG7/j;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, v1}, LH7/n;->d(LB6/a;)LH7/j;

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
    invoke-virtual {p0}, LE7/x$e;->a()LH7/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
