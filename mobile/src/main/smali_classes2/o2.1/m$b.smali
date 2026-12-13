.class public final Lo2/m$b;
.super Lkotlin/jvm/internal/r;
.source "CatalogSupply.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/m;->o()V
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
.field public final synthetic e:Lo2/m;


# direct methods
.method public constructor <init>(Lo2/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/m$b;->e:Lo2/m;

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
    invoke-virtual {p0}, Lo2/m$b;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, Lo2/m$b;->e:Lo2/m;

    invoke-static {v0}, Lo2/m;->b(Lo2/m;)Lm3/e;

    move-result-object v0

    iget-object v1, p0, Lo2/m$b;->e:Lo2/m;

    invoke-static {v1}, Lo2/m;->e(Lo2/m;)Ljava/util/ArrayList;

    move-result-object v1

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static {v0, v1, v4, v2, v3}, Lm3/e$a;->c(Lm3/e;Ljava/util/List;ZILjava/lang/Object;)V

    .line 3
    iget-object v0, p0, Lo2/m$b;->e:Lo2/m;

    invoke-static {v0}, Lo2/m;->c(Lo2/m;)Lm3/H;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lm3/H;->cancel()V

    :cond_0
    return-void
.end method
