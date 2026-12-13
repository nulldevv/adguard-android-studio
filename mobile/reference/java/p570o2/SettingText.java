package p570o2;

import android.content.Context;
import android.text.format.DateFormat;
import androidx.annotation.AttrRes;
import androidx.annotation.PluralsRes;
import androidx.annotation.StringRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import p139N8.Strings2;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.F0, reason: use source file name */
/* JADX INFO: compiled from: SettingText.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0014\u000f\u0007\u001a\u001c\u001d\u001eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJI\u0010\u000f\u001a\u00020\u0006*\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\t2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\r\"\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0014\u001a\u00020\u0006*\u00020\u00042\b\b\u0001\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00162\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u0082\u0001\u0007\u001f !\"#$%¨\u0006&"}, m34209d2 = {"Lo2/F0;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "c", "(Landroid/content/Context;)Ljava/lang/CharSequence;", "", "pluralResId", "count", "zeroResId", "", "formatArgs", "b", "(Landroid/content/Context;IILjava/lang/Integer;[Ljava/lang/Object;)Ljava/lang/CharSequence;", "resId", "Ljava/util/Date;", "date", "a", "(Landroid/content/Context;ILjava/util/Date;)Ljava/lang/CharSequence;", "", "args", "Lkotlin/Function1;", "resolve", DateTokenConverter.CONVERTER_KEY, "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)[Ljava/lang/Object;", "e", "f", "g", "Lo2/F0$a;", "Lo2/F0$b;", "Lo2/F0$c;", "Lo2/F0$d;", "Lo2/F0$e;", "Lo2/F0$f;", "Lo2/F0$g;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class SettingText {

    /* JADX INFO: renamed from: o2.F0$a, reason: from toString */
    /* JADX INFO: compiled from: SettingText.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Lo2/F0$a;", "Lo2/F0;", "", "attr", "text", "<init>", "(ILo2/F0;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "e", "b", "Lo2/F0;", "f", "()Lo2/F0;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Colored extends SettingText {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int attr;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final SettingText text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Colored(@AttrRes int i10, SettingText text) {
            super(null);
            Intrinsics3.m34267g(text, "text");
            this.attr = i10;
            this.text = text;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getAttr() {
            return this.attr;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Colored)) {
                return false;
            }
            Colored colored = (Colored) other;
            return this.attr == colored.attr && Intrinsics3.m34262b(this.text, colored.text);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final SettingText getText() {
            return this.text;
        }

        public int hashCode() {
            return (Integer.hashCode(this.attr) * 31) + this.text.hashCode();
        }

        public String toString() {
            return "Colored(attr=" + this.attr + ", text=" + this.text + ")";
        }
    }

    /* JADX INFO: renamed from: o2.F0$b, reason: from toString */
    /* JADX INFO: compiled from: SettingText.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lo2/F0$b;", "Lo2/F0;", "", "resId", "Ljava/util/Date;", "date", "<init>", "(ILjava/util/Date;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "f", "b", "Ljava/util/Date;", "e", "()Ljava/util/Date;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Dated extends SettingText {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int resId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Date date;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Dated(@StringRes int i10, Date date) {
            super(null);
            Intrinsics3.m34267g(date, "date");
            this.resId = i10;
            this.date = date;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Date getDate() {
            return this.date;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Dated)) {
                return false;
            }
            Dated dated = (Dated) other;
            return this.resId == dated.resId && Intrinsics3.m34262b(this.date, dated.date);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getResId() {
            return this.resId;
        }

        public int hashCode() {
            return (Integer.hashCode(this.resId) * 31) + this.date.hashCode();
        }

        public String toString() {
            return "Dated(resId=" + this.resId + ", date=" + this.date + ")";
        }
    }

    /* JADX INFO: renamed from: o2.F0$c, reason: from toString */
    /* JADX INFO: compiled from: SettingText.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, m34209d2 = {"Lo2/F0$c;", "Lo2/F0;", "", "parts", "", "separator", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "e", "()Ljava/util/List;", "b", "Ljava/lang/String;", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Joined extends SettingText {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<SettingText> parts;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String separator;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Joined(List<? extends SettingText> parts, String separator) {
            super(null);
            Intrinsics3.m34267g(parts, "parts");
            Intrinsics3.m34267g(separator, "separator");
            this.parts = parts;
            this.separator = separator;
        }

        /* JADX INFO: renamed from: e */
        public final List<SettingText> m35515e() {
            return this.parts;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Joined)) {
                return false;
            }
            Joined joined = (Joined) other;
            return Intrinsics3.m34262b(this.parts, joined.parts) && Intrinsics3.m34262b(this.separator, joined.separator);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getSeparator() {
            return this.separator;
        }

        public int hashCode() {
            return (this.parts.hashCode() * 31) + this.separator.hashCode();
        }

        public String toString() {
            return "Joined(parts=" + this.parts + ", separator=" + this.separator + ")";
        }

        public /* synthetic */ Joined(List list, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i10 & 2) != 0 ? "\n" : str);
        }
    }

    /* JADX INFO: renamed from: o2.F0$e */
    /* JADX INFO: compiled from: SettingText.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lo2/F0$e;", "Lo2/F0;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class e extends SettingText {

        /* JADX INFO: renamed from: a */
        public static final e f37728a = new e();

        public e() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof e);
        }

        public int hashCode() {
            return -80266799;
        }

        public String toString() {
            return "Promo";
        }
    }

    /* JADX INFO: renamed from: o2.F0$f, reason: from toString */
    /* JADX INFO: compiled from: SettingText.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\b¨\u0006\u0016"}, m34209d2 = {"Lo2/F0$f;", "Lo2/F0;", "", "localized", "english", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", "b", "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Raw extends SettingText {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String localized;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String english;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Raw(String localized, String str) {
            super(null);
            Intrinsics3.m34267g(localized, "localized");
            this.localized = localized;
            this.english = str;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getEnglish() {
            return this.english;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Raw)) {
                return false;
            }
            Raw raw = (Raw) other;
            return Intrinsics3.m34262b(this.localized, raw.localized) && Intrinsics3.m34262b(this.english, raw.english);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getLocalized() {
            return this.localized;
        }

        public int hashCode() {
            int iHashCode = this.localized.hashCode() * 31;
            String str = this.english;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Raw(localized=" + this.localized + ", english=" + this.english + ")";
        }
    }

    /* JADX INFO: renamed from: o2.F0$g, reason: from toString */
    /* JADX INFO: compiled from: SettingText.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lo2/F0$g;", "Lo2/F0;", "", "resId", "", "", "args", "<init>", "(ILjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "f", "b", "Ljava/util/List;", "e", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Resource extends SettingText {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int resId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Object> args;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Resource(@StringRes int i10, List<? extends Object> args) {
            super(null);
            Intrinsics3.m34267g(args, "args");
            this.resId = i10;
            this.args = args;
        }

        /* JADX INFO: renamed from: e */
        public final List<Object> m35523e() {
            return this.args;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Resource)) {
                return false;
            }
            Resource resource = (Resource) other;
            return this.resId == resource.resId && Intrinsics3.m34262b(this.args, resource.args);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getResId() {
            return this.resId;
        }

        public int hashCode() {
            return (Integer.hashCode(this.resId) * 31) + this.args.hashCode();
        }

        public String toString() {
            return "Resource(resId=" + this.resId + ", args=" + this.args + ")";
        }

        public /* synthetic */ Resource(int i10, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, (i11 & 2) != 0 ? Collections4.m28624m() : list);
        }
    }

    /* JADX INFO: renamed from: o2.F0$h */
    /* JADX INFO: compiled from: SettingText.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo2/F0;", "it", "", "a", "(Lo2/F0;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<SettingText, CharSequence> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f37733e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(1);
            this.f37733e = context;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(SettingText it) {
            Intrinsics3.m34267g(it, "it");
            return it.m35509c(this.f37733e);
        }
    }

    /* JADX INFO: renamed from: o2.F0$i */
    /* JADX INFO: compiled from: SettingText.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo2/F0;", "it", "", "a", "(Lo2/F0;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<SettingText, CharSequence> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f37734e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context) {
            super(1);
            this.f37734e = context;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(SettingText it) {
            Intrinsics3.m34267g(it, "it");
            return it.m35509c(this.f37734e);
        }
    }

    public SettingText() {
    }

    /* JADX INFO: renamed from: a */
    public final CharSequence m35507a(Context context, @StringRes int i10, Date date) {
        String str;
        try {
            str = DateFormat.getLongDateFormat(context).format(date);
        } catch (Throwable unused) {
            str = "";
        }
        String string = context.getString(i10, str);
        Intrinsics3.m34266f(string, "getString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public final CharSequence m35508b(Context context, @PluralsRes int i10, int i11, @StringRes Integer num, Object... objArr) {
        if (i11 != 0 || num == null) {
            String quantityString = context.getResources().getQuantityString(i10, i11, Arrays.copyOf(objArr, objArr.length));
            Intrinsics3.m34264d(quantityString);
            return quantityString;
        }
        String string = context.getString(num.intValue());
        Intrinsics3.m34264d(string);
        return string;
    }

    /* JADX INFO: renamed from: c */
    public final CharSequence m35509c(Context context) {
        Intrinsics3.m34267g(context, "context");
        if (this instanceof Resource) {
            Resource resource = (Resource) this;
            int resId = resource.getResId();
            Object[] objArrM35510d = m35510d(resource.m35523e(), new h(context));
            String string = context.getString(resId, Arrays.copyOf(objArrM35510d, objArrM35510d.length));
            Intrinsics3.m34266f(string, "getString(...)");
            return string;
        }
        if (this instanceof Plural) {
            Plural plural = (Plural) this;
            int pluralResId = plural.getPluralResId();
            int count = plural.getCount();
            Integer zeroResId = plural.getZeroResId();
            Object[] objArrM35510d2 = m35510d(plural.m35517e(), new i(context));
            return m35508b(context, pluralResId, count, zeroResId, Arrays.copyOf(objArrM35510d2, objArrM35510d2.length));
        }
        if (this instanceof Raw) {
            return ((Raw) this).getLocalized();
        }
        if (!(this instanceof Joined)) {
            if (this instanceof Dated) {
                Dated dated = (Dated) this;
                return m35507a(context, dated.getResId(), dated.getDate());
            }
            if (this instanceof Colored) {
                return ((Colored) this).getText().m35509c(context);
            }
            if (!(this instanceof e)) {
                throw new NoWhenBranchMatchedException();
            }
            String string2 = context.getString(C7996l.f29554Y3);
            Intrinsics3.m34266f(string2, "getString(...)");
            return string2;
        }
        Joined joined = (Joined) this;
        List<SettingText> listM35515e = joined.m35515e();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM35515e, 10));
        Iterator<T> it = listM35515e.iterator();
        while (it.hasNext()) {
            arrayList.add(((SettingText) it.next()).m35509c(context).toString());
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
        int i10 = 0;
        for (Object obj : arrayList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            String strM9065s0 = (String) obj;
            if (i10 > 0) {
                strM9065s0 = Strings2.m9065s0(strM9065s0, joined.getSeparator());
            }
            arrayList2.add(strM9065s0);
            i10 = i11;
        }
        return _Collections.m28223u0(arrayList2, joined.getSeparator(), null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: d */
    public final Object[] m35510d(List<? extends Object> args, Function1<? super SettingText, ? extends CharSequence> resolve) {
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(args, 10));
        for (Object string : args) {
            if (string instanceof SettingText) {
                string = resolve.invoke(string).toString();
            }
            arrayList.add(string);
        }
        return arrayList.toArray(new Object[0]);
    }

    /* JADX INFO: renamed from: o2.F0$d, reason: from toString */
    /* JADX INFO: compiled from: SettingText.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u000fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m34209d2 = {"Lo2/F0$d;", "Lo2/F0;", "", "pluralResId", "count", "", "", "args", "zeroResId", "<init>", "(IILjava/util/List;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "g", "b", "f", "c", "Ljava/util/List;", "e", "()Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Plural extends SettingText {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int pluralResId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int count;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<Object> args;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final Integer zeroResId;

        public /* synthetic */ Plural(int i10, int i11, List list, Integer num, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, i11, (i12 & 4) != 0 ? Collections4.m28624m() : list, (i12 & 8) != 0 ? null : num);
        }

        /* JADX INFO: renamed from: e */
        public final List<Object> m35517e() {
            return this.args;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Plural)) {
                return false;
            }
            Plural plural = (Plural) other;
            return this.pluralResId == plural.pluralResId && this.count == plural.count && Intrinsics3.m34262b(this.args, plural.args) && Intrinsics3.m34262b(this.zeroResId, plural.zeroResId);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getPluralResId() {
            return this.pluralResId;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final Integer getZeroResId() {
            return this.zeroResId;
        }

        public int hashCode() {
            int iHashCode = ((((Integer.hashCode(this.pluralResId) * 31) + Integer.hashCode(this.count)) * 31) + this.args.hashCode()) * 31;
            Integer num = this.zeroResId;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            return "Plural(pluralResId=" + this.pluralResId + ", count=" + this.count + ", args=" + this.args + ", zeroResId=" + this.zeroResId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Plural(@PluralsRes int i10, int i11, List<? extends Object> args, @StringRes Integer num) {
            super(null);
            Intrinsics3.m34267g(args, "args");
            this.pluralResId = i10;
            this.count = i11;
            this.args = args;
            this.zeroResId = num;
        }
    }

    public /* synthetic */ SettingText(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
