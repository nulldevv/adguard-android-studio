.class public final Lb2/y$g;
.super Lkotlin/jvm/internal/r;
.source "TvLogInViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/y;->m(LP1/b;)V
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
.field public final synthetic e:Lb2/y;

.field public final synthetic i:LP1/b;


# direct methods
.method public constructor <init>(Lb2/y;LP1/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/y$g;->e:Lb2/y;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/y$g;->i:LP1/b;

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
    invoke-virtual {p0}, Lb2/y$g;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, Lb2/y$g;->e:Lb2/y;

    invoke-virtual {v0}, Lb2/y;->k()Lc4/h;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/lifecycle/LiveData;->getValue()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 3
    :goto_0
    iget-object v1, p0, Lb2/y$g;->e:Lb2/y;

    invoke-static {v1}, Lb2/y;->d(Lb2/y;)LE0/a;

    move-result-object v2

    if-eqz v0, :cond_1

    sget-object v0, LE0/a$a$b$a;->a:LE0/a$a$b$a;

    goto :goto_1

    :cond_1
    sget-object v0, LE0/a$a$a;->a:LE0/a$a$a;

    :goto_1
    const/4 v3, 0x2

    const/4 v4, 0x0

    invoke-static {v2, v0, v4, v3, v4}, LE0/a$b;->a(LE0/a;LE0/a$a;LE0/a$e;ILjava/lang/Object;)LH0/i;

    move-result-object v0

    invoke-static {v1, v0}, Lb2/y;->g(Lb2/y;LH0/i;)V

    .line 4
    iget-object v0, p0, Lb2/y$g;->e:Lb2/y;

    invoke-static {v0}, Lb2/y;->a(Lb2/y;)V

    .line 5
    iget-object v0, p0, Lb2/y$g;->e:Lb2/y;

    iget-object v1, p0, Lb2/y$g;->i:LP1/b;

    invoke-static {v0, v1}, Lb2/y;->h(Lb2/y;LP1/b;)V

    return-void
.end method
