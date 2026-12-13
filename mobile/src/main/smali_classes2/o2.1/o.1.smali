.class public final Lo2/o;
.super Ljava/lang/Object;
.source "OutcomeDelivery.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c0\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\u001b\u0010\u000c\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0006\u001a\u0004\u0008\u0005\u0010\u000b\u00a8\u0006\r"
    }
    d2 = {
        "Lo2/o;",
        "",
        "<init>",
        "()V",
        "Lm3/N;",
        "b",
        "Le7/g;",
        "c",
        "()Lm3/N;",
        "threading",
        "Lm3/L;",
        "()Lm3/L;",
        "serial",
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
.field public static final a:Lo2/o;

.field public static final b:Le7/g;

.field public static final c:Le7/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lo2/o;

    .line 2
    .line 3
    invoke-direct {v0}, Lo2/o;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lo2/o;->a:Lo2/o;

    .line 7
    .line 8
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 9
    .line 10
    new-instance v0, Lo2/o$b;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, v1}, Lo2/o$b;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Lo2/o;->b:Le7/g;

    .line 21
    .line 22
    sget-object v0, Lo2/o$a;->e:Lo2/o$a;

    .line 23
    .line 24
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sput-object v0, Lo2/o;->c:Le7/g;

    .line 29
    .line 30
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic a(Lo2/o;)Lm3/N;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lo2/o;->c()Lm3/N;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final b()Lm3/L;
    .locals 1

    .line 1
    sget-object v0, Lo2/o;->c:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/L;

    .line 8
    .line 9
    return-object v0
.end method

.method public final c()Lm3/N;
    .locals 1

    .line 1
    sget-object v0, Lo2/o;->b:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/N;

    .line 8
    .line 9
    return-object v0
.end method
