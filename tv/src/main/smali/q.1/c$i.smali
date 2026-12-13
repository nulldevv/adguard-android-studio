.class public final Lq/c$i;
.super Lkotlin/jvm/internal/r;
.source "ConflictCaseManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq/c;->s2(LN0/i;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq/c$i$a;
    }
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
.field public final synthetic e:LN0/i;

.field public final synthetic i:Lq/c;


# direct methods
.method public constructor <init>(LN0/i;Lq/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq/c$i;->e:LN0/i;

    .line 2
    .line 3
    iput-object p2, p0, Lq/c$i;->i:Lq/c;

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
    invoke-virtual {p0}, Lq/c$i;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lq/c$i;->e:LN0/i;

    invoke-virtual {v0}, LN0/i;->f()LN0/i$d;

    move-result-object v0

    sget-object v1, Lq/c$i$a;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x5

    if-eq v0, v1, :cond_0

    goto :goto_1

    .line 3
    :cond_0
    iget-object v0, p0, Lq/c$i;->i:Lq/c;

    sget-object v1, Lq/e;->Watching:Lq/e;

    invoke-static {v0, v1}, Lq/c;->f2(Lq/c;Lq/e;)V

    .line 4
    iget-object v0, p0, Lq/c$i;->i:Lq/c;

    .line 5
    invoke-static {v0}, Lq/c;->b2(Lq/c;)[Lq/a;

    move-result-object v1

    array-length v2, v1

    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Lq/a;

    .line 6
    invoke-static {v0, v1}, Lq/c;->c2(Lq/c;[Lq/a;)V

    goto :goto_1

    .line 7
    :cond_1
    iget-object v0, p0, Lq/c$i;->i:Lq/c;

    sget-object v1, Lq/e;->Standby:Lq/e;

    invoke-static {v0, v1}, Lq/c;->f2(Lq/c;Lq/e;)V

    .line 8
    iget-object v0, p0, Lq/c$i;->i:Lq/c;

    invoke-static {v0}, Lq/c;->R1(Lq/c;)Ljava/util/HashMap;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v0

    const-string v1, "<get-values>(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lq/c$i;->i:Lq/c;

    .line 9
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lq/c$e;

    .line 10
    invoke-static {v1}, Lq/c;->S1(Lq/c;)LB0/c;

    move-result-object v3

    invoke-virtual {v2}, Lq/c$e;->a()LP3/e;

    move-result-object v2

    invoke-virtual {v3, v2}, LP3/b;->k(LP3/e;)V

    goto :goto_0

    .line 11
    :cond_2
    iget-object v0, p0, Lq/c$i;->i:Lq/c;

    invoke-static {v0}, Lq/c;->R1(Lq/c;)Ljava/util/HashMap;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    :goto_1
    return-void
.end method
