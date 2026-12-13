.class final Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState;
.super Ljava/lang/Object;
.source "SuperBottomSheetBehavior.kt"

# interfaces
.implements Landroid/os/Parcelable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "SavedState"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\u000c\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\r\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState;",
        "Landroid/os/Parcelable;",
        "",
        "savedState",
        "<init>",
        "(I)V",
        "Landroid/os/Parcel;",
        "out",
        "flags",
        "Lm6/E;",
        "writeToParcel",
        "(Landroid/os/Parcel;I)V",
        "describeContents",
        "()I",
        "e",
        "I",
        "a",
        "i",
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
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState;",
            ">;"
        }
    .end annotation
.end field

.field public static final i:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState$b;


# instance fields
.field public final e:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState;->i:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState$b;

    .line 8
    .line 9
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState$a;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState$a;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState;->e:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public describeContents()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    const-string p2, "out"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget p2, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$SavedState;->e:I

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
