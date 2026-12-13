.class public final LH/y$x;
.super Lkotlin/jvm/internal/r;
.source "FirewallManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH/y;->Wb(Lh/d$e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LH/y;


# direct methods
.method public constructor <init>(LH/y;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH/y$x;->e:LH/y;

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LH/y$x;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LH/y$x;->e:LH/y;

    invoke-static {v0}, LH/y;->Bb(LH/y;)V

    .line 3
    iget-object v0, p0, LH/y$x;->e:LH/y;

    invoke-static {v0}, LH/y;->K1(LH/y;)Lj3/a;

    move-result-object v0

    invoke-virtual {v0}, Lj3/a;->g()V

    .line 4
    iget-object v0, p0, LH/y$x;->e:LH/y;

    invoke-static {v0}, LH/y;->e2(LH/y;)Lm3/e;

    move-result-object v0

    sget-object v1, LH/x$a;->a:LH/x$a;

    .line 5
    const-class v2, LH/x$a;

    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    invoke-interface {v0, v2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
