.class public final LO6/j$c;
.super Lkotlin/jvm/internal/r;
.source "ReflectionTypes.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO6/j;-><init>(LR6/H;LR6/K;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LB7/h;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LR6/H;


# direct methods
.method public constructor <init>(LR6/H;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO6/j$c;->e:LR6/H;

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
.method public final a()LB7/h;
    .locals 2

    .line 1
    iget-object v0, p0, LO6/j$c;->e:LR6/H;

    .line 2
    .line 3
    sget-object v1, LO6/k;->v:Lq7/c;

    .line 4
    .line 5
    invoke-interface {v0, v1}, LR6/H;->r0(Lq7/c;)LR6/Q;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, LR6/Q;->o()LB7/h;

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
    invoke-virtual {p0}, LO6/j$c;->a()LB7/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
