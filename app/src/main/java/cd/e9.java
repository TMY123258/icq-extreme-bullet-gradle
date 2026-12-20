package cd;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes6.dex */
public interface e9 extends IInterface {

    public static class a implements e9 {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // cd.e9
        public void d(int[] iArr) throws RemoteException {
        }

        @Override // cd.e9
        public int[] w() throws RemoteException {
            return null;
        }
    }

    public static abstract class b extends Binder implements e9 {
        public static final String a = "cd.e9";
        public static final int b = 1;
        public static final int c = 2;

        public static class a implements e9 {
            public static e9 b;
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

            @Override // cd.e9
            public void d(int[] iArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    obtain.writeIntArray(iArr);
                    if (this.a.transact(1, obtain, obtain2, 0) || b.B() == null) {
                        obtain2.readException();
                    } else {
                        b.B().d(iArr);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // cd.e9
            public int[] w() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    if (!this.a.transact(2, obtain, obtain2, 0) && b.B() != null) {
                        return b.B().w();
                    }
                    obtain2.readException();
                    return obtain2.createIntArray();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, a);
        }

        public static e9 A(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(a);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof e9)) ? new a(iBinder) : (e9) queryLocalInterface;
        }

        public static e9 B() {
            return a.b;
        }

        public static boolean C(e9 e9Var) {
            if (a.b != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (e9Var == null) {
                return false;
            }
            a.b = e9Var;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(a);
                d(parcel.createIntArray());
                parcel2.writeNoException();
                return true;
            }
            if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(a);
                return true;
            }
            parcel.enforceInterface(a);
            int[] w = w();
            parcel2.writeNoException();
            parcel2.writeIntArray(w);
            return true;
        }
    }

    void d(int[] iArr) throws RemoteException;

    int[] w() throws RemoteException;
}
