.class public final Lf1/a$b;
.super Lkotlin/jvm/internal/r;
.source "ReduceAssistant.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf1/a;->c(LT0/i;)V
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
.field public final synthetic e:LT0/i;

.field public final synthetic i:Lf1/a;


# direct methods
.method public constructor <init>(LT0/i;Lf1/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf1/a$b;->e:LT0/i;

    .line 2
    .line 3
    iput-object p2, p0, Lf1/a$b;->i:Lf1/a;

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
    invoke-virtual {p0}, Lf1/a$b;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, Lf1/a$b;->e:LT0/i;

    invoke-virtual {v0}, LT0/i;->f()LT0/i$d;

    move-result-object v0

    sget-object v1, LT0/i$d;->Stopped:LT0/i$d;

    if-ne v0, v1, :cond_0

    .line 3
    iget-object v0, p0, Lf1/a$b;->i:Lf1/a;

    invoke-static {v0}, Lf1/a;->a(Lf1/a;)Ljava/util/Map;

    move-result-object v0

    sget-object v1, Lf1/b;->CurrentProtectionSession:Lf1/b;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg1/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lg1/b;->a()V

    :cond_0
    return-void
.end method
