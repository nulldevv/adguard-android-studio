.class public final LC4/g$c;
.super Lkotlin/jvm/internal/r;
.source "SceneDialogPackager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LC4/g;->v()Ly4/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC4/g$c$a;
    }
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
.field public final synthetic e:LC4/g;

.field public final synthetic i:Ly4/q;


# direct methods
.method public constructor <init>(LC4/g;Ly4/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC4/g$c;->e:LC4/g;

    .line 2
    .line 3
    iput-object p2, p0, LC4/g$c;->i:Ly4/q;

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
    invoke-virtual {p0}, LC4/g$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 20

    move-object/from16 v0, p0

    const/4 v1, 0x1

    .line 2
    iget-object v2, v0, LC4/g$c;->e:LC4/g;

    invoke-static {v2}, LC4/g;->q(LC4/g;)Ly4/e;

    move-result-object v2

    iget-object v3, v0, LC4/g$c;->e:LC4/g;

    invoke-static {v3}, LC4/g;->t(LC4/g;)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v2, v3}, Ly4/e;->c(Ljava/lang/Integer;)Z

    move-result v2

    if-nez v2, :cond_0

    return-void

    .line 3
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    .line 4
    new-instance v4, Landroid/content/Intent;

    iget-object v5, v0, LC4/g$c;->e:LC4/g;

    invoke-virtual {v5}, LC4/h;->c()Landroid/app/Activity;

    move-result-object v5

    const-class v6, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity;

    invoke-direct {v4, v5, v6}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 5
    const-string v5, "timestamp"

    invoke-virtual {v4, v5, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    move-result-object v4

    .line 6
    new-instance v5, LD4/b;

    const/4 v6, 0x0

    invoke-direct {v5, v6, v1, v6}, LD4/b;-><init>(Ljava/util/List;ILkotlin/jvm/internal/h;)V

    iget-object v7, v0, LC4/g$c;->e:LC4/g;

    invoke-virtual {v7}, LC4/h;->b()Ljava/util/ArrayList;

    move-result-object v7

    .line 7
    new-instance v8, Ljava/util/ArrayList;

    const/16 v9, 0xa

    invoke-static {v7, v9}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v9

    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_0
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_1

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    .line 9
    check-cast v9, LF4/a;

    .line 10
    new-instance v10, LD4/a;

    invoke-virtual {v9}, LF4/a;->a()I

    move-result v11

    invoke-virtual {v9}, LF4/a;->c()Ly4/a;

    move-result-object v9

    invoke-direct {v10, v11, v9}, LD4/a;-><init>(ILy4/a;)V

    .line 11
    invoke-interface {v8, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 12
    :cond_1
    invoke-virtual {v5, v8}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    sget-object v7, Le7/E;->a:Le7/E;

    .line 13
    const-string v7, "scenes"

    invoke-virtual {v4, v7, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    move-result-object v4

    .line 14
    iget-object v5, v0, LC4/g$c;->e:LC4/g;

    invoke-virtual {v5}, LC4/h;->d()Ljava/lang/String;

    move-result-object v5

    const-string v7, "dialog_name"

    invoke-virtual {v4, v7, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v4

    const-string v5, "putExtra(...)"

    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    iget-object v5, v0, LC4/g$c;->e:LC4/g;

    invoke-static {v5}, LC4/g;->t(LC4/g;)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_2

    iget-object v5, v0, LC4/g$c;->e:LC4/g;

    invoke-static {v5}, LC4/g;->t(LC4/g;)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    const-string v7, "dialog_source_view_hash"

    invoke-virtual {v4, v7, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 16
    :cond_2
    iget-object v5, v0, LC4/g$c;->e:LC4/g;

    invoke-static {v5}, LC4/g;->u(LC4/g;)Ly4/f;

    move-result-object v5

    sget-object v7, LC4/g$c$a;->a:[I

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v5, v7, v5

    const/4 v7, 0x2

    if-eq v5, v7, :cond_3

    goto :goto_1

    .line 17
    :cond_3
    new-instance v5, Landroid/util/TypedValue;

    invoke-direct {v5}, Landroid/util/TypedValue;-><init>()V

    .line 18
    iget-object v7, v0, LC4/g$c;->e:LC4/g;

    invoke-virtual {v7}, LC4/h;->c()Landroid/app/Activity;

    move-result-object v7

    invoke-virtual {v7}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v7

    sget v8, Li3/b;->P:I

    invoke-virtual {v7, v8, v5, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 19
    const-string v7, "dialog_theme"

    iget v5, v5, Landroid/util/TypedValue;->resourceId:I

    invoke-virtual {v4, v7, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 20
    :goto_1
    iget-object v5, v0, LC4/g$c;->e:LC4/g;

    invoke-virtual {v5}, LC4/h;->c()Landroid/app/Activity;

    move-result-object v5

    const/high16 v7, 0x10a0000

    const v8, 0x10a0001

    invoke-static {v5, v7, v8}, Landroidx/core/app/ActivityOptionsCompat;->makeCustomAnimation(Landroid/content/Context;II)Landroidx/core/app/ActivityOptionsCompat;

    move-result-object v5

    invoke-virtual {v5}, Landroidx/core/app/ActivityOptionsCompat;->toBundle()Landroid/os/Bundle;

    move-result-object v5

    .line 21
    iget-object v7, v0, LC4/g$c;->e:LC4/g;

    invoke-static {v7}, LC4/g;->p(LC4/g;)Lm3/e;

    move-result-object v8

    .line 22
    sget-object v7, Lv3/d;->a:Lv3/d;

    .line 23
    const-class v9, Lm3/N;

    invoke-static {v9}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v9

    invoke-virtual {v7, v9, v6}, Lv3/d;->f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lm3/N;

    .line 24
    invoke-interface {v6}, Lm3/N;->getBackground()Lm3/P;

    move-result-object v9

    .line 25
    const-class v6, LI4/i;

    invoke-static {v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v6

    new-array v12, v1, [Lkotlin/reflect/KClass;

    const/4 v1, 0x0

    aput-object v6, v12, v1

    .line 26
    iget-object v1, v0, LC4/g$c;->e:LC4/g;

    invoke-virtual {v1}, LC4/h;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Start creating the \'"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' scene dialog"

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    .line 27
    new-instance v1, LC4/g$c$b;

    iget-object v6, v0, LC4/g$c;->e:LC4/g;

    invoke-direct {v1, v6, v4, v5}, LC4/g$c$b;-><init>(LC4/g;Landroid/content/Intent;Landroid/os/Bundle;)V

    const/16 v18, 0xe0

    const/16 v19, 0x0

    const-wide/16 v10, 0x3e8

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    move-object/from16 v17, v1

    invoke-static/range {v8 .. v19}, Lm3/h;->b(Lm3/e;Lm3/P;J[Lkotlin/reflect/KClass;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lt7/a;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LI4/i;

    if-eqz v1, :cond_4

    .line 28
    invoke-virtual {v1}, LI4/i;->b()J

    move-result-wide v4

    cmp-long v4, v4, v2

    if-nez v4, :cond_4

    .line 29
    iget-object v2, v0, LC4/g$c;->e:LC4/g;

    invoke-virtual {v2, v1}, LC4/h;->o(LI4/i;)V

    .line 30
    iget-object v2, v0, LC4/g$c;->e:LC4/g;

    invoke-static {v2}, LC4/g;->p(LC4/g;)Lm3/e;

    move-result-object v2

    new-instance v3, LI4/h;

    invoke-direct {v3}, LI4/h;-><init>()V

    .line 31
    const-class v4, LI4/h;

    invoke-static {v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v4

    invoke-interface {v2, v4, v3}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 32
    iget-object v2, v0, LC4/g$c;->i:Ly4/q;

    invoke-virtual {v1}, LI4/i;->c()Lt7/a;

    move-result-object v1

    invoke-virtual {v2, v1}, Ly4/q;->b(Lt7/a;)V

    goto/16 :goto_2

    .line 33
    :cond_4
    const-string v4, "Failed to start "

    if-eqz v1, :cond_6

    .line 34
    invoke-virtual {v1}, LI4/i;->c()Lt7/a;

    move-result-object v5

    if-eqz v5, :cond_5

    invoke-interface {v5}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 35
    :cond_5
    iget-object v5, v0, LC4/g$c;->e:LC4/g;

    invoke-static {v5}, LC4/g;->q(LC4/g;)Ly4/e;

    move-result-object v5

    iget-object v6, v0, LC4/g$c;->e:LC4/g;

    invoke-static {v6}, LC4/g;->t(LC4/g;)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6}, Ly4/e;->b(Ljava/lang/Integer;)V

    .line 36
    invoke-static {}, LC4/g;->r()LC3/n;

    move-result-object v5

    iget-object v6, v0, LC4/g$c;->e:LC4/g;

    invoke-virtual {v6}, LC4/h;->d()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v1}, LI4/i;->b()J

    move-result-wide v7

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " dialog since confirmation code is not valid. Expected: "

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v2, "; actual: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v5, v1}, LC3/n;->warn(Ljava/lang/String;)V

    goto :goto_2

    .line 37
    :cond_6
    iget-object v1, v0, LC4/g$c;->e:LC4/g;

    invoke-static {v1}, LC4/g;->q(LC4/g;)Ly4/e;

    move-result-object v1

    iget-object v2, v0, LC4/g$c;->e:LC4/g;

    invoke-static {v2}, LC4/g;->t(LC4/g;)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Ly4/e;->b(Ljava/lang/Integer;)V

    .line 38
    invoke-static {}, LC4/g;->r()LC3/n;

    move-result-object v1

    iget-object v2, v0, LC4/g$c;->e:LC4/g;

    invoke-virtual {v2}, LC4/h;->d()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " dialog: dialog created event is null"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, LC3/n;->warn(Ljava/lang/String;)V

    :goto_2
    return-void
.end method
