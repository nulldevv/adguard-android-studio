.class public final LC4/g;
.super Ljava/lang/Object;
.source "PlatformDomainValidator.android.kt"

# interfaces
.implements LC4/a;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "LC4/g;",
        "LC4/a;",
        "<init>",
        "()V",
        "LV7/k;",
        "a",
        "LV7/k;",
        "domainMatcher",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:LV7/k;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LV7/k;

    .line 5
    .line 6
    invoke-virtual {p0, p0}, LC4/g;->a(LC4/c;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, v1}, LV7/k;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LC4/g;->a:LV7/k;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public a(LC4/c;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LC4/a$a;->a(LC4/a;LC4/c;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
