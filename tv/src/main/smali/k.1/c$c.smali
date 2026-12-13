.class public final Lk/c$c;
.super Lkotlin/jvm/internal/r;
.source "AutomationManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk/c;->X0(Ljava/lang/String;Ljava/lang/String;ZLl/b;)V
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
.field public final synthetic e:Lk/c;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Z

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Ll/b;


# direct methods
.method public constructor <init>(Lk/c;Ljava/lang/String;ZLjava/lang/String;Ll/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk/c$c;->e:Lk/c;

    .line 2
    .line 3
    iput-object p2, p0, Lk/c$c;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-boolean p3, p0, Lk/c$c;->j:Z

    .line 6
    .line 7
    iput-object p4, p0, Lk/c$c;->k:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lk/c$c;->l:Ll/b;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lk/c$c;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 8

    .line 2
    iget-object v0, p0, Lk/c$c;->e:Lk/c;

    invoke-virtual {v0}, Lk/c;->U1()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {}, Lk/c;->R1()LF2/n;

    move-result-object v0

    const-string v1, "Automation is disabled, automation action will not be executed"

    invoke-interface {v0, v1}, LF2/n;->error(Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Lk/c$c;->i:Ljava/lang/String;

    iget-object v1, p0, Lk/c$c;->e:Lk/c;

    invoke-virtual {v1}, Lk/c;->V1()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x0

    const-string v4, "getString(...)"

    if-nez v0, :cond_2

    .line 4
    invoke-static {}, Lk/c;->R1()LF2/n;

    move-result-object v0

    const-string v5, "Received wrong password, automation action will not be executed"

    invoke-interface {v0, v5}, LF2/n;->error(Ljava/lang/String;)V

    .line 5
    iget-boolean v0, p0, Lk/c$c;->j:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Lk/c$c;->e:Lk/c;

    invoke-static {v0}, Lk/c;->S1(Lk/c;)LB0/c;

    move-result-object v0

    iget-object v5, p0, Lk/c$c;->e:Lk/c;

    invoke-static {v5}, Lk/c;->O0(Lk/c;)Landroid/content/Context;

    move-result-object v5

    sget v6, Le/j;->y:I

    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v5, v2, v1, v3}, LB0/c;->O(LB0/c;Ljava/lang/CharSequence;ZILjava/lang/Object;)V

    :cond_1
    return-void

    .line 6
    :cond_2
    invoke-static {}, Lk/c;->R1()LF2/n;

    move-result-object v0

    iget-object v5, p0, Lk/c$c;->k:Ljava/lang/String;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Starting executing automation action \'"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "\'"

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v0, v5}, LF2/n;->info(Ljava/lang/String;)V

    .line 7
    iget-object v0, p0, Lk/c$c;->k:Ljava/lang/String;

    iget-object v5, p0, Lk/c$c;->e:Lk/c;

    iget-object v6, p0, Lk/c$c;->l:Ll/b;

    .line 8
    invoke-static {v5}, Lk/c;->z0(Lk/c;)Ljava/util/HashMap;

    move-result-object v7

    invoke-virtual {v7, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk/a;

    .line 9
    instance-of v7, v0, Lk/a$b;

    if-eqz v7, :cond_3

    check-cast v0, Lk/a$b;

    invoke-interface {v0}, Lk/a$b;->c()Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    .line 10
    :cond_3
    instance-of v7, v0, Lk/a$a;

    if-eqz v7, :cond_6

    .line 11
    instance-of v7, v6, Ll/a;

    if-eqz v7, :cond_4

    check-cast v6, Ll/a;

    goto :goto_0

    :cond_4
    move-object v6, v3

    :goto_0
    if-eqz v6, :cond_5

    .line 12
    invoke-virtual {v6}, Ll/a;->a()Landroid/os/Bundle;

    move-result-object v6

    if-eqz v6, :cond_5

    .line 13
    check-cast v0, Lk/a$a;

    invoke-interface {v0}, Lk/a$a;->b()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    if-eqz v6, :cond_5

    .line 14
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_5

    .line 15
    invoke-interface {v0, v6}, Lk/a$a;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_5

    goto :goto_1

    .line 16
    :cond_5
    invoke-static {v5}, Lk/c;->O0(Lk/c;)Landroid/content/Context;

    move-result-object v0

    sget v5, Le/j;->n:I

    invoke-virtual {v0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_1

    :cond_6
    if-nez v0, :cond_8

    .line 17
    invoke-static {v5}, Lk/c;->O0(Lk/c;)Landroid/content/Context;

    move-result-object v0

    sget v5, Le/j;->m:I

    invoke-virtual {v0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    :goto_1
    iget-boolean v4, p0, Lk/c$c;->j:Z

    if-nez v4, :cond_7

    iget-object v4, p0, Lk/c$c;->e:Lk/c;

    invoke-static {v4}, Lk/c;->S1(Lk/c;)LB0/c;

    move-result-object v4

    invoke-static {v4, v0, v2, v1, v3}, LB0/c;->O(LB0/c;Ljava/lang/CharSequence;ZILjava/lang/Object;)V

    :cond_7
    return-void

    .line 19
    :cond_8
    new-instance v0, Lm6/l;

    invoke-direct {v0}, Lm6/l;-><init>()V

    throw v0
.end method
