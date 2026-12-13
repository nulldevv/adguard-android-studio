.class public final LD3/a$a$d;
.super Lkotlin/jvm/internal/r;
.source "DownloadProvider.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LD3/a$a;->s(I)V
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
.field public final synthetic e:LD3/a$a;

.field public final synthetic i:I


# direct methods
.method public constructor <init>(LD3/a$a;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LD3/a$a$d;->e:LD3/a$a;

    .line 2
    .line 3
    iput p2, p0, LD3/a$a$d;->i:I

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
    invoke-virtual {p0}, LD3/a$a$d;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    new-instance v0, LP3/n;

    iget-object v1, p0, LD3/a$a$d;->e:LD3/a$a;

    invoke-static {v1}, LD3/a$a;->d(LD3/a$a;)LD3/a$a$b;

    move-result-object v1

    invoke-direct {v0, v1}, LP3/n;-><init>(LP3/e;)V

    .line 3
    iget-object v1, p0, LD3/a$a$d;->e:LD3/a$a;

    invoke-virtual {v1}, LD3/a$a;->q()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LP3/a;->j(Ljava/lang/String;)LP3/a;

    move-result-object v0

    check-cast v0, LP3/n;

    .line 4
    iget v1, p0, LD3/a$a$d;->i:I

    invoke-virtual {v0, v1}, LP3/h;->J(I)LP3/h;

    move-result-object v0

    check-cast v0, LP3/n;

    .line 5
    invoke-virtual {v0}, LP3/a;->x()LP3/v;

    move-result-object v0

    iget-object v1, p0, LD3/a$a$d;->e:LD3/a$a;

    .line 6
    invoke-virtual {v0}, LP3/v;->a()Ljava/lang/Exception;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v2, LD3/a;->a:LD3/a;

    new-instance v3, LD3/a$a$d$a;

    invoke-static {}, LD3/a;->a()LC3/n;

    move-result-object v4

    invoke-direct {v3, v4}, LD3/a$a$d$a;-><init>(Ljava/lang/Object;)V

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Exception occurred while file downloading: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v1, v3, v0}, LD3/a;->d(LD3/a;LD3/a$a;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V

    :cond_0
    return-void
.end method
