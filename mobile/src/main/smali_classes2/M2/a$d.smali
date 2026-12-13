.class public final LM2/a$d;
.super Ljava/lang/Object;
.source "HomeCardsComposer.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM2/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u000e\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\n\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\u000f\u001a\u0004\u0008\u0011\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u000f\u001a\u0004\u0008\u000e\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "LM2/a$d;",
        "",
        "Lcom/adguard/android/storage/DatePeriod;",
        "datePeriod",
        "",
        "adsBlocked",
        "trackersBlocked",
        "bytesSaved",
        "<init>",
        "(Lcom/adguard/android/storage/DatePeriod;JJJ)V",
        "a",
        "Lcom/adguard/android/storage/DatePeriod;",
        "c",
        "()Lcom/adguard/android/storage/DatePeriod;",
        "b",
        "J",
        "()J",
        "d",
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
.field public final a:Lcom/adguard/android/storage/DatePeriod;

.field public final b:J

.field public final c:J

.field public final d:J


# direct methods
.method public constructor <init>(Lcom/adguard/android/storage/DatePeriod;JJJ)V
    .locals 1

    .line 1
    const-string v0, "datePeriod"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LM2/a$d;->a:Lcom/adguard/android/storage/DatePeriod;

    .line 10
    .line 11
    iput-wide p2, p0, LM2/a$d;->b:J

    .line 12
    .line 13
    iput-wide p4, p0, LM2/a$d;->c:J

    .line 14
    .line 15
    iput-wide p6, p0, LM2/a$d;->d:J

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-wide v0, p0, LM2/a$d;->b:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final b()J
    .locals 2

    .line 1
    iget-wide v0, p0, LM2/a$d;->d:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final c()Lcom/adguard/android/storage/DatePeriod;
    .locals 1

    .line 1
    iget-object v0, p0, LM2/a$d;->a:Lcom/adguard/android/storage/DatePeriod;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()J
    .locals 2

    .line 1
    iget-wide v0, p0, LM2/a$d;->c:J

    .line 2
    .line 3
    return-wide v0
.end method
