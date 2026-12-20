package cd;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes6.dex */
public interface h9 extends IInterface {

    public static class a implements h9 {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // cd.h9
        public Messenger g() throws RemoteException {
            return null;
        }

        @Override // cd.h9
        public Bundle y(int i) throws RemoteException {
            return null;
        }
    }

    public static abstract class b extends Binder implements h9 {
        public static final String a = "cd.h9";
        public static final int b = 1;
        public static final int c = 2;

        public static class a implements h9 {
            public static h9 b;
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

            @Override // cd.h9
            public Messenger g() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    if (!this.a.transact(1, obtain, obtain2, 0) && b.B() != null) {
                        return b.B().g();
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0 ? (Messenger) Messenger.CREATOR.createFromParcel(obtain2) : null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // cd.h9
            public Bundle y(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.a);
                    obtain.writeInt(i);
                    if (!this.a.transact(2, obtain, obtain2, 0) && b.B() != null) {
                        return b.B().y(i);
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(obtain2) : null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, a);
        }

        public static h9 A(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(a);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof h9)) ? new a(iBinder) : (h9) queryLocalInterface;
        }

        public static h9 B() {
            return a.b;
        }

        public static boolean C(h9 h9Var) {
            if (a.b != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (h9Var == null) {
                return false;
            }
            a.b = h9Var;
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
                Messenger g = g();
                parcel2.writeNoException();
                if (g != null) {
                    parcel2.writeInt(1);
                    g.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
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
            Bundle y = y(parcel.readInt());
            parcel2.writeNoException();
            if (y != null) {
                parcel2.writeInt(1);
                y.writeToParcel(parcel2, 1);
            } else {
                parcel2.writeInt(0);
            }
            return true;
        }
    }

    Messenger g() throws RemoteException;

    Bundle y(int i) throws RemoteException;
}
