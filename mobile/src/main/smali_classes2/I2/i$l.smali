.class public final LI2/i$l;
.super Lkotlin/jvm/internal/r;
.source "AppDetailsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/i;->w(ZZZZZ)V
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
.field public final synthetic e:LI2/i;

.field public final synthetic i:Z

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:Z

.field public final synthetic m:Z


# direct methods
.method public constructor <init>(LI2/i;ZZZZZ)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/i$l;->e:LI2/i;

    .line 2
    .line 3
    iput-boolean p2, p0, LI2/i$l;->i:Z

    .line 4
    .line 5
    iput-boolean p3, p0, LI2/i$l;->j:Z

    .line 6
    .line 7
    iput-boolean p4, p0, LI2/i$l;->k:Z

    .line 8
    .line 9
    iput-boolean p5, p0, LI2/i$l;->l:Z

    .line 10
    .line 11
    iput-boolean p6, p0, LI2/i$l;->m:Z

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/i$l;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    iget-object v0, p0, LI2/i$l;->e:LI2/i;

    invoke-static {v0}, LI2/i;->h(LI2/i;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_5

    iget-boolean v1, p0, LI2/i$l;->i:Z

    iget-object v2, p0, LI2/i$l;->e:LI2/i;

    iget-boolean v3, p0, LI2/i$l;->j:Z

    iget-boolean v4, p0, LI2/i$l;->k:Z

    iget-boolean v5, p0, LI2/i$l;->l:Z

    iget-boolean v6, p0, LI2/i$l;->m:Z

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    if-eqz v1, :cond_0

    .line 3
    invoke-static {v2}, LI2/i;->d(LI2/i;)Lcom/adguard/android/management/filtering/a;

    move-result-object v1

    invoke-interface {v1, v0}, Lcom/adguard/android/management/filtering/a;->d7(I)Lm3/s;

    move-result-object v1

    invoke-virtual {v1}, Lm3/s;->c()Ljava/lang/Object;

    :cond_0
    if-eqz v3, :cond_1

    .line 4
    invoke-static {v2}, LI2/i;->d(LI2/i;)Lcom/adguard/android/management/filtering/a;

    move-result-object v1

    invoke-interface {v1, v0}, Lcom/adguard/android/management/filtering/a;->Q6(I)Lm3/s;

    move-result-object v1

    invoke-virtual {v1}, Lm3/s;->c()Ljava/lang/Object;

    :cond_1
    if-eqz v4, :cond_2

    .line 5
    invoke-static {v2}, LI2/i;->f(LI2/i;)LJ/i;

    move-result-object v1

    invoke-interface {v1, v0}, LJ/i;->p8(I)Lm3/s;

    move-result-object v1

    invoke-virtual {v1}, Lm3/s;->c()Ljava/lang/Object;

    .line 6
    invoke-static {v2}, LI2/i;->c(LI2/i;)LJ/h;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-static {v2}, LI2/i;->f(LI2/i;)LJ/i;

    move-result-object v3

    invoke-interface {v3}, LJ/i;->C1()Ljava/util/Map;

    move-result-object v3

    invoke-virtual {v1, v3}, LJ/h;->e(Ljava/util/Map;)V

    :cond_2
    if-eqz v5, :cond_3

    .line 7
    invoke-static {v2}, LI2/i;->g(LI2/i;)LI0/d;

    move-result-object v1

    invoke-interface {v1, v0}, LI0/d;->V8(I)Lm3/s;

    move-result-object v1

    invoke-virtual {v1}, Lm3/s;->c()Ljava/lang/Object;

    :cond_3
    if-eqz v6, :cond_4

    .line 8
    invoke-static {v2}, LI2/i;->e(LI2/i;)LH/x;

    move-result-object v1

    const/4 v3, 0x0

    invoke-interface {v1, v0, v3}, LH/x;->U6(ILjava/lang/Boolean;)Lm3/s;

    move-result-object v1

    invoke-virtual {v1}, Lm3/s;->c()Ljava/lang/Object;

    .line 9
    invoke-static {v2}, LI2/i;->e(LI2/i;)LH/x;

    move-result-object v1

    invoke-interface {v1, v0, v3}, LH/x;->T7(ILjava/lang/Boolean;)Lm3/s;

    move-result-object v1

    invoke-virtual {v1}, Lm3/s;->c()Ljava/lang/Object;

    .line 10
    invoke-static {v2}, LI2/i;->e(LI2/i;)LH/x;

    move-result-object v1

    invoke-interface {v1, v0, v3}, LH/x;->e5(ILjava/lang/Boolean;)Lm3/s;

    move-result-object v1

    invoke-virtual {v1}, Lm3/s;->c()Ljava/lang/Object;

    .line 11
    invoke-static {v2}, LI2/i;->e(LI2/i;)LH/x;

    move-result-object v1

    invoke-interface {v1, v0, v3}, LH/x;->k7(ILjava/lang/Boolean;)Lm3/s;

    move-result-object v1

    invoke-virtual {v1}, Lm3/s;->c()Ljava/lang/Object;

    .line 12
    invoke-static {v2}, LI2/i;->e(LI2/i;)LH/x;

    move-result-object v1

    invoke-interface {v1, v0, v3}, LH/x;->Z5(ILjava/lang/Boolean;)Lm3/s;

    move-result-object v1

    invoke-virtual {v1}, Lm3/s;->c()Ljava/lang/Object;

    .line 13
    :cond_4
    invoke-static {v2, v0}, LI2/i;->j(LI2/i;I)V

    :cond_5
    return-void
.end method
