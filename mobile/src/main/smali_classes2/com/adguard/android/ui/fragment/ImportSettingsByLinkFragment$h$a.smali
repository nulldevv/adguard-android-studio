.class public final Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;
.super Lkotlin/jvm/internal/r;
.source "ImportSettingsByLinkFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h;->a(LN4/J;)V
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
        "LN4/S<",
        "*>;>;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u0002*\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "LN4/S;",
        "Le7/E;",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

.field public final synthetic i:LI2/L$f;

.field public final synthetic j:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;LI2/L$f;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->i:LI2/L$f;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 31
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;)V"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/4 v2, 0x4

    const-string v4, "$this$entities"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    iget-object v5, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->i:LI2/L$f;

    invoke-virtual {v5}, LI2/L$f;->g()LI2/L$d$g;

    move-result-object v5

    iget-object v6, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->i:LI2/L$f;

    invoke-virtual {v6}, LI2/L$f;->e()LI2/L$d$e;

    move-result-object v6

    const/4 v7, 0x2

    new-array v8, v7, [LI2/L$d;

    const/4 v9, 0x0

    aput-object v5, v8, v9

    const/4 v5, 0x1

    aput-object v6, v8, v5

    invoke-static {v4, v8}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->D(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;[LI2/L$d;)Z

    move-result v4

    if-eqz v4, :cond_2

    .line 3
    iget-object v11, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    .line 4
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->i:LI2/L$f;

    invoke-virtual {v4}, LI2/L$f;->g()LI2/L$d$g;

    move-result-object v12

    .line 5
    iget-object v13, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    sget v14, Le/l;->Te:I

    new-array v15, v9, [Ljava/lang/Object;

    const/16 v17, 0x4

    const/16 v18, 0x0

    const/16 v16, 0x0

    invoke-static/range {v13 .. v18}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v13

    .line 6
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v6, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->i:LI2/L$f;

    iget-object v8, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    .line 7
    invoke-virtual {v6}, LI2/L$f;->g()LI2/L$d$g;

    move-result-object v10

    if-eqz v10, :cond_0

    .line 8
    sget v15, Le/l;->h2:I

    new-array v14, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object/from16 v16, v14

    move-object v14, v8

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    invoke-static {v8, v4}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->F(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Ljava/lang/StringBuilder;)V

    .line 10
    invoke-virtual {v10}, LI2/L$d$g;->b()Ljava/util/List;

    move-result-object v15

    const/16 v22, 0x3e

    const/16 v23, 0x0

    const-string v16, ", "

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    invoke-static/range {v15 .. v23}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    :cond_0
    invoke-virtual {v6}, LI2/L$f;->e()LI2/L$d$e;

    move-result-object v6

    if-eqz v6, :cond_1

    .line 12
    invoke-static {v8, v4}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->E(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Ljava/lang/StringBuilder;)V

    .line 13
    sget v15, Le/l;->g2:I

    new-array v10, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object v14, v8

    move-object/from16 v16, v10

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    invoke-static {v8, v4}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->F(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Ljava/lang/StringBuilder;)V

    .line 15
    invoke-virtual {v6}, LI2/L$d;->a()Ljava/lang/Object;

    move-result-object v6

    move-object v14, v6

    check-cast v14, Ljava/lang/Iterable;

    sget-object v20, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a$a;

    const/16 v21, 0x1e

    const/16 v22, 0x0

    const-string v15, ", "

    const/16 v16, 0x0

    const/16 v18, 0x0

    invoke-static/range {v14 .. v22}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    :cond_1
    sget-object v6, Le7/E;->a:Le7/E;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v14

    .line 17
    sget v4, Le/e;->f:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    .line 18
    new-instance v4, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$b;

    move-object v10, v4

    invoke-direct/range {v10 .. v15}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$b;-><init>(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;LI2/L$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 19
    :cond_2
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    iget-object v6, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->i:LI2/L$f;

    invoke-virtual {v6}, LI2/L$f;->j()LI2/L$d$k;

    move-result-object v6

    iget-object v8, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->i:LI2/L$f;

    invoke-virtual {v8}, LI2/L$f;->k()LI2/L$d$n;

    move-result-object v8

    new-array v10, v7, [LI2/L$d;

    aput-object v6, v10, v9

    aput-object v8, v10, v5

    invoke-static {v4, v10}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->D(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;[LI2/L$d;)Z

    move-result v4

    if-eqz v4, :cond_6

    .line 20
    iget-object v11, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->i:LI2/L$f;

    invoke-virtual {v4}, LI2/L$f;->j()LI2/L$d$k;

    move-result-object v12

    .line 21
    iget-object v13, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    sget v14, Le/l;->Aj:I

    new-array v15, v9, [Ljava/lang/Object;

    const/16 v17, 0x4

    const/16 v18, 0x0

    const/16 v16, 0x0

    invoke-static/range {v13 .. v18}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v13

    .line 22
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v6, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->i:LI2/L$f;

    iget-object v8, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    iget-object v10, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 23
    invoke-virtual {v6}, LI2/L$f;->k()LI2/L$d$n;

    move-result-object v20

    if-eqz v20, :cond_4

    .line 24
    sget v15, Le/l;->ef:I

    new-array v14, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object/from16 v16, v14

    move-object v14, v8

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    invoke-static {v8, v4}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->F(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Ljava/lang/StringBuilder;)V

    .line 26
    invoke-virtual/range {v20 .. v20}, LI2/L$d;->a()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    if-eqz v14, :cond_3

    .line 27
    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    .line 28
    :cond_3
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v10

    sget v14, Le/l;->K2:I

    invoke-virtual {v10, v14}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    :cond_4
    :goto_0
    invoke-virtual {v6}, LI2/L$f;->j()LI2/L$d$k;

    move-result-object v6

    if-eqz v6, :cond_5

    .line 30
    invoke-static {v8, v4}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->E(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Ljava/lang/StringBuilder;)V

    .line 31
    sget v15, Le/l;->j2:I

    new-array v10, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object v14, v8

    move-object/from16 v16, v10

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-static {v8, v4}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->F(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Ljava/lang/StringBuilder;)V

    .line 33
    invoke-virtual {v6}, LI2/L$d;->a()Ljava/lang/Object;

    move-result-object v6

    move-object v14, v6

    check-cast v14, Ljava/lang/Iterable;

    sget-object v20, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a$b;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a$b;

    const/16 v21, 0x1e

    const/16 v22, 0x0

    const-string v15, ", "

    const/16 v16, 0x0

    const/16 v18, 0x0

    invoke-static/range {v14 .. v22}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    :cond_5
    sget-object v6, Le7/E;->a:Le7/E;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v14

    .line 35
    sget v4, Le/e;->a1:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    .line 36
    new-instance v4, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$b;

    move-object v10, v4

    invoke-direct/range {v10 .. v15}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$b;-><init>(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;LI2/L$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    :cond_6
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    iget-object v6, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->i:LI2/L$f;

    invoke-virtual {v6}, LI2/L$f;->w()LI2/L$d$z;

    move-result-object v6

    new-array v8, v5, [LI2/L$d;

    aput-object v6, v8, v9

    invoke-static {v4, v8}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->D(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;[LI2/L$d;)Z

    move-result v4

    if-eqz v4, :cond_19

    .line 38
    iget-object v11, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    .line 39
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->i:LI2/L$f;

    invoke-virtual {v4}, LI2/L$f;->w()LI2/L$d$z;

    move-result-object v12

    .line 40
    iget-object v13, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    sget v14, Le/l;->hf:I

    new-array v15, v9, [Ljava/lang/Object;

    const/16 v17, 0x4

    const/16 v18, 0x0

    const/16 v16, 0x0

    invoke-static/range {v13 .. v18}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v13

    .line 41
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v6, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    iget-object v8, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->i:LI2/L$f;

    .line 42
    invoke-virtual {v8}, LI2/L$f;->p()LI2/L$d$s;

    move-result-object v10

    invoke-virtual {v8}, LI2/L$f;->v()LI2/L$d$y;

    move-result-object v14

    new-array v15, v7, [LI2/L$d;

    aput-object v10, v15, v9

    aput-object v14, v15, v5

    invoke-static {v6, v15}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->D(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;[LI2/L$d;)Z

    move-result v10

    if-eqz v10, :cond_9

    .line 43
    sget v15, Le/l;->uf:I

    new-array v10, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object v14, v6

    move-object/from16 v16, v10

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    invoke-static {v6, v4}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->F(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Ljava/lang/StringBuilder;)V

    .line 45
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 46
    invoke-virtual {v8}, LI2/L$f;->p()LI2/L$d$s;

    move-result-object v14

    if-eqz v14, :cond_7

    sget v15, Le/l;->nf:I

    new-array v14, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object/from16 v16, v14

    move-object v14, v6

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v14

    invoke-interface {v10, v14}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 47
    :cond_7
    invoke-virtual {v8}, LI2/L$f;->v()LI2/L$d$y;

    move-result-object v14

    if-eqz v14, :cond_8

    sget v15, Le/l;->sf:I

    new-array v14, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object/from16 v16, v14

    move-object v14, v6

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v14

    invoke-interface {v10, v14}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_8
    const/16 v21, 0x3e

    const/16 v22, 0x0

    .line 48
    const-string v15, ", "

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object v14, v10

    invoke-static/range {v14 .. v22}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    :cond_9
    invoke-virtual {v8}, LI2/L$f;->x()LI2/L$d$A;

    move-result-object v10

    invoke-virtual {v8}, LI2/L$f;->m()LI2/L$d$p;

    move-result-object v14

    invoke-virtual {v8}, LI2/L$f;->h()LI2/L$d$h;

    move-result-object v15

    invoke-virtual {v8}, LI2/L$f;->i()LI2/L$d$i;

    move-result-object v16

    new-array v3, v2, [LI2/L$d;

    aput-object v10, v3, v9

    aput-object v14, v3, v5

    aput-object v15, v3, v7

    const/4 v10, 0x3

    aput-object v16, v3, v10

    invoke-static {v6, v3}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->D(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;[LI2/L$d;)Z

    move-result v3

    const-string v10, ")"

    const-string v15, " ("

    if-eqz v3, :cond_e

    .line 50
    invoke-static {v6, v4}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->E(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Ljava/lang/StringBuilder;)V

    .line 51
    sget v3, Le/l;->wf:I

    new-array v14, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object/from16 v16, v14

    move-object v14, v6

    move-object v2, v15

    move v15, v3

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    invoke-static {v6, v4}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->F(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Ljava/lang/StringBuilder;)V

    .line 53
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 54
    invoke-virtual {v8}, LI2/L$f;->i()LI2/L$d$i;

    move-result-object v14

    if-eqz v14, :cond_a

    sget v15, Le/l;->lf:I

    new-array v14, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object/from16 v16, v14

    move-object v14, v6

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v14

    invoke-interface {v3, v14}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 55
    :cond_a
    invoke-virtual {v8}, LI2/L$f;->m()LI2/L$d$p;

    move-result-object v22

    if-eqz v22, :cond_b

    sget v15, Le/l;->firstPartyCookiesDetails:I

    new-array v14, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object/from16 v16, v14

    move-object v14, v6

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v15

    sget v16, Le/l;->Ze:I

    invoke-virtual/range {v22 .. v22}, LI2/L$d;->a()Ljava/lang/Object;

    move-result-object v14

    filled-new-array {v14}, [Ljava/lang/Object;

    move-result-object v17

    const/16 v22, 0x0

    move-object v14, v6

    move-object v7, v15

    move/from16 v15, v16

    move-object/from16 v16, v17

    move-object/from16 v17, v22

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v14

    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v15, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-interface {v3, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 56
    :cond_b
    invoke-virtual {v8}, LI2/L$f;->x()LI2/L$d$A;

    move-result-object v7

    if-eqz v7, :cond_c

    sget v15, Le/l;->kf:I

    new-array v14, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object/from16 v16, v14

    move-object v14, v6

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v15

    sget v16, Le/l;->Ze:I

    invoke-virtual {v7}, LI2/L$d;->a()Ljava/lang/Object;

    move-result-object v7

    filled-new-array {v7}, [Ljava/lang/Object;

    move-result-object v7

    move-object v5, v15

    move/from16 v15, v16

    move-object/from16 v16, v7

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v14, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 57
    :cond_c
    invoke-virtual {v8}, LI2/L$f;->h()LI2/L$d$h;

    move-result-object v5

    if-eqz v5, :cond_d

    sget v15, Le/l;->tf:I

    new-array v5, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object v14, v6

    move-object/from16 v16, v5

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_d
    const/16 v29, 0x3e

    const/16 v30, 0x0

    .line 58
    const-string v23, ", "

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    move-object/from16 v22, v3

    invoke-static/range {v22 .. v30}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_e
    move-object v2, v15

    .line 59
    :goto_1
    invoke-virtual {v8}, LI2/L$f;->c()LI2/L$d$c;

    move-result-object v3

    invoke-virtual {v8}, LI2/L$f;->b()LI2/L$d$b;

    move-result-object v5

    invoke-virtual {v8}, LI2/L$f;->a()LI2/L$d$a;

    move-result-object v7

    const/4 v14, 0x3

    new-array v15, v14, [LI2/L$d;

    aput-object v3, v15, v9

    const/4 v3, 0x1

    aput-object v5, v15, v3

    const/4 v3, 0x2

    aput-object v7, v15, v3

    invoke-static {v6, v15}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->D(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;[LI2/L$d;)Z

    move-result v3

    if-eqz v3, :cond_12

    .line 60
    invoke-static {v6, v4}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->E(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Ljava/lang/StringBuilder;)V

    .line 61
    sget v15, Le/l;->wf:I

    new-array v3, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object v14, v6

    move-object/from16 v16, v3

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    invoke-static {v6, v4}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->F(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Ljava/lang/StringBuilder;)V

    .line 63
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 64
    invoke-virtual {v8}, LI2/L$f;->c()LI2/L$d$c;

    move-result-object v5

    if-eqz v5, :cond_f

    sget v15, Le/l;->cf:I

    new-array v5, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object v14, v6

    move-object/from16 v16, v5

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 65
    :cond_f
    invoke-virtual {v8}, LI2/L$f;->b()LI2/L$d$b;

    move-result-object v5

    if-eqz v5, :cond_10

    sget v15, Le/l;->bf:I

    new-array v5, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object v14, v6

    move-object/from16 v16, v5

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 66
    :cond_10
    invoke-virtual {v8}, LI2/L$f;->a()LI2/L$d$a;

    move-result-object v5

    if-eqz v5, :cond_11

    sget v15, Le/l;->af:I

    new-array v5, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object v14, v6

    move-object/from16 v16, v5

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_11
    const/16 v29, 0x3e

    const/16 v30, 0x0

    .line 67
    const-string v23, ", "

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    move-object/from16 v22, v3

    invoke-static/range {v22 .. v30}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    :cond_12
    invoke-virtual {v8}, LI2/L$f;->o()LI2/L$d$r;

    move-result-object v3

    invoke-virtual {v8}, LI2/L$f;->q()LI2/L$d$t;

    move-result-object v5

    invoke-virtual {v8}, LI2/L$f;->n()LI2/L$d$q;

    move-result-object v7

    invoke-virtual {v8}, LI2/L$f;->t()LI2/L$d$w;

    move-result-object v14

    invoke-virtual {v8}, LI2/L$f;->s()LI2/L$d$v;

    move-result-object v15

    const/4 v0, 0x5

    new-array v0, v0, [LI2/L$d;

    aput-object v3, v0, v9

    const/4 v3, 0x1

    aput-object v5, v0, v3

    const/4 v3, 0x2

    aput-object v7, v0, v3

    const/4 v3, 0x3

    aput-object v14, v0, v3

    const/4 v3, 0x4

    aput-object v15, v0, v3

    invoke-static {v6, v0}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->D(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;[LI2/L$d;)Z

    move-result v0

    if-eqz v0, :cond_18

    .line 69
    invoke-static {v6, v4}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->E(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Ljava/lang/StringBuilder;)V

    .line 70
    sget v15, Le/l;->of:I

    new-array v0, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object v14, v6

    move-object/from16 v16, v0

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    invoke-static {v6, v4}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->F(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Ljava/lang/StringBuilder;)V

    .line 72
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 73
    invoke-virtual {v8}, LI2/L$f;->o()LI2/L$d$r;

    move-result-object v3

    if-eqz v3, :cond_13

    sget v15, Le/l;->mf:I

    new-array v5, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object v14, v6

    move-object/from16 v16, v5

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    sget v15, Le/l;->vf:I

    invoke-virtual {v3}, LI2/L$d;->a()Ljava/lang/Object;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v16

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 74
    :cond_13
    invoke-virtual {v8}, LI2/L$f;->q()LI2/L$d$t;

    move-result-object v2

    if-eqz v2, :cond_14

    sget v15, Le/l;->jf:I

    new-array v2, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object v14, v6

    move-object/from16 v16, v2

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 75
    :cond_14
    invoke-virtual {v8}, LI2/L$f;->n()LI2/L$d$q;

    move-result-object v2

    if-eqz v2, :cond_15

    sget v15, Le/l;->pf:I

    new-array v2, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object v14, v6

    move-object/from16 v16, v2

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 76
    :cond_15
    invoke-virtual {v8}, LI2/L$f;->t()LI2/L$d$w;

    move-result-object v2

    if-eqz v2, :cond_16

    sget v15, Le/l;->rf:I

    new-array v2, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object v14, v6

    move-object/from16 v16, v2

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 77
    :cond_16
    invoke-virtual {v8}, LI2/L$f;->s()LI2/L$d$v;

    move-result-object v2

    if-eqz v2, :cond_17

    sget v15, Le/l;->qf:I

    new-array v2, v9, [Ljava/lang/Object;

    const/16 v18, 0x4

    const/16 v19, 0x0

    const/16 v17, 0x0

    move-object v14, v6

    move-object/from16 v16, v2

    invoke-static/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_17
    const/16 v21, 0x3e

    const/16 v22, 0x0

    .line 78
    const-string v15, ", "

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object v14, v0

    invoke-static/range {v14 .. v22}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    :cond_18
    sget-object v0, Le7/E;->a:Le7/E;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v14

    .line 80
    sget v0, Le/e;->c2:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    .line 81
    new-instance v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$b;

    move-object v10, v0

    invoke-direct/range {v10 .. v15}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$b;-><init>(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;LI2/L$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_19
    move-object/from16 v0, p0

    .line 82
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    iget-object v3, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->i:LI2/L$f;

    invoke-virtual {v3}, LI2/L$f;->l()LI2/L$d$o;

    move-result-object v3

    const/4 v4, 0x1

    new-array v5, v4, [LI2/L$d;

    aput-object v3, v5, v9

    invoke-static {v2, v5}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->D(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;[LI2/L$d;)Z

    move-result v2

    if-eqz v2, :cond_1b

    .line 83
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->i:LI2/L$f;

    invoke-virtual {v2}, LI2/L$f;->l()LI2/L$d$o;

    move-result-object v5

    if-eqz v5, :cond_1b

    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    .line 84
    new-instance v2, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$b;

    .line 85
    sget v11, Le/l;->ff:I

    new-array v12, v9, [Ljava/lang/Object;

    const/4 v14, 0x4

    const/4 v15, 0x0

    const/4 v13, 0x0

    move-object v10, v4

    invoke-static/range {v10 .. v15}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    .line 86
    invoke-virtual {v5}, LI2/L$d$o;->b()Ljava/util/List;

    move-result-object v3

    if-eqz v3, :cond_1a

    invoke-static {v4, v3}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->S(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Ljava/util/List;)Ljava/lang/String;

    move-result-object v3

    :goto_2
    move-object v7, v3

    goto :goto_3

    :cond_1a
    const/4 v3, 0x0

    goto :goto_2

    .line 87
    :goto_3
    sget v3, Le/e;->w1:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    move-object v3, v2

    .line 88
    invoke-direct/range {v3 .. v8}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$b;-><init>(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;LI2/L$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 89
    :cond_1b
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    iget-object v3, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->i:LI2/L$f;

    invoke-virtual {v3}, LI2/L$f;->d()LI2/L$d$d;

    move-result-object v3

    const/4 v4, 0x1

    new-array v5, v4, [LI2/L$d;

    aput-object v3, v5, v9

    invoke-static {v2, v5}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->D(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;[LI2/L$d;)Z

    move-result v2

    if-eqz v2, :cond_1c

    .line 90
    new-instance v2, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$b;

    iget-object v11, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    .line 91
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->i:LI2/L$f;

    invoke-virtual {v3}, LI2/L$f;->d()LI2/L$d$d;

    move-result-object v12

    .line 92
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    sget v4, Le/l;->gf:I

    new-array v5, v9, [Ljava/lang/Object;

    const/4 v7, 0x4

    const/4 v8, 0x0

    const/4 v6, 0x0

    invoke-static/range {v3 .. v8}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v13

    .line 93
    sget v3, Le/e;->Y:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    const/16 v16, 0x4

    const/16 v17, 0x0

    const/4 v14, 0x0

    move-object v10, v2

    .line 94
    invoke-direct/range {v10 .. v17}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$b;-><init>(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;LI2/L$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/h;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 95
    :cond_1c
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    iget-object v3, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->i:LI2/L$f;

    invoke-virtual {v3}, LI2/L$f;->r()LI2/L$d$u;

    move-result-object v3

    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->i:LI2/L$f;

    invoke-virtual {v4}, LI2/L$f;->u()LI2/L$d$x;

    move-result-object v4

    const/4 v5, 0x2

    new-array v5, v5, [LI2/L$d;

    aput-object v3, v5, v9

    const/4 v3, 0x1

    aput-object v4, v5, v3

    invoke-static {v2, v5}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->D(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;[LI2/L$d;)Z

    move-result v2

    if-eqz v2, :cond_1d

    .line 96
    new-instance v2, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$b;

    iget-object v11, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    iget-object v3, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->i:LI2/L$f;

    invoke-virtual {v3}, LI2/L$f;->r()LI2/L$d$u;

    move-result-object v12

    .line 97
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$h$a;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    sget v4, Le/l;->df:I

    new-array v5, v9, [Ljava/lang/Object;

    const/4 v7, 0x4

    const/4 v8, 0x0

    const/4 v6, 0x0

    invoke-static/range {v3 .. v8}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v13

    .line 98
    sget v3, Le/e;->h3:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    const/16 v16, 0x4

    const/16 v17, 0x0

    const/4 v14, 0x0

    move-object v10, v2

    .line 99
    invoke-direct/range {v10 .. v17}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$b;-><init>(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;LI2/L$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/h;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_1d
    return-void
.end method
