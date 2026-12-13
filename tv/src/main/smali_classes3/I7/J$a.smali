.class public final LI7/J$a;
.super Lkotlin/jvm/internal/r;
.source "SpecialTypes.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI7/J;->Q0(LJ7/g;)LI7/J;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LI7/G;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LJ7/g;

.field public final synthetic i:LI7/J;


# direct methods
.method public constructor <init>(LJ7/g;LI7/J;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI7/J$a;->e:LJ7/g;

    .line 2
    .line 3
    iput-object p2, p0, LI7/J$a;->i:LI7/J;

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
.method public final a()LI7/G;
    .locals 2

    .line 1
    iget-object v0, p0, LI7/J$a;->e:LJ7/g;

    .line 2
    .line 3
    iget-object v1, p0, LI7/J$a;->i:LI7/J;

    .line 4
    .line 5
    invoke-static {v1}, LI7/J;->P0(LI7/J;)LB6/a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, LB6/a;->invoke()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, LM7/i;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, LJ7/g;->h(LM7/i;)LI7/G;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI7/J$a;->a()LI7/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
