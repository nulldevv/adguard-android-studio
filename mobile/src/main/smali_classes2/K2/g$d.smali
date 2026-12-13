.class public final LK2/g$d;
.super Lkotlin/jvm/internal/r;
.source "TabAssistant.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK2/g;->G(Ljava/lang/String;)V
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
.field public final synthetic e:LK2/g;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LK2/g;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/g$d;->e:LK2/g;

    .line 2
    .line 3
    iput-object p2, p0, LK2/g$d;->i:Ljava/lang/String;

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
    invoke-virtual {p0}, LK2/g$d;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LK2/g$d;->e:LK2/g;

    invoke-virtual {v0}, LK2/d;->k()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, LK2/g$d;->e:LK2/g;

    iget-object v2, p0, LK2/g$d;->i:Ljava/lang/String;

    monitor-enter v0

    .line 3
    :try_start_0
    invoke-virtual {v1}, LK2/d;->f()V

    .line 4
    invoke-static {v1, v2}, LK2/g;->B(LK2/g;Ljava/lang/String;)V

    .line 5
    sget-object v1, Le7/E;->a:Le7/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method
