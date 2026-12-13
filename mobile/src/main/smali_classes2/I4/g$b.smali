.class public final LI4/g$b;
.super Lkotlin/jvm/internal/r;
.source "DialogViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI4/g;->q(JLy4/g;Landroid/content/Context;)V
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
.field public final synthetic e:LI4/g;

.field public final synthetic i:LI4/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI4/f<",
            "****>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LI4/g;LI4/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI4/g;",
            "LI4/f<",
            "****>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI4/g$b;->e:LI4/g;

    .line 2
    .line 3
    iput-object p2, p0, LI4/g$b;->i:LI4/f;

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
    invoke-virtual {p0}, LI4/g$b;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LI4/g$b;->e:LI4/g;

    invoke-static {v0}, LI4/g;->l(LI4/g;)Lm3/e;

    move-result-object v0

    iget-object v1, p0, LI4/g$b;->i:LI4/f;

    invoke-virtual {v1}, LI4/f;->c()Lkotlin/reflect/KClass;

    move-result-object v1

    iget-object v2, p0, LI4/g$b;->i:LI4/f;

    invoke-virtual {v2}, LI4/f;->b()LI4/e;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
