.class public final LD/e;
.super Ljava/lang/Object;
.source "FilteringDataResolverImpl.kt"

# interfaces
.implements LD/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LD/e$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001:\u0001\u0006B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00042\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "LD/e;",
        "LD/d;",
        "<init>",
        "()V",
        "Lcom/adguard/android/model/filter/FilterGroup;",
        "group",
        "a",
        "(Lcom/adguard/android/model/filter/FilterGroup;)Lcom/adguard/android/model/filter/FilterGroup;",
        "base_mobileRelease"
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

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Lcom/adguard/android/model/filter/FilterGroup;)Lcom/adguard/android/model/filter/FilterGroup;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, LD/e$a;->a:LD/e$a;

    .line 4
    .line 5
    invoke-virtual {p1}, LD/e$a;->a()Lcom/adguard/android/model/filter/FilterGroup;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    return-object p1
.end method
