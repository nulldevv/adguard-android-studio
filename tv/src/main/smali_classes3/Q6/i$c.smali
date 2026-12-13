.class public final LQ6/i$c;
.super Lkotlin/jvm/internal/r;
.source "JvmBuiltInsCustomizer.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQ6/i;-><init>(LR6/H;LH7/n;LB6/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LI7/O;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LQ6/i;

.field public final synthetic i:LH7/n;


# direct methods
.method public constructor <init>(LQ6/i;LH7/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ6/i$c;->e:LQ6/i;

    .line 2
    .line 3
    iput-object p2, p0, LQ6/i$c;->i:LH7/n;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()LI7/O;
    .locals 5

    .line 1
    iget-object v0, p0, LQ6/i$c;->e:LQ6/i;

    .line 2
    .line 3
    invoke-static {v0}, LQ6/i;->h(LQ6/i;)LQ6/f$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LQ6/f$b;->a()LR6/H;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, LQ6/e;->d:LQ6/e$b;

    .line 12
    .line 13
    invoke-virtual {v1}, LQ6/e$b;->a()Lq7/b;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v2, LR6/K;

    .line 18
    .line 19
    iget-object v3, p0, LQ6/i$c;->i:LH7/n;

    .line 20
    .line 21
    iget-object v4, p0, LQ6/i$c;->e:LQ6/i;

    .line 22
    .line 23
    invoke-static {v4}, LQ6/i;->h(LQ6/i;)LQ6/f$b;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {v4}, LQ6/f$b;->a()LR6/H;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-direct {v2, v3, v4}, LR6/K;-><init>(LH7/n;LR6/H;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0, v1, v2}, LR6/x;->c(LR6/H;Lq7/b;LR6/K;)LR6/e;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v0}, LR6/e;->r()LI7/O;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LQ6/i$c;->a()LI7/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
