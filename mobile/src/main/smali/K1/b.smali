.class public final LK1/b;
.super Lh4/d;
.source "FilteringLogTableInfo_N92_fabac9d7.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "LK1/b;",
        "Lh4/d;",
        "<init>",
        "()V",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final c:LK1/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LK1/b;

    .line 2
    .line 3
    invoke-direct {v0}, LK1/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LK1/b;->c:LK1/b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .line 1
    new-instance v0, Li4/b;

    .line 2
    .line 3
    sget-object v1, Li4/c$b;->a:Li4/c$b;

    .line 4
    .line 5
    sget-object v2, Li4/a$d;->a:Li4/a$d;

    .line 6
    .line 7
    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const-string v3, "id"

    .line 12
    .line 13
    invoke-direct {v0, v3, v1, v2}, Li4/b;-><init>(Ljava/lang/String;Li4/c;Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Li4/b;

    .line 17
    .line 18
    sget-object v2, Li4/c$c;->a:Li4/c$c;

    .line 19
    .line 20
    sget-object v3, Li4/a$c;->a:Li4/a$c;

    .line 21
    .line 22
    invoke-static {v3}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    const-string v4, "event"

    .line 27
    .line 28
    invoke-direct {v1, v4, v2, v3}, Li4/b;-><init>(Ljava/lang/String;Li4/c;Ljava/util/List;)V

    .line 29
    .line 30
    .line 31
    filled-new-array {v0, v1}, [Li4/b;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-string v1, "filtering_log"

    .line 40
    .line 41
    invoke-direct {p0, v1, v0}, Lh4/d;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method
