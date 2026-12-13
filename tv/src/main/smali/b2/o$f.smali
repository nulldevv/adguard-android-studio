.class public final Lb2/o$f;
.super Lkotlin/jvm/internal/r;
.source "TvDialogDnsServersListViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/o;->i(Lb2/h$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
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
.field public final synthetic e:Lb2/o;

.field public final synthetic i:Lb2/h$b;


# direct methods
.method public constructor <init>(Lb2/o;Lb2/h$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/o$f;->e:Lb2/o;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/o$f;->i:Lb2/h$b;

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
    invoke-virtual {p0}, Lb2/o$f;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, Lb2/o$f;->e:Lb2/o;

    iget-object v1, p0, Lb2/o$f;->i:Lb2/h$b;

    invoke-virtual {v1}, Lb2/h$b;->a()LL2/b;

    move-result-object v1

    invoke-static {v0, v1}, Lb2/o;->f(Lb2/o;LL2/b;)V

    .line 3
    iget-object v0, p0, Lb2/o$f;->e:Lb2/o;

    invoke-static {v0}, Lb2/o;->a(Lb2/o;)Lp2/e;

    move-result-object v0

    iget-object v1, p0, Lb2/o$f;->i:Lb2/h$b;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v1

    invoke-interface {v0, v1}, Lp2/e;->e(Ljava/lang/Object;)V

    return-void
.end method
