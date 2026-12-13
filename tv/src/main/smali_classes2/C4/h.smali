.class public final LC4/h;
.super Ljava/lang/Object;
.source "PunycodeDomainEncoding.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC4/h$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \u00082\u00020\u0001:\u0001\u0005B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\t"
    }
    d2 = {
        "LC4/h;",
        "",
        "<init>",
        "()V",
        "LC4/b;",
        "a",
        "LC4/b;",
        "driver",
        "b",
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
.field public static final b:LC4/h$a;


# instance fields
.field public final a:LC4/b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LC4/h$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LC4/h$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LC4/h;->b:LC4/h$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LC4/b;

    .line 5
    .line 6
    invoke-direct {v0}, LC4/b;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LC4/h;->a:LC4/b;

    .line 10
    .line 11
    return-void
.end method
