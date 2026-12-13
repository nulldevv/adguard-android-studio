.class public final Lt1/o$e;
.super Lkotlin/jvm/internal/r;
.source "ExtensionsSettingsStorageImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lt1/o;->c(LA/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/util/List<",
        "Lo1/g;",
        ">;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "Lo1/g;",
        "Lm6/E;",
        "invoke",
        "(Ljava/util/List;)V",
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
.field public final synthetic e:LA/a;

.field public final synthetic i:Lo1/g;


# direct methods
.method public constructor <init>(LA/a;Lo1/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt1/o$e;->e:LA/a;

    .line 2
    .line 3
    iput-object p2, p0, Lt1/o$e;->i:Lo1/g;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lt1/o$e;->invoke(Ljava/util/List;)V

    sget-object p1, Lm6/E;->a:Lm6/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lo1/g;",
            ">;)V"
        }
    .end annotation

    const-string v0, "$this$updateExtensionInfos"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lt1/o$e;->e:LA/a;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lo1/g;

    invoke-virtual {v2}, Lo1/g;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, LA/a;->d()LA/c;

    move-result-object v3

    invoke-virtual {v3}, LA/c;->d()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    check-cast v1, Lo1/g;

    if-eqz v1, :cond_2

    iget-object p1, p0, Lt1/o$e;->i:Lo1/g;

    .line 3
    invoke-virtual {p1}, Lo1/g;->f()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lo1/g;->j(Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Lo1/g;->e()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lo1/g;->i(Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1}, Lo1/g;->c()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lo1/g;->h(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Lo1/g;->b()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lo1/g;->g(J)V

    :cond_2
    return-void
.end method
