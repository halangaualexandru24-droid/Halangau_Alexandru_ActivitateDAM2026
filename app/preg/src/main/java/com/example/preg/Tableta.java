package com.example.preg;
import android.os.Parcel;
import android.os.Parcelable;
public class Tableta implements Parcelable {
    private int idTableta;
    private String model;
    private int spatiuMemorie;
    private boolean areSim;
    public Tableta() {
    }
    public Tableta(int idTableta, String model, int spatiuMemorie, boolean areSim) {
        this.idTableta = idTableta;
        this.model = model;
        this.spatiuMemorie = spatiuMemorie;
        this.areSim = areSim;
    }

    protected Tableta(Parcel in) {
        idTableta = in.readInt();
        model = in.readString();
        spatiuMemorie = in.readInt();
        areSim = in.readByte() != 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(idTableta);
        dest.writeString(model);
        dest.writeInt(spatiuMemorie);
        dest.writeByte((byte) (areSim ? 1 : 0));


    }
}


