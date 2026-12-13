.class public final LP2/b$f;
.super Lkotlin/jvm/internal/r;
.source "LowLevelPreferencesBootstrapUpstreamsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP2/b;->j(Ljava/lang/String;)V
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
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:LP2/b;


# direct methods
.method public constructor <init>(Ljava/lang/String;LP2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP2/b$f;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LP2/b$f;->i:LP2/b;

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
    invoke-virtual {p0}, LP2/b$f;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, LP2/b$f;->e:Ljava/lang/String;

    if-eqz v0, :cond_5

    const-string v1, "\n"

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v1

    const/4 v4, 0x6

    const/4 v5, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v5}, LN8/o;->D0(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_2

    .line 3
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3

    .line 4
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    .line 5
    :cond_1
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 6
    invoke-static {v2}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_2

    const/4 v1, 0x0

    goto :goto_1

    :cond_3
    :goto_0
    const/4 v1, 0x1

    .line 7
    :goto_1
    iget-object v2, p0, LP2/b$f;->i:LP2/b;

    invoke-static {v2}, LP2/b;->a(LP2/b;)Ly/c;

    move-result-object v2

    invoke-interface {v2}, Ly/c;->A0()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;

    move-result-object v2

    sget-object v3, Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;->CustomDns:Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;

    if-ne v2, v3, :cond_4

    if-eqz v1, :cond_4

    .line 8
    iget-object v1, p0, LP2/b$f;->i:LP2/b;

    invoke-static {v1}, LP2/b;->a(LP2/b;)Ly/c;

    move-result-object v1

    sget-object v2, Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;->Automatic:Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;

    invoke-interface {v1, v2}, Ly/c;->i1(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V

    .line 9
    :cond_4
    iget-object v1, p0, LP2/b$f;->i:LP2/b;

    invoke-static {v1}, LP2/b;->a(LP2/b;)Ly/c;

    move-result-object v1

    invoke-interface {v1, v0}, Ly/c;->r9(Ljava/util/List;)Z

    :cond_5
    :goto_2
    return-void
.end method
