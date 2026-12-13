.class public final LI2/r$c;
.super Lkotlin/jvm/internal/r;
.source "DefaultSearchEngineViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/r;->f(Lcom/adguard/android/model/private_browser/SearchEngine;)V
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
.field public final synthetic e:LI2/r;

.field public final synthetic i:Lcom/adguard/android/model/private_browser/SearchEngine;


# direct methods
.method public constructor <init>(LI2/r;Lcom/adguard/android/model/private_browser/SearchEngine;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/r$c;->e:LI2/r;

    .line 2
    .line 3
    iput-object p2, p0, LI2/r$c;->i:Lcom/adguard/android/model/private_browser/SearchEngine;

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
    invoke-virtual {p0}, LI2/r$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, LI2/r$c;->e:LI2/r;

    invoke-static {v0}, LI2/r;->a(LI2/r;)LO0/a;

    move-result-object v0

    iget-object v1, p0, LI2/r$c;->i:Lcom/adguard/android/model/private_browser/SearchEngine;

    invoke-interface {v0, v1}, LO0/a;->y3(Lcom/adguard/android/model/private_browser/SearchEngine;)V

    .line 3
    iget-object v0, p0, LI2/r$c;->e:LI2/r;

    invoke-static {v0}, LI2/r;->b(LI2/r;)V

    return-void
.end method
