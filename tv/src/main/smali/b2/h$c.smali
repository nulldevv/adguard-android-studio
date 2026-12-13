.class public final Lb2/h$c;
.super Lkotlin/jvm/internal/r;
.source "TvDialogAddCustomServerViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/h;->d(Ljava/lang/String;Ljava/util/List;LL2/c;)V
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
.field public final synthetic e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:LL2/c;

.field public final synthetic k:Lb2/h;


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/lang/String;LL2/c;Lb2/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "LL2/c;",
            "Lb2/h;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb2/h$c;->e:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/h$c;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lb2/h$c;->j:LL2/c;

    .line 6
    .line 7
    iput-object p4, p0, Lb2/h$c;->k:Lb2/h;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb2/h$c;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    new-instance v0, LL2/b;

    iget-object v1, p0, Lb2/h$c;->e:Ljava/util/List;

    iget-object v2, p0, Lb2/h$c;->i:Ljava/lang/String;

    const/4 v3, 0x0

    iget-object v4, p0, Lb2/h$c;->j:LL2/c;

    invoke-direct {v0, v1, v2, v3, v4}, LL2/b;-><init>(Ljava/util/List;Ljava/lang/String;ILL2/c;)V

    .line 3
    iget-object v1, p0, Lb2/h$c;->k:Lb2/h;

    invoke-static {v1}, Lb2/h;->b(Lb2/h;)Ly4/b;

    move-result-object v1

    iget-object v2, p0, Lb2/h$c;->k:Lb2/h;

    invoke-static {v2}, Lb2/h;->c(Lb2/h;)Lw/b;

    move-result-object v2

    invoke-virtual {v0}, LL2/b;->b()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3}, Lw/b;->H0(Ljava/lang/String;)LL2/b;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 4
    sget-object v0, Lb2/h$a$a$a;->a:Lb2/h$a$a$a;

    goto :goto_0

    .line 5
    :cond_0
    iget-object v2, p0, Lb2/h$c;->k:Lb2/h;

    invoke-static {v2}, Lb2/h;->c(Lb2/h;)Lw/b;

    move-result-object v2

    invoke-interface {v2, v0}, Lw/b;->k1(LL2/b;)LL2/b;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 6
    iget-object v2, p0, Lb2/h$c;->k:Lb2/h;

    invoke-static {v2}, Lb2/h;->a(Lb2/h;)Lp2/e;

    move-result-object v2

    new-instance v3, Lb2/h$b;

    invoke-direct {v3, v0}, Lb2/h$b;-><init>(LL2/b;)V

    .line 7
    const-class v0, Lb2/h$b;

    invoke-static {v0}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v0

    invoke-interface {v2, v0, v3}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    sget-object v0, Lb2/h$a$b;->a:Lb2/h$a$b;

    goto :goto_0

    .line 9
    :cond_1
    sget-object v0, Lb2/h$a$a$b;->a:Lb2/h$a$a$b;

    .line 10
    :goto_0
    invoke-virtual {v1, v0}, Ly4/b;->d(Ljava/lang/Object;)V

    .line 11
    iget-object v0, p0, Lb2/h$c;->k:Lb2/h;

    invoke-virtual {v0}, Lb2/h;->f()Lc4/h;

    move-result-object v0

    iget-object v1, p0, Lb2/h$c;->k:Lb2/h;

    invoke-static {v1}, Lb2/h;->b(Lb2/h;)Ly4/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
