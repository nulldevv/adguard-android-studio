.class public final LI2/O$c;
.super Lkotlin/jvm/internal/r;
.source "PermissionsForAutoUpdateViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/O;->e(J)Lm3/H;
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
.field public final synthetic e:LI2/O;


# direct methods
.method public constructor <init>(LI2/O;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/O$c;->e:LI2/O;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/O$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 13

    .line 2
    iget-object v0, p0, LI2/O$c;->e:LI2/O;

    invoke-virtual {v0}, LI2/O;->g()Lo/a;

    move-result-object v0

    invoke-interface {v0}, Lo/a;->a()Z

    move-result v0

    .line 3
    iget-object v1, p0, LI2/O$c;->e:LI2/O;

    invoke-virtual {v1}, LI2/O;->g()Lo/a;

    move-result-object v1

    invoke-interface {v1}, Lo/a;->b()Z

    move-result v1

    if-nez v0, :cond_0

    if-nez v1, :cond_0

    .line 4
    sget-object v0, LI2/O$b$b;->a:LI2/O$b$b;

    goto :goto_0

    :cond_0
    if-nez v0, :cond_1

    .line 5
    sget-object v0, LI2/O$b$a;->a:LI2/O$b$a;

    goto :goto_0

    :cond_1
    if-nez v1, :cond_2

    .line 6
    sget-object v0, LI2/O$b$d;->a:LI2/O$b$d;

    goto :goto_0

    .line 7
    :cond_2
    sget-object v0, LI2/O$b$c;->a:LI2/O$b$c;

    .line 8
    :goto_0
    iget-object v1, p0, LI2/O$c;->e:LI2/O;

    invoke-virtual {v1}, LI2/O;->h()Lg5/l;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 9
    sget-object v1, LI2/O$b$c;->a:LI2/O$b$c;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    sget-object v1, LI2/O$b$a;->a:LI2/O$b$a;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    return-void

    .line 10
    :cond_3
    iget-object v0, p0, LI2/O$c;->e:LI2/O;

    invoke-static {v0}, LI2/O;->c(LI2/O;)Lm3/e;

    move-result-object v1

    iget-object v0, p0, LI2/O$c;->e:LI2/O;

    invoke-static {v0}, LI2/O;->d(LI2/O;)Lm3/N;

    move-result-object v0

    invoke-interface {v0}, Lm3/N;->getBackground()Lm3/P;

    move-result-object v2

    const-class v0, LI2/O$a;

    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v3

    const/4 v4, 0x1

    new-array v5, v4, [Lkotlin/reflect/KClass;

    const/4 v4, 0x0

    aput-object v3, v5, v4

    const/16 v11, 0x1d0

    const/4 v12, 0x0

    const-wide/16 v3, 0x64

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-static/range {v1 .. v12}, Lm3/h;->b(Lm3/e;Lm3/P;J[Lkotlin/reflect/KClass;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lt7/a;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LI2/O$a;

    if-nez v1, :cond_4

    return-void

    .line 11
    :cond_4
    iget-object v2, p0, LI2/O$c;->e:LI2/O;

    invoke-static {v2}, LI2/O;->c(LI2/O;)Lm3/e;

    move-result-object v2

    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v0

    invoke-interface {v2, v0}, Lm3/e;->d(Ljava/lang/Object;)V

    .line 12
    iget-object v0, p0, LI2/O$c;->e:LI2/O;

    invoke-virtual {v1}, LI2/O$a;->a()Lz/d;

    move-result-object v2

    invoke-virtual {v1}, LI2/O$a;->b()Lz/e;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, LM5/a;->a(LJ3/g;LJ3/k;)V

    return-void
.end method
