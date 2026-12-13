.class public final LG3/d$c;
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
.field public final synthetic e:Landroid/view/View;

.field public final synthetic i:Landroid/app/Activity;

.field public final synthetic j:I

.field public final synthetic k:I

.field public final synthetic l:Landroid/os/Bundle;

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:LG3/c;

.field public final synthetic o:Landroidx/lifecycle/Lifecycle;

.field public final synthetic p:Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;


# direct methods
.method public constructor <init>(Landroid/view/View;Landroid/app/Activity;IILandroid/os/Bundle;Ljava/lang/String;LG3/c;Landroidx/lifecycle/Lifecycle;Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG3/d$c;->e:Landroid/view/View;

    .line 2
    .line 3
    iput-object p2, p0, LG3/d$c;->i:Landroid/app/Activity;

    .line 4
    .line 5
    iput p3, p0, LG3/d$c;->j:I

    .line 6
    .line 7
    iput p4, p0, LG3/d$c;->k:I

    .line 8
    .line 9
    iput-object p5, p0, LG3/d$c;->l:Landroid/os/Bundle;

    .line 10
    .line 11
    iput-object p6, p0, LG3/d$c;->m:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p7, p0, LG3/d$c;->n:LG3/c;

    .line 14
    .line 15
    iput-object p8, p0, LG3/d$c;->o:Landroidx/lifecycle/Lifecycle;

    .line 16
    .line 17
    iput-object p9, p0, LG3/d$c;->p:Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/d$c;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 28

    move-object/from16 v0, p0

    .line 2
    sget-object v1, Ly2/d;->a:Ly2/d;

    .line 3
    const-class v2, Lz3/d;

    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Ly2/d;->f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    .line 4
    check-cast v2, Lz3/d;

    .line 5
    iget-object v4, v0, LG3/d$c;->e:Landroid/view/View;

    if-eqz v4, :cond_0

    invoke-static {v4}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    goto :goto_0

    :cond_0
    move-object v4, v3

    .line 6
    :goto_0
    invoke-virtual {v2, v4}, Lz3/d;->c(Ljava/lang/Integer;)Z

    move-result v5

    if-nez v5, :cond_1

    return-void

    .line 7
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v13

    .line 8
    new-instance v5, Landroid/content/Intent;

    iget-object v6, v0, LG3/d$c;->i:Landroid/app/Activity;

    const-class v7, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogBackgroundActivity;

    invoke-direct {v5, v6, v7}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 9
    const-string v6, "timestamp"

    invoke-virtual {v5, v6, v13, v14}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    move-result-object v5

    const-string v7, "putExtra(...)"

    invoke-static {v5, v7}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    iget-object v8, v0, LG3/d$c;->i:Landroid/app/Activity;

    invoke-virtual {v8, v5, v3}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;Landroid/os/Bundle;)V

    .line 11
    new-instance v5, Landroid/content/Intent;

    iget-object v8, v0, LG3/d$c;->i:Landroid/app/Activity;

    const-class v9, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity;

    invoke-direct {v5, v8, v9}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 12
    invoke-virtual {v5, v6, v13, v14}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    move-result-object v5

    .line 13
    const-string v6, "graph"

    iget v8, v0, LG3/d$c;->j:I

    invoke-virtual {v5, v6, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v5

    .line 14
    const-string v6, "start_destination_id"

    iget v8, v0, LG3/d$c;->k:I

    invoke-virtual {v5, v6, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v5

    .line 15
    const-string v6, "start_destination_args"

    iget-object v8, v0, LG3/d$c;->l:Landroid/os/Bundle;

    invoke-virtual {v5, v6, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    move-result-object v5

    invoke-static {v5, v7}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v4, :cond_2

    .line 16
    const-string v6, "dialog_source_view_hash"

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v7

    invoke-virtual {v5, v6, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 17
    :cond_2
    const-class v6, Lp2/e;

    invoke-static {v6}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v6

    invoke-virtual {v1, v6, v3}, Ly2/d;->f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    .line 18
    move-object v15, v6

    check-cast v15, Lp2/e;

    .line 19
    new-instance v12, Lkotlin/jvm/internal/F;

    invoke-direct {v12}, Lkotlin/jvm/internal/F;-><init>()V

    .line 20
    new-instance v16, LG3/d$c$a;

    iget-object v11, v0, LG3/d$c;->o:Landroidx/lifecycle/Lifecycle;

    iget-object v10, v0, LG3/d$c;->p:Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;

    move-object/from16 v6, v16

    move-wide v7, v13

    move-object v9, v15

    move-object/from16 v17, v10

    move-object v10, v12

    move-object v3, v12

    move-object/from16 v12, v17

    invoke-direct/range {v6 .. v12}, LG3/d$c$a;-><init>(JLp2/e;Lkotlin/jvm/internal/F;Landroidx/lifecycle/Lifecycle;Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;)V

    const/4 v11, 0x1

    .line 21
    const-class v27, LH3/a;

    invoke-static/range {v27 .. v27}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v8

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v7, v15

    move-object/from16 v12, v16

    invoke-interface/range {v7 .. v12}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    move-result-object v6

    .line 22
    iput-object v6, v3, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 23
    const-class v3, Lp2/M;

    invoke-static {v3}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v3

    const/4 v12, 0x0

    invoke-virtual {v1, v3, v12}, Ly2/d;->f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp2/M;

    .line 24
    invoke-interface {v1}, Lp2/M;->getBackground()Lp2/O;

    move-result-object v16

    .line 25
    const-class v1, LH3/b;

    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v1

    const/4 v3, 0x1

    new-array v3, v3, [Lkotlin/reflect/KClass;

    const/4 v6, 0x0

    aput-object v1, v3, v6

    .line 26
    iget-object v1, v0, LG3/d$c;->m:Ljava/lang/String;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Start creating the \'"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' tvDialog"

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v20

    .line 27
    new-instance v24, LG3/d$c$b;

    iget-object v7, v0, LG3/d$c;->i:Landroid/app/Activity;

    move-object/from16 v6, v24

    move-object v8, v5

    move-object v9, v15

    move-wide v10, v13

    invoke-direct/range {v6 .. v11}, LG3/d$c$b;-><init>(Landroid/app/Activity;Landroid/content/Intent;Lp2/e;J)V

    const/16 v25, 0xe0

    const/16 v26, 0x0

    const-wide/16 v17, 0xc8

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    move-object v6, v15

    move-object/from16 v19, v3

    invoke-static/range {v15 .. v26}, Lp2/g;->b(Lp2/e;Lp2/O;J[Lkotlin/reflect/KClass;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;LB6/a;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LH3/b;

    if-eqz v1, :cond_3

    .line 28
    invoke-virtual {v1}, LH3/b;->a()J

    move-result-wide v7

    cmp-long v3, v7, v13

    if-nez v3, :cond_3

    .line 29
    iget-object v2, v0, LG3/d$c;->n:LG3/c;

    invoke-virtual {v1}, LH3/b;->b()LB6/a;

    move-result-object v1

    invoke-virtual {v2, v1}, LG3/c;->c(LB6/a;)V

    goto/16 :goto_2

    :cond_3
    if-eqz v1, :cond_4

    .line 30
    invoke-virtual {v1}, LH3/b;->a()J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    goto :goto_1

    :cond_4
    move-object v3, v12

    :goto_1
    const-string v5, "Failed to start "

    if-eqz v3, :cond_6

    .line 31
    invoke-virtual {v1}, LH3/b;->b()LB6/a;

    move-result-object v3

    if-eqz v3, :cond_5

    invoke-interface {v3}, LB6/a;->invoke()Ljava/lang/Object;

    .line 32
    :cond_5
    invoke-virtual {v2, v4}, Lz3/d;->b(Ljava/lang/Integer;)V

    .line 33
    new-instance v2, LH3/a;

    invoke-direct {v2, v13, v14}, LH3/a;-><init>(J)V

    .line 34
    invoke-static/range {v27 .. v27}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v3

    invoke-interface {v6, v3, v2}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    invoke-static {}, LG3/d;->a()LF2/n;

    move-result-object v2

    iget-object v3, v0, LG3/d$c;->m:Ljava/lang/String;

    invoke-virtual {v1}, LH3/b;->a()J

    move-result-wide v6

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " tvDialog since confirmation code is not valid. Expected: "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v3, ", actual: "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v2, v1}, LF2/n;->error(Ljava/lang/String;)V

    goto :goto_2

    .line 36
    :cond_6
    invoke-virtual {v2, v4}, Lz3/d;->b(Ljava/lang/Integer;)V

    .line 37
    new-instance v1, LH3/a;

    invoke-direct {v1, v13, v14}, LH3/a;-><init>(J)V

    .line 38
    invoke-static/range {v27 .. v27}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    invoke-interface {v6, v2, v1}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 39
    invoke-static {}, LG3/d;->a()LF2/n;

    move-result-object v1

    iget-object v2, v0, LG3/d$c;->m:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " tvDialog: dialog created event is null"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, LF2/n;->warn(Ljava/lang/String;)V

    :goto_2
    return-void
.end method
