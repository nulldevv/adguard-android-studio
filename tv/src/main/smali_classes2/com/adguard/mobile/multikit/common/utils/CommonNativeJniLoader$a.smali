.class public final Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader$a;
.super Lkotlin/jvm/internal/r;
.source "CommonNativeJniLoader.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/String;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "errorMessage",
        "Lm6/E;",
        "a",
        "(Ljava/lang/String;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader$a;->e:Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "errorMessage"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader$a;->e:Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;->a(Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;)LF2/n;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader$a$a;

    .line 13
    .line 14
    invoke-direct {v1, p1}, Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader$a$a;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v0, v1}, LF2/n;->b(LB6/a;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader$a;->a(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
