.class public final LI2/g$k;
.super Lkotlin/jvm/internal/r;
.source "AllowListViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/g;->u(ILjava/lang/String;Z)V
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
.field public final synthetic e:LI2/g;

.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Z


# direct methods
.method public constructor <init>(LI2/g;ILjava/lang/String;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/g$k;->e:LI2/g;

    .line 2
    .line 3
    iput p2, p0, LI2/g$k;->i:I

    .line 4
    .line 5
    iput-object p3, p0, LI2/g$k;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-boolean p4, p0, LI2/g$k;->k:Z

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/g$k;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 12

    .line 2
    iget-object v0, p0, LI2/g$k;->e:LI2/g;

    invoke-virtual {v0}, LI2/g;->n()Ljava/util/List;

    move-result-object v1

    .line 3
    iget v0, p0, LI2/g$k;->i:I

    const/4 v2, -0x1

    if-eq v0, v2, :cond_0

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v0

    iget v2, p0, LI2/g$k;->i:I

    if-gt v0, v2, :cond_1

    :cond_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    .line 4
    :cond_1
    iget-object v0, p0, LI2/g$k;->j:Ljava/lang/String;

    invoke-interface {v1, v2, v0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 5
    iget-object v0, p0, LI2/g$k;->e:LI2/g;

    invoke-static {v0}, LI2/g;->e(LI2/g;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    const/16 v8, 0x3e

    const/4 v9, 0x0

    const-string v2, "\n"

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v9}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->v9(Ljava/lang/String;)V

    .line 6
    iget-boolean v0, p0, LI2/g$k;->k:Z

    if-nez v0, :cond_2

    .line 7
    iget-object v0, p0, LI2/g$k;->e:LI2/g;

    invoke-static {v0}, LI2/g;->e(LI2/g;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    iget-object v1, p0, LI2/g$k;->e:LI2/g;

    invoke-virtual {v1}, LI2/g;->p()Ljava/util/List;

    move-result-object v1

    .line 8
    iget-object v2, p0, LI2/g$k;->j:Ljava/lang/String;

    invoke-static {v1, v2}, Lf7/q;->I0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    const/16 v10, 0x3e

    const/4 v11, 0x0

    .line 9
    const-string v4, "\n"

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-static/range {v3 .. v11}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    .line 10
    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->R1(Ljava/lang/String;)V

    :cond_2
    return-void
.end method
