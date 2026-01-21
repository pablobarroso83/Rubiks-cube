package com.example;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.SceneAntialiasing;
import javafx.scene.SubScene;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {
        double rotacionCuboY = 35;
        double rotacionCuboX = 25;
        double windowSize = 900;
        private static Scene scene;
        

    @Override
    public void start(Stage stage) throws IOException {

        Group grupoCubo = new Group();
        Cubo cubo = new Cubo();
        ControladorCuboRubik miCubo = new ControladorCuboRubik(grupoCubo, cubo);

        grupoCubo.setTranslateX(350);
        grupoCubo.setTranslateY(300);
        grupoCubo.getTransforms().add(new Rotate(rotacionCuboX, Rotate.X_AXIS));
        grupoCubo.getTransforms().add(new Rotate(rotacionCuboY, Rotate.Y_AXIS));

        
        FXMLLoader loader = new FXMLLoader(getClass().getResource("EscenaPrincipal.fxml"));
        AnchorPane root = loader.load();
        EscenaPrincipal controller = loader.getController(); // Obtener el controlador de la escena
        SubScene subScene = new SubScene(grupoCubo, 800,800,true,SceneAntialiasing.BALANCED);
        root.getChildren().add(subScene);

        scene = new Scene(root, 800,700,true,SceneAntialiasing.BALANCED);
        stage.setScene(scene);
        stage.show();

        Button btnRealizar = (Button)root.lookup("#btnRealizar");
        TextField movesField = (TextField)root.lookup("#movesField");
        Button btnU = (Button)root.lookup("#btnU");
        Button btnUp = (Button)root.lookup("#btnUp");
        Button btnD = (Button)root.lookup("#btnD");
        Button btnDp = (Button)root.lookup("#btnDp");
        Button btnF = (Button)root.lookup("#btnF");
        Button btnFp = (Button)root.lookup("#btnFp");
        Button btnB = (Button)root.lookup("#btnB");
        Button btnBp = (Button)root.lookup("#btnBp");
        Button btnR = (Button)root.lookup("#btnR");
        Button btnRp = (Button)root.lookup("#btnRp");
        Button btnL = (Button)root.lookup("#btnL");
        Button btnLp = (Button)root.lookup("#btnLp");
        Button btnMezclar = (Button)root.lookup("#btnMezclar");
        Slider verticalSlider = (Slider)root.lookup("#sldV");
        verticalSlider.setMax(180);
        verticalSlider.setMin(-180);
        Slider horizontalSlider = (Slider)root.lookup("#sldH");
        horizontalSlider.setMax(180);
        horizontalSlider.setMin(-180);
        
       btnU.setOnAction(e -> {
            cubo.mover('u');
            miCubo.updateCubitos();
            miCubo.updateStickers();
            });
        btnUp.setOnAction(e ->{
            cubo.mover('u');
            cubo.mover('u');
            cubo.mover('u');
            miCubo.updateCubitos();
            miCubo.updateStickers();
            });
        btnD.setOnAction(e -> {
            cubo.mover('d');
            miCubo.updateCubitos();
            miCubo.updateStickers();
            });
        btnDp.setOnAction(e -> {
            cubo.mover('d');
            cubo.mover('d');
            cubo.mover('d');
            miCubo.updateCubitos();
            miCubo.updateStickers();
            });
        btnF.setOnAction(e -> {
            cubo.mover('f');
            miCubo.updateCubitos();
            miCubo.updateStickers();
            });
        btnFp.setOnAction(e -> {
            cubo.mover('f');
            cubo.mover('f');
            cubo.mover('f');
            miCubo.updateCubitos();
            miCubo.updateStickers();
            });
        btnB.setOnAction(e ->{
            cubo.mover('b');
            miCubo.updateCubitos();
            miCubo.updateStickers();
            });
        btnBp.setOnAction(e -> {
            cubo.mover('b');
            cubo.mover('b');
            cubo.mover('b');
            miCubo.updateCubitos();
            miCubo.updateStickers();
            });
        btnR.setOnAction(e -> {
            cubo.mover('r');
            miCubo.updateCubitos();
            miCubo.updateStickers();
            });
        btnRp.setOnAction(e -> {
            cubo.mover('r');
            cubo.mover('r');
            cubo.mover('r');
            miCubo.updateCubitos();
            miCubo.updateStickers();
            });
        btnL.setOnAction(e -> {
            cubo.mover('l');
            miCubo.updateCubitos();
            miCubo.updateStickers();
            });
        btnLp.setOnAction(e -> {
            cubo.mover('l');
            cubo.mover('l');
            cubo.mover('l');
            miCubo.updateCubitos();
            miCubo.updateStickers();
            });

        verticalSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            if((double)oldVal<(double)newVal){
                rotacionCuboX ++;
            }else{
                rotacionCuboX --;
            }
            
            grupoCubo.getTransforms().clear();
            grupoCubo.getTransforms().add(new Rotate(rotacionCuboX, Rotate.X_AXIS));
            grupoCubo.getTransforms().add(new Rotate(rotacionCuboY, Rotate.Y_AXIS));
        });

        horizontalSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            if((double)oldVal<(double)newVal){
                rotacionCuboY ++;
            }else{
                rotacionCuboY --;
            }
            
            grupoCubo.getTransforms().clear();
            grupoCubo.getTransforms().add(new Rotate(rotacionCuboX, Rotate.X_AXIS));
            grupoCubo.getTransforms().add(new Rotate(rotacionCuboY, Rotate.Y_AXIS));
        });
        
        
        btnRealizar.setOnAction(e -> {
            String secuenciaMovs = movesField.getText();
            miCubo.realizarMovimientos(secuenciaMovs); 
            movesField.clear();
        });
        
        btnMezclar.setOnAction(e -> miCubo.mezclar()); 

        stage.setTitle("Rubik's Cube");
        stage.setScene(scene);
        stage.show();

    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static AnchorPane loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}