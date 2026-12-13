.class public final LI2/d$d;
.super Lkotlin/jvm/internal/r;
.source "AdBlockingViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/d;->i(Z)V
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
.field public final synthetic e:LI2/d;

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(LI2/d;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/d$d;->e:LI2/d;

    .line 2
    .line 3
    iput-boolean p2, p0, LI2/d$d;->i:Z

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
    invoke-virtual {p0}, LI2/d$d;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    sget-object v0, Lcom/adguard/android/management/filtering/a;->b:Lcom/adguard/android/management/filtering/a$b;

    invoke-virtual {v0}, Lcom/adguard/android/management/filtering/a$b;->b()Ljava/util/List;

    move-result-object v0

    iget-object v1, p0, LI2/d$d;->e:LI2/d;

    iget-boolean v2, p0, LI2/d$d;->i:Z

    .line 3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    .line 4
    invoke-static {v1}, LI2/d;->c(LI2/d;)Lcom/adguard/android/management/filtering/a;

    move-result-object v4

    invoke-interface {v4, v3}, Lcom/adguard/android/management/filtering/a;->L3(I)Lp1/d;

    move-result-object v3

    if-eqz v3, :cond_0

    .line 5
    invoke-static {v1}, LI2/d;->c(LI2/d;)Lcom/adguard/android/management/filtering/a;

    move-result-object v4

    invoke-interface {v4, v3, v2}, Lcom/adguard/android/management/filtering/a;->Y9(Lp1/d;Z)V

    goto :goto_0

    .line 6
    :cond_1
    iget-object v0, p0, LI2/d$d;->e:LI2/d;

    invoke-static {v0}, LI2/d;->d(LI2/d;)V

    return-void
.end method
