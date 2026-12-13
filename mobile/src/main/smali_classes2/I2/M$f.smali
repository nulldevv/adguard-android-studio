.class public final LI2/M$f;
.super Lkotlin/jvm/internal/r;
.source "LicenseOrTrialExpiredViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/M;->r()V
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
.field public final synthetic e:LI2/M;


# direct methods
.method public constructor <init>(LI2/M;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/M$f;->e:LI2/M;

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
    invoke-virtual {p0}, LI2/M$f;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 15

    .line 2
    iget-object v0, p0, LI2/M$f;->e:LI2/M;

    invoke-static {v0}, LI2/M;->d(LI2/M;)LK0/a;

    move-result-object v0

    sget-object v1, LK0/a$a$b$a;->a:LK0/a$a$b$a;

    const/4 v2, 0x0

    const/4 v3, 0x2

    invoke-static {v0, v1, v2, v3, v2}, LK0/a$b;->a(LK0/a;LK0/a$a;LK0/a$e;ILjava/lang/Object;)LN0/k;

    move-result-object v0

    .line 3
    invoke-static {v0}, LM0/a;->c(LN0/k;)Z

    move-result v6

    .line 4
    invoke-static {v0}, Lg/k;->a(LN0/k;)Ljava/lang/String;

    move-result-object v0

    .line 5
    iget-object v1, p0, LI2/M$f;->e:LI2/M;

    invoke-static {v1}, LI2/M;->c(LI2/M;)LD1/h;

    move-result-object v1

    iget-object v2, p0, LI2/M$f;->e:LI2/M;

    invoke-static {v2}, LI2/M;->g(LI2/M;)La1/a;

    move-result-object v2

    invoke-interface {v2}, La1/a;->I4()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LI2/M$f;->e:LI2/M;

    invoke-static {v3}, LI2/M;->g(LI2/M;)La1/a;

    move-result-object v3

    invoke-interface {v3}, La1/a;->P3()Z

    move-result v3

    invoke-interface {v1, v0, v2, v3}, LD1/h;->F(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v10

    .line 6
    iget-object v0, p0, LI2/M$f;->e:LI2/M;

    invoke-static {v0}, LI2/M;->c(LI2/M;)LD1/h;

    move-result-object v0

    invoke-interface {v0}, LD1/h;->C()Ljava/lang/String;

    move-result-object v7

    .line 7
    iget-object v0, p0, LI2/M$f;->e:LI2/M;

    invoke-static {v0}, LI2/M;->c(LI2/M;)LD1/h;

    move-result-object v0

    iget-object v1, p0, LI2/M$f;->e:LI2/M;

    invoke-static {v1}, LI2/M;->g(LI2/M;)La1/a;

    move-result-object v1

    invoke-interface {v1}, La1/a;->I4()Ljava/lang/String;

    move-result-object v1

    const-string v2, "license"

    invoke-interface {v0, v1, v2}, LD1/h;->M(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 8
    iget-object v0, p0, LI2/M$f;->e:LI2/M;

    invoke-static {v0}, LI2/M;->c(LI2/M;)LD1/h;

    move-result-object v0

    invoke-interface {v0}, LD1/h;->f()Ljava/lang/String;

    move-result-object v9

    .line 9
    iget-object v0, p0, LI2/M$f;->e:LI2/M;

    invoke-static {v0}, LI2/M;->i(LI2/M;)Lc1/n;

    move-result-object v0

    sget-object v1, Lcom/adguard/android/storage/DatePeriod;->AllTime:Lcom/adguard/android/storage/DatePeriod;

    invoke-static {v1}, Lg/e;->b(Lcom/adguard/android/storage/DatePeriod;)LL5/l;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc1/n;->I(LL5/l;)Ljava/util/List;

    move-result-object v0

    .line 10
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const-wide/16 v1, 0x0

    move-wide v4, v1

    move-wide v2, v4

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lh1/a;

    .line 11
    invoke-virtual {v1}, Lh1/a;->f()J

    move-result-wide v11

    add-long/2addr v2, v11

    .line 12
    invoke-virtual {v1}, Lh1/a;->b()J

    move-result-wide v11

    invoke-virtual {v1}, Lh1/a;->d()J

    move-result-wide v13

    add-long/2addr v11, v13

    invoke-virtual {v1}, Lh1/a;->c()J

    move-result-wide v13

    add-long/2addr v11, v13

    add-long/2addr v4, v11

    goto :goto_0

    .line 13
    :cond_0
    new-instance v0, LI2/M$a$a;

    move-object v1, v0

    invoke-direct/range {v1 .. v10}, LI2/M$a$a;-><init>(JJZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    iget-object v1, p0, LI2/M$f;->e:LI2/M;

    invoke-virtual {v1}, LI2/M;->n()Lg5/l;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
