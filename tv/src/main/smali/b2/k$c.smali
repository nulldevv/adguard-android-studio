.class public final Lb2/k$c;
.super Lkotlin/jvm/internal/r;
.source "TvDialogAllowlistRemoveItemViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/k;->i(Ljava/lang/String;)V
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
.field public final synthetic e:Lb2/k;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lb2/k;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/k$c;->e:Lb2/k;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/k$c;->i:Ljava/lang/String;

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
    invoke-virtual {p0}, Lb2/k$c;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 12

    .line 2
    iget-object v0, p0, Lb2/k$c;->e:Lb2/k;

    invoke-static {v0}, Lb2/k;->a(Lb2/k;)Ljava/util/List;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lb2/k$c;->e:Lb2/k;

    invoke-static {v1}, Lb2/k;->d(Lb2/k;)Lcom/adguard/android/management/filtering/a;

    move-result-object v1

    iget-object v2, p0, Lb2/k$c;->i:Ljava/lang/String;

    invoke-static {v0, v2}, Ln6/q;->E0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    const/16 v10, 0x3e

    const/4 v11, 0x0

    const-string v4, "\n"

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-static/range {v3 .. v11}, Ln6/q;->v0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1, v0}, Lcom/adguard/android/management/filtering/a;->C1(Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lb2/k$c;->e:Lb2/k;

    invoke-static {v0}, Lb2/k;->d(Lb2/k;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    iget-object v1, p0, Lb2/k$c;->e:Lb2/k;

    invoke-static {v1}, Lb2/k;->c(Lb2/k;)Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, Lb2/k$c;->i:Ljava/lang/String;

    invoke-static {v1, v2}, Ln6/q;->E0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    const-string v4, "\n"

    invoke-static/range {v3 .. v11}, Ln6/q;->v0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->N(Ljava/lang/String;)V

    .line 5
    iget-object v0, p0, Lb2/k$c;->e:Lb2/k;

    invoke-virtual {v0}, Lb2/k;->h()V

    return-void
.end method
