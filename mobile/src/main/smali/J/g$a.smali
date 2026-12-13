.class public final LJ/g$a;
.super LJ/g;
.source "HttpsCertificateRemoveResult.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "LJ/g$a;",
        "LJ/g;",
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
.field public static final b:LJ/g$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LJ/g$a;

    .line 2
    .line 3
    invoke-direct {v0}, LJ/g$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LJ/g$a;->b:LJ/g$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const-string v0, "No CA key-pair in cache"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, v0, v1}, LJ/g;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
