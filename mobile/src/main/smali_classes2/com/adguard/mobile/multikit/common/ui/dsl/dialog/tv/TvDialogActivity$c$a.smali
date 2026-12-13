.class public final Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity$c$a;
.super Lkotlin/jvm/internal/r;
.source "TvDialogActivity.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity$c;->a(Landroid/view/ViewGroup;)V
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
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity;

.field public final synthetic i:J


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity$c$a;->e:Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity$c$a;->i:J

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
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity$c$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 9

    .line 2
    sget-object v0, Lh5/a;->a:Lh5/a;

    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity$c$a;->e:Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity;

    invoke-static {v1}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity;->J(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity;)Landroid/view/ViewGroup;

    move-result-object v1

    const/4 v2, 0x1

    new-array v2, v2, [Landroid/view/View;

    const/4 v3, 0x0

    aput-object v1, v2, v3

    const/4 v5, 0x6

    const/4 v6, 0x0

    const-wide/16 v7, 0x0

    move-object v1, v2

    move v2, v3

    move-wide v3, v7

    invoke-static/range {v0 .. v6}, Lh5/a;->h(Lh5/a;[Landroid/view/View;ZJILjava/lang/Object;)Landroid/animation/Animator;

    .line 3
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity$c$a;->e:Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity;

    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity;->I(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity;)Lm3/e;

    move-result-object v0

    new-instance v1, LH4/c;

    iget-wide v2, p0, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity$c$a;->i:J

    invoke-direct {v1, v2, v3}, LH4/c;-><init>(J)V

    .line 4
    const-class v2, LH4/c;

    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    invoke-interface {v0, v2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
