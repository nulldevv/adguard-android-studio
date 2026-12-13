.class public final LI2/L$j;
.super Lkotlin/jvm/internal/r;
.source "ImportSettingsByLinkViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/L;->l(Ljava/util/Map;)V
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
.field public final synthetic e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:LI2/L;


# direct methods
.method public constructor <init>(Ljava/util/Map;LI2/L;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "LI2/L;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/L$j;->e:Ljava/util/Map;

    .line 2
    .line 3
    iput-object p2, p0, LI2/L$j;->i:LI2/L;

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
    invoke-virtual {p0}, LI2/L$j;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LI2/L$j;->e:Ljava/util/Map;

    if-nez v0, :cond_0

    iget-object v0, p0, LI2/L$j;->i:LI2/L;

    invoke-virtual {v0}, LI2/L;->j()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LI2/L$j;->i:LI2/L;

    invoke-static {v1}, LI2/L;->b(LI2/L;)LC5/b;

    move-result-object v1

    invoke-virtual {v1}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void

    .line 3
    :cond_0
    iget-object v1, p0, LI2/L$j;->i:LI2/L;

    invoke-static {v1}, LI2/L;->c(LI2/L;)Lm0/b;

    move-result-object v1

    invoke-interface {v1, v0}, Lm0/b;->b(Ljava/util/Map;)Lm0/a;

    move-result-object v0

    if-nez v0, :cond_1

    iget-object v0, p0, LI2/L$j;->i:LI2/L;

    invoke-virtual {v0}, LI2/L;->j()Lg5/l;

    move-result-object v0

    .line 4
    sget-object v1, LI2/L$b;->a:LI2/L$b;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void

    .line 6
    :cond_1
    new-instance v1, LI2/L$f;

    invoke-direct {v1, v0}, LI2/L$f;-><init>(Lm0/a;)V

    .line 7
    iget-object v2, p0, LI2/L$j;->i:LI2/L;

    invoke-static {v2, v1, v0}, LI2/L;->d(LI2/L;LI2/L$f;Lm0/a;)V

    .line 8
    iget-object v0, p0, LI2/L$j;->i:LI2/L;

    invoke-static {v0}, LI2/L;->b(LI2/L;)LC5/b;

    move-result-object v0

    invoke-virtual {v0, v1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 9
    iget-object v0, p0, LI2/L$j;->i:LI2/L;

    invoke-virtual {v0}, LI2/L;->j()Lg5/l;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
