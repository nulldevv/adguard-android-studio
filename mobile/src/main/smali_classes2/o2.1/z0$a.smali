.class public final Lo2/z0$a;
.super Ljava/lang/Object;
.source "SettingHost.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo2/z0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0082\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "Lo2/z0$a;",
        "",
        "<init>",
        "()V",
        "LC3/a;",
        "b",
        "LC3/a;",
        "LOG",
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
.field public static final synthetic a:Lo2/z0$a;

.field public static final b:LC3/a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lo2/z0$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lo2/z0$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lo2/z0$a;->a:Lo2/z0$a;

    .line 7
    .line 8
    new-instance v0, LC3/a;

    .line 9
    .line 10
    sget-object v1, LC3/q;->a:LC3/q;

    .line 11
    .line 12
    const-string v2, "settings-catalog-host"

    .line 13
    .line 14
    invoke-virtual {v1, v2}, LC3/q;->a(Ljava/lang/String;)LC3/n;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, LC3/a;-><init>(LC3/n;)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lo2/z0$a;->b:LC3/a;

    .line 22
    .line 23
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

.method public static final synthetic a()LC3/a;
    .locals 1

    .line 1
    sget-object v0, Lo2/z0$a;->b:LC3/a;

    .line 2
    .line 3
    return-object v0
.end method
