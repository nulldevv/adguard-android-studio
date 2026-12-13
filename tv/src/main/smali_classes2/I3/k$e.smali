.class public final LI3/k$e;
.super Lkotlin/jvm/internal/r;
.source "SceneDialogViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI3/k;->C(Landroid/view/ViewGroup;Lz3/n;LB6/a;)V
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
.field public final synthetic e:LF3/c;

.field public final synthetic i:Landroid/view/ViewGroup;

.field public final synthetic j:LI3/k;

.field public final synthetic k:Lz3/n;


# direct methods
.method public constructor <init>(LF3/c;Landroid/view/ViewGroup;LI3/k;Lz3/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI3/k$e;->e:LF3/c;

    .line 2
    .line 3
    iput-object p2, p0, LI3/k$e;->i:Landroid/view/ViewGroup;

    .line 4
    .line 5
    iput-object p3, p0, LI3/k$e;->j:LI3/k;

    .line 6
    .line 7
    iput-object p4, p0, LI3/k$e;->k:Lz3/n;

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

.method public static synthetic a(Ljava/lang/Integer;LI3/k;Landroid/view/ViewGroup;Lz3/n;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, LI3/k$e;->b(Ljava/lang/Integer;LI3/k;Landroid/view/ViewGroup;Lz3/n;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final b(Ljava/lang/Integer;LI3/k;Landroid/view/ViewGroup;Lz3/n;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$rootView"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$dialog"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    invoke-virtual {p1, p2, p3, p0}, LI3/k;->A(Landroid/view/ViewGroup;Lz3/n;I)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-interface {p3}, Lz3/c;->dismiss()V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI3/k$e;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 3
    iget-object v2, p0, LI3/k$e;->e:LF3/c;

    invoke-virtual {v2}, LF3/c;->a()Lkotlin/jvm/functions/Function1;

    move-result-object v2

    iget-object v3, p0, LI3/k$e;->i:Landroid/view/ViewGroup;

    invoke-interface {v2, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    .line 4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    sub-long/2addr v3, v0

    long-to-double v0, v3

    const-wide v3, 0x407c200000000000L    # 450.0

    cmpg-double v0, v0, v3

    if-gez v0, :cond_0

    .line 5
    iget-object v0, p0, LI3/k$e;->j:LI3/k;

    invoke-static {v0}, LI3/k;->r(LI3/k;)Lt4/t;

    move-result-object v0

    const-wide/16 v3, 0x1c2

    invoke-interface {v0, v3, v4}, Lt4/t;->b(J)V

    .line 6
    :cond_0
    iget-object v0, p0, LI3/k$e;->i:Landroid/view/ViewGroup;

    iget-object v1, p0, LI3/k$e;->j:LI3/k;

    iget-object v3, p0, LI3/k$e;->k:Lz3/n;

    new-instance v4, LI3/l;

    invoke-direct {v4, v2, v1, v0, v3}, LI3/l;-><init>(Ljava/lang/Integer;LI3/k;Landroid/view/ViewGroup;Lz3/n;)V

    invoke-virtual {v0, v4}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
