.class public final Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d$a;
.super Ljava/lang/Object;
.source "FilterGroup_N86_4509e61d.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d$a;",
        "",
        "<init>",
        "()V",
        "",
        "json",
        "Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d;",
        "a",
        "(Ljava/lang/String;)Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d;",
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

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d;
    .locals 3

    .line 1
    invoke-static {}, Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d;->getEntries()Lm7/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    move-object v2, v1

    .line 20
    check-cast v2, Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-static {v2, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v1, 0x0

    .line 34
    :goto_0
    check-cast v1, Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d;

    .line 35
    .line 36
    if-nez v1, :cond_2

    .line 37
    .line 38
    sget-object v1, Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d;->Other:Lcom/adguard/android/timevariance/timeline_type/N86/FilterGroup_N86_4509e61d;

    .line 39
    .line 40
    :cond_2
    return-object v1
.end method
