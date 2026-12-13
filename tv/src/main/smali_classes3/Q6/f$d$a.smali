.class public final LQ6/f$d$a;
.super Lkotlin/jvm/internal/r;
.source "JvmBuiltIns.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQ6/f$d;->a()LQ6/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LQ6/f$b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LQ6/f;


# direct methods
.method public constructor <init>(LQ6/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ6/f$d$a;->e:LQ6/f;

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
.method public final a()LQ6/f$b;
    .locals 3

    .line 1
    iget-object v0, p0, LQ6/f$d$a;->e:LQ6/f;

    .line 2
    .line 3
    invoke-static {v0}, LQ6/f;->F0(LQ6/f;)LB6/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, LQ6/f$d$a;->e:LQ6/f;

    .line 14
    .line 15
    check-cast v0, LQ6/f$b;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-static {v1, v2}, LQ6/f;->G0(LQ6/f;LB6/a;)V

    .line 19
    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 23
    .line 24
    const-string v1, "JvmBuiltins instance has not been initialized properly"

    .line 25
    .line 26
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LQ6/f$d$a;->a()LQ6/f$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
