.class public final LI2/g$j;
.super Lkotlin/jvm/internal/r;
.source "AllowListViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/g;->t(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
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

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Integer;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LI2/g;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/g;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/g$j;->e:LI2/g;

    .line 2
    .line 3
    iput-object p2, p0, LI2/g$j;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LI2/g$j;->j:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/g$j;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 13

    .line 2
    iget-object v0, p0, LI2/g$j;->e:LI2/g;

    invoke-virtual {v0}, LI2/g;->n()Ljava/util/List;

    move-result-object v0

    .line 3
    iget-object v1, p0, LI2/g$j;->i:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v1

    .line 4
    iget-object v2, p0, LI2/g$j;->e:LI2/g;

    invoke-static {v2}, LI2/g;->e(LI2/g;)Lcom/adguard/android/management/filtering/a;

    move-result-object v2

    iget-object v3, p0, LI2/g$j;->i:Ljava/lang/String;

    invoke-static {v0, v3}, Lf7/q;->E0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    const/16 v11, 0x3e

    const/4 v12, 0x0

    const-string v5, "\n"

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-static/range {v4 .. v12}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v2, v0}, Lcom/adguard/android/management/filtering/a;->v9(Ljava/lang/String;)V

    .line 5
    iget-object v0, p0, LI2/g$j;->e:LI2/g;

    invoke-static {v0}, LI2/g;->e(LI2/g;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    iget-object v2, p0, LI2/g$j;->e:LI2/g;

    invoke-virtual {v2}, LI2/g;->p()Ljava/util/List;

    move-result-object v2

    .line 6
    iget-object v3, p0, LI2/g$j;->i:Ljava/lang/String;

    invoke-static {v2, v3}, Lf7/q;->E0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    .line 7
    const-string v5, "\n"

    invoke-static/range {v4 .. v12}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    .line 8
    invoke-interface {v0, v2}, Lcom/adguard/android/management/filtering/a;->R1(Ljava/lang/String;)V

    .line 9
    iget-object v0, p0, LI2/g$j;->j:Lkotlin/jvm/functions/Function1;

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
