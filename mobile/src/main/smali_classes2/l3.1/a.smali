.class public final Ll3/a;
.super Ljava/lang/Object;
.source "KitDIRuntime.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\"\u0017\u0010\u0004\u001a\u00020\u00008\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0001\u0010\u0002\u001a\u0004\u0008\u0001\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lv3/h;",
        "a",
        "Lv3/h;",
        "()Lv3/h;",
        "kitDIRuntime",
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
.field public static final a:Lv3/h;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lv3/h;

    .line 2
    .line 3
    sget-object v1, Ll3/a$a;->e:Ll3/a$a;

    .line 4
    .line 5
    sget-object v2, Ll3/a$b;->e:Ll3/a$b;

    .line 6
    .line 7
    sget-object v3, Ll3/a$c;->e:Ll3/a$c;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, Lv3/h;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Ll3/e;->a()V

    .line 13
    .line 14
    .line 15
    sput-object v0, Ll3/a;->a:Lv3/h;

    .line 16
    .line 17
    return-void
.end method

.method public static final a()Lv3/h;
    .locals 1

    .line 1
    sget-object v0, Ll3/a;->a:Lv3/h;

    .line 2
    .line 3
    return-object v0
.end method
