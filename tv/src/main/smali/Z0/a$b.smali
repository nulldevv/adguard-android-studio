.class public final LZ0/a$b;
.super Lkotlin/jvm/internal/r;
.source "ReduceAssistant.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ0/a;->c(LN0/i;)V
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
.field public final synthetic e:LN0/i;

.field public final synthetic i:LZ0/a;


# direct methods
.method public constructor <init>(LN0/i;LZ0/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ0/a$b;->e:LN0/i;

    .line 2
    .line 3
    iput-object p2, p0, LZ0/a$b;->i:LZ0/a;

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
    invoke-virtual {p0}, LZ0/a$b;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, LZ0/a$b;->e:LN0/i;

    invoke-virtual {v0}, LN0/i;->f()LN0/i$d;

    move-result-object v0

    sget-object v1, LN0/i$d;->Stopped:LN0/i$d;

    if-ne v0, v1, :cond_0

    .line 3
    iget-object v0, p0, LZ0/a$b;->i:LZ0/a;

    invoke-static {v0}, LZ0/a;->a(LZ0/a;)Ljava/util/Map;

    move-result-object v0

    sget-object v1, LZ0/b;->CurrentProtectionSession:LZ0/b;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La1/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, La1/b;->a()V

    :cond_0
    return-void
.end method
