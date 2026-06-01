package utilities;

import java.util.List;
import java.util.Objects;

public class Fahrt {
    private List<Station> stationen;
    private List<Befehl> befehle;
    private int vmax;
    private String fahrtenbezeichnung;

    public Fahrt(List<Station> stationen, List<Befehl> befehle, int vmax, String fahrtenbezeichnung) {
        this.stationen = stationen;
        this.befehle = befehle;
        this.vmax = vmax;
        this.fahrtenbezeichnung = fahrtenbezeichnung;
    }

    public void setStationen(List<Station> stationen) {
        this.stationen = stationen;
    }

    public Station getFirstStop() {
        return stationen.get(0);
    }

    public Station getLastStop() {
        return stationen.get(stationen.size()-1);
    }

    public Station getStationByName(String name) {
        for(Station st : this.stationen) {
            if(st.getName().equals(name)) {
                return st;
            }
        }
        return null;
    }
    public List<Station> getStationen() {
        return stationen;
    }

    public List<Befehl> getBefehle() {
        return befehle;
    }

    public int getVmax() {
        return vmax;
    }

    public String getFahrtenbezeichnung() {
        return fahrtenbezeichnung;
    }

    @Override
    public String toString() {
        return "Fahrt{" +
                "stationen=" + stationen +
                ", befehle=" + befehle +
                ", vmax=" + vmax +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Fahrt fahrt = (Fahrt) o;
        return vmax == fahrt.vmax && Objects.equals(stationen, fahrt.stationen) && Objects.equals(befehle, fahrt.befehle) && Objects.equals(fahrtenbezeichnung, fahrt.fahrtenbezeichnung);
    }

    @Override
    public int hashCode() {
        return Objects.hash(stationen, befehle, vmax, fahrtenbezeichnung);
    }
}
