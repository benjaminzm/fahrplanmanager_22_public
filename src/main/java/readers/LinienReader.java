package readers;

import miscellaneous.Time;
import utilities.Befehl;
import utilities.Fahrt;
import utilities.Linie;
import utilities.Station;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class LinienReader {

    public static final Path TIMETABLE_DEFAULT_PATH = Path.of("./resources/fahrplaene");

    public static List<Linie> readLinien(Path timeTablePath) {
        List<Linie> alleLinien = new ArrayList<>();
        List<Path> pathList;

        try {
            pathList = Files.list(timeTablePath).collect(Collectors.toList());
            for(Path path : pathList) {
                List<Fahrt> fahrten = new ArrayList<>();
                String linienbezeichnung = null;
                if(Files.isDirectory(path)) {
                    linienbezeichnung = String.join(System.lineSeparator(), Files.readAllLines(path.resolve("line.txt")));
                    List<Path> fahrtenDateiListe = Files.list(path)
                            .filter(path1 -> Pattern
                                    .compile(path.getName(path.getNameCount()-1).toString() + "-\\d+.csv")
                                    .matcher(path1.getName(path1.getNameCount()-1).toString()).matches())
                            .collect(Collectors.toList());
                    for(Path fahrtenPath : fahrtenDateiListe) {
                        List<Station> stationen = new ArrayList<>();
                        List<Befehl> befehle = new ArrayList<>();
                        List<String> data = Files.readAllLines(fahrtenPath).stream().filter(s -> !s.startsWith("#")).collect(Collectors.toList());
                        int vmax = 0;
                        String fahrtenbezeichnung = null;
                        for(String s : data) {
                            if(s.split(";")[0].equals("v")) {
                                vmax = Integer.parseInt(s.split(";")[1]);
                            }
                            if(s.split(";")[0].equals("z")) {
                                fahrtenbezeichnung  = s.split(";")[1];
                            }
                            if(s.split(";")[0].equals("b")) {
                                StringBuilder sb = new StringBuilder();
                                for(int i = 1; i < s.split(";").length; i++) {
                                    sb.append(s.split(";")[i]);
                                    sb.append(";");
                                }
                                befehle.add(new Befehl(sb.toString().split(";")[0], sb.toString().split(";")[1]));

                            }
                            if(s.split(";")[0].equals("s")) {
                                StringBuilder sb = new StringBuilder();
                                for(int i = 1; i < s.split(";").length; i++) {
                                    sb.append(s.split(";")[i]);
                                    sb.append(";");
                                }
                                stationen.add(new Station(
                                                sb.toString().split(";")[1],
                                                new Time(Integer.parseInt(sb.toString().split(";")[0])),
                                                new Time(Integer.parseInt(sb.toString().split(";")[2])),
                                                sb.toString().split(";")[3]
                                        )
                                );
                            }
                        }
                        fahrten.add(new Fahrt(stationen, befehle, vmax, fahrtenbezeichnung));
                    }
                }
                alleLinien.add(new Linie(fahrten, linienbezeichnung));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return alleLinien;
    }
}