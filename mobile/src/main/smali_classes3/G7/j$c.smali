.class public final LG7/j$c;
.super Lkotlin/jvm/internal/r;
.source "ReflectionTypes.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG7/j;-><init>(LJ7/H;LJ7/K;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lt8/h;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LJ7/H;


# direct methods
.method public constructor <init>(LJ7/H;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG7/j$c;->e:LJ7/H;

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
.method public final a()Lt8/h;
    .locals 2

    .line 1
    iget-object v0, p0, LG7/j$c;->e:LJ7/H;

    .line 2
    .line 3
    sget-object v1, LG7/k;->v:Li8/c;

    .line 4
    .line 5
    invoke-interface {v0, v1}, LJ7/H;->n0(Li8/c;)LJ7/Q;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, LJ7/Q;->p()Lt8/h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG7/j$c;->a()Lt8/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
