module org.example.projetopoo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.projetopoo.model to javafx.fxml;
   exports com.example.projetopoo.model to javafx.graphics;
  //exports com.example.projetopoo.telas;

   // opens com.example.projetopoo.tela to javafx.fxml;
    //exports com.example.projetopoo.tela to javafx.graphics;

}