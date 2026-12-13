.class public interface abstract LS7/D;
.super Ljava/lang/Object;
.source "JavaNullabilityAnnotationSettings.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS7/D$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final a:LS7/D$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LS7/D$a;->a:LS7/D$a;

    .line 2
    .line 3
    sput-object v0, LS7/D;->a:LS7/D$a;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public abstract a(Li8/c;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li8/c;",
            ")TT;"
        }
    .end annotation
.end method
