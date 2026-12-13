.class public final Lm3/j;
.super Ljava/lang/Object;
.source "Commons.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\"\u001b\u0010\u0004\u001a\u00020\u00008@X\u0080\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0001\u0010\u0002\u001a\u0004\u0008\u0001\u0010\u0003\"\u001a\u0010\t\u001a\u00020\u00058\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0006\u0010\u0008\u00a8\u0006\n"
    }
    d2 = {
        "LP6/g;",
        "a",
        "Le7/g;",
        "()LP6/g;",
        "scheduler",
        "Lm3/r;",
        "b",
        "Lm3/r;",
        "()Lm3/r;",
        "terminator",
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

.field public static final b:Lm3/r;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lm3/j$a;->e:Lm3/j$a;

    .line 2
    .line 3
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lm3/j;->a:Le7/g;

    .line 8
    .line 9
    new-instance v0, Lm3/r;

    .line 10
    .line 11
    invoke-direct {v0}, Lm3/r;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lm3/j;->b:Lm3/r;

    .line 15
    .line 16
    return-void
.end method

.method public static final a()LP6/g;
    .locals 1

    .line 1
    sget-object v0, Lm3/j;->a:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LP6/g;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final b()Lm3/r;
    .locals 1

    .line 1
    sget-object v0, Lm3/j;->b:Lm3/r;

    .line 2
    .line 3
    return-object v0
.end method
