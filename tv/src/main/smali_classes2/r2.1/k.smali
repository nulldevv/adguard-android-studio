.class public final Lr2/k;
.super Lr2/g;
.source "FlowMessages.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c0\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lr2/k;",
        "Lr2/g;",
        "<init>",
        "()V",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final b:Lr2/k;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lr2/k;

    .line 2
    .line 3
    invoke-direct {v0}, Lr2/k;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lr2/k;->b:Lr2/k;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const-string v0, "Process flow"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, v0, v1}, Lr2/g;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
