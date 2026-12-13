.class public final LI3/k$f$b;
.super Lkotlin/jvm/internal/r;
.source "SceneDialogViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI3/k$f;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lz3/l;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lz3/l;",
        "policy",
        "Lm6/E;",
        "a",
        "(Lz3/l;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LI3/k;


# direct methods
.method public constructor <init>(LI3/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI3/k$f$b;->e:LI3/k;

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
.method public final a(Lz3/l;)V
    .locals 3

    .line 1
    const-string v0, "policy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI3/k$f$b;->e:LI3/k;

    .line 7
    .line 8
    new-instance v1, Lz3/k;

    .line 9
    .line 10
    new-instance v2, LI3/k$f$b$a;

    .line 11
    .line 12
    invoke-direct {v2, v0}, LI3/k$f$b$a;-><init>(LI3/k;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v1, p1, v2}, Lz3/k;-><init>(Lz3/l;LB6/a;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0, v1}, LI3/k;->v(LI3/k;Lz3/k;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz3/l;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LI3/k$f$b;->a(Lz3/l;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
