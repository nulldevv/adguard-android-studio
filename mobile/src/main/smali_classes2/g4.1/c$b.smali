.class public final Lg4/c$b;
.super Lkotlin/jvm/internal/r;
.source "UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg4/c;-><init>(Lq4/a;Lf4/a;Lkotlin/jvm/functions/Function1;)V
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
.field public final synthetic e:Lf4/a;

.field public final synthetic i:Lg4/c;


# direct methods
.method public constructor <init>(Lf4/a;Lg4/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lg4/c$b;->e:Lf4/a;

    .line 2
    .line 3
    iput-object p2, p0, Lg4/c$b;->i:Lg4/c;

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
    invoke-virtual {p0}, Lg4/c$b;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    invoke-static {}, Lg4/c;->w()LC3/n;

    move-result-object v0

    const-string v1, "Initializing user file system adapter decorator..."

    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lg4/c$b;->e:Lf4/a;

    invoke-interface {v0}, Lf4/a;->a()V

    .line 4
    iget-object v0, p0, Lg4/c$b;->i:Lg4/c;

    invoke-static {v0}, Lg4/c;->x(Lg4/c;)Lm3/k;

    move-result-object v0

    invoke-virtual {v0}, Lm3/k;->c()V

    return-void
.end method
