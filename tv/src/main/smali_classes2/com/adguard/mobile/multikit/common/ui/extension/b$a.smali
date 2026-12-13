.class public final Lcom/adguard/mobile/multikit/common/ui/extension/b$a;
.super Lkotlin/jvm/internal/r;
.source "Commons.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/mobile/multikit/common/ui/extension/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LF2/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LF2/a;",
        "a",
        "()LF2/a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:Lcom/adguard/mobile/multikit/common/ui/extension/b$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/extension/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/adguard/mobile/multikit/common/ui/extension/b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/extension/b$a;->e:Lcom/adguard/mobile/multikit/common/ui/extension/b$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a()LF2/a;
    .locals 3

    .line 1
    new-instance v0, LF2/a;

    .line 2
    .line 3
    sget-object v1, LF2/q;->a:LF2/q;

    .line 4
    .line 5
    const-string v2, "kit-ui.extension"

    .line 6
    .line 7
    invoke-virtual {v1, v2}, LF2/q;->a(Ljava/lang/String;)LF2/n;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-direct {v0, v1}, LF2/a;-><init>(LF2/n;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/b$a;->a()LF2/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
