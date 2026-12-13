.class public final LI7/k0$d;
.super Lkotlin/jvm/internal/r;
.source "TypeParameterUpperBoundEraser.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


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
        "Lkotlin/jvm/functions/Function1<",
        "LI7/k0$b;",
        "LI7/G;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LI7/k0;


# direct methods
.method public constructor <init>(LI7/k0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI7/k0$d;->e:LI7/k0;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(LI7/k0$b;)LI7/G;
    .locals 2

    .line 1
    iget-object v0, p0, LI7/k0$d;->e:LI7/k0;

    .line 2
    .line 3
    invoke-virtual {p1}, LI7/k0$b;->b()LR6/g0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, LI7/k0$b;->a()LI7/y;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {v0, v1, p1}, LI7/k0;->a(LI7/k0;LR6/g0;LI7/y;)LI7/G;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI7/k0$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LI7/k0$d;->a(LI7/k0$b;)LI7/G;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
