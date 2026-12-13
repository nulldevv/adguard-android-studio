.class public final LP8/u0$a;
.super LP8/t0;
.source "JobSupport.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP8/u0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000cH\u0096\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "LP8/u0$a;",
        "LP8/t0;",
        "LP8/u0;",
        "parent",
        "LP8/u0$b;",
        "state",
        "LP8/s;",
        "child",
        "",
        "proposedUpdate",
        "<init>",
        "(LP8/u0;LP8/u0$b;LP8/s;Ljava/lang/Object;)V",
        "",
        "cause",
        "Le7/E;",
        "t",
        "(Ljava/lang/Throwable;)V",
        "l",
        "LP8/u0;",
        "m",
        "LP8/u0$b;",
        "n",
        "LP8/s;",
        "o",
        "Ljava/lang/Object;",
        "kotlinx-coroutines-core"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field public final l:LP8/u0;

.field public final m:LP8/u0$b;

.field public final n:LP8/s;

.field public final o:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LP8/u0;LP8/u0$b;LP8/s;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LP8/t0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP8/u0$a;->l:LP8/u0;

    .line 5
    .line 6
    iput-object p2, p0, LP8/u0$a;->m:LP8/u0$b;

    .line 7
    .line 8
    iput-object p3, p0, LP8/u0$a;->n:LP8/s;

    .line 9
    .line 10
    iput-object p4, p0, LP8/u0$a;->o:Ljava/lang/Object;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LP8/u0$a;->t(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method

.method public t(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-object p1, p0, LP8/u0$a;->l:LP8/u0;

    .line 2
    .line 3
    iget-object v0, p0, LP8/u0$a;->m:LP8/u0$b;

    .line 4
    .line 5
    iget-object v1, p0, LP8/u0$a;->n:LP8/s;

    .line 6
    .line 7
    iget-object v2, p0, LP8/u0$a;->o:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1, v0, v1, v2}, LP8/u0;->r(LP8/u0;LP8/u0$b;LP8/s;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
