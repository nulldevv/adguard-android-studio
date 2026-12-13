.class public final LR8/b$c$a;
.super Lkotlin/jvm/internal/r;
.source "BufferedChannel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR8/b$c;->a(LX8/b;Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/jvm/functions/Function1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Throwable;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\u0008\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "E",
        "",
        "it",
        "Le7/E;",
        "invoke",
        "(Ljava/lang/Throwable;)V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic i:LR8/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LR8/b<",
            "TE;>;"
        }
    .end annotation
.end field

.field public final synthetic j:LX8/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LX8/b<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;LR8/b;LX8/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LR8/b<",
            "TE;>;",
            "LX8/b<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LR8/b$c$a;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LR8/b$c$a;->i:LR8/b;

    .line 4
    .line 5
    iput-object p3, p0, LR8/b$c$a;->j:LX8/b;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, LR8/b$c$a;->invoke(Ljava/lang/Throwable;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Throwable;)V
    .locals 2

    .line 2
    iget-object p1, p0, LR8/b$c$a;->e:Ljava/lang/Object;

    invoke-static {}, LR8/c;->z()LU8/F;

    move-result-object v0

    if-eq p1, v0, :cond_0

    iget-object p1, p0, LR8/b$c$a;->i:LR8/b;

    iget-object p1, p1, LR8/b;->i:Lkotlin/jvm/functions/Function1;

    iget-object v0, p0, LR8/b$c$a;->e:Ljava/lang/Object;

    iget-object v1, p0, LR8/b$c$a;->j:LX8/b;

    invoke-interface {v1}, LX8/b;->getContext()Lj7/g;

    move-result-object v1

    invoke-static {p1, v0, v1}, LU8/x;->b(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lj7/g;)V

    :cond_0
    return-void
.end method
