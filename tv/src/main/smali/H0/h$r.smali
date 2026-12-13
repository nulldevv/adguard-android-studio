.class public final LH0/h$r;
.super Lkotlin/jvm/internal/r;
.source "PlusManagerNotificationAssistantImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH0/h;->b(LH0/i;)V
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
.field public final synthetic e:LH0/i;

.field public final synthetic i:LH0/h;


# direct methods
.method public constructor <init>(LH0/i;LH0/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH0/h$r;->e:LH0/i;

    .line 2
    .line 3
    iput-object p2, p0, LH0/h$r;->i:LH0/h;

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
    invoke-virtual {p0}, LH0/h$r;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    invoke-static {}, LH0/h;->c()LF2/n;

    move-result-object v0

    const-string v1, "Request \'process plus state\' received"

    invoke-interface {v0, v1}, LF2/n;->debug(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, LH0/h$r;->e:LH0/i;

    .line 4
    instance-of v1, v0, LH0/i$k;

    if-eqz v1, :cond_0

    iget-object v1, p0, LH0/h$r;->i:LH0/h;

    check-cast v0, LH0/i$k;

    invoke-virtual {v0}, LH0/i$k;->a()LF0/a;

    move-result-object v0

    invoke-static {v1, v0}, LH0/h;->m(LH0/h;LF0/a;)V

    goto :goto_0

    .line 5
    :cond_0
    instance-of v1, v0, LH0/i$j;

    if-eqz v1, :cond_1

    iget-object v1, p0, LH0/h$r;->i:LH0/h;

    check-cast v0, LH0/i$j;

    invoke-static {v1, v0}, LH0/h;->l(LH0/h;LH0/i$j;)V

    goto :goto_0

    .line 6
    :cond_1
    instance-of v1, v0, LH0/i$i;

    if-eqz v1, :cond_2

    iget-object v0, p0, LH0/h$r;->i:LH0/h;

    invoke-static {v0}, LH0/h;->k(LH0/h;)V

    goto :goto_0

    .line 7
    :cond_2
    instance-of v1, v0, LH0/i$s;

    if-eqz v1, :cond_3

    iget-object v1, p0, LH0/h$r;->i:LH0/h;

    check-cast v0, LH0/i$s;

    invoke-static {v1, v0}, LH0/h;->o(LH0/h;LH0/i$s;)V

    goto :goto_0

    .line 8
    :cond_3
    instance-of v1, v0, LH0/i$n;

    if-eqz v1, :cond_4

    iget-object v1, p0, LH0/h$r;->i:LH0/h;

    check-cast v0, LH0/i$n;

    invoke-static {v1, v0}, LH0/h;->n(LH0/h;LH0/i$n;)V

    goto :goto_0

    .line 9
    :cond_4
    instance-of v1, v0, LH0/i$e;

    if-eqz v1, :cond_5

    goto :goto_0

    .line 10
    :cond_5
    instance-of v1, v0, LH0/i$f;

    if-eqz v1, :cond_6

    goto :goto_0

    .line 11
    :cond_6
    instance-of v1, v0, LH0/i$p;

    if-eqz v1, :cond_7

    goto :goto_0

    .line 12
    :cond_7
    instance-of v1, v0, LH0/i$b;

    if-eqz v1, :cond_8

    goto :goto_0

    .line 13
    :cond_8
    instance-of v1, v0, LH0/i$c;

    if-eqz v1, :cond_9

    goto :goto_0

    .line 14
    :cond_9
    instance-of v1, v0, LH0/i$a;

    if-eqz v1, :cond_a

    goto :goto_0

    .line 15
    :cond_a
    instance-of v1, v0, LH0/i$o;

    if-eqz v1, :cond_b

    goto :goto_0

    .line 16
    :cond_b
    instance-of v1, v0, LH0/i$t;

    if-eqz v1, :cond_c

    goto :goto_0

    .line 17
    :cond_c
    instance-of v0, v0, LH0/i$d;

    :goto_0
    return-void
.end method
