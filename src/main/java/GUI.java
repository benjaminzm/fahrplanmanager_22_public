import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import miscellaneous.Time;
import presets.DefaultFonts;
import readers.LinienReader;
import utilities.Fahrt;
import utilities.Linie;
import utilities.Station;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static presets.DefaultSizes.*;
import static presets.DefaultFonts.*;

public class GUI extends Application {

    public static void main(String[] args) {
        launch();
    }

    private static Stage stage;

    @Override
    public void start(Stage stageParam) {
        stage = stageParam;
        stage.setTitle("FahrplanManager 2022");
        stage.setResizable(false);
        stage.setOnCloseRequest(windowEvent -> System.exit(0));
        stage.setScene(new Scene(new VBox(), WIDTH, HEIGHT));

        stage.show();
        showTitleScreen();
    }

    private static void showTitleScreen() {
        Text titleText = new Text("FahrplanManager 2022");
        titleText.setFont(DefaultFonts.TITLE_SCREEN_FONT);
        Button startButton = new Button("Start");
        startButton.setPadding(new Insets(10));
        startButton.setPrefWidth(200);
        startButton.setFont(DefaultFonts.DEFAULT_FONT);
        startButton.setOnAction(actionEvent -> showLinienAuswahl());
        VBox titleVBox = new VBox(titleText, startButton);
        titleVBox.setSpacing(50);
        titleVBox.setAlignment(Pos.CENTER);

        BorderPane bp = new BorderPane();
        bp.setCenter(titleVBox);

        Text versionText = new Text("Version 0.1");
        versionText.setFont(DEFAULT_FONT_SMALL_BOLD);
        VBox versionTextVBox = new VBox(versionText);
        versionTextVBox.setAlignment(Pos.CENTER);
        versionTextVBox.setPadding(new Insets(DEFAULT_HVBOX_PADDING));

        bp.setBottom(versionTextVBox);

        stage.setScene(new Scene(bp, WIDTH, HEIGHT));
    }

    private static void showLinienAuswahl() {
        List<Linie> linien = LinienReader.readLinien(LinienReader.TIMETABLE_DEFAULT_PATH);

        BorderPane bp = new BorderPane();
        Text title = new Text("Linienauswahl");
        title.setFont(DEFAULT_HEADER_FONT);

        VBox titleBox = new VBox(title);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setPadding(new Insets(20));

        BorderPane topBp = new BorderPane();
        topBp.setCenter(titleBox);

        Button backButton = new Button("<- Zurück zum Startbildschirm");
        backButton.setMinWidth(NAVIGATION_BUTTON_WIDTH);
        backButton.setMinHeight(NAVIGATION_BUTTON_HEIGHT);
        backButton.setFont(DefaultFonts.DEFAULT_NAVBUTTON_FONT);
        backButton.setOnAction(actionEvent -> showTitleScreen());

        topBp.setLeft(backButton);

        Button reloadButton = new Button("Aktualisieren");
        reloadButton.setMinWidth(NAVIGATION_BUTTON_WIDTH);
        reloadButton.setMinHeight(NAVIGATION_BUTTON_HEIGHT);
        reloadButton.setFont(DefaultFonts.DEFAULT_NAVBUTTON_FONT);
        reloadButton.setOnAction(actionEvent -> showLinienAuswahl());

        topBp.setRight(reloadButton);

        bp.setTop(topBp);

        HBox hBox = new HBox();
        hBox.setSpacing(SELECTION_BOX_SPACING);

        VBox vBox = new VBox();
        vBox.setSpacing(SELECTION_BOX_SPACING);
        vBox.setMaxWidth(WIDTH);

        Button button;
        int buttonCounter = 0;
        for(Linie l : linien) {
            if((SELECTION_BUTTON_WIDTH * buttonCounter) + (SELECTION_BOX_SPACING * buttonCounter) + SELECTION_BUTTON_WIDTH > WIDTH) {
                vBox.getChildren().add(hBox);
                hBox = new HBox();
                hBox.setSpacing(SELECTION_BOX_SPACING);
                buttonCounter = 0;
            }
            button = new Button(l.getLinienbezeichnung());
            button.setMinWidth(SELECTION_BUTTON_WIDTH);
            button.setMinHeight(SELECTION_BUTTON_HEIGHT);
            button.setFont(DefaultFonts.DEFAULT_FONT);

            button.setOnAction(actionEvent -> showFahrtenAuswahl(l));

            hBox.getChildren().add(button);
            buttonCounter++;
        }
        vBox.getChildren().add(hBox);

        ScrollPane sp = new ScrollPane(vBox);
        sp.setFitToHeight(true);

        bp.setCenter(sp);
        stage.setScene(new Scene(bp, WIDTH, HEIGHT));

    }

    private static void showFahrtenAuswahl(Linie linie) {
        BorderPane bp = new BorderPane();
        Text title = new Text("Fahrtenauswahl");
        title.setFont(DEFAULT_HEADER_FONT);

        VBox titleBox = new VBox(title);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setPadding(new Insets(20));

        BorderPane topBp = new BorderPane();
        topBp.setCenter(titleBox);

        Button backButton = new Button("<- Zurück zur Linienauswahl");
        backButton.setMinWidth(NAVIGATION_BUTTON_WIDTH);
        backButton.setMinHeight(NAVIGATION_BUTTON_HEIGHT);
        backButton.setFont(DEFAULT_NAVBUTTON_FONT);
        backButton.setOnAction(actionEvent -> showLinienAuswahl());

        topBp.setLeft(backButton);

        Button phantomButton = new Button();
        phantomButton.setMinWidth(NAVIGATION_BUTTON_WIDTH);
        phantomButton.setMinHeight(NAVIGATION_BUTTON_HEIGHT);
        phantomButton.setVisible(false);

        topBp.setRight(phantomButton);

        bp.setTop(topBp);

        HBox hBox = new HBox();
        hBox.setSpacing(SELECTION_BOX_SPACING);

        VBox vBox = new VBox();
        vBox.setSpacing(SELECTION_BOX_SPACING);
        vBox.setMaxWidth(WIDTH);

        Button button;
        int buttonCounter = 0;
        for(Fahrt f : linie.getFahrten()) {
            if((SELECTION_BUTTON_WIDTH * buttonCounter) + (SELECTION_BOX_SPACING * buttonCounter) + SELECTION_BUTTON_WIDTH > WIDTH) {
                vBox.getChildren().add(hBox);
                hBox = new HBox();
                hBox.setSpacing(SELECTION_BOX_SPACING);
                buttonCounter = 0;
            }
            button = new Button(f.getFahrtenbezeichnung());
            button.setMinWidth(SELECTION_BUTTON_WIDTH);
            button.setMinHeight(SELECTION_BUTTON_HEIGHT);
            button.setFont(DEFAULT_FONT);

            button.setOnAction(actionEvent -> showStartZiel(f, linie));

            hBox.getChildren().add(button);
            buttonCounter++;
        }
        vBox.getChildren().add(hBox);

        ScrollPane sp = new ScrollPane(vBox);
        sp.setFitToHeight(true);

        bp.setCenter(sp);
        stage.setScene(new Scene(bp, WIDTH, HEIGHT));
    }

    public static void showStartZiel(Fahrt fahrt, Linie linie) {
        BorderPane bp = new BorderPane();
        Text title = new Text("Fahrtstrecke und Uhrzeit auswählen");
        title.setFont(DEFAULT_HEADER_FONT);

        VBox titleBox = new VBox(title);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setPadding(new Insets(20));

        BorderPane topBp = new BorderPane();
        topBp.setCenter(titleBox);

        Button backButton = new Button("<- Zurück zur Fahrtenauswahl");
        backButton.setMinWidth(NAVIGATION_BUTTON_WIDTH);
        backButton.setMinHeight(NAVIGATION_BUTTON_HEIGHT);
        backButton.setFont(DEFAULT_NAVBUTTON_FONT);
        backButton.setOnAction(actionEvent -> showFahrtenAuswahl(linie));

        topBp.setLeft(backButton);

        Button phantomButton = new Button();
        phantomButton.setMinWidth(NAVIGATION_BUTTON_WIDTH);
        phantomButton.setMinHeight(NAVIGATION_BUTTON_HEIGHT);
        phantomButton.setVisible(false);

        topBp.setRight(phantomButton);

        bp.setTop(topBp);


        Text uhrzeitTitle = new Text("Uhrzeit:");
        uhrzeitTitle.setFont(DEFAULT_FONT);
        uhrzeitTitle.setTextAlignment(TextAlignment.CENTER);

        TextField uhrzeitField = new TextField("hh:mm");
        uhrzeitField.setPrefWidth(DEFAULT_TIME_TEXT_FIELD_WIDTH);

        HBox uhrzeitHBox = new HBox(uhrzeitTitle, uhrzeitField);
        uhrzeitHBox.setSpacing(DEFAULT_HVBOX_SPACING);
        uhrzeitHBox.setAlignment(Pos.CENTER);


        Text startTitle = new Text("Startbahnhof");
        startTitle.setFont(DEFAULT_FONT);
        startTitle.setTextAlignment(TextAlignment.CENTER);

        Text startStationAuswahl = new Text("");
        startStationAuswahl.setFont(DEFAULT_FONT);
        startStationAuswahl.setTextAlignment(TextAlignment.CENTER);
        MenuButton startStation = new MenuButton("- Auswählen -");
        MenuItem startStationItem;
        for(Station st : fahrt.getStationen()) {
            if(st.isIstStartpunkt()) {
                startStationItem = new MenuItem(st.getName());
                startStationItem.setOnAction(actionEvent -> startStationAuswahl.setText(st.getName()));
                startStation.getItems().add(startStationItem);
            }
        }
        VBox startStationVBox = new VBox(startTitle, startStation, startStationAuswahl);
        startStationVBox.setSpacing(DEFAULT_HVBOX_SPACING);
        startStationVBox.setAlignment(Pos.CENTER);


        Text endTitle = new Text("Endbahnhof");
        endTitle.setFont(DEFAULT_FONT);
        endTitle.setTextAlignment(TextAlignment.CENTER);

        Text endStationAuswahl = new Text("");
        endStationAuswahl.setFont(DEFAULT_FONT);
        endStationAuswahl.setTextAlignment(TextAlignment.CENTER);
        MenuButton endStation = new MenuButton("- Auswählen -");
        MenuItem endStationItem;
        for(Station st : fahrt.getStationen()) {
            if(st.isIstEndpunkt()) {
                endStationItem = new MenuItem(st.getName());
                endStationItem.setOnAction(actionEvent -> endStationAuswahl.setText(st.getName()));
                endStation.getItems().add(endStationItem);
            }
        }
        VBox endStationVBox = new VBox(endTitle, endStation, endStationAuswahl);
        endStationVBox.setSpacing(DEFAULT_HVBOX_SPACING);
        endStationVBox.setAlignment(Pos.CENTER);

        HBox startEndStationHBox = new HBox(startStationVBox, endStationVBox);
        startEndStationHBox.setSpacing(DEFAULT_HVBOX_SPACING);
        startEndStationHBox.setAlignment(Pos.CENTER);

        HBox uhrzeitStartEndStationHBox = new HBox(uhrzeitHBox, startEndStationHBox);
        uhrzeitStartEndStationHBox.setSpacing(DEFAULT_HVBOX_SPACING*2);
        uhrzeitStartEndStationHBox.setAlignment(Pos.CENTER);

        Text fehlerText = new Text("Bitte überprüfe deine Angaben!");
        fehlerText.setFont(DEFAULT_FONT_FEHLERTEXT);
        fehlerText.setFill(Color.RED);
        fehlerText.setVisible(false);

        Button startButton = new Button("Fahrt beginnen");
        startButton.setFont(DEFAULT_FONT);
        startButton.setMinWidth(NAVIGATION_BUTTON_WIDTH);
        startButton.setMinHeight(NAVIGATION_BUTTON_HEIGHT);
        startButton.setOnAction(actionEvent -> {
            boolean startStationBeforeEnd = false;
            if((!startStationAuswahl.getText().isEmpty()) && (!endStationAuswahl.getText().isEmpty())) {
                for (Station st : fahrt.getStationen()) {
                    if (endStationAuswahl.getText().equals(st.getName())) {
                        break;
                    }
                    if (startStationAuswahl.getText().equals(st.getName())) {
                        startStationBeforeEnd = true;
                        break;
                    }
                }
            }

            if(startStationBeforeEnd && Time.isLegalTimeFormat(uhrzeitField.getText())) {
                List<Station> chosenStationList = new ArrayList<>();
                boolean startsHereFlag = false;
                for(Station st : fahrt.getStationen()) {
                    if(st.getName().equals(startStationAuswahl.getText())) {
                        startsHereFlag = true;
                        chosenStationList.add(new Station(st.getName(), new Time(0), st.getAufenthaltszeit(), "a"));
                        continue;
                    }
                    if(st.getName().equals(endStationAuswahl.getText())) {
                        chosenStationList.add(new Station(st.getName(), st.getFahrzeit(), new Time(0), "e"));
                        break;
                    }
                    if(startsHereFlag) {
                        chosenStationList.add(st);
                    }
                }

                fahrt.setStationen(chosenStationList);

                showFahrplan(fahrt, new Time(uhrzeitField.getText()));
            } else {
                fehlerText.setVisible(true);
            }
        });

        VBox centerContentVBox = new VBox(uhrzeitStartEndStationHBox, startButton, fehlerText);
        centerContentVBox.setSpacing(DEFAULT_HVBOX_SPACING*2);
        centerContentVBox.setAlignment(Pos.CENTER);

        bp.setCenter(centerContentVBox);
        stage.setScene(new Scene(bp, WIDTH, HEIGHT));
    }

    public static void showFahrplan(Fahrt fahrt, Time startzeit) {
        final String[] timeTableHeadings = {"Stationsname", "Ankunft Plan", "Ankunft Erwartet", "Abfahrt Plan", "Abfahrt Erwartet", "Ankunft Real", "Abfahrt Real"};

        GridPane gp = new GridPane();
        gp.setHgap(DEFAULT_TIMETABLE_FIELD_SPACING);
        gp.setVgap(DEFAULT_TIMETABLE_FIELD_SPACING);

        List<Text> headings = new ArrayList<>();

        Arrays.stream(timeTableHeadings).forEach(s -> {
            Text t = new Text(s);
            t.setFont(DEFAULT_TIMETABLE_HEADING_FONT);
            headings.add(t);
        });

        Text delayHeading = new Text("Verspätung");
        delayHeading.setFont(DEFAULT_TIMETABLE_HEADING_FONT);
        headings.add(delayHeading);

        for(int i = 0; i < headings.size(); i++) {
            gp.add(headings.get(i), i, 0);
        }


        Text[][] abfahrtAnkunftsZeiten = new Text[fahrt.getStationen().size()][timeTableHeadings.length-2];
        for(int i = 0; i < abfahrtAnkunftsZeiten.length; i++) {
            for(int j = 0; j < abfahrtAnkunftsZeiten[i].length; j++) {
                Station st = fahrt.getStationen().get(i);
                switch (j) {
                    case 0:
                        abfahrtAnkunftsZeiten[i][0] = new Text(st.getName());
                        break;
                    case 1:
                        startzeit.add(st.getFahrzeit());
                        abfahrtAnkunftsZeiten[i][1] = new Text(startzeit.toString());
                        abfahrtAnkunftsZeiten[i][2] = new Text(startzeit.toString());
                        abfahrtAnkunftsZeiten[i][2].setFill(Color.GREEN);
                        if(i == 0) {
                            abfahrtAnkunftsZeiten[i][1].setVisible(false);
                            abfahrtAnkunftsZeiten[i][2].setVisible(false);
                        }
                        break;
                    case 3:
                        startzeit.add(st.getAufenthaltszeit());
                        abfahrtAnkunftsZeiten[i][3] = new Text(startzeit.toString());
                        abfahrtAnkunftsZeiten[i][4] = new Text(startzeit.toString());
                        abfahrtAnkunftsZeiten[i][4].setFill(Color.GREEN);
                        if(i == abfahrtAnkunftsZeiten.length-1) {
                            abfahrtAnkunftsZeiten[i][3].setVisible(false);
                            abfahrtAnkunftsZeiten[i][4].setVisible(false);
                        }
                        break;

                }
                gp.add(abfahrtAnkunftsZeiten[i][j], j, i+1);
            }
        }

        TextField[] eintragungsfelder = new TextField[fahrt.getStationen().size()*2];
        for(int i = 0; i < eintragungsfelder.length; i++) {
            eintragungsfelder[i] = new TextField();
            eintragungsfelder[i].setPrefWidth(DEFAULT_TIME_TEXT_FIELD_WIDTH);
            eintragungsfelder[i].setEditable(false);
        }


        Button[] abfahrtAnkunftButtons = new Button[fahrt.getStationen().size()*2];
        for(int i = 0; i < abfahrtAnkunftButtons.length; i++) {

            if(i == 0 || i == abfahrtAnkunftButtons.length-1) {
                abfahrtAnkunftButtons[i] = new Button("Eintragen");
                abfahrtAnkunftButtons[i].setVisible(false);
                eintragungsfelder[i].setVisible(false);
                continue;
            }

            abfahrtAnkunftButtons[i] = new Button("Eintragen");
            abfahrtAnkunftButtons[i].setVisible(false);
            int finalI = i;
            abfahrtAnkunftButtons[i].setOnAction(actionEvent -> {
                if(Time.isLegalTimeFormat(eintragungsfelder[finalI].getText()) ||
                        (Time.isLegalNumber(eintragungsfelder[finalI].getText()) &&
                                Integer.parseInt(eintragungsfelder[finalI].getText()) < 200 &&
                                Integer.parseInt(eintragungsfelder[finalI].getText()) > (-200)))
                {

                    Time plannedTime = new Time(abfahrtAnkunftsZeiten[finalI / 2][finalI % 2 == 0 ? 1 : 3].getText());

                    Time estimatedTime = new Time(abfahrtAnkunftsZeiten[finalI / 2][finalI % 2 == 0 ? 2 : 4].getText());

                    Time submittedTime;



                    if(Time.isLegalNumber(eintragungsfelder[finalI].getText())) {
                        int num = Integer.parseInt(eintragungsfelder[finalI].getText());
                        if(num < 0) {
                            submittedTime = Time.subtract(plannedTime, new Time(num * (-1)));
                        } else {
                            submittedTime = Time.add(plannedTime, new Time(num));
                        }
                    } else {
                        submittedTime = new Time(eintragungsfelder[finalI].getText());
                    }

                    if(Time.getDifference(submittedTime, plannedTime).getTimeInMinutes() < 200) {

                        abfahrtAnkunftButtons[finalI].setVisible(false);
                        eintragungsfelder[finalI].setEditable(false);
                        eintragungsfelder[finalI].setText(submittedTime.toString());
                        eintragungsfelder[finalI].setStyle("-fx-text-fill: white");

                        if(submittedTime.compareTo(plannedTime) > 0) {
                            eintragungsfelder[finalI].setBackground(new Background(new BackgroundFill(Color.RED, CornerRadii.EMPTY, Insets.EMPTY)));
                        } else if(submittedTime.compareTo(plannedTime) < 0) {
                            eintragungsfelder[finalI].setBackground(new Background(new BackgroundFill(Color.DARKBLUE, CornerRadii.EMPTY, Insets.EMPTY)));
                        } else {
                            eintragungsfelder[finalI].setBackground(new Background(new BackgroundFill(Color.GREEN, CornerRadii.EMPTY, Insets.EMPTY)));
                        }

                        if (finalI != abfahrtAnkunftButtons.length - 2) {
                            abfahrtAnkunftButtons[finalI + 1].setVisible(true);
                            eintragungsfelder[finalI + 1].setEditable(true);
                        }

                        for(int j = finalI+1; j < abfahrtAnkunftButtons.length-1; j++) {
                            Text tempTextEst = abfahrtAnkunftsZeiten[j / 2][j % 2 == 0 ? 2 : 4];
                            Text tempTextPlan = abfahrtAnkunftsZeiten[j / 2][j % 2 == 0 ? 1 : 3];
                            if(submittedTime.compareTo(estimatedTime) > 0) {
                                tempTextEst.setText(Time.add(new Time(tempTextPlan.getText()), Time.getDifference(plannedTime, submittedTime)).toString());
                            } else if(submittedTime.compareTo(estimatedTime) < 0) {
                                tempTextEst.setText(Time.subtract(new Time(tempTextPlan.getText()), Time.getDifference(plannedTime, submittedTime)).toString());
                            }

                            if(new Time(tempTextEst.getText()).compareTo(new Time(tempTextPlan.getText())) > 0) {
                                tempTextEst.setFill(Color.RED);
                            } else if(new Time(tempTextEst.getText()).compareTo(new Time(tempTextPlan.getText())) < 0) {
                                tempTextEst.setFill(Color.DARKBLUE);
                            } else {
                                tempTextEst.setFill(Color.GREEN);
                            }
                        }
                    }
                }
            });

            VBox delayFieldAndSubmitButtonVBox = new VBox(eintragungsfelder[i], abfahrtAnkunftButtons[i]);
            delayFieldAndSubmitButtonVBox.setSpacing(((double)DEFAULT_TIMETABLE_FIELD_SPACING) / 2);
            gp.add(delayFieldAndSubmitButtonVBox, i % 2 == 0 ? 5 : 6, (i/2)+1);
        }

        abfahrtAnkunftButtons[1].setVisible(true);
        eintragungsfelder[1].setEditable(true);

        ScrollPane sp = new ScrollPane(gp);

        stage.setScene(new Scene(sp, WIDTH, HEIGHT));
    }

}
