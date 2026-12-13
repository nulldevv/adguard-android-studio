.class public final LI2/g$h;
.super Lkotlin/jvm/internal/r;
.source "AllowListViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/g;->q(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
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
            "Landroid/graphics/drawable/Drawable;",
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
            "Landroid/graphics/drawable/Drawable;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/g$h;->e:LI2/g;

    .line 2
    .line 3
    iput-object p2, p0, LI2/g$h;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LI2/g$h;->j:Lkotlin/jvm/functions/Function1;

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
    invoke-virtual {p0}, LI2/g$h;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, LI2/g$h;->e:LI2/g;

    iget-object v1, p0, LI2/g$h;->i:Ljava/lang/String;

    invoke-static {v0, v1}, LI2/g;->c(LI2/g;Ljava/lang/String;)Le7/n;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, LI2/g$h;->e:LI2/g;

    iget-object v2, p0, LI2/g$h;->j:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0}, Le7/n;->a()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v0}, Le7/n;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lt1/c;

    .line 3
    invoke-static {v1}, LI2/g;->f(LI2/g;)LK/a;

    move-result-object v4

    invoke-virtual {v0}, Lt1/c;->e()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1}, LI2/g;->d(LI2/g;)LW2/c;

    move-result-object v1

    invoke-virtual {v1, v3}, LW2/c;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v0, v1, v2}, LK/a;->f(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, LI2/g$h;->e:LI2/g;

    invoke-static {v0}, LI2/g;->f(LI2/g;)LK/a;

    move-result-object v0

    iget-object v1, p0, LI2/g$h;->i:Ljava/lang/String;

    const/4 v2, 0x0

    iget-object v3, p0, LI2/g$h;->j:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0, v1, v2, v3}, LK/a;->f(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    :goto_0
    return-void
.end method
