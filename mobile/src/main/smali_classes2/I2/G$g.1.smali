.class public abstract LI2/G$g;
.super Ljava/lang/Object;
.source "HomeViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/G;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/G$g$a;,
        LI2/G$g$b;,
        LI2/G$g$c;,
        LI2/G$g$d;,
        LI2/G$g$e;,
        LI2/G$g$f;,
        LI2/G$g$g;,
        LI2/G$g$h;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00086\u0018\u00002\u00020\u0001:\u0008\u0006\u0008\u000e\u000f\u0010\u0011\u0012\u0013B\u0013\u0008\u0004\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0008\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\u000b\u001a\u0004\u0008\u0006\u0010\u000c\u0082\u0001\u0008\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u00a8\u0006\u001c"
    }
    d2 = {
        "LI2/G$g;",
        "",
        "",
        "shouldBeShown",
        "<init>",
        "(Z)V",
        "a",
        "Z",
        "b",
        "()Z",
        "Lcom/adguard/android/model/Card;",
        "Lcom/adguard/android/model/Card;",
        "()Lcom/adguard/android/model/Card;",
        "card",
        "c",
        "d",
        "e",
        "f",
        "g",
        "h",
        "LI2/G$g$a;",
        "LI2/G$g$b;",
        "LI2/G$g$c;",
        "LI2/G$g$d;",
        "LI2/G$g$e;",
        "LI2/G$g$f;",
        "LI2/G$g$g;",
        "LI2/G$g$h;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Z

.field public final b:Lcom/adguard/android/model/Card;


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LI2/G$g;->a:Z

    return-void
.end method

.method public synthetic constructor <init>(ZILkotlin/jvm/internal/h;)V
    .locals 0

    const/4 p3, 0x1

    and-int/2addr p2, p3

    if-eqz p2, :cond_0

    move p1, p3

    :cond_0
    const/4 p2, 0x0

    .line 3
    invoke-direct {p0, p1, p2}, LI2/G$g;-><init>(ZLkotlin/jvm/internal/h;)V

    return-void
.end method

.method public synthetic constructor <init>(ZLkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LI2/G$g;-><init>(Z)V

    return-void
.end method


# virtual methods
.method public a()Lcom/adguard/android/model/Card;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/G$g;->b:Lcom/adguard/android/model/Card;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LI2/G$g;->a:Z

    .line 2
    .line 3
    return v0
.end method
