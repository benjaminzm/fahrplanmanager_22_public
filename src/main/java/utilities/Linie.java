package utilities;

import java.util.List;
import java.util.Objects;

public class Linie {

    private List<Fahrt> fahrten;
    private String linienbezeichnung;

    public Linie(List<Fahrt> fahrten, String linienbezeichnung) {
        this.fahrten = fahrten;
        this.linienbezeichnung = linienbezeichnung;
    }

    public List<Fahrt> getFahrten() {
        return fahrten;
    }

    public String getLinienbezeichnung() {
        return linienbezeichnung;
    }

    @Override
    public String toString() {
        return "Linie{" +
                "fahrten=" + fahrten +
                ", linienbezeichnung='" + linienbezeichnung + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Linie linie = (Linie) o;
        return Objects.equals(fahrten, linie.fahrten) && Objects.equals(linienbezeichnung, linie.linienbezeichnung);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fahrten, linienbezeichnung);
    }
}
