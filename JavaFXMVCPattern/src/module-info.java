/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/module-info.java to edit this template
 */

module JavaFXMVCPattern {
    requires javafx.controls;
    requires javafx.fxml;
     
    opens ui to javafx.fxml, javafx.graphics;
    opens controller to javafx.fxml;
    opens model to javafx.fxml;
    
    exports ui;
}
