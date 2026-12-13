.class public final LG3/d$b;
.super Lkotlin/jvm/internal/r;
.source "TvDialog.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG3/d;->c(Ljava/lang/String;Landroid/app/Activity;Landroidx/lifecycle/Lifecycle;IILandroid/os/Bundle;Landroid/view/View;)LG3/c;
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
.field public final synthetic e:Landroidx/lifecycle/Lifecycle;

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/Lifecycle;Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG3/d$b;->e:Landroidx/lifecycle/Lifecycle;

    .line 2
    .line 3
    iput-object p2, p0, LG3/d$b;->i:Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;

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
    invoke-virtual {p0}, LG3/d$b;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, LG3/d$b;->e:Landroidx/lifecycle/Lifecycle;

    iget-object v1, p0, LG3/d$b;->i:Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/Lifecycle;->addObserver(Landroidx/lifecycle/LifecycleObserver;)V

    return-void
.end method
