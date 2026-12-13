.class public final Le/a;
.super Ljava/lang/Object;
.source "AdguardApplication.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\"\u001b\u0010\u0005\u001a\u00020\u00008BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0001\u0010\u0002\u001a\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0006"
    }
    d2 = {
        "Lm3/m;",
        "a",
        "Le7/g;",
        "b",
        "()Lm3/m;",
        "processThreading",
        "base_mobileRelease"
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
    sget-object v0, Le/a$a;->e:Le/a$a;

    .line 2
    .line 3
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Le/a;->a:Le7/g;

    .line 8
    .line 9
    return-void
.end method

.method public static final synthetic a()Lm3/m;
    .locals 1

    .line 1
    invoke-static {}, Le/a;->b()Lm3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final b()Lm3/m;
    .locals 1

    .line 1
    sget-object v0, Le/a;->a:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/m;

    .line 8
    .line 9
    return-object v0
.end method
