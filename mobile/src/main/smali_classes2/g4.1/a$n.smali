.class public final Lg4/a$n;
.super Lkotlin/jvm/internal/r;
.source "PreferencesAdapterBootstrapDecorator.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg4/a;->d(Le4/c;Lx5/e;)V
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
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u0002\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lx5/e;",
        "T",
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
.field public final synthetic e:Lg4/a;

.field public final synthetic i:Le4/c;

.field public final synthetic j:Lx5/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lg4/a;Le4/c;Lx5/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg4/a;",
            "Le4/c;",
            "TT;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lg4/a$n;->e:Lg4/a;

    .line 2
    .line 3
    iput-object p2, p0, Lg4/a$n;->i:Le4/c;

    .line 4
    .line 5
    iput-object p3, p0, Lg4/a$n;->j:Lx5/e;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lg4/a$n;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lg4/a$n;->e:Lg4/a;

    invoke-static {v0}, Lg4/a;->u(Lg4/a;)Lo4/b;

    move-result-object v0

    iget-object v1, p0, Lg4/a$n;->i:Le4/c;

    iget-object v2, p0, Lg4/a$n;->j:Lx5/e;

    invoke-interface {v0, v1, v2}, Lo4/b;->d(Le4/c;Lx5/e;)V

    return-void
.end method
