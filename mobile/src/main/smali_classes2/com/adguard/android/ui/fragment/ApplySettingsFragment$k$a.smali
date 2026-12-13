.class public final Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;
.super Lkotlin/jvm/internal/r;
.source "ApplySettingsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k;->a(LN4/J;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

.field public final synthetic i:LI2/j$f;

.field public final synthetic j:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$f;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->j:Landroidx/recyclerview/widget/RecyclerView;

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

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 20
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

    const/4 v2, 0x3

    const/4 v3, 0x2

    const-string v4, "$this$entities"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v4, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$c;

    iget-object v5, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    invoke-direct {v4, v5}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$c;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 3
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    iget-object v5, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v5}, LI2/j$f;->k()LI2/j$c$i;

    move-result-object v5

    const/4 v6, 0x1

    new-array v7, v6, [LI2/j$c;

    const/4 v8, 0x0

    aput-object v5, v7, v8

    invoke-static {v4, v7}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment;->z(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;[LI2/j$c;)Z

    move-result v4

    if-eqz v4, :cond_0

    .line 4
    new-instance v4, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$d;

    iget-object v5, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    sget v7, Le/l;->y2:I

    invoke-direct {v4, v5, v7}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;I)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v4}, LI2/j$f;->k()LI2/j$c$i;

    move-result-object v11

    if-eqz v11, :cond_0

    iget-object v10, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->j:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v5, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;

    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    sget v7, Le/l;->m2:I

    invoke-virtual {v11}, LI2/j$c;->a()Ljava/lang/Object;

    move-result-object v9

    filled-new-array {v9}, [Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {v4, v7, v9}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    const-string v4, "getString(...)"

    invoke-static {v12, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v14, 0x4

    const/4 v15, 0x0

    const/4 v13, 0x0

    move-object v9, v5

    invoke-direct/range {v9 .. v15}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    :cond_0
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    iget-object v5, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v5}, LI2/j$f;->f()LI2/j$c$e;

    move-result-object v5

    iget-object v7, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v7}, LI2/j$f;->d()LI2/j$c$d;

    move-result-object v7

    iget-object v9, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v9}, LI2/j$f;->s()LI2/j$c$r;

    move-result-object v9

    iget-object v10, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v10}, LI2/j$f;->g()LI2/j$c$f;

    move-result-object v10

    const/4 v11, 0x4

    new-array v11, v11, [LI2/j$c;

    aput-object v5, v11, v8

    aput-object v7, v11, v6

    aput-object v9, v11, v3

    aput-object v10, v11, v2

    invoke-static {v4, v11}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment;->z(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;[LI2/j$c;)Z

    move-result v4

    if-eqz v4, :cond_7

    .line 7
    new-instance v4, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$d;

    iget-object v5, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    sget v7, Le/l;->t2:I

    invoke-direct {v4, v5, v7}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;I)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v4}, LI2/j$f;->f()LI2/j$c$e;

    move-result-object v4

    if-eqz v4, :cond_1

    iget-object v5, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    new-instance v7, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;

    sget v10, Le/l;->h2:I

    new-array v11, v8, [Ljava/lang/Object;

    const/4 v13, 0x4

    const/4 v14, 0x0

    const/4 v12, 0x0

    move-object v9, v5

    invoke-static/range {v9 .. v14}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v4}, LI2/j$c$e;->b()Ljava/util/List;

    move-result-object v10

    const/16 v17, 0x3e

    const/16 v18, 0x0

    const-string v11, ", "

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    invoke-static/range {v10 .. v18}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v7, v5, v4, v9, v10}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v1, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    :cond_1
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v4}, LI2/j$f;->m()LI2/j$c$k;

    move-result-object v11

    if-eqz v11, :cond_2

    iget-object v10, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    new-instance v4, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;

    sget v13, Le/l;->o2:I

    new-array v14, v8, [Ljava/lang/Object;

    const/16 v16, 0x4

    const/16 v17, 0x0

    const/4 v15, 0x0

    move-object v12, v10

    invoke-static/range {v12 .. v17}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    const/4 v14, 0x4

    const/4 v13, 0x0

    move-object v9, v4

    invoke-direct/range {v9 .. v15}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    :cond_2
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v4}, LI2/j$f;->d()LI2/j$c$d;

    move-result-object v4

    if-eqz v4, :cond_3

    iget-object v5, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    new-instance v7, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;

    sget v10, Le/l;->g2:I

    new-array v11, v8, [Ljava/lang/Object;

    const/4 v13, 0x4

    const/4 v14, 0x0

    const/4 v12, 0x0

    move-object v9, v5

    invoke-static/range {v9 .. v14}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v4}, LI2/j$c;->a()Ljava/lang/Object;

    move-result-object v10

    move-object v11, v10

    check-cast v11, Ljava/lang/Iterable;

    sget-object v17, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a$a;

    const/16 v18, 0x1e

    const/16 v19, 0x0

    const-string v12, ", "

    const/4 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    invoke-static/range {v11 .. v19}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v7, v5, v4, v9, v10}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v1, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    :cond_3
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v4}, LI2/j$f;->l()LI2/j$c$j;

    move-result-object v11

    if-eqz v11, :cond_4

    iget-object v10, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    new-instance v4, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;

    sget v13, Le/l;->n2:I

    new-array v14, v8, [Ljava/lang/Object;

    const/16 v16, 0x4

    const/16 v17, 0x0

    const/4 v15, 0x0

    move-object v12, v10

    invoke-static/range {v12 .. v17}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    const/4 v14, 0x4

    const/4 v13, 0x0

    move-object v9, v4

    invoke-direct/range {v9 .. v15}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    :cond_4
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v4}, LI2/j$f;->s()LI2/j$c$r;

    move-result-object v11

    if-eqz v11, :cond_5

    iget-object v10, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    new-instance v4, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;

    sget v13, Le/l;->B2:I

    new-array v14, v8, [Ljava/lang/Object;

    const/16 v16, 0x4

    const/16 v17, 0x0

    const/4 v15, 0x0

    move-object v12, v10

    invoke-static/range {v12 .. v17}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    const/4 v14, 0x4

    const/4 v13, 0x0

    move-object v9, v4

    invoke-direct/range {v9 .. v15}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    :cond_5
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v4}, LI2/j$f;->p()LI2/j$c$n;

    move-result-object v11

    if-eqz v11, :cond_6

    iget-object v10, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    new-instance v4, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;

    sget v13, Le/l;->r2:I

    new-array v14, v8, [Ljava/lang/Object;

    const/16 v16, 0x4

    const/16 v17, 0x0

    const/4 v15, 0x0

    move-object v12, v10

    invoke-static/range {v12 .. v17}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    const/4 v14, 0x4

    const/4 v13, 0x0

    move-object v9, v4

    invoke-direct/range {v9 .. v15}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 14
    :cond_6
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v4}, LI2/j$f;->g()LI2/j$c$f;

    move-result-object v11

    if-eqz v11, :cond_7

    iget-object v10, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    new-instance v4, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;

    sget v13, Le/l;->i2:I

    new-array v14, v8, [Ljava/lang/Object;

    const/16 v16, 0x4

    const/16 v17, 0x0

    const/4 v15, 0x0

    move-object v12, v10

    invoke-static/range {v12 .. v17}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    const/4 v14, 0x4

    const/4 v13, 0x0

    move-object v9, v4

    invoke-direct/range {v9 .. v15}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    :cond_7
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    iget-object v5, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v5}, LI2/j$f;->r()LI2/j$c$q;

    move-result-object v5

    new-array v7, v6, [LI2/j$c;

    aput-object v5, v7, v8

    invoke-static {v4, v7}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment;->z(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;[LI2/j$c;)Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_c

    .line 16
    new-instance v4, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$d;

    iget-object v7, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    sget v9, Le/l;->z2:I

    invoke-direct {v4, v7, v9}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;I)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 17
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v4}, LI2/j$f;->r()LI2/j$c$q;

    move-result-object v4

    if-eqz v4, :cond_c

    iget-object v10, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    iget-object v7, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 18
    invoke-static {v10}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment;->D(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)LC5/b;

    move-result-object v9

    if-nez v9, :cond_9

    .line 19
    new-instance v9, LC5/b;

    invoke-virtual {v4}, LI2/j$c$q;->b()Lcom/adguard/android/management/filtering/StealthModeLevel;

    move-result-object v4

    if-eqz v4, :cond_8

    invoke-static {v10, v4}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment;->B(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lcom/adguard/android/management/filtering/StealthModeLevel;)Lcom/adguard/android/management/filtering/StealthModeLevel;

    move-result-object v4

    goto :goto_0

    :cond_8
    move-object v4, v5

    :goto_0
    invoke-direct {v9, v4}, LC5/b;-><init>(Ljava/lang/Object;)V

    invoke-static {v10, v9}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment;->H(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LC5/b;)V

    goto :goto_2

    .line 20
    :cond_9
    invoke-static {v10}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment;->D(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)LC5/b;

    move-result-object v9

    if-eqz v9, :cond_b

    invoke-virtual {v4}, LI2/j$c$q;->b()Lcom/adguard/android/management/filtering/StealthModeLevel;

    move-result-object v4

    if-eqz v4, :cond_a

    invoke-static {v10, v4}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment;->B(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lcom/adguard/android/management/filtering/StealthModeLevel;)Lcom/adguard/android/management/filtering/StealthModeLevel;

    move-result-object v4

    goto :goto_1

    :cond_a
    move-object v4, v5

    :goto_1
    invoke-virtual {v9, v4}, LC5/b;->e(Ljava/lang/Object;)V

    .line 21
    :cond_b
    :goto_2
    new-instance v4, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$e;

    new-instance v11, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a$b;

    invoke-direct {v11, v10}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a$b;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)V

    .line 22
    invoke-static {}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;->values()[Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;

    move-result-object v9

    invoke-static {v9}, Lf7/i;->y0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    .line 23
    new-instance v13, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a$c;

    invoke-direct {v13, v10, v7}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a$c;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Landroidx/recyclerview/widget/RecyclerView;)V

    .line 24
    sget v14, Le/l;->J2:I

    .line 25
    new-instance v15, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a$d;

    invoke-direct {v15, v10}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a$d;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)V

    move-object v9, v4

    invoke-direct/range {v9 .. v15}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$e;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lt7/a;Ljava/util/List;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function1;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    :cond_c
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    iget-object v7, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v7}, LI2/j$f;->h()LI2/j$c$g;

    move-result-object v7

    iget-object v9, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v9}, LI2/j$f;->i()LI2/j$c$o;

    move-result-object v9

    iget-object v10, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v10}, LI2/j$f;->j()LI2/j$c$h;

    move-result-object v10

    new-array v2, v2, [LI2/j$c;

    aput-object v7, v2, v8

    aput-object v9, v2, v6

    aput-object v10, v2, v3

    invoke-static {v4, v2}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment;->z(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;[LI2/j$c;)Z

    move-result v2

    if-eqz v2, :cond_12

    .line 27
    new-instance v2, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$d;

    iget-object v3, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    sget v4, Le/l;->x2:I

    invoke-direct {v2, v3, v4}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;I)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v2}, LI2/j$f;->i()LI2/j$c$o;

    move-result-object v2

    if-eqz v2, :cond_e

    iget-object v3, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    iget-object v4, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 29
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    invoke-virtual {v2}, LI2/j$c;->a()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LI3/b;

    .line 31
    invoke-virtual {v2}, LI2/j$c$o;->b()LI3/a;

    move-result-object v10

    if-eqz v9, :cond_d

    if-eqz v10, :cond_d

    .line 32
    invoke-static {v3}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment;->C(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)LF5/f;

    move-result-object v11

    invoke-virtual {v10, v11}, LI3/a;->f(LF5/f;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, "append(...)"

    invoke-static {v7, v10}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v11, 0xa

    .line 33
    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {v7, v10}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v9}, LI3/b;->c()LI3/c;

    move-result-object v9

    invoke-static {v9}, Lh2/J;->a(LI3/c;)I

    move-result v9

    invoke-virtual {v4, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_3

    .line 35
    :cond_d
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    sget v9, Le/l;->K2:I

    invoke-virtual {v4, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    :goto_3
    new-instance v4, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;

    sget v10, Le/l;->k2:I

    new-array v11, v8, [Ljava/lang/Object;

    const/4 v13, 0x4

    const/4 v14, 0x0

    const/4 v12, 0x0

    move-object v9, v3

    invoke-static/range {v9 .. v14}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v4, v3, v2, v9, v7}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    :cond_e
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v2}, LI2/j$f;->h()LI2/j$c$g;

    move-result-object v11

    if-eqz v11, :cond_f

    iget-object v10, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    new-instance v2, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;

    sget v13, Le/l;->j2:I

    new-array v14, v8, [Ljava/lang/Object;

    const/16 v16, 0x4

    const/16 v17, 0x0

    const/4 v15, 0x0

    move-object v12, v10

    invoke-static/range {v12 .. v17}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    const/4 v14, 0x4

    const/4 v13, 0x0

    move-object v9, v2

    invoke-direct/range {v9 .. v15}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 38
    :cond_f
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v2}, LI2/j$f;->n()LI2/j$c$l;

    move-result-object v11

    if-eqz v11, :cond_10

    iget-object v10, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    new-instance v2, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;

    sget v13, Le/l;->p2:I

    new-array v14, v8, [Ljava/lang/Object;

    const/16 v16, 0x4

    const/16 v17, 0x0

    const/4 v15, 0x0

    move-object v12, v10

    invoke-static/range {v12 .. v17}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    const/4 v14, 0x4

    const/4 v13, 0x0

    move-object v9, v2

    invoke-direct/range {v9 .. v15}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    :cond_10
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v2}, LI2/j$f;->j()LI2/j$c$h;

    move-result-object v11

    if-eqz v11, :cond_11

    iget-object v10, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    new-instance v2, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;

    sget v13, Le/l;->l2:I

    new-array v14, v8, [Ljava/lang/Object;

    const/16 v16, 0x4

    const/16 v17, 0x0

    const/4 v15, 0x0

    move-object v12, v10

    invoke-static/range {v12 .. v17}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    const/4 v14, 0x4

    const/4 v13, 0x0

    move-object v9, v2

    invoke-direct/range {v9 .. v15}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 40
    :cond_11
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v2}, LI2/j$f;->o()LI2/j$c$m;

    move-result-object v11

    if-eqz v11, :cond_12

    iget-object v10, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    new-instance v2, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;

    sget v13, Le/l;->q2:I

    new-array v14, v8, [Ljava/lang/Object;

    const/16 v16, 0x4

    const/16 v17, 0x0

    const/4 v15, 0x0

    move-object v12, v10

    invoke-static/range {v12 .. v17}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    const/4 v14, 0x4

    const/4 v13, 0x0

    move-object v9, v2

    invoke-direct/range {v9 .. v15}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    :cond_12
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    iget-object v3, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v3}, LI2/j$f;->c()LI2/j$c$c;

    move-result-object v3

    new-array v4, v6, [LI2/j$c;

    aput-object v3, v4, v8

    invoke-static {v2, v4}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment;->z(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;[LI2/j$c;)Z

    move-result v2

    if-eqz v2, :cond_13

    .line 42
    new-instance v2, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$d;

    iget-object v3, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    sget v4, Le/l;->w2:I

    invoke-direct {v2, v3, v4}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;I)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v2}, LI2/j$f;->c()LI2/j$c$c;

    move-result-object v11

    if-eqz v11, :cond_13

    iget-object v10, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    new-instance v2, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;

    sget v13, Le/l;->f2:I

    new-array v14, v8, [Ljava/lang/Object;

    const/16 v16, 0x4

    const/16 v17, 0x0

    const/4 v15, 0x0

    move-object v12, v10

    invoke-static/range {v12 .. v17}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    const/4 v14, 0x4

    const/4 v13, 0x0

    move-object v9, v2

    invoke-direct/range {v9 .. v15}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 44
    :cond_13
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    iget-object v3, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v3}, LI2/j$f;->b()LI2/j$c$b;

    move-result-object v3

    new-array v4, v6, [LI2/j$c;

    aput-object v3, v4, v8

    invoke-static {v2, v4}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment;->z(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;[LI2/j$c;)Z

    move-result v2

    if-eqz v2, :cond_15

    .line 45
    new-instance v2, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$d;

    iget-object v3, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    sget v4, Le/l;->v2:I

    invoke-direct {v2, v3, v4}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;I)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v2}, LI2/j$f;->b()LI2/j$c$b;

    move-result-object v2

    if-eqz v2, :cond_15

    iget-object v3, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    new-instance v4, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;

    sget v10, Le/l;->e2:I

    new-array v11, v8, [Ljava/lang/Object;

    const/4 v13, 0x4

    const/4 v14, 0x0

    const/4 v12, 0x0

    move-object v9, v3

    invoke-static/range {v9 .. v14}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2}, LI2/j$c$b;->b()Ljava/util/List;

    move-result-object v9

    invoke-static {v9}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v9

    move-object v10, v9

    check-cast v10, Ljava/util/List;

    if-eqz v10, :cond_14

    const/16 v17, 0x3e

    const/16 v18, 0x0

    const-string v11, ", "

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    invoke-static/range {v10 .. v18}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    :cond_14
    invoke-direct {v4, v3, v2, v7, v5}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 47
    :cond_15
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    iget-object v3, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v3}, LI2/j$f;->a()LI2/j$c$a;

    move-result-object v3

    new-array v4, v6, [LI2/j$c;

    aput-object v3, v4, v8

    invoke-static {v2, v4}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment;->z(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;[LI2/j$c;)Z

    move-result v2

    if-eqz v2, :cond_16

    .line 48
    new-instance v2, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$d;

    iget-object v3, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    sget v4, Le/l;->A2:I

    invoke-direct {v2, v3, v4}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;I)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 49
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v2}, LI2/j$f;->a()LI2/j$c$a;

    move-result-object v2

    if-eqz v2, :cond_16

    iget-object v3, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    new-instance v4, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;

    sget v10, Le/l;->C2:I

    new-array v11, v8, [Ljava/lang/Object;

    const/4 v13, 0x4

    const/4 v14, 0x0

    const/4 v12, 0x0

    move-object v9, v3

    invoke-static/range {v9 .. v14}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2}, LI2/j$c;->a()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-direct {v4, v3, v2, v5, v7}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 50
    :cond_16
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    iget-object v3, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v3}, LI2/j$f;->q()LI2/j$c$p;

    move-result-object v3

    new-array v4, v6, [LI2/j$c;

    aput-object v3, v4, v8

    invoke-static {v2, v4}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment;->z(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;[LI2/j$c;)Z

    move-result v2

    if-eqz v2, :cond_17

    .line 51
    new-instance v2, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$d;

    iget-object v3, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    sget v4, Le/l;->u2:I

    invoke-direct {v2, v3, v4}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;I)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 52
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->i:LI2/j$f;

    invoke-virtual {v2}, LI2/j$f;->q()LI2/j$c$p;

    move-result-object v11

    if-eqz v11, :cond_17

    iget-object v10, v0, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$k$a;->e:Lcom/adguard/android/ui/fragment/ApplySettingsFragment;

    new-instance v15, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;

    sget v3, Le/l;->s2:I

    new-array v4, v8, [Ljava/lang/Object;

    const/4 v6, 0x4

    const/4 v7, 0x0

    const/4 v5, 0x0

    move-object v2, v10

    invoke-static/range {v2 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    const/4 v14, 0x4

    const/4 v2, 0x0

    const/4 v13, 0x0

    move-object v9, v15

    move-object v3, v15

    move-object v15, v2

    invoke-direct/range {v9 .. v15}, Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_17
    return-void
.end method
