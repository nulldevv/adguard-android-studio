.class public final LI2/v$n;
.super Lkotlin/jvm/internal/r;
.source "ExtensionEditorViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/v;->F(Ljava/lang/String;)V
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
.field public final synthetic e:LI2/v;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LI2/v;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/v$n;->e:LI2/v;

    .line 2
    .line 3
    iput-object p2, p0, LI2/v$n;->i:Ljava/lang/String;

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
    invoke-virtual {p0}, LI2/v$n;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    invoke-static {}, LI2/v;->r()LC3/n;

    move-result-object v0

    const-string v1, "Saving extension"

    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, LI2/v$n;->e:LI2/v;

    invoke-static {v0}, LI2/v;->s(LI2/v;)Lf5/a;

    move-result-object v0

    new-instance v1, LI2/v$n$a;

    iget-object v2, p0, LI2/v$n;->i:Ljava/lang/String;

    iget-object v3, p0, LI2/v$n;->e:LI2/v;

    invoke-direct {v1, v2, v3}, LI2/v$n$a;-><init>(Ljava/lang/String;LI2/v;)V

    invoke-virtual {v0, v1}, Lf5/a;->d(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method
