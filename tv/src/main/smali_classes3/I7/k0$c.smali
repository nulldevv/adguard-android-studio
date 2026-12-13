.class public final LI7/k0$c;
.super Lkotlin/jvm/internal/r;
.source "TypeParameterUpperBoundEraser.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI7/k0;-><init>(LI7/x;LI7/j0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LK7/h;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LI7/k0;


# direct methods
.method public constructor <init>(LI7/k0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI7/k0$c;->e:LI7/k0;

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
.method public final a()LK7/h;
    .locals 2

    .line 1
    sget-object v0, LK7/j;->CANNOT_COMPUTE_ERASED_BOUND:LK7/j;

    .line 2
    .line 3
    iget-object v1, p0, LI7/k0$c;->e:LI7/k0;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    filled-new-array {v1}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1}, LK7/k;->d(LK7/j;[Ljava/lang/String;)LK7/h;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI7/k0$c;->a()LK7/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
