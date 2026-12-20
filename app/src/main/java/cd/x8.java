package cd;

import android.net.LinkProperties;
import android.net.NetworkInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* loaded from: classes6.dex */
public interface x8 extends IInterface {

    public static class a implements x8 {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // cd.x8
        public NetworkInfo[] e() throws RemoteException {
            return null;
        }

        @Override // cd.x8
        public boolean h() throws RemoteException {
            return false;
        }

        @Override // cd.x8
        public LinkProperties j(int i) throws RemoteException {
            return null;
        }

        @Override // cd.x8
        public boolean o(int i, int i2) throws RemoteException {
            return false;
        }

        @Override // cd.x8
        public LinkProperties r() throws RemoteException {
            return null;
        }

        @Override // cd.x8
        public NetworkInfo t(int i, boolean z) throws RemoteException {
            return null;
        }

        @Override // cd.x8
        public NetworkInfo v(int i) throws RemoteException {
            return null;
        }

        @Override // cd.x8
        public NetworkInfo x() throws RemoteException {
            return null;
        }
    }

    public static abstract class b extends Binder implements x8 {
        public static final String a = "cd.x8";
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        public static final int e = 4;
        public static final int f = 5;
        public static final int g = 6;
        public static final int h = 7;
        public static final int i = 8;

        public static class a implements x8 {
            public static x8 b;
            public IBinder a;

            public a(IBinder iBinder) {
                this.a = iBinder;
            }

            public String A() {
                return b.a;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // cd.x8
            public NetworkInfo[] e() throws RemoteException {
                Parcelable.Creator creator;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    if (!this.a.transact(4, obtain, obtain2, 0) && b.B() != null) {
                        return b.B().e();
                    }
                    obtain2.readException();
                    creator = NetworkInfo.CREATOR;
                    return (NetworkInfo[]) obtain2.createTypedArray(creator);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // cd.x8
            public boolean h() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    if (!this.a.transact(5, obtain, obtain2, 0) && b.B() != null) {
                        return b.B().h();
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // cd.x8
            public LinkProperties j(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    obtain.writeInt(i);
                    if (!this.a.transact(8, obtain, obtain2, 0) && b.B() != null) {
                        return b.B().j(i);
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0 ? (LinkProperties) LinkProperties.CREATOR.createFromParcel(obtain2) : null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // cd.x8
            public boolean o(int i, int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (!this.a.transact(6, obtain, obtain2, 0) && b.B() != null) {
                        return b.B().o(i, i2);
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // cd.x8
            public LinkProperties r() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    if (!this.a.transact(7, obtain, obtain2, 0) && b.B() != null) {
                        return b.B().r();
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0 ? (LinkProperties) LinkProperties.CREATOR.createFromParcel(obtain2) : null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // cd.x8
            public NetworkInfo t(int i, boolean z) throws RemoteException {
                NetworkInfo networkInfo;
                Parcelable.Creator creator;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    obtain.writeInt(i);
                    obtain.writeInt(z ? 1 : 0);
                    if (!this.a.transact(2, obtain, obtain2, 0) && b.B() != null) {
                        return b.B().t(i, z);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        creator = NetworkInfo.CREATOR;
                        networkInfo = (NetworkInfo) creator.createFromParcel(obtain2);
                    } else {
                        networkInfo = null;
                    }
                    return networkInfo;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // cd.x8
            public NetworkInfo v(int i) throws RemoteException {
                NetworkInfo networkInfo;
                Parcelable.Creator creator;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    obtain.writeInt(i);
                    if (!this.a.transact(3, obtain, obtain2, 0) && b.B() != null) {
                        return b.B().v(i);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        creator = NetworkInfo.CREATOR;
                        networkInfo = (NetworkInfo) creator.createFromParcel(obtain2);
                    } else {
                        networkInfo = null;
                    }
                    return networkInfo;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // cd.x8
            public NetworkInfo x() throws RemoteException {
                NetworkInfo networkInfo;
                Parcelable.Creator creator;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    if (!this.a.transact(1, obtain, obtain2, 0) && b.B() != null) {
                        return b.B().x();
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        creator = NetworkInfo.CREATOR;
                        networkInfo = (NetworkInfo) creator.createFromParcel(obtain2);
                    } else {
                        networkInfo = null;
                    }
                    return networkInfo;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, a);
        }

        public static x8 A(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(a);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof x8)) ? new a(iBinder) : (x8) queryLocalInterface;
        }

        public static x8 B() {
            return a.b;
        }

        public static boolean C(x8 x8Var) {
            if (a.b != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (x8Var == null) {
                return false;
            }
            a.b = x8Var;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            if (i2 == 1598968902) {
                parcel2.writeString(a);
                return true;
            }
            switch (i2) {
                case 1:
                    parcel.enforceInterface(a);
                    NetworkInfo x = x();
                    parcel2.writeNoException();
                    if (x != null) {
                        parcel2.writeInt(1);
                        x.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 2:
                    parcel.enforceInterface(a);
                    NetworkInfo t = t(parcel.readInt(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    if (t != null) {
                        parcel2.writeInt(1);
                        t.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 3:
                    parcel.enforceInterface(a);
                    NetworkInfo v = v(parcel.readInt());
                    parcel2.writeNoException();
                    if (v != null) {
                        parcel2.writeInt(1);
                        v.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 4:
                    parcel.enforceInterface(a);
                    NetworkInfo[] e2 = e();
                    parcel2.writeNoException();
                    parcel2.writeTypedArray(e2, 1);
                    return true;
                case 5:
                    parcel.enforceInterface(a);
                    boolean h2 = h();
                    parcel2.writeNoException();
                    parcel2.writeInt(h2 ? 1 : 0);
                    return true;
                case 6:
                    parcel.enforceInterface(a);
                    boolean o = o(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(o ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface(a);
                    LinkProperties r = r();
                    parcel2.writeNoException();
                    if (r != null) {
                        parcel2.writeInt(1);
                        r.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 8:
                    parcel.enforceInterface(a);
                    LinkProperties j = j(parcel.readInt());
                    parcel2.writeNoException();
                    if (j != null) {
                        parcel2.writeInt(1);
                        j.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                default:
                    return super.onTransact(i2, parcel, parcel2, i3);
            }
        }
    }

    NetworkInfo[] e() throws RemoteException;

    boolean h() throws RemoteException;

    LinkProperties j(int i) throws RemoteException;

    boolean o(int i, int i2) throws RemoteException;

    LinkProperties r() throws RemoteException;

    NetworkInfo t(int i, boolean z) throws RemoteException;

    NetworkInfo v(int i) throws RemoteException;

    NetworkInfo x() throws RemoteException;
}
