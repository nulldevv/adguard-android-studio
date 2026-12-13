.class public final Lcom/adguard/mobile/multikit/common/ui/extension/b;
.super Ljava/lang/Object;
.source "Commons.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\"\u001b\u0010\u0004\u001a\u00020\u00008@X\u0080\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0001\u0010\u0002\u001a\u0004\u0008\u0001\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "LC3/a;",
        "a",
        "Le7/g;",
        "()LC3/a;",
        "ExtLog",
        "common_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final a:Le7/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/extension/b$a;->e:Lcom/adguard/mobile/multikit/common/ui/extension/b$a;

    .line 2
    .line 3
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/extension/b;->a:Le7/g;

    .line 8
    .line 9
    return-void
.end method

.method public static final a()LC3/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/extension/b;->a:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LC3/a;

    .line 8
    .line 9
    return-object v0
.end method
