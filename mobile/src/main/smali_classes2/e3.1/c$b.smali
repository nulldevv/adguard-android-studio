.class public final Le3/c$b;
.super Le3/c;
.source "IntegrationExistence.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le3/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Le3/c$b;",
        "Le3/c;",
        "<init>",
        "()V",
        "android_apps_integration_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final b:Le3/c$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Le3/c$b;

    .line 2
    .line 3
    invoke-direct {v0}, Le3/c$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Le3/c$b;->b:Le3/c$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const-string v0, "Integration not found in another app"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, v0, v1}, Le3/c;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
