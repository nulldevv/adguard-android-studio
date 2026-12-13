.class public final LI2/w$e;
.super Lkotlin/jvm/internal/r;
.source "ExtensionsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/w;->o(LC/d$b;)V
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
.field public final synthetic e:LI2/w;

.field public final synthetic i:LC/d$b;


# direct methods
.method public constructor <init>(LI2/w;LC/d$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/w$e;->e:LI2/w;

    .line 2
    .line 3
    iput-object p2, p0, LI2/w$e;->i:LC/d$b;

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/w$e;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, LI2/w$e;->e:LI2/w;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, LI2/w;->j(LI2/w;Ljava/lang/Boolean;)V

    .line 3
    iget-object v0, p0, LI2/w$e;->e:LI2/w;

    invoke-virtual {v0}, LI2/p;->d()Lo2/m;

    move-result-object v0

    invoke-virtual {v0}, Lo2/m;->x()V

    .line 4
    iget-object v0, p0, LI2/w$e;->e:LI2/w;

    invoke-static {v0}, LI2/w;->g(LI2/w;)Lm3/e;

    move-result-object v0

    iget-object v1, p0, LI2/w$e;->i:LC/d$b;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v1

    invoke-interface {v0, v1}, Lm3/e;->d(Ljava/lang/Object;)V

    return-void
.end method
