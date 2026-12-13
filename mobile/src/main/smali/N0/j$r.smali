.class public final LN0/j$r;
.super Lkotlin/jvm/internal/r;
.source "PlusManagerNotificationAssistantImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN0/j;->a(LN0/k;)V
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
.field public final synthetic e:LN0/k;

.field public final synthetic i:LN0/j;


# direct methods
.method public constructor <init>(LN0/k;LN0/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN0/j$r;->e:LN0/k;

    .line 2
    .line 3
    iput-object p2, p0, LN0/j$r;->i:LN0/j;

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
    invoke-virtual {p0}, LN0/j$r;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    invoke-static {}, LN0/j;->c()LC3/n;

    move-result-object v0

    const-string v1, "Request \'process plus state\' received"

    invoke-interface {v0, v1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, LN0/j$r;->e:LN0/k;

    .line 4
    instance-of v1, v0, LN0/k$k;

    if-eqz v1, :cond_0

    iget-object v1, p0, LN0/j$r;->i:LN0/j;

    check-cast v0, LN0/k$k;

    invoke-virtual {v0}, LN0/k$k;->a()LL0/a;

    move-result-object v0

    invoke-static {v1, v0}, LN0/j;->m(LN0/j;LL0/a;)V

    goto :goto_0

    .line 5
    :cond_0
    instance-of v1, v0, LN0/k$j;

    if-eqz v1, :cond_1

    iget-object v1, p0, LN0/j$r;->i:LN0/j;

    check-cast v0, LN0/k$j;

    invoke-static {v1, v0}, LN0/j;->l(LN0/j;LN0/k$j;)V

    goto :goto_0

    .line 6
    :cond_1
    instance-of v1, v0, LN0/k$i;

    if-eqz v1, :cond_2

    iget-object v0, p0, LN0/j$r;->i:LN0/j;

    invoke-static {v0}, LN0/j;->k(LN0/j;)V

    goto :goto_0

    .line 7
    :cond_2
    instance-of v1, v0, LN0/k$s;

    if-eqz v1, :cond_3

    iget-object v1, p0, LN0/j$r;->i:LN0/j;

    check-cast v0, LN0/k$s;

    invoke-static {v1, v0}, LN0/j;->o(LN0/j;LN0/k$s;)V

    goto :goto_0

    .line 8
    :cond_3
    instance-of v1, v0, LN0/k$n;

    if-eqz v1, :cond_4

    iget-object v1, p0, LN0/j$r;->i:LN0/j;

    check-cast v0, LN0/k$n;

    invoke-static {v1, v0}, LN0/j;->n(LN0/j;LN0/k$n;)V

    goto :goto_0

    .line 9
    :cond_4
    instance-of v1, v0, LN0/k$e;

    if-eqz v1, :cond_5

    goto :goto_0

    .line 10
    :cond_5
    instance-of v1, v0, LN0/k$f;

    if-eqz v1, :cond_6

    goto :goto_0

    .line 11
    :cond_6
    instance-of v1, v0, LN0/k$p;

    if-eqz v1, :cond_7

    goto :goto_0

    .line 12
    :cond_7
    instance-of v1, v0, LN0/k$b;

    if-eqz v1, :cond_8

    goto :goto_0

    .line 13
    :cond_8
    instance-of v1, v0, LN0/k$c;

    if-eqz v1, :cond_9

    goto :goto_0

    .line 14
    :cond_9
    instance-of v1, v0, LN0/k$a;

    if-eqz v1, :cond_a

    goto :goto_0

    .line 15
    :cond_a
    instance-of v1, v0, LN0/k$o;

    if-eqz v1, :cond_b

    goto :goto_0

    .line 16
    :cond_b
    instance-of v1, v0, LN0/k$t;

    if-eqz v1, :cond_c

    goto :goto_0

    .line 17
    :cond_c
    instance-of v0, v0, LN0/k$d;

    :goto_0
    return-void
.end method
