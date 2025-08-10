
package ass2login;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.security.MessageDigest;
import java.util.Scanner;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class Ass2Login extends Application {

    public static String hashMD5(String input) throws Exception {
     byte[] digest = MessageDigest.getInstance("MD5").digest(input.getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b : digest) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();

    }


    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        String unfile = "alaa04";
        String passfile = hashMD5("123456");
        File f = new File("C:\\Users\\ASUS\\Documents\\NetBeansProjects\\Ass2Login\\src\\ass2login\\logininfo.txt");
        PrintWriter pw = new PrintWriter(f);
        pw.println(unfile+" "+passfile);
        pw.close();
        
        Label welcom =  new Label("Welcom");
        welcom.setStyle("-fx-font-size: 18pt; -fx-font-weight: 700;");
    Label un = new Label("UserName : ");
        TextField username = new TextField();
         Label pass= new Label("Password : ");
        PasswordField password = new PasswordField();
        Button signin= new Button("Sign in");
        signin.setOnAction(e->{
            try {
                String unfromwin= username.getText();
                String passfromwin= hashMD5(password.getText());
                String compareunpass = unfromwin+" "+passfromwin;
                Scanner sc =  new Scanner(f);
                while(sc.hasNext()){
                    if(sc.nextLine().equals(compareunpass)){
                       Stage optionPage = new Stage();
                       optionPage.setTitle("Option Page");
                       Button addS = new Button("Add Student");
                       addS.setStyle("-fx-background-color: rgb(24, 117, 117); -fx-text-fill: white;");
                       Button viewS = new Button("View Student");
                       viewS.setStyle("-fx-background-color: rgb(24, 117, 117); -fx-text-fill: white;");
                       VBox newbox = new VBox(addS,viewS);
                       newbox.setAlignment(Pos.CENTER);
                       newbox.setSpacing(10);
                       newbox.setStyle("-fx-background-color: darkgray;");
                       Scene newScene = new Scene(newbox,400,300);
                       optionPage.setScene(newScene);
                       optionPage.show();
                    }
                }
            } catch (FileNotFoundException ex) {
                System.getLogger(Ass2Login.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            } catch (Exception ex) {
                System.getLogger(Ass2Login.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        
        });
        
        Button exit = new Button("Exit");
        exit.setOnAction(e->{
        stage.close();
        });
        HBox button = new HBox(signin,exit);
        button.setAlignment(Pos.BOTTOM_RIGHT);
        button.setSpacing(10);
        HBox hbox1 = new HBox(un,username);
        HBox hbox2 = new HBox(pass,password);
    VBox vbox = new VBox(welcom,hbox1,hbox2,button);
   
      Scene s = new Scene(vbox,400,300);
      
     s.getStylesheets().add(getClass().getResource("login.css").toExternalForm());
      stage.setTitle("Login");
      stage.setScene(s);
      stage.show();
    }
 

}
