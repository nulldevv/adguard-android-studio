.class public final LV2/m$l;
.super Lkotlin/jvm/internal/r;
.source "StatisticsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV2/m;->j()V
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
.field public final synthetic e:LV2/m;


# direct methods
.method public constructor <init>(LV2/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV2/m$l;->e:LV2/m;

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
    invoke-virtual {p0}, LV2/m$l;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 1

    .line 2
    iget-object v0, p0, LV2/m$l;->e:LV2/m;

    invoke-static {v0}, LV2/m;->d(LV2/m;)Lp/a;

    move-result-object v0

    invoke-virtual {v0}, Lp/a;->k()V

    .line 3
    iget-object v0, p0, LV2/m$l;->e:LV2/m;

    invoke-static {v0}, LV2/m;->g(LV2/m;)Lc1/n;

    move-result-object v0

    invoke-virtual {v0}, Lc1/n;->B()V

    .line 4
    iget-object v0, p0, LV2/m$l;->e:LV2/m;

    invoke-static {v0}, LV2/m;->f(LV2/m;)LG/n;

    move-result-object v0

    invoke-virtual {v0}, LG/n;->Nb()V

    .line 5
    iget-object v0, p0, LV2/m$l;->e:LV2/m;

    invoke-virtual {v0}, LV2/m;->u()V

    return-void
.end method
