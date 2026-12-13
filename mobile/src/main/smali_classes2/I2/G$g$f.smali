.class public abstract LI2/G$g$f;
.super LI2/G$g;
.source "HomeViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/G$g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "f"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/G$g$f$a;,
        LI2/G$g$f$b;,
        LI2/G$g$f$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00086\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\u0008B\u0019\u0008\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u0008\u0010\u000e\"\u0004\u0008\u000f\u0010\u0010\u0082\u0001\u0003\u0013\u0014\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "LI2/G$g$f;",
        "LI2/G$g;",
        "Lcom/adguard/android/storage/DatePeriod;",
        "datePeriod",
        "",
        "data",
        "<init>",
        "(Lcom/adguard/android/storage/DatePeriod;J)V",
        "c",
        "Lcom/adguard/android/storage/DatePeriod;",
        "getDatePeriod",
        "()Lcom/adguard/android/storage/DatePeriod;",
        "d",
        "J",
        "()J",
        "setData",
        "(J)V",
        "a",
        "b",
        "LI2/G$g$f$a;",
        "LI2/G$g$f$b;",
        "LI2/G$g$f$c;",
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
.field public final c:Lcom/adguard/android/storage/DatePeriod;

.field public d:J


# direct methods
.method public constructor <init>(Lcom/adguard/android/storage/DatePeriod;J)V
    .locals 2

    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 2
    invoke-direct {p0, v0, v1}, LI2/G$g;-><init>(ZLkotlin/jvm/internal/h;)V

    .line 3
    iput-object p1, p0, LI2/G$g$f;->c:Lcom/adguard/android/storage/DatePeriod;

    .line 4
    iput-wide p2, p0, LI2/G$g$f;->d:J

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adguard/android/storage/DatePeriod;JLkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LI2/G$g$f;-><init>(Lcom/adguard/android/storage/DatePeriod;J)V

    return-void
.end method


# virtual methods
.method public final c()J
    .locals 2

    .line 1
    iget-wide v0, p0, LI2/G$g$f;->d:J

    .line 2
    .line 3
    return-wide v0
.end method
