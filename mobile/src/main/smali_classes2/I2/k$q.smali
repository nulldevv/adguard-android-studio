.class public final LI2/k$q;
.super Lkotlin/jvm/internal/r;
.source "AppsManagementViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/k;->I(ZZZZZ)V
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
.field public final synthetic e:Z

.field public final synthetic i:LI2/k;

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:Z

.field public final synthetic m:Z


# direct methods
.method public constructor <init>(ZLI2/k;ZZZZ)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LI2/k$q;->e:Z

    .line 2
    .line 3
    iput-object p2, p0, LI2/k$q;->i:LI2/k;

    .line 4
    .line 5
    iput-boolean p3, p0, LI2/k$q;->j:Z

    .line 6
    .line 7
    iput-boolean p4, p0, LI2/k$q;->k:Z

    .line 8
    .line 9
    iput-boolean p5, p0, LI2/k$q;->l:Z

    .line 10
    .line 11
    iput-boolean p6, p0, LI2/k$q;->m:Z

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
    invoke-virtual {p0}, LI2/k$q;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 1

    .line 2
    iget-boolean v0, p0, LI2/k$q;->e:Z

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, LI2/k$q;->i:LI2/k;

    invoke-static {v0}, LI2/k;->f(LI2/k;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->X4()Lm3/s;

    move-result-object v0

    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    .line 4
    :cond_0
    iget-boolean v0, p0, LI2/k$q;->j:Z

    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, LI2/k$q;->i:LI2/k;

    invoke-static {v0}, LI2/k;->f(LI2/k;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->s9()Lm3/s;

    move-result-object v0

    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    .line 6
    :cond_1
    iget-boolean v0, p0, LI2/k$q;->k:Z

    if-eqz v0, :cond_2

    .line 7
    iget-object v0, p0, LI2/k$q;->i:LI2/k;

    invoke-static {v0}, LI2/k;->h(LI2/k;)LJ/i;

    move-result-object v0

    invoke-interface {v0}, LJ/i;->i7()Lm3/s;

    move-result-object v0

    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    .line 8
    :cond_2
    iget-boolean v0, p0, LI2/k$q;->l:Z

    if-eqz v0, :cond_3

    .line 9
    iget-object v0, p0, LI2/k$q;->i:LI2/k;

    invoke-static {v0}, LI2/k;->i(LI2/k;)LI0/d;

    move-result-object v0

    invoke-interface {v0}, LI0/d;->f6()Lm3/s;

    move-result-object v0

    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    .line 10
    :cond_3
    iget-boolean v0, p0, LI2/k$q;->m:Z

    if-eqz v0, :cond_4

    .line 11
    iget-object v0, p0, LI2/k$q;->i:LI2/k;

    invoke-static {v0}, LI2/k;->g(LI2/k;)LH/x;

    move-result-object v0

    invoke-interface {v0}, LH/x;->V9()Ljava/lang/Object;

    .line 12
    :cond_4
    iget-object v0, p0, LI2/k$q;->i:LI2/k;

    invoke-static {v0}, LI2/k;->o(LI2/k;)V

    return-void
.end method
