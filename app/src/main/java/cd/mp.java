package cd;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.RestrictTo;
import android.util.SparseIntArray;
import androidx.versionedparcelable.VersionedParcel;
/* loaded from: classes6.dex */
public class mp extends VersionedParcel {
    public static final boolean v = false;
    public static final String w = "VersionedParcelParcel";
    public final SparseIntArray o;
    public final Parcel p;
    public final int q;
    public final int r;
    public final String s;
    public int t;
    public int u;

    public mp(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "");
    }

    public void A0(float f) {
        this.p.writeFloat(f);
    }

    public boolean C(int i) {
        int g1 = g1(i);
        if (g1 == -1) {
            return false;
        }
        this.p.setDataPosition(g1);
        return true;
    }

    public float D() {
        return this.p.readFloat();
    }

    public void E0(int i) {
        this.p.writeInt(i);
    }

    public int I() {
        return this.p.readInt();
    }

    public void J0(long j) {
        this.p.writeLong(j);
    }

    public long N() {
        return this.p.readLong();
    }

    public void O0(Parcelable parcelable) {
        this.p.writeParcelable(parcelable, 0);
    }

    public <T extends Parcelable> T R() {
        return (T) this.p.readParcelable(getClass().getClassLoader());
    }

    public void W0(String str) {
        this.p.writeString(str);
    }

    public String Y() {
        return this.p.readString();
    }

    public void Y0(IBinder iBinder) {
        this.p.writeStrongBinder(iBinder);
    }

    public void a() {
        int i = this.t;
        if (i >= 0) {
            int i2 = this.o.get(i);
            int dataPosition = this.p.dataPosition();
            this.p.setDataPosition(i2);
            this.p.writeInt(dataPosition - i2);
            this.p.setDataPosition(dataPosition);
        }
    }

    public IBinder a0() {
        return this.p.readStrongBinder();
    }

    public void a1(IInterface iInterface) {
        this.p.writeStrongInterface(iInterface);
    }

    public VersionedParcel c() {
        Parcel parcel = this.p;
        int dataPosition = parcel.dataPosition();
        int i = this.u;
        if (i == this.q) {
            i = this.r;
        }
        return new mp(parcel, dataPosition, i, this.s + "  ");
    }

    public void e0(int i) {
        a();
        this.t = i;
        this.o.put(i, this.p.dataPosition());
        E0(0);
        E0(i);
    }

    public final int g1(int i) {
        int readInt;
        do {
            int i2 = this.u;
            if (i2 >= this.r) {
                return -1;
            }
            this.p.setDataPosition(i2);
            int readInt2 = this.p.readInt();
            readInt = this.p.readInt();
            this.u += readInt2;
        } while (readInt != i);
        return this.p.dataPosition();
    }

    public void i0(boolean z) {
        this.p.writeInt(z ? 1 : 0);
    }

    public boolean k() {
        return this.p.readInt() != 0;
    }

    public void m0(Bundle bundle) {
        this.p.writeBundle(bundle);
    }

    public Bundle o() {
        return this.p.readBundle(getClass().getClassLoader());
    }

    public void p0(byte[] bArr) {
        if (bArr == null) {
            this.p.writeInt(-1);
        } else {
            this.p.writeInt(bArr.length);
            this.p.writeByteArray(bArr);
        }
    }

    public byte[] r() {
        int readInt = this.p.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.p.readByteArray(bArr);
        return bArr;
    }

    public void r0(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            this.p.writeInt(-1);
        } else {
            this.p.writeInt(bArr.length);
            this.p.writeByteArray(bArr, i, i2);
        }
    }

    public double v() {
        return this.p.readDouble();
    }

    public void v0(double d) {
        this.p.writeDouble(d);
    }

    public mp(Parcel parcel, int i, int i2, String str) {
        this.o = new SparseIntArray();
        this.t = -1;
        this.p = parcel;
        this.q = i;
        this.r = i2;
        this.u = i;
        this.s = str;
    }
}
