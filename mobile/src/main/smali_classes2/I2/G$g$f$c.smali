.class public final LI2/G$g$f$c;
.super LI2/G$g$f;
.source "HomeViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/G$g$f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u001a\u0010\r\u001a\u00020\u00088\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "LI2/G$g$f$c;",
        "LI2/G$g$f;",
        "Lcom/adguard/android/storage/DatePeriod;",
        "datePeriod",
        "",
        "data",
        "<init>",
        "(Lcom/adguard/android/storage/DatePeriod;J)V",
        "Lcom/adguard/android/model/Card;",
        "e",
        "Lcom/adguard/android/model/Card;",
        "a",
        "()Lcom/adguard/android/model/Card;",
        "card",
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
.field public final e:Lcom/adguard/android/model/Card;


# direct methods
.method public constructor <init>(Lcom/adguard/android/storage/DatePeriod;J)V
    .locals 1

    .line 1
    const-string v0, "datePeriod"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, p1, p2, p3, v0}, LI2/G$g$f;-><init>(Lcom/adguard/android/storage/DatePeriod;JLkotlin/jvm/internal/h;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Lcom/adguard/android/model/Card;->StatisticTrackersBlocked:Lcom/adguard/android/model/Card;

    .line 11
    .line 12
    iput-object p1, p0, LI2/G$g$f$c;->e:Lcom/adguard/android/model/Card;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a()Lcom/adguard/android/model/Card;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/G$g$f$c;->e:Lcom/adguard/android/model/Card;

    .line 2
    .line 3
    return-object v0
.end method
