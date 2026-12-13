.class public final LC4/a$c;
.super Lkotlin/jvm/internal/r;
.source "AbstractDialogPackager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LC4/a;->y()Ly4/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC4/a$c$a;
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
        "\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u000b\u001a\u00020\u0008\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000\"\u000e\u0008\u0001\u0010\u0003*\u0008\u0012\u0004\u0012\u00028\u00000\u0002\"\u0014\u0008\u0002\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\u0008\u0008\u0003\u0010\u0007*\u00020\u0006H\n\u00a2\u0006\u0004\u0008\t\u0010\n"
    }
    d2 = {
        "LC4/j;",
        "S",
        "LA4/u;",
        "T",
        "LI4/e;",
        "E",
        "LI4/d;",
        "C",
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
.field public final synthetic e:LC4/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC4/a<",
            "TS;TT;TE;TC;>;"
        }
    .end annotation
.end field

.field public final synthetic i:Ly4/c;


# direct methods
.method public constructor <init>(LC4/a;Ly4/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC4/a<",
            "TS;TT;TE;TC;>;",
            "Ly4/c;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LC4/a$c;->e:LC4/a;

    .line 2
    .line 3
    iput-object p2, p0, LC4/a$c;->i:Ly4/c;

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
    invoke-virtual {p0}, LC4/a$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 19

    move-object/from16 v0, p0

    const/4 v1, 0x1

    .line 2
    iget-object v2, v0, LC4/a$c;->e:LC4/a;

    invoke-virtual {v2}, LC4/a;->m()Ly4/e;

    move-result-object v2

    iget-object v3, v0, LC4/a$c;->e:LC4/a;

    invoke-static {v3}, LC4/a;->g(LC4/a;)Ljava/lang/Integer;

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

    iget-object v5, v0, LC4/a$c;->e:LC4/a;

    invoke-virtual {v5}, LC4/a;->j()Landroid/app/Activity;

    move-result-object v5

    const-class v6, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/DialogActivity;

    invoke-direct {v4, v5, v6}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 5
    const-string v5, "timestamp"

    invoke-virtual {v4, v5, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    move-result-object v4

    .line 6
    iget-object v5, v0, LC4/a$c;->e:LC4/a;

    invoke-static {v5}, LC4/a;->b(LC4/a;)Ly4/g;

    move-result-object v5

    const-string v6, "dialog_type"

    invoke-virtual {v4, v6, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    move-result-object v4

    .line 7
    iget-object v5, v0, LC4/a$c;->e:LC4/a;

    invoke-static {v5}, LC4/a;->e(LC4/a;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "dialog_name"

    invoke-virtual {v4, v6, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v4

    const-string v5, "putExtra(...)"

    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v5, v0, LC4/a$c;->e:LC4/a;

    invoke-static {v5}, LC4/a;->g(LC4/a;)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_1

    iget-object v5, v0, LC4/a$c;->e:LC4/a;

    invoke-static {v5}, LC4/a;->g(LC4/a;)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    const-string v6, "dialog_source_view_hash"

    invoke-virtual {v4, v6, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 9
    :cond_1
    iget-object v5, v0, LC4/a$c;->e:LC4/a;

    invoke-static {v5}, LC4/a;->h(LC4/a;)Ly4/f;

    move-result-object v5

    sget-object v6, LC4/a$c$a;->a:[I

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v5, v6, v5

    const/4 v6, 0x2

    if-eq v5, v6, :cond_2

    goto :goto_0

    .line 10
    :cond_2
    new-instance v5, Landroid/util/TypedValue;

    invoke-direct {v5}, Landroid/util/TypedValue;-><init>()V

    .line 11
    iget-object v6, v0, LC4/a$c;->e:LC4/a;

    invoke-virtual {v6}, LC4/a;->j()Landroid/app/Activity;

    move-result-object v6

    invoke-virtual {v6}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v6

    sget v7, Li3/b;->P:I

    invoke-virtual {v6, v7, v5, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 12
    const-string v6, "dialog_theme"

    iget v5, v5, Landroid/util/TypedValue;->resourceId:I

    invoke-virtual {v4, v6, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 13
    :goto_0
    iget-object v5, v0, LC4/a$c;->e:LC4/a;

    invoke-virtual {v5}, LC4/a;->j()Landroid/app/Activity;

    move-result-object v5

    const/high16 v6, 0x10a0000

    const v7, 0x10a0001

    invoke-static {v5, v6, v7}, Landroidx/core/app/ActivityOptionsCompat;->makeCustomAnimation(Landroid/content/Context;II)Landroidx/core/app/ActivityOptionsCompat;

    move-result-object v5

    invoke-virtual {v5}, Landroidx/core/app/ActivityOptionsCompat;->toBundle()Landroid/os/Bundle;

    move-result-object v5

    .line 14
    iget-object v6, v0, LC4/a$c;->e:LC4/a;

    invoke-virtual {v6}, LC4/a;->k()Lm3/e;

    move-result-object v7

    sget-object v6, Lv3/d;->a:Lv3/d;

    .line 15
    const-class v8, Lm3/N;

    invoke-static {v8}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v8

    const/4 v15, 0x0

    invoke-virtual {v6, v8, v15}, Lv3/d;->f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lm3/N;

    .line 16
    invoke-interface {v6}, Lm3/N;->getBackground()Lm3/P;

    move-result-object v8

    iget-object v6, v0, LC4/a$c;->e:LC4/a;

    invoke-static {v6}, LC4/a;->c(LC4/a;)Lkotlin/reflect/KClass;

    move-result-object v6

    new-array v11, v1, [Lkotlin/reflect/KClass;

    const/4 v1, 0x0

    aput-object v6, v11, v1

    iget-object v1, v0, LC4/a$c;->e:LC4/a;

    invoke-static {v1}, LC4/a;->e(LC4/a;)Ljava/lang/String;

    move-result-object v1

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "Start creating the \'"

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' dialog"

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    new-instance v1, LC4/a$c$b;

    iget-object v6, v0, LC4/a$c;->e:LC4/a;

    invoke-direct {v1, v6, v4, v5}, LC4/a$c$b;-><init>(LC4/a;Landroid/content/Intent;Landroid/os/Bundle;)V

    const/16 v17, 0xe0

    const/16 v18, 0x0

    const-wide/16 v9, 0x1388

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v4, 0x0

    move-object v5, v15

    move-object v15, v4

    move-object/from16 v16, v1

    invoke-static/range {v7 .. v18}, Lm3/h;->b(Lm3/e;Lm3/P;J[Lkotlin/reflect/KClass;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lt7/a;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v4, v1, LI4/e;

    if-eqz v4, :cond_3

    move-object v15, v1

    check-cast v15, LI4/e;

    goto :goto_1

    :cond_3
    move-object v15, v5

    :goto_1
    if-eqz v15, :cond_5

    .line 17
    invoke-virtual {v15}, LI4/e;->a()J

    move-result-wide v6

    cmp-long v1, v6, v2

    if-nez v1, :cond_5

    .line 18
    invoke-virtual {v15}, LI4/e;->b()LA4/u;

    move-result-object v1

    if-eqz v1, :cond_4

    iget-object v2, v0, LC4/a$c;->e:LC4/a;

    invoke-virtual {v2}, LC4/a;->i()LC4/j;

    move-result-object v2

    invoke-virtual {v1, v2}, LA4/u;->w(LC4/j;)V

    .line 19
    :cond_4
    iget-object v1, v0, LC4/a$c;->i:Ly4/c;

    invoke-virtual {v15}, LI4/e;->c()Lt7/a;

    move-result-object v2

    invoke-virtual {v1, v2}, Ly4/c;->b(Lt7/a;)V

    .line 20
    iget-object v1, v0, LC4/a$c;->e:LC4/a;

    invoke-virtual {v1}, LC4/a;->k()Lm3/e;

    move-result-object v1

    iget-object v2, v0, LC4/a$c;->e:LC4/a;

    invoke-static {v2}, LC4/a;->a(LC4/a;)LI4/d;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    iget-object v3, v0, LC4/a$c;->e:LC4/a;

    invoke-static {v3}, LC4/a;->a(LC4/a;)LI4/d;

    move-result-object v3

    invoke-interface {v1, v2, v3}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_2

    .line 21
    :cond_5
    const-string v1, "Failed to start "

    if-eqz v15, :cond_7

    .line 22
    invoke-virtual {v15}, LI4/e;->c()Lt7/a;

    move-result-object v4

    if-eqz v4, :cond_6

    invoke-interface {v4}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 23
    :cond_6
    iget-object v4, v0, LC4/a$c;->e:LC4/a;

    invoke-virtual {v4}, LC4/a;->m()Ly4/e;

    move-result-object v4

    iget-object v6, v0, LC4/a$c;->e:LC4/a;

    invoke-static {v6}, LC4/a;->g(LC4/a;)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v4, v6}, Ly4/e;->b(Ljava/lang/Integer;)V

    .line 24
    invoke-static {}, LC4/a;->d()LC3/n;

    move-result-object v4

    iget-object v6, v0, LC4/a$c;->e:LC4/a;

    invoke-static {v6}, LC4/a;->e(LC4/a;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v15}, LI4/e;->a()J

    move-result-wide v7

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " dialog since confirmation code is not valid. Expected: "

    invoke-virtual {v9, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, "; actual: "

    invoke-virtual {v9, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v4, v1}, LC3/n;->warn(Ljava/lang/String;)V

    goto :goto_2

    .line 25
    :cond_7
    iget-object v2, v0, LC4/a$c;->e:LC4/a;

    invoke-virtual {v2}, LC4/a;->m()Ly4/e;

    move-result-object v2

    iget-object v3, v0, LC4/a$c;->e:LC4/a;

    invoke-static {v3}, LC4/a;->g(LC4/a;)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v2, v3}, Ly4/e;->b(Ljava/lang/Integer;)V

    .line 26
    invoke-static {}, LC4/a;->d()LC3/n;

    move-result-object v2

    iget-object v3, v0, LC4/a$c;->e:LC4/a;

    invoke-static {v3}, LC4/a;->e(LC4/a;)Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " dialog: dialog created event is null"

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v2, v1}, LC3/n;->warn(Ljava/lang/String;)V

    :goto_2
    if-nez v15, :cond_8

    goto :goto_3

    .line 27
    :cond_8
    invoke-virtual {v15, v5}, LI4/e;->d(LA4/u;)V

    :goto_3
    if-nez v15, :cond_9

    goto :goto_4

    .line 28
    :cond_9
    invoke-virtual {v15, v5}, LI4/e;->e(Lt7/a;)V

    .line 29
    :goto_4
    iget-object v1, v0, LC4/a$c;->e:LC4/a;

    invoke-virtual {v1}, LC4/a;->k()Lm3/e;

    move-result-object v1

    const-class v2, LI4/e;

    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    invoke-interface {v1, v2}, Lm3/e;->d(Ljava/lang/Object;)V

    return-void
.end method
