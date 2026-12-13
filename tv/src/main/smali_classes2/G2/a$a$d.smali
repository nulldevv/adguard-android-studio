.class public final LG2/a$a$d;
.super Lkotlin/jvm/internal/r;
.source "DownloadProvider.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG2/a$a;->r(I)V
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
.field public final synthetic e:LG2/a$a;

.field public final synthetic i:I


# direct methods
.method public constructor <init>(LG2/a$a;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LG2/a$a$d;->e:LG2/a$a;

    .line 2
    .line 3
    iput p2, p0, LG2/a$a$d;->i:I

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
    invoke-virtual {p0}, LG2/a$a$d;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    new-instance v0, LS2/n;

    iget-object v1, p0, LG2/a$a$d;->e:LG2/a$a;

    invoke-static {v1}, LG2/a$a;->d(LG2/a$a;)LG2/a$a$b;

    move-result-object v1

    invoke-direct {v0, v1}, LS2/n;-><init>(LS2/e;)V

    .line 3
    iget-object v1, p0, LG2/a$a$d;->e:LG2/a$a;

    invoke-virtual {v1}, LG2/a$a;->p()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LS2/a;->j(Ljava/lang/String;)LS2/a;

    move-result-object v0

    check-cast v0, LS2/n;

    .line 4
    iget v1, p0, LG2/a$a$d;->i:I

    invoke-virtual {v0, v1}, LS2/h;->J(I)LS2/h;

    move-result-object v0

    check-cast v0, LS2/n;

    .line 5
    invoke-virtual {v0}, LS2/a;->x()LS2/v;

    move-result-object v0

    iget-object v1, p0, LG2/a$a$d;->e:LG2/a$a;

    .line 6
    invoke-virtual {v0}, LS2/v;->a()Ljava/lang/Exception;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v2, LG2/a;->a:LG2/a;

    new-instance v3, LG2/a$a$d$a;

    invoke-static {}, LG2/a;->a()LF2/n;

    move-result-object v4

    invoke-direct {v3, v4}, LG2/a$a$d$a;-><init>(Ljava/lang/Object;)V

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Exception occurred while file downloading: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v1, v3, v0}, LG2/a;->d(LG2/a;LG2/a$a;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V

    :cond_0
    return-void
.end method
