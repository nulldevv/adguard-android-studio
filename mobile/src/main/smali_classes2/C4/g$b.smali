.class public final LC4/g$b;
.super Ljava/lang/Object;
.source "SceneDialogPackager.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LC4/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "LC4/g$b;",
        "",
        "<init>",
        "()V",
        "Lm3/L;",
        "serialForSceneDialogs$delegate",
        "Le7/g;",
        "b",
        "()Lm3/L;",
        "serialForSceneDialogs",
        "LC3/n;",
        "LOG",
        "LC3/n;",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, LC4/g$b;-><init>()V

    return-void
.end method

.method public static final synthetic a(LC4/g$b;)Lm3/L;
    .locals 0

    .line 1
    invoke-virtual {p0}, LC4/g$b;->b()Lm3/L;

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
    invoke-static {}, LC4/g;->s()Le7/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lm3/L;

    .line 10
    .line 11
    return-object v0
.end method
