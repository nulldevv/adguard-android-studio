.class public final Lk3/b$e;
.super Lkotlin/jvm/internal/r;
.source "DatabaseAdapterImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk3/b;->close()V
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
.field public final synthetic e:Lk3/b;


# direct methods
.method public constructor <init>(Lk3/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk3/b$e;->e:Lk3/b;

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
    invoke-virtual {p0}, Lk3/b$e;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, Lk3/b$e;->e:Lk3/b;

    invoke-static {v0}, Lk3/b;->u(Lk3/b;)Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;->c()V

    .line 3
    :cond_0
    iget-object v0, p0, Lk3/b$e;->e:Lk3/b;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lk3/b;->S(Lk3/b;Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;)V

    return-void
.end method
