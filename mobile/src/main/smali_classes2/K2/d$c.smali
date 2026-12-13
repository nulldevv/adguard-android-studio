.class public final LK2/d$c;
.super Lkotlin/jvm/internal/r;
.source "SearchAndSuggestionsAssistant.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK2/d;->j(Ljava/lang/String;)V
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
.field public final synthetic e:LK2/d;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LK2/d;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/d$c;->e:LK2/d;

    .line 2
    .line 3
    iput-object p2, p0, LK2/d$c;->i:Ljava/lang/String;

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
    invoke-virtual {p0}, LK2/d$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, LK2/d$c;->e:LK2/d;

    invoke-virtual {v0}, LK2/d;->k()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, LK2/d$c;->e:LK2/d;

    iget-object v2, p0, LK2/d$c;->i:Ljava/lang/String;

    monitor-enter v0

    .line 3
    :try_start_0
    invoke-virtual {v1, v2}, LK2/d;->l(Ljava/lang/String;)V

    .line 4
    invoke-static {v1}, LK2/d;->b(LK2/d;)LO0/a;

    move-result-object v3

    invoke-interface {v3}, LO0/a;->f3()Z

    move-result v3

    if-eqz v3, :cond_1

    .line 5
    invoke-virtual {v1}, LK2/d;->f()V

    if-eqz v2, :cond_1

    .line 6
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    .line 7
    :cond_0
    new-instance v3, Ljava/lang/Object;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-static {v1, v3}, LK2/d;->e(LK2/d;Ljava/lang/Object;)V

    .line 8
    invoke-static {v1}, LK2/d;->a(LK2/d;)Lm3/P;

    move-result-object v4

    new-instance v5, LK2/d$c$a;

    invoke-direct {v5, v1, v2, v3}, LK2/d$c$a;-><init>(LK2/d;Ljava/lang/String;Ljava/lang/Object;)V

    const-wide/16 v2, 0x12c

    invoke-interface {v4, v2, v3, v5}, Lm3/P;->a(JLt7/a;)Lm3/H;

    move-result-object v2

    invoke-static {v1, v2}, LK2/d;->d(LK2/d;Lm3/H;)V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    .line 9
    :cond_1
    :goto_0
    sget-object v1, Le7/E;->a:Le7/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0

    throw v1
.end method
