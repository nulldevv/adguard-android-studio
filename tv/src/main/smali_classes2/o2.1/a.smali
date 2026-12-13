.class public final Lo2/a;
.super Ljava/lang/Object;
.source "KitDIRuntime.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\"\u0017\u0010\u0004\u001a\u00020\u00008\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0001\u0010\u0002\u001a\u0004\u0008\u0001\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Ly2/h;",
        "a",
        "Ly2/h;",
        "()Ly2/h;",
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
.field public static final a:Ly2/h;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Ly2/h;

    .line 2
    .line 3
    sget-object v1, Lo2/a$a;->e:Lo2/a$a;

    .line 4
    .line 5
    sget-object v2, Lo2/a$b;->e:Lo2/a$b;

    .line 6
    .line 7
    sget-object v3, Lo2/a$c;->e:Lo2/a$c;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, Ly2/h;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lo2/e;->a()V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lo2/a;->a:Ly2/h;

    .line 16
    .line 17
    return-void
.end method

.method public static final a()Ly2/h;
    .locals 1

    .line 1
    sget-object v0, Lo2/a;->a:Ly2/h;

    .line 2
    .line 3
    return-object v0
.end method
