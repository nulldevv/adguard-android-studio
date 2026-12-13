.class public final Lm0/c$c;
.super Lkotlin/jvm/internal/r;
.source "ImpExSettingsByLinkManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm0/c;->a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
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
.field public final synthetic e:Lm0/c;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lm0/c;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm0/c;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lm0/c$c;->e:Lm0/c;

    .line 2
    .line 3
    iput-object p2, p0, Lm0/c$c;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lm0/c$c;->j:Lkotlin/jvm/functions/Function1;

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
    invoke-virtual {p0}, Lm0/c$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    :try_start_0
    iget-object v0, p0, Lm0/c$c;->e:Lm0/c;

    iget-object v1, p0, Lm0/c$c;->i:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lm0/c;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 3
    iget-object v1, p0, Lm0/c$c;->e:Lm0/c;

    invoke-static {v1}, Lm0/c;->f(Lm0/c;)Lm3/N;

    move-result-object v1

    invoke-interface {v1}, Lm3/N;->a()Lm3/L;

    move-result-object v1

    new-instance v2, Lm0/c$c$a;

    iget-object v3, p0, Lm0/c$c;->j:Lkotlin/jvm/functions/Function1;

    invoke-direct {v2, v3, v0}, Lm0/c$c$a;-><init>(Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V

    invoke-static {v1, v2}, Lm3/M;->a(Lm3/L;Lt7/a;)V

    return-void

    :catch_0
    move-exception v0

    .line 4
    invoke-static {}, Lm0/c;->e()LC3/n;

    move-result-object v1

    const-string v2, "Failed to generate the settings export link"

    invoke-interface {v1, v2, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
