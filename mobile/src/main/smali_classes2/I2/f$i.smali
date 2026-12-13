.class public final LI2/f$i;
.super Lkotlin/jvm/internal/r;
.source "AddFilterRuleViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/f;->B()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/f$i$a;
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
.field public final synthetic e:LI2/f;


# direct methods
.method public constructor <init>(LI2/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/f$i;->e:LI2/f;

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
    invoke-virtual {p0}, LI2/f$i;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LI2/f$i;->e:LI2/f;

    invoke-static {v0}, LI2/f;->s(LI2/f;)LY4/a;

    move-result-object v0

    invoke-virtual {v0}, LY4/a;->b()Lm3/b;

    move-result-object v0

    invoke-virtual {v0}, Lm3/b;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/f$a;

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {v0}, LI2/f$a;->d()LI2/f$b;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_1

    return-void

    :cond_1
    if-eqz v0, :cond_6

    .line 4
    invoke-virtual {v0}, LI2/f$a;->f()LC5/a;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-virtual {v0}, LC5/a;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_6

    invoke-static {v0}, LN8/o;->c1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    goto :goto_1

    .line 5
    :cond_2
    iget-object v1, p0, LI2/f$i;->e:LI2/f;

    invoke-static {v1}, LI2/f;->q(LI2/f;)LT2/c;

    move-result-object v1

    if-eqz v1, :cond_6

    invoke-interface {v1}, LT2/c;->J0()LT2/h;

    move-result-object v1

    if-nez v1, :cond_3

    goto :goto_1

    :cond_3
    sget-object v2, LI2/f$i$a;->a:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v2, v1

    const/4 v2, 0x1

    if-eq v1, v2, :cond_5

    const/4 v2, 0x2

    if-eq v1, v2, :cond_4

    goto :goto_1

    .line 6
    :cond_4
    iget-object v1, p0, LI2/f$i;->e:LI2/f;

    invoke-static {v1}, LI2/f;->p(LI2/f;)Ly/c;

    move-result-object v1

    invoke-interface {v1, v0}, Ly/c;->h0(Ljava/lang/String;)V

    goto :goto_1

    .line 7
    :cond_5
    iget-object v1, p0, LI2/f$i;->e:LI2/f;

    invoke-static {v1}, LI2/f;->r(LI2/f;)Lcom/adguard/android/management/filtering/a;

    move-result-object v1

    invoke-interface {v1, v0}, Lcom/adguard/android/management/filtering/a;->h0(Ljava/lang/String;)V

    :cond_6
    :goto_1
    return-void
.end method
