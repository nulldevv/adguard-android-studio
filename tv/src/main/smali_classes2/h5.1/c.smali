.class public final Lh5/c;
.super Ljava/lang/Object;
.source "ChunkedHmacImpl.java"

# interfaces
.implements Lg5/g;


# static fields
.field public static final b:Lc5/b$b;


# instance fields
.field public final a:Lg5/i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lc5/b$b;->ALGORITHM_REQUIRES_BORINGCRYPTO:Lc5/b$b;

    .line 2
    .line 3
    sput-object v0, Lh5/c;->b:Lc5/b$b;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>(Lg5/i;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lh5/c;->b:Lc5/b$b;

    .line 5
    .line 6
    invoke-virtual {v0}, Lc5/b$b;->isCompatible()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iput-object p1, p0, Lh5/c;->a:Lg5/i;

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 16
    .line 17
    const-string v0, "Can not use HMAC in FIPS-mode, as BoringCrypto module is not available."

    .line 18
    .line 19
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method
